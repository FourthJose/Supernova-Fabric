package star.fourthjose.supernova.registries;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.equipment.ArmorType;
import star.fourthjose.supernova.Supernova;
import star.fourthjose.supernova.data.ArmorMaterials;
import star.fourthjose.supernova.elements.extended.item.equipment.CustomArmorItem;
import star.fourthjose.supernova.elements.extended.item.equipment.PowerableArmorItem;
import star.fourthjose.supernova.models.armor.CustomArmorModel;
import star.fourthjose.supernova.renderers.LayerDefinitionManager;

@SuppressWarnings("rawtypes") @Deprecated
public class LegacyArmorClientRegistry {
    private static final String LAYER_TEXTURE_PATH = "textures/entity/equipment/custom/";
    private static final String CORE_LAYER_PATH = "core_layer";
    private static final Map<CustomArmorItem, ArmorModelData> REGISTRY = new HashMap<>();

    public static void register(CustomArmorItem item, Class<? extends CustomArmorModel> modelClass) {
        ArmorMaterials material = item.getMaterial();
        ArmorType armorType = item.getArmorType();

        ModelLayerLocation mainLayerLocation = new ModelLayerLocation(Identifier.fromNamespaceAndPath(Supernova.ID, LAYER_TEXTURE_PATH + material.getName() + "/" + armorType.getSerializedName() + ".png"), "main");

        int coreLayer = (item instanceof PowerableArmorItem powerable) ? powerable.coreLayer() : -1;
        LayerDefinition mainLayer = invokeMainLayerMethod(modelClass);
        Map<LayerDefinition, ModelLayerLocation> extraLayers = generateLayers(material, armorType, modelClass, coreLayer);
        List<ModelLayerLocation> layerLocations = List.copyOf(extraLayers.values());

        LayerDefinitionManager.addLayer(mainLayerLocation, mainLayer);
        extraLayers.forEach((layer, location) -> LayerDefinitionManager.addLayer(location, layer));

        REGISTRY.put(item, new ArmorModelData(mainLayerLocation, layerLocations, modelClass, !extraLayers.isEmpty()));
    }

    public static ArmorModelData get(CustomArmorItem item) {
        return REGISTRY.get(item);
    }

    private static Map<LayerDefinition, ModelLayerLocation> generateLayers(ArmorMaterials material, ArmorType armorType, Class<? extends CustomArmorModel> modelClass, int coreLayer) {
        Map<LayerDefinition, ModelLayerLocation> layers = new LinkedHashMap<>();
        for (int i = 1; i <= 5; i++) {
            Identifier location = (i == coreLayer)
                    ? Identifier.fromNamespaceAndPath(Supernova.ID, CORE_LAYER_PATH + "/" + material.getName() + "/" + armorType.getSerializedName())
                    : Identifier.fromNamespaceAndPath(Supernova.ID, LAYER_TEXTURE_PATH + material.getName() + "/" + armorType.getSerializedName() + "_layers" + i + ".png");
            invokeLayerMethod(i, layers, location, modelClass);
        }
        return layers;
    }

    private static LayerDefinition invokeMainLayerMethod(Class<? extends CustomArmorModel> modelClass) {
        try {
            Method createMethod = modelClass.getMethod("create", CubeDeformation.class);
            return (LayerDefinition) createMethod.invoke(null, CubeDeformation.NONE);
        } catch (NoSuchMethodException | IllegalAccessException | InvocationTargetException e) {
            return LayerDefinition.create(null, 0, 0);
        }
    }

    private static void invokeLayerMethod(int layerIndex, Map<LayerDefinition, ModelLayerLocation> layers, Identifier location, Class<? extends CustomArmorModel> modelClass) {
        try {
            Method createMethod = modelClass.getMethod("layer" + layerIndex, CubeDeformation.class);
            LayerDefinition definition = (LayerDefinition) createMethod.invoke(null, CubeDeformation.NONE);
            layers.put(definition, new ModelLayerLocation(location, "layer_" + layerIndex));
        } catch (NoSuchMethodException | IllegalAccessException | InvocationTargetException e) {
        }
    }

    public record ArmorModelData(ModelLayerLocation mainLayerLocation, List<ModelLayerLocation> layerLocations,
                                 Class<? extends CustomArmorModel> modelClass, boolean hasExtraLayers) {
    }
}