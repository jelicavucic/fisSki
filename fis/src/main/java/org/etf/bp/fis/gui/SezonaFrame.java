package org.etf.bp.fis.gui;

import org.etf.bp.fis.data.mysql.MySQLDataAccessFactory;
import org.etf.bp.fis.entity.Sezona;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class SezonaFrame extends JInternalFrame {
    private JTable tabela;
    private SezonaTableModel tableModel;
    private JTextField txtPretraga;
    private JButton btnDodati, btnIzmijeniti, btnObrisati, btnPretraga, btnPrikazatiSve;
    private MySQLDataAccessFactory daf = new MySQLDataAccessFactory();

    public SezonaFrame() {
        super("Sezone", true, true, true, true);
        initialize();
        ucitajPodatke();
        setSize(600, 380); setVisible(true);
    }

    private void initialize() {
        setLayout(new BorderLayout(5, 5));
        JPanel panelPretraga = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelPretraga.setBorder(BorderFactory.createTitledBorder("Pretraga"));
        panelPretraga.add(new JLabel("Naziv sezone:"));
        txtPretraga = new JTextField(15); panelPretraga.add(txtPretraga);
        btnPretraga = new JButton("Pretraziti"); panelPretraga.add(btnPretraga);
        btnPrikazatiSve = new JButton("Prikazati sve"); panelPretraga.add(btnPrikazatiSve);
        add(panelPretraga, BorderLayout.NORTH);

        tableModel = new SezonaTableModel(List.of());
        tabela = new JTable(tableModel);
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabela.getColumnModel().getColumn(0).setMaxWidth(40);
        add(new JScrollPane(tabela), BorderLayout.CENTER);

        JPanel panelDugmad = new JPanel(new FlowLayout(FlowLayout.LEFT));
        btnDodati = new JButton("Dodati novu sezonu");
        btnIzmijeniti = new JButton("Izmijeniti odabranu sezonu");
        btnObrisati = new JButton("Obrisati odabranu sezonu");
        panelDugmad.add(btnDodati); panelDugmad.add(btnIzmijeniti); panelDugmad.add(btnObrisati);
        add(panelDugmad, BorderLayout.SOUTH);

        btnPretraga.addActionListener(e -> ucitajPodatke());
        txtPretraga.addActionListener(e -> ucitajPodatke());
        btnPrikazatiSve.addActionListener(e -> { txtPretraga.setText(""); ucitajPodatke(); });
        btnDodati.addActionListener(e -> dodati());
        btnIzmijeniti.addActionListener(e -> izmijeniti());
        btnObrisati.addActionListener(e -> obrisati());
    }

    private void ucitajPodatke() { tableModel.setPodaci(daf.getSezonaDataAccess().sveSezone()); }

    private void dodati() {
        SezonaDialog d = new SezonaDialog((Frame) SwingUtilities.getWindowAncestor(this), null);
        d.setVisible(true);
        if (d.isSacuvano()) {
            if (daf.getSezonaDataAccess().dodajSezonu(d.getSezona())) { ucitajPodatke(); JOptionPane.showMessageDialog(this, "Sezona uspjesno dodana!", "Poruka", JOptionPane.INFORMATION_MESSAGE); }
            else JOptionPane.showMessageDialog(this, "Greska pri dodavanju!", "Poruka", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void izmijeniti() {
        int red = tabela.getSelectedRow();
        if (red < 0) { JOptionPane.showMessageDialog(this, "Sezona nije odabrana!", "Poruka", JOptionPane.WARNING_MESSAGE); return; }
        SezonaDialog d = new SezonaDialog((Frame) SwingUtilities.getWindowAncestor(this), tableModel.getRed(red));
        d.setVisible(true);
        if (d.isSacuvano()) {
            if (daf.getSezonaDataAccess().azurirajSezonu(d.getSezona())) { ucitajPodatke(); JOptionPane.showMessageDialog(this, "Sezona uspjesno izmijenjena!", "Poruka", JOptionPane.INFORMATION_MESSAGE); }
            else JOptionPane.showMessageDialog(this, "Greska pri izmjeni!", "Poruka", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void obrisati() {
        int red = tabela.getSelectedRow();
        if (red < 0) { JOptionPane.showMessageDialog(this, "Sezona nije odabrana!", "Poruka", JOptionPane.WARNING_MESSAGE); return; }
        if (JOptionPane.showConfirmDialog(this, "Da li ste sigurni?", "Potvrda", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            if (daf.getSezonaDataAccess().obrisiSezonu(tableModel.getRed(red))) { ucitajPodatke(); JOptionPane.showMessageDialog(this, "Sezona uspjesno obrisana!", "Poruka", JOptionPane.INFORMATION_MESSAGE); }
            else JOptionPane.showMessageDialog(this, "Greska pri brisanju! Sezona mozda ima trke.", "Poruka", JOptionPane.ERROR_MESSAGE);
        }
    }
}
