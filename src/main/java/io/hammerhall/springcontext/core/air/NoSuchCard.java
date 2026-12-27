package io.hammerhall.springcontext.core.air;

/** На полке нет карточки с таким кодом. */
public class NoSuchCard extends RuntimeException {

    /**
     * @param shelf где искали
     * @param code  что искали
     */
    public NoSuchCard(String shelf, String code) {
        super(shelf + ": нет карточки " + code);
    }
}
