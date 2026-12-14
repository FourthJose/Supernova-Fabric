package star.fourthjose.supernova.data;

import star.fourthjose.supernova.Supernova;
import star.fourthjose.supernova.elements.Items;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.item.Item;

public enum CoreMaterial {
    TITANIUM("titanium", 1000, Items.TITANIUM),
    EMERALD("emerald", 10000, net.minecraft.world.item.Items.EMERALD),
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

    public MutableComponent getKey() {
        return Component.translatable("core." + Supernova.ID + ".material." + this.getName());
    }

    public int getMaxPurity() {
        return this.maxPurity;
    }

    public Item getMineral() {
        return this.mineral;
    }
}