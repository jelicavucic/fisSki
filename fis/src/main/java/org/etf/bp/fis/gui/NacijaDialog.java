package org.etf.bp.fis.gui;

import org.etf.bp.fis.entity.Nacija;

import javax.swing.*;
import java.awt.*;

public class NacijaDialog extends JDialog {
    private JTextField txtKod, txtNaziv;
    private Nacija nacija;
    private boolean sacuvano = false;

    public NacijaDialog(Frame owner, Nacija nacija) {
        super(owner, nacija == null ? "Dodati naciju" : "Izmijeniti naciju", true);
        this.nacija = nacija == null ? new Nacija() : nacija;
        initialize();
        if (nacija != null) {
            txtKod.setText(nacija.getKod());
            txtNaziv.setText(nacija.getNaziv());
        }
    }

    private void initialize() {
        setLayout(new BorderLayout(10, 10));
        setSize(340, 180);
        setLocationRelativeTo(getOwner());
        setResizable(false);
        JPanel p = new JPanel(new GridLayout(2, 2, 8, 8));
        p.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));
        p.add(new JLabel("Kod nacije (3 slova):"));
        txtKod = new JTextField();
        p.add(txtKod);
        p.add(new JLabel("Naziv nacije:"));
        txtNaziv = new JTextField();
        p.add(txtNaziv);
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
        String kod = txtKod.getText().trim().toUpperCase();
        String naziv = txtNaziv.getText().trim();
        if (kod.isEmpty() || kod.length() != 3) {
            JOptionPane.showMessageDialog(this, "Kod mora imati tacno 3 slova!", "Poruka", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (naziv.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Naziv nije popunjen!", "Poruka", JOptionPane.WARNING_MESSAGE);
            return;
        }
        nacija.setKod(kod);
        nacija.setNaziv(naziv);
        sacuvano = true;
        dispose();
    }

    public Nacija getNacija() {
        return nacija;
    }

    public boolean isSacuvano() {
        return sacuvano;
    }
}
