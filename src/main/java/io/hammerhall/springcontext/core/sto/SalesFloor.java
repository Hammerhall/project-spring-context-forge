package io.hammerhall.springcontext.core.sto;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Торговый зал: помнит, что поставили на полки.
 */
public final class SalesFloor {

    private final List<ShelfPlace> laid = new ArrayList<>();

    /** Поставить на полку. */
    public synchronized void put(ShelfPlace place) {
        laid.add(Objects.requireNonNull(place, "place"));
    }

    /** Всё, что поставили, — по порядку. */
    public synchronized List<ShelfPlace> laid() {
        return List.copyOf(laid);
    }
}
