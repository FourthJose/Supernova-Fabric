package net.fourthjose.supernova.elements.extended.item;

import java.util.List;

import net.fourthjose.supernova.Supernova;
import net.fourthjose.supernova.data.Codecs;
import net.fourthjose.supernova.data.DataComponents;
import net.fourthjose.supernova.data.records.SingleInt;
import net.fourthjose.supernova.misc.PurityRoller;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.CraftingMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

public class CoreItem extends Item {
	private static final PurityRoller ROLLER = new PurityRoller(Codecs.MAX_PURITY);

	public CoreItem(Item.Properties properties) {
		super(properties);
	}

	public static final PurityRoller getRoller() {
		return ROLLER;
	}

	private final void rollPurity(ItemStack stack) {
		int purity = ROLLER.intRoll();
		SingleInt convertedPurity = new SingleInt(purity);
		stack.set(DataComponents.CORE_PURITY.get(), convertedPurity);
		final MutableComponent name = (MutableComponent) this.getName();
		stack.set(net.minecraft.core.component.DataComponents.ITEM_NAME,
				ROLLER.Purity(purity).getLeft().append(" ").append(name));
		stack.set(net.minecraft.core.component.DataComponents.RARITY, ROLLER.Purity(purity).getRight());
	}

	@Override
	public void inventoryTick(ItemStack stack, Level level, Entity entity, int slotId, boolean isSelected) {
		if (stack.get(DataComponents.CORE_PURITY.get()) == null) {
			rollPurity(stack);
		} else {
			float purity = stack.get(DataComponents.CORE_PURITY.get()).get();
			if (stack.get(net.minecraft.core.component.DataComponents.RARITY) != ROLLER.Purity(purity).getRight()) {
				stack.set(net.minecraft.core.component.DataComponents.RARITY, ROLLER.Purity(purity).getRight());
			}
			if (stack.get(net.minecraft.core.component.DataComponents.ITEM_NAME) != ROLLER.Purity(purity).getLeft()
					.append(" ").append(this.getName())) {
				stack.set(net.minecraft.core.component.DataComponents.ITEM_NAME,
						ROLLER.Purity(purity).getLeft().append(" ").append(this.getName()));
			}
		}
	}

	@Override
	public void onCraftedBy(ItemStack stack, Level level, Player player) {
		if (player.containerMenu instanceof CraftingMenu craftingMenu) {
			Slot outputSlot = craftingMenu.getSlot(0);
			if (outputSlot.getItem().get(DataComponents.CORE_PURITY.get()) == null) {
				rollPurity(stack);
			}
		}
	}

	@Override
	public void onCraftedPostProcess(ItemStack stack, Level level) {
		rollPurity(stack);
	}

	@Override
	public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents,
			TooltipFlag tooltipFlag) {
		if (stack.get(DataComponents.CORE_PURITY.get()) != null) {
			int corePurity = stack.get(DataComponents.CORE_PURITY.get()).get();
			String stringData = String.valueOf(corePurity);
			tooltipComponents.addAll(List.of(
					Component.translatable("purity." + Supernova.ID).append(": ").withStyle(ChatFormatting.GRAY)
							.append(Component.literal(stringData).withStyle(ROLLER.Color(corePurity))),
					CommonComponents.EMPTY,
					Component.translatable("core." + Supernova.ID + ".when_apply").append(": ")
							.withStyle(ChatFormatting.GRAY)
							.append(Component.literal(stringData).withStyle(ROLLER.Color(corePurity)))));
		}
	}
}
