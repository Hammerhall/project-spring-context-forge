package io.hammerhall.springcontext.core.air;

import java.time.LocalDate;

/**
 * Книга ночных отчётов. Лежит на диске, поэтому выключение приложения переживает.
 */
public interface NightLedger {

    /** Последние сутки, отчёт за которые отмечен. Пустой книга не бывает: первую строку вписали, когда открывали базу. */
    LocalDate last();

    /** Отметить: отчёт за эти сутки готов. */
    void done(LocalDate day);
}
