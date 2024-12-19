package net.fourthjose.supernova.elements.extended.item.properties;

import java.lang.reflect.Field;
import com.mojang.serialization.MapCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.ExtraCodecs;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperty;
import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperties;

@OnlyIn(Dist.CLIENT)
public class Getter {
	@SuppressWarnings("unchecked")
	public static ExtraCodecs.LateBoundIdMapper<ResourceLocation, MapCodec<? extends RangeSelectItemModelProperty>> IDMapperGetter() {
		try {
			Field field = RangeSelectItemModelProperties.class.getDeclaredField("ID_MAPPER");
			field.setAccessible(true);

			return (ExtraCodecs.LateBoundIdMapper<ResourceLocation, MapCodec<? extends RangeSelectItemModelProperty>>) field.get(null);
		} catch (NoSuchFieldException | IllegalAccessException e) {
			e.printStackTrace();
			return null;
		}
	}
}
