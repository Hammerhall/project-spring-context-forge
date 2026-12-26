package io.hammerhall.springcontext.core.sto;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Склад магазина: чего и сколько на нём лежит. */
public final class Warehouse {

    private final Map<String, Integer> goods = new HashMap<>();

    /** Принять на склад. */
    public synchronized void accept(String name, int count) {
        goods.merge(Objects.requireNonNull(name, "name"), count, Integer::sum);
    }

    /** Забрать одну штуку; нет такой — {@link IllegalStateException}. */
    public synchronized void take(String name) {
        if (left(name) == 0) {
            throw new IllegalStateException("на складе нет: " + name);
        }
        goods.merge(name, -1, Integer::sum);
    }

    /** Сколько осталось. */
    public synchronized int left(String name) {
        return goods.getOrDefault(name, 0);
    }
}
