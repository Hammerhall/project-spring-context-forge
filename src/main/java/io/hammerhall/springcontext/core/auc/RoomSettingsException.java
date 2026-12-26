package io.hammerhall.springcontext.core.auc;

import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

/** С такими строками о залах дом не открывается. */
public final class RoomSettingsException extends RuntimeException {

    private final transient SortedMap<String, String> lines;

    /** Плохие строки: имя настройки, как в файле, и что с ней не так. */
    public RoomSettingsException(Map<String, String> lines) {
        super("Строки о залах: " + new TreeMap<>(lines));
        this.lines = new TreeMap<>(lines);
    }

    public SortedMap<String, String> lines() {
        return lines;
    }
}
