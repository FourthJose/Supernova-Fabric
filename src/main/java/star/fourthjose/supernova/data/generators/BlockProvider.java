package star.fourthjose.supernova.data.generators;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import star.fourthjose.supernova.elements.Blocks;

public class BlockProvider extends FabricModelProvider {
    public BlockProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModels) {
        blockModels.createTrivialCube(Blocks.TITANIUM_BLOCK);
        blockModels.createTrivialCube(Blocks.TITANIUM_ORE);
        blockModels.createTrivialCube(Blocks.DEEPSLATE_TITANIUM_ORE);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModels) {
    }
}