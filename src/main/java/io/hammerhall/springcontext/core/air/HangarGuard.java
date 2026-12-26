package io.hammerhall.springcontext.core.air;

/**
 * Сторож ангара: пока он на посту, ангар закрыт для чужих.
 */
public final class HangarGuard {

    /** Доложить с поста. */
    public String report() {
        return "Сторож: у ангара спокойно";
    }
}
