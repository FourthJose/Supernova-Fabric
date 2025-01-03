package star.fourthjose.supernova.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import star.fourthjose.supernova.renderers.armor.CustomArmorRenderer;
import star.fourthjose.supernova.renderers.armor.layers.CustomArmorLayer;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.client.renderer.entity.state.PlayerRenderState;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

@SuppressWarnings({ "unchecked", "rawtypes" })
@Mixin(PlayerRenderer.class)
@OnlyIn(Dist.CLIENT)
public class PlayerRendererMixin extends LivingEntityRenderer<AbstractClientPlayer, PlayerRenderState, PlayerModel> {
	@Inject(method = "<init>", at = @At(value = "RETURN"))
	private void onConstruct(EntityRendererProvider.Context context, boolean useSlimModel, CallbackInfo ci) {
		this.addLayer(new CustomArmorLayer((PlayerRenderer) (Object) this, context, new CustomArmorRenderer()));
	}

	public PlayerRendererMixin(EntityRendererProvider.Context context, boolean useSlimModel) {
		super(context, new PlayerModel(context.bakeLayer(useSlimModel ? ModelLayers.PLAYER_SLIM : ModelLayers.PLAYER),
				useSlimModel), 0.5F);
	}

	@Shadow
	public ResourceLocation getTextureLocation(PlayerRenderState arg0) {
		return null;
	}

	@Shadow
	public PlayerRenderState createRenderState() {
		return null;
	}
}
