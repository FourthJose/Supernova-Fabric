package star.fourthjose.supernova.data.generators;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import star.fourthjose.supernova.Supernova;

public class MainDatagen implements DataGeneratorEntrypoint {
    @Override
    public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();

        pack.addProvider(BlockLootTablesProvider::new);
        pack.addProvider(RecipesProvider::new);
        pack.addProvider(ModelsProvider::new);

        TagProviders.BlockTag blockTagProvider = pack.addProvider(TagProviders.BlockTag::new);
        pack.addProvider((output, registriesFuture) -> new TagProviders.ItemTag(output, registriesFuture,
                blockTagProvider));
    }

    @Override
    public String getEffectiveModId() {
        return Supernova.ID;
    }
}