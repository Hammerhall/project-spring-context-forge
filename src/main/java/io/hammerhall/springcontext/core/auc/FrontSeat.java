package io.hammerhall.springcontext.core.auc;

import java.util.Objects;

/**
 * Кресло в первом ряду.
 *
 * @param mark кого ждут, пометка; {@code null} — кого угодно
 * @param name имя на спинке: написали, кого рассчитывали увидеть
 */
public record FrontSeat(String mark, String name) {

    public FrontSeat {
        Objects.requireNonNull(name, "name");
    }
}
