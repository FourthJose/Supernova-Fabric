package star.fourthjose.supernova.data.generators;

import star.fourthjose.supernova.Supernova;
import star.fourthjose.supernova.elements.Blocks;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.data.PackOutput;

public class BlockProvider extends ModelProvider {
	public BlockProvider(PackOutput output) {
		super(output, Supernova.ID);
	}

	@Override
	protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
		blockModels.createTrivialCube(Blocks.TITANIUM_BLOCK.get());
		blockModels.createTrivialCube(Blocks.TITANIUM_ORE.get());
		blockModels.createTrivialCube(Blocks.DEEPSLATE_TITANIUM_ORE.get());
	}
}
