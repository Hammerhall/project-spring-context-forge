package io.hammerhall.springcontext.core.auc;

import java.util.Objects;

/**
 * Вещь в сейфе дома — одна строка описи.
 *
 * @param shelf    на какой полке лежит, считают с первой
 * @param title    что это: «Перстень с гранатом, 1898»
 * @param estimate во сколько вещь оценили
 */
public record SafeItem(int shelf, String title, Money estimate) {

    public SafeItem {
        if (shelf < 1) {
            throw new IllegalArgumentException("Полки считают с первой: " + shelf);
        }
        Objects.requireNonNull(title, "title");
        Objects.requireNonNull(estimate, "estimate");
    }

    /** Строка описи: {@code полка 3 · Перстень с гранатом, 1898 · оценка 75 000 ₽}. */
    @Override
    public String toString() {
        return "полка " + shelf + " · " + title + " · оценка " + estimate;
    }
}
