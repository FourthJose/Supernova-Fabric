package star.fourthjose.supernova.renderers.armor.layers;

import java.util.Map;
import java.util.stream.Collectors;

import com.mojang.blaze3d.vertex.PoseStack;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.Equippable;
import org.jetbrains.annotations.Nullable;
import star.fourthjose.supernova.Supernova;
import star.fourthjose.supernova.data.records.AttachedCore;
import star.fourthjose.supernova.elements.extended.ExtendedLayer;
import star.fourthjose.supernova.elements.extended.item.equipment.CustomArmorItem;
import star.fourthjose.supernova.elements.extended.item.equipment.SpecialArmorItem;
import star.fourthjose.supernova.elements.extended.item.equipment.PowerableArmorItem;
import star.fourthjose.supernova.misc.ModelFactory;
import star.fourthjose.supernova.registries.LegacyArmorClientRegistry;
import star.fourthjose.supernova.renderers.armor.CustomArmorRenderer;
import star.fourthjose.supernova.registries.LegacyArmorClientRegistry.ArmorModelData;

@SuppressWarnings({ "unchecked", "rawtypes" }) @Deprecated
public class LegacyArmorLayer<S extends HumanoidRenderState, H extends HumanoidModel<S>, C extends HumanoidModel<S>>
        extends RenderLayer<S, H> {
    private final CustomArmorRenderer equipmentRenderer;
    private final EntityRendererProvider.Context context;

    public LegacyArmorLayer(RenderLayerParent<S, H> renderer, EntityRendererProvider.Context context,
                            CustomArmorRenderer equipmentRenderer) {
        super(renderer);
        this.context = context;
        this.equipmentRenderer = equipmentRenderer;
    }

    public static boolean shouldRender(ItemStack stack, EquipmentSlot slot) {
        Equippable equippable = stack.get(DataComponents.EQUIPPABLE);
        return equippable != null && stack.getItem() instanceof CustomArmorItem;
    }

    @Override
    public void submit(PoseStack pose, SubmitNodeCollector nodeCollector, int packedLight, S renderState,
                       float yRot, float xRot) {
        C headModel = this.getArmorModel(renderState.headEquipment);
        C chestModel = this.getArmorModel(renderState.chestEquipment);
        C legsModel = this.getArmorModel(renderState.legsEquipment);
        C feetModel = this.getArmorModel(renderState.feetEquipment);

        this.renderArmorPiece(pose, nodeCollector, renderState, renderState.headEquipment, EquipmentSlot.HEAD,
                packedLight, headModel);
        this.renderArmorPiece(pose, nodeCollector, renderState, renderState.chestEquipment, EquipmentSlot.CHEST,
                packedLight, chestModel);
        this.renderArmorPiece(pose, nodeCollector, renderState, renderState.legsEquipment, EquipmentSlot.LEGS,
                packedLight, legsModel);
        this.renderArmorPiece(pose, nodeCollector, renderState, renderState.feetEquipment, EquipmentSlot.FEET,
                packedLight, feetModel);
    }

    private void renderArmorPiece(PoseStack poseStack, SubmitNodeCollector nodeCollector, S renderState,
                                  ItemStack armorItem, EquipmentSlot slot, int packedLight, C model) {
        Equippable equippable = armorItem.get(DataComponents.EQUIPPABLE);
        if (equippable != null && shouldRender(armorItem, slot) && model != null) {
            CustomArmorItem customArmorItem = (CustomArmorItem) armorItem.getItem();
            ArmorModelData modelData = LegacyArmorClientRegistry.get(customArmorItem);
            if (modelData == null) {
                return;
            }

            model.setupAnim(renderState);
            this.setPartVisibility(model, slot);
            ExtendedLayer layer = this.getLayer(slot);
            this.equipmentRenderer.legacyRender(layer,
                    modelData.mainLayerLocation().model(), model, renderState, armorItem, poseStack,
                    nodeCollector, packedLight);

            AttachedCore attachedCore = armorItem.get(star.fourthjose.supernova.data.DataComponents.ATTACHED_CORE);
            if (customArmorItem instanceof PowerableArmorItem powerableArmorItem && attachedCore != null) {
                C coreModel = getCoreModel(armorItem);
                if (coreModel != null) {
                    coreModel.setupAnim(renderState);
                    this.setPartVisibility(coreModel, slot);
                    Identifier loc = PowerableArmorItem.obtainCoreTexture(armorItem, powerableArmorItem.getMaterial(),
                            attachedCore.getMaterial(), layer);
                    if (loc != null) {
                        this.equipmentRenderer.legacyRender(layer, loc, coreModel, renderState, armorItem, poseStack,
                                nodeCollector, packedLight);
                    }
                }
            }

            if (modelData.hasExtraLayers()) {
                Map<ModelLayerLocation, C> extraModels = getExtraLayerModels(armorItem);
                for (Map.Entry<ModelLayerLocation, C> entry : extraModels.entrySet()) {
                    entry.getValue().setupAnim(renderState);
                    this.setPartVisibility(entry.getValue(), slot);
                    this.equipmentRenderer.legacyRender(
                            layer, entry.getKey().model(), entry.getValue(), renderState, armorItem, poseStack, nodeCollector,
                            packedLight);
                }
            }
        }
    }

    protected void setPartVisibility(C model, EquipmentSlot slot) {
        model.head.visible = false;
        model.hat.visible = false;
        model.body.visible = false;
        model.rightArm.visible = false;
        model.leftArm.visible = false;
        model.rightLeg.visible = false;
        model.leftLeg.visible = false;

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
        if (stack.getItem() instanceof SpecialArmorItem specialArmorItem) {
            ArmorModelData modelData = LegacyArmorClientRegistry.get(specialArmorItem);
            if (modelData != null) {
                return (C) Supernova.getCollector().modelCache(modelData.mainLayerLocation(), key -> ModelFactory
                        .createModel(modelData.modelClass(), context.bakeLayer((ModelLayerLocation) key)));
            }
        }
        return null;
    }

    @SuppressWarnings("unchecked")
    private C getOrBakeModel(ArmorModelData modelData, ModelLayerLocation location) {
        return (C) Supernova.getCollector().modelCache(
                location,
                key -> ModelFactory.createModel(
                        modelData.modelClass(),
                        context.bakeLayer((ModelLayerLocation) key)
                )
        );
    }

    @Deprecated
    private @Nullable C getCoreModel(ItemStack stack) {
        if (stack.getItem() instanceof PowerableArmorItem powerArmorItem) {
            ArmorModelData modelData = LegacyArmorClientRegistry.get(powerArmorItem);
            if (modelData != null) {
                ModelLayerLocation coreLocation = modelData.layerLocations().get(powerArmorItem.coreLayer() - 1);
                return getOrBakeModel(modelData, coreLocation);
            }
        }
        return null;
    }

    private @Nullable C getAllLayersForModel(ItemStack stack) {
        if (stack.getItem() instanceof PowerableArmorItem powerArmorItem) {
            ArmorModelData modelData = LegacyArmorClientRegistry.get(powerArmorItem);
            if (modelData != null) {
                ModelLayerLocation coreLocation = modelData.layerLocations().get(powerArmorItem.coreLayer() - 1);
                return getOrBakeModel(modelData, coreLocation);
            }
        }
        return null;
    }

    @Deprecated
    private Map<ModelLayerLocation, C> getExtraLayerModels(ItemStack stack) {
        if (stack.getItem() instanceof CustomArmorItem customArmorItem) {
            ArmorModelData modelData = LegacyArmorClientRegistry.get(customArmorItem);
            if (modelData != null) {
                String coreLayerName = (customArmorItem instanceof PowerableArmorItem powerArmorItem)
                        ? "layer_" + powerArmorItem.coreLayer()
                        : null;

                return modelData.layerLocations().stream()
                        .filter(loc -> !loc.layer().equals(coreLayerName))
                        .collect(Collectors.toMap(
                                loc -> loc,
                                loc -> getOrBakeModel(modelData, loc)
                        ));
            }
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