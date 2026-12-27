package star.fourthjose.supernova.data.generators;

import java.util.concurrent.CompletableFuture;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import star.fourthjose.supernova.elements.Blocks;
import star.fourthjose.supernova.elements.Items;

public class BlockLootTablesProvider extends FabricBlockLootSubProvider {
    private final CompletableFuture<HolderLookup.Provider> registryLookup;

    public BlockLootTablesProvider(FabricPackOutput dataOutput,
                                   CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(dataOutput, registryLookup);
        this.registryLookup = registryLookup;
    }

    protected LootTable.Builder createMultipleOreDrops(Block block, Item item, int min, int max) {
        HolderLookup.RegistryLookup<Enchantment> enchantmentLookup = this.registryLookup.join()
                .lookupOrThrow(Registries.ENCHANTMENT);
        return this.createSilkTouchDispatchTable(block, this.applyExplosionDecay(block,
                LootItem.lootTableItem(item)
                        .apply(SetItemCountFunction.setCount(ContextIntProviders.between(min, max)))
                        .apply(ApplyBonusCount.addOreBonusCount(enchantmentLookup.getOrThrow(Enchantments.FORTUNE)))));
    }

    @Override
    public void generate() {
        dropSelf(Blocks.TITANIUM_BLOCK);
        dropSelf(Blocks.MASTER_ATTACHER);
        add(Blocks.TITANIUM_ORE, block -> createOreDrop(Blocks.TITANIUM_ORE, Items.RAW_TITANIUM));
        add(Blocks.DEEPSLATE_TITANIUM_ORE,
                block -> createOreDrop(Blocks.DEEPSLATE_TITANIUM_ORE, Items.RAW_TITANIUM));
    }
}