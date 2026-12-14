package star.fourthjose.supernova.mixin;

import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.ArmorModelSet;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import net.minecraft.client.model.monster.skeleton.SkeletonModel;
import net.minecraft.client.renderer.entity.AbstractSkeletonRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.state.SkeletonRenderState;
import net.minecraft.world.entity.monster.skeleton.AbstractSkeleton;
import star.fourthjose.supernova.renderers.armor.CustomArmorRenderer;
import star.fourthjose.supernova.renderers.armor.layers.CustomArmorLayer;

@SuppressWarnings({"rawtypes", "unchecked"})
@Mixin(AbstractSkeletonRenderer.class)
public abstract class AbstractSkeletonRendererMixin<T extends AbstractSkeleton, S extends SkeletonRenderState> extends HumanoidMobRenderer<T, S, SkeletonModel<S>> {

    @Inject(method = "<init>", at = @At("RETURN"))
    private void onConstruct(EntityRendererProvider.Context context, ModelLayerLocation body, ArmorModelSet armorSet, CallbackInfo ci) {
        this.addLayer(new CustomArmorLayer((AbstractSkeletonRenderer) (Object) this, context, new CustomArmorRenderer()));
    }

    public AbstractSkeletonRendererMixin(EntityRendererProvider.Context context, SkeletonModel<S> model) {
        super(context, model, 0.5F);
    }
}