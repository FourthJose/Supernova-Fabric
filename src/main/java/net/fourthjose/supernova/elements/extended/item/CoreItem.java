package net.fourthjose.supernova.elements.extended.item;

import net.fourthjose.supernova.Supernova;
import net.fourthjose.supernova.data.CoreMaterial;
import net.fourthjose.supernova.data.DataComponents;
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
	public static final ResourceLocation BOOST_ARMOR = ResourceLocation.fromNamespaceAndPath(Supernova.ID,
			"core_armor_boost");
	public static final ResourceLocation UNKNOWN = ResourceLocation.fromNamespaceAndPath(Supernova.ID,
			"unknown");
	private final PurityRoller roller;
	private final ResourceLocation slot;
	private final CoreMaterial material;

	public CoreItem(Item.Properties properties, ResourceLocation slot, CoreMaterial material) {
		super(properties);
		this.slot = slot;
		this.material = material;
		this.roller = new PurityRoller(material.getMaxPurity());
	}

	public final PurityRoller getRoller() {
		return roller;
	}

	public final ResourceLocation getSlot() {
		return this.slot;
	}

	public final CoreMaterial getMaterial() {
		return this.material;
	}

	public final String getSlotString() {
		return getSlotString(this.slot.getPath());
	}

	public static final String getSlotString(String path) {
		return switch (path) {
			case "core_armor_boost" -> "armor";
			default -> "unknown";
		};
	}

	public static final ResourceLocation getSlot(String slotName) {
		return switch (slotName) {
			case "armor", "core_armor_boost" -> BOOST_ARMOR;
			default -> UNKNOWN;
		};
	}

	public final ItemAttributeModifiers getAttributes(float purity) {
		return roller.attributeBoost(getClass(), this.slot, purity);
	}

	public final ItemAttributeModifiers getAttributes(ItemStack stack) {
		return this.getAttributes(stack.get(DataComponents.CORE_PURITY));
	}

	private final void rollPurity(ItemStack stack) {
		int purity = this.roller.intRoll();
		stack.set(DataComponents.CORE_PURITY.get(), purity);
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
