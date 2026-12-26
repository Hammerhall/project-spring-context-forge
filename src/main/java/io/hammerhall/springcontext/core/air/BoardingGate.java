package io.hammerhall.springcontext.core.air;

/**
 * Турникет у выхода на посадку: сверяет пассажира со списком рейса.
 */
public interface BoardingGate {

    /**
     * Проверить пассажира этого рейса. {@code true} — можно на борт, {@code false} — в списке его нет. Список не открылся — ошибка,
     * какая — зависит от того, что сломалось.
     */
    boolean admits(String flight, String passenger);
}
