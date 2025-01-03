package star.fourthjose.supernova.elements;

import java.util.function.Function;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import star.fourthjose.supernova.Supernova;
import star.fourthjose.supernova.data.ArmorMaterials;
import star.fourthjose.supernova.data.CoreMaterial;
import star.fourthjose.supernova.data.ToolMaterials;
import star.fourthjose.supernova.elements.extended.Rarities;
import star.fourthjose.supernova.elements.extended.item.CoreItem;
import star.fourthjose.supernova.elements.extended.item.ModelCacheLoggerItem;
import star.fourthjose.supernova.elements.extended.item.RangedSwordItem;
import star.fourthjose.supernova.elements.extended.item.WardenStaff;
import star.fourthjose.supernova.elements.extended.item.equipment.CustomArmorItem;
import star.fourthjose.supernova.elements.extended.item.equipment.PowerableArmorItem;
import star.fourthjose.supernova.models.armor.love.LoveBowtie;
import star.fourthjose.supernova.models.armor.love.LoveShirt;
import star.fourthjose.supernova.models.armor.love.LoveShoes;
import star.fourthjose.supernova.models.armor.love.LoveSkirt;
import star.fourthjose.supernova.models.armor.titanic.TitanicBoots;
import star.fourthjose.supernova.models.armor.titanic.TitanicChestplate;
import star.fourthjose.supernova.models.armor.titanic.TitanicHelmet;
import star.fourthjose.supernova.models.armor.titanic.TitanicLeggings;

public class Items {
	public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Supernova.ID);

	private static <T extends Item> DeferredItem<T> item(String name, Item.Properties properties,
			Function<Item.Properties, T> constructor) {
		return ITEMS.register(name, () -> constructor.apply(properties
				.setId(ResourceKey.create(Registries.ITEM, ResourceLocation.parse(Supernova.ID + ":" + name)))));
	}

	public static final DeferredItem<Item> MARKER = item("marker", new Item.Properties(), Item::new);

	public static final DeferredItem<Item> RAW_TITANIUM = item("raw_titanium", new Item.Properties(), Item::new);

	public static final DeferredItem<Item> TITANIUM = item("titanium", new Item.Properties(), Item::new);

	public static final DeferredItem<Item> CONCENTRATED_TITANIUM = item("concentrated_titanium",
			new Item.Properties(), Item::new);

	public static final DeferredItem<Item> TITANIUM_PLATE = item("titanium_plate", new Item.Properties(), Item::new);

	public static final DeferredItem<Item> BLACK_TITANIUM = item("black_titanium", new Item.Properties(), Item::new);

	public static final DeferredItem<CoreItem> TITANIUM_CORE = item("titanium_core", new Item.Properties(),
			(props) -> {
				return new CoreItem(props, CoreItem.BOOST_ARMOR, CoreMaterial.TITANIUM);
			});

	public static final DeferredItem<SwordItem> TITANIUM_SWORD = item("titanium_sword", new Item.Properties(),
			(props) -> {
				return new SwordItem(ToolMaterials.TITANIUM, -0.5F, -2.4F, props);
			});

	public static final DeferredItem<RangedSwordItem> TITANIUM_KATANA = item("titanium_katana", new Item.Properties(),
			(props) -> {
				return new RangedSwordItem(ToolMaterials.TITANIUM, 8.0F, -2.0F, 0.5F, props);
			});

	public static final DeferredItem<ArmorItem> TITANIUM_HELMET = item("titanium_helmet", new Item.Properties(),
			(props) -> {
				return new ArmorItem(ArmorMaterials.TITANIUM.get(), ArmorType.HELMET,
						props);
			});

	public static final DeferredItem<ArmorItem> TITANIUM_CHESTPLATE = item("titanium_chestplate", new Item.Properties(),
			(props) -> {
				return new ArmorItem(ArmorMaterials.TITANIUM.get(), ArmorType.CHESTPLATE,
						props);
			});

	public static final DeferredItem<ArmorItem> TITANIUM_LEGGINGS = item("titanium_leggings", new Item.Properties(),
			(props) -> {
				return new ArmorItem(ArmorMaterials.TITANIUM.get(), ArmorType.LEGGINGS,
						props);
			});

	public static final DeferredItem<ArmorItem> TITANIUM_BOOTS = item("titanium_boots", new Item.Properties(),
			(props) -> {
				return new ArmorItem(ArmorMaterials.TITANIUM.get(), ArmorType.BOOTS,
						props);
			});

	public static final DeferredItem<PowerableArmorItem> TITANIC_HELMET = item("titanic_helmet",
			new Item.Properties().rarity(Rarity.EPIC),
			(props) -> {
				return new PowerableArmorItem(ArmorMaterials.TITANIC, ArmorType.HELMET,
						props, TitanicHelmet.class, 1);
			});

	public static final DeferredItem<PowerableArmorItem> TITANIC_CHESTPLATE = item("titanic_chestplate",
			new Item.Properties().rarity(Rarity.EPIC),
			(props) -> {
				return new PowerableArmorItem(ArmorMaterials.TITANIC, ArmorType.CHESTPLATE,
						props, TitanicChestplate.class, 1);
			});

	public static final DeferredItem<PowerableArmorItem> TITANIC_LEGGINGS = item("titanic_leggings",
			new Item.Properties().rarity(Rarity.EPIC),
			(props) -> {
				return new PowerableArmorItem(ArmorMaterials.TITANIC, ArmorType.LEGGINGS,
						props, TitanicLeggings.class, 1);
			});

	public static final DeferredItem<PowerableArmorItem> TITANIC_BOOTS = item("titanic_boots",
			new Item.Properties().rarity(Rarity.EPIC),
			(props) -> {
				return new PowerableArmorItem(ArmorMaterials.TITANIC, ArmorType.BOOTS, props, TitanicBoots.class, 1);
			});

	public static final DeferredItem<CustomArmorItem> LOVE_BOWTIE = item("love_bowtie",
			new Item.Properties().rarity(Rarity.EPIC),
			(props) -> {
				return new CustomArmorItem(ArmorMaterials.LOVE, ArmorType.HELMET, props, LoveBowtie.class);
			});

	public static final DeferredItem<CustomArmorItem> LOVE_SHIRT = item("love_shirt",
			new Item.Properties().rarity(Rarity.EPIC),
			(props) -> {
				return new CustomArmorItem(ArmorMaterials.LOVE, ArmorType.CHESTPLATE, props, LoveShirt.class);
			});

	public static final DeferredItem<CustomArmorItem> LOVE_SKIRT = item("love_skirt",
			new Item.Properties().rarity(Rarity.EPIC),
			(props) -> {
				return new CustomArmorItem(ArmorMaterials.LOVE, ArmorType.LEGGINGS, props, LoveSkirt.class);
			});

	public static final DeferredItem<CustomArmorItem> LOVE_SHOES = item("love_shoes",
			new Item.Properties().rarity(Rarity.EPIC),
			(props) -> {
				return new CustomArmorItem(ArmorMaterials.LOVE, ArmorType.BOOTS, props, LoveShoes.class);
			});

	public static final DeferredItem<ModelCacheLoggerItem> MODEL_CACHE_LOGGER = item("model_cache_logger",
			new Item.Properties().rarity(Rarity.EPIC), ModelCacheLoggerItem::new);

	public static final DeferredItem<RangedSwordItem> REAPERS_LONGSWORD = item(
			"reapers_longsword", new Item.Properties(), (props) -> {
				return new RangedSwordItem(ToolMaterial.NETHERITE, 15.5F, -3.2F, 1.0F, props);
			});

	public static final DeferredItem<WardenStaff> WARDEN_STAFF = item("warden_staff",
			new Item.Properties().rarity(Rarities.LEGENDARY.getValue()), (props) -> {
				return new WardenStaff(ToolMaterial.NETHERITE, 30.0F, -3.5F, -1.0F, 300, props);
			});

	public static final DeferredItem<Item> ORANGE = item("orange",
			new Item.Properties().food(new FoodProperties.Builder()
					.nutrition(5)
					.saturationModifier(2.2f)
					.build()),
			Item::new);

	public static final DeferredItem<CoreItem> EMERALD_CORE = item("emerald_core", new Item.Properties(),
			(props) -> {
				return new CoreItem(props, CoreItem.BOOST_SPEED, CoreMaterial.EMERALD);
			});

	public static void Register(IEventBus eventBus) {
		ITEMS.register(eventBus);
	}
}