package io.hammerhall.springcontext.core.auc;

import java.util.Objects;

/**
 * Экран зала: показывает, что сейчас продают. На репетиции рядом горит табличка, чтобы гости не приняли её за торги.
 */
public final class HallScreen {

    private final boolean rehearsal;

    /** Экран, который знает, репетиция сегодня или настоящие торги. */
    public HallScreen(boolean rehearsal) {
        this.rehearsal = rehearsal;
    }

    /** Репетиция ли сегодня. */
    public boolean rehearsal() {
        return rehearsal;
    }

    /** Что на экране: {@code Репетиция · Карманные часы, 1912}, на торгах — {@code Карманные часы, 1912}. */
    public String show(String title) {
        Objects.requireNonNull(title, "title");
        return rehearsal ? "Репетиция · " + title : title;
    }
}
