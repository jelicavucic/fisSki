package org.etf.bp.fis.entity;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

public class Trka implements Serializable {
    private int idTrka;
    private Takmicenje takmicenje;
    private Disciplina disciplina;
    private Staza staza;
    private Date datumTrke;

    public Trka() {}

    public Trka(int idTrka, Takmicenje takmicenje, Disciplina disciplina, Staza staza, Date datumTrke) {
        this.idTrka = idTrka;
        this.takmicenje = takmicenje;
        this.disciplina = disciplina;
        this.staza = staza;
        this.datumTrke = datumTrke;
    }

    public int getIdTrka() {
        return idTrka;
    }

    public void setIdTrka(int idTrka) {
        this.idTrka = idTrka;
    }

    public Takmicenje getTakmicenje() {
        return takmicenje;
    }

    public void setTakmicenje(Takmicenje takmicenje) {
        this.takmicenje = takmicenje;
    }

    public Disciplina getDisciplina() {
        return disciplina;
    }

    public void setDisciplina(Disciplina disciplina) {
        this.disciplina = disciplina;
    }

    public Staza getStaza() {
        return staza;
    }

    public void setStaza(Staza staza) {
        this.staza = staza;
    }

    public Date getDatumTrke() {
        return datumTrke;
    }

    public void setDatumTrke(Date datumOdrzavanja) {
        this.datumTrke = datumOdrzavanja;
    }

    @Override
    public int hashCode() { return Objects.hash(idTrka); }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Trka other = (Trka) obj;
        return idTrka == other.idTrka;
    }

    @Override
    public String toString() {
        return (takmicenje != null ? takmicenje.getNaziv() : "") + " - " +
                (disciplina != null ? disciplina.getOznaka() : "");
    }
}