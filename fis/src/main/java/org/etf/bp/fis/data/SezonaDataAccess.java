package org.etf.bp.fis.data;

import org.etf.bp.fis.entity.Sezona;
import java.util.List;
public interface SezonaDataAccess {
    List<Sezona> sveSezone();
    public boolean dodajSezonu(Sezona sezona);
    public boolean azurirajSezonu(Sezona sezona);
    public boolean obrisiSezonu(Sezona sezona);
}
