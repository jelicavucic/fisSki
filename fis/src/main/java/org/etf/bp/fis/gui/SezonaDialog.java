package org.etf.bp.fis.gui;

import org.etf.bp.fis.entity.Sezona;
import javax.swing.*;
import java.awt.*;
import java.text.*;

public class SezonaDialog extends JDialog {
    private JTextField txtNaziv, txtGodina, txtDatumPoc, txtDatumZav;
    private Sezona sezona;
    private boolean sacuvano = false;
    private final SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy");

    public SezonaDialog(Frame owner, Sezona sezona) {
        super(owner, sezona == null ? "Dodati sezonu" : "Izmijeniti sezonu", true);
        this.sezona = sezona == null ? new Sezona() : sezona;
        initialize();
        if (sezona != null) popuniPolja();
    }

    private void initialize() {
        setLayout(new BorderLayout(10, 10));
        setSize(360, 230); setLocationRelativeTo(getOwner()); setResizable(false);
        JPanel p = new JPanel(new GridLayout(4, 2, 8, 8));
        p.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));
        p.add(new JLabel("Naziv (npr. 2024/2025):")); txtNaziv = new JTextField(); p.add(txtNaziv);
        p.add(new JLabel("Godina pocetka:")); txtGodina = new JTextField(); p.add(txtGodina);
        p.add(new JLabel("Datum pocetka (dd.MM.yyyy):")); txtDatumPoc = new JTextField(); p.add(txtDatumPoc);
        p.add(new JLabel("Datum zavrsetka (dd.MM.yyyy):")); txtDatumZav = new JTextField(); p.add(txtDatumZav);
        JPanel d = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnS = new JButton("Sacuvati"), btnO = new JButton("Otkazati");
        d.add(btnS); d.add(btnO);
        add(p, BorderLayout.CENTER); add(d, BorderLayout.SOUTH);
        btnS.addActionListener(e -> sacuvaj()); btnO.addActionListener(e -> dispose());
    }

    private void popuniPolja() {
        txtNaziv.setText(sezona.getNaziv());
        txtGodina.setText(String.valueOf(sezona.getGodina()));
        if (sezona.getDatumPocetka() != null) txtDatumPoc.setText(sdf.format(sezona.getDatumPocetka()));
        if (sezona.getDatumZavrsetka() != null) txtDatumZav.setText(sdf.format(sezona.getDatumZavrsetka()));
    }

    private void sacuvaj() {
        String naziv = txtNaziv.getText().trim();
        String godinaStr = txtGodina.getText().trim();
        if (naziv.isEmpty()) { JOptionPane.showMessageDialog(this, "Naziv nije popunjen!", "Poruka", JOptionPane.WARNING_MESSAGE); return; }
        if (godinaStr.isEmpty()) { JOptionPane.showMessageDialog(this, "Godina nije popunjena!", "Poruka", JOptionPane.WARNING_MESSAGE); return; }
        try {
            sezona.setNaziv(naziv);
            sezona.setGodina(Integer.parseInt(godinaStr));
            if (!txtDatumPoc.getText().trim().isEmpty()) sezona.setDatumPocetka(sdf.parse(txtDatumPoc.getText().trim()));
            if (!txtDatumZav.getText().trim().isEmpty()) sezona.setDatumZavrsetka(sdf.parse(txtDatumZav.getText().trim()));
            sacuvano = true; dispose();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Godina mora biti broj!", "Poruka", JOptionPane.WARNING_MESSAGE);
        } catch (ParseException ex) {
            JOptionPane.showMessageDialog(this, "Datum mora biti dd.MM.yyyy!", "Poruka", JOptionPane.WARNING_MESSAGE);
        }
    }

    public Sezona getSezona() { return sezona; }
    public boolean isSacuvano() { return sacuvano; }
}
