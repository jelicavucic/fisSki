package org.etf.bp.fis.data;

public abstract class DataAccessFactory {
    public abstract NacijaDataAccess getNacijaDataAccess();
    public abstract DisciplinaDataAccess getDisciplinaDataAccess();
    public abstract MjestoDataAccess getMjestoDataAccess();
    public abstract StazaDataAccess getStazaDataAccess();
    public abstract SkijasDataAccess getSkijasDataAccess();
    public abstract TakmicenjeDataAccess getTakmicenjeDataAccess();
    public abstract SezonaDataAccess getSezonaDataAccess();
    public abstract TrkaDataAccess getTrkaDataAccess();
    public abstract StartnaListaDataAccess getStartnaListaDataAccess();
    public abstract IzvjestajiDataAccess getIzvestajiDataAccess();
    public abstract RezultatTrkeDataAccess getRezultatTrkeDataAccess();
}
