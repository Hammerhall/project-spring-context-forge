package io.hammerhall.springcontext.core.auc;

/**
 * Голос кассы: говорит с гостем на его языке.
 */
@FunctionalInterface
public interface TillVoice {

    /**
     * Сказать фразу.
     *
     * @param phrase   имя фразы: {@code till.closed}
     * @param language язык гостя: {@code ru}, {@code en}
     */
    String say(String phrase, String language);
}
