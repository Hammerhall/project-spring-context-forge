package io.hammerhall.springcontext.core.auc;

import java.util.ArrayList;
import java.util.List;

/**
 * Книга вечера: кто и сколько выручил. По ней дом подводит итоги.
 */
public final class EveningBook {

    private final List<String> lines = new ArrayList<>();
    private Money total = new Money(0);

    /** Записать выручку: {@code зал: 40 000 ₽}. */
    public synchronized void add(String place, Money takings) {
        lines.add(place + ": " + takings);
        total = total.plus(takings);
    }

    /** Все записи по порядку. */
    public synchronized List<String> lines() {
        return List.copyOf(lines);
    }

    /** Сколько выручили за вечер. */
    public synchronized Money total() {
        return total;
    }
}
