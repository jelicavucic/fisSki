package org.etf.bp.fis.gui;

import org.etf.bp.fis.entity.RezultatTrke;

import javax.swing.table.AbstractTableModel;
import java.util.List;

public class RezultatTrkeTableModel extends AbstractTableModel {

    private final String[] KOLONE = {"Plasman", "FIS Kod", "Ime", "Prezime", "Nacija", "Vrijeme (s)", "Bodovi", "Status"};
    private List<RezultatTrke> podaci;

    public RezultatTrkeTableModel(List<RezultatTrke> podaci) {
        this.podaci = podaci;
    }

    public void setPodaci(List<RezultatTrke> podaci) {
        this.podaci = podaci;
        fireTableDataChanged();
    }

    public RezultatTrke getRed(int row) {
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
        RezultatTrke r = podaci.get(row);
        switch (col) {
            case 0:
                return r.getPlasman() > 0 ? r.getPlasman() : "—";
            case 1:
                return r.getSkijas() != null ? r.getSkijas().getFisCode() : "";
            case 2:
                return r.getSkijas() != null ? r.getSkijas().getIme() : "";
            case 3:
                return r.getSkijas() != null ? r.getSkijas().getPrezime() : "";
            case 4:
                return r.getSkijas() != null && r.getSkijas().getNacija() != null
                        ? r.getSkijas().getNacija().getKod() : "";
            case 5:
                return r.getUkupnoVrijeme() != null ? r.getUkupnoVrijeme() : "—";
            case 6:
                return r.getBodovi();
            case 7:
                return r.getStatus();
            default:
                return null;
        }
    }
}