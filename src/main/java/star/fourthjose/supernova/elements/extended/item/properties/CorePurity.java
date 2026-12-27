package star.fourthjose.supernova.elements.extended.item.properties;

import org.jspecify.annotations.Nullable;

import com.mojang.serialization.MapCodec;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperty;
import net.minecraft.world.entity.ItemOwner;
import net.minecraft.world.item.ItemStack;
import star.fourthjose.supernova.data.DataComponents;
import star.fourthjose.supernova.elements.extended.item.AttachableItem;
import star.fourthjose.supernova.elements.extended.item.CoreItem;
import star.fourthjose.supernova.misc.Tierer;

@Deprecated
public class CorePurity implements RangeSelectItemModelProperty {
    public static final MapCodec<CorePurity> MAP_CODEC = MapCodec.unit(new CorePurity());

    @Override
    public float get(ItemStack stack, @Nullable ClientLevel level, @Nullable ItemOwner owner, int seed) {
        if (stack.getItem() instanceof AttachableItem attachable && attachable.isTierable()) {
            Integer tier = stack.get(DataComponents.TIER);
            if (tier != null) {
                return Tierer.tierInfo(tier, attachable.getMaxTier()).modelValue();
            }
        }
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