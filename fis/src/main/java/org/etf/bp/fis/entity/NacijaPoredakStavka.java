package org.etf.bp.fis.entity;

import java.io.Serializable;
public class NacijaPoredakStavka implements  Serializable{
    private int redniBroj;
    private String kod;
    private String nacija;
    private int ukupnoBodova;
    private int brojSkijasa;

    public NacijaPoredakStavka(){}

    public NacijaPoredakStavka(int redniBroj, String kod, String nacija, int ukupnoBodova, int brojSkijasa){
        this.redniBroj = redniBroj;
        this.kod = kod;
        this.nacija = nacija;
        this.ukupnoBodova = ukupnoBodova;
        this.brojSkijasa = brojSkijasa;
    }

    public int getRedniBroj() {
        return redniBroj;
    }

    public void setRedniBroj(int redniBroj) {
        this.redniBroj = redniBroj;
    }

    public String getKod() {
        return kod;
    }

    public void setKod(String kod) {
        this.kod = kod;
    }

    public String getNacija() {
        return nacija;
    }

    public void setNacija(String nacija) {
        this.nacija = nacija;
    }

    public int getUkupnoBodova() {
        return ukupnoBodova;
    }

    public void setUkupnoBodova(int ukupnoBodova) {
        this.ukupnoBodova = ukupnoBodova;
    }

    public int getBrojSkijasa() {
        return brojSkijasa;
    }

    public void setBrojSkijasa(int brojSkijasa) {
        this.brojSkijasa = brojSkijasa;
    }
}
