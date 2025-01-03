package star.fourthjose.supernova.mixin;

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

import star.fourthjose.supernova.Supernova;
import star.fourthjose.supernova.data.records.AttachedCore;
import star.fourthjose.supernova.elements.extended.Rarities;
import star.fourthjose.supernova.elements.extended.item.CoreItem;
import star.fourthjose.supernova.elements.extended.item.ModelCacheLoggerItem;
import star.fourthjose.supernova.elements.extended.item.equipment.PowerableArmorItem;
import star.fourthjose.supernova.misc.PurityRoller;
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
import net.minecraft.network.chat.ComponentUtils;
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
	@Inject(method = "getTooltipLines", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;addToTooltip(Lnet/minecraft/core/component/DataComponentType;Lnet/minecraft/world/item/Item$TooltipContext;Ljava/util/function/Consumer;Lnet/minecraft/world/item/TooltipFlag;)V", ordinal = 6))
	private void insertCoreData(Item.TooltipContext context, @Nullable Player player, TooltipFlag tooltipFlag,
			CallbackInfoReturnable<List<Component>> callback,
			@Local LocalRef<Consumer<Component>> consumer) {
		if (this.getItem() instanceof CoreItem core) {
			Integer purity = this.get(star.fourthjose.supernova.data.DataComponents.CORE_PURITY.get());
			if (purity != null) {
				String stringData = String.valueOf(purity);

				consumer.get().accept(Component.translatable("purity." + Supernova.ID).append(": ")
						.withStyle(ChatFormatting.GRAY)
						.append(Component.literal(stringData).withStyle(core.getRoller().Color(purity))));

				coreAttributeTooltip((ItemStack) (Object) this, consumer.get(), core.getAttributes(purity), true);
			}
		}
	}

	@Inject(method = "getTooltipLines", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;addToTooltip(Lnet/minecraft/core/component/DataComponentType;Lnet/minecraft/world/item/Item$TooltipContext;Ljava/util/function/Consumer;Lnet/minecraft/world/item/TooltipFlag;)V", ordinal = 5, shift = At.Shift.AFTER))
	private void attachedCoreData(Item.TooltipContext context, @Nullable Player player, TooltipFlag tooltipFlag,
			CallbackInfoReturnable<List<Component>> callback,
			@Local LocalRef<Consumer<Component>> consumer) {
		if (this.getItem() instanceof PowerableArmorItem powerable) {
			AttachedCore core = this.get(star.fourthjose.supernova.data.DataComponents.ATTACHED_CORE);
			consumer.get().accept(CommonComponents.EMPTY);
			consumer.get().accept(Component.translatable("attached_core." + Supernova.ID).append(": ")
					.withStyle(ChatFormatting.GRAY));
			if (core != null) {
				ItemStack coreStack = core.getCore();
				CoreItem coreItem = (CoreItem) coreStack.getItem();
				PurityRoller roller = coreItem.getRoller();
				int purity = core.getPurity();
				consumer.get().accept(Component
						.translatable("attached_core." + Supernova.ID + ".core",
								new Object[] { roller.Purity(purity).getLeft(), coreItem.getMaterial().getKey() })
						.append(CommonComponents.SPACE).append(ComponentUtils.wrapInSquareBrackets(
								Component.literal(String.valueOf(purity) + "/" + coreItem.getMaterial().getMaxPurity()))
								.withStyle(ChatFormatting.GRAY))
						.append(":").withStyle(roller.Color(purity)));
				coreAttributeTooltip(coreStack, consumer.get(), coreItem.getAttributes(purity), false);
			} else {
				consumer.get().accept(Component.translatable("attached_core." + Supernova.ID + ".none")
						.withStyle(ChatFormatting.DARK_GRAY));
			}
		}
	}

	@Inject(method = "getItemName", at = @At("HEAD"), cancellable = true)
	private void modifyItemName(CallbackInfoReturnable<Component> callback) {
		Integer corePurity = this.get(star.fourthjose.supernova.data.DataComponents.CORE_PURITY.get());
		Component name = this.getItem().getName((ItemStack) (Object) this);
		if (this.getItem() instanceof CoreItem core && corePurity != null) {
			callback.setReturnValue(Component.translatable("item." + Supernova.ID + ".core", new Object[] {
					core.getRoller().Purity(corePurity).getLeft(),
					core.getName() }));
		}
		if (this.getItem() instanceof ModelCacheLoggerItem) {
			callback.setReturnValue(MutableComponent.create(name.getContents()).append(Component
					.literal(" [" + String.valueOf(Supernova.getCollector().modelCacheSize()) + " models in cache]")));
		}
	}

	private void coreAttributeTooltip(ItemStack stack, Consumer<Component> tooltip, ItemAttributeModifiers modifiers,
			boolean longDescriptor) {
		if (!modifiers.modifiers().isEmpty() && longDescriptor) {
			tooltip.accept(Component.empty());
			tooltip.accept(Component
					.translatable("core.supernova.when_applied.on",
							new Object[] { ((CoreItem) stack.getItem()).getSlotObj().getKey() })
					.append(Component.literal(":")).withStyle(ChatFormatting.GRAY));
		}
		for (ItemAttributeModifiers.Entry m : modifiers.modifiers()) {
			Holder<Attribute> attribute = m.attribute();
			AttributeModifier modifier = m.modifier();
			double d0 = modifier.amount();
			int id = modifier.operation().id();

			double d1;
			if (modifier.operation() != Operation.ADD_MULTIPLIED_BASE
					&& modifier.operation() != Operation.ADD_MULTIPLIED_TOTAL) {
				if (attribute == Attributes.KNOCKBACK_RESISTANCE) {
					d1 = d0 * 10.0;
					id = 2;
				} else if (attribute == Attributes.MOVEMENT_SPEED) {
					d1 = d0 * 1000.0;
					id = 2;
				} else {
					d1 = d0;
				}
			} else {
				d1 = d0 * 100.0;
			}

			MutableComponent addSpacing = longDescriptor ? Component.empty() : Component.literal(" ");

			if (d0 > 0.0) {
				tooltip.accept(addSpacing.append(Component
						.translatable("attribute.modifier.plus." + id,
								new Object[] { ItemAttributeModifiers.ATTRIBUTE_MODIFIER_FORMAT.format(d1),
										Component.translatable(((Attribute) attribute.value()).getDescriptionId()) })
						.withStyle(((Attribute) attribute.value()).getStyle(true))));
			} else if (d0 < 0.0) {
				tooltip.accept(addSpacing.append(Component
						.translatable("attribute.modifier.take." + modifier.operation().id(),
								new Object[] { ItemAttributeModifiers.ATTRIBUTE_MODIFIER_FORMAT.format(-d1),
										Component.translatable(((Attribute) attribute.value()).getDescriptionId()) })
						.withStyle(((Attribute) attribute.value()).getStyle(false))));
			}
		}
	}

	/**
	 * @author FourthJose
	 */
	@Inject(method = "getRarity", at = @At("RETURN"), cancellable = true)
	public void modifyRarityCriteria(CallbackInfoReturnable<Rarity> callback, @Local LocalRef<Rarity> rarity) {
		Integer purity = this.get(star.fourthjose.supernova.data.DataComponents.CORE_PURITY);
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