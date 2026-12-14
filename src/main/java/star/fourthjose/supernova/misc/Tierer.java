package star.fourthjose.supernova.misc;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import star.fourthjose.supernova.Supernova;
import star.fourthjose.supernova.data.DataComponents;
import star.fourthjose.supernova.elements.extended.item.AttachableItem;

import java.util.function.UnaryOperator;

public class Tierer {
    public record TierInfo(MutableComponent label, float modelValue, Rarity rarity) {}

    public static void rollTier(ItemStack stack) {
        if (stack.getItem() instanceof AttachableItem item) {
            double equationMax = 500 * Math.log(item.getMaxTier() + 1) / (11 * Math.log(2));
            int tier = Math.round((float) Math.pow(2, (11 * (Math.random() * equationMax)) / 500) - 1);

            stack.set(DataComponents.TIER, tier);
        }
    }

    public static UnaryOperator<Style> tierColor(int tier, int maxTier) {
        if (maxTier <= 0 || tier < 0) {
            return style -> style.withColor(ChatFormatting.GRAY);
        }
        int section = (tier >= maxTier) ? -1 : (int) Math.ceil(((double) tier / maxTier) * 10);
        return switch (section) {
            case 0 -> style -> style.withColor(ChatFormatting.DARK_RED);
            case 1 -> style -> style.withColor(ChatFormatting.RED);
            case 2 -> style -> style.withColor(0xFF802B);
            case 3 -> style -> style.withColor(ChatFormatting.GOLD);
            case 4 -> style -> style.withColor(0xFFD52B);
            case 5 -> style -> style.withColor(ChatFormatting.YELLOW);
            case 6 -> style -> style.withColor(0xDDFF55);
            case 7 -> style -> style.withColor(0xBBFF55);
            case 8 -> style -> style.withColor(0x99FF55);
            case 9 -> style -> style.withColor(0x77FF55);
            case 10 -> style -> style.withColor(ChatFormatting.GREEN);
            case -1 -> style -> style.withColor(ChatFormatting.AQUA);
            default -> style -> style.withColor(ChatFormatting.GRAY);
        };
    }

    public static TierInfo tierInfo(int tier, int maxTier) {
        if (maxTier <= 0 || tier < 0) {
            return new TierInfo(Component.translatable("purity." + Supernova.ID + ".unknown"), 0.0F, Rarity.COMMON);
        }
        int section = (tier >= maxTier) ? -1 : (int) Math.ceil(((double) tier / maxTier) * 5);
        return switch (section) {
            case 0 -> new TierInfo(Component.translatable("purity." + Supernova.ID + ".destroyed"), 0.1F, Rarity.COMMON);
            case 1 -> new TierInfo(Component.translatable("purity." + Supernova.ID + ".very_impure"), 0.2F, Rarity.COMMON);
            case 2 -> new TierInfo(Component.translatable("purity." + Supernova.ID + ".impure"), 0.3F, Rarity.COMMON);
            case 3 -> new TierInfo(Component.translatable("purity." + Supernova.ID + ".flawed"), 0.4F, Rarity.COMMON);
            case 4 -> new TierInfo(Component.translatable("purity." + Supernova.ID + ".lustrous"), 0.5F, Rarity.COMMON);
            case 5 -> new TierInfo(Component.translatable("purity." + Supernova.ID + ".flawless"), 0.6F, Rarity.RARE);
            case -1 -> new TierInfo(Component.translatable("purity." + Supernova.ID + ".pure"), 0.7F, Rarity.EPIC);
            default -> new TierInfo(Component.translatable("purity." + Supernova.ID + ".unknown"), 0.0F, Rarity.COMMON);
        };
    }
}