package io.hammerhall.springcontext.core.sto;

import java.util.Objects;

/**
 * Табло у входа. Пока на нём ничего не показали, написано «закрыто».
 */
public final class DoorSign {

    private volatile String text = "закрыто";

    /** Показать другой текст. */
    public void show(String text) {
        this.text = Objects.requireNonNull(text, "text");
    }

    /** Что на табло сейчас. */
    public String text() {
        return text;
    }
}
