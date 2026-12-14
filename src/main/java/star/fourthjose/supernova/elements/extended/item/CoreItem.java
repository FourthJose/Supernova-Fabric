package star.fourthjose.supernova.elements.extended.item;

import java.util.List;

import org.apache.commons.lang3.tuple.Triple;

import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.CraftingMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.level.Level;
import star.fourthjose.supernova.Supernova;
import star.fourthjose.supernova.data.CoreMaterial;
import star.fourthjose.supernova.data.DataComponents;
import star.fourthjose.supernova.elements.Items;
import star.fourthjose.supernova.misc.PurityRoller;

@Deprecated
public class CoreItem extends Item {
    public static final Identifier BOOST_ARMOR = Identifier.fromNamespaceAndPath(Supernova.ID,
            "core_armor_boost");
    public static final Identifier BOOST_SPEED = Identifier.fromNamespaceAndPath(Supernova.ID,
            "core_speed_boost");
    public static final Identifier UNKNOWN = Identifier.fromNamespaceAndPath(Supernova.ID,
            "unknown");
    private final PurityRoller roller;
    private final Identifier slot;
    private final CoreMaterial material;

    public static enum CoreSlot {
        HELMET("helmet"),
        EDGES("helmet_boots"),
        UNEVENS("helmet_legs"),
        CHEST("chestplate"),
        SUPERIOR("helmet_chest"),
        EVENS("chestplate_boots"),
        LEGS("leggings"),
        CENTRAL("chest_legs"),
        BOOTS("boots"),
        LEGS_BOOTS("leggings_boots"),
        WHOLE("armor"),
        UNKNOWN("unknown");

        private String displayName;

        private CoreSlot(String displayName) {
            this.displayName = displayName;
        }

        public String getName() {
            return this.displayName;
        }

        public MutableComponent getKey() {
            return Component.translatable("core.slot." + Supernova.ID + "." + this.displayName);
        }
    }

    public CoreItem(Item.Properties properties, Identifier slot, CoreMaterial material) {
        super(properties);
        this.slot = slot;
        this.material = material;
        this.roller = new PurityRoller(material.getMaxPurity());
    }

    public final PurityRoller getRoller() {
        return roller;
    }

    public final Identifier getSlot() {
        return this.slot;
    }

    public final CoreMaterial getMaterial() {
        return this.material;
    }

    public final CoreSlot getSlotObj() {
        return getSlotObj(this.slot.getPath());
    }

    public static final CoreSlot getSlotObj(String path) {
        return switch (path) {
            case "core_armor_boost" -> CoreSlot.WHOLE;
            case "core_speed_boost" -> CoreSlot.LEGS_BOOTS;
            default -> CoreSlot.UNKNOWN;
        };
    }

    public static final Identifier getBooster(String path) {
        return switch (path) {
            case "armor", "core_armor_boost" -> BOOST_ARMOR;
            case "speed", "core_speed_boost" -> BOOST_SPEED;
            default -> UNKNOWN;
        };
    }

    public static final ItemStack getCore(CoreMaterial material) {
        return switch (material.getName()) {
            case "titanium" -> new ItemStack(Items.TITANIUM_CORE);
            case "emerald" -> new ItemStack(Items.EMERALD_CORE);
            default -> ItemStack.EMPTY;
        };
    }

    public final ItemAttributeModifiers getAttributes(ItemStack appliedStack, Number purity, double sum) {
        return roller.attributeBoost(getClass(), this.slot, purity.floatValue(), sum, appliedStack).getFirst();
    }

    public final ItemAttributeModifiers getAttributes(Number purity, double sum) {
        return this.getAttributes(ItemStack.EMPTY, purity.floatValue(), sum);
    }

    public final ItemAttributeModifiers getAttributes(Number purity) {
        return this.getAttributes(purity.floatValue(), 0.0D);
    }

    public final ItemAttributeModifiers getAttributes(ItemStack appliedStack, ItemStack coreStack, double sum) {
        return this.getAttributes(appliedStack, coreStack.get(DataComponents.CORE_PURITY), sum);
    }

    public final ItemAttributeModifiers getAttributes(ItemStack coreStack, double sum) {
        return this.getAttributes(ItemStack.EMPTY, coreStack.get(DataComponents.CORE_PURITY), sum);
    }

    public final ItemAttributeModifiers getAttributes(ItemStack coreStack) {
        return this.getAttributes(coreStack.get(DataComponents.CORE_PURITY));
    }

    public final List<Triple<Holder<Attribute>, AttributeModifier, EquipmentSlotGroup>> getRawAttributes(
            ItemStack appliedStack, Number purity, double sum) {
        return roller.attributeBoost(getClass(), this.slot, purity.floatValue(), sum, appliedStack).getSecond();
    }

    public final List<Triple<Holder<Attribute>, AttributeModifier, EquipmentSlotGroup>> getRawAttributes(Number purity,
                                                                                                         double sum) {
        return this.getRawAttributes(ItemStack.EMPTY, purity.floatValue(), sum);
    }

    public final List<Triple<Holder<Attribute>, AttributeModifier, EquipmentSlotGroup>> getRawAttributes(Number purity) {
        return this.getRawAttributes(purity.floatValue(), 0.0D);
    }

    public final List<Triple<Holder<Attribute>, AttributeModifier, EquipmentSlotGroup>> getRawAttributes(
            ItemStack appliedStack, ItemStack coreStack, double sum) {
        return this.getRawAttributes(appliedStack, coreStack.get(DataComponents.CORE_PURITY), sum);
    }

    public final List<Triple<Holder<Attribute>, AttributeModifier, EquipmentSlotGroup>> getRawAttributes(
            ItemStack coreStack, double sum) {
        return this.getRawAttributes(coreStack.get(DataComponents.CORE_PURITY), sum);
    }

    public final List<Triple<Holder<Attribute>, AttributeModifier, EquipmentSlotGroup>> getRawAttributes(
            ItemStack coreStack) {
        return this.getRawAttributes(coreStack.get(DataComponents.CORE_PURITY));
    }

    private final void rollPurity(ItemStack stack) {
        int purity = this.roller.intRoll();
        stack.set(DataComponents.CORE_PURITY, purity);
    }

    @Override
    public void inventoryTick(ItemStack stack, ServerLevel level, Entity entity, EquipmentSlot slot) {
        if (stack.get(DataComponents.CORE_PURITY) == null) {
            rollPurity(stack);
        }
    }

    @Override
    public void onCraftedBy(ItemStack stack, Player player) {
        if (player.containerMenu instanceof CraftingMenu craftingMenu) {
            Slot outputSlot = craftingMenu.getSlot(0);
            if (outputSlot.getItem().get(DataComponents.CORE_PURITY) == null) {
                rollPurity(stack);
            }
        }
    }

    @Override
    public void onCraftedPostProcess(ItemStack stack, Level level) {
        rollPurity(stack);
    }
}