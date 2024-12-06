package net.fourthjose.supernova.data;

import java.util.function.Supplier;

import net.fourthjose.supernova.Supernova;
import net.fourthjose.supernova.data.records.SingleInt;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class DataComponents {
	public static final DeferredRegister.DataComponents COMPONENT_TYPES = DeferredRegister
			.createDataComponents(Registries.DATA_COMPONENT_TYPE, Supernova.ID);

	public static final Supplier<DataComponentType<SingleInt>> CORE_PURITY = COMPONENT_TYPES
			.registerComponentType("core_purity",
			builder -> builder.persistent(Codecs.CORE_PURITY));

	public static final Supplier<DataComponentType<BlockPos>> POS = COMPONENT_TYPES.registerComponentType(
			"pos",
			builder -> builder
					.persistent(BlockPos.CODEC));

	public static void Register(IEventBus eventBus) {
		COMPONENT_TYPES.register(eventBus);
	}
}