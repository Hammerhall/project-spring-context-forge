package io.hammerhall.springcontext.core.auc.houses.golitsyn.winter;

import io.hammerhall.springcontext.core.auc.houses.HouseStaff;
import org.springframework.stereotype.Component;

/** Хранитель зимнего дома Голицына. */
@Component
public class Keeper implements HouseStaff {

    @Override
    public String house() {
        return "Дом Голицына";
    }
}
