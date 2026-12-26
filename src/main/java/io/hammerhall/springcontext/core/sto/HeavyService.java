package io.hammerhall.springcontext.core.sto;

import java.util.Set;

/** Тяжёлая служба магазина: поднимают её долго. */
public interface HeavyService {

    /** Имя: {@code till}. */
    String name();

    /** Имена тех, без кого ей не подняться. */
    Set<String> needs();

    /** Без неё магазин не открывают. */
    boolean vital();

    /** Поднять. Возвращается, когда служба готова; не вышло — ошибка, любая. */
    void open() throws Exception;

    /** Погасить поднятую. */
    void putOut();
}
