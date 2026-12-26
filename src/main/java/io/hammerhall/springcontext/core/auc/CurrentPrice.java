package io.hammerhall.springcontext.core.auc;

/** Цена, до которой дошли торги: её называет аукционист, а узнать может кто угодно. */
public interface CurrentPrice {

    /** Сколько дают сейчас. */
    Money now();
}
