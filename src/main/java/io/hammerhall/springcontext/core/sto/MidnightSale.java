package io.hammerhall.springcontext.core.sto;

/** Распродажа, которая кончается в полночь. */
public interface MidnightSale {

    /** Почём отдадут сейчас то, что без скидки стоит {@code rubles}. */
    int price(int rubles);
}
