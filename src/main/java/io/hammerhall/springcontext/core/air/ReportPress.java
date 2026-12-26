package io.hammerhall.springcontext.core.air;

import java.time.Instant;
import java.time.LocalDate;

/**
 * Печать отчётов: лист выходит прямо на стол начальнику базы.
 */
public interface ReportPress {

    /**
     * Напечатать отчёт за сутки: все рейсы от {@code from} до {@code to}, не считая {@code to}. Возвращается, когда лист
     * лёг на стол. Ошибка — что-то с принтером; вышел ли при этом лист, из неё не видно.
     */
    void print(LocalDate day, Instant from, Instant to);

    /** Лежит ли на столе отчёт за эти сутки. */
    boolean printed(LocalDate day);
}
