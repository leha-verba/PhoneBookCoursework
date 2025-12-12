package phonedirectory;

import phonedirectory.gui.MainFrame;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        try {
            // Устанавливаем системный Look and Feel
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Запускаем приложение в потоке событий Swing
        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}