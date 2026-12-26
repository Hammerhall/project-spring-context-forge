package io.hammerhall.springcontext.core.air;

import java.util.List;
import java.util.function.Function;

/**
 * Ящик с деталями одной службы и листок с инструкцией: кто ей нужен и как её собрать.
 *
 * @param type  класс службы
 * @param needs кто ей нужен, по порядку
 * @param build как собрать: на входе — то, что она просила, в том же порядке, на выходе — новая служба. Собрать можно
 *              сколько угодно раз. Не собралась — ошибка
 */
public record Crate(Class<?> type, List<Need> needs, Function<List<Object>, Object> build) {

    public Crate {
        needs = List.copyOf(needs);
    }
}
