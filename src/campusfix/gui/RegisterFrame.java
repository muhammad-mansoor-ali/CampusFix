package campusfix.gui;

import campusfix.manager.AppContext;
import campusfix.model.Student;
import java.awt.*;
import javax.swing.*;

/** Screen 2: Student Registration. */
public class RegisterFrame extends JDialog {

    private JTextField nameF = new JTextField(20);
    private JTextField idF = new JTextField(20);
    private JTextField emailF = new JTextField(20);
    private JComboBox<String> deptBox = new JComboBox<String>(new String[]{
        "Computer Science", "Software Engineering", "Electrical Engineering",
        "Business Administration", "Other"});
    private JTextField userF = new JTextField(20);
    private JPasswordField passF = new JPasswordField(20);
    private JPasswordField confF = new JPasswordField(20);

    public RegisterFrame(JFrame parent) {
        super(parent, "Student Registration", true);
        setSize(440, 560);
        setLocationRelativeTo(parent);

        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(Theme.BG);
        GridBagConstraints g = new GridBagConstraints();
        g.fill = GridBagConstraints.HORIZONTAL;
        g.insets = new Insets(5, 30, 5, 30);
        g.gridx = 0;

        int row = 0;
        g.gridy = row++; p.add(Theme.heading("Create Account"), g);
        String[] names = {"Full Name", "Student ID", "Email", "Department", "Username", "Password", "Confirm Password"};
        JComponent[] fields = {nameF, idF, emailF, deptBox, userF, passF, confF};
        for (int i = 0; i < names.length; i++) {
            g.gridy = row++; p.add(Theme.label(names[i]), g);
            g.gridy = row++; p.add(fields[i], g);
        }
        JButton save = Theme.button("Register", Theme.EMERALD_DARK, Color.WHITE);
        JButton cancel = Theme.button("Cancel", Color.GRAY, Color.WHITE);
        JPanel btns = new JPanel(new GridLayout(1, 2, 10, 0));
        btns.setOpaque(false);
        btns.add(save);
        btns.add(cancel);
        g.gridy = row++; g.insets = new Insets(14, 30, 10, 30); p.add(btns, g);
        add(p);

        save.addActionListener(e -> register());
        cancel.addActionListener(e -> dispose());
    }

    private void register() {
        String name = nameF.getText().trim();
        String id = idF.getText().trim();
        String email = emailF.getText().trim();
        String username = userF.getText().trim();
        String pass = new String(passF.getPassword());
        String conf = new String(confF.getPassword());

        // Validation
        if (name.isEmpty() || id.isEmpty() || email.isEmpty() || username.isEmpty() || pass.isEmpty()) {
            Theme.error(this, "Tamam fields bharna zaroori hain."); return;
        }
        if (!email.contains("@") || !email.contains(".")) {
            Theme.error(this, "Email sahi format mein likhein."); return;
        }
        if (username.length() < 3) { Theme.error(this, "Username kam az kam 3 characters ka ho."); return; }
        if (pass.length() < 4) { Theme.error(this, "Password kam az kam 4 characters ka ho."); return; }
        if (!pass.equals(conf)) { Theme.error(this, "Password aur Confirm Password match nahi karte."); return; }

        try {
            Student s = new Student(id, name, username, pass, email, (String) deptBox.getSelectedItem());
            AppContext.users.register(s);
            Theme.info(this, "Registration kamyab! Ab login karein.");
            dispose();
        } catch (Exception ex) {
            Theme.error(this, ex.getMessage());
        }
    }
}
