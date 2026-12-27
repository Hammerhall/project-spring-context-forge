package io.hammerhall.springcontext.core.auc.houses.rurik;

import io.hammerhall.springcontext.core.auc.houses.HouseStaff;
import org.springframework.stereotype.Component;

/** Казначей дома Рюрика. */
@Component
public class Treasurer implements HouseStaff {

    @Override
    public String house() {
        return "Дом Рюрика";
    }
}
