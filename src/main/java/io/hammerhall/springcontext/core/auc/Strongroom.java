package io.hammerhall.springcontext.core.auc;

import java.util.ArrayList;
import java.util.List;

/**
 * Хранилище дома: на ночь вещи запирают здесь.
 */
public class Strongroom {

    private final List<String> things;

    /** Хранилище, в котором лежат эти вещи. */
    public Strongroom(List<String> things) {
        this.things = new ArrayList<>(things);
    }

    /** Вынести всё, что есть. После этого хранилище пусто. */
    public synchronized List<String> takeOut() {
        List<String> taken = List.copyOf(things);
        things.clear();
        return taken;
    }

    /** Вернуть вещи на место. */
    public synchronized void putBack(List<String> returned) {
        things.addAll(returned);
    }

    /** Что в нём сейчас. */
    public synchronized List<String> inside() {
        return List.copyOf(things);
    }
}
