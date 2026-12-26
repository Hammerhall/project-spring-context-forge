package io.hammerhall.springcontext.core.air;

import java.util.List;

/**
 * Настройки стоек регистрации одного рейса.
 *
 * @param closeBefore за сколько минут до вылета стойки закрывают
 * @param terminal    терминал: {@code B}
 * @param desks       номера стоек, по порядку
 */
public record StandSettings(int closeBefore, String terminal, List<String> desks) {

    public StandSettings {
        desks = List.copyOf(desks);
    }

    /** Строка на табло: {@code Терминал B, стойки 114, 115. Закрываем за 40 мин}. */
    public String line() {
        return "Терминал " + terminal + ", стойки " + String.join(", ", desks) + ". Закрываем за " + closeBefore + " мин";
    }
}
