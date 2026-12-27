package star.fourthjose.supernova;

import org.slf4j.Logger;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.minecraft.world.item.CreativeModeTabs;
import star.fourthjose.supernova.data.DataComponents;
import star.fourthjose.supernova.elements.BlockEntities;
import star.fourthjose.supernova.elements.Blocks;
import star.fourthjose.supernova.elements.Items;
import star.fourthjose.supernova.gui.CreativeTabs;
import star.fourthjose.supernova.gui.MenuTypes;
import star.fourthjose.supernova.misc.Collector;
import star.fourthjose.supernova.sounds.SoundEvents;

public class Supernova implements ModInitializer {
    public static final String ID = "supernova";
    public static final Logger LOGGER = LogUtils.getLogger();
    @SuppressWarnings("rawtypes")
    private static final Collector COLLECTOR = new Collector<>();

    @Override
    public void onInitialize() {
        DataComponents.register();
        SoundEvents.register();
        Blocks.register();
        BlockEntities.register();
        Items.register();
        MenuTypes.register();
        CreativeTabs.register();

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.OP_BLOCKS)
                .register(entries -> entries.accept(Items.MODEL_CACHE_LOGGER));

        ServerLifecycleEvents.SERVER_STARTING.register(server -> {
            LOGGER.info("HELLO from server starting");
        });
    }

    @SuppressWarnings("rawtypes")
    public static Collector getCollector() {
        return COLLECTOR;
    }
}