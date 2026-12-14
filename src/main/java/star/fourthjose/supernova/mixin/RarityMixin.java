package star.fourthjose.supernova.mixin;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.ChatFormatting;
import net.minecraft.world.item.Rarity;
import star.fourthjose.supernova.Supernova;
import star.fourthjose.supernova.elements.extended.Rarities;

@Mixin(Rarity.class)
public class RarityMixin {
    @Shadow
    @Final
    @Mutable
    private static Rarity[] $VALUES;

    @Invoker("<init>")
    private static Rarity invokeInit(String enumName, int ordinal, int id, String name, ChatFormatting color) {
        throw new AssertionError();
    }

    @Inject(method = "<clinit>", at = @At(value = "FIELD", target = "Lnet/minecraft/world/item/Rarity;$VALUES:[Lnet/minecraft/world/item/Rarity;", shift = At.Shift.AFTER))
    private static void addLegendaryRarity(CallbackInfo ci) {
        List<Rarity> values = new ArrayList<>(Arrays.asList($VALUES));
        Rarity legendary = invokeInit(
                "SUPERNOVA_LEGENDARY",
                values.size(),
                values.size(),
                Supernova.ID + ":legendary",
                ChatFormatting.GOLD);
        values.add(legendary);
        $VALUES = values.toArray(new Rarity[0]);
        Rarities.LEGENDARY = legendary;
    }
}