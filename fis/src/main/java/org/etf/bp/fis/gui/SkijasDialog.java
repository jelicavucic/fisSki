package org.etf.bp.fis.gui;

import org.etf.bp.fis.data.mysql.MySQLDataAccessFactory;
import org.etf.bp.fis.entity.*;

import javax.swing.*;
import java.awt.*;
import java.text.*;
import java.util.List;

public class SkijasDialog extends JDialog {
    private JTextField txtFisCode, txtIme, txtPrezime, txtDatum;
    private JComboBox<String> cmbPol;
    private JComboBox<Nacija> cmbNacija;
    private JCheckBox chkAktivan;
    private Skijas skijas;
    private boolean sacuvano = false;
    private final boolean izmjena;
    private final SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy");

    public SkijasDialog(Frame owner, Skijas skijas) {
        super(owner, skijas == null ? "Dodati skijasa" : "Izmijeniti skijasa", true);
        this.skijas = skijas == null ? new Skijas() : skijas;
        this.izmjena = skijas != null;
        initialize();
        ucitajNacije();
        if (izmjena) popuniPolja();
    }

    private void initialize() {
        setLayout(new BorderLayout(10, 10));
        setSize(400, 310);
        setLocationRelativeTo(getOwner());
        setResizable(false);
        JPanel p = new JPanel(new GridLayout(7, 2, 8, 8));
        p.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));
        p.add(new JLabel("FIS kod:"));
        txtFisCode = new JTextField();
        txtFisCode.setEnabled(!izmjena);
        p.add(txtFisCode);
        p.add(new JLabel("Ime:"));
        txtIme = new JTextField();
        p.add(txtIme);
        p.add(new JLabel("Prezime:"));
        txtPrezime = new JTextField();
        p.add(txtPrezime);
        p.add(new JLabel("Datum rodjenja (dd.MM.yyyy):"));
        txtDatum = new JTextField();
        p.add(txtDatum);
        p.add(new JLabel("Pol:"));
        cmbPol = new JComboBox<>(new String[]{"M", "F"});
        p.add(cmbPol);
        p.add(new JLabel("Nacija:"));
        cmbNacija = new JComboBox<>();
        p.add(cmbNacija);
        p.add(new JLabel("Aktivan:"));
        chkAktivan = new JCheckBox();
        chkAktivan.setSelected(true);
        p.add(chkAktivan);
        JPanel d = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnS = new JButton("Sacuvati"), btnO = new JButton("Otkazati");
        d.add(btnS);
        d.add(btnO);
        add(p, BorderLayout.CENTER);
        add(d, BorderLayout.SOUTH);
        btnS.addActionListener(e -> sacuvaj());
        btnO.addActionListener(e -> dispose());
    }

    private void ucitajNacije() {
        List<Nacija> nacije = new MySQLDataAccessFactory().getNacijaDataAccess().sveNacije();
        for (Nacija n : nacije) cmbNacija.addItem(n);
    }

    private void popuniPolja() {
        txtFisCode.setText(String.valueOf(skijas.getFisCode()));
        txtIme.setText(skijas.getIme());
        txtPrezime.setText(skijas.getPrezime());
        if (skijas.getDatumRodjenja() != null) txtDatum.setText(sdf.format(skijas.getDatumRodjenja()));
        cmbPol.setSelectedItem(skijas.getPol());
        chkAktivan.setSelected(skijas.isAktivan());
        if (skijas.getNacija() != null)
            for (int i = 0; i < cmbNacija.getItemCount(); i++)
                if (cmbNacija.getItemAt(i).getIdNacija() == skijas.getNacija().getIdNacija()) {
                    cmbNacija.setSelectedIndex(i);
                    break;
                }
    }

    private void sacuvaj() {
        if (txtFisCode.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "FIS kod nije popunjen!", "Poruka", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (txtIme.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ime nije popunjeno!", "Poruka", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (txtPrezime.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Prezime nije popunjeno!", "Poruka", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (cmbNacija.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Nacija nije odabrana!", "Poruka", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            skijas.setFisCode(Integer.parseInt(txtFisCode.getText().trim()));
            skijas.setIme(txtIme.getText().trim());
            skijas.setPrezime(txtPrezime.getText().trim());
            skijas.setPol((String) cmbPol.getSelectedItem());
            skijas.setAktivan(chkAktivan.isSelected());
            skijas.setNacija((Nacija) cmbNacija.getSelectedItem());
            if (!txtDatum.getText().trim().isEmpty()) skijas.setDatumRodjenja(sdf.parse(txtDatum.getText().trim()));
            sacuvano = true;
            dispose();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "FIS kod mora biti broj!", "Poruka", JOptionPane.WARNING_MESSAGE);
        } catch (ParseException ex) {
            JOptionPane.showMessageDialog(this, "Datum mora biti dd.MM.yyyy!", "Poruka", JOptionPane.WARNING_MESSAGE);
        }
    }

    public Skijas getSkijas() {
        return skijas;
    }

    public boolean isSacuvano() {
        return sacuvano;
    }
}
