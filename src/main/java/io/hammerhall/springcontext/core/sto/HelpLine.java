package io.hammerhall.springcontext.core.sto;

import java.util.Objects;

/** Справочная магазина. Пока ничего не поменяли, телефоны в ней — общие для всей сети. */
public final class HelpLine {

    private String main = "88001000";
    private String backup = "88002000";
    private String night = "88003000";

    /** Назначить основной телефон; он есть всегда. */
    public void setMain(String phone) {
        this.main = Objects.requireNonNull(phone, "Справочной без основного телефона не бывает");
    }

    /** Назначить запасной телефон; {@code null} — снять. */
    public void setBackup(String phone) {
        this.backup = phone;
    }

    /** Назначить ночной телефон; {@code null} — снять. */
    public void setNight(String phone) {
        this.night = phone;
    }

    /** Табличка: {@code основной 88001000 · запасной нет · ночной 88003000}. */
    public String sign() {
        return "основной " + main + " · запасной " + (backup == null ? "нет" : backup) + " · ночной " + (night == null ? "нет" : night);
    }
}
