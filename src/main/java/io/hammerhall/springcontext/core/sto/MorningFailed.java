package io.hammerhall.springcontext.core.sto;

/** Магазин сегодня не открыть. */
public class MorningFailed extends RuntimeException {

    private final String service;

    /** @param service обязательная служба, которой не будет */
    public MorningFailed(String service) {
        super("Магазин не открыть: нет службы " + service);
        this.service = service;
    }

    /** Какой службы не будет. */
    public String service() {
        return service;
    }
}
