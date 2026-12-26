package io.hammerhall.springcontext.core.auc;

import tools.jackson.databind.json.JsonMapper;

/**
 * Архив карточек: читает те, что написаны много лет назад.
 */
public class ArchiveCards {

    private final JsonMapper mapper;

    /** Архив, который читает карточки этим разборщиком. */
    public ArchiveCards(JsonMapper mapper) {
        this.mapper = mapper;
    }

    /** Прочитать карточку из архива. */
    public LotCard read(String json) {
        return mapper.readValue(json, LotCard.class);
    }
}
