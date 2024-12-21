package net.fourthjose.supernova;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.fourthjose.supernova.data.DataComponents;
import net.fourthjose.supernova.elements.Blocks;
import net.fourthjose.supernova.elements.Items;
import net.fourthjose.supernova.elements.extended.item.ExtendedItemProperties;
import net.fourthjose.supernova.gui.CreativeTabs;
import net.fourthjose.supernova.misc.Collector;
import net.fourthjose.supernova.sounds.SoundEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

@Mod(Supernova.ID)
public class Supernova {
	public static final String ID = "supernova";
	private static final Logger LOGGER = LogUtils.getLogger();
	@SuppressWarnings("rawtypes")
	private static final Collector COLLECTOR = new Collector<>();

	public Supernova(IEventBus modEventBus, ModContainer modContainer) {
		modEventBus.addListener(this::commonSetup);

		SoundEvents.Register(modEventBus);

		Items.Register(modEventBus);

		Blocks.Register(modEventBus);

		ExtendedItemProperties.Implement();

		DataComponents.Register(modEventBus);

		CreativeTabs.Register(modEventBus);

		NeoForge.EVENT_BUS.register(this);

		modEventBus.addListener(this::addCreative);

		modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
	}

	private void commonSetup(final FMLCommonSetupEvent event) {
		// Some common setup code
	}

	@SuppressWarnings("rawtypes")
	public static Collector getCollector() {
		return COLLECTOR;
	}

	// Add the example block item to the building blocks tab
	private void addCreative(BuildCreativeModeTabContentsEvent event) {
		if (event.getTabKey() == CreativeModeTabs.OP_BLOCKS) {
			event.accept(Items.MODEL_CACHE_LOGGER);
		}
	}

	@SubscribeEvent
	public void onServerStarting(ServerStartingEvent event) {
		LOGGER.info("HELLO from server starting");
	}

	// You can use EventBusSubscriber to automatically register all static methods
	// in the class annotated with @SubscribeEvent
	@EventBusSubscriber(modid = ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
	public static class ClientModEvents {
		@SubscribeEvent
		public static void onClientSetup(FMLClientSetupEvent event) {
			LOGGER.info("HELLO FROM CLIENT SETUP");
			LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());
		}
	}
}
