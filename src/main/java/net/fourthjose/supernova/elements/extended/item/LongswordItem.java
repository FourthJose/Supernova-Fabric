package net.fourthjose.supernova.elements.extended.item;

import java.util.List;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.Tool;
import net.minecraft.world.item.component.Tool.Rule;
import net.minecraft.world.level.block.Blocks;

public class LongswordItem extends SwordItem {
	public LongswordItem(ToolMaterial material, float attackDamageBonus, float attackSpeedBonus, float attackRangeBonus,
			Item.Properties properties) {
		super(properties.durability(material.durability() + 500).repairable(material.repairItems())
				.enchantable(material.enchantmentValue() + 3)
				.component(DataComponents.TOOL,
						new Tool(List.of(Rule.minesAndDrops(
								HolderSet.direct(new Holder[] { Blocks.COBWEB.builtInRegistryHolder() }), 15.0F),
								Rule.overrideSpeed(BuiltInRegistries
										.acquireBootstrapRegistrationLookup(BuiltInRegistries.BLOCK)
										.getOrThrow(BlockTags.SWORD_EFFICIENT), 1.5F)),
								1.0F, 2))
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