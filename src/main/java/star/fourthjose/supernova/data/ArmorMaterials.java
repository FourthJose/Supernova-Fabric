package star.fourthjose.supernova.data;

import java.util.EnumMap;
import java.util.Map;

import star.fourthjose.supernova.Supernova;
import star.fourthjose.supernova.mixin.ArmorMaterialAccessor;
import net.minecraft.Util;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;

@SuppressWarnings({ "unchecked", "rawtypes" })
public enum ArmorMaterials implements net.minecraft.world.item.equipment.ArmorMaterials {
	TITANIUM("titanium", 56, (Map) Util.make(new EnumMap(ArmorType.class), (map) -> {
		map.put(ArmorType.BOOTS, 2);
		map.put(ArmorType.LEGGINGS, 5);
		map.put(ArmorType.CHESTPLATE, 7);
		map.put(ArmorType.HELMET, 3);
		map.put(ArmorType.BODY, 8);
	}), 20, SoundEvents.ARMOR_EQUIP_IRON, 0.0F, 0.0F, ItemTags.REPAIRS_IRON_ARMOR,
			createId("titanium")),
	TITANIC("titanic", 250, (Map) Util.make(new EnumMap(ArmorType.class), (map) -> {
		map.put(ArmorType.BOOTS, 35);
		map.put(ArmorType.LEGGINGS, 50);
		map.put(ArmorType.CHESTPLATE, 60);
		map.put(ArmorType.HELMET, 40);
		map.put(ArmorType.BODY, 50);
	}), 20, SoundEvents.ARMOR_EQUIP_IRON, 3.0F, 0.25F, Map.of(Attributes.MOVEMENT_SPEED, -0.0075D),
			Tags.Items.REPAIRS_TITANIC_ARMOR, createId("titanic")),
	LOVE("love", 2500, (Map) Util.make(new EnumMap(ArmorType.class), (map) -> {
		map.put(ArmorType.BOOTS, 500);
		map.put(ArmorType.LEGGINGS, 1000);
		map.put(ArmorType.CHESTPLATE, 1250);
		map.put(ArmorType.HELMET, 750);
		map.put(ArmorType.BODY, 1000);
	}), 50, SoundEvents.ARMOR_EQUIP_WOLF, 0.0F, 0.2F, Map.of(Attributes.ATTACK_DAMAGE, 2.5D),
			Tags.Items.REPARIRS_LOVE_ARMOR, createId("love"));

	private final String name;
	private final int durability;
	private final Map<ArmorType, Integer> defense;
	private final int enchantmentValue;
	private final Holder<SoundEvent> equipSound;
	private final float toughness;
	private final float knockbackResistance;
	private final TagKey<Item> repairIngredient;
	private final ResourceKey<EquipmentAsset> assetId;
	private final ArmorMaterial stdmat;
	private final Map<Holder<Attribute>, Double> extraAttributes;

	ArmorMaterials(String name, int durability, Map<ArmorType, Integer> defense, int enchantmentValue,
			Holder<SoundEvent> equipSound, float toughness, float knockbackResistance, TagKey<Item> repairIngredient,
			ResourceKey<EquipmentAsset> assetId) {
		this(name, durability, defense, enchantmentValue, equipSound, toughness, knockbackResistance, Map.of(),
				repairIngredient,
				assetId);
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
		this.stdmat = new ArmorMaterial(durability, defense, enchantmentValue, equipSound, toughness,
				knockbackResistance, repairIngredient, assetId);
	}

	public Item.Properties humanoidProperties(Item.Properties properties, ArmorType armorType) {
		return this.get().humanoidProperties(properties, armorType).attributes(humanoidModifiers(armorType));
	}

	public ItemAttributeModifiers humanoidModifiers(ArmorType armorType) {
		ItemAttributeModifiers attributes = ((ArmorMaterialAccessor) (Object) this.get())
				.invokeCreateAttributes(armorType);
		ResourceLocation resourcelocation = ResourceLocation.withDefaultNamespace("armor." + armorType.getName());
		for (Map.Entry<Holder<Attribute>, Double> entry : this.extraAttributes().entrySet()) {
			Holder<Attribute> attribute = entry.getKey();
			Double adder = entry.getValue();
			if (attribute != null && adder != null) {
				attributes = attributes.withModifierAdded(attribute,
						new AttributeModifier(resourcelocation, adder, Operation.ADD_VALUE),
						EquipmentSlotGroup.bySlot(armorType.getSlot()));
			}
		}
		return attributes;
	}

	public ArmorMaterial get() {
		return this.stdmat;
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

	private static final ResourceKey<EquipmentAsset> createId(String name) {
		return ResourceKey.create(EquipmentAssets.ROOT_ID, ResourceLocation.fromNamespaceAndPath(Supernova.ID, name));
	}
}
