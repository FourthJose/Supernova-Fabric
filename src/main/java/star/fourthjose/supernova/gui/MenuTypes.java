package star.fourthjose.supernova.gui;

import net.fabricmc.fabric.api.menu.v1.ExtendedMenuType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.inventory.MenuType;
import star.fourthjose.supernova.Supernova;
import star.fourthjose.supernova.gui.blockentities.MasterAttacherMenu;

public class MenuTypes {
    public static final MenuType<MasterAttacherMenu> MASTER_ATTACHER =
            Registry.register(BuiltInRegistries.MENU, Identifier.fromNamespaceAndPath(Supernova.ID, "master_attacher_menu"),
                    new ExtendedMenuType<>(MasterAttacherMenu::new, BlockPos.STREAM_CODEC));

    public static void register() {
    }
}
