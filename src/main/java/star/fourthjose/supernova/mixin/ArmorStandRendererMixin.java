package star.fourthjose.supernova.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import star.fourthjose.supernova.renderers.armor.CustomArmorRenderer;
import star.fourthjose.supernova.renderers.armor.layers.CustomArmorLayer;
import net.minecraft.client.model.ArmorStandArmorModel;
import net.minecraft.client.model.ArmorStandModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.ArmorStandRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.ArmorStandRenderState;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

@SuppressWarnings({ "unchecked", "rawtypes" })
@Mixin(ArmorStandRenderer.class)
@OnlyIn(Dist.CLIENT)
public class ArmorStandRendererMixin
		extends LivingEntityRenderer<ArmorStand, ArmorStandRenderState, ArmorStandArmorModel> {
	@Inject(method = "<init>", at = @At(value = "RETURN"))
	private void onConstruct(EntityRendererProvider.Context context, CallbackInfo ci) {
		this.addLayer(new CustomArmorLayer((ArmorStandRenderer) (Object) this, context, new CustomArmorRenderer()));
	}

	public ArmorStandRendererMixin(EntityRendererProvider.Context context) {
		super(context, new ArmorStandModel(context.bakeLayer(ModelLayers.ARMOR_STAND)), 0.0F);
	}

	@Shadow
	public ResourceLocation getTextureLocation(ArmorStandRenderState arg0) {
		return null;
	}

	@Shadow
	public ArmorStandRenderState createRenderState() {
		return null;
	}
}
