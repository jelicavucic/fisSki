package org.etf.bp.fis.data;

import org.etf.bp.fis.entity.Mjesto;
import java.util.List;
public interface MjestoDataAccess {
    List<Mjesto> svaMjesta();
    public boolean dodajMjesto(Mjesto mjesto);
    public boolean azurirajMjesto(Mjesto mjesto);
    public boolean obrisiMjesto(Mjesto mjesto);
}
