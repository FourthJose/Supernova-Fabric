package net.fourthjose.supernova.data.generators;

import java.util.concurrent.CompletableFuture;

import javax.annotation.Nullable;

import net.fourthjose.supernova.Supernova;
import net.fourthjose.supernova.elements.Blocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class BlockTagProvider extends BlockTagsProvider {
	public BlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> provider,
			@Nullable ExistingFileHelper fileHelper) {
		super(output, provider, Supernova.ID, fileHelper);
	}

	@Override
	protected void addTags(Provider provider) {
		tag(BlockTags.MINEABLE_WITH_PICKAXE)
				.add(Blocks.TITANIUM_BLOCK.get())
				.add(Blocks.TITANIUM_ORE.get())
				.add(Blocks.DEEPSLATE_TITANIUM_ORE.get());

		tag(Tags.Blocks.NEEDS_NETHERITE_TOOL)
				.add(Blocks.TITANIUM_ORE.get())
				.add(Blocks.DEEPSLATE_TITANIUM_ORE.get());
	}
}
