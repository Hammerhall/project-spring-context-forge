package io.hammerhall.springcontext.core.auc;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.ObjectFactory;
import org.springframework.beans.factory.config.Scope;

/**
 * Кассовая смена: хранит вещи, которые живут, пока она идёт. Новая смена начинается с пустой полки, а с вещами прежней
 * прощаются.
 */
public final class ShiftScope implements Scope {

    private final Map<String, Object> things = new HashMap<>();
    private final List<Runnable> farewells = new ArrayList<>();
    private int number = 1;

    /** Смена кончилась, началась следующая. */
    public synchronized void next() {
        List<Runnable> goodbye = List.copyOf(farewells);
        farewells.clear();
        things.clear();
        number++;
        goodbye.forEach(Runnable::run);
    }

    @Override
    public synchronized Object get(String name, ObjectFactory<?> maker) {
        Object thing = things.get(name);
        if (thing == null) {
            thing = maker.getObject();
            things.put(name, thing);
        }
        return thing;
    }

    @Override
    public synchronized Object remove(String name) {
        return things.remove(name);
    }

    @Override
    public synchronized void registerDestructionCallback(String name, Runnable farewell) {
        farewells.add(farewell);
    }

    @Override
    public Object resolveContextualObject(String key) {
        return null;
    }

    /** Какая смена идёт: {@code смена 1}. */
    @Override
    public synchronized String getConversationId() {
        return "смена " + number;
    }
}
