package io.hammerhall.springcontext.core.sto;

import java.util.Map;

/**
 * Телефонные коды городов.
 */
public class CityCodes implements PhoneLine {

    private static final Map<String, String> CODES = Map.of("Тула", "4872", "Омск", "3812", "Орёл", "4862");

    /** Код города: {@code 4872}; незнакомый город — {@code кода нет}. */
    @Override
    public String answer(String city) {
        return CODES.getOrDefault(city, "кода нет");
    }
}
