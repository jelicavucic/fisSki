package org.etf.bp.fis.entity;


import java.io.Serializable;
import java.util.Objects;

public class Staza {

    private int idStaza;
    private String naziv;
    private Mjesto mjesto;
    private double pocetnaVisina;
    private double zavrsnaVisina;
    private double visinskaRazlika;
    private double duzina;

    public Staza(){}

    public Staza(int idStaza, String naziv, Mjesto mjesto, double pocetnaVisina, double zavrsnaVisina, double duzina){
        this.idStaza = idStaza;
        this.naziv = naziv;
        this.mjesto = mjesto;
        this.pocetnaVisina = pocetnaVisina;
        this.zavrsnaVisina = zavrsnaVisina;
        this.visinskaRazlika = pocetnaVisina - zavrsnaVisina;
        this.duzina = duzina;
    }

    public int getIdStaza(){
        return idStaza;
    }

    public void setIdStaza(int idStaza){
        this.idStaza = idStaza;
    }

    public String getNaziv(){
        return naziv;
    }

    public void setNaziv(String naziv){
        this.naziv = naziv;
    }

    public Mjesto getMjesto(){
        return mjesto;
    }

    public void setMjesto(Mjesto mjesto){
        this.mjesto = mjesto;
    }

    public double getPocetnaVisina(){
        return pocetnaVisina;
    }

    public void setPocetnaVisina(double pocetnaVisina){
        this.pocetnaVisina = pocetnaVisina;
    }

    public double getZavrsnaVisina(){
        return zavrsnaVisina;
    }

    public void setZavrsnaVisina(double zavrsnaVisina){
        this.zavrsnaVisina = zavrsnaVisina;
    }

    public double getVisinskaRazlika(){
        return visinskaRazlika;
    }

    public void setVisinskaRazlika(double visinskaRazlika){
        this.visinskaRazlika = visinskaRazlika;
    }

    public double getDuzina(){
        return duzina;
    }

    public void setDuzina(double duzina){
        this.duzina = duzina;
    }

    @Override
    public int hashCode(){
        return Objects.hash(idStaza);
    }

    @Override
    public boolean equals(Object obj){
        if(obj == null) return false;
        if(getClass() != obj.getClass()) return false;
        Staza staza = (Staza) obj;
        return staza.idStaza == idStaza;
    }

    @Override
    public String toString(){
        return naziv + " (" + (mjesto != null ? mjesto.getNaziv() : "Nema mjesta") + ")";
    }
}
