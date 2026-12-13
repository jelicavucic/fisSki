package org.etf.bp.fis.data;

import org.etf.bp.fis.entity.Disciplina;
import java.util.List;
public interface DisciplinaDataAccess {
    List<Disciplina> sveDiscipline();
    public boolean dodajDisciplinu(Disciplina disciplina);
    public boolean azurirajDisciplinu(Disciplina disciplina);
    public boolean obrisiDisciplinu(Disciplina disciplina);
}
