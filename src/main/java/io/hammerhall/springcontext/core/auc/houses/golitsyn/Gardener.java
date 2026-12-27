package io.hammerhall.springcontext.core.auc.houses.golitsyn;

import io.hammerhall.springcontext.core.auc.houses.HouseStaff;
import org.springframework.stereotype.Component;

/** Садовник дома Голицына. */
@Component
public class Gardener implements HouseStaff {

    @Override
    public String house() {
        return "Дом Голицына";
    }
}
