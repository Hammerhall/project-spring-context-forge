package io.hammerhall.springcontext.core.sto;

import java.util.Set;

/** Книга у вахтёра: в неё от руки пишут то, что меняется чаще, чем файлы. */
public interface WatchBook {

    /** Имена всех записей. */
    Set<String> names();

    /** Что записано под этим именем; {@code null} — такой записи нет. */
    String entry(String name);
}
