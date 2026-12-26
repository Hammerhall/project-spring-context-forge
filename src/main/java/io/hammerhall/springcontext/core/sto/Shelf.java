package io.hammerhall.springcontext.core.sto;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Полка в зале — для товара одного вида.
 *
 * @param <T> что на ней стоит
 */
public final class Shelf<T> {

    private final String place;
    private final List<T> goods = new ArrayList<>();

    public Shelf(String place) {
        this.place = Objects.requireNonNull(place, "place");
    }

    /** Где полка: «у окна». */
    public String place() {
        return place;
    }

    /** Поставить на полку. */
    public synchronized void put(T item) {
        goods.add(Objects.requireNonNull(item, "item"));
    }

    /** Что на ней стоит — слева направо. */
    public synchronized List<T> goods() {
        return List.copyOf(goods);
    }
}
