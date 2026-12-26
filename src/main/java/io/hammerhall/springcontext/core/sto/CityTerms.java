package io.hammerhall.springcontext.core.sto;

import java.util.Map;

/**
 * Сроки, которые сайт обещает покупателю: за сколько дней довезут в его город.
 *
 * @param days город — дни; строка {@code other} — для городов, которых здесь нет
 */
public record CityTerms(Map<String, Integer> days) {

    public CityTerms {
        days = Map.copyOf(days);
        if (!days.containsKey("other")) {
            throw new IllegalArgumentException("Нет строки other: что обещать остальным городам?");
        }
    }

    /** За сколько дней довезут в этот город. */
    public int daysTo(String city) {
        return days.getOrDefault(city, days.get("other"));
    }
}
