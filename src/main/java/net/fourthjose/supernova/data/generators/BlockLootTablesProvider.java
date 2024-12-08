package net.fourthjose.supernova.data.generators;

import java.util.Set;

import net.fourthjose.supernova.elements.Blocks;
import net.fourthjose.supernova.elements.Items;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

public class BlockLootTablesProvider extends BlockLootSubProvider {
	BlockLootTablesProvider(HolderLookup.Provider registries) {
		super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
	}

	protected LootTable.Builder createMultipleOreDrops(Block block, Item item, float min, float max) {
		HolderLookup.RegistryLookup<Enchantment> registrylookup = this.registries.lookupOrThrow(Registries.ENCHANTMENT);
		return this.createSilkTouchDispatchTable(block, this.applyExplosionDecay(block,
				LootItem.lootTableItem(item)
						.apply(SetItemCountFunction.setCount(UniformGenerator.between(min, max)))
						.apply(ApplyBonusCount.addOreBonusCount(registrylookup.getOrThrow(Enchantments.FORTUNE)))));
	}

	protected LootTable.Builder createOreHardBonus(Block block, Item item) {
		HolderLookup.RegistryLookup<Enchantment> registrylookup = this.registries.lookupOrThrow(Registries.ENCHANTMENT);
		return this.createSilkTouchDispatchTable(block, this.applyExplosionDecay(block, LootItem.lootTableItem(item)
				.apply(ApplyBonusCount
						.addBonusBinomialDistributionCount(registrylookup.getOrThrow(Enchantments.FORTUNE), 0.1F, 0))));
	}

	@Override
	protected void generate() {
		dropSelf(Blocks.TITANIUM_BLOCK.get());
		add(Blocks.TITANIUM_ORE.get(), block -> createOreHardBonus(Blocks.TITANIUM_ORE.get(), Items.RAW_TITANIUM.get()));
		add(Blocks.DEEPSLATE_TITANIUM_ORE.get(), block -> createOreHardBonus(Blocks.DEEPSLATE_TITANIUM_ORE.get(), Items.RAW_TITANIUM.get()));
	}

	@Override
	protected Iterable<Block> getKnownBlocks() {
		return Blocks.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
	}
}
