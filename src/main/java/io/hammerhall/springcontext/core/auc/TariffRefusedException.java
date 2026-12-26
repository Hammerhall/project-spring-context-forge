package io.hammerhall.springcontext.core.auc;

/** Новый тариф не приняли: в доме всё осталось, как было. */
public final class TariffRefusedException extends RuntimeException {

    public TariffRefusedException(String why) {
        super(why);
    }

    public TariffRefusedException(String why, Throwable cause) {
        super(why, cause);
    }
}
