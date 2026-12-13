package org.etf.bp.fis.entity;

import java.io.Serializable;
import java.util.Objects;
import java.util.Date;

public class Takmicenje implements Serializable{

    private int idTakmicenje;
    private String naziv;
    private Date datumPocetka;
    private Date datumZavrsetka;
    private Mjesto mjesto;
    private Sezona sezona;

    public Takmicenje(){}

    public Takmicenje(int idTakmicenje, String naziv, Date datumPocetka, Date datumZavrsetka, Mjesto mjesto, Sezona sezona){
        this.idTakmicenje = idTakmicenje;
        this.naziv = naziv;
        this.datumPocetka = datumPocetka;
        this.datumZavrsetka = datumZavrsetka;
        this.mjesto = mjesto;
        this.sezona = sezona;
    }

    public int getIdTakmicenje(){ return idTakmicenje; }
    public void setIdTakmicenje(int idTakmicenje) { this.idTakmicenje = idTakmicenje; }

    public Date getDatumPocetka(){ return datumPocetka; }
    public void setDatumPocetka(Date datumPocetka){ this.datumPocetka = datumPocetka; }

    public Date getDatumZavrsetka(){ return datumZavrsetka; }
    public void setDatumZavrsetka(Date datumZavrsetka){ this.datumZavrsetka = datumZavrsetka; }

    public Mjesto getMjesto(){ return mjesto; }
    public void setMjesto(Mjesto mjesto){ this.mjesto = mjesto; }

    public Sezona getSezona(){ return sezona; }
    public void setSezona(Sezona sezona){ this.sezona = sezona; }

    public String getNaziv(){ return naziv; }
    public void setNaziv(String naziv){ this.naziv = naziv; }

    @Override
    public int hashCode(){ return Objects.hash(idTakmicenje); }

    @Override
    public boolean equals(Object obj){
        if(obj == null) return false;
        if(getClass() != obj.getClass()) return false;
        Takmicenje t = (Takmicenje) obj;
        return t.idTakmicenje == idTakmicenje;
    }

    @Override
    public String toString(){ return naziv; }
}