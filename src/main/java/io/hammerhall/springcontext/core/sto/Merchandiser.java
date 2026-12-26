package io.hammerhall.springcontext.core.sto;

import java.util.Objects;

/**
 * Товаровед: отвечает за одну полку.
 *
 * @param <T> его товар
 */
public final class Merchandiser<T> {

    private final Shelf<T> shelf;

    public Merchandiser(Shelf<T> shelf) {
        this.shelf = Objects.requireNonNull(shelf, "shelf");
    }

    /** Строка отчёта: {@code полка у окна, на ней 2}. */
    public String report() {
        return "полка " + shelf.place() + ", на ней " + shelf.goods().size();
    }
}
