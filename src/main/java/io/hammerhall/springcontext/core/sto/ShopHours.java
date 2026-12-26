package io.hammerhall.springcontext.core.sto;

import java.time.LocalTime;
import java.util.Objects;

/**
 * Часы работы филиала.
 *
 * @param code   код филиала: четыре цифры, как на вывеске
 * @param opens  когда открывается
 * @param closes когда закрывается
 */
public record ShopHours(String code, LocalTime opens, LocalTime closes) {

    public ShopHours {
        Objects.requireNonNull(code, "code");
        Objects.requireNonNull(opens, "opens");
        Objects.requireNonNull(closes, "closes");
    }

    /** Строка для вывески: {@code 0301: 11:00–20:00}. */
    public String sign() {
        return code + ": " + opens + "–" + closes;
    }
}
