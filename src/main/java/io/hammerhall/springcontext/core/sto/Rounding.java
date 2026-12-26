package io.hammerhall.springcontext.core.sto;

/** Как касса округляет сумму в чеке. */
public enum Rounding {

    /** Никак: рубли и копейки. */
    KOPECK,

    /** До целых рублей в пользу покупателя: копейки отбрасывают. */
    RUBLE
}
