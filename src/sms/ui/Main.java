package sms.ui;

import com.formdev.flatlaf.FlatIntelliJLaf;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // Modern UI look-and-feel
        FlatIntelliJLaf.setup();

        SwingUtilities.invokeLater(() -> {
            new MainFrame().setVisible(true);
        });
    }
}
