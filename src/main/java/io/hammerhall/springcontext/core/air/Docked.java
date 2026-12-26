package io.hammerhall.springcontext.core.air;

import java.util.Objects;

/**
 * Сообщение: самолёт встал на стоянку.
 *
 * @param flight рейс: {@code SU1402}
 * @param stand  номер стоянки
 */
public record Docked(String flight, int stand) {

    public Docked {
        Objects.requireNonNull(flight, "flight");
    }
}
