package io.hammerhall.springcontext.core.sto;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Прилавок: помнит, что на него выставили.
 */
public final class Stall {

    private final List<String> goods = new ArrayList<>();

    /** Выставить товар с ценником. */
    public synchronized void display(String name, int price) {
        goods.add(Objects.requireNonNull(name, "name") + " — " + price + " ₽");
    }

    /** Что стоит на прилавке, по порядку: {@code самовар — 9000 ₽}. */
    public synchronized List<String> goods() {
        return List.copyOf(goods);
    }
}
