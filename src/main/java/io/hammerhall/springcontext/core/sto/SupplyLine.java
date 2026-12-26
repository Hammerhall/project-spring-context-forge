package io.hammerhall.springcontext.core.sto;

import java.util.List;
import java.util.Objects;

/**
 * Строка отчёта о поставке.
 *
 * @param part     имя части
 * @param item     вещь из неё; {@code null} — строка обо всей части
 * @param refusals почему не взяли; пусто — взяли
 */
public record SupplyLine(String part, Class<?> item, List<SupplyRefusal> refusals) {

    public SupplyLine {
        Objects.requireNonNull(part, "part");
        refusals = List.copyOf(refusals);
    }

    /** Взяли ли. */
    public boolean taken() {
        return refusals.isEmpty();
    }
}
