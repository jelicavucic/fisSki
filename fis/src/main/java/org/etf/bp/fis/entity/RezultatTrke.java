package org.etf.bp.fis.entity;

import java.io.Serializable;
import java.util.Objects;
import java.sql.Time;

public class RezultatTrke implements Serializable {
    private Trka trka;
    private Skijas skijas;
    private Time ukupnoVrijeme;
    private int plasman;
    private int bodovi;
    private String status;

    public RezultatTrke() {
    }

    public RezultatTrke(Trka trka, Skijas skijas, Time ukupnoVrijeme, int plasman, int bodovi, String status) {
        this.trka = trka;
        this.skijas = skijas;
        this.ukupnoVrijeme = ukupnoVrijeme;
        this.plasman = plasman;
        this.bodovi = bodovi;
        this.status = status;
    }


    public Trka getTrka() {
        return trka;
    }

    public void setTrka(Trka trka) {
        this.trka = trka;
    }

    public Skijas getSkijas() {
        return skijas;
    }

    public void setSkijas(Skijas skijas) {
        this.skijas = skijas;
    }

    public Time getUkupnoVrijeme() {
        return ukupnoVrijeme;
    }

    public void setUkupnoVrijeme(Time ukupnoVrijeme) {
        this.ukupnoVrijeme = ukupnoVrijeme;
    }

    public int getPlasman() {
        return plasman;
    }

    public void setPlasman(int plasman) {
        this.plasman = plasman;
    }

    public int getBodovi() {
        return bodovi;
    }

    public void setBodovi(int bodovi) {
        this.bodovi = bodovi;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public int hashCode() {
        // Primarni ključ je kombinacija trke i skijaša
        return Objects.hash(trka, skijas);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        RezultatTrke other = (RezultatTrke) obj;
        return Objects.equals(trka, other.trka) && Objects.equals(skijas, other.skijas);
    }

    @Override
    public String toString() {
        return (plasman > 0 ? plasman + ". mjesto: " : "") + (skijas != null ? skijas.getPrezime() : "Nepoznat skijaš");
    }
}