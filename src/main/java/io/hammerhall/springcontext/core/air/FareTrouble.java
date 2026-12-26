package io.hammerhall.springcontext.core.air;

/**
 * Беда с ценами, о которой авиакомпания знает заранее: что случилось и что с этим делать.
 */
public abstract class FareTrouble extends RuntimeException {

    protected FareTrouble(String message, Throwable cause) {
        super(message, cause);
    }

    /** Что случилось — словами для дежурного. */
    public abstract String what();

    /** Что сделать, чтобы это прошло. */
    public abstract String remedy();
}
