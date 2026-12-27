package io.hammerhall.springcontext.core.sto;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Касса от поставщика.
 *
 * @param number номер кассы
 * @param drawer ящик: сколько рублей в нём лежит
 */
public record CastTill(int number, AtomicInteger drawer) implements Till {

    /** Новая касса, ящик пуст. */
    public CastTill(int number) {
        this(number, new AtomicInteger());
    }

    @Override
    public String pay(int rubles) {
        drawer.addAndGet(rubles);
        return this + ": " + rubles + " ₽";
    }

    @Override
    public int charged() {
        return drawer.get();
    }

    /** Как касса подписана на чеке: {@code Касса № 4}. */
    @Override
    public String toString() {
        return "Касса № " + number;
    }
}
