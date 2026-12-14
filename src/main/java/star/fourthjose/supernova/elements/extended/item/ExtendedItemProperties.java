package star.fourthjose.supernova.elements.extended.item;

import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import star.fourthjose.supernova.Supernova;
import star.fourthjose.supernova.elements.extended.item.properties.CorePurity;
import star.fourthjose.supernova.elements.extended.item.properties.HasAttachedLayer;

public class ExtendedItemProperties {
    public static void register() {
        Registry.register(
                BuiltInClientRegistries.RANGE_SELECT_ITEM_MODEL_PROPERTY_TYPE,
                Identifier.fromNamespaceAndPath(Supernova.ID, "purity"),
                CorePurity.MAP_CODEC);
        Registry.register(
                BuiltInClientRegistries.CONDITIONAL_ITEM_MODEL_PROPERTY_TYPE,
                Identifier.fromNamespaceAndPath(Supernova.ID, "has_attached_layer"),
                HasAttachedLayer.MAP_CODEC);
    }
}