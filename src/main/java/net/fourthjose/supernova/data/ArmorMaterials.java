package net.fourthjose.supernova.data;

import java.util.EnumMap;
import java.util.Map;

import net.fourthjose.supernova.Supernova;
import net.minecraft.Util;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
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
	}), 20, SoundEvents.ARMOR_EQUIP_IRON, 3.0F, 0.5F, Tags.Items.REPAIRS_TITANIC_ARMOR,
			createId("titanic"));

	static ResourceKey<EquipmentAsset> createId(String name) {
		return ResourceKey.create(EquipmentAssets.ROOT_ID,
				ResourceLocation.fromNamespaceAndPath(Supernova.ID, name));
	}

	private String name;
	private int durability;
	private Map<ArmorType, Integer> defense;
	private int enchantmentValue;
	private Holder<SoundEvent> equipSound;
	private float toughness;
	private float knockbackResistance;
	private TagKey<Item> repairIngredient;
	private ResourceKey<EquipmentAsset> assetId;
	private final ArmorMaterial stdmat;

	ArmorMaterials(String name, int durability, Map<ArmorType, Integer> defense, int enchantmentValue,
			Holder<SoundEvent> equipSound, float toughness, float knockbackResistance, TagKey<Item> repairIngredient,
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
		this.stdmat = new ArmorMaterial(durability, defense, enchantmentValue, equipSound, toughness,
				knockbackResistance, repairIngredient, assetId);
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
}
