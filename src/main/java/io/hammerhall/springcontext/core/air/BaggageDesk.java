package io.hammerhall.springcontext.core.air;

import java.util.Objects;

/**
 * Касса доплат: берёт плату за лишний вес ручной клади.
 */
public final class BaggageDesk {

    private final BaggageRules rules;

    public BaggageDesk(BaggageRules rules) {
        this.rules = Objects.requireNonNull(rules, "rules");
    }

    /** По каким правилам считает касса. */
    public BaggageRules rules() {
        return rules;
    }

    /** Доплата за кладь такого веса, рубли; {@code 0} — кладь в норме. */
    public int fee(int kilograms) {
        return Math.max(0, kilograms - rules.limit()) * rules.fee();
    }
}
