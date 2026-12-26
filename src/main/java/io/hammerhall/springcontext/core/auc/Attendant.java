package io.hammerhall.springcontext.core.auc;

import java.util.Objects;

/**
 * Гардеробщик: принимает пальто в своём гардеробе.
 */
public class Attendant {

    private final Cloakroom room;

    /** Гардеробщик этого гардероба. */
    public Attendant(Cloakroom room) {
        this.room = Objects.requireNonNull(room, "room");
    }

    /** Принять пальто и отдать номерок: {@code Л-1}. */
    public String takeCoat() {
        return room.hang();
    }
}
