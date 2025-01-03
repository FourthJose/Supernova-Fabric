package star.fourthjose.supernova.elements.extended;

import java.util.function.UnaryOperator;

import star.fourthjose.supernova.Supernova;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Style;
import net.minecraft.world.item.Rarity;
import net.neoforged.fml.common.asm.enumextension.EnumProxy;

public class Rarities {
	public static final EnumProxy<Rarity> LEGENDARY = new EnumProxy<>(
			Rarity.class, 4, Supernova.ID + ":legendary",
			(UnaryOperator<Style>) style -> style.applyFormat(ChatFormatting.GOLD));
}
