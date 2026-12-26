package io.hammerhall.springcontext.core.auc;

/**
 * Телефон справки о розыске: у неё узнают, не ищут ли вещь, которую принесли на торги.
 */
public interface LostArtLine {

    /**
     * Спросить о вещи.
     *
     * @param thing что принесли: {@code ваза с драконом}
     * @return ищут её или нет
     * @throws VagueNoteException  справка ответила, но по такому описанию не ищет
     * @throws SilentLineException полминуты гудков, и никто не подошёл
     */
    SearchAnswer ask(String thing);
}
