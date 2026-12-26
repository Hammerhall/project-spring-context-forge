package io.hammerhall.springcontext.core.air;

/**
 * Билетная касса: принимает деньги, отдаёт квитанцию печатнику и прощается с пассажиром.
 */
public final class FareDesk {

    private final SlipClerk clerk;
    private int cash;

    /** @param clerk кому касса отдаёт квитанции */
    public FareDesk(SlipClerk clerk) {
        this.clerk = clerk;
    }

    /** Принять оплату; ответ — что касса говорит пассажиру. */
    public String pay(String passenger, int rubles) {
        cash += rubles;
        clerk.take(passenger + ": " + rubles + " ₽");
        return "Счастливого пути, " + passenger + "!";
    }

    /** Сколько рублей в кассе. */
    public int cash() {
        return cash;
    }
}
