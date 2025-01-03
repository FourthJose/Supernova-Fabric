package star.fourthjose.supernova.renderers.armor.layers;

import java.util.Map;
import java.util.stream.Collectors;

import com.mojang.blaze3d.vertex.PoseStack;

import star.fourthjose.supernova.Supernova;
import star.fourthjose.supernova.data.records.AttachedCore;
import star.fourthjose.supernova.elements.extended.ExtendedLayer;
import star.fourthjose.supernova.elements.extended.item.equipment.CustomArmorItem;
import star.fourthjose.supernova.elements.extended.item.equipment.PowerableArmorItem;
import star.fourthjose.supernova.misc.ModelFactory;
import star.fourthjose.supernova.renderers.armor.CustomArmorRenderer;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.Equippable;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

@SuppressWarnings({ "unchecked", "rawtypes" })
@OnlyIn(Dist.CLIENT)
public class CustomArmorLayer<S extends HumanoidRenderState, H extends HumanoidModel<S>, C extends HumanoidModel<S>>
		extends RenderLayer<S, H> {
	private final CustomArmorRenderer equipmentRenderer;
	private final EntityRendererProvider.Context context;

	public CustomArmorLayer(RenderLayerParent<S, H> renderer, EntityRendererProvider.Context context,
			CustomArmorRenderer equipmentRenderer) {
		super(renderer);
		this.context = context;
		this.equipmentRenderer = equipmentRenderer;
	}

	public static boolean shouldRender(ItemStack stack, EquipmentSlot slot) {
		Equippable equippable = (Equippable) stack.get(DataComponents.EQUIPPABLE);
		return equippable != null && stack.getItem() instanceof CustomArmorItem;
	}

	@Override
	public void render(PoseStack pose, MultiBufferSource bufferSource, int packedLight, S renderState,
			float var5, float var6) {
		C headModel = this.getArmorModel(renderState.headEquipment);
		C chestModel = this.getArmorModel(renderState.chestEquipment);
		C legsModel = this.getArmorModel(renderState.legsEquipment);
		C feetModel = this.getArmorModel(renderState.feetEquipment);

		this.renderArmorPiece(pose, bufferSource, renderState.headEquipment, EquipmentSlot.HEAD, packedLight,
				headModel);
		this.renderArmorPiece(pose, bufferSource, renderState.chestEquipment, EquipmentSlot.CHEST, packedLight,
				chestModel);
		this.renderArmorPiece(pose, bufferSource, renderState.legsEquipment, EquipmentSlot.LEGS, packedLight,
				legsModel);
		this.renderArmorPiece(pose, bufferSource, renderState.feetEquipment, EquipmentSlot.FEET, packedLight,
				feetModel);
	}

	private void renderArmorPiece(PoseStack poseStack, MultiBufferSource bufferSource, ItemStack armorItem,
			EquipmentSlot slot, int packedLight, C model) {
		Equippable equippable = (Equippable) armorItem.get(DataComponents.EQUIPPABLE);
		if (equippable != null && shouldRender(armorItem, slot)) {
			((HumanoidModel) this.getParentModel()).copyPropertiesTo(model);
			this.setPartVisibility(model, slot);
			ExtendedLayer layer = this.getLayer(slot);
			this.equipmentRenderer.renderLayer(layer,
					((CustomArmorItem) armorItem.getItem()).getMainLayerLocation().model(), model, armorItem, poseStack,
					bufferSource,
					packedLight);

			AttachedCore attachedCore = armorItem.get(star.fourthjose.supernova.data.DataComponents.ATTACHED_CORE.get());
			if (armorItem.getItem() instanceof PowerableArmorItem powerableArmorItem && attachedCore != null) {
				C coreModel = getCoreModel(armorItem);
				((HumanoidModel) this.getParentModel()).copyPropertiesTo(coreModel);
				this.setPartVisibility(coreModel, slot);
				ResourceLocation loc = PowerableArmorItem.obtainCoreTexture(armorItem, powerableArmorItem.getMaterial(),
						attachedCore.getMaterial(), layer);
				if (loc != null) {
					this.equipmentRenderer.renderLayer(layer, loc, coreModel, armorItem, poseStack,
							bufferSource, packedLight);
				}
			}

			if (((CustomArmorItem) armorItem.getItem()).hasExtraLayers()) {
				Map<ModelLayerLocation, C> extraModels = getExtraLayerModels(armorItem);
				for (Map.Entry<ModelLayerLocation, C> entry : extraModels.entrySet()) {
					((HumanoidModel) this.getParentModel()).copyPropertiesTo(entry.getValue());
					this.setPartVisibility(entry.getValue(), slot);
					this.equipmentRenderer.renderLayer(
							layer, entry.getKey().model(), entry.getValue(), armorItem, poseStack, bufferSource,
							packedLight);
				}
			}
		}
	}

	protected void setPartVisibility(C model, EquipmentSlot slot) {
		model.setAllVisible(false);
		switch (slot) {
			case HEAD -> {
				model.head.visible = true;
				model.hat.visible = true;
			}
			case CHEST -> {
				model.body.visible = true;
				model.rightArm.visible = true;
				model.leftArm.visible = true;
			}
			case LEGS -> {
				model.body.visible = true;
				model.rightLeg.visible = true;
				model.leftLeg.visible = true;
			}
			case FEET -> {
				model.rightLeg.visible = true;
				model.leftLeg.visible = true;
			}
			default -> {
			}
		}
	}

	private C getArmorModel(ItemStack stack) {
		if (stack.getItem() instanceof CustomArmorItem customArmorItem) {
			return (C) Supernova.getCollector().modelCache(customArmorItem.getMainLayerLocation(), key -> ModelFactory
					.createModel(customArmorItem.getModelClass(), context.bakeLayer((ModelLayerLocation) key)));
		}
		return null;
	}

	private C getCoreModel(ItemStack stack) {
		if (stack.getItem() instanceof PowerableArmorItem powerArmorItem) {
			return (C) Supernova.getCollector().modelCache(
					powerArmorItem.getLayerLocations().get(powerArmorItem.coreLayer() - 1),
					key -> ModelFactory.createModel(powerArmorItem.getModelClass(),
							context.bakeLayer((ModelLayerLocation) key)));
		}
		return null;
	}

	private Map<ModelLayerLocation, C> getExtraLayerModels(ItemStack stack) {
		if (stack.getItem() instanceof CustomArmorItem customArmorItem) {
			return (Map<ModelLayerLocation, C>) customArmorItem.getLayerLocations().stream()
					.filter(layerLocation -> !(stack.getItem() instanceof PowerableArmorItem powerArmorItem
							&& layerLocation.layer().equals("layer_" + powerArmorItem.coreLayer())))
					.collect(Collectors.toMap(
							layerLocation -> layerLocation,
							layerLocation -> (C) Supernova.getCollector().modelCache(
									layerLocation,
									key -> ModelFactory.createModel(customArmorItem.getModelClass(),
											context.bakeLayer((ModelLayerLocation) key)))));
		}
		return Map.of();
	}

	private ExtendedLayer getLayer(EquipmentSlot slot) {
		return switch (slot) {
			case HEAD -> ExtendedLayer.HELMET;
			case CHEST -> ExtendedLayer.CHESTPLATE;
			case LEGS -> ExtendedLayer.LEGGINGS;
			case FEET -> ExtendedLayer.BOOTS;
			default -> null;
		};
	}
}
