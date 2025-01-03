package star.fourthjose.supernova.elements.extended.item;

import star.fourthjose.supernova.Supernova;
import star.fourthjose.supernova.elements.extended.item.properties.CorePurity;
import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperties;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterRangeSelectItemModelPropertyEvent;

@EventBusSubscriber(modid = Supernova.ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ExtendedItemProperties extends RangeSelectItemModelProperties {
	@SubscribeEvent
	public static void Implement(RegisterRangeSelectItemModelPropertyEvent event) {
		event.register(
				ResourceLocation.fromNamespaceAndPath(Supernova.ID, "purity"),
				CorePurity.MAP_CODEC);
	}
}