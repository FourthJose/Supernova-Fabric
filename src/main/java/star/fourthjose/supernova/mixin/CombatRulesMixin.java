package star.fourthjose.supernova.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.ref.LocalFloatRef;

import net.minecraft.world.damagesource.CombatRules;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;

@Mixin(CombatRules.class)
public class CombatRulesMixin {
    @WrapOperation(
            method = "getDamageAfterAbsorb(Lnet/minecraft/world/entity/LivingEntity;FLnet/minecraft/world/damagesource/DamageSource;FF)F",
            at = @At(value = "INVOKE", target = "Ljava/lang/Math;clamp(FFF)F", ordinal = 0))
    private static float clampArmorSafely(float value, float min, float max, Operation<Float> original) {
        return original.call(value, Math.min(min, 25.0F), 25.0F);
    }

    @Inject(
            method = "getDamageAfterAbsorb(Lnet/minecraft/world/entity/LivingEntity;FLnet/minecraft/world/damagesource/DamageSource;FF)F",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/damagesource/DamageSource;getWeaponItem()Lnet/minecraft/world/item/ItemStack;"))
    private static void changeDamageSystem(LivingEntity entity, float damage, DamageSource damageSource,
                                           float armorValue, float armorToughness, CallbackInfoReturnable<Float> callback,
                                           @Local(ordinal = 4) float f1,
                                           @Local(ordinal = 5) LocalFloatRef f2) {
        f2.set((float) Math.min(f1 / 25.0D,
                1.0D - (22000.0D / (5.0D + armorToughness / 20.0D)) * Math.pow(armorValue + 100.0D, -2.0D)));
    }
}