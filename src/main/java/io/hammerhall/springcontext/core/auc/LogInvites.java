package io.hammerhall.springcontext.core.auc;

/**
 * Приглашения только в журнал: обзвонят потом.
 */
public final class LogInvites implements InviteWay {

    @Override
    public String invite(String guest) {
        return "записано в журнал: " + guest;
    }
}
