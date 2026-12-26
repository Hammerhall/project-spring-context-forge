package io.hammerhall.springcontext.core.auc;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Шкаф хранилища. В одном шкафу — вещи одного рода.
 *
 * @param <T> что в нём хранят
 */
public class Cabinet<T> {

    private final String place;
    private final List<T> things = new ArrayList<>();

    /** Пустой шкаф на этом месте: «подвал». */
    public Cabinet(String place) {
        this.place = Objects.requireNonNull(place, "place");
    }

    /** Где он стоит. */
    public String place() {
        return place;
    }

    /** Поставить в него вещь. */
    public void put(T thing) {
        things.add(Objects.requireNonNull(thing, "thing"));
    }

    /** Что в нём стоит, по порядку. */
    public List<T> things() {
        return List.copyOf(things);
    }
}
