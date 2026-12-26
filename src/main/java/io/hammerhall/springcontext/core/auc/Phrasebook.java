package io.hammerhall.springcontext.core.auc;

import java.util.Map;
import java.util.TreeMap;

/**
 * Разговорник переводчика: русское слово — английское. Слова, которого в нём нет, он не трогает.
 */
public final class Phrasebook {

    private final Map<String, String> words;

    /** Разговорник с этими словами: русское → английское. */
    public Phrasebook(Map<String, String> words) {
        this.words = new TreeMap<>(words);
    }

    /** Перевести письмо. */
    public String toEnglish(String letter) {
        String english = letter;
        for (Map.Entry<String, String> word : words.entrySet()) {
            english = english.replace(word.getKey(), word.getValue());
        }
        return english;
    }
}
