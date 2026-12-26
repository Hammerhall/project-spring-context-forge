package io.hammerhall.springcontext.core.sto;

/** Машина инкассации. */
@FunctionalInterface
public interface CashTruck {

    /** Вызвать машину: она приезжает сразу и увозит выручку. */
    void call();
}
