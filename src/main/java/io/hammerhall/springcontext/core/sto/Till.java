package io.hammerhall.springcontext.core.sto;

/** Касса. */
public interface Till {

    /** Принять оплату и напечатать чек. */
    String pay(int rubles);

    /** Сколько рублей касса списала с покупателей. */
    int charged();
}
