package net.fourthjose.supernova.data.records;

import net.fourthjose.supernova.data.CoreMaterial;
import net.fourthjose.supernova.elements.extended.item.CoreItem;
import net.minecraft.resources.ResourceLocation;

public record AttachedCore(String materialName, String boostSlot, int statBoost, int purity) {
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

	public int getStatBoost() {
		return this.statBoost;
	}

	public ResourceLocation getBoostTag() {
		return CoreItem.getSlot(this.boostSlot);
	}

	public int getPurity() {
		return this.purity;
	}
}
