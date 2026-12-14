package star.fourthjose.supernova.renderers.armor.layers;

import java.util.function.Function;

import com.mojang.blaze3d.vertex.PoseStack;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.Equippable;
import star.fourthjose.supernova.Supernova;
import star.fourthjose.supernova.elements.extended.item.AttachableItem;
import star.fourthjose.supernova.elements.extended.item.equipment.CustomArmorItem;
import star.fourthjose.supernova.elements.extended.item.equipment.SpecialArmorItem;
import star.fourthjose.supernova.registries.ArmorClientRegistry;
import star.fourthjose.supernova.renderers.armor.CustomArmorRenderer;

@SuppressWarnings({ "unchecked", "rawtypes" })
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
        Equippable equippable = stack.get(DataComponents.EQUIPPABLE);
        return equippable != null && equippable.slot() == slot && stack.getItem() instanceof CustomArmorItem;
    }

    @Override
    public void submit(PoseStack pose, SubmitNodeCollector nodeCollector, int packedLight, S renderState,
                       float yRot, float xRot) {
        renderArmorPiece(pose, nodeCollector, renderState, renderState.headEquipment, EquipmentSlot.HEAD, packedLight);
        renderArmorPiece(pose, nodeCollector, renderState, renderState.chestEquipment, EquipmentSlot.CHEST, packedLight);
        renderArmorPiece(pose, nodeCollector, renderState, renderState.legsEquipment, EquipmentSlot.LEGS, packedLight);
        renderArmorPiece(pose, nodeCollector, renderState, renderState.feetEquipment, EquipmentSlot.FEET, packedLight);
    }

    private void renderArmorPiece(PoseStack poseStack, SubmitNodeCollector nodeCollector, S renderState,
                                  ItemStack armorStack, EquipmentSlot slot, int packedLight) {
        if (!shouldRender(armorStack, slot)) {
            return;
        }

        CustomArmorItem customArmor = (CustomArmorItem) armorStack.getItem();
        ArmorClientRegistry.ArmorVisual armorVisual = ArmorClientRegistry.getArmor(customArmor);
        if (armorVisual == null) {
            return;
        }

        C baseModel = getOrBakeModel(armorVisual.layerLocation(), armorVisual.modelFactory());
        baseModel.setupAnim(renderState);
        setPartVisibility(baseModel, slot);
        equipmentRenderer.renderLayer(
                armorVisual.texture(), baseModel, renderState, armorStack.hasFoil(),
                poseStack, nodeCollector, packedLight);

        if (customArmor instanceof SpecialArmorItem) {
            EquipmentSlotGroup slotGroup = EquipmentSlotGroup.bySlot(slot);
            for (ItemStack attachableStack : SpecialArmorItem.layerItems(armorStack)) {
                if (!(attachableStack.getItem() instanceof AttachableItem attachable)) {
                    continue;
                }
                if (!attachable.getSlots().contains(slotGroup)) {
                    continue;
                }

                ArmorClientRegistry.AttachableVisual visual = ArmorClientRegistry.getAttachable(customArmor, attachable);
                if (visual == null) {
                    continue;
                }

                C attachableModel = getOrBakeModel(visual.layerLocation(), visual.modelFactory());
                attachableModel.setupAnim(renderState);
                setPartVisibility(attachableModel, slot);

                Identifier texture = visual.textureResolver().resolve(attachableStack, armorStack, slot);
                if (texture == null) {
                    continue;
                }
                boolean hasFoil = armorStack.hasFoil() || attachableStack.hasFoil();

                equipmentRenderer.renderLayer(
                        texture, attachableModel, renderState, hasFoil,
                        poseStack, nodeCollector, packedLight);
            }
        }
    }

    @SuppressWarnings("unchecked")
    private C getOrBakeModel(ModelLayerLocation location, Function<ModelPart, ? extends HumanoidModel<?>> factory) {
        return (C) Supernova.getCollector().modelCache(
                location,
                key -> factory.apply(context.bakeLayer((ModelLayerLocation) key)));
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
}