package io.hammerhall.springcontext.core.sto;

/**
 * Ключ от банка.
 */
public interface BankKey {

    /** Настоящий ключ, знак в знак: его ждёт банк. */
    String open();
}
