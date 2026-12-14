package campusfix.gui;

import campusfix.manager.AppContext;
import java.awt.*;
import javax.swing.*;

/** Password bhool jane par naya password set karne ki screen. */
public class ForgotPasswordDialog extends JDialog {

    private static final long serialVersionUID = 1L;
    private JTextField userF = new JTextField(20);
    private JTextField emailF = new JTextField(20);
    private JPasswordField passF = new JPasswordField(20);
    private JPasswordField confF = new JPasswordField(20);

    public ForgotPasswordDialog(JFrame parent) {
        super(parent, "Forgot Password", true);
        setSize(420, 480);
        setLocationRelativeTo(parent);

        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(Theme.BG);
        GridBagConstraints g = new GridBagConstraints();
        g.fill = GridBagConstraints.HORIZONTAL;
        g.insets = new Insets(5, 30, 5, 30);
        g.gridx = 0;
        int row = 0;
        g.gridy = row++; p.add(Theme.heading("Reset Password"), g);
        JLabel hint = new JLabel("<html>Username aur registration wali email likhein, phir naya password set karein.</html>");
        hint.setForeground(Theme.MUTED);
        g.gridy = row++; p.add(hint, g);
        String[] names = {"Username", "Registered Email", "New Password", "Confirm New Password"};
        JComponent[] fields = {userF, emailF, passF, confF};
        for (int i = 0; i < names.length; i++) {
            g.gridy = row++; p.add(Theme.label(names[i]), g);
            g.gridy = row++; p.add(fields[i], g);
        }
        JButton save = Theme.button("Reset Password", Theme.EMERALD_DARK, Color.WHITE);
        JButton cancel = Theme.button("Cancel", Color.GRAY, Color.WHITE);
        JPanel btns = new JPanel(new GridLayout(1, 2, 10, 0));
        btns.setOpaque(false);
        btns.add(save);
        btns.add(cancel);
        g.gridy = row++; g.insets = new Insets(14, 30, 10, 30); p.add(btns, g);
        add(p);

        save.addActionListener(e -> reset());
        cancel.addActionListener(e -> dispose());
    }

    private void reset() {
        String user = userF.getText().trim();
        String email = emailF.getText().trim();
        String pass = new String(passF.getPassword());
        String conf = new String(confF.getPassword());
        if (user.isEmpty() || email.isEmpty() || pass.isEmpty()) {
            Theme.error(this, "Tamam fields bharna zaroori hain."); return;
        }
        if (pass.length() < 4) { Theme.error(this, "Password kam az kam 4 characters ka ho."); return; }
        if (!pass.equals(conf)) { Theme.error(this, "Dono passwords match nahi karte."); return; }
        try {
            AppContext.users.resetPassword(user, email, pass);
            Theme.info(this, "Password badal gaya! Ab naye password se login karein.");
            dispose();
        } catch (Exception ex) {
            Theme.error(this, ex.getMessage());
        }
    }
}
