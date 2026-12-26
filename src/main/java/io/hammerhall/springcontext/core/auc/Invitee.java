package io.hammerhall.springcontext.core.auc;

import java.util.Objects;

/**
 * Гость из списка приглашённых.
 *
 * @param name  имя, у каждого своё
 * @param mark  пометка в приглашении: {@code коллекционер}; {@code null} — без пометки
 * @param main  главный гость
 * @param spare запасной гость
 * @param away  в этот вечер его не сажают
 */
public record Invitee(String name, String mark, boolean main, boolean spare, boolean away) {

    public Invitee {
        Objects.requireNonNull(name, "name");
    }
}
