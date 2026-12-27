package io.hammerhall.springcontext.core.air;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Книга продаж: один билет — одна строка.
 */
public final class SalesBook {

    private final List<String> lines = new CopyOnWriteArrayList<>();

    /** Записать билет: {@code Орлова · SU-1402 · 2}. Возвращает его номер: {@code билет 1}. */
    public synchronized String write(String surname, String flight, int people) {
        lines.add(surname + " · " + flight + " · " + people);
        return "билет " + lines.size();
    }

    /** Все проданные билеты по порядку. */
    public List<String> lines() {
        return List.copyOf(lines);
    }
}
