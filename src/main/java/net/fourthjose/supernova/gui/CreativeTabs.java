package net.fourthjose.supernova.gui;

import net.fourthjose.supernova.Supernova;
import net.fourthjose.supernova.elements.Blocks;
import net.fourthjose.supernova.elements.Items;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class CreativeTabs {
	public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS = DeferredRegister
			.create(Registries.CREATIVE_MODE_TAB, Supernova.ID);
	
	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> EXAMPLE_TAB = CREATIVE_TABS
			.register("basics", () -> CreativeModeTab.builder()
					.title(Component.translatable("tab." + Supernova.ID + ".basics"))
					.withTabsBefore(CreativeModeTabs.COMBAT)
					.icon(() -> Items.MARKER.get().getDefaultInstance())
					.displayItems((parameters, output) -> {
						output.accept(Items.MARKER.get());
						output.accept(Items.ORANGE.get());
						output.accept(Blocks.TITANIUM_ORE.get());
						output.accept(Blocks.DEEPSLATE_TITANIUM_ORE.get());
						output.accept(Items.RAW_TITANIUM.get());
						output.accept(Items.TITANIUM.get());
						output.accept(Items.CONCENTRATED_TITANIUM.get());
						output.accept(Items.TITANIUM_PLATE.get());
						output.accept(Items.TITANIUM_CORE.get());
						output.accept(Blocks.TITANIUM_BLOCK.get());
						output.accept(Items.TITANIUM_SWORD.get());
						output.accept(Items.TITANIUM_KATANA.get());
						output.accept(Items.REAPERS_LONGSWORD.get());
						output.accept(Items.WARDEN_STAFF.get());
					}).build());

	public static void Register(IEventBus eventBus) {
		CREATIVE_TABS.register(eventBus);
	}
}