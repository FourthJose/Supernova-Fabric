package star.fourthjose.supernova.mixin;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlotGroup;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentHolder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentUtils;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import star.fourthjose.supernova.Supernova;
import star.fourthjose.supernova.data.records.AttachedCore;
import star.fourthjose.supernova.elements.extended.ExtendedLayer;
import star.fourthjose.supernova.elements.extended.Rarities;
import star.fourthjose.supernova.elements.extended.item.AttachableItem;
import star.fourthjose.supernova.elements.extended.item.CoreItem;
import star.fourthjose.supernova.elements.extended.item.ModelCacheLoggerItem;
import star.fourthjose.supernova.elements.extended.item.equipment.PowerableArmorItem;
import star.fourthjose.supernova.elements.extended.item.equipment.SpecialArmorItem;
import star.fourthjose.supernova.misc.AttributeBaker;
import star.fourthjose.supernova.misc.PurityRoller;
import star.fourthjose.supernova.misc.Tierer;

@Mixin(ItemStack.class)
public abstract class ItemStackMixin implements DataComponentHolder {

    @Inject(method = "getTooltipLines", at = @At("RETURN"))
    private void appendSupernovaTooltips(Item.TooltipContext context, @Nullable Player player, TooltipFlag tooltipFlag, CallbackInfoReturnable<List<Component>> callback) {
        List<Component> tooltip = callback.getReturnValue();
        if (tooltip.isEmpty()) {
            return;
        }

        if (this.getItem() instanceof AttachableItem attachable) {
            if (attachable.isTierable()) {
                Integer tier = this.get(star.fourthjose.supernova.data.DataComponents.TIER);
                if (tier != null) {
                    tooltip.add(Component.translatable("attachable." + Supernova.ID + ".tier")
                            .append(": ")
                            .withStyle(ChatFormatting.GRAY)
                            .append(Component.literal(String.valueOf(tier))
                                    .withStyle(Tierer.tierColor(tier, attachable.getMaxTier()))));
                }
            }

            List<ItemAttributeModifiers.Entry> baked = AttributeBaker.bake((ItemStack) (Object) this);
            if (!baked.isEmpty()) {
                record ModKey(Holder<Attribute> attribute, Identifier id) {}
                Map<ModKey, ItemAttributeModifiers.Entry> unique = new LinkedHashMap<>();
                for (ItemAttributeModifiers.Entry entry : baked) {
                    unique.putIfAbsent(new ModKey(entry.attribute(), entry.modifier().id()), entry);
                }

                Component slotText = formatAttachableSlots(attachable.getSlots());
                tooltip.add(Component.empty());
                tooltip.add(Component.translatable("attachable." + Supernova.ID + ".when_applied", slotText)
                        .append(Component.literal(":"))
                        .withStyle(ChatFormatting.GRAY));
                for (ItemAttributeModifiers.Entry entry : unique.values()) {
                    appendAttributeLine(entry, tooltip::add, false);
                }
            }
        }

        if (this.getItem() instanceof SpecialArmorItem specialArmor) {
            List<ItemStack> layers = SpecialArmorItem.layerItems((ItemStack) (Object) this);
            tooltip.add(CommonComponents.EMPTY);
            tooltip.add(Component.translatable("attached_layers." + Supernova.ID)
                    .append(": ")
                    .withStyle(ChatFormatting.GRAY));
            if (layers.isEmpty()) {
                tooltip.add(Component.translatable("attached_layers." + Supernova.ID + ".none")
                        .withStyle(ChatFormatting.DARK_GRAY));
            } else {
                EquipmentSlotGroup armorSlot = EquipmentSlotGroup.bySlot(specialArmor.getArmorType().getSlot());
                for (ItemStack layerStack : layers) {
                    MutableComponent line = layerStack.getItemName().copy();
                    if (layerStack.getItem() instanceof AttachableItem attachable && attachable.isTierable()) {
                        Integer tier = layerStack.get(star.fourthjose.supernova.data.DataComponents.TIER);
                        if (tier != null) {
                            line = line.withStyle(Tierer.tierColor(tier, attachable.getMaxTier()))
                                    .append(CommonComponents.SPACE)
                                    .append(ComponentUtils.wrapInSquareBrackets(
                                            Component.literal(tier + "/" + attachable.getMaxTier()))
                                            .withStyle(ChatFormatting.GRAY));
                        }
                    }
                    tooltip.add(line.append(":"));
                    for (ItemAttributeModifiers.Entry entry : AttributeBaker.bake(layerStack)) {
                        if (entry.slot() == armorSlot) {
                            appendAttributeLine(entry, tooltip::add, true);
                        }
                    }
                }
            }
        }

        if (this.getItem() instanceof CoreItem core) {
            Integer purity = this.get(star.fourthjose.supernova.data.DataComponents.CORE_PURITY);
            if (purity != null) {
                tooltip.add(Component.translatable("purity." + Supernova.ID).append(": ").withStyle(ChatFormatting.GRAY).append(Component.literal(String.valueOf(purity)).withStyle(core.getRoller().Color(purity))));

                this.coreAttributeTooltip((ItemStack) (Object) this, tooltip::add, core.getAttributes(purity), true);
            }
        }

        if (this.getItem() instanceof PowerableArmorItem) {
            AttachedCore core = this.get(star.fourthjose.supernova.data.DataComponents.ATTACHED_CORE);
            tooltip.add(CommonComponents.EMPTY);
            tooltip.add(Component.translatable("attached_core." + Supernova.ID).append(": ").withStyle(ChatFormatting.GRAY));
            if (core != null) {
                ItemStack coreStack = core.getCore();
                CoreItem coreItem = (CoreItem) coreStack.getItem();
                PurityRoller roller = coreItem.getRoller();
                int purity = core.getPurity();
                tooltip.add(Component.translatable("attached_core." + Supernova.ID + ".core", roller.Purity(purity).getLeft(), coreItem.getMaterial().getKey()).append(CommonComponents.SPACE).append(ComponentUtils.wrapInSquareBrackets(Component.literal(purity + "/" + coreItem.getMaterial().getMaxPurity())).withStyle(ChatFormatting.GRAY)).append(":").withStyle(roller.Color(purity)));
                this.coreAttributeTooltip(coreStack, tooltip::add, coreItem.getAttributes(purity), false);
            } else {
                tooltip.add(Component.translatable("attached_core." + Supernova.ID + ".none").withStyle(ChatFormatting.DARK_GRAY));
            }
        }
    }

    @Inject(method = "getItemName", at = @At("HEAD"), cancellable = true)
    private void modifyItemName(CallbackInfoReturnable<Component> callback) {
        Item item = this.getItem();
        if (item instanceof AttachableItem attachable && attachable.isTierable()) {
            Integer tier = this.get(star.fourthjose.supernova.data.DataComponents.TIER);
            if (tier != null) {
                Component baseName = attachable.getName((ItemStack) (Object) this);
                callback.setReturnValue(Component.translatable(
                        "item." + Supernova.ID + ".core",
                        Tierer.tierInfo(tier, attachable.getMaxTier()).label(),
                        baseName));
            }
        } else if (item instanceof CoreItem core) {
            Integer corePurity = this.get(star.fourthjose.supernova.data.DataComponents.CORE_PURITY);
            if (corePurity != null) {
                Component baseName = core.getName((ItemStack) (Object) this);
                callback.setReturnValue(Component.translatable("item." + Supernova.ID + ".core", core.getRoller().Purity(corePurity).getLeft(), baseName));
            }
        } else if (item instanceof ModelCacheLoggerItem && Supernova.getCollector() != null) {
            Component baseName = item.getName((ItemStack) (Object) this);
            callback.setReturnValue(MutableComponent.create(baseName.getContents()).append(Component.literal(" [" + Supernova.getCollector().modelCacheSize() + " models in cache]")));
        }
    }

    private void coreAttributeTooltip(ItemStack stack, Consumer<Component> tooltip, ItemAttributeModifiers modifiers, boolean longDescriptor) {
        if (!modifiers.modifiers().isEmpty() && longDescriptor) {
            tooltip.accept(Component.empty());
            tooltip.accept(Component.translatable("core.supernova.when_applied.on", ((CoreItem) stack.getItem()).getSlotObj().getKey()).append(Component.literal(":")).withStyle(ChatFormatting.GRAY));
        }
        for (ItemAttributeModifiers.Entry m : modifiers.modifiers()) {
            appendAttributeLine(m, tooltip, !longDescriptor);
        }
    }

    private static Component formatAttachableSlots(List<EquipmentSlotGroup> slots) {
        if (slots.size() >= 4) {
            return Component.translatable("attachable.layer." + Supernova.ID + ".armor");
        }
        MutableComponent combined = Component.empty();
        boolean first = true;
        for (EquipmentSlotGroup slot : slots) {
            ExtendedLayer layer = switch (slot) {
                case HEAD -> ExtendedLayer.HELMET;
                case CHEST -> ExtendedLayer.CHESTPLATE;
                case LEGS -> ExtendedLayer.LEGGINGS;
                case FEET -> ExtendedLayer.BOOTS;
                default -> null;
            };
            if (layer == null) {
                continue;
            }
            if (!first) {
                combined.append(", ");
            }
            combined.append(layer.getKey());
            first = false;
        }
        return combined;
    }

    private static void appendAttributeLine(ItemAttributeModifiers.Entry m, Consumer<Component> tooltip, boolean indent) {
        Holder<Attribute> attribute = m.attribute();
        AttributeModifier modifier = m.modifier();
        double d0 = modifier.amount();
        int id = modifier.operation().id();

        double d1;
        if (modifier.operation() != Operation.ADD_MULTIPLIED_BASE && modifier.operation() != Operation.ADD_MULTIPLIED_TOTAL) {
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

        MutableComponent addSpacing = indent ? Component.literal(" ") : Component.empty();

        if (d0 > 0.0) {
            tooltip.accept(addSpacing.append(Component.translatable("attribute.modifier.plus." + id, ItemAttributeModifiers.ATTRIBUTE_MODIFIER_FORMAT.format(d1), Component.translatable(attribute.value().getDescriptionId())).withStyle(attribute.value().getStyle(true))));
        } else if (d0 < 0.0) {
            tooltip.accept(addSpacing.append(Component.translatable("attribute.modifier.take." + modifier.operation().id(), ItemAttributeModifiers.ATTRIBUTE_MODIFIER_FORMAT.format(-d1), Component.translatable(attribute.value().getDescriptionId())).withStyle(attribute.value().getStyle(false))));
        }
    }

    @Inject(method = "getRarity", at = @At("RETURN"), cancellable = true)
    public void modifyRarityCriteria(CallbackInfoReturnable<Rarity> callback) {
        Rarity baseRarity = this.getOrDefault(DataComponents.RARITY, Rarity.COMMON);

        if (this.getItem() instanceof AttachableItem attachable && attachable.isTierable()) {
            Integer tier = this.get(star.fourthjose.supernova.data.DataComponents.TIER);
            if (tier != null) {
                baseRarity = Tierer.tierInfo(tier, attachable.getMaxTier()).rarity();
                callback.setReturnValue(baseRarity);
            }
        }

        Integer purity = this.get(star.fourthjose.supernova.data.DataComponents.CORE_PURITY);
        if (this.getItem() instanceof CoreItem core && purity != null) {
            baseRarity = core.getRoller().Purity(purity).getRight();
            callback.setReturnValue(baseRarity);
        }

        if (baseRarity == Rarity.EPIC && this.isEnchanted()) {
            callback.setReturnValue(Rarities.LEGENDARY);
        }
    }

    @Shadow
    public abstract Item getItem();

    @Shadow
    public abstract boolean isEnchanted();

    @Shadow
    public DataComponentMap getComponents() {
        return null;
    }
}