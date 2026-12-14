package star.fourthjose.supernova.misc;

import java.util.List;
import java.util.function.UnaryOperator;

import org.apache.commons.lang3.tuple.Triple;

import com.mojang.datafixers.util.Pair;

import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import star.fourthjose.supernova.Supernova;
import star.fourthjose.supernova.elements.extended.item.CoreItem;
import star.fourthjose.supernova.elements.extended.item.equipment.CustomArmorItem;

@Deprecated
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
            case 3 -> Triple.of(Component.translatable("purity." + Supernova.ID + ".flawed"), 0.4F, Rarity.COMMON);
            case 4 -> Triple.of(Component.translatable("purity." + Supernova.ID + ".lustrous"), 0.5F, Rarity.COMMON);
            case 5 -> Triple.of(Component.translatable("purity." + Supernova.ID + ".flawless"), 0.6F, Rarity.RARE);
            case -1 -> Triple.of(Component.translatable("purity." + Supernova.ID + ".pure"), 0.7F, Rarity.EPIC);
            default -> Triple.of(Component.translatable("purity." + Supernova.ID + ".unknown"), 0.0F, Rarity.COMMON);
        };
    }

    public final Pair<ItemAttributeModifiers, List<Triple<Holder<Attribute>, AttributeModifier, EquipmentSlotGroup>>> attributeBoost(
            Class<?> instance, Identifier slot, float purity, double toSum, ItemStack stack) {
        int rollSection = ((purity / this.max) == 1) ? -1 : (int) Math.ceil((purity / this.max) * 10);
        double multiplier = switch (rollSection) {
            case 0 -> 1.0D;
            case 1, 2, 3 -> 1.1D;
            case 4, 5, 6 -> 1.2D;
            case 7, 8 -> 1.25D;
            case 9, 10 -> 1.275D;
            case -1 -> 1.5D;
            default -> 0.0D;
        };

        if (instance == CoreItem.class) {
            ItemAttributeModifiers.Builder builder = ItemAttributeModifiers.builder();
            List<Triple<Holder<Attribute>, AttributeModifier, EquipmentSlotGroup>> attributes = switch (slot
                    .getPath()) {
                case "core_armor_boost" -> List.of(Triple.of(Attributes.ARMOR,
                        new AttributeModifier(this.getIdFor(stack),
                                Math.round(Math.pow(multiplier * purity / 500, 2)) + 1 + toSum,
                                AttributeModifier.Operation.ADD_VALUE),
                        this.getSlotFor(stack)));
                case "core_speed_boost" -> List.of(Triple.of(Attributes.MOVEMENT_SPEED,
                        new AttributeModifier(this.getIdFor(stack),
                                multiplier * Math.round(Math.sqrt(purity)) / 10000 + toSum,
                                AttributeModifier.Operation.ADD_VALUE),
                        this.getSlotFor(stack)));
                default -> null;
            };
            if (attributes != null) {
                attributes.forEach(
                        attribute -> builder.add(attribute.getLeft(), attribute.getMiddle(), attribute.getRight()));
            }
            return Pair.of(builder.build(), attributes);
        }

        return Pair.of(ItemAttributeModifiers.builder().build(), null);
    }

    public final Pair<ItemAttributeModifiers, List<Triple<Holder<Attribute>, AttributeModifier, EquipmentSlotGroup>>> attributeBoost(
            Class<?> instance, Identifier slot, float purity) {
        return this.attributeBoost(instance, slot, purity, 0.0D, ItemStack.EMPTY);
    }

    private final Identifier getIdFor(ItemStack stack) {
        if (stack.getItem() instanceof CustomArmorItem customArmor) {
            return Identifier.withDefaultNamespace("armor." + customArmor.getArmorType().getName());
        }
        return Identifier.withDefaultNamespace("armor");
    }

    private final EquipmentSlotGroup getSlotFor(ItemStack stack) {
        if (stack.getItem() instanceof CustomArmorItem customArmor) {
            return EquipmentSlotGroup.bySlot(customArmor.getArmorType().getSlot());
        }
        return EquipmentSlotGroup.ARMOR;
    }
}