package io.hammerhall.springcontext.core.sto;

import java.util.Objects;

/**
 * Самая дорогая вещь магазина.
 */
public class CrownJewel {

    private final String title;
    private final int grams;

    /** @param grams вес, в граммах */
    public CrownJewel(String title, int grams) {
        this.title = Objects.requireNonNull(title, "title");
        this.grams = grams;
    }

    /** Что это: {@code корона}. */
    public String title() {
        return title;
    }

    /** Взвесить: вес в граммах. */
    public int weigh() {
        return grams;
    }

    /** Примерить: {@code Аня — в зеркале: корона}. */
    public String tryOn(String guest) {
        return guest + " — в зеркале: " + title;
    }
}
