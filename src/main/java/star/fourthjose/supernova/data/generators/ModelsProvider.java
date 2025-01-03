package star.fourthjose.supernova.data.generators;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import star.fourthjose.supernova.Supernova;
import star.fourthjose.supernova.data.ArmorMaterials;
import star.fourthjose.supernova.elements.Blocks;
import star.fourthjose.supernova.elements.Items;
import star.fourthjose.supernova.elements.extended.item.CoreItem;
import star.fourthjose.supernova.elements.extended.item.properties.CorePurity;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ItemModelUtils;
import net.minecraft.client.data.models.model.ModelLocationUtils;
import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.renderer.item.RangeSelectItemModel;
import net.minecraft.client.renderer.item.SelectItemModel;
import net.minecraft.client.renderer.item.properties.select.DisplayContext;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.equipment.trim.TrimMaterial;
import net.minecraft.world.item.equipment.trim.TrimMaterials;
import net.neoforged.neoforge.registries.DeferredItem;

public class ModelsProvider extends ModelProvider {
	private static final List<ResourceKey<TrimMaterial>> materials = new ArrayList<>();
	static {
		materials.add(TrimMaterials.QUARTZ);
		materials.add(TrimMaterials.IRON);
		materials.add(TrimMaterials.NETHERITE);
		materials.add(TrimMaterials.REDSTONE);
		materials.add(TrimMaterials.COPPER);
		materials.add(TrimMaterials.GOLD);
		materials.add(TrimMaterials.EMERALD);
		materials.add(TrimMaterials.DIAMOND);
		materials.add(TrimMaterials.LAPIS);
		materials.add(TrimMaterials.AMETHYST);
		materials.add(TrimMaterials.RESIN);
	}

	private static final Map<Float, String> corePurities = new HashMap<>();
	static {
		corePurities.put(0.1F, "destroyed");
		corePurities.put(0.2F, "very_impure");
		corePurities.put(0.3F, "impure");
		corePurities.put(0.4F, "flawed");
		corePurities.put(0.5F, "lustrous");
		corePurities.put(0.7F, "pure");
	}

	public ModelsProvider(PackOutput output) {
		super(output, Supernova.ID);
	}

	public static final TextureSlot DISPLAY = TextureSlot.create("display", TextureSlot.ALL);

	public static final ModelTemplate LONGSWORD = new ModelTemplate(
			Optional.of(
					ModelLocationUtils.decorateItemModelLocation(Supernova.ID + ":longsword")),
			Optional.of("_display"),
			DISPLAY);

	public static final ModelTemplate KATANA = new ModelTemplate(
			Optional.of(
					ModelLocationUtils.decorateItemModelLocation(Supernova.ID + ":ranged_sword")),
			Optional.of("_display"),
			DISPLAY);

	private static final ModelTemplate WARDEN_STAFF = new ModelTemplate(
			Optional.of(
					ModelLocationUtils.decorateItemModelLocation(Supernova.ID + ":warden_staff_template")),
			Optional.of("_3d"),
			DISPLAY);

	private void coreItem(DeferredItem<CoreItem> core, ItemModelGenerators itemModels) {
		if (core.get() instanceof CoreItem coreItem) {
			List<RangeSelectItemModel.Entry> entries = new ArrayList<>();
			corePurities.forEach((threshold, purity) -> {
				String itemName = core.getId().getPath();
				String coreName = purity + "_" + itemName;
				String corePath = "item/cores/" + coreItem.getMaterial().getName() + "/" + coreName;
				String coreTexPath = "item/" + coreName;
				ResourceLocation coreLoc = ResourceLocation.fromNamespaceAndPath(Supernova.ID, corePath);
				ResourceLocation coreTexLoc = ResourceLocation.fromNamespaceAndPath(Supernova.ID, coreTexPath);

				entries.add(new RangeSelectItemModel.Entry(
						threshold,
						ItemModelUtils.plainModel(
								ModelTemplates.FLAT_ITEM.create(coreLoc, TextureMapping.layer0(coreTexLoc),
										itemModels.modelOutput))));
			});
			itemModels.itemModelOutput.accept(
					coreItem,
					new RangeSelectItemModel.Unbaked(
							new CorePurity(),
							1.0F,
							entries,
							Optional.of(ItemModelUtils.plainModel(
									itemModels.createFlatItemModel(coreItem, ModelTemplates.FLAT_ITEM)))));
		}
	}

	private void nonFlatSword(Item item, ModelTemplate rangedTemplate,
			ItemModelGenerators itemModels) {
		itemModels.itemModelOutput.accept(
				item,
				new SelectItemModel.Unbaked(
						new SelectItemModel.UnbakedSwitch<>(
								new DisplayContext(),
								List.of(
										new SelectItemModel.SwitchCase<>(
												List.of(ItemDisplayContext.GUI, ItemDisplayContext.GROUND,
														ItemDisplayContext.FIXED),
												ItemModelUtils.plainModel(
														rangedTemplate.create(item,
																new TextureMapping().put(DISPLAY,
																		TextureMapping.getItemTexture(item,
																				"_display")),
																itemModels.modelOutput))))),
						Optional.of(ItemModelUtils.plainModel(
								itemModels.createFlatItemModel(item, ModelTemplates.FLAT_ITEM)))));
	}

	@Override
	protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
		// ITEMS
		itemModels.generateFlatItem(Items.ORANGE.get(), ModelTemplates.FLAT_ITEM);
		itemModels.generateFlatItem(Items.MARKER.get(), ModelTemplates.FLAT_ITEM);

		nonFlatSword(Items.WARDEN_STAFF.get(), WARDEN_STAFF, itemModels);
		nonFlatSword(Items.REAPERS_LONGSWORD.get(), LONGSWORD, itemModels);

		itemModels.generateFlatItem(Items.TITANIUM.get(), ModelTemplates.FLAT_ITEM);
		itemModels.generateFlatItem(Items.RAW_TITANIUM.get(), ModelTemplates.FLAT_ITEM);
		itemModels.generateFlatItem(Items.CONCENTRATED_TITANIUM.get(), ModelTemplates.FLAT_ITEM);
		itemModels.generateFlatItem(Items.TITANIUM_PLATE.get(), ModelTemplates.FLAT_ITEM);
		itemModels.generateFlatItem(Items.BLACK_TITANIUM.get(), ModelTemplates.FLAT_ITEM);

		itemModels.generateFlatItem(Items.TITANIUM_SWORD.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
		nonFlatSword(Items.TITANIUM_KATANA.get(), KATANA, itemModels);

		itemModels.generateTrimmableItem(Items.TITANIUM_HELMET.get(), ArmorMaterials.TITANIUM.get().assetId(),
				"helmet", false);
		itemModels.generateTrimmableItem(Items.TITANIUM_CHESTPLATE.get(), ArmorMaterials.TITANIUM.get().assetId(),
				"chestplate", false);
		itemModels.generateTrimmableItem(Items.TITANIUM_LEGGINGS.get(), ArmorMaterials.TITANIUM.get().assetId(),
				"leggings", false);
		itemModels.generateTrimmableItem(Items.TITANIUM_BOOTS.get(), ArmorMaterials.TITANIUM.get().assetId(),
				"boots", false);

		itemModels.generateFlatItem(Items.TITANIC_HELMET.get(), ModelTemplates.FLAT_ITEM);
		itemModels.generateFlatItem(Items.TITANIC_CHESTPLATE.get(), ModelTemplates.FLAT_ITEM);
		itemModels.generateFlatItem(Items.TITANIC_LEGGINGS.get(), ModelTemplates.FLAT_ITEM);
		itemModels.generateFlatItem(Items.TITANIC_BOOTS.get(), ModelTemplates.FLAT_ITEM);

		itemModels.generateFlatItem(Items.LOVE_BOWTIE.get(), ModelTemplates.FLAT_ITEM);
		itemModels.generateFlatItem(Items.LOVE_SHIRT.get(), ModelTemplates.FLAT_ITEM);
		itemModels.generateFlatItem(Items.LOVE_SKIRT.get(), ModelTemplates.FLAT_ITEM);
		itemModels.generateFlatItem(Items.LOVE_SHOES.get(), ModelTemplates.FLAT_ITEM);

		coreItem(Items.TITANIUM_CORE, itemModels);
		itemModels.generateFlatItem(Items.EMERALD_CORE.get(), ModelTemplates.FLAT_ITEM);

		itemModels.generateFlatItem(Items.MODEL_CACHE_LOGGER.get(), ModelTemplates.FLAT_ITEM);

		// BLOCKS
		blockModels.createTrivialCube(Blocks.TITANIUM_BLOCK.get());
		blockModels.createTrivialCube(Blocks.TITANIUM_ORE.get());
		blockModels.createTrivialCube(Blocks.DEEPSLATE_TITANIUM_ORE.get());
	}
}
