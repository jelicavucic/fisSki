package org.etf.bp.fis.entity;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

public class Skijas implements Serializable {

    private int fisCode;
    private String ime;
    private String prezime;
    private Date datumRodjenja;
    private String pol;
    private boolean aktivan;
    private Nacija nacija;

    public Skijas() {
    }

    public Skijas(int fisCode, String ime, String prezime, Date datumRodjenja, String pol, boolean aktivan, Nacija nacija) {
        this.fisCode = fisCode;
        this.ime = ime;
        this.prezime = prezime;
        this.datumRodjenja = datumRodjenja;
        this.pol = pol;
        this.aktivan = aktivan;
        this.nacija = nacija;
    }


    public int getFisCode() {
        return fisCode;
    }

    public void setFisCode(int fisCode) {
        this.fisCode = fisCode;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    public Date getDatumRodjenja() {
        return datumRodjenja;
    }
    public void setDatumRodjenja(Date datumRodjenja) {
        this.datumRodjenja = datumRodjenja;
    }

    public String getPol() {
        return pol;
    }

    public void setPol(String pol) {
        this.pol = pol;
    }

    public boolean isAktivan() {
        return aktivan;
    }

    public void setAktivan(boolean aktivan) {
        this.aktivan = aktivan;
    }

    public Nacija getNacija() {
        return nacija;
    }

    public void setNacija(Nacija nacija) {
        this.nacija = nacija;
    }

    @Override
    public int hashCode() {
        return Objects.hash(fisCode);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Skijas other = (Skijas) obj;
        return fisCode == other.fisCode;
    }

    @Override
    public String toString() {
        return fisCode + " - " + ime + " " + prezime;
    }
}