package org.etf.bp.fis.gui;
import org.etf.bp.fis.entity.Disciplina;
import javax.swing.*;
import java.awt.*;

public class DisciplinaDialog extends JDialog {
    private JTextField txtNaziv, txtOznaka;
    private Disciplina disciplina;
    private boolean sacuvano = false;

    public DisciplinaDialog(Frame owner, Disciplina disciplina) {
        super(owner, disciplina == null ? "Dodati disciplinu" : "Izmijeniti disciplinu", true);
        this.disciplina = disciplina == null ? new Disciplina() : disciplina;
        initialize();
        if (disciplina != null) { txtNaziv.setText(disciplina.getNaziv()); txtOznaka.setText(disciplina.getOznaka()); }
    }

    private void initialize() {
        setLayout(new BorderLayout(10, 10));
        setSize(340, 180); setLocationRelativeTo(getOwner()); setResizable(false);
        JPanel p = new JPanel(new GridLayout(2, 2, 8, 8));
        p.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));
        p.add(new JLabel("Naziv discipline:")); txtNaziv = new JTextField(); p.add(txtNaziv);
        p.add(new JLabel("Oznaka (npr. SL, GS):")); txtOznaka = new JTextField(); p.add(txtOznaka);
        JPanel d = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnS = new JButton("Sacuvati"), btnO = new JButton("Otkazati");
        d.add(btnS); d.add(btnO);
        add(p, BorderLayout.CENTER); add(d, BorderLayout.SOUTH);
        btnS.addActionListener(e -> sacuvaj()); btnO.addActionListener(e -> dispose());
    }

    private void sacuvaj() {
        String naziv = txtNaziv.getText().trim();
        if (naziv.isEmpty()) { JOptionPane.showMessageDialog(this, "Naziv nije popunjen!", "Poruka", JOptionPane.WARNING_MESSAGE); return; }
        disciplina.setNaziv(naziv); disciplina.setOznaka(txtOznaka.getText().trim()); sacuvano = true; dispose();
    }

    public Disciplina getDisciplina() { return disciplina; }
    public boolean isSacuvano() { return sacuvano; }
}
