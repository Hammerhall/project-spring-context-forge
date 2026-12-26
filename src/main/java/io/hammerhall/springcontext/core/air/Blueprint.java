package io.hammerhall.springcontext.core.air;

import java.util.List;

/**
 * Чертёж тренажёра.
 *
 * @param model модель самолёта
 * @param parts какие детали ставить и в каком порядке: {@code штурвал}, {@code педали}
 */
public record Blueprint(String model, List<String> parts) {

    public Blueprint {
        parts = List.copyOf(parts);
    }
}
