package org.etf.bp.fis.gui;

import org.etf.bp.fis.data.mysql.MySQLDataAccessFactory;
import org.etf.bp.fis.entity.*;

import javax.swing.*;
import java.awt.*;
import java.text.*;
import java.util.List;

public class TrkaDialog extends JDialog {

    private JComboBox<Takmicenje> cmbTakmicenje;
    private JComboBox<Disciplina> cmbDisciplina;
    private JComboBox<Staza> cmbStaza;
    private JTextField txtDatum;
    private Trka trka;
    private boolean sacuvano = false;
    private final MySQLDataAccessFactory daf = new MySQLDataAccessFactory();
    private final SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy");

    public TrkaDialog(Frame owner, Trka trka) {
        super(owner, trka == null ? "Dodati trku" : "Izmijeniti trku", true);
        this.trka = trka == null ? new Trka() : trka;
        initialize();
        ucitajKomboe();
        if (trka != null && trka.getIdTrka() != 0) popuniPolja();
    }

    private void initialize() {
        setLayout(new BorderLayout(10, 10));
        setSize(420, 250); // Smanjena visina jer imamo polje manje
        setLocationRelativeTo(getOwner());
        setResizable(false);

        JPanel p = new JPanel(new GridLayout(4, 2, 8, 8)); // 4 reda umjesto 5
        p.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        p.add(new JLabel("Takmicenje:"));
        cmbTakmicenje = new JComboBox<>();
        p.add(cmbTakmicenje);

        p.add(new JLabel("Disciplina:"));
        cmbDisciplina = new JComboBox<>();
        p.add(cmbDisciplina);

        p.add(new JLabel("Staza:"));
        cmbStaza = new JComboBox<>();
        p.add(cmbStaza);

        p.add(new JLabel("Datum (dd.MM.yyyy):"));
        txtDatum = new JTextField();
        p.add(txtDatum);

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

    private void ucitajKomboe() {
        List<Takmicenje> takmicenja = daf.getTakmicenjeDataAccess().svaTakmicenja();
        for (Takmicenje t : takmicenja) cmbTakmicenje.addItem(t);

        List<Disciplina> discipline = daf.getDisciplinaDataAccess().sveDiscipline();
        for (Disciplina d : discipline) cmbDisciplina.addItem(d);

        List<Staza> staze = daf.getStazaDataAccess().sveStaze();
        for (Staza s : staze) cmbStaza.addItem(s);
    }

    private void popuniPolja() {
        if (trka.getTakmicenje() != null) selektujUCombou(cmbTakmicenje, trka.getTakmicenje().getIdTakmicenje());
        if (trka.getDisciplina() != null) selektujUCombou(cmbDisciplina, trka.getDisciplina().getIdDisciplina());
        if (trka.getStaza() != null) selektujUCombou(cmbStaza, trka.getStaza().getIdStaza());
        if (trka.getDatumTrke() != null) txtDatum.setText(sdf.format(trka.getDatumTrke()));
    }

    private void selektujUCombou(JComboBox cmb, int id) {
        for (int i = 0; i < cmb.getItemCount(); i++) {
            Object item = cmb.getItemAt(i);
            int itemId = -1;
            if (item instanceof Takmicenje) itemId = ((Takmicenje) item).getIdTakmicenje();
            else if (item instanceof Disciplina) itemId = ((Disciplina) item).getIdDisciplina();
            else if (item instanceof Staza) itemId = ((Staza) item).getIdStaza();

            if (itemId == id) {
                cmb.setSelectedIndex(i);
                return;
            }
        }
    }

    private void sacuvaj() {
        if (cmbTakmicenje.getSelectedItem() == null || cmbDisciplina.getSelectedItem() == null
                || cmbStaza.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Sva polja moraju biti popunjena!", "Poruka", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            trka.setTakmicenje((Takmicenje) cmbTakmicenje.getSelectedItem());
            trka.setDisciplina((Disciplina) cmbDisciplina.getSelectedItem());
            trka.setStaza((Staza) cmbStaza.getSelectedItem());

            if (!txtDatum.getText().trim().isEmpty())
                trka.setDatumTrke(sdf.parse(txtDatum.getText().trim()));

            sacuvano = true;
            dispose();
        } catch (ParseException ex) {
            JOptionPane.showMessageDialog(this, "Datum mora biti dd.MM.yyyy!", "Poruka", JOptionPane.WARNING_MESSAGE);
        }
    }

    public Trka getTrka() { return trka; }
    public boolean isSacuvano() { return sacuvano; }
}