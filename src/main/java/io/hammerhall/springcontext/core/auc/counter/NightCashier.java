package io.hammerhall.springcontext.core.auc.counter;

/**
 * Ночной кассир.
 */
public class NightCashier extends Cashier {

    @Override
    public String take(int rubles, String card) {
        return "Принято " + rubles + " ₽";
    }
}
