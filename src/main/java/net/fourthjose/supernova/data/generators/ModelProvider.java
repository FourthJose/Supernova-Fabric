package net.fourthjose.supernova.data.generators;

import net.fourthjose.supernova.Supernova;
import net.fourthjose.supernova.elements.Items;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ModelProvider extends ItemModelProvider {
	public ModelProvider(PackOutput output, ExistingFileHelper fileHelper) {
		super(output, Supernova.ID, fileHelper);
	}
	
	@Override
	protected void registerModels() {
		basicItem(Items.ORANGE.get());
		basicItem(Items.TITANIUM.get());
		basicItem(Items.RAW_TITANIUM.get());
		basicItem(Items.CONCENTRATED_TITANIUM.get());
	}
	
}
