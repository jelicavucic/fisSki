package org.etf.bp.fis.gui;

import org.etf.bp.fis.entity.Disciplina;

import javax.swing.table.AbstractTableModel;
import java.util.List;

public class DisciplinaTableModel extends AbstractTableModel {
    private final String[] KOLONE = {"ID", "Naziv", "Oznaka"};
    private List<Disciplina> podaci;

    public DisciplinaTableModel(List<Disciplina> podaci) {
        this.podaci = podaci;
    }

    public void setPodaci(List<Disciplina> podaci) {
        this.podaci = podaci;
        fireTableDataChanged();
    }

    public Disciplina getRed(int row) {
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
        Disciplina d = podaci.get(row);
        switch (col) {
            case 0:
                return d.getIdDisciplina();
            case 1:
                return d.getNaziv();
            case 2:
                return d.getOznaka();
            default:
                return null;
        }
    }
}
