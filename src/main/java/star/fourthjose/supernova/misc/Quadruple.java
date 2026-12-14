package star.fourthjose.supernova.misc;

import net.minecraft.world.entity.EquipmentSlotGroup;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

public record Quadruple<A, B, C, D>(A first, B second, C third, D fourth) {
    public static <A, B, C, D> Quadruple<A, B, C, D> of(A first, B second, C third, D fourth) {
        return new Quadruple<>(first, second, third, fourth);
    }

    public List<Object> list() {
        return Arrays.asList(first, second, third, fourth);
    }

    public List<Object> nonNullList() {
        return Stream.of(first, second, third, fourth)
                .filter(Objects::nonNull)
                .toList();
    }

    public static List<EquipmentSlotGroup> getLayers(Quadruple<Boolean, Boolean, Boolean, Boolean> mask) {
        if (mask == null) return List.of();
        return Stream.of(
                Boolean.TRUE.equals(mask.first()) ? EquipmentSlotGroup.HEAD : null,
                Boolean.TRUE.equals(mask.second()) ? EquipmentSlotGroup.CHEST : null,
                Boolean.TRUE.equals(mask.third()) ? EquipmentSlotGroup.LEGS : null,
                Boolean.TRUE.equals(mask.fourth()) ? EquipmentSlotGroup.FEET : null
        ).filter(Objects::nonNull).toList();
    }
}