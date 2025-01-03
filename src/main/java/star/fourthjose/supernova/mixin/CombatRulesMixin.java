package star.fourthjose.supernova.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Debug;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.ref.LocalFloatRef;

import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.CombatRules;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import star.fourthjose.supernova.Supernova;

@Debug(export = true)
@Mixin(CombatRules.class)
public class CombatRulesMixin {
	@Inject(method = "getDamageAfterAbsorb(Lnet/minecraft/world/entity/LivingEntity;FLnet/minecraft/world/damagesource/DamageSource;FF)F", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/damagesource/DamageSource;getWeaponItem()Lnet/minecraft/world/item/ItemStack;"))
	private static void changeDamageSystem(LivingEntity entity, float damage, DamageSource damageSource,
			float armorValue, float armorToughness, CallbackInfoReturnable<Float> callback,
			@Local(ordinal = 3) LocalFloatRef f,
			@Local(ordinal = 4) LocalFloatRef f1, @Local(ordinal = 5) LocalFloatRef f2) {
		Supernova.LOGGER.info("Damage: " + damage);
		f1.set(Mth.clamp(armorValue - damage / f.get(), armorValue * 0.2F, 25.0F));
		f2.set((float) Math.min(f1.get() / 25.0D,
				1.0D - (22000.0D / (5.0D + armorToughness / 20.0D)) * Math.pow(armorValue + 100.0D, -2.0D)));
	}
}
