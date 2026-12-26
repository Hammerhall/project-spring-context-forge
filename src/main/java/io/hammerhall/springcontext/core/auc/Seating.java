package io.hammerhall.springcontext.core.auc;

import java.util.List;
import java.util.Objects;

/**
 * Решение о кресле: сел гость или никто, и почему.
 *
 * @param guest  имя того, кто сел; {@code null} — отказ
 * @param reason причина отказа; {@code null} — гость сел
 * @param names  при отказе — между кем не выбрали, в порядке списка гостей
 */
public record Seating(String guest, Reason reason, List<String> names) {

    /** Почему кресло осталось пустым. */
    public enum Reason {
        /** Не подошёл никто. */
        NOBODY,
        /** Подошли двое или больше главных: названы они. */
        SEVERAL_MAIN,
        /** Подошли многие, и выбрать не по чему: названы все, кто подошёл. */
        SEVERAL
    }

    public Seating {
        names = List.copyOf(names);
    }

    /** В кресло сел этот гость. */
    public static Seating seated(String guest) {
        return new Seating(Objects.requireNonNull(guest, "guest"), null, List.of());
    }

    /** Кресло осталось пустым. */
    public static Seating refused(Reason reason, List<String> names) {
        return new Seating(null, Objects.requireNonNull(reason, "reason"), names);
    }
}
