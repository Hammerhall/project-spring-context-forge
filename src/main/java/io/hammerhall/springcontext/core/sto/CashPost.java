package io.hammerhall.springcontext.core.sto;

/**
 * Касса в зале, как её видит дежурный.
 */
public interface CashPost {

    /** Как её зовут: {@code entrance}. */
    String name();

    /** Отвечает ли она сейчас. */
    boolean answers();

    /** Сколько метров ленты в ней осталось. */
    int paper();
}
