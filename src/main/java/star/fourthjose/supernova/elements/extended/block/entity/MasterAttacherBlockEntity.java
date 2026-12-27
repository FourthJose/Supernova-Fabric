package star.fourthjose.supernova.elements.extended.block.entity;

import net.fabricmc.fabric.api.menu.v1.ExtendedMenuProvider;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.Containers;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

import org.jspecify.annotations.Nullable;
import star.fourthjose.supernova.data.DataComponents;
import star.fourthjose.supernova.elements.BlockEntities;
import star.fourthjose.supernova.elements.extended.item.AttachableItem;
import star.fourthjose.supernova.elements.extended.item.equipment.SpecialArmorItem;
import star.fourthjose.supernova.gui.blockentities.MasterAttacherMenu;
import star.fourthjose.supernova.gui.otherautors.ImplementedInventory;

import java.util.ArrayList;
import java.util.List;

/**
 * Thanks to <a href="https://www.youtube.com/@ModdingByKaupenjoe">Kaupenjoe</a>
 * for helping me in the creation of this class.
 */
public class MasterAttacherBlockEntity extends BlockEntity
        implements ExtendedMenuProvider<BlockPos>, ImplementedInventory {
    public final NonNullList<ItemStack> inventory = NonNullList.withSize(3, ItemStack.EMPTY);

    private static final int BASE = 0;
    private static final int SECONDARY = 1;
    private static final int MIX = 2;

    private final ContainerData data;
    private int synchronyState = 0;

    public MasterAttacherBlockEntity(BlockPos worldPosition, BlockState blockState) {
        super(BlockEntities.MASTER_ATTACHER, worldPosition, blockState);
        this.data = new ContainerData() {
            @Override
            public int get(int dataId) {
                return switch (dataId) {
                    case 0 -> MasterAttacherBlockEntity.this.synchronyState;
                    default -> 0;
                };
            }

            @Override
            public void set(int dataId, int value) {
                switch (dataId) {
                    case 0 -> MasterAttacherBlockEntity.this.synchronyState = value;
                }
                ;
            }

            @Override
            public int getCount() {
                return 1;
            }
        };
    }

    public void tick(Level level, BlockPos pos, BlockState state) {
        ItemStack armor = inventory.get(BASE);
        ItemStack attachable = inventory.get(SECONDARY);

        if (synchronyState == 1) {
            ItemStack mix = inventory.get(MIX);

            if (armor.isEmpty() || attachable.isEmpty()) {
                inventory.set(MIX, ItemStack.EMPTY);
                synchronyState = 0;
            } else if (mix.isEmpty()) {
                inventory.set(BASE, ItemStack.EMPTY);
                inventory.set(SECONDARY, attachable.copyWithCount(attachable.getCount() - 1));
                synchronyState = 0;
                level.playSound(null, pos, SoundEvents.SMITHING_TABLE_USE, SoundSource.BLOCKS,
                        1.0F, level.getRandom().nextFloat() * 0.1F + 0.9F);
                return;
            } else {
                ItemStack comparable = mix.copy();
                comparable.remove(DataComponents.ATTACHED_LAYERS);
                ItemStack comparableArmor = armor.copy();
                comparableArmor.remove(DataComponents.ATTACHED_LAYERS);
                List<ItemStack> attached = SpecialArmorItem.layerItems(mix);

                if (!ItemStack.isSameItemSameComponents(comparable, comparableArmor)
                        || attached.stream().noneMatch(item -> item.getItem() == attachable.getItem())) {
                    inventory.set(MIX, ItemStack.EMPTY);
                    synchronyState = 0;
                }
            }
        }

        if (inventory.get(MIX).isEmpty() && synchronyState == 0) {
            ItemStack singleAttachment = attachable.copyWithCount(1);

            if (armor.getItem() instanceof SpecialArmorItem specialArmorItem
                    && attachable.getItem() instanceof AttachableItem
                    && ((AttachableItem) attachable.getItem()).canBeAttachedTo(armor)
                    && ((AttachableItem) attachable.getItem()).admitsForSlot(armor)) {
                ItemStack copy = armor.copy();

                List<ItemStack> attachments = new ArrayList<>(SpecialArmorItem.layerItems(armor));

                boolean alreadyAttached = attachments.stream()
                        .anyMatch(item -> item.getItem() == singleAttachment.getItem());

                if (attachments.size() < specialArmorItem.getMaxLayers() && !alreadyAttached) {
                    attachments.addLast(singleAttachment);
                    copy.set(DataComponents.ATTACHED_LAYERS, attachments);

                    synchronyState = 1;
                    inventory.set(MIX, copy);
                }
            }
        }
        setChanged();
    }

    public void drop() {
        if (synchronyState == 1) {
            inventory.set(MIX, ItemStack.EMPTY);
        }
        Containers.dropContents(this.level, this.worldPosition, inventory);
    }

    @Override
    public BlockPos getScreenOpeningData(ServerPlayer player) {
        return this.worldPosition;
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("block.supernova.master_attacher");
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory inventory, Player player) {
        return new MasterAttacherMenu(containerId, inventory, this, this.data);
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        ContainerHelper.saveAllItems(output, this.inventory);
        output.putInt("synchrony_state", this.synchronyState);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        this.inventory.clear();
        ContainerHelper.loadAllItems(input, this.inventory);
        this.synchronyState = input.getIntOr("synchrony_state", 0);
    }

    @Override
    public NonNullList<ItemStack> getItems() {
        return inventory;
    }

    @Nullable
    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public CompoundTag getUpdateTag(HolderGetter.Provider registries) {
        return saveWithoutMetadata(registries);
    }

    @Override
    public void setChanged() {
        super.setChanged();
        if (!level.isClientSide() && level != null) {
            level.sendBlockUpdated(getBlockPos(), getBlockState(), getBlockState(), 3);
        }
    }
}
