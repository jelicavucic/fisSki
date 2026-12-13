package org.etf.bp.fis.gui;

import org.etf.bp.fis.entity.Mjesto;

import javax.swing.*;
import java.awt.*;

public class MjestoDialog extends JDialog {
    private JTextField txtNaziv;
    private JTextField txtDrzava;
    private Mjesto mjesto;
    private boolean sacuvano = false;

    public MjestoDialog(Frame owner, Mjesto mjesto) {
        super(owner, mjesto == null ? "Dodati mjesto" : "Izmijeniti mjesto", true);
        this.mjesto = mjesto == null ? new Mjesto() : mjesto;
        initialize();
        if (mjesto != null) {
            txtNaziv.setText(mjesto.getNaziv());
            txtDrzava.setText(mjesto.getDrzava());
        }
    }

    private void initialize() {
        setLayout(new BorderLayout(10, 10));
        setSize(320, 150);
        setLocationRelativeTo(getOwner());
        setResizable(false);

        JPanel p = new JPanel(new GridLayout(2, 2, 8, 8));
        p.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));

        p.add(new JLabel("Naziv mjesta:"));
        txtNaziv = new JTextField();
        p.add(txtNaziv);

        p.add(new JLabel("Država:"));
        txtDrzava = new JTextField();
        p.add(txtDrzava);

        JPanel d = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnS = new JButton("Sacuvati"), btnO = new JButton("Otkazati");
        d.add(btnS);
        d.add(btnO);

        add(p, BorderLayout.CENTER);
        add(d, BorderLayout.SOUTH);

        btnS.addActionListener(e -> sacuvaj());
        btnO.addActionListener(e -> dispose());
    }

    private void sacuvaj() {
        String naziv = txtNaziv.getText().trim();
        String drzava = txtDrzava.getText().trim();

        if (naziv.isEmpty() || drzava.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Sva polja moraju biti popunjena!", "Upozorenje", JOptionPane.WARNING_MESSAGE);
            return;
        }

        mjesto.setNaziv(naziv);
        mjesto.setDrzava(drzava);
        sacuvano = true;
        dispose();
    }

    public boolean isSacuvano() {
        return sacuvano;
    }

    public Mjesto getMjesto() {
        return mjesto;
    }
}