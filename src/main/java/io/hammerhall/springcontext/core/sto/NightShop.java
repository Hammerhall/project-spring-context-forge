package io.hammerhall.springcontext.core.sto;

import java.util.Objects;

/**
 * Правила магазина на сегодня: каким его найдёт покупатель.
 *
 * @param door    как войти
 * @param light   какой в зале свет
 * @param bag     сколько стоит пакет, в рублях
 * @param returns сколько дней берут назад покупку; 0 — срок не назван
 */
public record NightShop(String door, String light, int bag, int returns) {

    public NightShop {
        Objects.requireNonNull(door, "door");
        Objects.requireNonNull(light, "light");
    }

    /** Листок у входа. */
    public String sheet() {
        return "дверь: " + door + " · свет: " + light + " · пакет: " + bag + " ₽ · возврат: " + (returns == 0 ? "?" : returns + " дн.");
    }
}
