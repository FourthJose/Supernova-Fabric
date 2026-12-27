package star.fourthjose.supernova.elements.extended.item;

import net.fabricmc.fabric.api.tag.convention.v2.TagUtil;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.CraftingMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.level.Level;
import star.fourthjose.supernova.data.DataComponents;
import star.fourthjose.supernova.misc.AttributeBaker;
import star.fourthjose.supernova.misc.Pair;
import star.fourthjose.supernova.misc.Quadruple;
import star.fourthjose.supernova.misc.Tierer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AttachableItem extends Item {
    public static final List<Float> TIER_MULTIPLIERS
            = List.of(1.0F, 1.1F, 1.2F, 1.3F, 1.4F, 1.5F, 1.6F, 1.7F, 1.8F, 1.9F, 2.5F);

    private final boolean hasModifiers;
    private final List<Pair<Attribute, AttributeBaker.FormulaType>> attributes;
    private final Quadruple<Boolean, Boolean, Boolean, Boolean> admittedSlots;
    private final boolean tierable;
    private final int maxTier;
    private final List<TagKey<Item>> canBeAttachedTo;
    private final boolean isRestricted;

    public AttachableItem(Properties properties, Quadruple<Boolean, Boolean, Boolean, Boolean> admittedSlots,
                          List<Pair<Attribute, AttributeBaker.FormulaType>> attributes, int maxTier,
                          List<TagKey<Item>> canBeAttachedTo) {
        super(properties);
        this.admittedSlots = admittedSlots;
        this.hasModifiers = attributes != null && !attributes.isEmpty();
        this.attributes = attributes != null ? List.copyOf(attributes) : List.of();
        this.tierable = maxTier > 0;
        this.maxTier = maxTier;
        this.canBeAttachedTo = canBeAttachedTo;
        this.isRestricted = !canBeAttachedTo.isEmpty();
    }

    public AttachableItem(Properties properties, Quadruple<Boolean, Boolean, Boolean, Boolean> admittedSlots,
                          List<Pair<Attribute, AttributeBaker.FormulaType>> attributes, int maxTier) {
        this(properties, admittedSlots, attributes, maxTier, List.of());
    }

    public AttachableItem(Properties properties, Quadruple<Boolean, Boolean, Boolean, Boolean> admittedSlots,
                          List<Pair<Attribute, AttributeBaker.FormulaType>> attributes) {
        this(properties, admittedSlots, attributes, 0);
    }

    public AttachableItem(Properties properties, Quadruple<Boolean, Boolean, Boolean, Boolean> admittedSlots) {
        this(properties, admittedSlots, null, 0);
    }

    @Override
    public void onCraftedBy(ItemStack stack, Player player) {
        if (player.containerMenu instanceof CraftingMenu craftingMenu && this.isTierable()) {
            Slot outputSlot = craftingMenu.getSlot(0);
            if (outputSlot.getItem().get(DataComponents.TIER) == null) {
                Tierer.rollTier(stack);
            }
        }
    }

    @Override
    public void onCraftedPostProcess(ItemStack stack, Level level) {
        if (this.isTierable() && stack.get(DataComponents.TIER) == null) {
            Tierer.rollTier(stack);
        }
    }

    @Override
    public void inventoryTick(ItemStack stack, ServerLevel level, Entity entity, EquipmentSlot slot) {
        if (stack.get(DataComponents.TIER) == null && this.isTierable()) {
            Tierer.rollTier(stack);
        }
    }

    public final List<Attribute> getAttributes() {
        List<Attribute> toReturn = new ArrayList<>();

        for (Pair<Attribute, AttributeBaker.FormulaType> mix : this.attributes) {
            toReturn.addLast(mix.first());
        }

        return toReturn;
    }

    public final boolean canBeAttachedTo(TagKey<Item> tag) {
        if (tag == null) {
            return false;
        }

        if (!this.isRestricted) {
            return true;
        }

        return this.canBeAttachedTo.contains(tag);
    }

    public final boolean canBeAttachedTo(ItemStack item) {
        if (item == null || item.isEmpty()) {
            return false;
        }

        if (!this.isRestricted) {
            return true;
        }

        return item.tags().anyMatch(this.canBeAttachedTo::contains);
    }

    public final boolean admitsForSlot(ItemStack item) {
        Equippable equippable = item.get(net.minecraft.core.component.DataComponents.EQUIPPABLE);
        if (equippable != null) {
            EquipmentSlotGroup equipmentSlot = EquipmentSlotGroup
                    .bySlot(equippable.slot());
            return this.getSlots().contains(equipmentSlot);
        }
        return false;
    }

    public final boolean isRestricted() {
        return this.isRestricted;
    }

    public final List<Pair<Attribute, AttributeBaker.FormulaType>> getCompositeAttributes() {
        return this.attributes;
    }

    public final int getMaxTier() {
        return this.maxTier;
    }

    public final boolean isTierable() { return this.tierable; }

    public final List<EquipmentSlotGroup> getSlots() {
        return Quadruple.getLayers(admittedSlots);
    }

    public final boolean hasModifiers() {
        return this.hasModifiers;
    }
}
