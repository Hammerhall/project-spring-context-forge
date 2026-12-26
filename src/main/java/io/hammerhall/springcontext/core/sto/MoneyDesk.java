package io.hammerhall.springcontext.core.sto;

/**
 * Окно, где принимают деньги.
 */
public class MoneyDesk {

    private int rubles;

    /** Принять деньги: {@code принято 70 ₽}. */
    public synchronized String pay(int rubles) {
        this.rubles += rubles;
        return "принято " + rubles + " ₽";
    }

    /** Сколько принято, в рублях. */
    public synchronized int charged() {
        return rubles;
    }
}
