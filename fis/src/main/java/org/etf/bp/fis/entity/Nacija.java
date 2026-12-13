package org.etf.bp.fis.entity;

import java.io.Serializable;
import java.util.Objects;

public class Nacija implements Serializable{

    private int idNacija;
    private String kod;
    private String naziv;

    public Nacija(){

    }

    public Nacija(int idNacija, String kod, String naziv){
        this.idNacija = idNacija;
        this.kod = kod;
        this.naziv = naziv;
    }

    public int getIdNacija(){
        return idNacija;
    }

    public void setIdNacija(int idNacija){
        this.idNacija = idNacija;
    }

    public String getKod(){
        return kod;
    }

    public void setKod(String kod){
        this.kod = kod;
    }

    public String getNaziv(){
        return naziv;
    }

    public void setNaziv(String naziv){
        this.naziv = naziv;
    }

    @Override
    public int hashCode(){
        return Objects.hash(idNacija);
    }

    @Override
    public boolean equals(Object obj){
        if(obj == null || getClass() != obj.getClass())
            return false;

        Nacija nacija = (Nacija) obj;
        return nacija.idNacija == idNacija;
    }

    @Override
    public String toString(){
        return kod + " - " + naziv;
    }
}
