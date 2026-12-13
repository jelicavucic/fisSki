package org.etf.bp.fis.data;

import org.etf.bp.fis.entity.StartnaLista;
import java.util.List;

public interface StartnaListaDataAccess {
    List<StartnaLista> startnaListaZaTrku(int idTrka);
    public boolean dodajNaStartnuListu(StartnaLista stavka);
    public boolean obrisiSaStartneListe(StartnaLista stavka);
}