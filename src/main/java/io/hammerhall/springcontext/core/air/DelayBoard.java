package io.hammerhall.springcontext.core.air;

/**
 * Табло задержек: показывает то, что есть в ленте.
 */
public final class DelayBoard {

    private final DelayFeed feed;

    /** @param feed лента, которую показывает табло */
    public DelayBoard(DelayFeed feed) {
        this.feed = feed;
    }

    /** Что сейчас на табло: {@code SU1402 +40 мин, SU34 +15 мин} или {@code задержек нет}. */
    public String shows() {
        return feed.lines().isEmpty() ? "задержек нет" : String.join(", ", feed.lines());
    }
}
