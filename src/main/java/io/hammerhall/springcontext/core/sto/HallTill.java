package io.hammerhall.springcontext.core.sto;

/**
 * Касса в зале.
 */
public class HallTill implements Till {

    private int charged;

    @Override
    public synchronized String pay(int rubles) {
        charged += rubles;
        return "чек на " + rubles + " ₽";
    }

    @Override
    public synchronized int charged() {
        return charged;
    }

    /** Сменить чековую ленту. */
    public String changeRoll() {
        return "лента новая";
    }
}
