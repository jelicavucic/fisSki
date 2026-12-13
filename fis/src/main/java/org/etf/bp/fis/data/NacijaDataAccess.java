package org.etf.bp.fis.data;

import org.etf.bp.fis.entity.Nacija;
import java.util.List;
public interface NacijaDataAccess {
    List<Nacija> sveNacije();
    boolean dodajNaciju(Nacija nacija);
    boolean azurirajNaciju(Nacija nacija);
    boolean obrisiNaciju(Nacija nacija);
}
