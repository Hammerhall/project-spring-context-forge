package io.hammerhall.springcontext.core.sto;

import java.util.Objects;

/** Такой предел наличных в кассе держать нельзя. */
public class BadCashLimit extends RuntimeException {

    private final String setting;
    private final int value;

    /**
     * @param setting имя настройки, в которой он стоит
     * @param value   что в ней написано
     */
    public BadCashLimit(String setting, int value) {
        super(setting + ": " + value + " — столько в кассе держать нельзя");
        this.setting = Objects.requireNonNull(setting, "setting");
        this.value = value;
    }

    /** Имя настройки. */
    public String setting() {
        return setting;
    }

    /** Что в ней написано. */
    public int value() {
        return value;
    }
}
