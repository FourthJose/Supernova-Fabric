package star.fourthjose.supernova.elements.extended;

import net.minecraft.network.chat.Component;
import star.fourthjose.supernova.Supernova;

public enum ExtendedLayer {
    HELMET("helmet"),
    CHESTPLATE("chestplate"),
    LEGGINGS("leggings"),
    BOOTS("boots");

    private final String id;

    ExtendedLayer(String id) {
        this.id = id;
    }

    public String getId() {
        return this.id;
    }

    public Component getKey() { return Component.translatable("attachable.layer." + Supernova.ID + "." + this.getId()); }
}