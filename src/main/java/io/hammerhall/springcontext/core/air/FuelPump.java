package io.hammerhall.springcontext.core.air;

import java.util.ArrayList;
import java.util.List;

/**
 * Насос для заправки самолётов, вещь подрядчика. Перед работой его раскручивают: {@link #spinUp()}. После работы
 * стравливают давление: {@link #bleed()}, иначе сорвёт шланг.
 */
public final class FuelPump {

    private final List<String> history = new ArrayList<>();
    private boolean spinning;

    /** Раскрутить: насос готов подавать топливо. */
    public synchronized void spinUp() {
        history.add("раскрутили");
        spinning = true;
    }

    /** Подать топливо. Насос не раскручен — {@link IllegalStateException}. */
    public synchronized void pump(int liters) {
        if (!spinning) {
            throw new IllegalStateException("Насос не раскручен, топлива нет");
        }
        history.add("подал " + liters + " л");
    }

    /** Стравить давление: насос стоит. */
    public synchronized void bleed() {
        history.add("стравили давление");
        spinning = false;
    }

    /** Всё, что было с насосом, по порядку. */
    public synchronized List<String> history() {
        return List.copyOf(history);
    }
}
