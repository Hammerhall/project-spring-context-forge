package io.hammerhall.springcontext.core.auc;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.PostConstruct;

/**
 * Витрина: утром вещи выносят из хранилища, вечером уносят обратно. Написана пять лет назад, и на ней держатся витрины всех
 * домов сети.
 */
public abstract class Display implements AutoCloseable {

    private final Strongroom strongroom;
    private final List<String> shelves = new ArrayList<>();

    /** Пустая витрина; вещи для неё лежат в этом хранилище. */
    protected Display(Strongroom strongroom) {
        this.strongroom = strongroom;
    }

    /** Утро: вынести вещи. */
    @PostConstruct
    public void morning() {
        shelves.addAll(strongroom.takeOut());
    }

    /** Что видит гость, по порядку. */
    public List<String> things() {
        return List.copyOf(shelves);
    }

    /** Вечер: унести вещи обратно. */
    public void evening() {
        strongroom.putBack(shelves);
        shelves.clear();
    }

    /** День кончился. */
    @Override
    public void close() {
        evening();
    }
}
