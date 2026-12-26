package io.hammerhall.springcontext.core.air;

/**
 * У рейса нет тарифа.
 */
public final class NoTariff extends FareTrouble {

    private final String flight;

    /**
     * @param flight рейс: {@code SU-20}
     * @param cause  из-за чего; {@code null} — тарифа просто нет
     */
    public NoTariff(String flight, Throwable cause) {
        super("tariff lookup failed: " + flight, cause);
        this.flight = flight;
    }

    @Override
    public String what() {
        return "У рейса " + flight + " нет тарифа";
    }

    @Override
    public String remedy() {
        return "Впишите тариф рейса " + flight + " и запустите приложение снова";
    }
}
