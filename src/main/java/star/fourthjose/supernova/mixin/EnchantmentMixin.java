package star.fourthjose.supernova.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.item.enchantment.Enchantment;
import star.fourthjose.supernova.misc.RomanNumeralConverter;

@Mixin(Enchantment.class)
public class EnchantmentMixin {

    @Redirect(method = "getFullname", at = @At(value = "INVOKE", target = "Lnet/minecraft/network/chat/MutableComponent;append(Lnet/minecraft/network/chat/Component;)Lnet/minecraft/network/chat/MutableComponent;", ordinal = 1))
    private static MutableComponent modifyEnchantment(MutableComponent original, Component component, Holder<Enchantment> enchantment, int level) {
        original.append(new RomanNumeralConverter().ToRoman(level));
        return original;
    }
}