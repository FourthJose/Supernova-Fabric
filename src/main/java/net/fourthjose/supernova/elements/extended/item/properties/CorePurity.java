package net.fourthjose.supernova.elements.extended.item.properties;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.fourthjose.supernova.data.DataComponents;
import net.fourthjose.supernova.data.records.SingleInt;
import net.fourthjose.supernova.elements.extended.item.CoreItem;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperty;

import javax.annotation.Nullable;

import com.mojang.serialization.MapCodec;

public record CorePurity() implements RangeSelectItemModelProperty {

	public static final MapCodec<CorePurity> MAP_CODEC = MapCodec.unit(new CorePurity());

	@Override
	public float get(ItemStack stack, @Nullable ClientLevel level, @Nullable LivingEntity entity, int seed) {
		SingleInt corePurity = stack.get(DataComponents.CORE_PURITY.get());
		if (corePurity != null) {
			return CoreItem.getRoller().Purity(corePurity.get()).getMiddle();
		}
		return 0.0F;
	}

	@Override
	public MapCodec<CorePurity> type() {
		return MAP_CODEC;
	}
}