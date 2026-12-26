package io.hammerhall.springcontext.core.sto;

import java.util.Optional;

/**
 * Доска с гвоздями, одна на все копии приложения. На гвозде висит не больше одной бирки; что на ней написать, решает
 * тот, кто её вешает. Каждое действие доска делает целиком: второй ждёт, пока закончит первый.
 */
public interface KeyBoard {

    /**
     * Повесить бирку на свободный гвоздь.
     *
     * @return {@code false} — гвоздь занят, на нём осталось то, что было
     */
    boolean hang(String nail, String tag);

    /** Что написано на бирке; пусто — гвоздь свободен. */
    Optional<String> read(String nail);

    /**
     * Сменить бирку {@code old} на {@code tag}.
     *
     * @return {@code false} — висит не {@code old}, и на гвозде осталось то, что было
     */
    boolean swap(String nail, String old, String tag);

    /** Освободить гвоздь, что бы на нём ни висело. */
    void clear(String nail);
}
