package io.hammerhall.springcontext.core.sto;

/** Бумажные ценники. */
public final class PaperTags {

    /** Ценник: {@code чайник — 900 ₽}. */
    public String print(String goods, int rubles) {
        return goods + " — " + rubles + " ₽";
    }
}
