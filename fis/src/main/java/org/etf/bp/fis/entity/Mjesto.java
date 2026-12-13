package org.etf.bp.fis.entity;

import java.io.Serializable;
import java.util.Objects;

public class Mjesto implements Serializable {

    private int idMjesto;
    private String naziv;
    private String drzava;

    public Mjesto(){

    }

    public Mjesto(int idMjesto, String naziv, String drzava){
        this.idMjesto = idMjesto;
        this.naziv = naziv;
        this.drzava = drzava;
    }

    public int getIdMjesto(){
        return idMjesto;
    }

    public void setIdMjesto(int idMjesto){
        this.idMjesto = idMjesto;
    }

    public String getNaziv(){
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public String getDrzava() {
        return drzava;
    }

    public void setDrzava(String drzava) {
        this.drzava = drzava;
    }

    @Override
    public int hashCode(){
        return Objects.hash(idMjesto);
    }

    @Override
    public boolean equals(Object obj){
        if(obj == null) return false;
        if(getClass() != obj.getClass())
            return false;

        Mjesto mjesto = (Mjesto) obj;
        return mjesto.idMjesto == idMjesto;
    }

    @Override
    public String toString(){
        return naziv;
    }
}