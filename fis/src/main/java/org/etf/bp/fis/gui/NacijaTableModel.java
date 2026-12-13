package org.etf.bp.fis.gui;

import org.etf.bp.fis.entity.Nacija;

import javax.swing.table.AbstractTableModel;
import java.util.List;

public class NacijaTableModel extends AbstractTableModel {
    private final String[] KOLONE = {"ID", "Kod", "Naziv"};
    private List<Nacija> podaci;

    public NacijaTableModel(List<Nacija> podaci) {
        this.podaci = podaci;
    }

    public void setPodaci(List<Nacija> podaci) {
        this.podaci = podaci;
        fireTableDataChanged();
    }

    public Nacija getRed(int row) {
        return podaci.get(row);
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
        Nacija n = podaci.get(row);
        switch (col) {
            case 0:
                return n.getIdNacija();
            case 1:
                return n.getKod();
            case 2:
                return n.getNaziv();
            default:
                return null;
        }
    }
}
