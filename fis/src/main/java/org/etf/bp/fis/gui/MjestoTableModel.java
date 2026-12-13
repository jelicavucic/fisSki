package org.etf.bp.fis.gui;

import org.etf.bp.fis.entity.Mjesto;
import javax.swing.table.AbstractTableModel;
import java.util.List;

public class MjestoTableModel extends AbstractTableModel {
    private final String[] KOLONE = {"ID", "Naziv", "Država"};
    private List<Mjesto> podaci;

    public MjestoTableModel(List<Mjesto> podaci) {
        this.podaci = podaci;
    }

    public void setPodaci(List<Mjesto> podaci) {
        this.podaci = podaci;
        fireTableDataChanged();
    }

    public Mjesto getRed(int row) {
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
        Mjesto m = podaci.get(row);
        switch (col) {
            case 0:
                return m.getIdMjesto();
            case 1:
                return m.getNaziv();
            case 2:
                return m.getDrzava();
            default:
                return null;
        }
    }
}