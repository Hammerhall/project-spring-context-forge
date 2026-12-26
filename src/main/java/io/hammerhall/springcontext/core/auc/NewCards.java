package io.hammerhall.springcontext.core.auc;

import tools.jackson.databind.json.JsonMapper;

/**
 * Приём новых карточек: их присылают продавцы.
 */
public class NewCards {

    private final JsonMapper mapper;

    /** Приём, который читает карточки этим разборщиком. */
    public NewCards(JsonMapper mapper) {
        this.mapper = mapper;
    }

    /** Принять карточку. Написана не так — ошибка, карточку вернут продавцу. */
    public LotCard accept(String json) {
        return mapper.readValue(json, LotCard.class);
    }
}
