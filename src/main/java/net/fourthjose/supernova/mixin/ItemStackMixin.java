package net.fourthjose.supernova.mixin;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

import javax.annotation.Nullable;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

import com.google.common.collect.Lists;
import com.ibm.icu.impl.locale.LikelySubtags.Data;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;

import net.fourthjose.supernova.Supernova;
import net.fourthjose.supernova.data.records.AttachedCore;
import net.fourthjose.supernova.elements.extended.Rarities;
import net.fourthjose.supernova.elements.extended.item.CoreItem;
import net.fourthjose.supernova.elements.extended.item.ModelCacheLoggerItem;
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
	@Inject(method = "getTooltipLines", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;addToTooltip(Lnet/minecraft/core/component/DataComponentType;Lnet/minecraft/world/item/Item$TooltipContext;Ljava/util/function/Consumer;Lnet/minecraft/world/item/TooltipFlag;)V", ordinal = 5, shift = At.Shift.AFTER))
	private void insertCoreData(Item.TooltipContext context, @Nullable Player player, TooltipFlag tooltipFlag,
			CallbackInfoReturnable<List<Component>> callback,
			@Local LocalRef<Consumer<Component>> consumer) {
		if (this.getItem() instanceof CoreItem core) {
			Integer purity = this.get(net.fourthjose.supernova.data.DataComponents.CORE_PURITY.get());
			if (purity != null) {
				String stringData = String.valueOf(purity);

				consumer.get().accept(Component.translatable("purity." + Supernova.ID).append(": ")
						.withStyle(ChatFormatting.GRAY)
						.append(Component.literal(stringData).withStyle(core.getRoller().Color(purity))));

				coreAttributeTooltip((ItemStack) (Object) this, consumer.get(), null, core.getAttributes(purity));
			}
		}

		AttachedCore attachedCore = this.get(net.fourthjose.supernova.data.DataComponents.ATTACHED_CORE.get());
		if (attachedCore != null) {
			consumer.get().accept(Component.literal(attachedCore.getMaterial().getName()));
		}
	}

	@Inject(method = "getItemName", at = @At("HEAD"), cancellable = true)
	private void modifyItemName(CallbackInfoReturnable<Component> callback) {
		Integer corePurity = this.get(net.fourthjose.supernova.data.DataComponents.CORE_PURITY.get());
		Component name = this.getItem().getName((ItemStack) (Object) this);
		if (this.getItem() instanceof CoreItem core && corePurity != null) {
			callback.setReturnValue(core.getRoller().Purity(corePurity).getLeft()
					.append(CommonComponents.SPACE).append(MutableComponent.create(name.getContents())));
		}
		if (this.getItem() instanceof ModelCacheLoggerItem) {
			callback.setReturnValue(MutableComponent.create(name.getContents()).append(Component
					.literal(" [" + String.valueOf(Supernova.getCollector().modelCacheSize()) + " models in cache]")));
		}
	}

	private void coreAttributeTooltip(ItemStack stack, Consumer<Component> tooltip, @Nullable Player player,
			ItemAttributeModifiers modifiers) {
		if (!modifiers.modifiers().isEmpty()) {
			tooltip.accept(Component.empty());
			tooltip.accept(Component.translatable("core.supernova.when_applied.on_" + ((CoreItem) stack.getItem())
					.getSlotString()).append(Component.literal(":")).withStyle(ChatFormatting.GRAY));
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
				tooltip.accept(Component.translatable("attribute.modifier.plus." + modifier.operation().id(),
						new Object[] { ItemAttributeModifiers.ATTRIBUTE_MODIFIER_FORMAT.format(d1),
								Component.translatable(((Attribute) attribute.value()).getDescriptionId()) })
						.withStyle(((Attribute) attribute.value()).getStyle(true)));
			} else if (d0 < 0.0) {
				tooltip.accept(Component.translatable("attribute.modifier.take." + modifier.operation().id(),
						new Object[] { ItemAttributeModifiers.ATTRIBUTE_MODIFIER_FORMAT.format(-d1),
								Component.translatable(((Attribute) attribute.value()).getDescriptionId()) })
						.withStyle(((Attribute) attribute.value()).getStyle(false)));
			}
		}
	}

	/**
	 * @author FourthJose
	 */
	@Inject(method = "getRarity", at = @At("RETURN"), cancellable = true)
	public void modifyRarityCriteria(CallbackInfoReturnable<Rarity> callback, @Local LocalRef<Rarity> rarity) {
		Integer purity = this.get(net.fourthjose.supernova.data.DataComponents.CORE_PURITY);
		if (this.getItem() instanceof CoreItem core && purity != null) {
			rarity.set(core.getRoller().Purity(purity).getRight());
			callback.setReturnValue(rarity.get());
		}

		if (rarity.get().ordinal() == 3 && this.isEnchanted()) {
			rarity.set(Rarities.LEGENDARY.getValue());
			callback.setReturnValue(rarity.get());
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