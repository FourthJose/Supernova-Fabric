package net.fourthjose.supernova.elements.extended.item;

import net.fourthjose.supernova.Supernova;
import net.fourthjose.supernova.elements.extended.item.properties.CorePurity;
import net.fourthjose.supernova.elements.extended.item.properties.Getter;
import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperties;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class ExtendedItemProperties extends RangeSelectItemModelProperties {
	public static void Implement() {
		Getter.IDMapperGetter().put(
				ResourceLocation.fromNamespaceAndPath(Supernova.ID, "purity"),
				CorePurity.MAP_CODEC);
	}
}