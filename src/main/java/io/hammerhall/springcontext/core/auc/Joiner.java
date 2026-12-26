package io.hammerhall.springcontext.core.auc;

/** Столяр: стулья, рамы, шкафы. */
public class Joiner implements Craftsman, Measurer {

    @Override
    public String measure(String thing) {
        return thing + ": ножка короче на палец";
    }

    @Override
    public String repair(String thing) {
        return thing + ": ножку надставил";
    }
}
