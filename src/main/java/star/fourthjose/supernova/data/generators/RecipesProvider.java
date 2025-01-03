package star.fourthjose.supernova.data.generators;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import star.fourthjose.supernova.Supernova;
import star.fourthjose.supernova.elements.Blocks;
import star.fourthjose.supernova.elements.Items;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.world.item.crafting.BlastingRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.SmeltingRecipe;
import net.minecraft.world.level.ItemLike;

public class RecipesProvider extends RecipeProvider {
	protected RecipesProvider(HolderLookup.Provider provider, RecipeOutput output) {
		super(provider, output);
	}

	protected void oreSmelting(List<ItemLike> ingredients, RecipeCategory category,
			ItemLike result,
			float experience, int cookingTime, String group) {
		oreCooking(RecipeSerializer.SMELTING_RECIPE, SmeltingRecipe::new, ingredients, category,
				result,
				experience, cookingTime, group, "_from_smelting");
	}

	protected void oreBlasting(List<ItemLike> ingredients, RecipeCategory category,
			ItemLike result,
			float experience, int cookingTime, String group) {
		oreCooking(RecipeSerializer.BLASTING_RECIPE, BlastingRecipe::new, ingredients, category,
				result,
				experience, cookingTime, group, "_from_blasting");
	}

	private static final List<ItemLike> TITANIUM_PRODUCT = List.of(Items.RAW_TITANIUM, Blocks.TITANIUM_ORE,
			Blocks.DEEPSLATE_TITANIUM_ORE);

	@Override
	protected void buildRecipes() {
		ShapedRecipeBuilder
				.shaped(this.registries.lookupOrThrow(Registries.ITEM), RecipeCategory.BUILDING_BLOCKS,
						Blocks.TITANIUM_BLOCK.get())
				.pattern("###")
				.pattern("###")
				.pattern("###")
				.define('#', Items.TITANIUM.get())
				.unlockedBy("get_titanium", has(Items.TITANIUM))
				.save(this.output);

		ShapelessRecipeBuilder
				.shapeless(this.registries.lookupOrThrow(Registries.ITEM), RecipeCategory.MISC, Items.TITANIUM.get(), 9)
				.requires(Blocks.TITANIUM_BLOCK)
				.unlockedBy("get_titanium_block", has(Blocks.TITANIUM_BLOCK))
				.group("titanium")
				.save(this.output);

		ShapedRecipeBuilder
				.shaped(this.registries.lookupOrThrow(Registries.ITEM), RecipeCategory.MISC,
						Items.CONCENTRATED_TITANIUM.get())
				.pattern("###")
				.pattern("###")
				.pattern("###")
				.define('#', Blocks.TITANIUM_BLOCK.get())
				.unlockedBy("get_titanium_block", has(Blocks.TITANIUM_BLOCK))
				.save(this.output);

		ShapedRecipeBuilder
				.shaped(this.registries.lookupOrThrow(Registries.ITEM), RecipeCategory.MISC,
						Items.TITANIUM_CORE.get())
				.pattern(" # ")
				.pattern("###")
				.pattern(" # ")
				.define('#', Items.CONCENTRATED_TITANIUM.get())
				.unlockedBy("get_concentrated_titanium", has(Items.CONCENTRATED_TITANIUM))
				.save(this.output);

		ShapedRecipeBuilder
				.shaped(this.registries.lookupOrThrow(Registries.ITEM), RecipeCategory.MISC,
						Items.TITANIUM_PLATE.get())
				.pattern("###")
				.define('#', Items.CONCENTRATED_TITANIUM.get())
				.unlockedBy("get_concentrated_titanium", has(Items.CONCENTRATED_TITANIUM))
				.save(this.output);

		ShapelessRecipeBuilder
				.shapeless(this.registries.lookupOrThrow(Registries.ITEM), RecipeCategory.MISC,
						Items.BLACK_TITANIUM.get(), 2)
				.requires(Items.TITANIUM_PLATE, 3)
				.requires(net.minecraft.world.item.Items.NETHERITE_INGOT, 3)
				.unlockedBy("get_titanium_plate", has(Items.TITANIUM_PLATE))
				.unlockedBy("get_netherite", has(net.minecraft.world.item.Items.NETHERITE_INGOT))
				.save(this.output);

		ShapedRecipeBuilder
				.shaped(this.registries.lookupOrThrow(Registries.ITEM), RecipeCategory.COMBAT,
						Items.TITANIUM_SWORD.get())
				.pattern("#")
				.pattern("#")
				.pattern("S")
				.define('#', Items.TITANIUM.get())
				.define('S', net.minecraft.world.item.Items.STICK)
				.unlockedBy("get_titanium", has(Items.TITANIUM))
				.save(this.output);

		ShapedRecipeBuilder
				.shaped(this.registries.lookupOrThrow(Registries.ITEM), RecipeCategory.COMBAT,
						Items.TITANIUM_HELMET.get())
				.pattern("###")
				.pattern("# #")
				.define('#', Items.TITANIUM.get())
				.unlockedBy("get_titanium", has(Items.TITANIUM))
				.save(this.output);

		ShapedRecipeBuilder
				.shaped(this.registries.lookupOrThrow(Registries.ITEM), RecipeCategory.COMBAT,
						Items.TITANIUM_CHESTPLATE.get())
				.pattern("# #")
				.pattern("###")
				.pattern("###")
				.define('#', Items.TITANIUM.get())
				.unlockedBy("get_titanium", has(Items.TITANIUM))
				.save(this.output);

		ShapedRecipeBuilder
				.shaped(this.registries.lookupOrThrow(Registries.ITEM), RecipeCategory.COMBAT,
						Items.TITANIUM_LEGGINGS.get())
				.pattern("###")
				.pattern("# #")
				.pattern("# #")
				.define('#', Items.TITANIUM.get())
				.unlockedBy("get_titanium", has(Items.TITANIUM))
				.save(this.output);

		ShapedRecipeBuilder
				.shaped(this.registries.lookupOrThrow(Registries.ITEM), RecipeCategory.COMBAT,
						Items.TITANIUM_BOOTS.get())
				.pattern("# #")
				.pattern("# #")
				.define('#', Items.TITANIUM.get())
				.unlockedBy("get_titanium", has(Items.TITANIUM))
				.save(this.output);

		ShapedRecipeBuilder
				.shaped(this.registries.lookupOrThrow(Registries.ITEM), RecipeCategory.COMBAT,
						Items.TITANIC_HELMET.get())
				.pattern("#B#")
				.pattern("#H#")
				.define('B', Items.BLACK_TITANIUM.get())
				.define('H', Items.TITANIUM_HELMET.get())
				.define('#', Items.TITANIUM_PLATE.get())
				.unlockedBy("get_titanium_plate", has(Items.TITANIUM_PLATE))
				.unlockedBy("get_black_titanium", has(Items.BLACK_TITANIUM))
				.unlockedBy("get_titanium_helmet", has(Items.TITANIUM_HELMET))
				.save(this.output);

		ShapedRecipeBuilder
				.shaped(this.registries.lookupOrThrow(Registries.ITEM), RecipeCategory.COMBAT,
						Items.TITANIC_CHESTPLATE.get())
				.pattern("B B")
				.pattern("#C#")
				.pattern("###")
				.define('B', Items.BLACK_TITANIUM.get())
				.define('C', Items.TITANIUM_CHESTPLATE.get())
				.define('#', Items.TITANIUM_PLATE.get())
				.unlockedBy("get_titanium_plate", has(Items.TITANIUM_PLATE))
				.unlockedBy("get_black_titanium", has(Items.BLACK_TITANIUM))
				.unlockedBy("get_titanium_chestplate", has(Items.TITANIUM_CHESTPLATE))
				.save(this.output);

		ShapedRecipeBuilder
				.shaped(this.registries.lookupOrThrow(Registries.ITEM), RecipeCategory.COMBAT,
						Items.TITANIC_LEGGINGS.get())
				.pattern("BLB")
				.pattern("# #")
				.pattern("# #")
				.define('B', Items.BLACK_TITANIUM.get())
				.define('L', Items.TITANIUM_LEGGINGS.get())
				.define('#', Items.TITANIUM_PLATE.get())
				.unlockedBy("get_titanium_plate", has(Items.TITANIUM_PLATE))
				.unlockedBy("get_black_titanium", has(Items.BLACK_TITANIUM))
				.unlockedBy("get_titanium_leggings", has(Items.TITANIUM_LEGGINGS))
				.save(this.output);

		ShapedRecipeBuilder
				.shaped(this.registries.lookupOrThrow(Registries.ITEM), RecipeCategory.COMBAT,
						Items.TITANIC_BOOTS.get())
				.pattern("# #")
				.pattern("BTB")
				.define('B', Items.BLACK_TITANIUM.get())
				.define('T', Items.TITANIUM_BOOTS.get())
				.define('#', Items.TITANIUM_PLATE.get())
				.unlockedBy("get_titanium_plate", has(Items.TITANIUM_PLATE))
				.unlockedBy("get_black_titanium", has(Items.BLACK_TITANIUM))
				.unlockedBy("get_titanium_boots", has(Items.TITANIUM_BOOTS))
				.save(this.output);

		ShapedRecipeBuilder
				.shaped(this.registries.lookupOrThrow(Registries.ITEM), RecipeCategory.COMBAT,
						Items.TITANIUM_KATANA.get())
				.pattern("#C ")
				.pattern("C#B")
				.pattern(" BS")
				.define('#', Items.TITANIUM_PLATE.get())
				.define('C', Items.CONCENTRATED_TITANIUM.get())
				.define('B', Items.BLACK_TITANIUM.get())
				.define('S', Items.TITANIUM_SWORD.get())
				.unlockedBy("get_titanium_plate", has(Items.TITANIUM_PLATE))
				.unlockedBy("get_black_titanium", has(Items.BLACK_TITANIUM))
				.unlockedBy("get_concentrated_titanium", has(Items.CONCENTRATED_TITANIUM))
				.unlockedBy("get_titanium_sword", has(Items.TITANIUM_SWORD))
				.group("titanium_katana")
				.save(this.output, Supernova.ID + ":titanium_katana_2");

		ShapedRecipeBuilder
				.shaped(this.registries.lookupOrThrow(Registries.ITEM), RecipeCategory.COMBAT,
						Items.TITANIUM_KATANA.get())
				.pattern(" C#")
				.pattern("B#C")
				.pattern("SB ")
				.define('#', Items.TITANIUM_PLATE.get())
				.define('C', Items.CONCENTRATED_TITANIUM.get())
				.define('B', Items.BLACK_TITANIUM.get())
				.define('S', Items.TITANIUM_SWORD.get())
				.unlockedBy("get_titanium_plate", has(Items.TITANIUM_PLATE))
				.unlockedBy("get_black_titanium", has(Items.BLACK_TITANIUM))
				.unlockedBy("get_concentrated_titanium", has(Items.CONCENTRATED_TITANIUM))
				.unlockedBy("get_titanium_sword", has(Items.TITANIUM_SWORD))
				.group("titanium_katana")
				.save(this.output);

		oreSmelting(TITANIUM_PRODUCT, RecipeCategory.MISC, Items.TITANIUM, 1.3F, 200, "titanium");
		oreBlasting(TITANIUM_PRODUCT, RecipeCategory.MISC, Items.TITANIUM, 1.3F, 100, "titanium");
	}

	public static class Runner extends RecipeProvider.Runner {
		public Runner(PackOutput output, CompletableFuture<HolderLookup.Provider> provider) {
			super(output, provider);
		}

		@Override
		protected RecipeProvider createRecipeProvider(HolderLookup.Provider provider, RecipeOutput output) {
			return new RecipesProvider(provider, output);
		}

		@Override
		public String getName() {
			return "Supernova Recipes";
		}
	}
}
