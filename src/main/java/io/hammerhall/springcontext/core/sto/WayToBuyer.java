package io.hammerhall.springcontext.core.sto;

/** Способ доставить заказ покупателю. У каждого вида, кроме общего, свои поля. */
public interface WayToBuyer {

    /** Вид: {@code courier}. */
    String kind();

    /** Как называется у покупателя: «Курьер до двери». */
    String title();
}
