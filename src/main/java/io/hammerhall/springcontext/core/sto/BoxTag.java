package io.hammerhall.springcontext.core.sto;

/**
 * Бирка на коробке.
 *
 * @param returnTo куда вернуть коробку
 */
public record BoxTag(String returnTo) {

    /** Строка на бирке. */
    public String line() {
        return "Бирка. Вернуть: " + returnTo;
    }
}
