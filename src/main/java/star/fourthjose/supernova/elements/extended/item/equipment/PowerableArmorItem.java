package star.fourthjose.supernova.elements.extended.item.equipment;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import org.apache.commons.lang3.tuple.Triple;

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
import star.fourthjose.supernova.Supernova;
import star.fourthjose.supernova.data.ArmorMaterials;
import star.fourthjose.supernova.data.CoreMaterial;
import star.fourthjose.supernova.data.DataComponents;
import star.fourthjose.supernova.data.records.AttachedCore;
import star.fourthjose.supernova.elements.extended.ExtendedLayer;

@Deprecated
public class PowerableArmorItem extends CustomArmorItem {
    private static final String LAYER_TEXTURE_PATH = "textures/entity/equipment/custom/";
    private final int coreLayer;

    public

    PowerableArmorItem(ArmorMaterials material, ArmorType armorType, Item.Properties properties, int coreLayer) {
        super(material, armorType, properties);
        this.coreLayer = coreLayer;
    }

    public static Identifier obtainCoreTexture(ItemStack stack, ArmorMaterials armorMaterial,
                                               CoreMaterial material, ExtendedLayer layer) {
        AttachedCore core = stack.get(DataComponents.ATTACHED_CORE);
        if (core != null) {
            return Identifier.fromNamespaceAndPath(Supernova.ID,
                    LAYER_TEXTURE_PATH + armorMaterial.getName() + "/cores_" + layer.getId() + "/"
                            + core.getMaterialName() + ".png");
        }
        return null;
    }

    @Override
    public void inventoryTick(ItemStack stack, ServerLevel level, Entity entity, EquipmentSlot slot) {
        AttachedCore core = stack.get(DataComponents.ATTACHED_CORE);
        if (core != null) {
            ItemAttributeModifiers defaultModifiers = this.defaultModifiers();
            if (Objects.equals(stack.get(net.minecraft.core.component.DataComponents.ATTRIBUTE_MODIFIERS),
                    defaultModifiers)) {
                List<ItemAttributeModifiers.Entry> modifiers = defaultModifiers.modifiers();
                List<Triple<Holder<Attribute>, AttributeModifier, EquipmentSlotGroup>> attributes = core
                        .getBoosts(stack);

                List<ItemAttributeModifiers.Entry> updatedModifiers = modifiers.stream()
                        .flatMap(modifier -> attributes.stream()
                                .map(attribute -> {
                                    if (modifier.matches(attribute.getLeft(), attribute.getMiddle().id())) {
                                        int index = attributes.indexOf(attribute);
                                        Triple<Holder<Attribute>, AttributeModifier, EquipmentSlotGroup> updatedAttribute = core
                                                .getBoosts(stack, modifier.modifier().amount()).get(index);
                                        return new ItemAttributeModifiers.Entry(
                                                updatedAttribute.getLeft(),
                                                updatedAttribute.getMiddle(),
                                                updatedAttribute.getRight());
                                    }
                                    return modifier;
                                }))
                        .distinct()
                        .collect(Collectors.toList());

                stack.set(net.minecraft.core.component.DataComponents.ATTRIBUTE_MODIFIERS,
                        new ItemAttributeModifiers(ImmutableList.copyOf(updatedModifiers)));
            }
        }
    }

    public final int coreLayer() {
        return this.coreLayer;
    }
}