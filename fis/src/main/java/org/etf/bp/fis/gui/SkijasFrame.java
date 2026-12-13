package org.etf.bp.fis.gui;
import org.etf.bp.fis.data.mysql.MySQLDataAccessFactory;
import org.etf.bp.fis.entity.*;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class SkijasFrame extends JInternalFrame {
    private JTable tabela;
    private SkijasTableModel tableModel;
    private JTextField txtPretraga;
    private JButton btnDodati, btnIzmijeniti, btnObrisati, btnPretraga, btnPrikazatiSve;
    private MySQLDataAccessFactory daf = new MySQLDataAccessFactory();

    public SkijasFrame() {
        super("Skijasi", true, true, true, true);
        initialize();
        ucitajPodatke();
        setSize(650, 420);
        setVisible(true);
    }

    private void initialize() {
        setLayout(new BorderLayout(5, 5));
        JPanel panelPretraga = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelPretraga.setBorder(BorderFactory.createTitledBorder("Pretraga"));
        panelPretraga.add(new JLabel("Prezime skijasa:"));
        txtPretraga = new JTextField(20); panelPretraga.add(txtPretraga);
        btnPretraga = new JButton("Pretraziti"); panelPretraga.add(btnPretraga);
        btnPrikazatiSve = new JButton("Prikazati sve"); panelPretraga.add(btnPrikazatiSve);
        add(panelPretraga, BorderLayout.NORTH);

        tableModel = new SkijasTableModel(List.of());
        tabela = new JTable(tableModel);
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(tabela), BorderLayout.CENTER);

        JPanel panelDugmad = new JPanel(new FlowLayout(FlowLayout.LEFT));
        btnDodati = new JButton("Dodati novi");
        btnIzmijeniti = new JButton("Izmijeniti odabrani");
        btnObrisati = new JButton("Obrisati odabrani");
        panelDugmad.add(btnDodati); panelDugmad.add(btnIzmijeniti); panelDugmad.add(btnObrisati);
        add(panelDugmad, BorderLayout.SOUTH);

        btnPretraga.addActionListener(e -> ucitajPodatke());
        txtPretraga.addActionListener(e -> ucitajPodatke());
        btnPrikazatiSve.addActionListener(e -> { txtPretraga.setText(""); ucitajPodatke(); });
        btnDodati.addActionListener(e -> dodati());
        btnIzmijeniti.addActionListener(e -> izmijeniti());
        btnObrisati.addActionListener(e -> obrisati());
    }

    private void ucitajPodatke() {
        tableModel.setPodaci(daf.getSkijasDataAccess().sviSkijasi());
    }

    private void dodati() {
        SkijasDialog dialog = new SkijasDialog((Frame) SwingUtilities.getWindowAncestor(this), null);
        dialog.setVisible(true);
        if (dialog.isSacuvano()) {
            boolean ok = daf.getSkijasDataAccess().dodajSkijasa(dialog.getSkijas());
            if (ok) { ucitajPodatke(); JOptionPane.showMessageDialog(this, "Skijas je uspjesno dodan!", "Poruka", JOptionPane.INFORMATION_MESSAGE); }
            else JOptionPane.showMessageDialog(this, "Skijas nije uspjesno dodan!", "Poruka", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void izmijeniti() {
        int red = tabela.getSelectedRow();
        if (red < 0) { JOptionPane.showMessageDialog(this, "Skijas nije odabran!", "Poruka", JOptionPane.WARNING_MESSAGE); return; }
        SkijasDialog dialog = new SkijasDialog((Frame) SwingUtilities.getWindowAncestor(this), tableModel.getRed(red));
        dialog.setVisible(true);
        if (dialog.isSacuvano()) {
            boolean ok = daf.getSkijasDataAccess().azurirajSkijasa(dialog.getSkijas());
            if (ok) { ucitajPodatke(); JOptionPane.showMessageDialog(this, "Skijas je uspjesno izmijenjen!", "Poruka", JOptionPane.INFORMATION_MESSAGE); }
            else JOptionPane.showMessageDialog(this, "Skijas nije uspjesno izmijenjen!", "Poruka", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void obrisati() {
        int red = tabela.getSelectedRow();
        if (red < 0) { JOptionPane.showMessageDialog(this, "Skijas nije odabran!", "Poruka", JOptionPane.WARNING_MESSAGE); return; }
        if (JOptionPane.showConfirmDialog(this, "Da li ste sigurni da zelite obrisati odabranog skijasa?", "Potvrda", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            boolean ok = daf.getSkijasDataAccess().obrisiSkijasa(tableModel.getRed(red));
            if (ok) { ucitajPodatke(); JOptionPane.showMessageDialog(this, "Skijas je uspjesno obrisan!", "Poruka", JOptionPane.INFORMATION_MESSAGE); }
            else JOptionPane.showMessageDialog(this, "Skijas nije uspjesno obrisan!", "Poruka", JOptionPane.ERROR_MESSAGE);
        }
    }
}
