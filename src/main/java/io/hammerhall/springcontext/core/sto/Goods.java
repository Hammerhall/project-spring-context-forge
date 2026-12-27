package io.hammerhall.springcontext.core.sto;

/** Товар с полки. */
public interface Goods {

    /** Что это: «хлеб». */
    String name();

    /** Вернуть на полку: его не купили. */
    void backToShelf();
}
