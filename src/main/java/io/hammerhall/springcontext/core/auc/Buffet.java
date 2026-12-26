package io.hammerhall.springcontext.core.auc;

/**
 * Вечерний буфет: открылся — и сразу под присмотром сторожа.
 */
public class Buffet {

    private final NightGuard guard;

    public Buffet(NightGuard guard) {
        this.guard = guard;
        guard.watch("буфет");
    }

    /** Кто присматривает за буфетом. */
    public NightGuard guard() {
        return guard;
    }
}
