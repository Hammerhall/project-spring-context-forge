package io.hammerhall.springcontext.core.auc;

/** Тот, кто умеет снимать мерку. */
public interface Measurer {

    /** Снять мерку с вещи и сказать, какая она. */
    String measure(String thing);
}
