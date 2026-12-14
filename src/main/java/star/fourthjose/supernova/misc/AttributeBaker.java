package star.fourthjose.supernova.misc;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import star.fourthjose.supernova.Supernova;
import star.fourthjose.supernova.data.DataComponents;
import star.fourthjose.supernova.elements.extended.item.AttachableItem;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class AttributeBaker {
    public enum FormulaType {
        LINEAR,
        EXPONENTIAL,
        TANH,
        ROOT
    }

    private static final Map<Attribute, Double> ATTRIBUTE_MULTIPLIERS = Map.ofEntries(
            Map.entry(Attributes.MAX_HEALTH.value(), 2.0),
            Map.entry(Attributes.MAX_ABSORPTION.value(), 1.6),
            Map.entry(Attributes.ARMOR.value(), 0.8),
            Map.entry(Attributes.ARMOR_TOUGHNESS.value(), 0.8),
            Map.entry(Attributes.ATTACK_DAMAGE.value(), 0.6),
            Map.entry(Attributes.ATTACK_SPEED.value(), 0.15),
            Map.entry(Attributes.ATTACK_KNOCKBACK.value(), 0.2),
            Map.entry(Attributes.KNOCKBACK_RESISTANCE.value(), 0.06),
            Map.entry(Attributes.EXPLOSION_KNOCKBACK_RESISTANCE.value(), 0.08),
            Map.entry(Attributes.SWEEPING_DAMAGE_RATIO.value(), 0.08),
            Map.entry(Attributes.BURNING_TIME.value(), -0.08),

            Map.entry(Attributes.MOVEMENT_SPEED.value(), 0.004),
            Map.entry(Attributes.FLYING_SPEED.value(), 0.02),
            Map.entry(Attributes.JUMP_STRENGTH.value(), 0.03),
            Map.entry(Attributes.GRAVITY.value(), -0.004),
            Map.entry(Attributes.SAFE_FALL_DISTANCE.value(), 1.2),
            Map.entry(Attributes.FALL_DAMAGE_MULTIPLIER.value(), -0.08),
            Map.entry(Attributes.STEP_HEIGHT.value(), 0.16),
            Map.entry(Attributes.MOVEMENT_EFFICIENCY.value(), 0.08),
            Map.entry(Attributes.WATER_MOVEMENT_EFFICIENCY.value(), 0.1),
            Map.entry(Attributes.SNEAKING_SPEED.value(), 0.05),

            Map.entry(Attributes.BLOCK_BREAK_SPEED.value(), 0.15),
            Map.entry(Attributes.MINING_EFFICIENCY.value(), 2.0),
            Map.entry(Attributes.SUBMERGED_MINING_SPEED.value(), 0.08),
            Map.entry(Attributes.BLOCK_INTERACTION_RANGE.value(), 0.4),
            Map.entry(Attributes.ENTITY_INTERACTION_RANGE.value(), 0.15),
            Map.entry(Attributes.OXYGEN_BONUS.value(), 0.4),
            Map.entry(Attributes.LUCK.value(), 0.4),

            Map.entry(Attributes.SCALE.value(), 0.05),
            Map.entry(Attributes.FOLLOW_RANGE.value(), 4.0),
            Map.entry(Attributes.TEMPT_RANGE.value(), 1.5),
            Map.entry(Attributes.SPAWN_REINFORCEMENTS_CHANCE.value(), 0.02)
    );

    public static List<ItemAttributeModifiers.Entry> bake(ItemStack stack) {
        if (!(stack.getItem() instanceof AttachableItem attachableItem) || !attachableItem.hasModifiers()) {
            return List.of();
        }

        Integer tier = stack.get(DataComponents.TIER);
        List<EquipmentSlotGroup> slots = attachableItem.getSlots();
        if (tier == null || slots.isEmpty()) {
            return List.of();
        }

        List<ItemAttributeModifiers.Entry> toReturn = new ArrayList<>();

        for (Pair<Attribute, FormulaType> composite : attachableItem.getCompositeAttributes()) {
            Attribute attribute = composite.first();
            FormulaType formula = composite.second();
            int maxTier = attachableItem.getMaxTier();

            if (maxTier <= 0 || tier < 0) {
                continue;
            }

            int clampedPurity = Math.clamp(tier, 0, maxTier);
            double t = (double) clampedPurity / maxTier;

            int multiplierIndex = Math.clamp((int) Math.floor(10 * t), 0, AttachableItem.TIER_MULTIPLIERS.size() - 1);
            float tierMultiplier = AttachableItem.TIER_MULTIPLIERS.get(multiplierIndex);
            double attributeMultiplier = ATTRIBUTE_MULTIPLIERS.getOrDefault(attribute, 1.0);

            double value = tierMultiplier * attributeMultiplier * switch (formula) {
                case LINEAR -> t;
                case EXPONENTIAL -> (Math.exp(2.0 * t) - 1.0) / (Math.exp(2.0) - 1.0);
                case TANH -> Math.tanh(2.5 * t) / Math.tanh(2.5);
                case ROOT -> Math.sqrt(t);
            };

            Holder<Attribute> holder = BuiltInRegistries.ATTRIBUTE.wrapAsHolder(attribute);
            Identifier id = Identifier.fromNamespaceAndPath(
                    Supernova.ID,
                    "attached_modifier." + attribute.getDescriptionId()
                            .replace('.', '_')
            );
            AttributeModifier modifier = new AttributeModifier(id, value, AttributeModifier.Operation.ADD_VALUE);

            for (EquipmentSlotGroup slot : slots) {
                toReturn.add(new ItemAttributeModifiers.Entry(holder, modifier, slot));
            }
        }

        return toReturn;
    }
}