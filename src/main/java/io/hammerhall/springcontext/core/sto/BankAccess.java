package io.hammerhall.springcontext.core.sto;

/**
 * Как магазин ходит в банк: по какому адресу и с каким ключом.
 */
public interface BankAccess {

    /** Адрес банка. */
    String url();

    /** Ключ, по которому банк узнаёт магазин. */
    BankKey key();
}
