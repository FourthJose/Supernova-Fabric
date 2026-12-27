package star.fourthjose.supernova.elements;

import java.util.function.Function;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import star.fourthjose.supernova.Supernova;
import star.fourthjose.supernova.elements.extended.block.MasterAttacherBlock;

public class Blocks {

    private static <T extends Block> T registerBlockWithItem(String name, BlockBehaviour.Properties properties,
                                                             Function<BlockBehaviour.Properties, T> constructor) {
        Identifier id = Identifier.fromNamespaceAndPath(Supernova.ID, name);
        ResourceKey<Block> blockKey = ResourceKey.create(Registries.BLOCK, id);
        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, id);

        T block = constructor.apply(properties.setId(blockKey));
        Registry.register(BuiltInRegistries.BLOCK, blockKey, block);

        BlockItem blockItem = new BlockItem(block,
                new Item.Properties().useBlockDescriptionPrefix().setId(itemKey));
        Registry.register(BuiltInRegistries.ITEM, itemKey, blockItem);

        return block;
    }

    public static final Block TITANIUM_ORE = registerBlockWithItem("titanium_ore",
            BlockBehaviour.Properties.ofFullCopy(net.minecraft.world.level.block.Blocks.DIAMOND_ORE)
                    .strength(3.0F, 3.0F),
            Block::new);

    public static final Block DEEPSLATE_TITANIUM_ORE = registerBlockWithItem("deepslate_titanium_ore",
            BlockBehaviour.Properties.ofFullCopy(net.minecraft.world.level.block.Blocks.DEEPSLATE_DIAMOND_ORE)
                    .strength(4.5F, 3.0F),
            Block::new);

    public static final Block TITANIUM_BLOCK = registerBlockWithItem("titanium_block",
            BlockBehaviour.Properties.of()
                    .strength(4.5F, 5.5F)
                    .mapColor(MapColor.COLOR_LIGHT_GRAY)
                    .sound(BlockSoundSets.METAL)
                    .requiresCorrectToolForDrops(),
            Block::new);

    public static final Block MASTER_ATTACHER = registerBlockWithItem("master_attacher",
            BlockBehaviour.Properties.ofFullCopy(net.minecraft.world.level.block.Blocks.SMITHING_TABLE),
            MasterAttacherBlock::new);

    public static void register() {
    }
}