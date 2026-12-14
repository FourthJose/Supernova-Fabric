package star.fourthjose.supernova.registries;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import star.fourthjose.supernova.Supernova;
import star.fourthjose.supernova.elements.extended.item.AttachableItem;
import star.fourthjose.supernova.elements.extended.item.equipment.CustomArmorItem;
import star.fourthjose.supernova.renderers.LayerDefinitionManager;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;

public final class ArmorClientRegistry {
    private static final Map<CustomArmorItem, ArmorVisual> ARMORS = new HashMap<>();
    private static final Map<AttachableItem, AttachableVisual> ATTACHABLES = new HashMap<>();
    private static final Map<ArmorAttachableKey, AttachableVisual> ARMOR_ATTACHABLES = new HashMap<>();

    public record ArmorAttachableKey(CustomArmorItem armor, AttachableItem attachable) {}

    @FunctionalInterface
    public interface TextureResolver {
        Identifier resolve(ItemStack attachableStack, ItemStack armorStack, EquipmentSlot slot);
    }

    public record ArmorVisual(
            ModelLayerLocation layerLocation,
            Identifier texture,
            Function<ModelPart, ? extends HumanoidModel<?>> modelFactory) {}

    public record AttachableVisual(
            ModelLayerLocation layerLocation,
            TextureResolver textureResolver,
            Function<ModelPart, ? extends HumanoidModel<?>> modelFactory) {}

    public static void registerArmor(
            CustomArmorItem item,
            Supplier<LayerDefinition> layerDef,
            Function<ModelPart, ? extends HumanoidModel<?>> modelFactory) {
        registerArmor(item, item.getMaterial().getName(), layerDef, modelFactory);
    }

    public static void registerArmor(
            CustomArmorItem item,
            String setName,
            Supplier<LayerDefinition> layerDef,
            Function<ModelPart, ? extends HumanoidModel<?>> modelFactory) {

        String path = setName + "/" + item.getArmorType().getSerializedName();
        ModelLayerLocation location = new ModelLayerLocation(
                Identifier.fromNamespaceAndPath(Supernova.ID, "armor/" + path), "main");
        Identifier texture = Identifier.fromNamespaceAndPath(
                Supernova.ID, "textures/entity/equipment/custom/" + path + ".png");

        LayerDefinitionManager.addLayer(location, layerDef.get());
        ARMORS.put(item, new ArmorVisual(location, texture, modelFactory));
    }

    public static void registerAttachable(
            AttachableItem item,
            String id,
            Supplier<LayerDefinition> layerDef,
            Function<ModelPart, ? extends HumanoidModel<?>> modelFactory,
            TextureResolver textureResolver) {

        ModelLayerLocation location = new ModelLayerLocation(
                Identifier.fromNamespaceAndPath(Supernova.ID, "attachable/" + id), "main");

        LayerDefinitionManager.addLayer(location, layerDef.get());
        ATTACHABLES.put(item, new AttachableVisual(location, textureResolver, modelFactory));
    }

    public static void registerAttachable(
            AttachableItem item,
            String id,
            Supplier<LayerDefinition> layerDef,
            Function<ModelPart, ? extends HumanoidModel<?>> modelFactory) {

        Identifier texture = Identifier.fromNamespaceAndPath(
                Supernova.ID, "textures/entity/attachable/" + id + ".png");
        registerAttachable(item, id, layerDef, modelFactory, (attachable, armor, slot) -> texture);
    }

    public static void registerAttachable(
            CustomArmorItem armor,
            AttachableItem item,
            String id,
            Supplier<LayerDefinition> layerDef,
            Function<ModelPart, ? extends HumanoidModel<?>> modelFactory,
            TextureResolver textureResolver) {

        ModelLayerLocation location = new ModelLayerLocation(
                Identifier.fromNamespaceAndPath(Supernova.ID, "attachable/" + id), "main");

        LayerDefinitionManager.addLayer(location, layerDef.get());
        ARMOR_ATTACHABLES.put(new ArmorAttachableKey(armor, item),
                new AttachableVisual(location, textureResolver, modelFactory));
    }

    public static void registerAttachable(
            CustomArmorItem armor,
            AttachableItem item,
            String id,
            Supplier<LayerDefinition> layerDef,
            Function<ModelPart, ? extends HumanoidModel<?>> modelFactory,
            Identifier texture) {

        registerAttachable(armor, item, id, layerDef, modelFactory, (attachable, armorStack, slot) -> texture);
    }

    public static @Nullable ArmorVisual getArmor(CustomArmorItem item) {
        return ARMORS.get(item);
    }

    public static @Nullable AttachableVisual getAttachable(AttachableItem item) {
        return ATTACHABLES.get(item);
    }

    public static @Nullable AttachableVisual getAttachable(CustomArmorItem armor, AttachableItem item) {
        AttachableVisual visual = ARMOR_ATTACHABLES.get(new ArmorAttachableKey(armor, item));
        return visual != null ? visual : ATTACHABLES.get(item);
    }
}
