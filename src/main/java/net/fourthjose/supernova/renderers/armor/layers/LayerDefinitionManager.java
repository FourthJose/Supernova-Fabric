package net.fourthjose.supernova.renderers.armor.layers;

import java.util.HashMap;
import java.util.Map;

import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@OnlyIn(Dist.CLIENT)
public class LayerDefinitionManager {
	private static Map<ModelLayerLocation, LayerDefinition> definitions = new HashMap<ModelLayerLocation, LayerDefinition>();

	public static void addLayer(ModelLayerLocation layer, LayerDefinition definition) {
		definitions.put(layer, definition);
	}

	private static void layering(EntityRenderersEvent.RegisterLayerDefinitions renderEvent) {
		definitions.forEach((model, definition) -> {
			renderEvent.registerLayerDefinition(model, () -> definition);
		});
	}

	public static void init(IEventBus eventBus) {
		eventBus.addListener(LayerDefinitionManager::layering);
	}
}
