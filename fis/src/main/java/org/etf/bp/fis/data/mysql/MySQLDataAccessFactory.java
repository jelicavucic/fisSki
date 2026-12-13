package org.etf.bp.fis.data.mysql;

import org.etf.bp.fis.data.*;

public class MySQLDataAccessFactory extends DataAccessFactory {
    @Override
    public NacijaDataAccess getNacijaDataAccess() {
        return new MySQLNacijaDataAccess();
    }

    @Override
    public DisciplinaDataAccess getDisciplinaDataAccess() {
        return new MySQLDisciplinaDataAccess();
    }

    @Override
    public MjestoDataAccess getMjestoDataAccess() {
        return new MySQLMjestoDataAccess();
    }

    @Override
    public StazaDataAccess getStazaDataAccess() {
        return new MySQLStazaDataAccess();
    }

    @Override
    public SkijasDataAccess getSkijasDataAccess() {
        return new MySQLSkijasDataAccess();
    }

    @Override
    public TakmicenjeDataAccess getTakmicenjeDataAccess() {
        return new MySQLTakmicenjeDataAccess();
    }

    @Override
    public SezonaDataAccess getSezonaDataAccess() {
        return new MySQLSezonaDataAccess();
    }

    @Override
    public TrkaDataAccess getTrkaDataAccess() {
      return new MySQLTrkaDataAccess();
    }

    @Override
    public StartnaListaDataAccess getStartnaListaDataAccess() {
       return new MySQLStartnaListaDataAccess();
    }

    @Override
    public IzvjestajiDataAccess getIzvestajiDataAccess() {
        return new MySQLIzvjestajiDataAccess();
    }

    @Override
    public RezultatTrkeDataAccess getRezultatTrkeDataAccess() { return new MySQLRezultatTrkeDataAccess();}
}
