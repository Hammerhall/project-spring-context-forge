package io.hammerhall.springcontext.core.auc;

/**
 * Подсветка: луч на лот, который сейчас продают.
 */
public class SpotLight {

    /** Осветить лот: {@code луч на L-101}. */
    public String shine(String lotNumber) {
        return "луч на " + lotNumber;
    }
}
