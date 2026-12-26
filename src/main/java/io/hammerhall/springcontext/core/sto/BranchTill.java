package io.hammerhall.springcontext.core.sto;

import java.util.Objects;

/**
 * Касса филиала: знает свой номер и сколько приняла за день.
 */
public class BranchTill {

    private final String number;
    private int rubles;

    /** @param number номер кассы: {@code К-7} */
    public BranchTill(String number) {
        this.number = Objects.requireNonNull(number, "number");
    }

    /** Номер кассы. */
    public String number() {
        return number;
    }

    /** Принять деньги. */
    public synchronized void take(int rubles) {
        this.rubles += rubles;
    }

    /** Сколько принято за день, в рублях. */
    public synchronized int rubles() {
        return rubles;
    }
}
