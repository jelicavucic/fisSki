package org.etf.bp.fis.data;

import org.etf.bp.fis.entity.PoredakStavka;
import org.etf.bp.fis.entity.NacijaPoredakStavka;
import java.util.List;
public interface IzvjestajiDataAccess {

    List<PoredakStavka> poredakPoSezoni(int idSezona, String pol);
    List<NacijaPoredakStavka> poredakNacijaPoSezoni(int idSezona);
    List<PoredakStavka> poredakPoDisciplini(int idDisciplina, int idSezona, String pol);
}
