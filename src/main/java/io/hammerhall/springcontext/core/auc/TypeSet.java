package io.hammerhall.springcontext.core.auc;

import java.util.ArrayList;
import java.util.List;

/**
 * Набор типографии: строки, собранные из литер. С одного набора печатают всё, что нужно дому на вечер; поправили набор —
 * поправка видна на каждом новом оттиске.
 */
public final class TypeSet {

    private static final List<String> TONIGHT = List.of(
            "Торги в большом зале, начало в 19:00",
            "Карманные часы, 1912",
            "Чугунный утюг, XIX век",
            "Гравюра «Порт», 1890-е");

    private final List<String> lines;

    public TypeSet(List<String> lines) {
        this.lines = new ArrayList<>(lines);
    }

    /** Набор на сегодняшний вечер. Каждый вызов — <b>новый</b> набор с теми же строками. */
    public static TypeSet tonight() {
        return new TypeSet(TONIGHT);
    }

    /** Поправить набор: всюду, где стоит {@code wrong}, поставить {@code right}. */
    public synchronized void correct(String wrong, String right) {
        lines.replaceAll(line -> line.replace(wrong, right));
    }

    /** Строки набора — как они стоят сейчас. */
    public synchronized List<String> lines() {
        return List.copyOf(lines);
    }
}
