package net.fourthjose.supernova.data.generators;

import java.util.concurrent.CompletableFuture;

import javax.annotation.Nullable;

import net.fourthjose.supernova.Supernova;
import net.fourthjose.supernova.elements.Blocks;
import net.fourthjose.supernova.elements.Items;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class TagProviders {
	public static class BlockTag extends BlockTagsProvider {
		public BlockTag(PackOutput output, CompletableFuture<HolderLookup.Provider> provider,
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

	public static class ItemTag extends ItemTagsProvider {
		public ItemTag(PackOutput output, CompletableFuture<HolderLookup.Provider> provider,
				CompletableFuture<TagLookup<Block>> blockTags, @Nullable ExistingFileHelper fileHelper) {
			super(output, provider, blockTags, Supernova.ID, fileHelper);
		}

		@Override
		protected void addTags(Provider provider) {
			tag(net.fourthjose.supernova.data.Tags.Items.TITANIUM_TOOL_MATERIALS)
				.add(Items.TITANIUM.get());
		}

	}
}