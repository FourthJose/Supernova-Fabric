package star.fourthjose.supernova.renderers;

import java.util.HashMap;
import java.util.Map;

import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.builders.LayerDefinition;

public class LayerDefinitionManager {
    private static final Map<ModelLayerLocation, LayerDefinition> DEFINITIONS = new HashMap<>();

    public static void addLayer(ModelLayerLocation layer, LayerDefinition definition) {
        if (DEFINITIONS.putIfAbsent(layer, definition) == null) {
            ModelLayerRegistry.registerModelLayer(layer, () -> definition);
        }
    }
}