package net.fourthjose.supernova.items;

import net.fourthjose.supernova.Supernova;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class Items {
	public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Supernova.ID);

	public static final DeferredItem<Item> MARKER = ITEMS.registerSimpleItem("marker", new Item.Properties());

	public static void Register(IEventBus eventBus) {
		ITEMS.register(eventBus);
	}
}
