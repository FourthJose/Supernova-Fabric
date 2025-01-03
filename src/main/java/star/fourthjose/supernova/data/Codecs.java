package star.fourthjose.supernova.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import io.netty.buffer.ByteBuf;
import star.fourthjose.supernova.data.records.AttachedCore;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.ExtraCodecs;

public class Codecs {
	public class Local {
		public static final Codec<AttachedCore> ATTACHED_CORE = RecordCodecBuilder.create(instance -> instance.group(
				Codec.STRING.fieldOf("material").forGetter(AttachedCore::materialName),
				Codec.STRING.fieldOf("boost").forGetter(AttachedCore::boost),
				ExtraCodecs.NON_NEGATIVE_INT.fieldOf("purity").forGetter(AttachedCore::purity))
				.apply(instance, AttachedCore::new));
	}

	public class Network {
		public static final StreamCodec<ByteBuf, AttachedCore> ATTACHED_CORE = StreamCodec.composite(
				ByteBufCodecs.STRING_UTF8, AttachedCore::materialName,
				ByteBufCodecs.STRING_UTF8, AttachedCore::boost,
				ByteBufCodecs.VAR_INT, AttachedCore::purity,
				AttachedCore::new);
	}
}
