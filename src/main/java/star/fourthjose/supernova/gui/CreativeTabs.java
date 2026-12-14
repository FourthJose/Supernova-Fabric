package star.fourthjose.supernova.gui;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import star.fourthjose.supernova.Supernova;
import star.fourthjose.supernova.elements.Blocks;
import star.fourthjose.supernova.elements.Items;

public class CreativeTabs {
    public static final ResourceKey<CreativeModeTab> TITANIUM_KEY = ResourceKey.create(
            BuiltInRegistries.CREATIVE_MODE_TAB.key(),
            Identifier.fromNamespaceAndPath(Supernova.ID, "titanium"));

    public static final ResourceKey<CreativeModeTab> BASICS_KEY = ResourceKey.create(
            BuiltInRegistries.CREATIVE_MODE_TAB.key(),
            Identifier.fromNamespaceAndPath(Supernova.ID, "basics"));

    public static final CreativeModeTab TITANIUM = FabricCreativeModeTab.builder()
            .title(Component.translatable("tab." + Supernova.ID + ".titanium"))
            .icon(Items.TITANIUM::getDefaultInstance)
            .displayItems((params, output) -> {
                output.accept(Blocks.TITANIUM_ORE);
                output.accept(Blocks.DEEPSLATE_TITANIUM_ORE);
                output.accept(Items.RAW_TITANIUM);
                output.accept(Items.TITANIUM);
                output.accept(Items.CONCENTRATED_TITANIUM);
                output.accept(Items.TITANIUM_PLATE);
                output.accept(Items.BLACK_TITANIUM);
                output.accept(Items.TITANIUM_CORE);
                output.accept(Blocks.TITANIUM_BLOCK);
                output.accept(Items.TITANIUM_SWORD);
                output.accept(Items.TITANIUM_KATANA);
                output.accept(Items.TITANIUM_HELMET);
                output.accept(Items.TITANIUM_CHESTPLATE);
                output.accept(Items.TITANIUM_LEGGINGS);
                output.accept(Items.TITANIUM_BOOTS);
                output.accept(Items.TITANIC_HELMET);
                output.accept(Items.TITANIC_CHESTPLATE);
                output.accept(Items.TITANIC_LEGGINGS);
                output.accept(Items.TITANIC_BOOTS);
            }).build();

    public static final CreativeModeTab EXAMPLE_TAB = FabricCreativeModeTab.builder()
            .title(Component.translatable("tab." + Supernova.ID + ".basics"))
            .icon(Items.MARKER::getDefaultInstance)
            .displayItems((params, output) -> {
                output.accept(Items.MARKER);
                output.accept(Items.ORANGE);
                output.accept(Items.REAPERS_LONGSWORD);
                output.accept(Items.WARDEN_STAFF);

                output.accept(Items.LOVE_BOWTIE);
                output.accept(Items.LOVE_SHIRT);
                output.accept(Items.LOVE_SKIRT);
                output.accept(Items.LOVE_SHOES);
            }).build();

    public static void register() {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, TITANIUM_KEY, TITANIUM);
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, BASICS_KEY, EXAMPLE_TAB);
    }
}