package io.hammerhall.springcontext.core.auc.houses.golitsyn;

import io.hammerhall.springcontext.core.auc.houses.HouseStaff;
import org.springframework.stereotype.Component;

/** Хранитель дома Голицына. */
@Component
public class Keeper implements HouseStaff {

    @Override
    public String house() {
        return "Дом Голицына";
    }
}
