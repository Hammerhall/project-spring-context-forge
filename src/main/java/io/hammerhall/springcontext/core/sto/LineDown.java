package io.hammerhall.springcontext.core.sto;

/** Связь оборвалась. */
public class LineDown extends RuntimeException {

    public LineDown(String message) {
        super(message);
    }

    public LineDown(String message, Throwable cause) {
        super(message, cause);
    }
}
