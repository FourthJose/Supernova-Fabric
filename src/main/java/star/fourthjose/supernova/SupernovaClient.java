package star.fourthjose.supernova;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.core.WritableRegistry;
import net.minecraft.resources.Identifier;
import star.fourthjose.supernova.elements.Items;
import star.fourthjose.supernova.elements.extended.item.ExtendedItemProperties;
import star.fourthjose.supernova.gui.MenuTypes;
import star.fourthjose.supernova.gui.blockentities.MasterAttacherScreen;
import star.fourthjose.supernova.models.armor.gentlecowboy.GentleCowboyHat;
import star.fourthjose.supernova.models.armor.love.LoveBowtie;
import star.fourthjose.supernova.models.armor.love.LoveShirt;
import star.fourthjose.supernova.models.armor.love.LoveShoes;
import star.fourthjose.supernova.models.armor.love.LoveSkirt;
import star.fourthjose.supernova.models.armor.titanic.TitanicBoots;
import star.fourthjose.supernova.models.armor.titanic.TitanicChestplate;
import star.fourthjose.supernova.models.armor.titanic.TitanicHelmet;
import star.fourthjose.supernova.models.armor.titanic.TitanicLeggings;
import star.fourthjose.supernova.registries.ArmorClientRegistry;

public class SupernovaClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ExtendedItemProperties.register();

        MenuScreens.register((WritableRegistry<MenuScreens.ScreenConstructor<?, ?>>) BuiltInClientRegistries.MENU_SCREEN,
                MenuTypes.MASTER_ATTACHER, MasterAttacherScreen::new);

        ArmorClientRegistry.registerArmor(
                Items.GENTLE_COWBOY_HAT,
                "gentle_cowboy",
                () -> GentleCowboyHat.create(CubeDeformation.NONE),
                GentleCowboyHat::new
        );

        ArmorClientRegistry.registerArmor(
                Items.TITANIC_HELMET,
                () -> TitanicHelmet.create(CubeDeformation.NONE),
                TitanicHelmet::new
        );
        ArmorClientRegistry.registerArmor(
                Items.TITANIC_CHESTPLATE,
                () -> TitanicChestplate.create(CubeDeformation.NONE),
                TitanicChestplate::new
        );
        ArmorClientRegistry.registerArmor(
                Items.TITANIC_LEGGINGS,
                () -> TitanicLeggings.create(CubeDeformation.NONE),
                TitanicLeggings::new
        );
        ArmorClientRegistry.registerArmor(
                Items.TITANIC_BOOTS,
                () -> TitanicBoots.create(CubeDeformation.NONE),
                TitanicBoots::new
        );

        ArmorClientRegistry.registerArmor(
                Items.LOVE_BOWTIE,
                "love",
                () -> LoveBowtie.create(CubeDeformation.NONE),
                LoveBowtie::new
        );
        ArmorClientRegistry.registerArmor(
                Items.LOVE_SHIRT,
                "love",
                () -> LoveShirt.create(CubeDeformation.NONE),
                LoveShirt::new
        );
        ArmorClientRegistry.registerArmor(
                Items.LOVE_SKIRT,
                "love",
                () -> LoveSkirt.create(CubeDeformation.NONE),
                LoveSkirt::new
        );
        ArmorClientRegistry.registerArmor(
                Items.LOVE_SHOES,
                "love",
                () -> LoveShoes.create(CubeDeformation.NONE),
                LoveShoes::new
        );

        ArmorClientRegistry.registerAttachable(
                Items.TITANIC_HELMET,
                Items.TITANIUM_CORE,
                "titanic/helmet_core",
                () -> TitanicHelmet.layer1(CubeDeformation.NONE),
                TitanicHelmet::new,
                Identifier.fromNamespaceAndPath(Supernova.ID, "textures/entity/equipment/custom/titanic/cores_helmet/titanium.png")
        );
        ArmorClientRegistry.registerAttachable(
                Items.TITANIC_CHESTPLATE,
                Items.TITANIUM_CORE,
                "titanic/chestplate_core",
                () -> TitanicChestplate.layer1(CubeDeformation.NONE),
                TitanicChestplate::new,
                Identifier.fromNamespaceAndPath(Supernova.ID, "textures/entity/equipment/custom/titanic/cores_chestplate/titanium.png")
        );
        ArmorClientRegistry.registerAttachable(
                Items.TITANIC_LEGGINGS,
                Items.TITANIUM_CORE,
                "titanic/leggings_core",
                () -> TitanicLeggings.layer1(CubeDeformation.NONE),
                TitanicLeggings::new,
                Identifier.fromNamespaceAndPath(Supernova.ID, "textures/entity/equipment/custom/titanic/cores_leggings/titanium.png")
        );
        ArmorClientRegistry.registerAttachable(
                Items.TITANIC_BOOTS,
                Items.TITANIUM_CORE,
                "titanic/boots_core",
                () -> TitanicBoots.layer1(CubeDeformation.NONE),
                TitanicBoots::new,
                Identifier.fromNamespaceAndPath(Supernova.ID, "textures/entity/equipment/custom/titanic/cores_boots/titanium.png")
        );

        ArmorClientRegistry.registerAttachable(
                Items.TITANIC_LEGGINGS,
                Items.EMERALD_CORE,
                "titanic/leggings_core",
                () -> TitanicLeggings.layer1(CubeDeformation.NONE),
                TitanicLeggings::new,
                Identifier.fromNamespaceAndPath(Supernova.ID, "textures/entity/equipment/custom/titanic/cores_leggings/emerald.png")
        );
        ArmorClientRegistry.registerAttachable(
                Items.TITANIC_BOOTS,
                Items.EMERALD_CORE,
                "titanic/boots_core",
                () -> TitanicBoots.layer1(CubeDeformation.NONE),
                TitanicBoots::new,
                Identifier.fromNamespaceAndPath(Supernova.ID, "textures/entity/equipment/custom/titanic/cores_boots/emerald.png")
        );
    }
}