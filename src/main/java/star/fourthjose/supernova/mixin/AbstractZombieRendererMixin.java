package star.fourthjose.supernova.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import star.fourthjose.supernova.renderers.armor.CustomArmorRenderer;
import star.fourthjose.supernova.renderers.armor.layers.CustomArmorLayer;
import net.minecraft.client.model.ZombieModel;
import net.minecraft.client.renderer.entity.AbstractZombieRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.state.ZombieRenderState;
import net.minecraft.world.entity.monster.Zombie;

@SuppressWarnings({ "rawtypes", "unchecked" })
@Mixin(AbstractZombieRenderer.class)
public abstract class AbstractZombieRendererMixin<T extends Zombie, S extends ZombieRenderState, M extends ZombieModel<S>>
		extends HumanoidMobRenderer<T, S, M> {
	@Inject(method = "<init>", at = @At(value = "RETURN"))
	private void onConstruct(EntityRendererProvider.Context context, M adultModel, M babyModel, M innerModel,
			M outerModel, M innerModelBaby, M outerModelBaby, CallbackInfo ci) {
		this.addLayer(new CustomArmorLayer((AbstractZombieRenderer) (Object) this, context, new CustomArmorRenderer()));
	}

	protected AbstractZombieRendererMixin(EntityRendererProvider.Context context, M adultModel, M babyModel,
			M innerModel, M outerModel, M innerModelBaby, M outerModelBaby) {
		super(context, adultModel, babyModel, 0.5F);
	}
}
