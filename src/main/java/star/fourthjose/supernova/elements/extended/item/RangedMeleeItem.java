package star.fourthjose.supernova.elements.extended.item;

import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.component.ItemAttributeModifiers;

public class RangedMeleeItem extends Item {
    public static final Identifier BASE_ENTITY_REACH_ID = Identifier.withDefaultNamespace("base_entity_reach");

    public RangedMeleeItem(ToolMaterial material, float attackDamageBonus, float attackSpeedBonus,
                           float attackRangeBonus, Item.Properties properties) {
        super(properties
                .sword(material, attackDamageBonus, attackSpeedBonus)
                .durability(material.durability() + 500)
                .enchantable(material.enchantmentValue() + 3)
                .attributes(ItemAttributeModifiers.builder()
                        .add(Attributes.ATTACK_DAMAGE,
                                new AttributeModifier(Item.BASE_ATTACK_DAMAGE_ID,
                                        (double) (attackDamageBonus + material.attackDamageBonus()),
                                        AttributeModifier.Operation.ADD_VALUE),
                                EquipmentSlotGroup.MAINHAND)
                        .add(Attributes.ATTACK_SPEED,
                                new AttributeModifier(Item.BASE_ATTACK_SPEED_ID,
                                        (double) attackSpeedBonus,
                                        AttributeModifier.Operation.ADD_VALUE),
                                EquipmentSlotGroup.MAINHAND)
                        .add(Attributes.ENTITY_INTERACTION_RANGE,
                                new AttributeModifier(BASE_ENTITY_REACH_ID,
                                        (double) attackRangeBonus,
                                        AttributeModifier.Operation.ADD_VALUE),
                                EquipmentSlotGroup.MAINHAND)
                        .build()));
    }
}