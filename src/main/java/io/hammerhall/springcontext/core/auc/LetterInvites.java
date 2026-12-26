package io.hammerhall.springcontext.core.auc;

/**
 * Приглашения письмом.
 */
public final class LetterInvites implements InviteWay {

    @Override
    public String invite(String guest) {
        return "письмо отправлено: " + guest;
    }
}
