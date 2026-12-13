package org.etf.bp.fis.data;

import org.etf.bp.fis.entity.RezultatTrke;
import java.util.List;
public interface RezultatTrkeDataAccess {
    List<RezultatTrke> rezultatiZaTrku(int idTrka);
    public boolean dodajRezultat(RezultatTrke rezultat);
    public boolean azurirajRezultat(RezultatTrke rezultat);
    public boolean obrisiRezultat(RezultatTrke rezultat);
}
