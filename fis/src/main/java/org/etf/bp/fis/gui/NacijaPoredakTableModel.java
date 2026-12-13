package org.etf.bp.fis.gui;

import org.etf.bp.fis.entity.NacijaPoredakStavka;

import javax.swing.table.AbstractTableModel;
import java.util.List;

public class NacijaPoredakTableModel extends AbstractTableModel {
    private final String[] KOLONE = {"#", "Kod", "Nacija", "Ukupno bodova", "Broj skijasа"};
    private List<NacijaPoredakStavka> podaci;

    public NacijaPoredakTableModel(List<NacijaPoredakStavka> podaci) {
        this.podaci = podaci;
    }

    public void setPodaci(List<NacijaPoredakStavka> podaci) {
        this.podaci = podaci;
        fireTableDataChanged();
    }

    @Override
    public int getRowCount() {
        return podaci.size();
    }

    @Override
    public int getColumnCount() {
        return KOLONE.length;
    }

    @Override
    public String getColumnName(int col) {
        return KOLONE[col];
    }

    @Override
    public Object getValueAt(int row, int col) {
        NacijaPoredakStavka s = podaci.get(row);
        switch (col) {
            case 0:
                return s.getRedniBroj();
            case 1:
                return s.getKod();
            case 2:
                return s.getNacija();
            case 3:
                return s.getUkupnoBodova();
            case 4:
                return s.getBrojSkijasa();
            default:
                return null;
        }
    }
}
