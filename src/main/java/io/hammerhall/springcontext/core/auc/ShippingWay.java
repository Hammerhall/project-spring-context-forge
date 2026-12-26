package io.hammerhall.springcontext.core.auc;

/**
 * Способ доставить покупку: почта, фургон дома, курьер.
 */
public interface ShippingWay {

    /** Как его назвать покупателю: «Фургон дома». */
    String title();

    /** Сколько стоит доставка. */
    Money price();
}
