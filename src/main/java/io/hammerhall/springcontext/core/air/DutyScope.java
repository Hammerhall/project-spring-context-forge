package io.hammerhall.springcontext.core.air;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.ObjectFactory;
import org.springframework.beans.factory.config.Scope;

/**
 * Дежурство: у вещей этой области один хозяин — смена, которая идёт сейчас.
 */
public final class DutyScope implements Scope {

    private Map<String, Object> things = new LinkedHashMap<>();
    private final List<Object> created = new ArrayList<>();

    @Override
    public synchronized Object get(String name, ObjectFactory<?> factory) {
        Object thing = things.get(name);
        if (thing == null) {
            thing = factory.getObject();
            things.put(name, thing);
            created.add(thing);
        }
        return thing;
    }

    /** Одна смена сдала дежурство, началась следующая. */
    public synchronized void next() {
        things = new LinkedHashMap<>();
    }

    /** Сколько вещей этого вида выдано за всё время. */
    public synchronized long created(Class<?> kind) {
        return created.stream().filter(kind::isInstance).count();
    }

    @Override
    public synchronized Object remove(String name) {
        return things.remove(name);
    }

    /** Вещи этой области ни с чем не прощаются: их просто сдают. */
    @Override
    public void registerDestructionCallback(String name, Runnable callback) {
    }
}
