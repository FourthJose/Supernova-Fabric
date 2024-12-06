package net.fourthjose.supernova.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.fourthjose.supernova.data.records.SingleInt;

public class Codecs {
	public static final int MAX_PURITY = 1000;

	public static final Codec<SingleInt> CORE_PURITY = RecordCodecBuilder.create(instance -> instance.group(
			Codec.INT.fieldOf("value").forGetter(SingleInt::value)).apply(instance, SingleInt::new));
}
