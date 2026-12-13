package org.etf.bp.fis.gui;

import org.etf.bp.fis.data.mysql.MySQLDataAccessFactory;
import org.etf.bp.fis.entity.*;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class StazaDialog extends JDialog {
    private JTextField txtNaziv, txtPocVisina, txtZavVisina, txtDuzina;
    private JComboBox<Mjesto> cmbMjesto;
    private Staza staza;
    private boolean sacuvano = false;

    public StazaDialog(Frame owner, Staza staza) {
        super(owner, staza == null ? "Dodati stazu" : "Izmijeniti stazu", true);
        this.staza = staza == null ? new Staza() : staza;
        initialize();
        ucitajMjesta();
        if (staza != null) popuniPolja();
    }

    private void initialize() {
        setLayout(new BorderLayout(10, 10));
        setSize(380, 270);
        setLocationRelativeTo(getOwner());
        setResizable(false);
        JPanel p = new JPanel(new GridLayout(5, 2, 8, 8));
        p.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));
        p.add(new JLabel("Naziv staze:"));
        txtNaziv = new JTextField();
        p.add(txtNaziv);
        p.add(new JLabel("Mjesto:"));
        cmbMjesto = new JComboBox<>();
        p.add(cmbMjesto);
        p.add(new JLabel("Pocetna visina (m):"));
        txtPocVisina = new JTextField();
        p.add(txtPocVisina);
        p.add(new JLabel("Zavrsna visina (m):"));
        txtZavVisina = new JTextField();
        p.add(txtZavVisina);
        p.add(new JLabel("Duzina (m):"));
        txtDuzina = new JTextField();
        p.add(txtDuzina);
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

    private void popuniPolja() {
        txtNaziv.setText(staza.getNaziv());
        txtPocVisina.setText(String.valueOf(staza.getPocetnaVisina()));
        txtZavVisina.setText(String.valueOf(staza.getZavrsnaVisina()));
        txtDuzina.setText(String.valueOf(staza.getDuzina()));
        if (staza.getMjesto() != null)
            for (int i = 0; i < cmbMjesto.getItemCount(); i++)
                if (cmbMjesto.getItemAt(i).getIdMjesto() == staza.getMjesto().getIdMjesto()) {
                    cmbMjesto.setSelectedIndex(i);
                    break;
                }
    }

    private void sacuvaj() {
        if (txtNaziv.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Naziv nije popunjen!", "Poruka", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (cmbMjesto.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Mjesto nije odabrano!", "Poruka", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            staza.setNaziv(txtNaziv.getText().trim());
            staza.setMjesto((Mjesto) cmbMjesto.getSelectedItem());
            double poc = txtPocVisina.getText().trim().isEmpty() ? 0 : Double.parseDouble(txtPocVisina.getText().trim());
            double zav = txtZavVisina.getText().trim().isEmpty() ? 0 : Double.parseDouble(txtZavVisina.getText().trim());
            staza.setPocetnaVisina(poc);
            staza.setZavrsnaVisina(zav);
            staza.setVisinskaRazlika(poc - zav);
            staza.setDuzina(txtDuzina.getText().trim().isEmpty() ? 0 : Double.parseDouble(txtDuzina.getText().trim()));
            sacuvano = true;
            dispose();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Visine i duzina moraju biti brojevi!", "Poruka", JOptionPane.WARNING_MESSAGE);
        }
    }

    public Staza getStaza() {
        return staza;
    }

    public boolean isSacuvano() {
        return sacuvano;
    }
}
