package star.fourthjose.supernova.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;

@Mixin(ArmorMaterial.class)
public interface ArmorMaterialAccessor {
    @Invoker("createAttributes")
    ItemAttributeModifiers invokeCreateAttributes(ArmorType armorType);
}
