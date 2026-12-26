package io.hammerhall.springcontext.core.sto;

import java.util.Map;
import java.util.Set;

/**
 * Как прошло утро.
 *
 * @param opened кто поднялся
 * @param broken кто не поднялся и из-за кого
 */
public record MorningReport(Set<String> opened, Map<String, Set<String>> broken) {

    public MorningReport {
        opened = Set.copyOf(opened);
        broken = Map.copyOf(broken);
    }
}
