package io.hammerhall.springcontext.core.sto;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Склад, на котором собирают заказы. */
public final class Depot {

    private final String town;
    private final List<String> packed = new ArrayList<>();

    /** @param town где он стоит: «Северный» */
    public Depot(String town) {
        this.town = Objects.requireNonNull(town, "town");
    }

    /** Где он стоит. */
    public String town() {
        return town;
    }

    /** Собрать заказ. */
    public synchronized void pack(String order) {
        packed.add(Objects.requireNonNull(order, "order"));
    }

    /** Какие заказы здесь собрали — по порядку. */
    public synchronized List<String> packed() {
        return List.copyOf(packed);
    }
}
