package star.fourthjose.supernova.elements.extended.item.equipment;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import star.fourthjose.supernova.Supernova;
import star.fourthjose.supernova.data.ArmorMaterials;
import star.fourthjose.supernova.models.armor.CustomArmorModel;
import star.fourthjose.supernova.renderers.armor.layers.LayerDefinitionManager;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.equipment.ArmorType;

@SuppressWarnings("rawtypes")
public class CustomArmorItem extends Item {
	private static final String LAYER_TEXTURE_PATH = "textures/entity/equipment/custom/";
	private final ModelLayerLocation mainLayerLocation;
	private List<ModelLayerLocation> layerLocations;
	private final Class<? extends CustomArmorModel> modelClass;
	private final LayerDefinition mainLayer;
	private final Map<LayerDefinition, ModelLayerLocation> extraLayers;
	private final boolean hasExtraLayers;
	private final ItemAttributeModifiers defaultModifiers;
	private final ArmorType armorType;

	public CustomArmorItem(ArmorMaterials material, ArmorType armorType, Item.Properties properties,
			Class<? extends CustomArmorModel> modelClass) {
		super(material.humanoidProperties(properties, armorType));
		this.armorType = armorType;
		this.defaultModifiers = material.humanoidModifiers(armorType);
		this.mainLayerLocation = new ModelLayerLocation(
				ResourceLocation.fromNamespaceAndPath(Supernova.ID,
						LAYER_TEXTURE_PATH + material.getName() + "/" + armorType.getSerializedName() + ".png"),
				"main");
		this.modelClass = modelClass;
		this.mainLayer = invokeMainLayerMethod();
		this.extraLayers = generateLayers(material, armorType);
		this.hasExtraLayers = !this.extraLayers.isEmpty();
		this.layerLocations = List.copyOf(this.extraLayers.values());

		loadLayers();
	}

	protected Map<LayerDefinition, ModelLayerLocation> generateLayers(ArmorMaterials material, ArmorType armorType) {
		Map<LayerDefinition, ModelLayerLocation> layers = new HashMap<>();
		for (int i = 1; i <= 5; i++) {
			ResourceLocation location = ResourceLocation.fromNamespaceAndPath(Supernova.ID,
					LAYER_TEXTURE_PATH + material.getName() + "/" + armorType.getSerializedName() + "_layers" + i
							+ ".png");
			invokeLayerMethod(i, layers, location);
		}
		return layers;
	}

	private LayerDefinition invokeMainLayerMethod() {
		try {
			Method createMethod = this.modelClass.getMethod("create", CubeDeformation.class);
			return (LayerDefinition) createMethod.invoke(null, CubeDeformation.NONE);
		} catch (NoSuchMethodException | IllegalAccessException | InvocationTargetException e) {
			return LayerDefinition.create(null, 0, 0);
		}
	}

	private void invokeLayerMethod(int layerIndex, Map<LayerDefinition, ModelLayerLocation> layers,
			ResourceLocation location) {
		try {
			Method createMethod = this.modelClass.getMethod("layer" + layerIndex, CubeDeformation.class);
			LayerDefinition definition = (LayerDefinition) createMethod.invoke(null, CubeDeformation.NONE);
			layers.put(definition, new ModelLayerLocation(location, "layer_" + layerIndex));
		} catch (NoSuchMethodException | IllegalAccessException | InvocationTargetException e) {
		}
	}

	public boolean hasExtraLayers() {
		return this.hasExtraLayers;
	}

	public ItemAttributeModifiers defaultModifiers() {
		return this.defaultModifiers;
	}

	public ModelLayerLocation getMainLayerLocation() {
		return this.mainLayerLocation;
	}

	public List<ModelLayerLocation> getLayerLocations() {
		return this.layerLocations;
	}

	public ArmorType getArmorType() {
		return this.armorType;
	}

	private void loadLayers() {
		LayerDefinitionManager.addLayer(this.mainLayerLocation, this.mainLayer);
		this.extraLayers.forEach((layer, location) -> LayerDefinitionManager.addLayer(location, layer));
	}

	public Class<? extends CustomArmorModel> getModelClass() {
		return this.modelClass;
	}
}