package star.fourthjose.supernova.elements.extended.item.properties;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.item.properties.conditional.ConditionalItemModelProperty;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.Nullable;
import star.fourthjose.supernova.elements.extended.item.equipment.SpecialArmorItem;

public record HasAttachedLayer(Identifier item) implements ConditionalItemModelProperty {
    public static final MapCodec<HasAttachedLayer> MAP_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            Identifier.CODEC.fieldOf("item").forGetter(HasAttachedLayer::item)
    ).apply(instance, HasAttachedLayer::new));

    @Override
    public boolean get(ItemStack stack, @Nullable ClientLevel level, @Nullable LivingEntity entity, int seed,
                       ItemDisplayContext displayContext) {
        for (ItemStack layerStack : SpecialArmorItem.layerItems(stack)) {
            if (BuiltInRegistries.ITEM.getKey(layerStack.getItem()).equals(this.item)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public MapCodec<HasAttachedLayer> type() {
        return MAP_CODEC;
    }
}
