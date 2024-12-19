package net.fourthjose.supernova.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

import net.fourthjose.supernova.renderers.armor.layers.CustomArmorLayer;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

@Mixin(HumanoidMobRenderer.class)
public class HumanoidMobRendererMixin {
	@Inject(method = "getEquipmentIfRenderable", at = @At("RETURN"), locals = LocalCapture.CAPTURE_FAILSOFT, cancellable = true)
	private static void addCustomArmorCriteria(LivingEntity entity, EquipmentSlot slot,
			CallbackInfoReturnable<ItemStack> callback, ItemStack stack) {
			if (CustomArmorLayer.shouldRender(stack, slot)) {
				callback.setReturnValue(stack.copy());
			}
	}
}
