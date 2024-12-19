package net.fourthjose.supernova.data;

import net.fourthjose.supernova.elements.Items;
import net.minecraft.world.item.Item;

public enum CoreMaterial {
	TITANIUM("titanium", 1000, Items.TITANIUM.get()),
	UNKNOWN("unknown", -1, net.minecraft.world.item.Items.AIR);

	private final String name;
	private final int maxPurity;
	private final Item mineral;

	CoreMaterial(String name, int maxPurity, Item mineral) {
		this.name = name;
		this.maxPurity = maxPurity;
		this.mineral = mineral;
	}

	public String getName() {
		return this.name;
	}

	public int getMaxPurity() {
		return this.maxPurity;
	}

	public Item getMineral() {
		return this.mineral;
	}
}
