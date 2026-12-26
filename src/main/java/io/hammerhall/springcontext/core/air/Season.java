package io.hammerhall.springcontext.core.air;

import java.time.LocalDate;
import java.util.List;

/**
 * Сезон полётов: с какого дня летают и в какие дни стоят.
 *
 * @param opens  первый день полётов
 * @param closed дни без полётов
 */
public record Season(LocalDate opens, List<LocalDate> closed) {

    public Season {
        closed = List.copyOf(closed);
    }

    /** Летают ли в этот день. */
    public boolean flies(LocalDate day) {
        return !day.isBefore(opens) && !closed.contains(day);
    }
}
