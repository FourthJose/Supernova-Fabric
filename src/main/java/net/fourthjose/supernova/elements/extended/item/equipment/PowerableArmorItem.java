package net.fourthjose.supernova.elements.extended.item.equipment;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

import net.fourthjose.supernova.Supernova;
import net.fourthjose.supernova.data.ArmorMaterials;
import net.fourthjose.supernova.data.CoreMaterial;
import net.fourthjose.supernova.data.DataComponents;
import net.fourthjose.supernova.data.records.AttachedCore;
import net.fourthjose.supernova.elements.extended.ExtendedLayer;
import net.fourthjose.supernova.models.armor.CustomArmorModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.ArmorType;

@SuppressWarnings("rawtypes")
public class PowerableArmorItem extends CustomArmorItem {
	private static final String LAYER_TEXTURE_PATH = "textures/entity/equipment/custom/";
	private static final String CORE_LAYER_PATH = "core_layer";
	private final int coreLayer;
	private final ArmorMaterials material;

	public PowerableArmorItem(ArmorMaterials material, ArmorType armorType, Item.Properties properties,
			Class<? extends CustomArmorModel> modelClass, int coreLayer) {
		super(material, armorType, properties, modelClass);
		this.coreLayer = coreLayer;
		this.material = material;
	}

	public static ResourceLocation obtainCoreTexture(ItemStack stack, ArmorMaterials armorMaterial, CoreMaterial material, ExtendedLayer layer) {
		AttachedCore core = stack.get(DataComponents.ATTACHED_CORE.get());
		if (core != null) {
			return ResourceLocation.fromNamespaceAndPath(Supernova.ID,
					LAYER_TEXTURE_PATH + armorMaterial.getName() + "/cores_" + layer.getId() + "/" + core.getMaterialName() + ".png");
		}
		return null;
	}

	public final ArmorMaterials getMaterial() {
		return this.material;
	}

	public final int coreLayer() {
		return this.coreLayer;
	}

	@Override
	protected Map<LayerDefinition, ModelLayerLocation> generateLayers(ArmorMaterials material, ArmorType armorType) {
		Map<LayerDefinition, ModelLayerLocation> layers = new HashMap<>();
		for (int i = 1; i <= 5; i++) {
			ResourceLocation location = i == coreLayer
					? ResourceLocation.fromNamespaceAndPath(Supernova.ID, CORE_LAYER_PATH)
					: ResourceLocation.fromNamespaceAndPath(Supernova.ID, LAYER_TEXTURE_PATH + material.getName() + "/"
							+ armorType.getSerializedName() + "_layers" + i + ".png");

			invokeLayerMethod(i, layers, location);
		}
		return layers;
	}

	private void invokeLayerMethod(int layerIndex, Map<LayerDefinition, ModelLayerLocation> layers,
			ResourceLocation location) {
		try {
			Method createMethod = this.getModelClass().getMethod("layer" + layerIndex, CubeDeformation.class);
			LayerDefinition definition = (LayerDefinition) createMethod.invoke(null, CubeDeformation.NONE);
			layers.put(definition, new ModelLayerLocation(location, "layer_" + layerIndex));
		} catch (NoSuchMethodException | IllegalAccessException | InvocationTargetException e) {
		}
	}
}