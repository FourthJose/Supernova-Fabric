package net.fourthjose.supernova.elements.extended.item;

import net.fourthjose.supernova.Supernova;
import net.fourthjose.supernova.data.Codecs;
import net.fourthjose.supernova.data.DataComponents;
import net.fourthjose.supernova.data.records.SingleInt;
import net.fourthjose.supernova.misc.PurityRoller;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.CraftingMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.level.Level;

public class CoreItem extends Item {
	private static final PurityRoller ROLLER = new PurityRoller(Codecs.MAX_PURITY);
	public static final ResourceLocation CORE_ARMOR_BOOST = ResourceLocation.fromNamespaceAndPath(Supernova.ID,
			"core_armor_boost");
	private final ResourceLocation slot;

	public CoreItem(Item.Properties properties, ResourceLocation slot) {
		super(properties);
		this.slot = slot;
	}

	public static final PurityRoller getRoller() {
		return ROLLER;
	}

	public final ResourceLocation getSlot() {
		return this.slot;
	}

	public final String getSlotString() {
		return switch (this.slot.getPath()) {
			case "core_armor_boost" -> "armor";
			default -> "unknown";
		};
	}

	public final ItemAttributeModifiers getAttributes(float purity) {
		return ROLLER.attributeBoost(getClass(), this.slot, purity);
	}

	public final ItemAttributeModifiers getAttributes(ItemStack stack) {
		return this.getAttributes(stack.get(DataComponents.CORE_PURITY).get());
	}

	private final void rollPurity(ItemStack stack) {
		int purity = ROLLER.intRoll();
		SingleInt convertedPurity = new SingleInt(purity);
		stack.set(DataComponents.CORE_PURITY.get(), convertedPurity);
	}

	@Override
	public void inventoryTick(ItemStack stack, Level level, Entity entity, int slotId, boolean isSelected) {
		if (stack.get(DataComponents.CORE_PURITY.get()) == null) {
			rollPurity(stack);
		}
	}

	@Override
	public void onCraftedBy(ItemStack stack, Level level, Player player) {
		if (player.containerMenu instanceof CraftingMenu craftingMenu) {
			Slot outputSlot = craftingMenu.getSlot(0);
			if (outputSlot.getItem().get(DataComponents.CORE_PURITY.get()) == null) {
				rollPurity(stack);
			}
		}
	}

	@Override
	public void onCraftedPostProcess(ItemStack stack, Level level) {
		rollPurity(stack);
	}
}
