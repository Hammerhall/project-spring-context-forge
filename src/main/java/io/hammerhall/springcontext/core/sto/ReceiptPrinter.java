package io.hammerhall.springcontext.core.sto;

/**
 * Принтер чеков.
 */
public interface ReceiptPrinter {

    /** Напечатать чек к заказу. */
    void receipt(String order);
}
