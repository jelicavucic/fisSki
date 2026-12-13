package org.etf.bp.fis.entity;

import java.io.Serializable;
/*
Jedan red u poretku koji vraca procedura
 */
public class PoredakStavka implements Serializable{
    private int redniBroj;
    private String ime;
    private String prezime;
    private String nacija;
    private int ukupnoBodova;
    private int brojTrka;

    public PoredakStavka(){}

    public PoredakStavka(int redniBroj, String ime, String prezime, String nacija, int ukupnoBodova, int brojTrka){
        this.redniBroj = redniBroj;
        this.ime = ime;
        this.prezime = prezime;
        this.nacija = nacija;
        this.ukupnoBodova = ukupnoBodova;
        this.brojTrka = brojTrka;
    }

    public int getRedniBroj(){
        return redniBroj;
    }

    public void setRedniBroj(int redniBroj){
        this.redniBroj = redniBroj;
    }

    public String getIme(){
        return ime;
    }

    public void setIme(String ime){
        this.ime = ime;
    }

    public String getPrezime(){
        return prezime;
    }

    public void setPrezime(String prezime){
        this.prezime = prezime;
    }

    public String getNacija(){
        return nacija;
    }

    public void setNacija(String nacija){
        this.nacija = nacija;
    }

    public int getUkupnoBodova(){
        return ukupnoBodova;
    }

    public void setUkupnoBodova(int ukupnoBodova){
        this.ukupnoBodova = ukupnoBodova;
    }

    public int getBrojTrka(){
        return brojTrka;
    }

    public void setBrojTrka(int brojTrka){
        this.brojTrka = brojTrka;
    }
}
