package de.cronn.jira.sync;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public final class SetUtils {

    private SetUtils() {
    }

    @SafeVarargs
    public static <T> Set<T> newLinkedHashSet(T... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Set<T> difference(Set<? extends T> universe, Set<? extends T> exclusions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Collector<T, ?, Set<T>> toLinkedHashSet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
