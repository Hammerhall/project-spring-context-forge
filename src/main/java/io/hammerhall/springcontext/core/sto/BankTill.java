package io.hammerhall.springcontext.core.sto;

/**
 * Настоящая касса: списывает деньги с карты покупателя.
 */
public final class BankTill implements Till {

    private int charged;

    @Override
    public synchronized String pay(int rubles) {
        charged += rubles;
        return "Чек: " + rubles + " ₽";
    }

    @Override
    public synchronized int charged() {
        return charged;
    }
}
