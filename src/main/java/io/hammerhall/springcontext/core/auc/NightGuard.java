package io.hammerhall.springcontext.core.auc;

import java.util.ArrayList;
import java.util.List;

/**
 * Ночной сторож: за чем его попросили присмотреть, за тем и смотрит.
 */
public class NightGuard {

    private final List<String> posts = new ArrayList<>();

    /** Присмотреть ещё и за этим. */
    public synchronized void watch(String post) {
        posts.add(post);
    }

    /** За чем сторож смотрит сейчас — по порядку. */
    public synchronized List<String> posts() {
        return List.copyOf(posts);
    }
}
