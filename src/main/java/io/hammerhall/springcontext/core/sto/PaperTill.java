package io.hammerhall.springcontext.core.sto;

/**
 * Учебная касса: чек печатает, денег не списывает.
 */
public final class PaperTill implements Till {

    @Override
    public String pay(int rubles) {
        return "Учебный чек: " + rubles + " ₽";
    }

    @Override
    public int charged() {
        return 0;
    }
}
