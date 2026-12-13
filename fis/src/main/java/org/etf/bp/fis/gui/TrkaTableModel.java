package org.etf.bp.fis.gui;

import org.etf.bp.fis.entity.Trka;

import javax.swing.table.AbstractTableModel;
import java.util.List;

public class TrkaTableModel extends AbstractTableModel {
    private final String[] KOLONE = {"ID", "Takmicenje", "Disciplina", "Staza", "Sezona", "Datum"};
    private List<Trka> podaci;

    public TrkaTableModel(List<Trka> podaci) {
        this.podaci = podaci;
    }

    public void setPodaci(List<Trka> podaci) {
        this.podaci = podaci;
        fireTableDataChanged();
    }

    public Trka getRed(int row) {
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
        Trka t = podaci.get(row);
        switch (col) {
            case 0:
                return t.getIdTrka();
            case 1:
                return t.getTakmicenje() != null ? t.getTakmicenje().getNaziv() : "";
            case 2:
                return t.getDisciplina() != null ? t.getDisciplina().toString() : "";
            case 3:
                return t.getStaza() != null ? t.getStaza().getNaziv() : "";
            case 4:
                return (t.getTakmicenje() != null && t.getTakmicenje().getSezona() != null) ? t.getTakmicenje().getSezona().getNaziv() : "";
            case 5:
                return t.getDatumTrke();
            default:
                return null;
        }
    }
}