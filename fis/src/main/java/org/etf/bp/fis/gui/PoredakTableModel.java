package org.etf.bp.fis.gui;

import org.etf.bp.fis.entity.PoredakStavka;

import javax.swing.table.AbstractTableModel;
import java.util.List;

public class PoredakTableModel extends AbstractTableModel {
    private final String[] KOLONE = {"#", "Ime", "Prezime", "Nacija", "Ukupno bodova", "Broj trka"};
    private List<PoredakStavka> podaci;

    public PoredakTableModel(List<PoredakStavka> podaci) {
        this.podaci = podaci;
    }

    public void setPodaci(List<PoredakStavka> podaci) {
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
        PoredakStavka s = podaci.get(row);
        switch (col) {
            case 0:
                return s.getRedniBroj();
            case 1:
                return s.getIme();
            case 2:
                return s.getPrezime();
            case 3:
                return s.getNacija();
            case 4:
                return s.getUkupnoBodova();
            case 5:
                return s.getBrojTrka();
            default:
                return null;
        }
    }
}
