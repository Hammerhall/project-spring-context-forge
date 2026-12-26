package io.hammerhall.springcontext.core.auc;

/**
 * Библиотека рельефных оттисков. Стоит денег, и купил её не каждый дом.
 */
public class ReliefPress {

    /** Выдавить герб: {@code договор [оттиск: Дом Одина]}. */
    public String emboss(String paper, String crest) {
        return paper + " [оттиск: " + crest + "]";
    }
}
