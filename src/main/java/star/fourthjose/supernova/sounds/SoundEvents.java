package star.fourthjose.supernova.sounds;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import star.fourthjose.supernova.Supernova;

public class SoundEvents {
    public static final SoundEvent PLAYER_SONIC_BOOM = basicSound("player.sonic_boom");

    public static SoundEvent basicSound(String name) {
        Identifier id = Identifier.fromNamespaceAndPath(Supernova.ID, name);
        return Registry.register(BuiltInRegistries.SOUND_EVENT, id, SoundEvent.createVariableRangeEvent(id));
    }

    public static void register() {
    }
}