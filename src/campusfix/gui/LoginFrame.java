package campusfix.gui;

import campusfix.manager.AppContext;
import campusfix.model.User;
import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

/** Screen 1: Login. */
public class LoginFrame extends JFrame {

    private JTextField usernameField = new JTextField(18);
    private JPasswordField passwordField = new JPasswordField(18);

    public LoginFrame() {
        setTitle("CampusFix - Login");
        setSize(820, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(1, 2));

        // Left side: branding
        JPanel left = new JPanel();
        left.setBackground(Theme.NAVY);
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
        left.setBorder(new EmptyBorder(90, 30, 30, 30));
        JLabel logo = new JLabel("CampusFix");
        logo.setFont(new Font("SansSerif", Font.BOLD, 38));
        logo.setForeground(Theme.GOLD);
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel sub1 = new JLabel("University Complaint &");
        JLabel sub2 = new JLabel("Maintenance Management System");
        for (JLabel l : new JLabel[]{sub1, sub2}) {
            l.setForeground(Color.WHITE);
            l.setFont(new Font("SansSerif", Font.PLAIN, 15));
        }
        Theme.Avatar av = new Theme.Avatar("C", 70, Theme.GOLD);
        av.setAlignmentX(Component.LEFT_ALIGNMENT);
        left.add(av);
        left.add(Box.createVerticalStrut(18));
        left.add(logo);
        left.add(Box.createVerticalStrut(12));
        left.add(sub1);
        left.add(sub2);

        // Right side: form
        JPanel right = new JPanel(new GridBagLayout());
        right.setBackground(Theme.BG);
        GridBagConstraints g = new GridBagConstraints();
        g.gridx = 0;
        g.fill = GridBagConstraints.HORIZONTAL;
        g.insets = new Insets(6, 40, 6, 40);

        JLabel signIn = Theme.heading("Sign In");
        g.gridy = 0; right.add(signIn, g);
        g.gridy = 1; right.add(Theme.label("Username"), g);
        g.gridy = 2; right.add(usernameField, g);
        g.gridy = 3; right.add(Theme.label("Password"), g);
        g.gridy = 4; right.add(passwordField, g);

        JButton loginBtn = Theme.button("Login", Theme.EMERALD_DARK, Color.WHITE);
        JButton registerBtn = Theme.button("Student Registration", Theme.GOLD, Theme.NAVY);
        JButton exitBtn = Theme.button("Exit", Theme.RED, Color.WHITE);
        g.gridy = 5; g.insets = new Insets(16, 40, 6, 40); right.add(loginBtn, g);
        g.gridy = 6; g.insets = new Insets(6, 40, 6, 40); right.add(registerBtn, g);
        g.gridy = 7; right.add(exitBtn, g);
        JLabel hint = new JLabel("Admin Portal: admin / admin123", SwingConstants.CENTER);
        hint.setForeground(Theme.MUTED);
        hint.setFont(new Font("SansSerif", Font.ITALIC, 12));
        JButton forgot = Theme.button("Forgot Password?", Theme.BG, Theme.GOLD);
        forgot.addActionListener(e -> new ForgotPasswordDialog(this).setVisible(true));
        g.gridy = 8; right.add(forgot, g);
        g.gridy = 9; right.add(hint, g);

        add(left);
        add(right);

        loginBtn.addActionListener(e -> doLogin());
        passwordField.addActionListener(e -> doLogin()); // Enter dabane par bhi login
        registerBtn.addActionListener(e -> new RegisterFrame(this).setVisible(true));
        exitBtn.addActionListener(e -> System.exit(0));
    }

    private void doLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        if (username.isEmpty()) { Theme.error(this, "Username khali nahi ho sakta."); return; }
        if (password.isEmpty()) { Theme.error(this, "Password khali nahi ho sakta."); return; }

        User user = AppContext.users.login(username, password);
        if (user == null) {
            Theme.error(this, "Username ya password ghalat hai.");
            return;
        }
        dispose();
        user.displayDashboard(); // Polymorphism: Student ya Admin ka apna dashboard khulega
    }
}
