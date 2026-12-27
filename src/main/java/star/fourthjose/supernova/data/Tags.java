package star.fourthjose.supernova.data;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import star.fourthjose.supernova.Supernova;

public class Tags {
    public static class Blocks {
        public static final TagKey<Block> INCORRECT_FOR_TITANIUM_TOOL = createTag("incorrect_for_titanium_tool");

        private static TagKey<Block> createTag(String name) {
            return TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Supernova.ID, name));
        }
    }

    public static class Items {
        public static final TagKey<Item> TITANIUM_TOOL_MATERIALS = createTag("titanium_tool_materials");

        public static final TagKey<Item> TITANIC_ARMOR = createTag("titanic_armor");

        public static final TagKey<Item> REPAIRS_TITANIUM_ARMOR = createTag("repairs_titanium_armor");
        public static final TagKey<Item> REPAIRS_TITANIC_ARMOR = createTag("repairs_titanic_armor");
        public static final TagKey<Item> REPAIRS_FABRIC_ARMOR = createTag("repairs_fabric_armor");
        public static final TagKey<Item> REPAIRS_FINE_LEATHER_ARMOR = createTag("repairs_fine_leather_armor");

        private static TagKey<Item> createTag(String name) {
            return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Supernova.ID, name));
        }
    }
}