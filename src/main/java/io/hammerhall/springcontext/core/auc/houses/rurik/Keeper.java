package io.hammerhall.springcontext.core.auc.houses.rurik;

import io.hammerhall.springcontext.core.auc.houses.HouseStaff;
import org.springframework.stereotype.Component;

/** Хранитель дома Рюрика. */
@Component
public class Keeper implements HouseStaff {

    @Override
    public String house() {
        return "Дом Рюрика";
    }
}
