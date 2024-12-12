package net.fourthjose.supernova.mixin;

import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

import javax.annotation.Nullable;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import com.google.common.collect.Lists;
import com.ibm.icu.impl.locale.LikelySubtags.Data;

import net.fourthjose.supernova.Supernova;
import net.fourthjose.supernova.data.records.SingleInt;
import net.fourthjose.supernova.elements.extended.Rarities;
import net.fourthjose.supernova.elements.extended.item.CoreItem;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentHolder;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.component.PatchedDataComponentMap;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.AdventureModePredicate;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.MapItem;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.level.saveddata.maps.MapId;
import net.neoforged.neoforge.common.MutableDataComponentHolder;
import net.neoforged.neoforge.common.extensions.IItemStackExtension;
import net.neoforged.neoforge.common.util.AttributeTooltipContext;
import net.neoforged.neoforge.common.util.AttributeUtil;
import net.neoforged.neoforge.event.EventHooks;

@SuppressWarnings("unused")
@Mixin(ItemStack.class)
public final class ItemStackMixin implements DataComponentHolder, IItemStackExtension, MutableDataComponentHolder {
	/**
	 * @author FourthJose
	 */
	@Overwrite
	public List<Component> getTooltipLines(Item.TooltipContext tooltipContext, @Nullable Player player,
			TooltipFlag tooltipFlag) {
		boolean flag = this.getItem().shouldPrintOpWarning((ItemStack) (Object) this, player);
		if (!tooltipFlag.isCreative() && this.has(DataComponents.HIDE_TOOLTIP)) {
			return flag ? ((ItemStackAccessor) (Object) (ItemStack) (Object) this).getOpNbtWarning() : List.of();
		} else {
			List<Component> list = Lists.newArrayList();
			list.add(this.getStyledHoverName());
			if (!tooltipFlag.isAdvanced() && !this.has(DataComponents.CUSTOM_NAME)) {
				MapId mapid = (MapId) this.get(DataComponents.MAP_ID);
				if (mapid != null) {
					list.add(MapItem.getTooltipForId(mapid));
				}
			}

			Objects.requireNonNull(list);
			Consumer<Component> consumer = list::add;
			if (!this.has(DataComponents.HIDE_ADDITIONAL_TOOLTIP)) {
				this.getItem().appendHoverText((ItemStack) (Object) this, tooltipContext, list, tooltipFlag);
			}

			this.addToTooltip(DataComponents.JUKEBOX_PLAYABLE, tooltipContext, consumer, tooltipFlag);
			this.addToTooltip(DataComponents.TRIM, tooltipContext, consumer, tooltipFlag);
			this.addToTooltip(DataComponents.STORED_ENCHANTMENTS, tooltipContext, consumer, tooltipFlag);
			this.addToTooltip(DataComponents.ENCHANTMENTS, tooltipContext, consumer, tooltipFlag);
			this.addToTooltip(DataComponents.DYED_COLOR, tooltipContext, consumer, tooltipFlag);
			this.addToTooltip(DataComponents.LORE, tooltipContext, consumer, tooltipFlag);
			if (this.getItem() instanceof CoreItem core) {
				SingleInt purityData = this.get(net.fourthjose.supernova.data.DataComponents.CORE_PURITY.get());
				if (purityData != null) {
					int purity = purityData.get();
					String stringData = String.valueOf(purity);
					consumer.accept(Component.translatable("purity." + Supernova.ID).append(": ")
							.withStyle(ChatFormatting.GRAY)
							.append(Component.literal(stringData).withStyle(CoreItem.getRoller().Color(purity))));
					coreAttributeTooltip((ItemStack) (Object) this, consumer, player,
							core.getAttributes(purity));
				}
			}
			AttributeUtil.addAttributeTooltips((ItemStack) (Object) this, consumer,
					AttributeTooltipContext.of(player, tooltipContext, tooltipFlag));
			this.addToTooltip(DataComponents.UNBREAKABLE, tooltipContext, consumer, tooltipFlag);
			this.addToTooltip(DataComponents.OMINOUS_BOTTLE_AMPLIFIER, tooltipContext, consumer, tooltipFlag);
			this.addToTooltip(DataComponents.SUSPICIOUS_STEW_EFFECTS, tooltipContext, consumer, tooltipFlag);
			AdventureModePredicate adventuremodepredicate = (AdventureModePredicate) this.get(DataComponents.CAN_BREAK);
			if (adventuremodepredicate != null && adventuremodepredicate.showInTooltip()) {
				consumer.accept(CommonComponents.EMPTY);
				consumer.accept(AdventureModePredicate.CAN_BREAK_HEADER);
				adventuremodepredicate.addToTooltip(consumer);
			}

			AdventureModePredicate adventuremodepredicate1 = (AdventureModePredicate) this
					.get(DataComponents.CAN_PLACE_ON);
			if (adventuremodepredicate1 != null && adventuremodepredicate1.showInTooltip()) {
				consumer.accept(CommonComponents.EMPTY);
				consumer.accept(AdventureModePredicate.CAN_PLACE_HEADER);
				adventuremodepredicate1.addToTooltip(consumer);
			}

			if (tooltipFlag.isAdvanced()) {
				if (this.isDamaged()) {
					list.add(Component.translatable("item.durability",
							new Object[] { this.getMaxDamage() - this.getDamageValue(), this.getMaxDamage() }));
				}

				list.add(Component.literal(BuiltInRegistries.ITEM.getKey(this.getItem()).toString())
						.withStyle(ChatFormatting.DARK_GRAY));
				int i = this.getComponents().size();
				if (i > 0) {
					list.add(Component.translatable("item.components", new Object[] { i })
							.withStyle(ChatFormatting.DARK_GRAY));
				}
			}

			if (player != null && !this.getItem().isEnabled(player.level().enabledFeatures())) {
				list.add(((ItemStackAccessor) (Object) (ItemStack) (Object) this).getDisabledItemTooltip());
			}

			if (flag) {
				list.addAll(((ItemStackAccessor) (Object) (ItemStack) (Object) this).getOpNbtWarning());
			}

			EventHooks.onItemTooltip((ItemStack) (Object) this, player, list, tooltipFlag, tooltipContext);
			return list;
		}
	}

	@Shadow
	private int getDamageValue() {
		return 0;
	}

	@Shadow
	private int getMaxDamage() {
		return 0;
	}

	@Overwrite
	public Component getStyledHoverName() {
		MutableComponent mutablecomponent = Component.empty().append(this.getHoverName())
				.withStyle(this.getRarity().getStyleModifier());
		if (this.has(DataComponents.CUSTOM_NAME)) {
			mutablecomponent.withStyle(ChatFormatting.ITALIC);
		}

		return mutablecomponent;
	}

	@Shadow
	public Component getHoverName() {
		return null;
	}

	@Overwrite
	public Component getItemName() {
		SingleInt corePurity = this.get(net.fourthjose.supernova.data.DataComponents.CORE_PURITY);
		Component name = this.getItem().getName((ItemStack) (Object) this);
		if (this.getItem() instanceof CoreItem && corePurity != null) {
			return CoreItem.getRoller().Purity(corePurity.get()).getLeft()
					.append(CommonComponents.SPACE).append(MutableComponent.create(name.getContents()));
		}
		return this.getItem().getName((ItemStack) (Object) this);
	}

	private void coreAttributeTooltip(ItemStack stack, Consumer<Component> tooltip, @Nullable Player player,
			ItemAttributeModifiers modifiers) {
		if (!modifiers.modifiers().isEmpty()) {
			tooltip.accept(Component.empty());
			tooltip.accept(
					Component.translatable("core.supernova.when_applied.on_" + ((CoreItem) stack.getItem()).getSlotString())
							.append(Component.literal(":")).withStyle(ChatFormatting.GRAY));
		}
		for (ItemAttributeModifiers.Entry m : modifiers.modifiers()) {
			Holder<Attribute> attribute = m.attribute();
			AttributeModifier modifier = m.modifier();
			double d0 = modifier.amount();
			boolean flag = false;

			double d1;
			if (modifier.operation() != Operation.ADD_MULTIPLIED_BASE
					&& modifier.operation() != Operation.ADD_MULTIPLIED_TOTAL) {
				if (attribute == Attributes.KNOCKBACK_RESISTANCE) {
					d1 = d0 * 10.0;
				} else {
					d1 = d0;
				}
			} else {
				d1 = d0 * 100.0;
			}

			if (d0 > 0.0) {
				tooltip
						.accept(Component
								.translatable("attribute.modifier.plus." + modifier.operation().id(),
										new Object[] { ItemAttributeModifiers.ATTRIBUTE_MODIFIER_FORMAT.format(d1),
												Component
														.translatable(
																((Attribute) attribute.value()).getDescriptionId()) })
								.withStyle(((Attribute) attribute.value()).getStyle(true)));
			} else if (d0 < 0.0) {
				tooltip
						.accept(Component
								.translatable("attribute.modifier.take." + modifier.operation().id(),
										new Object[] { ItemAttributeModifiers.ATTRIBUTE_MODIFIER_FORMAT.format(-d1),
												Component
														.translatable(
																((Attribute) attribute.value()).getDescriptionId()) })
								.withStyle(((Attribute) attribute.value()).getStyle(false)));
			}
		}
	}

	@Shadow
	public boolean hasFoil() {
		return false;
	}

	@Shadow
	public boolean isDamaged() {
		return false;
	}

	@Overwrite
	public Rarity getRarity() {
		Rarity rarity = (Rarity) this.getOrDefault(DataComponents.RARITY, Rarity.COMMON);
		SingleInt purity = this.get(net.fourthjose.supernova.data.DataComponents.CORE_PURITY);
		if (this.getItem() instanceof CoreItem && purity != null) {
			rarity = CoreItem.getRoller().Purity(purity.get()).getRight();
		}
		if (this.isEnchanted()) {
			return switch (rarity.ordinal()) {
				case 0, 1 -> Rarity.RARE;
				case 2 -> Rarity.EPIC;
				case 3 -> Rarities.LEGENDARY.getValue();
				default -> rarity;
			};
		} else {
			return rarity;
		}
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
	@Nullable
	public <T> T remove(DataComponentType<? extends T> arg0) {
		return null;
	}

	@Shadow
	@Nullable
	public <T> T set(DataComponentType<? super T> arg0, @Nullable T arg1) {
		return null;
	}

	@Shadow
	public DataComponentMap getComponents() {
		return null;
	}
}