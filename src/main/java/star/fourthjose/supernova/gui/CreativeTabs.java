package star.fourthjose.supernova.gui;

import star.fourthjose.supernova.Supernova;
import star.fourthjose.supernova.elements.Blocks;
import star.fourthjose.supernova.elements.Items;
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

	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> TITANIUM = CREATIVE_TABS
			.register("titanium", () -> CreativeModeTab.builder()
					.title(Component.translatable("tab." + Supernova.ID + ".titanium"))
					.withTabsBefore(CreativeModeTabs.COMBAT)
					.icon(() -> Items.TITANIUM.get().getDefaultInstance())
					.displayItems((parameters, output) -> {
						output.accept(Blocks.TITANIUM_ORE.get());
						output.accept(Blocks.DEEPSLATE_TITANIUM_ORE.get());
						output.accept(Items.RAW_TITANIUM.get());
						output.accept(Items.TITANIUM.get());
						output.accept(Items.CONCENTRATED_TITANIUM.get());
						output.accept(Items.TITANIUM_PLATE.get());
						output.accept(Items.BLACK_TITANIUM.get());
						output.accept(Items.TITANIUM_CORE.get());
						output.accept(Blocks.TITANIUM_BLOCK.get());
						output.accept(Items.TITANIUM_SWORD.get());
						output.accept(Items.TITANIUM_KATANA.get());
						output.accept(Items.TITANIUM_HELMET.get());
						output.accept(Items.TITANIUM_CHESTPLATE.get());
						output.accept(Items.TITANIUM_LEGGINGS.get());
						output.accept(Items.TITANIUM_BOOTS.get());
						output.accept(Items.TITANIC_HELMET.get());
						output.accept(Items.TITANIC_CHESTPLATE.get());
						output.accept(Items.TITANIC_LEGGINGS.get());
						output.accept(Items.TITANIC_BOOTS.get());
					}).build());

	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> EXAMPLE_TAB = CREATIVE_TABS
			.register("basics", () -> CreativeModeTab.builder()
					.title(Component.translatable("tab." + Supernova.ID + ".basics"))
					.withTabsBefore(TITANIUM.getKey())
					.icon(() -> Items.MARKER.get().getDefaultInstance())
					.displayItems((parameters, output) -> {
						output.accept(Items.MARKER.get());
						output.accept(Items.ORANGE.get());
						output.accept(Items.REAPERS_LONGSWORD.get());
						output.accept(Items.WARDEN_STAFF.get());

						output.accept(Items.LOVE_BOWTIE.get());
						output.accept(Items.LOVE_SHIRT.get());
						output.accept(Items.LOVE_SKIRT.get());
						output.accept(Items.LOVE_SHOES.get());
					}).build());

	public static void Register(IEventBus eventBus) {
		CREATIVE_TABS.register(eventBus);
	}
}