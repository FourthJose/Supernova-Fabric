package net.fourthjose.supernova.mixin;

import java.util.List;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

@Mixin(ItemStack.class)
public interface ItemStackAccessor {
	@Accessor("OP_NBT_WARNING")
	public List<Component> getOpNbtWarning();

	@Accessor("DISABLED_ITEM_TOOLTIP")
	public Component getDisabledItemTooltip();
}
