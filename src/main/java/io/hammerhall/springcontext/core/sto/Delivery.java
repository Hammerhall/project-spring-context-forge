package io.hammerhall.springcontext.core.sto;

/** Как заказ попадает к покупателю. */
public interface Delivery {

    /** Отдать заказ в доставку; ответ — что с ним стало. */
    String hand(String order);
}
