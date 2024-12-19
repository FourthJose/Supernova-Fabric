package net.fourthjose.supernova.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import io.netty.buffer.ByteBuf;
import net.fourthjose.supernova.data.records.AttachedCore;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;

public class Codecs {
	public class Local {
		public static final Codec<AttachedCore> ATTACHED_CORE = RecordCodecBuilder.create(instance -> instance.group(
				Codec.STRING.fieldOf("material").forGetter(AttachedCore::materialName),
				Codec.STRING.fieldOf("boost_slot").forGetter(AttachedCore::boostSlot),
				Codec.INT.fieldOf("stat_boost").forGetter(AttachedCore::statBoost),
				Codec.INT.fieldOf("purity").forGetter(AttachedCore::purity)).apply(instance, AttachedCore::new));
	}

	public class Network {
		public static final StreamCodec<ByteBuf, AttachedCore> ATTACHED_CORE = StreamCodec.composite(
				ByteBufCodecs.STRING_UTF8, AttachedCore::materialName,
				ByteBufCodecs.STRING_UTF8, AttachedCore::boostSlot,
				ByteBufCodecs.INT, AttachedCore::statBoost,
				ByteBufCodecs.INT, AttachedCore::purity,
				AttachedCore::new);
	}
}
