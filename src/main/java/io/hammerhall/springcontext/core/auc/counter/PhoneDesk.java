package io.hammerhall.springcontext.core.auc.counter;

import io.hammerhall.springcontext.core.auc.OffRecord;

/**
 * Договор: позвонить покупателю о вещи.
 */
public interface PhoneDesk {

    /** Позвонить. */
    String ring(@OffRecord String phone, String lot);
}
