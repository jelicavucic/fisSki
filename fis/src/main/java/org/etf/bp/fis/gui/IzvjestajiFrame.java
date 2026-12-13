package org.etf.bp.fis.gui;

import org.etf.bp.fis.data.mysql.MySQLDataAccessFactory;
import org.etf.bp.fis.entity.*;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class IzvjestajiFrame extends JInternalFrame {

    private JComboBox<String> cmbTipIzvjestaja;
    private JComboBox<Sezona> cmbSezona;
    private JComboBox<Disciplina> cmbDisciplina;
    private JLabel lblDisciplina;
    private JButton btnGeneriši;
    private JTable tabela;
    private PoredakTableModel modelSkijasi;
    private NacijaPoredakTableModel modelNacije;
    private JComboBox<String> cmbPol;
    private MySQLDataAccessFactory daf = new MySQLDataAccessFactory();

    public IzvjestajiFrame() {
        super("Izvjestaji — Poredak", true, true, true, true);
        initialize();
        ucitajKomboe();
        setSize(700, 500);
        setVisible(true);
    }

    private void initialize() {
        setLayout(new BorderLayout(8, 8));

        JPanel panelFilteri = new JPanel(new GridLayout(2, 1, 5, 5));
        panelFilteri.setBorder(BorderFactory.createTitledBorder("Parametri izvjestaja"));

        JPanel red1 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        red1.add(new JLabel("Tip izvjestaja:"));
        cmbTipIzvjestaja = new JComboBox<>(new String[]{
                "Poredak skijasа po sezoni",
                "Poredak nacija po sezoni",
                "Poredak skijasа po disciplini"
        });
        red1.add(cmbTipIzvjestaja);
        red1.add(new JLabel("Sezona:"));
        cmbSezona = new JComboBox<>();
        red1.add(cmbSezona);
        panelFilteri.add(red1);

        red1.add(new JLabel("Pol:"));
        cmbPol = new JComboBox<>(new String[]{"Svi", "M", "F"});
        red1.add(cmbPol);

        JPanel red2 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        lblDisciplina = new JLabel("Disciplina:");
        cmbDisciplina = new JComboBox<>();
        red2.add(lblDisciplina);
        red2.add(cmbDisciplina);
        btnGeneriši = new JButton("Generisi izvjestaj");
        red2.add(btnGeneriši);
        panelFilteri.add(red2);

        add(panelFilteri, BorderLayout.NORTH);

        modelSkijasi = new PoredakTableModel(List.of());
        tabela = new JTable(modelSkijasi);
        tabela.setFillsViewportHeight(true);
        tabela.getTableHeader().setReorderingAllowed(false);
        add(new JScrollPane(tabela), BorderLayout.CENTER);

        JLabel lblStatus = new JLabel(" Odaberite tip izvjestaja i kliknite Generisi");
        lblStatus.setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 8));
        add(lblStatus, BorderLayout.SOUTH);

        cmbTipIzvjestaja.addActionListener(e -> {
            boolean disciplinaVidljiva = cmbTipIzvjestaja.getSelectedIndex() == 2;
            lblDisciplina.setVisible(disciplinaVidljiva);
            cmbDisciplina.setVisible(disciplinaVidljiva);
        });

        lblDisciplina.setVisible(false);
        cmbDisciplina.setVisible(false);

        btnGeneriši.addActionListener(e -> generiši(lblStatus));
    }

    private void ucitajKomboe() {
        List<Sezona> sezone = daf.getSezonaDataAccess().sveSezone();
        for (Sezona s : sezone) cmbSezona.addItem(s);

        List<Disciplina> discipline = daf.getDisciplinaDataAccess().sveDiscipline();
        for (Disciplina d : discipline) cmbDisciplina.addItem(d);
    }

    private void generiši(JLabel lblStatus) {
        if (cmbSezona.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Sezona nije odabrana!", "Poruka", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Sezona sezona = (Sezona) cmbSezona.getSelectedItem();
        int tip = cmbTipIzvjestaja.getSelectedIndex();

        String odabraniPol = (String) cmbPol.getSelectedItem();

        if (tip == 0) {
            List<PoredakStavka> podaci = daf.getIzvestajiDataAccess().poredakPoSezoni(sezona.getIdSezona(), odabraniPol);
            tabela.setModel(modelSkijasi);
            modelSkijasi.setPodaci(podaci);
            lblStatus.setText(" Poredak skijaša za sezonu: " + sezona.getNaziv() + " (Pol: " + odabraniPol + ") | Ukupno: " + podaci.size() + " skijaša");

        } else if (tip == 1) {
            List<NacijaPoredakStavka> podaci = daf.getIzvestajiDataAccess().poredakNacijaPoSezoni(sezona.getIdSezona());
            NacijaPoredakTableModel modelN = new NacijaPoredakTableModel(podaci);
            tabela.setModel(modelN);
            lblStatus.setText(" Poredak nacija za sezonu: " + sezona.getNaziv() + " | Ukupno: " + podaci.size() + " nacija");

        } else {
            if (cmbDisciplina.getSelectedItem() == null) {
                JOptionPane.showMessageDialog(this, "Disciplina nije odabrana!", "Poruka", JOptionPane.WARNING_MESSAGE);
                return;
            }
            Disciplina disc = (Disciplina) cmbDisciplina.getSelectedItem();

            List<PoredakStavka> podaci = daf.getIzvestajiDataAccess()
                    .poredakPoDisciplini(disc.getIdDisciplina(), sezona.getIdSezona(), odabraniPol);

            tabela.setModel(modelSkijasi);
            modelSkijasi.setPodaci(podaci);
            lblStatus.setText(" Poredak za " + disc.getNaziv() + " — sezona: " + sezona.getNaziv() + " (Pol: " + odabraniPol + ") | Ukupno: " + podaci.size() + " skijaša");
        }
    }
}
