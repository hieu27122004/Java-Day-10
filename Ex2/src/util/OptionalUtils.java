package util;

import java.util.Optional;
import java.util.function.Function;
import java.util.function.Supplier;

public class OptionalUtils {
    public static <T> Optional<T> ofNullable(T value) {
        return Optional.ofNullable(value);
    }

    public static <T> T getOrDefault(Optional<T> opt, T defaultVal) {
        return opt.orElse(defaultVal);
    }

    public static <T, R> Optional<R> mapIfPresent(Optional<T> opt, Function<T, R> mapper) {
        return opt.map(mapper);
    }

    public static <T> Optional<T> filter(Optional<T> opt, Function<T, Boolean> predicate) {
        return opt.filter(predicate::apply);
    }

    public static <T> T getOrSupply(Optional<T> opt, Supplier<T> supplier) {
        return opt.orElseGet(supplier);
    }
}
