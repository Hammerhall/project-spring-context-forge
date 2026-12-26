package io.hammerhall.springcontext.core.air;

import java.time.LocalDate;
import java.util.Map;

/**
 * Розыск багажа: забытый чемодан нашёлся, и его везут хозяину домой. В каждый город — за свой срок.
 */
public final class LostBaggage {

    private final Map<String, Integer> days;

    /**
     * @param days за сколько дней довозят чемодан: код города — дни
     */
    public LostBaggage(Map<String, Integer> days) {
        this.days = Map.copyOf(days);
    }

    /** Сроки доставки по коду города. */
    public Map<String, Integer> days() {
        return days;
    }

    /**
     * Какого числа чемодан будет у хозяина, если нашёлся он в этот день. Города нет среди сроков —
     * {@link IllegalArgumentException}: туда не возят.
     */
    public LocalDate arrives(String cityCode, LocalDate found) {
        Integer term = days.get(cityCode);
        if (term == null) {
            throw new IllegalArgumentException("Доставки в город нет: " + cityCode);
        }
        return found.plusDays(term);
    }
}
