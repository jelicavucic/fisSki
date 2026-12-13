package org.etf.bp.fis.gui;

import org.etf.bp.fis.entity.StartnaLista;

import javax.swing.table.AbstractTableModel;
import java.util.List;

public class StartnaListaTableModel extends AbstractTableModel {
    private final String[] KOLONE = {"Start br.", "FIS kod", "Ime", "Prezime", "Pol", "Nacija"};
    private List<StartnaLista> podaci;

    public StartnaListaTableModel(List<StartnaLista> podaci) {
        this.podaci = podaci;
    }

    public void setPodaci(List<StartnaLista> podaci) {
        this.podaci = podaci;
        fireTableDataChanged();
    }

    public StartnaLista getRed(int row) {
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
        StartnaLista sl = podaci.get(row);
        switch (col) {
            case 0:
                return sl.getStartniBroj();
            case 1:
                return sl.getSkijas() != null ? sl.getSkijas().getFisCode() : "";
            case 2:
                return sl.getSkijas() != null ? sl.getSkijas().getIme() : "";
            case 3:
                return sl.getSkijas() != null ? sl.getSkijas().getPrezime() : "";
            case 4:
                return sl.getSkijas() != null ? sl.getSkijas().getPol() : "";
            case 5:
                return sl.getSkijas() != null && sl.getSkijas().getNacija() != null
                        ? sl.getSkijas().getNacija().getKod() : "";
            default:
                return null;
        }
    }
}
