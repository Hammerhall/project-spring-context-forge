package io.hammerhall.springcontext.core.air;

/**
 * Справочник тарифов: загружают его целиком, и это долго.
 */
public interface TariffBook {

    /** Загрузить справочник. Не вышло — ошибка, и тарифов по-прежнему нет. */
    void load();
}
