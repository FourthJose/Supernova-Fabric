package net.fourthjose.supernova.data.generators;

import java.util.Objects;

import net.fourthjose.supernova.Supernova;
import net.fourthjose.supernova.elements.Items;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.client.model.generators.ItemModelBuilder;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ModelProvider extends ItemModelProvider {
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
						ResourceLocation.fromNamespaceAndPath(item.getNamespace(), "item/" + item.getPath() + "_display"));
	}

	private void katanaItem(Item item) {
		basicItem(item);
		this.katanaItem((ResourceLocation) Objects.requireNonNull(BuiltInRegistries.ITEM.getKey(item)));
	}
	
	private ItemModelBuilder katanaItem(ResourceLocation item) {
		return (ItemModelBuilder) ((ItemModelBuilder) ((ItemModelBuilder) this.getBuilder(item.toString() + "_display"))
				.parent(new ModelFile.UncheckedModelFile(modLoc("item/ranged_sword")))).texture("display",
						ResourceLocation.fromNamespaceAndPath(item.getNamespace(), "item/" + item.getPath() + "_display"));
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
		handheldItem(Items.TITANIUM_SWORD.get());
		katanaItem(Items.TITANIUM_KATANA.get());
	}
}
