package io.hammerhall.springcontext.core.auc.houses.rurik.winter;

import io.hammerhall.springcontext.core.auc.houses.HouseStaff;
import org.springframework.stereotype.Component;

/** Хранитель зимнего дома Рюрика. */
@Component
public class Keeper implements HouseStaff {

    @Override
    public String house() {
        return "Дом Рюрика";
    }
}
