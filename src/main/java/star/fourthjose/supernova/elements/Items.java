package star.fourthjose.supernova.elements;

import java.util.List;
import java.util.function.Function;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import star.fourthjose.supernova.Supernova;
import star.fourthjose.supernova.data.ArmorMaterials;
import star.fourthjose.supernova.data.Tags;
import star.fourthjose.supernova.data.ToolMaterials;
import star.fourthjose.supernova.elements.extended.Rarities;
import star.fourthjose.supernova.elements.extended.item.AttachableItem;
import star.fourthjose.supernova.elements.extended.item.ModelCacheLoggerItem;
import star.fourthjose.supernova.elements.extended.item.RangedSwordItem;
import star.fourthjose.supernova.elements.extended.item.WardenStaff;
import star.fourthjose.supernova.elements.extended.item.equipment.CustomArmorItem;
import star.fourthjose.supernova.elements.extended.item.equipment.SpecialArmorItem;
import star.fourthjose.supernova.misc.AttributeBaker;
import star.fourthjose.supernova.misc.Pair;
import star.fourthjose.supernova.misc.Quadruple;

public class Items {

    private static <T extends Item> T registerItem(String name, Item.Properties properties,
                                                   Function<Item.Properties, T> constructor) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM,
                Identifier.fromNamespaceAndPath(Supernova.ID, name));
        T item = constructor.apply(properties.setId(key));
        return Registry.register(BuiltInRegistries.ITEM, key, item);
    }

    public static final Item MARKER = registerItem("marker", new Item.Properties(), Item::new);

    public static final Item RAW_TITANIUM = registerItem("raw_titanium", new Item.Properties(), Item::new);

    public static final Item TITANIUM = registerItem("titanium", new Item.Properties(), Item::new);

    public static final Item CONCENTRATED_TITANIUM = registerItem("concentrated_titanium",
            new Item.Properties(), Item::new);

    public static final Item TITANIUM_PLATE = registerItem("titanium_plate", new Item.Properties(), Item::new);

    public static final Item BLACK_TITANIUM = registerItem("black_titanium", new Item.Properties(), Item::new);

    public static final AttachableItem TITANIUM_CORE = registerItem("titanium_core", new Item.Properties(),
            props -> new AttachableItem(
                    props,
                    Quadruple.of(true, true, true, true),
                    List.of(Pair.of(Attributes.ARMOR.value(), AttributeBaker.FormulaType.EXPONENTIAL)),
                    1000,
                    List.of(Tags.Items.TITANIC_ARMOR)));

    public static final Item TITANIUM_SWORD = registerItem("titanium_sword",
            new Item.Properties().sword(ToolMaterials.TITANIUM, -0.5F, -2.4F),
            Item::new);

    public static final RangedSwordItem TITANIUM_KATANA = registerItem("titanium_katana", new Item.Properties(),
            props -> new RangedSwordItem(ToolMaterials.TITANIUM, 8.0F, -2.0F, 0.5F, props));

    public static final Item TITANIUM_HELMET = registerItem("titanium_helmet",
            new Item.Properties().humanoidArmor(ArmorMaterials.TITANIUM.get(), ArmorType.HELMET),
            Item::new);

    public static final Item TITANIUM_CHESTPLATE = registerItem("titanium_chestplate",
            new Item.Properties().humanoidArmor(ArmorMaterials.TITANIUM.get(), ArmorType.CHESTPLATE),
            Item::new);

    public static final Item TITANIUM_LEGGINGS = registerItem("titanium_leggings",
            new Item.Properties().humanoidArmor(ArmorMaterials.TITANIUM.get(), ArmorType.LEGGINGS),
            Item::new);

    public static final Item TITANIUM_BOOTS = registerItem("titanium_boots",
            new Item.Properties().humanoidArmor(ArmorMaterials.TITANIUM.get(), ArmorType.BOOTS),
            Item::new);

    public static final SpecialArmorItem TITANIC_HELMET = registerItem("titanic_helmet",
            new Item.Properties().rarity(Rarity.RARE),
            props -> new SpecialArmorItem(ArmorMaterials.TITANIC, ArmorType.HELMET, props, 1));

    public static final SpecialArmorItem TITANIC_CHESTPLATE = registerItem("titanic_chestplate",
            new Item.Properties().rarity(Rarity.RARE),
            props -> new SpecialArmorItem(ArmorMaterials.TITANIC, ArmorType.CHESTPLATE, props, 1));

    public static final SpecialArmorItem TITANIC_LEGGINGS = registerItem("titanic_leggings",
            new Item.Properties().rarity(Rarity.RARE),
            props -> new SpecialArmorItem(ArmorMaterials.TITANIC, ArmorType.LEGGINGS, props, 1));

    public static final SpecialArmorItem TITANIC_BOOTS = registerItem("titanic_boots",
            new Item.Properties().rarity(Rarity.RARE),
            props -> new SpecialArmorItem(ArmorMaterials.TITANIC, ArmorType.BOOTS, props, 1));

    public static final CustomArmorItem LOVE_BOWTIE = registerItem("love_bowtie",
            new Item.Properties(),
            props -> new CustomArmorItem(ArmorMaterials.FABRIC, ArmorType.HELMET, props));

    public static final CustomArmorItem LOVE_SHIRT = registerItem("love_shirt",
            new Item.Properties(),
            props -> new CustomArmorItem(ArmorMaterials.FABRIC, ArmorType.CHESTPLATE, props));

    public static final CustomArmorItem LOVE_SKIRT = registerItem("love_skirt",
            new Item.Properties(),
            props -> new CustomArmorItem(ArmorMaterials.FABRIC, ArmorType.LEGGINGS, props));

    public static final CustomArmorItem LOVE_SHOES = registerItem("love_shoes",
            new Item.Properties(),
            props -> new CustomArmorItem(ArmorMaterials.FABRIC, ArmorType.BOOTS, props));

    public static final CustomArmorItem GENTLE_COWBOY_HAT = registerItem("gentle_cowboy_hat",
            new Item.Properties(),
            props -> new CustomArmorItem(ArmorMaterials.FINE_LEATHER, ArmorType.HELMET, props));

    public static final Item FINE_LEATHER = registerItem("fine_leather", new Item.Properties(), Item::new);

    public static final ModelCacheLoggerItem MODEL_CACHE_LOGGER = registerItem("model_cache_logger",
            new Item.Properties().rarity(Rarity.EPIC), ModelCacheLoggerItem::new);

    public static final RangedSwordItem REAPERS_LONGSWORD = registerItem("reapers_longsword",
            new Item.Properties(),
            props -> new RangedSwordItem(ToolMaterial.IRON, 4.5F, -3.2F, 1.0F, props));

    public static final WardenStaff WARDEN_STAFF = registerItem("warden_staff",
            new Item.Properties().rarity(Rarities.LEGENDARY),
            props -> new WardenStaff(ToolMaterial.IRON, 2.0F, -3.5F, 1.25F, 450, props));

    public static final Item ORANGE = registerItem("orange",
            new Item.Properties().food(new FoodProperties.Builder()
                    .nutrition(5)
                    .saturationModifier(2.2f)
                    .build()),
            Item::new);

    public static final AttachableItem EMERALD_CORE = registerItem("emerald_core", new Item.Properties(),
            props -> new AttachableItem(
                    props,
                    Quadruple.of(false, false, true, true),
                    List.of(Pair.of(Attributes.MOVEMENT_SPEED.value(), AttributeBaker.FormulaType.ROOT)),
                    10000,
                    List.of(Tags.Items.TITANIC_ARMOR)));

    public static void register() {
    }
}