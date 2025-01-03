package star.fourthjose.supernova.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import star.fourthjose.supernova.renderers.armor.CustomArmorRenderer;
import star.fourthjose.supernova.renderers.armor.layers.CustomArmorLayer;
import net.minecraft.client.model.SkeletonModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.AbstractSkeletonRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.state.SkeletonRenderState;
import net.minecraft.world.entity.monster.AbstractSkeleton;

@SuppressWarnings({ "rawtypes", "unchecked" })
@Mixin(AbstractSkeletonRenderer.class)
public abstract class AbstractSkeletonRendererMixin<T extends AbstractSkeleton, S extends SkeletonRenderState>
		extends HumanoidMobRenderer<T, S, SkeletonModel<S>> {
	@Inject(method = "<init>(Lnet/minecraft/client/renderer/entity/EntityRendererProvider$Context;Lnet/minecraft/client/model/geom/ModelLayerLocation;Lnet/minecraft/client/model/geom/ModelLayerLocation;Lnet/minecraft/client/model/SkeletonModel;)V", at = @At(value = "RETURN"))
	private void onConstruct(EntityRendererProvider.Context context, ModelLayerLocation skeletonLayer,
			ModelLayerLocation innerModelLayer, SkeletonModel<S> model, CallbackInfo ci) {
		this.addLayer(new CustomArmorLayer((AbstractSkeletonRenderer) (Object) this, context, new CustomArmorRenderer()));
	}

	public AbstractSkeletonRendererMixin(EntityRendererProvider.Context context, ModelLayerLocation skeletonLayer,
			ModelLayerLocation innerModelLayer, SkeletonModel<S> model) {
		super(context, model, 0.5F);
	}
}
