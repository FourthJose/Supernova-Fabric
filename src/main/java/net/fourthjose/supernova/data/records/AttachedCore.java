package net.fourthjose.supernova.data.records;

import java.util.List;

import org.apache.commons.lang3.tuple.Triple;

import net.fourthjose.supernova.data.CoreMaterial;
import net.fourthjose.supernova.data.DataComponents;
import net.fourthjose.supernova.elements.extended.item.CoreItem;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.ItemStack;

public record AttachedCore(String materialName, String boostSlot, int purity) {
	public CoreMaterial getMaterial() {
		CoreMaterial toReturn = CoreMaterial.UNKNOWN;
		for (CoreMaterial value : CoreMaterial.values()) {
			if (this.materialName.equals(value.getName())) {
				toReturn = value;
			}
		}
		return toReturn;
	}

	public String getMaterialName() {
		return this.materialName;
	}

	public List<Triple<Holder<Attribute>, AttributeModifier, EquipmentSlotGroup>> getBoosts(ItemStack stack, double sum) {
		return ((CoreItem) this.getCore().getItem()).getRawAttributes(stack, this.getCore(), sum);
	}

	public List<Triple<Holder<Attribute>, AttributeModifier, EquipmentSlotGroup>> getBoosts(ItemStack stack) {
		return this.getBoosts(stack, 0.0D);
	}

	public List<Triple<Holder<Attribute>, AttributeModifier, EquipmentSlotGroup>> getBoosts(double sum) {
		return this.getBoosts(ItemStack.EMPTY, sum);
	}

	public List<Triple<Holder<Attribute>, AttributeModifier, EquipmentSlotGroup>> getBoosts() {
		return this.getBoosts(0.0D);
	}

	public ItemStack getCore() {
		ItemStack stack = CoreItem.getCore(this.getMaterial());
		stack.set(DataComponents.CORE_PURITY, this.getPurity());
		return stack;
	}

	public ResourceLocation getBoostTag() {
		return CoreItem.getSlot(this.boostSlot);
	}

	public int getPurity() {
		return this.purity;
	}
}
