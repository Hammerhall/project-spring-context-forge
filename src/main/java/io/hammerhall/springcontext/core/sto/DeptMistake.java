package io.hammerhall.springcontext.core.sto;

/** Отдел описан так, что работать ему нельзя. */
public class DeptMistake extends RuntimeException {

    /** @param message какой отдел и что с ним не так */
    public DeptMistake(String message) {
        super(message);
    }
}
