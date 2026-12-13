package org.etf.bp.fis.gui;

import org.etf.bp.fis.data.mysql.MySQLDataAccessFactory;
import org.etf.bp.fis.entity.*;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class TakmicenjeFrame extends JInternalFrame {
    private JTable tabela;
    private TakmicenjeTableModel tableModel;
    private JTextField txtPretraga;
    private JButton btnDodati, btnIzmijeniti, btnObrisati, btnPretraga, btnPrikazatiSve;
    private MySQLDataAccessFactory daf = new MySQLDataAccessFactory();

    public TakmicenjeFrame() {
        super("Takmicenja", true, true, true, true);
        initialize();
        ucitajPodatke();
        setSize(650, 420);
        setVisible(true);
    }

    private void initialize() {
        setLayout(new BorderLayout(5, 5));
        JPanel panelPretraga = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelPretraga.setBorder(BorderFactory.createTitledBorder("Pretraga"));
        panelPretraga.add(new JLabel("Naziv takmicenja:"));
        txtPretraga = new JTextField(20);
        panelPretraga.add(txtPretraga);
        btnPretraga = new JButton("Pretraziti");
        panelPretraga.add(btnPretraga);
        btnPrikazatiSve = new JButton("Prikazati sve");
        panelPretraga.add(btnPrikazatiSve);
        add(panelPretraga, BorderLayout.NORTH);

        tableModel = new TakmicenjeTableModel(List.of());
        tabela = new JTable(tableModel);
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(tabela), BorderLayout.CENTER);

        JPanel panelDugmad = new JPanel(new FlowLayout(FlowLayout.LEFT));
        btnDodati = new JButton("Dodati novo");
        btnIzmijeniti = new JButton("Izmijeniti odabrano");
        btnObrisati = new JButton("Obrisati odabrano");
        panelDugmad.add(btnDodati);
        panelDugmad.add(btnIzmijeniti);
        panelDugmad.add(btnObrisati);
        add(panelDugmad, BorderLayout.SOUTH);

        btnPretraga.addActionListener(e -> ucitajPodatke());
        txtPretraga.addActionListener(e -> ucitajPodatke());
        btnPrikazatiSve.addActionListener(e -> {
            txtPretraga.setText("");
            ucitajPodatke();
        });
        btnDodati.addActionListener(e -> dodati());
        btnIzmijeniti.addActionListener(e -> izmijeniti());
        btnObrisati.addActionListener(e -> obrisati());
    }

    private void ucitajPodatke() {
        tableModel.setPodaci(daf.getTakmicenjeDataAccess().svaTakmicenja());
    }

    private void dodati() {
        TakmicenjeDialog dialog = new TakmicenjeDialog((Frame) SwingUtilities.getWindowAncestor(this), null);
        dialog.setVisible(true);
        if (dialog.isSacuvano()) {
            boolean ok = daf.getTakmicenjeDataAccess().dodajTakmicenje(dialog.getTakmicenje());
            if (ok) {
                ucitajPodatke();
                JOptionPane.showMessageDialog(this, "Takmicenje je uspjesno dodano!", "Poruka", JOptionPane.INFORMATION_MESSAGE);
            } else
                JOptionPane.showMessageDialog(this, "Takmicenje nije uspjesno dodano!", "Poruka", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void izmijeniti() {
        int red = tabela.getSelectedRow();
        if (red < 0) {
            JOptionPane.showMessageDialog(this, "Takmicenje nije odabrano!", "Poruka", JOptionPane.WARNING_MESSAGE);
            return;
        }
        TakmicenjeDialog dialog = new TakmicenjeDialog((Frame) SwingUtilities.getWindowAncestor(this), tableModel.getRed(red));
        dialog.setVisible(true);
        if (dialog.isSacuvano()) {
            boolean ok = daf.getTakmicenjeDataAccess().azurirajTakmicenje(dialog.getTakmicenje());
            if (ok) {
                ucitajPodatke();
                JOptionPane.showMessageDialog(this, "Takmicenje je uspjesno izmijenjeno!", "Poruka", JOptionPane.INFORMATION_MESSAGE);
            } else
                JOptionPane.showMessageDialog(this, "Takmicenje nije uspjesno izmijenjeno!", "Poruka", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void obrisati() {
        int red = tabela.getSelectedRow();
        if (red < 0) {
            JOptionPane.showMessageDialog(this, "Takmicenje nije odabrano!", "Poruka", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (JOptionPane.showConfirmDialog(this, "Da li ste sigurni da zelite obrisati odabrani?", "Potvrda", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            boolean ok = daf.getTakmicenjeDataAccess().obrisiTakmicenje(tableModel.getRed(red));
            if (ok) {
                ucitajPodatke();
                JOptionPane.showMessageDialog(this, "Takmicenje je uspjesno obrisano!", "Poruka", JOptionPane.INFORMATION_MESSAGE);
            } else
                JOptionPane.showMessageDialog(this, "Takmicenje nije uspjesno obrisano!", "Poruka", JOptionPane.ERROR_MESSAGE);
        }
    }
}
