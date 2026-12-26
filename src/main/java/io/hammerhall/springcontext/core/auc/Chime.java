package io.hammerhall.springcontext.core.auc;

import java.util.Objects;

/**
 * Бьют часы: сообщение для всего дома.
 *
 * @param text что они говорят: {@code Бом! 19:00}
 */
public record Chime(String text) {

    public Chime {
        Objects.requireNonNull(text, "text");
    }
}
