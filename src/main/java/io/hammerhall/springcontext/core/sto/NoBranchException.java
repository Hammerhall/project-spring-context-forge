package io.hammerhall.springcontext.core.sto;

/**
 * Непонятно, чьё это дело: филиал не назван или такого у нас нет.
 */
public class NoBranchException extends RuntimeException {

    /** @param message что не так */
    public NoBranchException(String message) {
        super(message);
    }
}
