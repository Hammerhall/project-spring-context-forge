package io.hammerhall.springcontext.core.auc;

/**
 * К этому перевозчику сейчас не дозвониться: все его линии заняты.
 */
public class LineBusyException extends RuntimeException {

    private final String carrier;

    /** @param carrier перевозчик, к которому звонили */
    public LineBusyException(String carrier) {
        super("Линии заняты: " + carrier);
        this.carrier = carrier;
    }

    /** Перевозчик, к которому звонили. */
    public String carrier() {
        return carrier;
    }
}
