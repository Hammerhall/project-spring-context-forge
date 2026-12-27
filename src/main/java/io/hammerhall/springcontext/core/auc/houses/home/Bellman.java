package io.hammerhall.springcontext.core.auc.houses.home;

import io.hammerhall.springcontext.core.auc.houses.HouseStaff;
import org.springframework.stereotype.Component;

/** Звонарь своего дома. */
@Component
public class Bellman implements HouseStaff {

    @Override
    public String house() {
        return "Свой дом";
    }
}
