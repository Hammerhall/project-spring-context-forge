package io.hammerhall.springcontext.core.auc;

/**
 * Приглашения с гонцом.
 */
public final class RunnerInvites implements InviteWay {

    @Override
    public String invite(String guest) {
        return "гонец ушёл: " + guest;
    }
}
