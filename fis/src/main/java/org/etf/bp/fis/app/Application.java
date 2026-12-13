package org.etf.bp.fis.app;
import org.etf.bp.fis.gui.GlavniProzor;
import javax.swing.*;

public class Application {
    public static void main(String[] args) {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception e) { e.printStackTrace(); }
        SwingUtilities.invokeLater(() -> new GlavniProzor().setVisible(true));
    }
}
