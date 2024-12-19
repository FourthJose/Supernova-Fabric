package net.fourthjose.supernova.renderers.armor;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import javax.annotation.Nullable;

import net.fourthjose.supernova.elements.extended.ExtendedLayer;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class CustomArmorRenderer {
	public CustomArmorRenderer() {
	}

	public void renderLayer(ExtendedLayer layerType, ResourceLocation textureLocation,
			Model armorModel, ItemStack item, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight) {
		this.renderLayer(layerType, textureLocation, armorModel, item, poseStack, bufferSource, packedLight,
				(ResourceLocation) null);
	}

	public void renderLayer(ExtendedLayer layerType, ResourceLocation textureLocation,
			Model armorModel, ItemStack item, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight,
			@Nullable ResourceLocation playerTexture) {
		boolean flag = item.hasFoil();
		VertexConsumer vertexconsumer = ItemRenderer.getArmorFoilBuffer(bufferSource,
				RenderType.armorCutoutNoCull(textureLocation), flag);
		armorModel.renderToBuffer(poseStack, vertexconsumer, packedLight, OverlayTexture.NO_OVERLAY, -1);
		flag = false;
	}
}
