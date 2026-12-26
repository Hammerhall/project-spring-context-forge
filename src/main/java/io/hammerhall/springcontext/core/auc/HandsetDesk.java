package io.hammerhall.springcontext.core.auc;

import java.util.Objects;

/** Стойка с телефонными трубками: гость будет называть ставки по телефону. */
public final class HandsetDesk implements GuestDesk {

    @Override
    public String welcome(String guest) {
        return Objects.requireNonNull(guest, "guest") + " — трубка";
    }
}
