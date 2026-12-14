package star.fourthjose.supernova.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import star.fourthjose.supernova.renderers.armor.CustomArmorRenderer;
import star.fourthjose.supernova.renderers.armor.layers.CustomArmorLayer;

@SuppressWarnings({ "unchecked", "rawtypes" })
@Mixin(AvatarRenderer.class)
public abstract class AvatarRendererMixin
        extends LivingEntityRenderer<AbstractClientPlayer, AvatarRenderState, PlayerModel> {

    @Inject(method = "<init>", at = @At("RETURN"))
    private void onConstruct(EntityRendererProvider.Context context, boolean useSlimModel, CallbackInfo ci) {
        this.addLayer(new CustomArmorLayer((AvatarRenderer) (Object) this, context, new CustomArmorRenderer()));
    }

    public AvatarRendererMixin(EntityRendererProvider.Context context, boolean useSlimModel) {
        super(context, new PlayerModel(context.bakeLayer(useSlimModel ? ModelLayers.PLAYER_SLIM : ModelLayers.PLAYER),
                useSlimModel), 0.5F);
    }
}