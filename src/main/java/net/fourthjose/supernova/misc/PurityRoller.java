package net.fourthjose.supernova.misc;

import java.util.function.UnaryOperator;

import org.apache.commons.lang3.tuple.Triple;

import net.fourthjose.supernova.Supernova;
import net.fourthjose.supernova.elements.extended.Rarities;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.world.item.Rarity;

public class PurityRoller {
	private final double maxPurity;
	private final int max;

	public PurityRoller(int max) {
		this.max = max;
		this.maxPurity = (500 * Math.log(max + 1)) / (11 * Math.log(2));
	}

	private final double roll() {
		return Math.pow(2, (11 * (Math.random() * this.maxPurity)) / 500) - 1;
	}

	public final float floatRoll() {
		float rounded = (float) (Math.round(this.roll() * 1e4) / 1e4);
		return rounded;
	}

	public final int intRoll() {
		return Math.round((float) this.roll());
	}

	public final UnaryOperator<Style> Color(float purity) {
		int rollSection = ((purity / this.max) == 1) ? -1 : (int) Math.ceil((purity / this.max) * 10);
		return switch (rollSection) {
			case 0 -> (style -> style.withColor(ChatFormatting.DARK_RED));
			case 1 -> (style -> style.withColor(ChatFormatting.RED));
			case 2 -> (style -> style.withColor(0xFF802B));
			case 3 -> (style -> style.withColor(ChatFormatting.GOLD));
			case 4 -> (style -> style.withColor(0xFFD52B));
			case 5 -> (style -> style.withColor(ChatFormatting.YELLOW));
			case 6 -> (style -> style.withColor(0xDDFF55));
			case 7 -> (style -> style.withColor(0xBBFF55));
			case 8 -> (style -> style.withColor(0x99FF55));
			case 9 -> (style -> style.withColor(0x77FF55));
			case 10 -> (style -> style.withColor(ChatFormatting.GREEN));
			case -1 -> (style -> style.withColor(ChatFormatting.AQUA));
			default -> (style -> style.withColor(ChatFormatting.GRAY));
		};
	}

	public final Triple<MutableComponent, Float, Rarity> Purity(float purity) {
		int rollSection = ((purity / this.max) == 1) ? -1 : (int) Math.ceil((purity / this.max) * 5);
		return switch (rollSection) {
			case 0 -> Triple.of(Component.translatable("purity." + Supernova.ID + ".destroyed"), 0.1F, Rarity.COMMON);
			case 1 -> Triple.of(Component.translatable("purity." + Supernova.ID + ".very_impure"), 0.2F, Rarity.COMMON);
			case 2 -> Triple.of(Component.translatable("purity." + Supernova.ID + ".impure"), 0.3F, Rarity.COMMON);
			case 3 -> Triple.of(Component.translatable("purity." + Supernova.ID + ".flawed"), 0.4F, Rarity.UNCOMMON);
			case 4 -> Triple.of(Component.translatable("purity." + Supernova.ID + ".lustrous"), 0.5F, Rarity.RARE);
			case 5 -> Triple.of(Component.translatable("purity." + Supernova.ID + ".flawless"), 0.6F, Rarity.EPIC);
			case -1 -> Triple.of(Component.translatable("purity." + Supernova.ID + ".pure"), 0.7F, Rarities.LEGENDARY.getValue());
			default -> Triple.of(Component.translatable("purity." + Supernova.ID + ".unknown"), 0.0F, Rarity.COMMON);
		};
	}
}
