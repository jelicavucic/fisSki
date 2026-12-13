package org.etf.bp.fis.gui;
import org.etf.bp.fis.data.mysql.MySQLDataAccessFactory;
import org.etf.bp.fis.entity.*;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class DisciplinaFrame extends JInternalFrame {
    private JTable tabela;
    private DisciplinaTableModel tableModel;
    private JTextField txtPretraga;
    private JButton btnDodati, btnIzmijeniti, btnObrisati, btnPretraga, btnPrikazatiSve;
    private MySQLDataAccessFactory daf = new MySQLDataAccessFactory();

    public DisciplinaFrame() {
        super("Discipline", true, true, true, true);
        initialize();
        ucitajPodatke();
        setSize(650, 420);
        setVisible(true);
    }

    private void initialize() {
        setLayout(new BorderLayout(5, 5));
        JPanel panelPretraga = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelPretraga.setBorder(BorderFactory.createTitledBorder("Pretraga"));
        panelPretraga.add(new JLabel("Naziv discipline:"));
        txtPretraga = new JTextField(20); panelPretraga.add(txtPretraga);
        btnPretraga = new JButton("Pretraziti"); panelPretraga.add(btnPretraga);
        btnPrikazatiSve = new JButton("Prikazati sve"); panelPretraga.add(btnPrikazatiSve);
        add(panelPretraga, BorderLayout.NORTH);

        tableModel = new DisciplinaTableModel(List.of());
        tabela = new JTable(tableModel);
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(tabela), BorderLayout.CENTER);

        JPanel panelDugmad = new JPanel(new FlowLayout(FlowLayout.LEFT));
        btnDodati = new JButton("Dodati novu");
        btnIzmijeniti = new JButton("Izmijeniti odabranu");
        btnObrisati = new JButton("Obrisati odabranu");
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
        tableModel.setPodaci(daf.getDisciplinaDataAccess().sveDiscipline());
    }

    private void dodati() {
        DisciplinaDialog dialog = new DisciplinaDialog((Frame) SwingUtilities.getWindowAncestor(this), null);
        dialog.setVisible(true);
        if (dialog.isSacuvano()) {
            boolean ok = daf.getDisciplinaDataAccess().dodajDisciplinu(dialog.getDisciplina());
            if (ok) { ucitajPodatke(); JOptionPane.showMessageDialog(this, "Disciplina je uspjesno dodana!", "Poruka", JOptionPane.INFORMATION_MESSAGE); }
            else JOptionPane.showMessageDialog(this, "Disciplina nije uspjesno dodana!", "Poruka", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void izmijeniti() {
        int red = tabela.getSelectedRow();
        if (red < 0) { JOptionPane.showMessageDialog(this, "Disciplina nije odabrana!", "Poruka", JOptionPane.WARNING_MESSAGE); return; }
        DisciplinaDialog dialog = new DisciplinaDialog((Frame) SwingUtilities.getWindowAncestor(this), tableModel.getRed(red));
        dialog.setVisible(true);
        if (dialog.isSacuvano()) {
            boolean ok = daf.getDisciplinaDataAccess().azurirajDisciplinu(dialog.getDisciplina());
            if (ok) { ucitajPodatke(); JOptionPane.showMessageDialog(this, "Disciplina je uspjesno izmijenjena!", "Poruka", JOptionPane.INFORMATION_MESSAGE); }
            else JOptionPane.showMessageDialog(this, "Disciplina nije uspjesno izmijenjena!", "Poruka", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void obrisati() {
        int red = tabela.getSelectedRow();
        if (red < 0) { JOptionPane.showMessageDialog(this, "Disciplina nije odabrana!", "Poruka", JOptionPane.WARNING_MESSAGE); return; }
        if (JOptionPane.showConfirmDialog(this, "Da li ste sigurni da zelite obrisati odabranu disciplinu?", "Potvrda", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            boolean ok = daf.getDisciplinaDataAccess().obrisiDisciplinu(tableModel.getRed(red));
            if (ok) { ucitajPodatke(); JOptionPane.showMessageDialog(this, "Disciplina je uspjesno obrisana!", "Poruka", JOptionPane.INFORMATION_MESSAGE); }
            else JOptionPane.showMessageDialog(this, "Disciplina nije uspjesno obrisana!", "Poruka", JOptionPane.ERROR_MESSAGE);
        }
    }
}
