package io.hammerhall.springcontext.core.air;

import java.util.Objects;

/**
 * Стойка с весами: взвешивает ручную кладь и говорит, сколько в ней лишнего.
 */
public final class CheckInScale {

    private final BaggageRules rules;

    public CheckInScale(BaggageRules rules) {
        this.rules = Objects.requireNonNull(rules, "rules");
    }

    /** По каким правилам взвешивает стойка. */
    public BaggageRules rules() {
        return rules;
    }

    /** Лишние килограммы; {@code 0} — кладь в норме. */
    public int extra(int kilograms) {
        return Math.max(0, kilograms - rules.limit());
    }
}
