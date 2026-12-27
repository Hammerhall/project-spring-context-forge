package io.hammerhall.springcontext.core.auc;

/** Позвонить нельзя: связи со станцией нет. */
public class NoLineYetException extends RuntimeException {

    /** Отказ с пояснением для гостя. */
    public NoLineYetException(String message) {
        super(message);
    }
}
