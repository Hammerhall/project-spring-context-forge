package io.hammerhall.springcontext.core.sto;

import java.util.List;

/**
 * Смена грузчиков.
 *
 * @param men кто вышел — по местам; первый — старший смены
 */
public record DockCrew(List<String> men) {

    public DockCrew {
        men = List.copyOf(men);
    }

    /** Строка в журнале: {@code старший Ильин, с ним Орлов, Тюрин}. */
    public String line() {
        return "старший " + men.getFirst() + (men.size() == 1 ? "" : ", с ним " + String.join(", ", men.subList(1, men.size())));
    }
}
