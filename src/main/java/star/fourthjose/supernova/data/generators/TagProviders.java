package star.fourthjose.supernova.data.generators;

import java.util.concurrent.CompletableFuture;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import star.fourthjose.supernova.data.Tags;
import star.fourthjose.supernova.elements.Blocks;
import star.fourthjose.supernova.elements.Items;

public class TagProviders {
    public static class BlockTag extends FabricTagsProvider.BlockTagsProvider {
        public BlockTag(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
            super(output, registriesFuture);
        }

        private static ResourceKey<Block> key(Block block) {
            return BuiltInRegistries.BLOCK.getResourceKey(block).orElseThrow();
        }

        @Override
        protected void addTags(HolderLookup.Provider wrapperLookup) {
            tag(BlockTags.MINEABLE_WITH_PICKAXE)
                    .add(key(Blocks.TITANIUM_BLOCK))
                    .add(key(Blocks.TITANIUM_ORE))
                    .add(key(Blocks.DEEPSLATE_TITANIUM_ORE));

            tag(BlockTags.INCORRECT_FOR_GOLD_TOOL)
                    .add(key(Blocks.TITANIUM_ORE))
                    .add(key(Blocks.DEEPSLATE_TITANIUM_ORE));
        }
    }

    public static class ItemTag extends FabricTagsProvider.ItemTagsProvider {
        public ItemTag(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture,
                       FabricTagsProvider.BlockTagsProvider blockTagProvider) {
            super(output, registriesFuture, blockTagProvider);
        }

        private static ResourceKey<Item> key(Item item) {
            return BuiltInRegistries.ITEM.getResourceKey(item).orElseThrow();
        }

        @Override
        protected void addTags(HolderLookup.Provider wrapperLookup) {
            tag(Tags.Items.TITANIUM_TOOL_MATERIALS)
                    .add(key(Items.TITANIUM));

            tag(Tags.Items.TITANIC_ARMOR)
                    .add(key(Items.TITANIC_HELMET))
                    .add(key(Items.TITANIC_CHESTPLATE))
                    .add(key(Items.TITANIC_LEGGINGS))
                    .add(key(Items.TITANIC_BOOTS));

            tag(ItemTags.TRIMMABLE_ARMOR)
                    .remove(key(Items.TITANIC_HELMET))
                    .remove(key(Items.TITANIC_CHESTPLATE))
                    .remove(key(Items.TITANIC_LEGGINGS))
                    .remove(key(Items.TITANIC_BOOTS))
                    .remove(key(Items.LOVE_BOWTIE))
                    .remove(key(Items.LOVE_SHIRT))
                    .remove(key(Items.LOVE_SKIRT))
                    .remove(key(Items.LOVE_SHOES));

            tag(ItemTags.HEAD_ARMOR)
                    .add(key(Items.TITANIUM_HELMET))
                    .add(key(Items.TITANIC_HELMET))
                    .add(key(Items.LOVE_BOWTIE))
                    .add(key(Items.GENTLE_COWBOY_HAT));

            tag(ItemTags.CHEST_ARMOR)
                    .add(key(Items.TITANIUM_CHESTPLATE))
                    .add(key(Items.TITANIC_CHESTPLATE))
                    .add(key(Items.LOVE_SHIRT));

            tag(ItemTags.LEG_ARMOR)
                    .add(key(Items.TITANIUM_LEGGINGS))
                    .add(key(Items.TITANIC_LEGGINGS))
                    .add(key(Items.LOVE_SKIRT));

            tag(ItemTags.FOOT_ARMOR)
                    .add(key(Items.TITANIUM_BOOTS))
                    .add(key(Items.TITANIC_BOOTS))
                    .add(key(Items.LOVE_SHOES));

            tag(ItemTags.SWORDS)
                    .add(key(Items.REAPERS_LONGSWORD))
                    .add(key(Items.TITANIUM_SWORD))
                    .add(key(Items.TITANIUM_KATANA))
                    .add(key(Items.WARDEN_STAFF));

            tag(ItemTags.SHARP_WEAPON_ENCHANTABLE)
                    .remove(key(Items.WARDEN_STAFF));

            tag(Tags.Items.REPAIRS_TITANIUM_ARMOR)
                    .add(key(Items.TITANIUM));

            tag(Tags.Items.REPAIRS_TITANIC_ARMOR)
                    .add(key(Items.TITANIUM_PLATE));

            tag(Tags.Items.REPAIRS_FABRIC_ARMOR);

            tag(Tags.Items.REPAIRS_FINE_LEATHER_ARMOR)
                    .add(key(Items.FINE_LEATHER));
        }
    }
}