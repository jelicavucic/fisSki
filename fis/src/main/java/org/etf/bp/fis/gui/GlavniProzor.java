package org.etf.bp.fis.gui;
import javax.swing.*;
import java.awt.event.KeyEvent;

public class GlavniProzor extends JFrame {
    private JDesktopPane desktopPane;

    public GlavniProzor() {
        setTitle("FIS Skijanje");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        desktopPane = new JDesktopPane();
        setContentPane(desktopPane);
        setJMenuBar(buildMenuBar());
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override public void windowClosing(java.awt.event.WindowEvent e) {
                if (JOptionPane.showConfirmDialog(GlavniProzor.this, "Da li zelite izaci?", "Izlaz", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION)
                    System.exit(0);
            }
        });
    }

    private JMenuBar buildMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        JMenu mnAplikacija = new JMenu("Aplikacija");
        mnAplikacija.setMnemonic(KeyEvent.VK_A);
        JMenuItem mntmIzlaz = new JMenuItem("Izlaz");
        mntmIzlaz.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F4, java.awt.event.InputEvent.ALT_DOWN_MASK));
        mntmIzlaz.addActionListener(e -> {
            if (JOptionPane.showConfirmDialog(this, "Da li zelite izaci?", "Izlaz", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION)
                System.exit(0);
        });
        mnAplikacija.add(mntmIzlaz);
        menuBar.add(mnAplikacija);

        JMenu mnSifarnici = new JMenu("Sifarnici");
        mnSifarnici.setMnemonic(KeyEvent.VK_S);
        String[][] stavke = {{"Nacije...", "Nacija"}, {"Discipline...", "Disciplina"}, {"Mjesta...", "Mjesto"},
                {"Staze...", "Staza"}, {"Skijasi...", "Skijas"}, {"Takmicenja...", "Takmicenje"},
                {"Sezone...", "Sezona"}};
        for (String[] s : stavke) {
            JMenuItem item = new JMenuItem(s[0]);
            final String cls = s[1];
            item.addActionListener(e -> otvoriFrame(cls));
            mnSifarnici.add(item);
        }
        menuBar.add(mnSifarnici);

        JMenu mnTrke = new JMenu("Trke");
        mnTrke.setMnemonic(KeyEvent.VK_T);
        JMenuItem mntmTrke = new JMenuItem("Trke i startne liste...");
        mntmTrke.addActionListener(e -> otvoriFrame("Trka"));
        mnTrke.add(mntmTrke);
        JMenuItem mntmRezultati = new JMenuItem("Rezultati trka...");
        mntmRezultati.addActionListener(e -> otvoriFrame("RezultatTrke"));
        mnTrke.add(mntmRezultati);
        menuBar.add(mnTrke);

        JMenu mnIzvjestaji = new JMenu("Izvjestaji");
        mnIzvjestaji.setMnemonic(KeyEvent.VK_I);
        JMenuItem mntmPoredak = new JMenuItem("Poredak skijasа i nacija...");
        mntmPoredak.addActionListener(e -> otvoriFrame("Izvjestaji"));
        mnIzvjestaji.add(mntmPoredak);
        menuBar.add(mnIzvjestaji);

        return menuBar;
    }

    private void otvoriFrame(String cls) {
        try {
            JInternalFrame frame = (JInternalFrame) Class.forName("org.etf.bp.fis.gui." + cls + "Frame").getDeclaredConstructor().newInstance();
            frame.setLocation(30, 30);
            desktopPane.add(frame);
            frame.setSelected(true);
        } catch (Exception ex) { ex.printStackTrace(); }
    }
}
