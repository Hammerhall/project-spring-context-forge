package io.hammerhall.springcontext.core.auc;

import java.util.Objects;

/** Стойка с табличками: гость пойдёт в зал. */
public final class PaddleDesk implements GuestDesk {

    @Override
    public String welcome(String guest) {
        return Objects.requireNonNull(guest, "guest") + " — табличка";
    }
}
