package star.fourthjose.supernova.elements.extended.item.properties;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import star.fourthjose.supernova.data.DataComponents;
import star.fourthjose.supernova.elements.extended.item.CoreItem;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperty;

import javax.annotation.Nullable;

import com.mojang.serialization.MapCodec;

public class CorePurity implements RangeSelectItemModelProperty {
	public static final MapCodec<CorePurity> MAP_CODEC = MapCodec.unit(new CorePurity());

	@Override
	public float get(ItemStack stack, @Nullable ClientLevel level, @Nullable LivingEntity entity, int seed) {
		Integer purity = stack.get(DataComponents.CORE_PURITY);
		if (purity != null && stack.getItem() instanceof CoreItem core) {
			return core.getRoller().Purity(purity).getMiddle();
		}
		return 0.0F;
	}

	@Override
	public MapCodec<CorePurity> type() {
		return MAP_CODEC;
	}
}