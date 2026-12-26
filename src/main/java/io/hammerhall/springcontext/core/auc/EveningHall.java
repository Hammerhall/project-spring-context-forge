package io.hammerhall.springcontext.core.auc;

import java.util.Objects;

/**
 * Зал торгов, каким его сегодня открыли: шаг ставки, свет, места и вход.
 *
 * @param step     шаг ставки
 * @param light    чем освещён зал
 * @param seats    сколько в зале мест
 * @param entrance с какой улицы вход
 */
public record EveningHall(Money step, String light, int seats, String entrance) {

    public EveningHall {
        Objects.requireNonNull(step, "step");
        Objects.requireNonNull(light, "light");
        Objects.requireNonNull(entrance, "entrance");
    }

    /** Табличка у двери: {@code свет: люстра · шаг 1 000 ₽ · мест 120 · вход: Садовая, 4}. */
    public String sign() {
        return "свет: " + light + " · шаг " + step + " · мест " + seats + " · вход: " + entrance;
    }
}
