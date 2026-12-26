package io.hammerhall.springcontext.core.sto;

/** Кладовщик. */
public interface Storekeeper {

    /** Как его зовут. */
    String name();

    /** Где он работает: «холодильник», «приёмка». */
    String post();
}
