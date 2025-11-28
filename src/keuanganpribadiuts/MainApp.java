package keuanganpribadiuts;

import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.*;

/**
 * Entry point aplikasi Keuangan Pribadi.
 */
public class MainApp {
    public static void main(String[] args) {

        // Set style modern FlatLaf
        try {
            FlatLightLaf.setup();
        } catch (Exception e) {
            System.out.println("Gagal load FlatLaf");
        }

        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}
