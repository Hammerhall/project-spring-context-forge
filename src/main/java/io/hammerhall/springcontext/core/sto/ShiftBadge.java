package io.hammerhall.springcontext.core.sto;

/** Бейдж кассира: его видит каждый, кого позвали из смены, — и только пока смена идёт. */
public final class ShiftBadge {

    /** Кто за кассой. */
    public static final ScopedValue<String> CASHIER = ScopedValue.newInstance();

    private ShiftBadge() {
    }

    /** Имя с бейджа; бейджа нет — прочерк. */
    public static String who() {
        return CASHIER.isBound() ? CASHIER.get() : "—";
    }
}
