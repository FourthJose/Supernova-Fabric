package star.fourthjose.supernova.data;

import java.util.function.Supplier;

import star.fourthjose.supernova.Supernova;
import star.fourthjose.supernova.data.records.AttachedCore;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.util.ExtraCodecs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class DataComponents {
	public static final DeferredRegister.DataComponents COMPONENT_TYPES = DeferredRegister
			.createDataComponents(Registries.DATA_COMPONENT_TYPE, Supernova.ID);

	public static final Supplier<DataComponentType<Integer>> CORE_PURITY = COMPONENT_TYPES
			.registerComponentType("core_purity",
					builder -> builder.persistent(ExtraCodecs.NON_NEGATIVE_INT).networkSynchronized(ByteBufCodecs.VAR_INT));

	public static final Supplier<DataComponentType<AttachedCore>> ATTACHED_CORE = COMPONENT_TYPES
			.registerComponentType("attached_core",
					builder -> builder.persistent(Codecs.Local.ATTACHED_CORE).networkSynchronized(Codecs.Network.ATTACHED_CORE));

	public static void Register(IEventBus eventBus) {
		COMPONENT_TYPES.register(eventBus);
	}
}