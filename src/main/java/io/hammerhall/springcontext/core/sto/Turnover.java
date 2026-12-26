package io.hammerhall.springcontext.core.sto;

/**
 * Подсчёт выручки. Перебирает все чеки отдела за день, поэтому идёт долго.
 */
public interface Turnover {

    /**
     * Сколько отдел заработал сегодня, в рублях.
     *
     * @throws IllegalStateException чеки не сошлись, и числа нет
     */
    int count(String department);
}
