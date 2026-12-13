package org.etf.bp.fis.data;

import org.etf.bp.fis.entity.Skijas;
import java.util.List;
public interface SkijasDataAccess {
    List<Skijas> sviSkijasi();
    List<Skijas> skijasi(String ime, String prezime);
    Skijas skijas(int fisCode);
    boolean dodajSkijasa(Skijas skijas);
    boolean azurirajSkijasa(Skijas skijas);
    boolean obrisiSkijasa(Skijas skijas);
}
