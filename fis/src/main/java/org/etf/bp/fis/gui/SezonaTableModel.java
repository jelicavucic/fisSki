package org.etf.bp.fis.gui;

import org.etf.bp.fis.entity.Sezona;
import javax.swing.table.AbstractTableModel;
import java.util.List;
import java.text.SimpleDateFormat;

public class SezonaTableModel extends AbstractTableModel {
    private final String[] KOLONE = {"ID", "Naziv", "Godina", "Datum pocetka", "Datum zavrsetka"};
    private List<Sezona> podaci;
    private final SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy");

    public SezonaTableModel(List<Sezona> podaci) { this.podaci = podaci; }
    public void setPodaci(List<Sezona> podaci) { this.podaci = podaci; fireTableDataChanged(); }
    public Sezona getRed(int row) { return podaci.get(row); }

    @Override public int getRowCount() { return podaci.size(); }
    @Override public int getColumnCount() { return KOLONE.length; }
    @Override public String getColumnName(int col) { return KOLONE[col]; }

    @Override
    public Object getValueAt(int row, int col) {
        Sezona s = podaci.get(row);
        switch (col) {
            case 0: return s.getIdSezona();
            case 1: return s.getNaziv();
            case 2: return s.getGodina() == 0 ? "" : s.getGodina();
            case 3: return s.getDatumPocetka() != null ? sdf.format(s.getDatumPocetka()) : "";
            case 4: return s.getDatumZavrsetka() != null ? sdf.format(s.getDatumZavrsetka()) : "";
            default: return null;
        }
    }
}