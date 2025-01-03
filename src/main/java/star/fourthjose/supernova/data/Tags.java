package star.fourthjose.supernova.data;

import star.fourthjose.supernova.Supernova;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class Tags {
	public static class Blocks {
		public static final TagKey<Block> NEEDS_TITANIUM_TOOL = Tag("needs_titanium_tool");
		public static final TagKey<Block> INCORRECT_FOR_TITANIUM_TOOL = Tag("incorrect_for_titanium_tool");

		private static TagKey<Block> Tag(String name) {
			return BlockTags.create(ResourceLocation.fromNamespaceAndPath(Supernova.ID, name));
		}
	}

	public static class Items {
		public static final TagKey<Item> TITANIUM_TOOL_MATERIALS = Tag("titanium_tool_materials");
		
		public static final TagKey<Item> REPAIRS_TITANIUM_ARMOR = Tag("repairs_titanium_armor");
		public static final TagKey<Item> REPAIRS_TITANIC_ARMOR = Tag("repairs_titanic_armor");
		public static final TagKey<Item> REPARIRS_LOVE_ARMOR = Tag("repairs_love_armor");

		private static TagKey<Item> Tag(String name) {
			return ItemTags.create(ResourceLocation.fromNamespaceAndPath(Supernova.ID, name));
		}
	}
}
