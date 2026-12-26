package io.hammerhall.springcontext.core.sto;

import java.util.List;

/**
 * План раскладки: какой полке что положено.
 *
 * @param places места в том порядке, в каком их занимают
 */
public record ShelfPlan(List<ShelfPlace> places) {

    public ShelfPlan {
        places = List.copyOf(places);
    }
}
