package org.etf.bp.fis.gui;

import org.etf.bp.fis.data.mysql.MySQLDataAccessFactory;
import org.etf.bp.fis.entity.*;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class RezultatTrkeDialog extends JDialog {
    private JComboBox<Skijas> cmbSkijas;
    private JComboBox<String> cmbStatus;
    private JTextField txtVrijeme, txtPlasman, txtBodovi;
    private RezultatTrke rezultat;
    private final Trka trka;
    private boolean sacuvano = false;
    private final boolean izmjena;
    private final MySQLDataAccessFactory daf = new MySQLDataAccessFactory();

    public RezultatTrkeDialog(Frame owner, Trka trka, RezultatTrke rezultat) {
        super(owner, rezultat == null ? "Dodati rezultat" : "Izmijeniti rezultat", true);
        this.trka = trka;
        this.rezultat = rezultat == null ? new RezultatTrke() : rezultat;
        this.izmjena = rezultat != null;
        initialize();
        ucitajSkijase();
        if (izmjena) popuniPolja();
    }

    private void initialize() {
        setLayout(new BorderLayout(10, 10));
        setSize(380, 290);
        setLocationRelativeTo(getOwner());
        setResizable(false);

        JPanel p = new JPanel(new GridLayout(5, 2, 8, 8));
        p.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        p.add(new JLabel("Skijas:"));
        cmbSkijas = new JComboBox<>();
        p.add(cmbSkijas);

        p.add(new JLabel("Status:"));
        cmbStatus = new JComboBox<>(new String[]{"KLASIFIKOVAN", "DNF", "DSQ", "DNS"});
        cmbStatus.addActionListener(e -> osveziPolja());
        p.add(cmbStatus);

        p.add(new JLabel("Vrijeme (HH:MM:SS):"));
        txtVrijeme = new JTextField();
        p.add(txtVrijeme);

        p.add(new JLabel("Plasman:"));
        txtPlasman = new JTextField();
        p.add(txtPlasman);

        p.add(new JLabel("Bodovi:"));
        txtBodovi = new JTextField();
        p.add(txtBodovi);

        add(p, BorderLayout.CENTER);

        JPanel south = new JPanel();
        JButton btnSacuvaj = new JButton("Sacuvaj");
        btnSacuvaj.addActionListener(e -> sacuvaj());
        south.add(btnSacuvaj);
        JButton btnOdustani = new JButton("Odustani");
        btnOdustani.addActionListener(e -> dispose());
        south.add(btnOdustani);
        add(south, BorderLayout.SOUTH);
    }

    private void osveziPolja() {
        boolean klasifikovan = "KLASIFIKOVAN".equals(cmbStatus.getSelectedItem());
        txtVrijeme.setEnabled(klasifikovan);
        txtPlasman.setEnabled(klasifikovan);
        txtBodovi.setEnabled(klasifikovan);
        if (!klasifikovan) {
            txtVrijeme.setText("");
            txtPlasman.setText("");
            txtBodovi.setText("");
        }
    }

    private void ucitajSkijase() {
        List<Skijas> skijasi = daf.getSkijasDataAccess().sviSkijasi();
        for (Skijas s : skijasi) cmbSkijas.addItem(s);
    }

    private void popuniPolja() {
        for (int i = 0; i < cmbSkijas.getItemCount(); i++) {
            if (cmbSkijas.getItemAt(i).getFisCode() == rezultat.getSkijas().getFisCode()) {
                cmbSkijas.setSelectedIndex(i);
                break;
            }
        }
        cmbSkijas.setEnabled(false);

        if (rezultat.getStatus() != null) {
            cmbStatus.setSelectedItem(rezultat.getStatus());
        }

        if ("KLASIFIKOVAN".equals(rezultat.getStatus())) {
            txtVrijeme.setText(String.valueOf(rezultat.getUkupnoVrijeme()));
            txtPlasman.setText(String.valueOf(rezultat.getPlasman()));
            txtBodovi.setText(String.valueOf(rezultat.getBodovi()));
        }
        osveziPolja();
    }

    private void sacuvaj() {
        if (cmbSkijas.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Skijas nije odabran!", "Poruka", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            rezultat.setTrka(trka);
            if (!izmjena) rezultat.setSkijas((Skijas) cmbSkijas.getSelectedItem());

            String odabraniStatus = (String) cmbStatus.getSelectedItem();
            rezultat.setStatus(odabraniStatus);

            if (!"KLASIFIKOVAN".equals(odabraniStatus)) {
                rezultat.setUkupnoVrijeme(null);
                rezultat.setPlasman(0);
                rezultat.setBodovi(0);
            } else {
                String vrijemeStr = txtVrijeme.getText().trim();
                rezultat.setUkupnoVrijeme(vrijemeStr.isEmpty() ? null : java.sql.Time.valueOf(vrijemeStr));
                rezultat.setPlasman(txtPlasman.getText().trim().isEmpty() ? 0 : Integer.parseInt(txtPlasman.getText().trim()));
                rezultat.setBodovi(txtBodovi.getText().trim().isEmpty() ? 0 : Integer.parseInt(txtBodovi.getText().trim()));
            }
            sacuvano = true;
            dispose();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Vrijeme, plasman i bodovi moraju biti brojevi!", "Poruka", JOptionPane.WARNING_MESSAGE);
        }
    }

    public RezultatTrke getRezultat() {
        return rezultat;
    }

    public boolean isSacuvano() {
        return sacuvano;
    }
}