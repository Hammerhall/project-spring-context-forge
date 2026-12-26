package io.hammerhall.springcontext.core.sto;

/** Оформление витрины. */
public interface Decor {

    /** Какой в витрине свет. */
    String light();

    /** Сколько в ней манекенов. */
    int mannequins();

    /** Что написано на афише. */
    String poster();
}
