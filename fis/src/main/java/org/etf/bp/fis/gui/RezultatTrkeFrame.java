package org.etf.bp.fis.gui;

import org.etf.bp.fis.data.mysql.MySQLDataAccessFactory;
import org.etf.bp.fis.entity.*;
import javax.swing.*;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.util.List;

public class RezultatTrkeFrame extends JInternalFrame {

    private JTable tabelaTrke;
    private TrkaTableModel modelTrke;
    private JTable tabelaRezultati;
    private RezultatTrkeTableModel modelRezultati;
    private JButton btnDodajRezultat, btnIzmijeniRezultat, btnObrisiRezultat;
    private JLabel lblRezultati;
    private MySQLDataAccessFactory daf = new MySQLDataAccessFactory();

    public RezultatTrkeFrame() {
        super("Rezultati trka", true, true, true, true);
        initialize();
        ucitajTrke();
        setSize(800, 550);
        setVisible(true);
    }

    private void initialize() {
        setLayout(new BorderLayout(5, 5));

        JPanel panelGore = new JPanel(new BorderLayout(5, 5));
        panelGore.setBorder(BorderFactory.createTitledBorder("Odaberite trku"));
        modelTrke = new TrkaTableModel(List.of());
        tabelaTrke = new JTable(modelTrke);
        tabelaTrke.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabelaTrke.getColumnModel().getColumn(0).setMaxWidth(40);
        panelGore.add(new JScrollPane(tabelaTrke), BorderLayout.CENTER);

        JPanel panelDole = new JPanel(new BorderLayout(5, 5));
        panelDole.setBorder(BorderFactory.createTitledBorder("Rezultati"));
        lblRezultati = new JLabel("  Odaberite trku gore");
        modelRezultati = new RezultatTrkeTableModel(List.of());
        tabelaRezultati = new JTable(modelRezultati);
        tabelaRezultati.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        panelDole.add(new JScrollPane(tabelaRezultati), BorderLayout.CENTER);

        JPanel panelFilter = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelFilter.add(new JLabel("Vrijeme od (HH:MM:SS):"));
        JTextField txtOd = new JTextField(8);
        panelFilter.add(txtOd);
        panelFilter.add(new JLabel("do:"));
        JTextField txtDo = new JTextField(8);
        panelFilter.add(txtDo);
        JButton btnFilter = new JButton("Filtriraj");
        panelFilter.add(btnFilter);
        panelDole.add(panelFilter, BorderLayout.NORTH);

        TableRowSorter<RezultatTrkeTableModel> sorter = new TableRowSorter<>(modelRezultati);
        tabelaRezultati.setRowSorter(sorter);

        btnFilter.addActionListener(e -> {
            String odStr = txtOd.getText().trim();
            String doStr = txtDo.getText().trim();

            if (odStr.isEmpty() && doStr.isEmpty()) {
                sorter.setRowFilter(null);
            } else {
                sorter.setRowFilter(new RowFilter<RezultatTrkeTableModel, Integer>() {
                    @Override
                    public boolean include(Entry<? extends RezultatTrkeTableModel, ? extends Integer> entry) {
                        Object obj = entry.getValue(5);
                        if (!(obj instanceof java.sql.Time)) return false;

                        java.sql.Time vrijemeTrke = (java.sql.Time) obj;
                        boolean upada = true;

                        try {
                            if (!odStr.isEmpty()) {
                                java.sql.Time vrijemeOd = java.sql.Time.valueOf(odStr);
                                if (vrijemeTrke.before(vrijemeOd)) upada = false;
                            }
                            if (!doStr.isEmpty()) {
                                java.sql.Time vrijemeDo = java.sql.Time.valueOf(doStr);
                                if (vrijemeTrke.after(vrijemeDo)) upada = false;
                            }
                        } catch (Exception ex) {
                            return false;
                        }
                        return upada;
                    }
                });
            }
        });

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        btnDodajRezultat = new JButton("Dodati rezultat");
        btnIzmijeniRezultat = new JButton("Izmijeniti odabrani");
        btnObrisiRezultat = new JButton("Obrisati odabrani");
        btnDodajRezultat.setEnabled(false);
        btnIzmijeniRezultat.setEnabled(false);
        btnObrisiRezultat.setEnabled(false);
        btnPanel.add(lblRezultati);
        btnPanel.add(btnDodajRezultat);
        btnPanel.add(btnIzmijeniRezultat);
        btnPanel.add(btnObrisiRezultat);
        panelDole.add(btnPanel, BorderLayout.SOUTH);

        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, panelGore, panelDole);
        split.setDividerLocation(220);
        add(split, BorderLayout.CENTER);

        tabelaTrke.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) ucitajRezultate();
        });
        btnDodajRezultat.addActionListener(e -> dodajRezultat());
        btnIzmijeniRezultat.addActionListener(e -> izmijeniRezultat());
        btnObrisiRezultat.addActionListener(e -> obrisiRezultat());
    }

    private void ucitajTrke() {
        modelTrke.setPodaci(daf.getTrkaDataAccess().sveTrke());
    }

    private void ucitajRezultate() {
        int red = tabelaTrke.getSelectedRow();
        if (red < 0) {
            modelRezultati.setPodaci(List.of());
            btnDodajRezultat.setEnabled(false);
            btnIzmijeniRezultat.setEnabled(false);
            btnObrisiRezultat.setEnabled(false);
            lblRezultati.setText("  Odaberite trku gore");
            return;
        }
        Trka t = modelTrke.getRed(red);
        lblRezultati.setText("  Rezultati za: " + t.toString() + "  |");
        modelRezultati.setPodaci(daf.getRezultatTrkeDataAccess().rezultatiZaTrku(t.getIdTrka()));
        btnDodajRezultat.setEnabled(true);
        btnIzmijeniRezultat.setEnabled(true);
        btnObrisiRezultat.setEnabled(true);
    }

    private void dodajRezultat() {
        int red = tabelaTrke.getSelectedRow();
        if (red < 0) return;
        Trka t = modelTrke.getRed(red);
        RezultatTrkeDialog dialog = new RezultatTrkeDialog((Frame) SwingUtilities.getWindowAncestor(this), t, null);
        dialog.setVisible(true);
        if (dialog.isSacuvano()) {
            if (daf.getRezultatTrkeDataAccess().dodajRezultat(dialog.getRezultat())) {
                ucitajRezultate();
                JOptionPane.showMessageDialog(this, "Rezultat uspjesno dodan!", "Poruka", JOptionPane.INFORMATION_MESSAGE);
            } else JOptionPane.showMessageDialog(this, "Greska pri dodavanju!", "Poruka", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void izmijeniRezultat() {
        int red = tabelaRezultati.getSelectedRow();
        if (red < 0) { JOptionPane.showMessageDialog(this, "Rezultat nije odabran!", "Poruka", JOptionPane.WARNING_MESSAGE); return; }
        Trka t = modelTrke.getRed(tabelaTrke.getSelectedRow());
        RezultatTrkeDialog dialog = new RezultatTrkeDialog((Frame) SwingUtilities.getWindowAncestor(this), t, modelRezultati.getRed(red));
        dialog.setVisible(true);
        if (dialog.isSacuvano()) {
            if (daf.getRezultatTrkeDataAccess().azurirajRezultat(dialog.getRezultat())) {
                ucitajRezultate();
                JOptionPane.showMessageDialog(this, "Rezultat uspjesno izmijenjen!", "Poruka", JOptionPane.INFORMATION_MESSAGE);
            } else JOptionPane.showMessageDialog(this, "Greska pri izmjeni!", "Poruka", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void obrisiRezultat() {
        int red = tabelaRezultati.getSelectedRow();
        if (red < 0) { JOptionPane.showMessageDialog(this, "Rezultat nije odabran!", "Poruka", JOptionPane.WARNING_MESSAGE); return; }
        if (JOptionPane.showConfirmDialog(this, "Da li ste sigurni?", "Potvrda", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            if (daf.getRezultatTrkeDataAccess().obrisiRezultat(modelRezultati.getRed(red))) {
                ucitajRezultate();
                JOptionPane.showMessageDialog(this, "Rezultat uspjesno obrisan!", "Poruka", JOptionPane.INFORMATION_MESSAGE);
            } else JOptionPane.showMessageDialog(this, "Greska pri brisanju!", "Poruka", JOptionPane.ERROR_MESSAGE);
        }
    }
}