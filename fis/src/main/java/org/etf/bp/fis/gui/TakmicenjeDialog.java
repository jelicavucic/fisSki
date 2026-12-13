package org.etf.bp.fis.gui;

import org.etf.bp.fis.data.mysql.MySQLDataAccessFactory;
import org.etf.bp.fis.entity.*;

import javax.swing.*;
import java.awt.*;
import java.text.*;
import java.util.List;

public class TakmicenjeDialog extends JDialog {
    private JTextField txtNaziv, txtDatumPoc, txtDatumZav;
    private JComboBox<Mjesto> cmbMjesto;
    private JComboBox<Sezona> cmbSezona;
    private Takmicenje takmicenje;
    private boolean sacuvano = false;
    private final SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy");

    public TakmicenjeDialog(Frame owner, Takmicenje takmicenje) {
        super(owner, takmicenje == null ? "Dodati takmicenje" : "Izmijeniti takmicenje", true);
        this.takmicenje = takmicenje == null ? new Takmicenje() : takmicenje;
        initialize();
        ucitajMjesta();
        ucitajSezone();
        if (takmicenje != null && takmicenje.getIdTakmicenje() != 0) popuniPolja();
    }

    private void initialize() {
        setLayout(new BorderLayout(10, 10));
        setSize(400, 280); // Malo veci prozor
        setLocationRelativeTo(getOwner());
        setResizable(false);
        JPanel p = new JPanel(new GridLayout(5, 2, 8, 8)); // 5 redova sada
        p.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));

        p.add(new JLabel("Naziv takmicenja:"));
        txtNaziv = new JTextField();
        p.add(txtNaziv);

        p.add(new JLabel("Mjesto:"));
        cmbMjesto = new JComboBox<>();
        p.add(cmbMjesto);

        p.add(new JLabel("Sezona:"));
        cmbSezona = new JComboBox<>();
        p.add(cmbSezona);

        p.add(new JLabel("Datum pocetka (dd.MM.yyyy):"));
        txtDatumPoc = new JTextField();
        p.add(txtDatumPoc);

        p.add(new JLabel("Datum zavrsetka (dd.MM.yyyy):"));
        txtDatumZav = new JTextField();
        p.add(txtDatumZav);

        JPanel d = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnS = new JButton("Sacuvati"), btnO = new JButton("Otkazati");
        d.add(btnS);
        d.add(btnO);

        add(p, BorderLayout.CENTER);
        add(d, BorderLayout.SOUTH);

        btnS.addActionListener(e -> sacuvaj());
        btnO.addActionListener(e -> dispose());
    }

    private void ucitajMjesta() {
        List<Mjesto> mjesta = new MySQLDataAccessFactory().getMjestoDataAccess().svaMjesta();
        for (Mjesto m : mjesta) cmbMjesto.addItem(m);
    }

    private void ucitajSezone() {
        List<Sezona> sezone = new MySQLDataAccessFactory().getSezonaDataAccess().sveSezone();
        for (Sezona s : sezone) cmbSezona.addItem(s);
    }

    private void popuniPolja() {
        txtNaziv.setText(takmicenje.getNaziv());
        if (takmicenje.getDatumPocetka() != null) txtDatumPoc.setText(sdf.format(takmicenje.getDatumPocetka()));
        if (takmicenje.getDatumZavrsetka() != null) txtDatumZav.setText(sdf.format(takmicenje.getDatumZavrsetka()));

        for (int i = 0; i < cmbMjesto.getItemCount(); i++)
            if (takmicenje.getMjesto() != null && cmbMjesto.getItemAt(i).getIdMjesto() == takmicenje.getMjesto().getIdMjesto()) {
                cmbMjesto.setSelectedIndex(i);
                break;
            }

        for (int i = 0; i < cmbSezona.getItemCount(); i++)
            if (takmicenje.getSezona() != null && cmbSezona.getItemAt(i).getIdSezona() == takmicenje.getSezona().getIdSezona()) {
                cmbSezona.setSelectedIndex(i);
                break;
            }
    }

    private void sacuvaj() {
        if (txtNaziv.getText().trim().isEmpty() || cmbMjesto.getSelectedItem() == null || cmbSezona.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Sva polja sa listama i naziv moraju biti popunjeni!", "Poruka", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            takmicenje.setNaziv(txtNaziv.getText().trim());
            takmicenje.setMjesto((Mjesto) cmbMjesto.getSelectedItem());
            takmicenje.setSezona((Sezona) cmbSezona.getSelectedItem());

            if (!txtDatumPoc.getText().trim().isEmpty()) takmicenje.setDatumPocetka(sdf.parse(txtDatumPoc.getText().trim()));
            else takmicenje.setDatumPocetka(null);

            if (!txtDatumZav.getText().trim().isEmpty()) takmicenje.setDatumZavrsetka(sdf.parse(txtDatumZav.getText().trim()));
            else takmicenje.setDatumZavrsetka(null);

            sacuvano = true;
            dispose();
        } catch (ParseException ex) {
            JOptionPane.showMessageDialog(this, "Datum mora biti u formatu dd.MM.yyyy!", "Poruka", JOptionPane.WARNING_MESSAGE);
        }
    }

    public boolean isSacuvano() { return sacuvano; }
    public Takmicenje getTakmicenje() { return takmicenje; }
}