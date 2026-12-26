package io.hammerhall.springcontext.core.auc;

import java.util.Objects;

/** Стойка с экранами: гость сделает ставки с экрана. */
public final class ScreenDesk implements GuestDesk {

    @Override
    public String welcome(String guest) {
        return Objects.requireNonNull(guest, "guest") + " — экран";
    }
}
