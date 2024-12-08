package net.fourthjose.supernova.data.generators;

import java.util.concurrent.CompletableFuture;

import javax.annotation.Nullable;

import net.fourthjose.supernova.Supernova;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ItemTagProvider extends ItemTagsProvider {
	public ItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> provider,
                              CompletableFuture<TagLookup<Block>> blockTags, @Nullable ExistingFileHelper fileHelper) {
        super(output, provider, blockTags, Supernova.ID, fileHelper);
    }

	@Override
	protected void addTags(Provider provider) {
		
	}

}
