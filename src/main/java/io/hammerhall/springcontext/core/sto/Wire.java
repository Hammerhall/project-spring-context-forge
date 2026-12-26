package io.hammerhall.springcontext.core.sto;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;

/** Провод под прилавком: одни в него говорят, другие слушают. Не слушает никто — сказанное пропало. */
public final class Wire {

    private final Map<String, Consumer<String>> listeners = new HashMap<>();

    /** Подключиться и слушать то, что говорят для этого имени. */
    public synchronized void plugIn(String name, Consumer<String> listener) {
        listeners.put(Objects.requireNonNull(name, "name"), Objects.requireNonNull(listener, "listener"));
    }

    /** Отключиться. */
    public synchronized void unplug(String name) {
        listeners.remove(name);
    }

    /** Сказать; ответа не бывает. */
    public synchronized void say(String name, String words) {
        Consumer<String> listener = listeners.get(name);
        if (listener != null) {
            listener.accept(words);
        }
    }
}
