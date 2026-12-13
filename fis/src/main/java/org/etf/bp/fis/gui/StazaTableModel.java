package org.etf.bp.fis.gui;

import org.etf.bp.fis.entity.Staza;

import javax.swing.table.AbstractTableModel;
import java.util.List;

public class StazaTableModel extends AbstractTableModel {
    private final String[] KOLONE = {"ID", "Naziv", "Mjesto", "Poč. visina", "Zav. visina", "Vis. razlika", "Dužina"};
    private List<Staza> podaci;

    public StazaTableModel(List<Staza> podaci) {
        this.podaci = podaci;
    }

    public void setPodaci(List<Staza> podaci) {
        this.podaci = podaci;
        fireTableDataChanged();
    }

    public Staza getRed(int row) {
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
        Staza s = podaci.get(row);
        switch (col) {
            case 0:
                return s.getIdStaza();
            case 1:
                return s.getNaziv();
            case 2:
                return s.getMjesto() != null ? s.getMjesto().getNaziv() : "";
            case 3:
                return s.getPocetnaVisina();
            case 4:
                return s.getZavrsnaVisina();
            case 5:
                return s.getVisinskaRazlika();
            case 6:
                return s.getDuzina();
            default:
                return null;
        }
    }
}
