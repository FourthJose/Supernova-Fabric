package star.fourthjose.supernova.data.generators;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;

import star.fourthjose.supernova.Supernova;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@EventBusSubscriber(modid = Supernova.ID, bus = EventBusSubscriber.Bus.MOD)
public class MainDatagen {
	@SubscribeEvent
	public static void gatherClient(GatherDataEvent.Client dataEvent) {
		CompletableFuture<HolderLookup.Provider> provider = dataEvent.getLookupProvider();
		DataGenerator generator = dataEvent.getGenerator();
		PackOutput output = generator.getPackOutput();

		dataEvent.addProvider(new LootTableProvider(output, Collections.emptySet(),
				List.of(new LootTableProvider.SubProviderEntry(BlockLootTablesProvider::new,
						LootContextParamSets.BLOCK)),
				provider));

		dataEvent.addProvider(new RecipesProvider.Runner(output, provider));

		dataEvent.addProvider(new ModelsProvider(output));

		TagProviders.BlockTag blockTagProvider = new TagProviders.BlockTag(output, provider);
		dataEvent.addProvider(blockTagProvider);
		dataEvent
				.addProvider(new TagProviders.ItemTag(output, provider, blockTagProvider.contentsGetter()));
	}
}
