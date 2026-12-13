package org.etf.bp.fis.entity;

import java.io.Serializable;
import java.util.Objects;

public class Disciplina {

    private int idDisciplina;
    private String naziv;
    private String oznaka;

    public Disciplina(){

    }

    public Disciplina(int idDisciplina, String naziv, String oznaka){
        this.idDisciplina = idDisciplina;
        this.naziv = naziv;
        this.oznaka = oznaka;
    }

    public int getIdDisciplina(){
        return idDisciplina;
    }

    public void setIdDisciplina(int idDisciplina){
        this.idDisciplina = idDisciplina;
    }

    public String getNaziv(){
        return naziv;
    }

    public void setNaziv(String naziv){
        this.naziv = naziv;
    }

    public String getOznaka(){
        return oznaka;
    }

    public void setOznaka(String oznaka){
        this.oznaka = oznaka;
    }

    @Override
    public int hashCode(){
        return Objects.hash(idDisciplina);
    }

    @Override
    public boolean equals(Object obj){
        if(obj == null) return false;
        if(getClass() != obj.getClass()) return false;

        Disciplina disciplina = (Disciplina) obj;
        return disciplina.idDisciplina == idDisciplina;
    }

    @Override
    public String toString(){
        return naziv + " - " + oznaka;
    }
}
