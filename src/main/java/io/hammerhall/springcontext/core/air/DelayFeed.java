package io.hammerhall.springcontext.core.air;

import java.util.ArrayList;
import java.util.List;

/**
 * Лента задержек: сюда службы сообщают, какой рейс и на сколько опаздывает.
 */
public final class DelayFeed {

    private final List<String> lines = new ArrayList<>();

    /** Рейс задерживается на столько минут. */
    public synchronized void late(String flight, int minutes) {
        lines.add(flight + " +" + minutes + " мин");
    }

    /** Всё, что сообщили, по порядку: {@code SU1402 +40 мин}. */
    public synchronized List<String> lines() {
        return List.copyOf(lines);
    }
}
