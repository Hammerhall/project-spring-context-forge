package io.hammerhall.springcontext.core.sto;

import java.util.Objects;

/**
 * Место на полке: какая полка и что на ней стоит.
 *
 * @param shelf номер полки
 * @param goods что на ней стоит
 */
public record ShelfPlace(int shelf, String goods) {

    public ShelfPlace {
        Objects.requireNonNull(goods, "goods");
    }
}
