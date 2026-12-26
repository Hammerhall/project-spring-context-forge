package io.hammerhall.springcontext.core.sto;

import java.util.Objects;

/**
 * Справочник телефонов магазина.
 */
public class PhoneBook implements PhoneLine {

    private final CityCodes codes;

    public PhoneBook(CityCodes codes) {
        this.codes = Objects.requireNonNull(codes, "codes");
    }

    /** Как найти службу: {@code warehouse (4872)}. */
    @Override
    public String answer(String service) {
        return service + " (" + codes.answer("Тула") + ")";
    }
}
