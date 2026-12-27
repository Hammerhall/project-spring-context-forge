package io.hammerhall.springcontext.core.auc.houses.home;

import io.hammerhall.springcontext.core.auc.houses.HouseStaff;
import org.springframework.stereotype.Component;

/** Хранитель своего дома. */
@Component
public class Keeper implements HouseStaff {

    @Override
    public String house() {
        return "Свой дом";
    }
}
