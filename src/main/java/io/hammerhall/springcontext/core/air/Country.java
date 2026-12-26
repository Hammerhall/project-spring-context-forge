package io.hammerhall.springcontext.core.air;

import java.util.Objects;

/**
 * Страница книги стран.
 *
 * @param name       страна: «Япония»
 * @param hotels     сколько там гостиниц, с которыми авиакомпания в договоре
 * @param visaWindow номер окна, в котором оформляют визу
 */
public record Country(String name, int hotels, int visaWindow) {

    public Country {
        Objects.requireNonNull(name, "name");
        if (hotels < 0 || visaWindow < 1) {
            throw new IllegalArgumentException("гостиниц — не меньше нуля, окна считают с первого: " + name);
        }
    }
}
