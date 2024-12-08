package net.fourthjose.supernova.elements.extended.item;

import net.fourthjose.supernova.Supernova;
import net.fourthjose.supernova.data.DataComponents;
import net.fourthjose.supernova.data.records.SingleInt;
import net.fourthjose.supernova.elements.Items;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.resources.ResourceLocation;

public class ExtendedItemProperties {
	public static void Implement() {
		ItemProperties.register(Items.TITANIUM_CORE.get(),
				ResourceLocation.fromNamespaceAndPath(Supernova.ID, "purity"), (stack, level, entity, seed) -> {
					SingleInt corePurity = stack.get(DataComponents.CORE_PURITY.get());
					if (corePurity != null) {
						return CoreItem.getRoller().Purity(corePurity.get()).getMiddle();
					}
					return 0.0F;
				});
	}
}
