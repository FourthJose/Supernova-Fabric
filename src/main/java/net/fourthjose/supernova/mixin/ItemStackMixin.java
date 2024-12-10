package net.fourthjose.supernova.mixin;

import java.util.function.Consumer;

import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.neoforged.neoforge.common.MutableDataComponentHolder;
import net.neoforged.neoforge.common.extensions.IItemStackExtension;

@Mixin(ItemStack.class)
public class ItemStackMixin implements IItemStackExtension, MutableDataComponentHolder {
	/**
	 * @param tooltipAdder The current tooltip list
	 * @param player       The player
	 * @param attribute    The attribute
	 * @param player       The attribute modifier
	 * @reason Add the
	 * @author FourthJose
	 */
	@Overwrite
	private void addModifierTooltip(Consumer<Component> tooltipAdder, @Nullable Player player,
			Holder<Attribute> attribute, AttributeModifier modifier) {
		double d0 = modifier.amount();
		boolean flag = false;
		if (player != null) {
			if (modifier.is(Item.BASE_ATTACK_DAMAGE_ID)) {
				d0 += player.getAttributeBaseValue(Attributes.ATTACK_DAMAGE);
				flag = true;
			} else if (modifier.is(Item.BASE_ATTACK_SPEED_ID)) {
				d0 += player.getAttributeBaseValue(Attributes.ATTACK_SPEED);
				flag = true;
			} else if (modifier.is(ResourceLocation.withDefaultNamespace("entity_interaction_range"))) {
				d0 += player.getAttributeBaseValue(Attributes.ENTITY_INTERACTION_RANGE);
				flag = true;
			}
		}

		double d1;
		if (modifier.operation() != Operation.ADD_MULTIPLIED_BASE
				&& modifier.operation() != Operation.ADD_MULTIPLIED_TOTAL) {
			if (attribute.is(Attributes.KNOCKBACK_RESISTANCE)) {
				d1 = d0 * 10.0;
			} else {
				d1 = d0;
			}
		} else {
			d1 = d0 * 100.0;
		}

		if (flag) {
			tooltipAdder.accept(CommonComponents.space()
					.append(Component.translatable("attribute.modifier.equals." + modifier.operation().id(),
							new Object[] { ItemAttributeModifiers.ATTRIBUTE_MODIFIER_FORMAT.format(d1),
									Component.translatable(((Attribute) attribute.value()).getDescriptionId()) }))
					.withStyle(ChatFormatting.LIGHT_PURPLE));
		} else if (d0 > 0.0) {
			tooltipAdder
					.accept(Component
							.translatable("attribute.modifier.plus." + modifier.operation().id(),
									new Object[] { ItemAttributeModifiers.ATTRIBUTE_MODIFIER_FORMAT.format(d1),
											Component
													.translatable(((Attribute) attribute.value()).getDescriptionId()) })
							.withStyle(((Attribute) attribute.value()).getStyle(true)));
		} else if (d0 < 0.0) {
			tooltipAdder
					.accept(Component
							.translatable("attribute.modifier.take." + modifier.operation().id(),
									new Object[] { ItemAttributeModifiers.ATTRIBUTE_MODIFIER_FORMAT.format(-d1),
											Component
													.translatable(((Attribute) attribute.value()).getDescriptionId()) })
							.withStyle(((Attribute) attribute.value()).getStyle(false)));
		}

	}

	@Shadow
	public boolean hasFoil() {
		return false;
	}

	@Shadow
	public Rarity getRarity() {
		return null;
	}

	@Shadow
	private Item getItem() {
		return null;
	}

	@Shadow
	private boolean isEnchanted() {
		return false;
	}

	@Shadow
	public void applyComponents(DataComponentPatch arg0) {
	}

	@Shadow
	public void applyComponents(DataComponentMap arg0) {
	}

	@Shadow
	public <T> @org.jetbrains.annotations.Nullable T remove(DataComponentType<? extends T> arg0) {
		return null;
	}

	@Shadow
	public <T> @Nullable T set(DataComponentType<? super T> arg0,
			@org.jetbrains.annotations.Nullable T arg1) {
		return null;
	}

	@Shadow
	public DataComponentMap getComponents() {
		return null;
	}
}