package star.fourthjose.supernova.misc;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

public record Pair<A, B>(A first, B second) {
    public static <A, B> Pair<A, B> of(A first, B second) {
        return new Pair<>(first, second);
    }

    public List<Object> list() {
        return Arrays.asList(first, second);
    }

    public List<Object> nonNullList() {
        return Stream.of(first, second)
                .filter(Objects::nonNull)
                .toList();
    }
}