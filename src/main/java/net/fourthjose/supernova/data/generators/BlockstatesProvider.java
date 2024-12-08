package net.fourthjose.supernova.data.generators;

import net.fourthjose.supernova.Supernova;
import net.fourthjose.supernova.elements.Blocks;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class BlockstatesProvider extends BlockStateProvider {
	public BlockstatesProvider(PackOutput output, ExistingFileHelper fileHelper) {
		super(output, Supernova.ID, fileHelper);
	}
	
	private <T extends Block> void cubeAllBlock(T block) {
		simpleBlockWithItem(block, cubeAll(block));
	}

	@Override
	protected void registerStatesAndModels() {
		cubeAllBlock(Blocks.TITANIUM_BLOCK.get());
		cubeAllBlock(Blocks.TITANIUM_ORE.get());
		cubeAllBlock(Blocks.DEEPSLATE_TITANIUM_ORE.get());
	}
}
