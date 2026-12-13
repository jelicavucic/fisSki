package org.etf.bp.fis.data;

import org.etf.bp.fis.entity.Staza;
import java.util.List;
public interface StazaDataAccess {
    List<Staza> sveStaze();
    List<Staza> stazaZaMjesto(int idMjesto);
    Staza staza(int idStaza);
    public boolean dodajStazu(Staza staza);
    public boolean azurirajStazu(Staza staza);
    public boolean obrisiStazu(Staza staza);
}
