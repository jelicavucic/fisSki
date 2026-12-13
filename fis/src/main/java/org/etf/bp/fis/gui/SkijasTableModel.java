package org.etf.bp.fis.gui;

import org.etf.bp.fis.entity.Skijas;

import javax.swing.table.AbstractTableModel;
import java.util.List;

public class SkijasTableModel extends AbstractTableModel {
    private final String[] KOLONE = {"FIS kod", "Ime", "Prezime", "Datum rodjenja", "Pol", "Nacija", "Aktivan"};
    private List<Skijas> podaci;

    public SkijasTableModel(List<Skijas> podaci) {
        this.podaci = podaci;
    }

    public void setPodaci(List<Skijas> podaci) {
        this.podaci = podaci;
        fireTableDataChanged();
    }

    public Skijas getRed(int row) {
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
        Skijas s = podaci.get(row);
        switch (col) {
            case 0:
                return s.getFisCode();
            case 1:
                return s.getIme();
            case 2:
                return s.getPrezime();
            case 3:
                return s.getDatumRodjenja();
            case 4:
                return s.getPol();
            case 5:
                return s.getNacija() != null ? s.getNacija().toString() : "";
            case 6:
                return s.isAktivan() ? "Da" : "Ne";
            default:
                return null;
        }
    }
}
