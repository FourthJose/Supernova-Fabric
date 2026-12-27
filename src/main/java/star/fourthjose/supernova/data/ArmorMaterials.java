package star.fourthjose.supernova.data;

import java.util.Map;

import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;
import star.fourthjose.supernova.Supernova;
import star.fourthjose.supernova.mixin.ArmorMaterialAccessor;

public enum ArmorMaterials implements net.minecraft.world.item.equipment.ArmorMaterials {
    TITANIUM("titanium", 28, Map.of(
            ArmorType.BOOTS, 2,
            ArmorType.LEGGINGS, 5,
            ArmorType.CHESTPLATE, 7,
            ArmorType.HELMET, 2,
            ArmorType.BODY, 10),
            20, SoundEvents.ARMOR_EQUIP_IRON, 0.0F, 0.0F, Tags.Items.REPAIRS_TITANIUM_ARMOR,
            createId("titanium")),
    TITANIC("titanic", 40, Map.of(
            ArmorType.BOOTS, 35,
            ArmorType.LEGGINGS, 50,
            ArmorType.CHESTPLATE, 60,
            ArmorType.HELMET, 40,
            ArmorType.BODY, 50),
            20, SoundEvents.ARMOR_EQUIP_IRON, 3.0F, 0.25F, Map.of(Attributes.MOVEMENT_SPEED, -0.0075D),
            Tags.Items.REPAIRS_TITANIC_ARMOR, createId("titanic")),
    FABRIC("fabric", 10, Map.of(
            ArmorType.BOOTS, 1,
            ArmorType.LEGGINGS, 2,
            ArmorType.CHESTPLATE, 3,
            ArmorType.HELMET, 1,
            ArmorType.BODY, 3),
            15, SoundEvents.ARMOR_EQUIP_LEATHER, 0.0F, 0.0F,
            Tags.Items.REPAIRS_FABRIC_ARMOR, createId("fabric")),
    FINE_LEATHER("fine_leather", 12, Map.of(
            ArmorType.BOOTS, 1,
            ArmorType.LEGGINGS, 2,
            ArmorType.CHESTPLATE, 3,
            ArmorType.HELMET, 1,
            ArmorType.BODY, 3),
            15, SoundEvents.ARMOR_EQUIP_LEATHER, 0.0F, 0.0F,
            Tags.Items.REPAIRS_FINE_LEATHER_ARMOR, createId("fine_leather"));

    private final String name;
    private final int durability;
    private final Map<ArmorType, Integer> defense;
    private final int enchantmentValue;
    private final Holder<SoundEvent> equipSound;
    private final float toughness;
    private final float knockbackResistance;
    private final TagKey<Item> repairIngredient;
    private final ResourceKey<EquipmentAsset> assetId;
    private final ArmorMaterial material;
    private final Map<Holder<Attribute>, Double> extraAttributes;

    ArmorMaterials(String name, int durability, Map<ArmorType, Integer> defense, int enchantmentValue,
                   Holder<SoundEvent> equipSound, float toughness, float knockbackResistance, TagKey<Item> repairIngredient,
                   ResourceKey<EquipmentAsset> assetId) {
        this(name, durability, defense, enchantmentValue, equipSound, toughness, knockbackResistance, Map.of(),
                repairIngredient, assetId);
    }

    ArmorMaterials(String name, int durability, Map<ArmorType, Integer> defense, int enchantmentValue,
                   Holder<SoundEvent> equipSound, float toughness, float knockbackResistance,
                   Map<Holder<Attribute>, Double> extraAttributes, TagKey<Item> repairIngredient,
                   ResourceKey<EquipmentAsset> assetId) {
        this.name = name;
        this.durability = durability;
        this.defense = defense;
        this.enchantmentValue = enchantmentValue;
        this.equipSound = equipSound;
        this.toughness = toughness;
        this.knockbackResistance = knockbackResistance;
        this.repairIngredient = repairIngredient;
        this.assetId = assetId;
        this.extraAttributes = extraAttributes;
        this.material = new ArmorMaterial(durability, defense, enchantmentValue, equipSound, toughness,
                knockbackResistance, repairIngredient, assetId);
    }

    public Item.Properties humanoidProperties(Item.Properties properties, ArmorType armorType) {
        return properties.humanoidArmor(this.get(), armorType).attributes(humanoidModifiers(armorType));
    }

    public ItemAttributeModifiers humanoidModifiers(ArmorType armorType) {
        ItemAttributeModifiers attributes = ((ArmorMaterialAccessor) (Object) this.get())
                .invokeCreateAttributes(armorType);
        Identifier identifier = Identifier.withDefaultNamespace("armor." + armorType.getName());
        for (Map.Entry<Holder<Attribute>, Double> entry : this.extraAttributes().entrySet()) {
            Holder<Attribute> attribute = entry.getKey();
            Double adder = entry.getValue();
            if (attribute != null && adder != null) {
                attributes = attributes.withModifierAdded(attribute,
                        new AttributeModifier(identifier, adder, Operation.ADD_VALUE),
                        EquipmentSlotGroup.bySlot(armorType.getSlot()));
            }
        }
        return attributes;
    }

    public ArmorMaterial get() {
        return this.material;
    }

    public String getName() {
        return this.name;
    }

    public int durability() {
        return this.durability;
    }

    public Map<ArmorType, Integer> defense() {
        return this.defense;
    }

    public int enchantmentValue() {
        return this.enchantmentValue;
    }

    public Holder<SoundEvent> equipSound() {
        return this.equipSound;
    }

    public float toughness() {
        return this.toughness;
    }

    public float knockbackResistance() {
        return this.knockbackResistance;
    }

    public TagKey<Item> repairIngredient() {
        return this.repairIngredient;
    }

    public ResourceKey<EquipmentAsset> assetId() {
        return this.assetId;
    }

    public Map<Holder<Attribute>, Double> extraAttributes() {
        return this.extraAttributes;
    }

    private static ResourceKey<EquipmentAsset> createId(String name) {
        return ResourceKey.create(EquipmentAssets.ROOT_ID, Identifier.fromNamespaceAndPath(Supernova.ID, name));
    }
}