package star.fourthjose.supernova.sounds;

import java.util.function.Supplier;

import star.fourthjose.supernova.Supernova;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class SoundEvents {
	public static final DeferredRegister<SoundEvent> SOUND_EVENTS = DeferredRegister.create(Registries.SOUND_EVENT,
			Supernova.ID);

	public static Supplier<SoundEvent> BasicSound(String name) {
		return SOUND_EVENTS.register(name,
			() -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(Supernova.ID, name)));
	} 

	public static final Supplier<SoundEvent> PLAYER_SONIC_BOOM = BasicSound("player.sonic_boom");

	public static void Register(IEventBus eventBus) {
		SOUND_EVENTS.register(eventBus);
	}
}
