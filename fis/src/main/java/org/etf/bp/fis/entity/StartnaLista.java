package org.etf.bp.fis.entity;

import java.util.Objects;

public class StartnaLista {
    private Trka trka;
    private Skijas skijas;
    private int startniBroj;

    public StartnaLista() {
    }

    public StartnaLista(Trka trka, Skijas skijas, int startniBroj) {
        this.trka = trka;
        this.skijas = skijas;
        this.startniBroj = startniBroj;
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

    public int getStartniBroj() {
        return startniBroj;
    }

    public void setStartniBroj(int startniBroj) {
        this.startniBroj = startniBroj;
    }

    @Override
    public int hashCode() {
        return Objects.hash(trka, skijas);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        StartnaLista other = (StartnaLista) obj;
        return Objects.equals(trka, other.trka) && Objects.equals(skijas, other.skijas);
    }

    @Override
    public String toString() {
        return "Broj " + startniBroj + " - " + (skijas != null ? skijas.getPrezime() : "");
    }
}