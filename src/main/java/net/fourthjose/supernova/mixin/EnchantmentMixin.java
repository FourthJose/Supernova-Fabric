package net.fourthjose.supernova.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

import net.fourthjose.supernova.misc.RomanNumeralConverter;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentUtils;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.tags.EnchantmentTags;
import net.minecraft.world.item.enchantment.Enchantment;

@Mixin(Enchantment.class)
public class EnchantmentMixin {

	/**
	 * @param enchantment The enchantment holder
	 * @param level       The level of the enchantment
	 * @return The {@code mutablecomponent} (display in GUI) of the enchantment
	 * @reason Add all the roman numerals to enchantments
	 * @author FourthJose
	 */
	@Overwrite
	public static Component getFullname(Holder<Enchantment> enchantment, int level) {
		MutableComponent mutablecomponent = ((Enchantment) enchantment.value()).description().copy();
		if (enchantment.is(EnchantmentTags.CURSE)) {
			ComponentUtils.mergeStyles(mutablecomponent, Style.EMPTY.withColor(ChatFormatting.RED));
		} else {
			ComponentUtils.mergeStyles(mutablecomponent, Style.EMPTY.withColor(ChatFormatting.GRAY));
		}

		if (level != 1 || ((Enchantment) enchantment.value()).getMaxLevel() != 1) {
			mutablecomponent.append(CommonComponents.SPACE)
					.append(Component.literal(new RomanNumeralConverter().ToRoman(level)));
		}

		return mutablecomponent;
	}
}
