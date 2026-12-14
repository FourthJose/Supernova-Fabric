package star.fourthjose.supernova.mixin;

import net.minecraft.client.model.HumanoidModel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import net.minecraft.client.model.monster.zombie.ZombieModel;
import net.minecraft.client.renderer.entity.AbstractZombieRenderer;
import net.minecraft.client.renderer.entity.ArmorModelSet;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.state.ZombieRenderState;
import net.minecraft.world.entity.monster.zombie.Zombie;
import star.fourthjose.supernova.renderers.armor.CustomArmorRenderer;
import star.fourthjose.supernova.renderers.armor.layers.CustomArmorLayer;

@SuppressWarnings({"rawtypes", "unchecked"})
@Mixin(AbstractZombieRenderer.class)
public abstract class AbstractZombieRendererMixin<T extends Zombie, S extends ZombieRenderState, M extends ZombieModel<S>>
        extends HumanoidMobRenderer<T, S, M> {

    @Inject(method = "<init>", at = @At("RETURN"))
    private void onConstruct(EntityRendererProvider.Context context, HumanoidModel model, HumanoidModel babyModel, ArmorModelSet armorSet, ArmorModelSet babyArmorSet, CallbackInfo ci) {
        this.addLayer(new CustomArmorLayer((AbstractZombieRenderer) (Object) this, context, new CustomArmorRenderer()));
    }

    protected AbstractZombieRendererMixin(EntityRendererProvider.Context context, M adultModel, M babyModel) {
        super(context, adultModel, babyModel, 0.5F);
    }
}