package net.fourthjose.supernova.data.generators;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;

import net.fourthjose.supernova.Supernova;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@EventBusSubscriber(modid = Supernova.ID, bus = EventBusSubscriber.Bus.MOD)
public class MainDatagen {
	@SubscribeEvent
	public static void gather(GatherDataEvent dataEvent) {
		ExistingFileHelper fileHelper = dataEvent.getExistingFileHelper();
		CompletableFuture<HolderLookup.Provider> provider = dataEvent.getLookupProvider();
		DataGenerator generator = dataEvent.getGenerator();
		PackOutput output = generator.getPackOutput();

		generator.addProvider(dataEvent.includeServer(), new LootTableProvider(output, Collections.emptySet(),
				List.of(new LootTableProvider.SubProviderEntry(BlockLootTablesProvider::new,
						LootContextParamSets.BLOCK)),
				provider));

		generator.addProvider(dataEvent.includeClient(), new ModelProvider(output, fileHelper));
		generator.addProvider(dataEvent.includeClient(), new BlockstatesProvider(output, fileHelper));

		BlockTagProvider blockTagProvider = new BlockTagProvider(output, provider, fileHelper);
		generator.addProvider(dataEvent.includeClient(), blockTagProvider);
		generator.addProvider(dataEvent.includeClient(),
				new ItemTagProvider(output, provider, blockTagProvider.contentsGetter(), fileHelper));

		generator.addProvider(
				dataEvent.includeServer(),
				new RecipesProvider.Runner(output, provider));
	}
}
