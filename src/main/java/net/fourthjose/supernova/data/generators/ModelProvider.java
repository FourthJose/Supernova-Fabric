package net.fourthjose.supernova.data.generators;

import java.util.LinkedHashMap;
import java.util.Objects;

import net.fourthjose.supernova.Supernova;
import net.fourthjose.supernova.elements.Items;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.equipment.trim.TrimMaterial;
import net.minecraft.world.item.equipment.trim.TrimMaterials;
import net.neoforged.neoforge.client.model.generators.ItemModelBuilder;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredItem;

public class ModelProvider extends ItemModelProvider {
	private static LinkedHashMap<ResourceKey<TrimMaterial>, Float> trimMaterials = new LinkedHashMap<>();
	static {
		trimMaterials.put(TrimMaterials.QUARTZ, 0.1F);
		trimMaterials.put(TrimMaterials.IRON, 0.2F);
		trimMaterials.put(TrimMaterials.NETHERITE, 0.3F);
		trimMaterials.put(TrimMaterials.REDSTONE, 0.4F);
		trimMaterials.put(TrimMaterials.COPPER, 0.5F);
		trimMaterials.put(TrimMaterials.GOLD, 0.6F);
		trimMaterials.put(TrimMaterials.EMERALD, 0.7F);
		trimMaterials.put(TrimMaterials.DIAMOND, 0.8F);
		trimMaterials.put(TrimMaterials.LAPIS, 0.9F);
		trimMaterials.put(TrimMaterials.AMETHYST, 1.0F);
		trimMaterials.put(TrimMaterials.RESIN, 1.1F);
	}

	public ModelProvider(PackOutput output, ExistingFileHelper fileHelper) {
		super(output, Supernova.ID, fileHelper);
	}

	private void longswordItem(Item item) {
		basicItem(item);
		this.longswordItem((ResourceLocation) Objects.requireNonNull(BuiltInRegistries.ITEM.getKey(item)));
	}

	private ItemModelBuilder longswordItem(ResourceLocation item) {
		return (ItemModelBuilder) ((ItemModelBuilder) ((ItemModelBuilder) this.getBuilder(item.toString() + "_display"))
				.parent(new ModelFile.UncheckedModelFile(modLoc("item/longsword")))).texture("display",
						ResourceLocation.fromNamespaceAndPath(item.getNamespace(),
								"item/" + item.getPath() + "_display"));
	}

	private void katanaItem(Item item) {
		basicItem(item);
		this.katanaItem((ResourceLocation) Objects.requireNonNull(BuiltInRegistries.ITEM.getKey(item)));
	}

	private ItemModelBuilder katanaItem(ResourceLocation item) {
		return (ItemModelBuilder) ((ItemModelBuilder) ((ItemModelBuilder) this.getBuilder(item.toString() + "_display"))
				.parent(new ModelFile.UncheckedModelFile(modLoc("item/ranged_sword")))).texture("display",
						ResourceLocation.fromNamespaceAndPath(item.getNamespace(),
								"item/" + item.getPath() + "_display"));
	}

	private void trimmedArmorItem(DeferredItem<ArmorItem> itemDeferredItem) {
		if (itemDeferredItem.get() instanceof ArmorItem armorItem) {
			trimMaterials.forEach((trimMaterial, value) -> {
				String armorType = switch (armorItem.components().get(DataComponents.EQUIPPABLE).slot()) {
					case HEAD -> "helmet";
					case CHEST -> "chestplate";
					case LEGS -> "leggings";
					case FEET -> "boots";
					default -> "";
				};

				String armorItemPath = armorItem.toString();
				String trimPath = "trims/items/" + armorType + "_trim_" + trimMaterial.location().getPath();
				String currentTrimName = armorItemPath + "_" + trimMaterial.location().getPath() + "_trim";
				ResourceLocation armorItemResLoc = ResourceLocation.parse(armorItemPath);
				ResourceLocation trimResLoc = ResourceLocation.parse(trimPath); // minecraft namespace

				// This is used for making the ExistingFileHelper acknowledge that this texture
				// exist, so this will
				// avoid an IllegalArgumentException
				existingFileHelper.trackGenerated(trimResLoc, PackType.CLIENT_RESOURCES, ".png", "textures");

				// Trimmed armorItem files
				getBuilder(currentTrimName)
						.parent(new ModelFile.UncheckedModelFile("item/generated"))
						.texture("layer0", armorItemResLoc.getNamespace() + ":item/" + armorItemResLoc.getPath())
						.texture("layer1", trimResLoc);

				// Non-trimmed armorItem file (normal variant)
				this.withExistingParent(itemDeferredItem.getId().getPath(), mcLoc("item/generated")).texture("layer0",
						ResourceLocation.fromNamespaceAndPath(Supernova.ID,
								"item/" + itemDeferredItem.getId().getPath()));
				this.withExistingParent(itemDeferredItem.getId().getPath(), mcLoc("item/generated")).texture("layer0",
						ResourceLocation.fromNamespaceAndPath(Supernova.ID,
								"item/" + itemDeferredItem.getId().getPath()));
			});
		}
	}

	@Override
	protected void registerModels() {
		basicItem(Items.ORANGE.get());
		basicItem(Items.MARKER.get());
		basicItem(Items.WARDEN_STAFF.get());
		longswordItem(Items.REAPERS_LONGSWORD.get());
		basicItem(Items.TITANIUM.get());
		basicItem(Items.RAW_TITANIUM.get());
		basicItem(Items.CONCENTRATED_TITANIUM.get());
		basicItem(Items.TITANIUM_PLATE.get());
		basicItem(Items.BLACK_TITANIUM.get());
		handheldItem(Items.TITANIUM_SWORD.get());
		katanaItem(Items.TITANIUM_KATANA.get());
		trimmedArmorItem(Items.TITANIUM_HELMET);
		trimmedArmorItem(Items.TITANIUM_CHESTPLATE);
		trimmedArmorItem(Items.TITANIUM_LEGGINGS);
		trimmedArmorItem(Items.TITANIUM_BOOTS);
		basicItem(Items.TITANIC_HELMET.get());
		basicItem(Items.TITANIC_CHESTPLATE.get());
		basicItem(Items.TITANIC_LEGGINGS.get());
		basicItem(Items.TITANIC_BOOTS.get());

		basicItem(Items.MODEL_CACHE_LOGGER.get());
	}
}
