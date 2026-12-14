package star.fourthjose.supernova.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;

@Mixin(Attributes.class)
public class AttributesMixin {
    @Inject(method = "register", at = @At("HEAD"), cancellable = true)
    private static void changeForAttribute(String name, Attribute attribute,
                                           CallbackInfoReturnable<Holder<Attribute>> callback) {
        Attribute custom = switch (name) {
            case "armor" -> new RangedAttribute("attribute.name.armor", 0.0, 0.0, 50000.0).setSyncable(true);
            case "max_health" -> new RangedAttribute("attribute.name.max_health", 20.0, 1.0, 10000000.0).setSyncable(true);
            case "armor_toughness" -> new RangedAttribute("attribute.name.armor_toughness", 0.0, 0.0, 20.0).setSyncable(true);
            case "attack_damage" -> new RangedAttribute("attribute.name.attack_damage", 2.0, 0.0, 20000000.0);
            default -> null;
        };

        if (custom != null) {
            callback.setReturnValue(Registry.registerForHolder(
                    BuiltInRegistries.ATTRIBUTE,
                    Identifier.withDefaultNamespace(name),
                    custom));
        }
    }
}