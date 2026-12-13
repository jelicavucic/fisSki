package org.etf.bp.fis.gui;

import org.etf.bp.fis.entity.Takmicenje;
import javax.swing.table.AbstractTableModel;
import java.util.List;
import java.text.SimpleDateFormat;

public class TakmicenjeTableModel extends AbstractTableModel {
    private final String[] KOLONE = {"ID", "Naziv", "Mjesto", "Sezona", "Datum pocetka", "Datum zavrsetka"};
    private List<Takmicenje> podaci;
    private final SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy");

    public TakmicenjeTableModel(List<Takmicenje> podaci) {
        this.podaci = podaci;
    }

    public void setPodaci(List<Takmicenje> podaci) {
        this.podaci = podaci;
        fireTableDataChanged();
    }

    public Takmicenje getRed(int row) { return podaci.get(row); }

    @Override
    public int getRowCount() { return podaci.size(); }

    @Override
    public int getColumnCount() { return KOLONE.length; }

    @Override
    public String getColumnName(int col) { return KOLONE[col]; }

    @Override
    public Object getValueAt(int row, int col) {
        Takmicenje t = podaci.get(row);
        switch (col) {
            case 0: return t.getIdTakmicenje();
            case 1: return t.getNaziv();
            case 2: return t.getMjesto() != null ? t.getMjesto().getNaziv() : "";
            case 3: return t.getSezona() != null ? t.getSezona().getNaziv() : "";
            case 4: return t.getDatumPocetka() != null ? sdf.format(t.getDatumPocetka()) : "";
            case 5: return t.getDatumZavrsetka() != null ? sdf.format(t.getDatumZavrsetka()) : "";
            default: return null;
        }
    }
}