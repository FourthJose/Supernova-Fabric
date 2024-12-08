package net.fourthjose.supernova.elements.extended.item;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.component.ItemAttributeModifiers;

public class RangedMeleeItem extends SwordItem {
	public RangedMeleeItem(ToolMaterial material, float attackDamageBonus, float attackSpeedBonus, float attackRangeBonus,
			Item.Properties properties) {
		super(properties.durability(material.durability() + 500).repairable(material.repairItems())
				.enchantable(material.enchantmentValue() + 3)
				.attributes(ItemAttributeModifiers.builder()
						.add(Attributes.ATTACK_DAMAGE,
								new AttributeModifier(Item.BASE_ATTACK_DAMAGE_ID,
										(double) (attackDamageBonus + material.attackDamageBonus()),
										AttributeModifier.Operation.ADD_VALUE),
								EquipmentSlotGroup.MAINHAND)
						.add(Attributes.ATTACK_SPEED, new AttributeModifier(Item.BASE_ATTACK_SPEED_ID,
								(double) attackSpeedBonus, AttributeModifier.Operation.ADD_VALUE),
								EquipmentSlotGroup.MAINHAND)
						.add(Attributes.ENTITY_INTERACTION_RANGE,
								new AttributeModifier(ResourceLocation.withDefaultNamespace("entity_interaction_range"),
										attackRangeBonus, AttributeModifier.Operation.ADD_VALUE),
								EquipmentSlotGroup.MAINHAND)
						.build()));
	}
}
