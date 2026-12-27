package star.fourthjose.supernova.data.generators;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.TreeMap;

import net.minecraft.client.data.models.model.*;
import net.minecraft.tags.TagKey;
import org.jspecify.annotations.Nullable;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.renderer.item.EmptyModel;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.renderer.item.RangeSelectItemModel;
import net.minecraft.client.renderer.item.properties.select.DisplayContext;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import star.fourthjose.supernova.Supernova;
import star.fourthjose.supernova.data.Tags;
import star.fourthjose.supernova.elements.Blocks;
import star.fourthjose.supernova.elements.Items;
import star.fourthjose.supernova.elements.extended.item.AttachableItem;
import star.fourthjose.supernova.elements.extended.item.equipment.SpecialArmorItem;
import star.fourthjose.supernova.elements.extended.item.properties.CorePurity;
import star.fourthjose.supernova.elements.extended.item.properties.HasAttachedLayer;

public class ModelsProvider extends FabricModelProvider {
    private static final Map<Float, String> CORE_PURITIES = new TreeMap<>(); // to be removed
    private static final List<AttachableItem> ATTACHABLE_ITEMS = new ArrayList<>();

    static {
        ATTACHABLE_ITEMS.addLast(Items.TITANIUM_CORE);
        ATTACHABLE_ITEMS.addLast(Items.EMERALD_CORE);

        // core initializer to be removed
        CORE_PURITIES.put(0.1F, "destroyed");
        CORE_PURITIES.put(0.2F, "very_impure");
        CORE_PURITIES.put(0.3F, "impure");
        CORE_PURITIES.put(0.4F, "flawed");
        CORE_PURITIES.put(0.5F, "lustrous");
        CORE_PURITIES.put(0.7F, "pure");
    }

    public ModelsProvider(FabricPackOutput output) {
        super(output);
    }

    public static final TextureSlot DISPLAY = TextureSlot.create("display", TextureSlot.ALL);

    public static final ModelTemplate LONGSWORD = new ModelTemplate(
            Optional.of(Identifier.fromNamespaceAndPath(Supernova.ID, "item/longsword")),
            Optional.of("_display"),
            DISPLAY);

    public static final ModelTemplate KATANA = new ModelTemplate(
            Optional.of(Identifier.fromNamespaceAndPath(Supernova.ID, "item/ranged_sword")),
            Optional.of("_display"),
            DISPLAY);

    /**
     * This method is going to be removed soon.
     */
    @Deprecated
    private void coreItem(Item core, String materialName, ItemModelGenerators itemModels) {
        String itemName = BuiltInRegistries.ITEM.getKey(core).getPath();
        List<RangeSelectItemModel.Entry> entries = new ArrayList<>();

        CORE_PURITIES.forEach((threshold, purity) -> {
            String coreName = purity + "_" + itemName;
            String corePath = "item/cores/" + materialName + "/" + coreName;
            String coreTexPath = "item/" + coreName;
            Identifier coreLoc = Identifier.fromNamespaceAndPath(Supernova.ID, corePath);
            Identifier coreTexLoc = Identifier.fromNamespaceAndPath(Supernova.ID, coreTexPath);

            entries.add(new RangeSelectItemModel.Entry(
                    threshold,
                    ItemModelUtils.plainModel(
                            ModelTemplates.FLAT_ITEM.create(
                                    coreLoc,
                                    TextureMapping.layer0(new Material(coreTexLoc)),
                                    itemModels.modelOutput))));
        });

        itemModels.itemModelOutput.accept(
                core,
                ItemModelUtils.rangeSelect(
                        new CorePurity(),
                        ItemModelUtils.plainModel(
                                itemModels.createFlatItemModel(core, ModelTemplates.FLAT_ITEM)),
                        entries));
    }

    private void flatInGui(Item item, ModelTemplate displayTemplate, ItemModelGenerators itemModels) {
        ItemModel.Unbaked flatModel = ItemModelUtils.plainModel(
                itemModels.createFlatItemModel(item, ModelTemplates.FLAT_ITEM));
        ItemModel.Unbaked displayModel = ItemModelUtils.plainModel(
                displayTemplate.create(item,
                        new TextureMapping().put(DISPLAY,
                                TextureMapping.getItemTexture(item, "_display")),
                        itemModels.modelOutput));

        itemModels.itemModelOutput.accept(
                item,
                ItemModelUtils.select(
                        new DisplayContext(),
                        displayModel,
                        ItemModelUtils.when(
                                List.of(ItemDisplayContext.GUI, ItemDisplayContext.GROUND, ItemDisplayContext.FIXED),
                                flatModel)));
    }

    private static boolean textureExists(Identifier textureLoc) {
        String resourcePath = "/assets/" + textureLoc.getNamespace() + "/textures/" + textureLoc.getPath() + ".png";
        return ModelsProvider.class.getResource(resourcePath) != null;
    }

    private static @Nullable Identifier resolveOverlayTexture(String armorName, String bodyPart, String attachableName) {
        Identifier specific = Identifier.fromNamespaceAndPath(
                Supernova.ID, "item/overlays/" + armorName + "/" + attachableName);
        if (textureExists(specific)) {
            return specific;
        }

        Identifier general = Identifier.fromNamespaceAndPath(
                Supernova.ID, "item/overlays/" + bodyPart + "/" + attachableName);
        if (textureExists(general)) {
            return general;
        }

        return null;
    }

    private void specialArmorItem(
            SpecialArmorItem armor,
            ItemModelGenerators itemModels,
            TagKey<Item> masterTag,
            Set<Identifier> generatedOverlays) {
        String armorName = BuiltInRegistries.ITEM.getKey(armor).getPath();
        String bodyPart = armor.getArmorType().getSerializedName();
        ItemModel.Unbaked baseModel = ItemModelUtils.plainModel(
                itemModels.createFlatItemModel(armor, ModelTemplates.FLAT_ITEM));

        List<ItemModel.Unbaked> layers = new ArrayList<>();
        layers.add(baseModel);

        EquipmentSlotGroup armorSlot = EquipmentSlotGroup.bySlot(armor.getArmorType().getSlot());
        for (AttachableItem attachable : ATTACHABLE_ITEMS) {
            if (!attachable.getSlots().contains(armorSlot) || (attachable.isRestricted() && !attachable.canBeAttachedTo(masterTag))) {
                continue;
            }

            Identifier attachableId = BuiltInRegistries.ITEM.getKey(attachable);
            Identifier overlayLoc = resolveOverlayTexture(armorName, bodyPart, attachableId.getPath());

            ItemModel.Unbaked onTrue;
            if (overlayLoc != null) {
                if (generatedOverlays.add(overlayLoc)) {
                    ModelTemplates.FLAT_ITEM.create(
                            overlayLoc,
                            TextureMapping.layer0(new Material(overlayLoc)),
                            itemModels.modelOutput);
                }
                onTrue = ItemModelUtils.plainModel(overlayLoc);
            } else {
                onTrue = new EmptyModel.Unbaked();
            }

            layers.add(ItemModelUtils.conditional(
                    new HasAttachedLayer(attachableId),
                    onTrue,
                    new EmptyModel.Unbaked()));
        }

        itemModels.itemModelOutput.accept(
                armor,
                layers.size() == 1
                        ? baseModel
                        : ItemModelUtils.composite(layers.toArray(ItemModel.Unbaked[]::new)));
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModels) {
        blockModels.createTrivialCube(Blocks.TITANIUM_BLOCK);
        blockModels.createTrivialCube(Blocks.TITANIUM_ORE);
        blockModels.createTrivialCube(Blocks.DEEPSLATE_TITANIUM_ORE);

        TexturedModel.Provider smithingStyle = TexturedModel.createDefault(
                b -> new TextureMapping()
                        .put(TextureSlot.PARTICLE, TextureMapping.getBlockTexture(b, "_front"))
                        .put(TextureSlot.DOWN, TextureMapping.getBlockTexture(b, "_bottom"))
                        .put(TextureSlot.UP, TextureMapping.getBlockTexture(b, "_top"))
                        .put(TextureSlot.NORTH, TextureMapping.getBlockTexture(b, "_front"))
                        .put(TextureSlot.SOUTH, TextureMapping.getBlockTexture(b, "_front"))
                        .put(TextureSlot.EAST, TextureMapping.getBlockTexture(b, "_side"))
                        .put(TextureSlot.WEST, TextureMapping.getBlockTexture(b, "_side")),
                ModelTemplates.CUBE
        );

        blockModels.createTrivialBlock(Blocks.MASTER_ATTACHER, smithingStyle);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModels) {
        itemModels.generateFlatItem(Items.ORANGE, ModelTemplates.FLAT_ITEM);

        flatInGui(Items.MARKER, new ModelTemplate(
                Optional.of(Identifier.fromNamespaceAndPath(Supernova.ID, "item/marker_template")),
                Optional.of("_display"),
                DISPLAY), itemModels);
        flatInGui(Items.WARDEN_STAFF, new ModelTemplate(
                Optional.of(Identifier.fromNamespaceAndPath(Supernova.ID, "item/warden_staff_template")),
                Optional.of("_display"),
                DISPLAY), itemModels);

        flatInGui(Items.REAPERS_LONGSWORD, LONGSWORD, itemModels);

        itemModels.generateFlatItem(Items.TITANIUM, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(Items.RAW_TITANIUM, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(Items.CONCENTRATED_TITANIUM, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(Items.TITANIUM_PLATE, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(Items.BLACK_TITANIUM, ModelTemplates.FLAT_ITEM);

        itemModels.generateFlatItem(Items.FINE_LEATHER, ModelTemplates.FLAT_ITEM);

        itemModels.generateFlatItem(Items.TITANIUM_SWORD, ModelTemplates.FLAT_HANDHELD_ITEM);
        flatInGui(Items.TITANIUM_KATANA, KATANA, itemModels);

        itemModels.generateTrimmableArmorSet(
                Items.TITANIUM_HELMET,
                Items.TITANIUM_CHESTPLATE,
                Items.TITANIUM_LEGGINGS,
                Items.TITANIUM_BOOTS,
                false,
                Map.of());

        Set<Identifier> generatedOverlays = new HashSet<>();
        specialArmorItem(Items.TITANIC_HELMET, itemModels, Tags.Items.TITANIC_ARMOR, generatedOverlays);
        specialArmorItem(Items.TITANIC_CHESTPLATE, itemModels, Tags.Items.TITANIC_ARMOR, generatedOverlays);
        specialArmorItem(Items.TITANIC_LEGGINGS, itemModels, Tags.Items.TITANIC_ARMOR, generatedOverlays);
        specialArmorItem(Items.TITANIC_BOOTS, itemModels, Tags.Items.TITANIC_ARMOR, generatedOverlays);

        itemModels.generateFlatItem(Items.LOVE_BOWTIE, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(Items.LOVE_SHIRT, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(Items.LOVE_SKIRT, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(Items.LOVE_SHOES, ModelTemplates.FLAT_ITEM);

        itemModels.generateFlatItem(Items.GENTLE_COWBOY_HAT, ModelTemplates.FLAT_ITEM);

        itemModels.generateFlatItem(Items.TITANIUM_CORE, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(Items.EMERALD_CORE, ModelTemplates.FLAT_ITEM);

        itemModels.generateFlatItem(Items.MODEL_CACHE_LOGGER, ModelTemplates.FLAT_ITEM);
    }
}