package io.hammerhall.springcontext.core.auc;

/**
 * Сургучный пресс — отдельная библиотека: одни дома её купили, другие обходятся без неё.
 */
public final class WaxPress {

    private final String crest;

    /** Пресс с гербом: он останется на сургуче. */
    public WaxPress(String crest) {
        this.crest = crest;
    }

    /** Капнуть сургучом и приложить герб. */
    public String press(String paper) {
        return paper + " [сургуч: " + crest + "]";
    }
}
