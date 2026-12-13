package org.etf.bp.fis.data;

import org.etf.bp.fis.entity.Trka;
import java.util.List;
public interface TrkaDataAccess {
    List<Trka> sveTrke();
    List<Trka> trkeZaTakmicenje(int idTakmicenje);
    boolean dodajTrku(Trka trka);
    boolean azurirajTrku(Trka trka);
    boolean obrisiTrku(Trka trka);
}
