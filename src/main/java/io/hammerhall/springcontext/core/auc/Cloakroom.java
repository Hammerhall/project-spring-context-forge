package io.hammerhall.springcontext.core.auc;

/**
 * Гардероб: сколько в нём крючков и какая буква стоит на номерках.
 */
public class Cloakroom {

    private String letter = "?";
    private int hooks;
    private int taken;

    /** Буква на номерке: {@code Л}. */
    public void setLetter(String letter) {
        this.letter = letter;
    }

    /** Сколько в гардеробе крючков. */
    public void setHooks(int hooks) {
        this.hooks = hooks;
    }

    /** Сколько крючков ещё свободно. */
    public int free() {
        return hooks - taken;
    }

    /** Повесить пальто и получить номерок: {@code Л-1}. Крючков нет — ошибка. */
    public String hang() {
        if (free() == 0) {
            throw new IllegalStateException("В гардеробе " + letter + " мест нет");
        }
        return letter + "-" + ++taken;
    }
}
