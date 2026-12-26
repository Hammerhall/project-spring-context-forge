package io.hammerhall.springcontext.core.auc;

/** Обойщик: кресла, диваны, ширмы. */
public class Upholsterer implements Craftsman, Measurer {

    @Override
    public String measure(String thing) {
        return thing + ": два локтя сукна";
    }

    @Override
    public String repair(String thing) {
        return thing + ": сукно натянул";
    }
}
