package io.hammerhall.springcontext.core.auc;

/** Мастер, который чинит вещи. */
public interface Craftsman {

    /** Починить вещь и сказать, что сделано. */
    String repair(String thing);
}
