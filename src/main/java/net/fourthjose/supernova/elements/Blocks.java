package net.fourthjose.supernova.elements;

import java.util.function.Function;

import net.fourthjose.supernova.Supernova;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class Blocks {
	public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(Supernova.ID);

	public static <T extends Block> DeferredBlock<T> BlockWithItem(String name, BlockBehaviour.Properties properties,
			Function<BlockBehaviour.Properties, T> constructor) {
		DeferredBlock<T> returnBlock = BLOCKS.register(name, () -> constructor.apply(properties
				.setId(ResourceKey.create(Registries.BLOCK, ResourceLocation.parse(Supernova.ID + ":" + name)))));
		Items.ITEMS.registerSimpleBlockItem(name, returnBlock);
		return returnBlock;
	}

	public static final DeferredBlock<Block> TITANIUM_BLOCK = BlockWithItem("titanium_block",
			BlockBehaviour.Properties.of()
					.strength(40, 200)
					.mapColor(MapColor.COLOR_LIGHT_GRAY)
					.sound(SoundType.METAL)
					.requiresCorrectToolForDrops(),
			Block::new);

	public static void Register(IEventBus eventBus) {
		BLOCKS.register(eventBus);
	}
}
