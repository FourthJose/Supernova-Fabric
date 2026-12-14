package star.fourthjose.supernova.data;

import java.util.List;
import java.util.function.UnaryOperator;

import jdk.jfr.Frequency;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.item.ItemStack;
import star.fourthjose.supernova.Supernova;
import star.fourthjose.supernova.data.records.AttachedCore;

public class DataComponents {
    @Deprecated
    public static final DataComponentType<Integer> CORE_PURITY = register("core_purity",
            builder -> builder.persistent(ExtraCodecs.NON_NEGATIVE_INT).networkSynchronized(ByteBufCodecs.VAR_INT));

    @Deprecated
    public static final DataComponentType<AttachedCore> ATTACHED_CORE = register("attached_core",
            builder -> builder.persistent(Codecs.Local.ATTACHED_CORE).networkSynchronized(Codecs.Network.ATTACHED_CORE));

    public static final DataComponentType<List<ItemStack>> ATTACHED_LAYERS = register("attached_layers",
            builder -> builder.persistent(Codecs.Local.ATTACHED_LAYERS).networkSynchronized(Codecs.Network.ATTACHED_LAYERS));

    public static final DataComponentType<Integer> TIER = register("tier",
            builder -> builder.persistent(ExtraCodecs.NON_NEGATIVE_INT).networkSynchronized(ByteBufCodecs.VAR_INT));

    private static <T> DataComponentType<T> register(String name,
                                                     UnaryOperator<DataComponentType.Builder<T>> builderOperator) {
        return Registry.register(
                BuiltInRegistries.DATA_COMPONENT_TYPE,
                Identifier.fromNamespaceAndPath(Supernova.ID, name),
                builderOperator.apply(DataComponentType.builder()).build());
    }

    public static void register() {
    }
}