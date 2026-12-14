package star.fourthjose.supernova.renderers.armor;

import org.jspecify.annotations.Nullable;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import star.fourthjose.supernova.elements.extended.ExtendedLayer;

public class CustomArmorRenderer {
    public CustomArmorRenderer() {
    }

    @Deprecated
    public <S extends HumanoidRenderState> void legacyRender(ExtendedLayer layerType, Identifier textureLocation,
                                                             Model<? super S> armorModel, S renderState, ItemStack item, PoseStack poseStack,
                                                             SubmitNodeCollector nodeCollector, int packedLight) {
        this.legacyRender(layerType, textureLocation, armorModel, renderState, item, poseStack, nodeCollector,
                packedLight, null);
    }

    @Deprecated
    public <S extends HumanoidRenderState> void legacyRender(ExtendedLayer layerType, Identifier textureLocation,
                                                             Model<? super S> armorModel, S renderState, ItemStack item, PoseStack poseStack,
                                                             SubmitNodeCollector nodeCollector, int packedLight, @Nullable Identifier playerTexture) {
        nodeCollector.submitModel(
                armorModel,
                renderState,
                poseStack,
                RenderTypes.armorCutoutNoCull(textureLocation),
                packedLight,
                OverlayTexture.NO_OVERLAY,
                renderState.outlineColor);

        if (item.hasFoil()) {
            nodeCollector.order(1).submitModel(
                    armorModel,
                    renderState,
                    poseStack,
                    RenderTypes.armorCutoutNoCullGlint(textureLocation),
                    packedLight,
                    OverlayTexture.NO_OVERLAY,
                    0);
        }
    }

    public <S extends HumanoidRenderState> void renderLayer(Identifier textureLocation, Model<? super S> model, S renderState,
                                                             boolean hasFoil, PoseStack poseStack, SubmitNodeCollector nodeCollector,
                                                             int packedLight) {
        nodeCollector.submitModel(
                model,
                renderState,
                poseStack,
                RenderTypes.armorCutoutNoCull(textureLocation),
                packedLight,
                OverlayTexture.NO_OVERLAY,
                renderState.outlineColor);

        if (hasFoil) {
            nodeCollector.order(1).submitModel(
                    model,
                    renderState,
                    poseStack,
                    RenderTypes.armorCutoutNoCullGlint(textureLocation),
                    packedLight,
                    OverlayTexture.NO_OVERLAY,
                    0);
        }
    }
}