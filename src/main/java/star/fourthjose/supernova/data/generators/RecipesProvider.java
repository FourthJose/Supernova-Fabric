package star.fourthjose.supernova.data.generators;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;
import star.fourthjose.supernova.Supernova;
import star.fourthjose.supernova.elements.Blocks;
import star.fourthjose.supernova.elements.Items;

public class RecipesProvider extends FabricRecipeProvider {
    private static final List<ItemLike> TITANIUM_PRODUCT = List.of(
            Items.RAW_TITANIUM,
            Blocks.TITANIUM_ORE,
            Blocks.DEEPSLATE_TITANIUM_ORE);

    public RecipesProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registryLookup,
                                                  BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancementOutput) {
        return new RecipeProvider(recipeOutput, advancementOutput) {
            @Override
            public void buildRecipes() {
                ShapedRecipeBuilder
                        .shaped(registryLookup.lookupOrThrow(Registries.ITEM), RecipeCategory.BUILDING_BLOCKS,
                                Blocks.TITANIUM_BLOCK)
                        .pattern("###")
                        .pattern("###")
                        .pattern("###")
                        .define('#', Items.TITANIUM)
                        .unlockedBy("get_titanium", has(Items.TITANIUM))
                        .save(this.output);

                ShapelessRecipeBuilder
                        .shapeless(registryLookup.lookupOrThrow(Registries.ITEM), RecipeCategory.MISC, Items.TITANIUM, 9)
                        .requires(Blocks.TITANIUM_BLOCK)
                        .unlockedBy("get_titanium_block", has(Blocks.TITANIUM_BLOCK))
                        .group("titanium")
                        .save(this.output);

                ShapedRecipeBuilder
                        .shaped(registryLookup.lookupOrThrow(Registries.ITEM), RecipeCategory.MISC,
                                Items.CONCENTRATED_TITANIUM)
                        .pattern("###")
                        .pattern("###")
                        .pattern("###")
                        .define('#', Blocks.TITANIUM_BLOCK)
                        .unlockedBy("get_titanium_block", has(Blocks.TITANIUM_BLOCK))
                        .save(this.output);

                ShapedRecipeBuilder
                        .shaped(registryLookup.lookupOrThrow(Registries.ITEM), RecipeCategory.MISC,
                                Items.TITANIUM_CORE)
                        .pattern(" # ")
                        .pattern("###")
                        .pattern(" # ")
                        .define('#', Items.CONCENTRATED_TITANIUM)
                        .unlockedBy("get_concentrated_titanium", has(Items.CONCENTRATED_TITANIUM))
                        .save(this.output);

                ShapedRecipeBuilder
                        .shaped(registryLookup.lookupOrThrow(Registries.ITEM), RecipeCategory.MISC,
                                Items.TITANIUM_PLATE)
                        .pattern("###")
                        .define('#', Items.CONCENTRATED_TITANIUM)
                        .unlockedBy("get_concentrated_titanium", has(Items.CONCENTRATED_TITANIUM))
                        .save(this.output);

                ShapelessRecipeBuilder
                        .shapeless(registryLookup.lookupOrThrow(Registries.ITEM), RecipeCategory.MISC,
                                Items.BLACK_TITANIUM, 2)
                        .requires(Items.TITANIUM_PLATE, 3)
                        .requires(net.minecraft.world.item.Items.NETHERITE_INGOT, 3)
                        .unlockedBy("get_titanium_plate", has(Items.TITANIUM_PLATE))
                        .unlockedBy("get_netherite", has(net.minecraft.world.item.Items.NETHERITE_INGOT))
                        .save(this.output);

                ShapedRecipeBuilder
                        .shaped(registryLookup.lookupOrThrow(Registries.ITEM), RecipeCategory.COMBAT,
                                Items.TITANIUM_SWORD)
                        .pattern("#")
                        .pattern("#")
                        .pattern("S")
                        .define('#', Items.TITANIUM)
                        .define('S', net.minecraft.world.item.Items.STICK)
                        .unlockedBy("get_titanium", has(Items.TITANIUM))
                        .save(this.output);

                ShapedRecipeBuilder
                        .shaped(registryLookup.lookupOrThrow(Registries.ITEM), RecipeCategory.COMBAT,
                                Items.TITANIUM_HELMET)
                        .pattern("###")
                        .pattern("# #")
                        .define('#', Items.TITANIUM)
                        .unlockedBy("get_titanium", has(Items.TITANIUM))
                        .save(this.output);

                ShapedRecipeBuilder
                        .shaped(registryLookup.lookupOrThrow(Registries.ITEM), RecipeCategory.COMBAT,
                                Items.TITANIUM_CHESTPLATE)
                        .pattern("# #")
                        .pattern("###")
                        .pattern("###")
                        .define('#', Items.TITANIUM)
                        .unlockedBy("get_titanium", has(Items.TITANIUM))
                        .save(this.output);

                ShapedRecipeBuilder
                        .shaped(registryLookup.lookupOrThrow(Registries.ITEM), RecipeCategory.COMBAT,
                                Items.TITANIUM_LEGGINGS)
                        .pattern("###")
                        .pattern("# #")
                        .pattern("# #")
                        .define('#', Items.TITANIUM)
                        .unlockedBy("get_titanium", has(Items.TITANIUM))
                        .save(this.output);

                ShapedRecipeBuilder
                        .shaped(registryLookup.lookupOrThrow(Registries.ITEM), RecipeCategory.COMBAT,
                                Items.TITANIUM_BOOTS)
                        .pattern("# #")
                        .pattern("# #")
                        .define('#', Items.TITANIUM)
                        .unlockedBy("get_titanium", has(Items.TITANIUM))
                        .save(this.output);

                ShapedRecipeBuilder
                        .shaped(registryLookup.lookupOrThrow(Registries.ITEM), RecipeCategory.COMBAT,
                                Items.TITANIC_HELMET)
                        .pattern("#B#")
                        .pattern("#H#")
                        .define('B', Items.BLACK_TITANIUM)
                        .define('H', Items.TITANIUM_HELMET)
                        .define('#', Items.TITANIUM_PLATE)
                        .unlockedBy("get_titanium_plate", has(Items.TITANIUM_PLATE))
                        .unlockedBy("get_black_titanium", has(Items.BLACK_TITANIUM))
                        .unlockedBy("get_titanium_helmet", has(Items.TITANIUM_HELMET))
                        .save(this.output);

                ShapedRecipeBuilder
                        .shaped(registryLookup.lookupOrThrow(Registries.ITEM), RecipeCategory.COMBAT,
                                Items.TITANIC_CHESTPLATE)
                        .pattern("B B")
                        .pattern("#C#")
                        .pattern("###")
                        .define('B', Items.BLACK_TITANIUM)
                        .define('C', Items.TITANIUM_CHESTPLATE)
                        .define('#', Items.TITANIUM_PLATE)
                        .unlockedBy("get_titanium_plate", has(Items.TITANIUM_PLATE))
                        .unlockedBy("get_black_titanium", has(Items.BLACK_TITANIUM))
                        .unlockedBy("get_titanium_chestplate", has(Items.TITANIUM_CHESTPLATE))
                        .save(this.output);

                ShapedRecipeBuilder
                        .shaped(registryLookup.lookupOrThrow(Registries.ITEM), RecipeCategory.COMBAT,
                                Items.TITANIC_LEGGINGS)
                        .pattern("BLB")
                        .pattern("# #")
                        .pattern("# #")
                        .define('B', Items.BLACK_TITANIUM)
                        .define('L', Items.TITANIUM_LEGGINGS)
                        .define('#', Items.TITANIUM_PLATE)
                        .unlockedBy("get_titanium_plate", has(Items.TITANIUM_PLATE))
                        .unlockedBy("get_black_titanium", has(Items.BLACK_TITANIUM))
                        .unlockedBy("get_titanium_leggings", has(Items.TITANIUM_LEGGINGS))
                        .save(this.output);

                ShapedRecipeBuilder
                        .shaped(registryLookup.lookupOrThrow(Registries.ITEM), RecipeCategory.COMBAT,
                                Items.TITANIC_BOOTS)
                        .pattern("# #")
                        .pattern("BTB")
                        .define('B', Items.BLACK_TITANIUM)
                        .define('T', Items.TITANIUM_BOOTS)
                        .define('#', Items.TITANIUM_PLATE)
                        .unlockedBy("get_titanium_plate", has(Items.TITANIUM_PLATE))
                        .unlockedBy("get_black_titanium", has(Items.BLACK_TITANIUM))
                        .unlockedBy("get_titanium_boots", has(Items.TITANIUM_BOOTS))
                        .save(this.output);

                ShapedRecipeBuilder
                        .shaped(registryLookup.lookupOrThrow(Registries.ITEM), RecipeCategory.COMBAT,
                                Items.TITANIUM_KATANA)
                        .pattern(" C#")
                        .pattern("B#C")
                        .pattern("SB ")
                        .define('#', Items.TITANIUM_PLATE)
                        .define('C', Items.CONCENTRATED_TITANIUM)
                        .define('B', Items.BLACK_TITANIUM)
                        .define('S', Items.TITANIUM_SWORD)
                        .unlockedBy("get_titanium_plate", has(Items.TITANIUM_PLATE))
                        .unlockedBy("get_black_titanium", has(Items.BLACK_TITANIUM))
                        .unlockedBy("get_concentrated_titanium", has(Items.CONCENTRATED_TITANIUM))
                        .unlockedBy("get_titanium_sword", has(Items.TITANIUM_SWORD))
                        .group("titanium_katana")
                        .save(this.output);

                ShapedRecipeBuilder
                        .shaped(registryLookup.lookupOrThrow(Registries.ITEM), RecipeCategory.MISC,
                                Items.GENTLE_COWBOY_HAT)
                        .pattern(" # ")
                        .pattern("LLL")
                        .pattern("###")
                        .define('#', Items.FINE_LEATHER)
                        .define('L', net.minecraft.world.item.Items.LEAD)
                        .unlockedBy("get_fine_leather", has(Items.FINE_LEATHER))
                        .save(this.output);

                oreSmelting(TITANIUM_PRODUCT, RecipeCategory.MISC, CookingBookCategory.MISC, Items.TITANIUM, 1.3F, 200, "titanium");
                oreBlasting(TITANIUM_PRODUCT, RecipeCategory.MISC, CookingBookCategory.MISC, Items.TITANIUM, 1.3F, 100, "titanium");
            }
        };
    }

    @Override
    public String getName() {
        return "Supernova Recipes";
    }
}