package star.fourthjose.supernova.elements.extended.item;

import java.util.List;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.component.Tool;
import net.minecraft.world.item.component.Tool.Rule;
import net.minecraft.world.level.block.Blocks;

public class RangedSwordItem extends RangedMeleeItem {
	@SuppressWarnings("unchecked")
	public RangedSwordItem(ToolMaterial material, float attackDamageBonus, float attackSpeedBonus,
			float attackRangeBonus,
			Item.Properties properties) {
		super(material, attackDamageBonus, attackSpeedBonus, attackRangeBonus, properties.component(DataComponents.TOOL,
				new Tool(List.of(Rule.minesAndDrops(
						HolderSet.direct(new Holder[] { BuiltInRegistries.BLOCK.wrapAsHolder(Blocks.COBWEB) }), 15.0F),
						Rule.overrideSpeed(BuiltInRegistries
								.acquireBootstrapRegistrationLookup(BuiltInRegistries.BLOCK)
								.getOrThrow(BlockTags.SWORD_EFFICIENT), 1.5F)),
						1.0F, 2)));
	}
}
