package org.etf.bp.fis.entity;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

public class Sezona implements Serializable {

    private int idSezona;
    private String naziv;
    private Date datumPocetka;
    private Date datumZavrsetka;
    private int godina;

    public Sezona(){}

    public Sezona(int idSezona, String naziv){
        this.idSezona = idSezona;
        this.naziv = naziv;
    }

    public Sezona(int idSezona, String naziv, int godina, Date datumPocetka, Date datumZavrsetka){
        this.idSezona = idSezona;
        this.naziv = naziv;
        this.godina = godina;
        this.datumPocetka = datumPocetka;
        this.datumZavrsetka = datumZavrsetka;
    }

    public int getIdSezona(){ return idSezona; }
    public void setIdSezona(int idSezona){ this.idSezona = idSezona; }

    public String getNaziv(){ return naziv; }
    public void setNaziv(String naziv){ this.naziv = naziv; }

    public Date getDatumPocetka() { return datumPocetka; }
    public void setDatumPocetka(Date datumPocetka) { this.datumPocetka = datumPocetka; }

    public Date getDatumZavrsetka() { return datumZavrsetka; }
    public void setDatumZavrsetka(Date datumZavrsetka) { this.datumZavrsetka = datumZavrsetka; }

    public int getGodina() { return godina; }
    public void setGodina(int godina) { this.godina = godina; }

    @Override
    public int hashCode(){ return Objects.hash(idSezona); }

    @Override
    public boolean equals(Object obj){
        if(obj == null) return false;
        if(getClass() != obj.getClass()) return false;
        Sezona sezona = (Sezona) obj;
        return sezona.idSezona == idSezona;
    }

    @Override
    public String toString(){ return naziv; }
}