package io.hammerhall.springcontext.core.auc;

/**
 * Мастер, который собирает молоток. Пока молоток не собран, всё в нём можно поменять.
 */
public class GavelMaker {

    private String wood;
    private int loudness;
    private String engraved;

    /** Мастер начинает с такого молотка. */
    public GavelMaker(String wood, int loudness, String engraved) {
        this.wood = wood;
        this.loudness = loudness;
        this.engraved = engraved;
    }

    /** Взять другое дерево. */
    public void wood(String wood) {
        this.wood = wood;
    }

    /** Какая сейчас громкость. */
    public int loudness() {
        return loudness;
    }

    /** Сделать громкость такой. */
    public void loudness(int loudness) {
        this.loudness = loudness;
    }

    /** Вырезать на ручке другое. */
    public void engraved(String engraved) {
        this.engraved = engraved;
    }

    /** Собрать молоток. */
    public Gavel make() {
        return new Gavel(wood, loudness, engraved);
    }
}
