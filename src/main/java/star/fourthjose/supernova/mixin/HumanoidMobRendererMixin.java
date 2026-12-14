package star.fourthjose.supernova.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.llamalad7.mixinextras.sugar.Local;

import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import star.fourthjose.supernova.renderers.armor.layers.CustomArmorLayer;

@Mixin(HumanoidMobRenderer.class)
public class HumanoidMobRendererMixin {
    @Inject(method = "getEquipmentIfRenderable", at = @At("RETURN"), cancellable = true)
    private static void addCustomArmorCriteria(LivingEntity entity, EquipmentSlot slot,
                                               CallbackInfoReturnable<ItemStack> callback, @Local ItemStack stack) {
        if (callback.getReturnValue().isEmpty() && CustomArmorLayer.shouldRender(stack, slot)) {
            callback.setReturnValue(stack.copy());
        }
    }
}