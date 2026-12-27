package star.fourthjose.supernova.elements;

import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.entity.BlockEntityType;
import star.fourthjose.supernova.Supernova;
import star.fourthjose.supernova.elements.extended.block.entity.MasterAttacherBlockEntity;

public class BlockEntities {
    public static final BlockEntityType<MasterAttacherBlockEntity> MASTER_ATTACHER = Registry.register(
            BuiltInRegistries.BLOCK_ENTITY_TYPE, Identifier.fromNamespaceAndPath(Supernova.ID, "master_attacher_be"),
            FabricBlockEntityTypeBuilder.create(MasterAttacherBlockEntity::new, Blocks.MASTER_ATTACHER).build());

    public static void register() {
    }
}
