package campusfix.main;

import campusfix.gui.LoginFrame;
import javax.swing.SwingUtilities;
import campusfix.gui.Theme;

public class Main {
    public static void main(String[] args) {
        Theme.install(); // dark emerald theme set karo
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new LoginFrame().setVisible(true);
            }
        });
    }
}
