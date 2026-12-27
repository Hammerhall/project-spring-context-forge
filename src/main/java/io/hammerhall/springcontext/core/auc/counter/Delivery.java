package io.hammerhall.springcontext.core.auc.counter;

import io.hammerhall.springcontext.core.auc.OffRecord;

/**
 * Договор: отвезти покупку.
 *
 * @param <T> что везут
 */
public interface Delivery<T> {

    /** Отвезти. */
    String carry(@OffRecord String address, T parcel, String note);
}
