package net.fourthjose.supernova.elements.extended.item;

import java.util.List;

import org.apache.commons.lang3.tuple.Triple;

import net.fourthjose.supernova.Supernova;
import net.fourthjose.supernova.data.CoreMaterial;
import net.fourthjose.supernova.data.DataComponents;
import net.fourthjose.supernova.elements.Items;
import net.fourthjose.supernova.misc.PurityRoller;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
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

	public static final ItemStack getCore(CoreMaterial material) {
		return switch (material.getName()) {
			case "titanium" -> new ItemStack(Items.TITANIUM_CORE.get());
			default -> ItemStack.EMPTY;
		};
	}

	public final ItemAttributeModifiers getAttributes(ItemStack appliedStack, Number purity, double sum) {
		return roller.attributeBoost(getClass(), this.slot, purity.floatValue(), sum, appliedStack).getFirst();
	}

	public final ItemAttributeModifiers getAttributes(Number purity, double sum) {
		return this.getAttributes(ItemStack.EMPTY, purity.floatValue(), sum);
	}

	public final ItemAttributeModifiers getAttributes(Number purity) {
		return this.getAttributes(purity.floatValue(), 0.0D);
	}

	public final ItemAttributeModifiers getAttributes(ItemStack appliedStack, ItemStack coreStack, double sum) {
		return this.getAttributes(appliedStack, coreStack.get(DataComponents.CORE_PURITY), sum);
	}

	public final ItemAttributeModifiers getAttributes(ItemStack coreStack, double sum) {
		return this.getAttributes(ItemStack.EMPTY, coreStack.get(DataComponents.CORE_PURITY), sum);
	}

	public final ItemAttributeModifiers getAttributes(ItemStack coreStack) {
		return this.getAttributes(coreStack.get(DataComponents.CORE_PURITY));
	}

	public final List<Triple<Holder<Attribute>, AttributeModifier, EquipmentSlotGroup>> getRawAttributes(ItemStack appliedStack, Number purity, double sum) {
		return roller.attributeBoost(getClass(), this.slot, purity.floatValue(), sum, appliedStack).getSecond();
	}
	
	public final List<Triple<Holder<Attribute>, AttributeModifier, EquipmentSlotGroup>> getRawAttributes(Number purity, double sum) {
		return this.getRawAttributes(ItemStack.EMPTY, purity.floatValue(), sum);
	}

	public final List<Triple<Holder<Attribute>, AttributeModifier, EquipmentSlotGroup>> getRawAttributes(Number purity) {
		return this.getRawAttributes(purity.floatValue(), 0.0D);
	}

	public final List<Triple<Holder<Attribute>, AttributeModifier, EquipmentSlotGroup>> getRawAttributes(ItemStack appliedStack, ItemStack coreStack, double sum) {
		return this.getRawAttributes(appliedStack, coreStack.get(DataComponents.CORE_PURITY), sum);
	}

	public final List<Triple<Holder<Attribute>, AttributeModifier, EquipmentSlotGroup>> getRawAttributes(ItemStack coreStack, double sum) {
		return this.getRawAttributes(coreStack.get(DataComponents.CORE_PURITY), sum);
	}

	public final List<Triple<Holder<Attribute>, AttributeModifier, EquipmentSlotGroup>> getRawAttributes(ItemStack coreStack) {
		return this.getRawAttributes(coreStack.get(DataComponents.CORE_PURITY));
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
