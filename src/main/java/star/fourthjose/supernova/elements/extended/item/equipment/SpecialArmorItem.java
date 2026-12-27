package star.fourthjose.supernova.elements.extended.item.equipment;

import com.google.common.collect.ImmutableList;
import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.equipment.ArmorType;
import org.jspecify.annotations.NonNull;
import star.fourthjose.supernova.data.ArmorMaterials;
import star.fourthjose.supernova.data.DataComponents;
import star.fourthjose.supernova.misc.AttributeBaker;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class SpecialArmorItem extends CustomArmorItem {
    private final int maxLayers;

    public SpecialArmorItem(ArmorMaterials material, ArmorType armorType, Item.Properties properties, int maxLayers) {
        super(material, armorType, properties);
        this.maxLayers = maxLayers;
    }

    public final int getMaxLayers() {
        return this.maxLayers;
    }

    public static List<ItemStack> layerItems(ItemStack stack) {
        List<ItemStack> items = stack.get(DataComponents.ATTACHED_LAYERS);
        if (items == null || items.isEmpty()) {
            return List.of();
        }

        return items.stream().filter(item -> !item.isEmpty()).toList();
    }

    @Override
    public void inventoryTick(@NonNull ItemStack stack, @NonNull ServerLevel level, @NonNull Entity entity, EquipmentSlot slot) {
        List<ItemStack> layerItems = layerItems(stack);
        if (layerItems == null || layerItems.isEmpty()) {
            return;
        }

        ItemAttributeModifiers defaultModifiers = this.defaultModifiers();
        ItemAttributeModifiers currentModifiers = stack.get(net.minecraft.core.component.DataComponents.ATTRIBUTE_MODIFIERS);
        if (!Objects.equals(currentModifiers, defaultModifiers)) {
            return;
        }

        record ModifierKey(Holder<Attribute> attribute, Identifier id, EquipmentSlotGroup slot) {}
        Map<ModifierKey, ItemAttributeModifiers.Entry> merged = new LinkedHashMap<>();

        for (ItemAttributeModifiers.Entry entry : defaultModifiers.modifiers()) {
            merged.put(new ModifierKey(entry.attribute(), entry.modifier().id(), entry.slot()), entry);
        }

        boolean changed = false;
        EquipmentSlotGroup armorSlot = EquipmentSlotGroup.bySlot(this.getArmorType().getSlot());
        for (ItemStack layerItem : layerItems) {
            for (ItemAttributeModifiers.Entry entry : AttributeBaker.bake(layerItem)) {
                if (entry.slot() != armorSlot) {
                    continue;
                }
                ModifierKey key = new ModifierKey(entry.attribute(), entry.modifier().id(), entry.slot());
                merged.merge(key, entry, (existing, incoming) -> new ItemAttributeModifiers.Entry(
                        existing.attribute(),
                        new AttributeModifier(
                                existing.modifier().id(),
                                existing.modifier().amount() + incoming.modifier().amount(),
                                existing.modifier().operation()
                        ),
                        existing.slot()
                ));
                changed = true;
            }
        }

        if (changed) {
            stack.set(
                    net.minecraft.core.component.DataComponents.ATTRIBUTE_MODIFIERS,
                    new ItemAttributeModifiers(ImmutableList.copyOf(merged.values()))
            );
        }
    }
}