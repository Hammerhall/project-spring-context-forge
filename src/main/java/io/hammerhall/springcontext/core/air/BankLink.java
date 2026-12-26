package io.hammerhall.springcontext.core.air;

/**
 * Связь с банком: через неё касса списывает деньги за билеты.
 */
public final class BankLink {

    private long charged;

    /** Списать деньги за билет, рубли. */
    public synchronized void charge(long rubles) {
        if (rubles <= 0) {
            throw new IllegalArgumentException("Списать можно только положительную сумму: " + rubles);
        }
        charged += rubles;
    }

    /** Сколько списано всего, рубли. */
    public synchronized long charged() {
        return charged;
    }
}
