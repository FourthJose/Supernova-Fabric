package net.fourthjose.supernova.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;

@Mixin(Attributes.class)
public class AttributesMixin {
	@Inject(method = "register", at = @At("HEAD"), cancellable = true)
	private static void changeForAtribute(String name, Attribute attribute,
			CallbackInfoReturnable<Holder<Attribute>> callback) {
		if (name.equals("armor")) {
			attribute = new RangedAttribute("attribute.name.armor", 0.0, 0.0, 4096.0).setSyncable(true);
			callback.setReturnValue(Registry.registerForHolder(BuiltInRegistries.ATTRIBUTE,
					ResourceLocation.withDefaultNamespace(name), attribute));
		}
	}
}
