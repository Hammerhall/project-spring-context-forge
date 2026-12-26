package io.hammerhall.springcontext.core.air;

/**
 * Нет курса валюты, в которой считают цены.
 */
public final class NoRate extends FareTrouble {

    private final String currency;

    /**
     * @param currency валюта: {@code JPY}
     * @param cause    из-за чего; {@code null} — курс просто не прислали
     */
    public NoRate(String currency, Throwable cause) {
        super("rate is null: " + currency, cause);
        this.currency = currency;
    }

    @Override
    public String what() {
        return "Нет курса валюты " + currency;
    }

    @Override
    public String remedy() {
        return "Загрузите курс " + currency + " на сегодня и запустите приложение снова";
    }
}
