package io.hammerhall.springcontext.core.sto;

import java.util.Objects;

/**
 * Постамат.
 *
 * @param kind  вид
 * @param title как называется у покупателя
 * @param cells сколько в нём ячеек
 */
public record LockerWay(String kind, String title, Integer cells) implements WayToBuyer {

    public LockerWay {
        Objects.requireNonNull(title, "нет title");
        Objects.requireNonNull(cells, "нет cells");
    }
}
