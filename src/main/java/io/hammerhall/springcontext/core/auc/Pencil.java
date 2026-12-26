package io.hammerhall.springcontext.core.auc;

/**
 * Карандаш для пометок на полях.
 */
public class Pencil {

    private final String colour;

    /** Карандаш такого цвета: «синий». */
    public Pencil(String colour) {
        this.colour = colour;
    }

    public String colour() {
        return colour;
    }

    /** Пометка этим карандашом: {@code [синий] лот снят}. */
    public String mark(String note) {
        return "[" + colour + "] " + note;
    }
}
