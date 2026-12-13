package org.etf.bp.fis.data;

import org.etf.bp.fis.entity.Takmicenje;
import java.util.List;
public interface TakmicenjeDataAccess {
    List<Takmicenje> svaTakmicenja();
    boolean dodajTakmicenje(Takmicenje takmicenje);
    boolean azurirajTakmicenje(Takmicenje takmicenje);
    boolean obrisiTakmicenje(Takmicenje takmicenje);
}
