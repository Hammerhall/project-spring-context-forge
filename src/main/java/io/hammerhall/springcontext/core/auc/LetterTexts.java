package io.hammerhall.springcontext.core.auc;

import java.util.Map;

/**
 * Тексты писем гостям.
 *
 * @param byKind вид письма → текст; вместо {@code {гость}} в письмо ставят имя гостя
 */
public record LetterTexts(Map<String, String> byKind) {

    public LetterTexts {
        byKind = Map.copyOf(byKind);
    }
}
