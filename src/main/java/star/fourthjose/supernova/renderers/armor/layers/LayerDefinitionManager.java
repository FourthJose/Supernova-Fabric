package star.fourthjose.supernova.renderers.armor.layers;

import java.util.HashMap;
import java.util.Map;

import star.fourthjose.supernova.Supernova;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = Supernova.ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class LayerDefinitionManager {
	private static Map<ModelLayerLocation, LayerDefinition> definitions = new HashMap<ModelLayerLocation, LayerDefinition>();

	public static void addLayer(ModelLayerLocation layer, LayerDefinition definition) {
		definitions.put(layer, definition);
	}

	@SubscribeEvent
	private static void layering(EntityRenderersEvent.RegisterLayerDefinitions renderEvent) {
		definitions.forEach((model, definition) -> {
			renderEvent.registerLayerDefinition(model, () -> definition);
		});
	}
}
