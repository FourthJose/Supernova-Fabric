package star.fourthjose.supernova.elements.extended.item.equipment;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.equipment.ArmorType;
import star.fourthjose.supernova.data.ArmorMaterials;

public class CustomArmorItem extends Item {
    private final ArmorMaterials material;
    private final ArmorType armorType;
    private final ItemAttributeModifiers defaultModifiers;

    public CustomArmorItem(ArmorMaterials material, ArmorType armorType, Item.Properties properties) {
        super(material.humanoidProperties(properties, armorType));
        this.material = material;
        this.armorType = armorType;
        this.defaultModifiers = material.humanoidModifiers(armorType);
    }

    public ArmorMaterials getMaterial() {
        return this.material;
    }

    public ArmorType getArmorType() {
        return this.armorType;
    }

    public ItemAttributeModifiers defaultModifiers() {
        return this.defaultModifiers;
    }
}