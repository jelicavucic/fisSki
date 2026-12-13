package org.etf.bp.fis.gui;

import org.etf.bp.fis.data.mysql.MySQLDataAccessFactory;
import org.etf.bp.fis.entity.*;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class TrkaFrame extends JInternalFrame {

    private JTable tabelaTrke;
    private TrkaTableModel modelTrke;
    private JTable tabelaStartna;
    private StartnaListaTableModel modelStartna;
    private JButton btnDodajTrku, btnIzmijeniTrku, btnObrisiTrku;
    private JButton btnDodajNaListu, btnObrisiSaListe;
    private JLabel lblStartna;
    private MySQLDataAccessFactory daf = new MySQLDataAccessFactory();

    public TrkaFrame() {
        super("Trke i startne liste", true, true, true, true);
        initialize();
        ucitajTrke();
        setSize(800, 550);
        setVisible(true);
    }

    private void initialize() {
        setLayout(new BorderLayout(5, 5));

        JPanel panelGore = new JPanel(new BorderLayout(5, 5));
        panelGore.setBorder(BorderFactory.createTitledBorder("Trke"));

        modelTrke = new TrkaTableModel(List.of());
        tabelaTrke = new JTable(modelTrke);
        tabelaTrke.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabelaTrke.getColumnModel().getColumn(0).setMaxWidth(40);
        panelGore.add(new JScrollPane(tabelaTrke), BorderLayout.CENTER);

        JPanel btnTrke = new JPanel(new FlowLayout(FlowLayout.LEFT));
        btnDodajTrku = new JButton("Dodati novu trku");
        btnIzmijeniTrku = new JButton("Izmijeniti odabranu trku");
        btnObrisiTrku = new JButton("Obrisati odabranu trku");
        btnTrke.add(btnDodajTrku); btnTrke.add(btnIzmijeniTrku); btnTrke.add(btnObrisiTrku);
        panelGore.add(btnTrke, BorderLayout.SOUTH);

        JPanel panelDole = new JPanel(new BorderLayout(5, 5));
        lblStartna = new JLabel("Startna lista — odaberite trku");
        lblStartna.setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 0));
        panelDole.setBorder(BorderFactory.createTitledBorder("Startna lista"));

        modelStartna = new StartnaListaTableModel(List.of());
        tabelaStartna = new JTable(modelStartna);
        tabelaStartna.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        panelDole.add(new JScrollPane(tabelaStartna), BorderLayout.CENTER);

        JPanel btnStartna = new JPanel(new FlowLayout(FlowLayout.LEFT));
        btnDodajNaListu = new JButton("Dodati skijasa na startnu listu");
        btnObrisiSaListe = new JButton("Ukloniti odabranog");
        btnDodajNaListu.setEnabled(false);
        btnObrisiSaListe.setEnabled(false);
        btnStartna.add(lblStartna); btnStartna.add(btnDodajNaListu); btnStartna.add(btnObrisiSaListe);
        panelDole.add(btnStartna, BorderLayout.SOUTH);

        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, panelGore, panelDole);
        split.setDividerLocation(260);
        split.setResizeWeight(0.5);
        add(split, BorderLayout.CENTER);

        btnDodajTrku.addActionListener(e -> dodajTrku());
        btnIzmijeniTrku.addActionListener(e -> izmijeniTrku());
        btnObrisiTrku.addActionListener(e -> obrisiTrku());
        btnDodajNaListu.addActionListener(e -> dodajNaStartnuListu());
        btnObrisiSaListe.addActionListener(e -> obrisiSaStartneListe());

        tabelaTrke.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) ucitajStartnuListu();
        });
    }

    private void ucitajTrke() {
        modelTrke.setPodaci(daf.getTrkaDataAccess().sveTrke());
    }

    private void ucitajStartnuListu() {
        int red = tabelaTrke.getSelectedRow();
        if (red < 0) {
            modelStartna.setPodaci(List.of());
            btnDodajNaListu.setEnabled(false);
            btnObrisiSaListe.setEnabled(false);
            lblStartna.setText("Startna lista — odaberite trku");
            return;
        }
        Trka t = modelTrke.getRed(red);
        lblStartna.setText("Startna lista za: " + t.toString() + "  |");
        List<StartnaLista> lista = daf.getStartnaListaDataAccess().startnaListaZaTrku(t.getIdTrka());
        modelStartna.setPodaci(lista);
        btnDodajNaListu.setEnabled(true);
        btnObrisiSaListe.setEnabled(true);
    }

    private void dodajTrku() {
        TrkaDialog dialog = new TrkaDialog((Frame) SwingUtilities.getWindowAncestor(this), null);
        dialog.setVisible(true);
        if (dialog.isSacuvano()) {
            boolean ok = daf.getTrkaDataAccess().dodajTrku(dialog.getTrka());
            if (ok) { ucitajTrke(); JOptionPane.showMessageDialog(this, "Trka je uspjesno dodana!", "Poruka", JOptionPane.INFORMATION_MESSAGE); }
            else JOptionPane.showMessageDialog(this, "Trka nije uspjesno dodana!", "Poruka", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void izmijeniTrku() {
        int red = tabelaTrke.getSelectedRow();
        if (red < 0) { JOptionPane.showMessageDialog(this, "Trka nije odabrana!", "Poruka", JOptionPane.WARNING_MESSAGE); return; }
        TrkaDialog dialog = new TrkaDialog((Frame) SwingUtilities.getWindowAncestor(this), modelTrke.getRed(red));
        dialog.setVisible(true);
        if (dialog.isSacuvano()) {
            boolean ok = daf.getTrkaDataAccess().azurirajTrku(dialog.getTrka());
            if (ok) { ucitajTrke(); JOptionPane.showMessageDialog(this, "Trka je uspjesno izmijenjena!", "Poruka", JOptionPane.INFORMATION_MESSAGE); }
            else JOptionPane.showMessageDialog(this, "Trka nije uspjesno izmijenjena!", "Poruka", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void obrisiTrku() {
        int red = tabelaTrke.getSelectedRow();
        if (red < 0) { JOptionPane.showMessageDialog(this, "Trka nije odabrana!", "Poruka", JOptionPane.WARNING_MESSAGE); return; }
        if (JOptionPane.showConfirmDialog(this, "Da li ste sigurni da zelite obrisati odabranu trku?",
                "Potvrda", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            boolean ok = daf.getTrkaDataAccess().obrisiTrku(modelTrke.getRed(red));
            if (ok) { ucitajTrke(); modelStartna.setPodaci(List.of()); JOptionPane.showMessageDialog(this, "Trka je uspjesno obrisana!", "Poruka", JOptionPane.INFORMATION_MESSAGE); }
            else JOptionPane.showMessageDialog(this, "Trka nije uspjesno obrisana! Provjerite da li trka ima startnu listu ili rezultate.", "Poruka", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void dodajNaStartnuListu() {
        int red = tabelaTrke.getSelectedRow();
        if (red < 0) return;
        Trka trka = modelTrke.getRed(red);

        JPanel panel = new JPanel(new GridLayout(2, 2, 8, 8));
        JComboBox<Skijas> cmbSkijas = new JComboBox<>();
        daf.getSkijasDataAccess().sviSkijasi().forEach(cmbSkijas::addItem);
        JTextField txtBroj = new JTextField();
        panel.add(new JLabel("Skijas:")); panel.add(cmbSkijas);
        panel.add(new JLabel("Startni broj:")); panel.add(txtBroj);

        int result = JOptionPane.showConfirmDialog(this, panel, "Dodati na startnu listu", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            if (cmbSkijas.getSelectedItem() == null || txtBroj.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Popunite sva polja!", "Poruka", JOptionPane.WARNING_MESSAGE);
                return;
            }
            try {
                Skijas sk = (Skijas) cmbSkijas.getSelectedItem();
                int broj = Integer.parseInt(txtBroj.getText().trim());
                StartnaLista sl = new StartnaLista(trka, sk, broj);
                boolean ok = daf.getStartnaListaDataAccess().dodajNaStartnuListu(sl);
                if (ok) { ucitajStartnuListu(); JOptionPane.showMessageDialog(this, "Skijas dodan na startnu listu!", "Poruka", JOptionPane.INFORMATION_MESSAGE); }
                else JOptionPane.showMessageDialog(this, "Greska pri dodavanju!", "Poruka", JOptionPane.ERROR_MESSAGE);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Startni broj mora biti cijeli broj!", "Poruka", JOptionPane.WARNING_MESSAGE);
            }
        }
    }

    private void obrisiSaStartneListe() {
        int red = tabelaStartna.getSelectedRow();
        if (red < 0) { JOptionPane.showMessageDialog(this, "Stavka nije odabrana!", "Poruka", JOptionPane.WARNING_MESSAGE); return; }
        StartnaLista sl = modelStartna.getRed(red);
        if (JOptionPane.showConfirmDialog(this, "Da li ste sigurni da zelite ukloniti skijasa sa startne liste?",
                "Potvrda", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            boolean ok = daf.getStartnaListaDataAccess().obrisiSaStartneListe(sl);
            if (ok) { ucitajStartnuListu(); }
            else JOptionPane.showMessageDialog(this, "Greska pri brisanju!", "Poruka", JOptionPane.ERROR_MESSAGE);
        }
    }
}
