package campusfix.gui;

import campusfix.manager.AppContext;
import campusfix.manager.DashboardManager;
import campusfix.model.Complaint;
import campusfix.model.Student;
import java.awt.*;
import java.io.File;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

/** Student ka dashboard: sidebar + CardLayout se screens switch hoti hain. */
public class StudentDashboard extends JFrame {

    private Student student;
    private CardLayout cards = new CardLayout();
    private JPanel content = new JPanel(cards);
    private java.util.Map<String, JButton> navButtons = new java.util.LinkedHashMap<String, JButton>();

    public StudentDashboard(Student student) {
        this.student = student;
        setTitle("CampusFix - Student Dashboard");
        setSize(1000, 620);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Sidebar
        JPanel side = new JPanel();
        side.setBackground(Theme.NAVY);
        side.setPreferredSize(new Dimension(210, 0));
        side.setLayout(new BoxLayout(side, BoxLayout.Y_AXIS));
        JLabel logo = new JLabel("  CampusFix");
        logo.setFont(new Font("SansSerif", Font.BOLD, 24));
        logo.setForeground(Theme.GOLD);
        logo.setBorder(new EmptyBorder(24, 10, 24, 10));
        side.add(logo);

        String[] pages = {"Dashboard", "Submit Complaint", "My Complaints", "Profile"};
        for (final String p : pages) {
            JButton b = Theme.navButton(p);
            b.addActionListener(e -> show(p));
            navButtons.put(p, b);
            side.add(b);
        }
        JButton logout = Theme.navButton("Logout");
        logout.setForeground(Theme.GOLD);
        logout.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });
        side.add(Box.createVerticalGlue());
        side.add(logout);

        content.setBackground(Theme.BG);
        add(side, BorderLayout.WEST);
        add(content, BorderLayout.CENTER);
        show("Dashboard");
    }

    /** Page ko dobara build karke dikhata hai (taake data hamesha fresh ho). */
    private void show(String name) {
        content.removeAll();
        Theme.highlight(navButtons.get(name), navButtons.values());
        JPanel panel;
        if (name.equals("Dashboard")) panel = dashboardPanel();
        else if (name.equals("Submit Complaint")) panel = submitPanel();
        else if (name.equals("My Complaints")) panel = myComplaintsPanel();
        else panel = profilePanel();
        content.add(panel, name);
        cards.show(content, name);
        content.revalidate();
        content.repaint();
    }

    private JPanel base(String title) {
        return base(Theme.heading(title));
    }

    private JPanel base(JComponent header) {
        JPanel p = new JPanel(new BorderLayout(0, 14));
        p.setBackground(Theme.BG);
        p.setBorder(new EmptyBorder(22, 26, 22, 26));
        p.add(header, BorderLayout.NORTH);
        return p;
    }

    // ---------- Dashboard ----------
    private JPanel dashboardPanel() {
        ArrayList<Complaint> mine = AppContext.complaints.getByStudent(student.getUsername());
        JPanel p = base(Theme.banner("Welcome back, " + student.getName(),
                student.getDepartment() + "  |  " + student.getStudentId(),
                student.getName().substring(0, 1)));

        JPanel center = new JPanel(new BorderLayout(0, 16));
        center.setOpaque(false);
        JPanel stats = new JPanel(new GridLayout(1, 4, 14, 0));
        stats.setOpaque(false);
        stats.setPreferredSize(new Dimension(0, 95));
        stats.add(Theme.statCard("Total", mine.size(), Color.WHITE));
        stats.add(Theme.statCard("Pending", DashboardManager.countByStatus(mine, Complaint.PENDING), Theme.ORANGE));
        stats.add(Theme.statCard("In Progress", DashboardManager.countByStatus(mine, Complaint.IN_PROGRESS), Theme.BLUE));
        stats.add(Theme.statCard("Resolved", DashboardManager.countByStatus(mine, Complaint.RESOLVED), Theme.GREEN));
        center.add(stats, BorderLayout.NORTH);

        DefaultTableModel m = Theme.model("ID", "Title", "Priority", "Status", "Date");
        int start = Math.max(0, mine.size() - 5);
        for (int i = mine.size() - 1; i >= start; i--) { // aakhri 5 complaints
            Complaint c = mine.get(i);
            m.addRow(new Object[]{c.getComplaintId(), c.getTitle(), c.getPriority(), c.getStatus(), c.getSubmissionDate()});
        }
        JPanel recent = new JPanel(new BorderLayout(0, 6));
        recent.setOpaque(false);
        JLabel rl = new JLabel("Recent Complaints");
        rl.setFont(new Font("SansSerif", Font.BOLD, 15));
        recent.add(rl, BorderLayout.NORTH);
        recent.add(new JScrollPane(Theme.table(m)), BorderLayout.CENTER);
        center.add(recent, BorderLayout.CENTER);

        JButton newBtn = Theme.button("+ Submit New Complaint", Theme.GOLD, Theme.NAVY);
        newBtn.addActionListener(e -> show("Submit Complaint"));
        JPanel south = new JPanel(new FlowLayout(FlowLayout.LEFT));
        south.setOpaque(false);
        south.add(newBtn);
        center.add(south, BorderLayout.SOUTH);

        p.add(center, BorderLayout.CENTER);
        return p;
    }

    // ---------- Submit Complaint ----------
    private File chosenImage = null;

    private JPanel submitPanel() {
        chosenImage = null;
        JPanel p = base("Submit New Complaint");

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Theme.CARD);
        form.setBorder(new EmptyBorder(18, 22, 18, 22));
        GridBagConstraints g = new GridBagConstraints();
        g.fill = GridBagConstraints.HORIZONTAL;
        g.insets = new Insets(6, 6, 6, 6);

        final JTextField titleF = new JTextField(25);
        final JComboBox<String> catBox = new JComboBox<String>(Theme.CATEGORIES);
        final JTextField locF = new JTextField(25);
        final JComboBox<String> priBox = new JComboBox<String>(Theme.PRIORITIES);
        priBox.setSelectedItem("Medium");
        final JTextArea descA = new JTextArea(5, 25);
        descA.setLineWrap(true);
        descA.setWrapStyleWord(true);
        final JLabel imgLabel = new JLabel("Koi image attach nahi");
        JButton imgBtn = Theme.button("Attach Image", Theme.NAVY_LIGHT, Color.WHITE);

        String[] labels = {"Complaint Title", "Category", "Location", "Priority", "Description", "Image (optional)"};
        JComponent[] comps = {titleF, catBox, locF, priBox, new JScrollPane(descA), imgBtn};
        for (int i = 0; i < labels.length; i++) {
            g.gridx = 0; g.gridy = i; g.weightx = 0;
            form.add(Theme.label(labels[i]), g);
            g.gridx = 1; g.weightx = 1;
            form.add(comps[i], g);
        }
        g.gridx = 1; g.gridy = labels.length;
        form.add(imgLabel, g);

        imgBtn.addActionListener(e -> {
            JFileChooser fc = new JFileChooser();
            fc.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter(
                    "Images (jpg, png, gif)", "jpg", "jpeg", "png", "gif"));
            if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                chosenImage = fc.getSelectedFile();
                imgLabel.setText(chosenImage.getName());
            }
        });

        JButton submit = Theme.button("Submit Complaint", Theme.EMERALD_DARK, Color.WHITE);
        submit.addActionListener(e -> {
            String title = titleF.getText().trim();
            String loc = locF.getText().trim();
            String desc = descA.getText().trim();
            if (title.isEmpty()) { Theme.error(this, "Complaint title khali nahi ho sakta."); return; }
            if (loc.isEmpty()) { Theme.error(this, "Location likhna zaroori hai."); return; }
            if (desc.isEmpty()) { Theme.error(this, "Description likhna zaroori hai."); return; }
            if (catBox.getSelectedItem() == null) { Theme.error(this, "Category select karein."); return; }

            String imgPath = "";
            try {
                if (chosenImage != null) imgPath = AppContext.files.copyImage(chosenImage);
            } catch (Exception ex) {
                Theme.error(this, "Image copy nahi hui: " + ex.getMessage());
                return;
            }
            Complaint c = new Complaint(student.getUsername(), student.getName(), title,
                    (String) catBox.getSelectedItem(), loc, desc, (String) priBox.getSelectedItem(), imgPath);
            AppContext.complaints.addComplaint(c);
            Theme.info(this, "Complaint submit ho gayi!\nAapki Complaint ID: " + c.getComplaintId());
            show("My Complaints");
        });

        JPanel wrap = new JPanel(new BorderLayout(0, 10));
        wrap.setOpaque(false);
        wrap.add(form, BorderLayout.NORTH);
        JPanel sp = new JPanel(new FlowLayout(FlowLayout.LEFT));
        sp.setOpaque(false);
        sp.add(submit);
        wrap.add(sp, BorderLayout.CENTER);
        JScrollPane sc = new JScrollPane(wrap);
        sc.setBorder(null);
        p.add(sc, BorderLayout.CENTER);
        return p;
    }

    // ---------- My Complaints ----------
    private JPanel myComplaintsPanel() {
        JPanel p = base("My Complaints");
        final ArrayList<Complaint> mine = AppContext.complaints.getByStudent(student.getUsername());
        DefaultTableModel m = Theme.model("ID", "Title", "Priority", "Status", "Expected By", "Admin Reply");
        for (Complaint c : mine) {
            String reply = (c.getAdminRemarks() == null || c.getAdminRemarks().isEmpty()) ? "-" : c.getAdminRemarks();
            m.addRow(new Object[]{c.getComplaintId(), c.getTitle(), c.getPriority(),
                c.getStatus(), c.getExpectedDisplay(), reply});
        }
        final JTable table = Theme.table(m);
        table.getColumn("ID").setPreferredWidth(70);
        table.getColumn("Expected By").setPreferredWidth(170);
        table.getColumn("Admin Reply").setPreferredWidth(220);
        p.add(new JScrollPane(table), BorderLayout.CENTER);

        JButton view = Theme.button("View Details", Theme.EMERALD_DARK, Color.WHITE);
        JButton cancel = Theme.button("Cancel Pending Complaint", Theme.RED, Color.WHITE);
        view.addActionListener(e -> {
            int r = table.getSelectedRow();
            if (r < 0) { Theme.error(this, "Pehle table se complaint select karein."); return; }
            Complaint c = AppContext.complaints.searchComplaint((String) table.getValueAt(r, 0));
            new ComplaintDetailsDialog(this, c).setVisible(true);
        });
        cancel.addActionListener(e -> {
            int r = table.getSelectedRow();
            if (r < 0) { Theme.error(this, "Pehle table se complaint select karein."); return; }
            String id = (String) table.getValueAt(r, 0);
            int ok = JOptionPane.showConfirmDialog(this, id + " cancel karni hai?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (ok != JOptionPane.YES_OPTION) return;
            try {
                AppContext.complaints.cancelComplaint(id, student.getUsername());
                Theme.info(this, "Complaint cancel ho gayi.");
                show("My Complaints");
            } catch (Exception ex) {
                Theme.error(this, ex.getMessage());
            }
        });
        JButton rate = Theme.button("Rate Resolved Complaint", Theme.GOLD, Theme.NAVY);
        rate.addActionListener(e -> {
            int r = table.getSelectedRow();
            if (r < 0) { Theme.error(this, "Pehle table se complaint select karein."); return; }
            String id = (String) table.getValueAt(r, 0);
            JComboBox<String> stars = new JComboBox<String>(new String[]{"5 - Excellent", "4 - Good", "3 - Okay", "2 - Poor", "1 - Very Poor"});
            JTextField comment = new JTextField(20);
            JPanel fp = new JPanel(new GridLayout(0, 1, 0, 6));
            fp.add(new JLabel("Complaint " + id + " ka kaam kaisa laga?"));
            fp.add(stars);
            fp.add(new JLabel("Comment (optional):"));
            fp.add(comment);
            int ok = JOptionPane.showConfirmDialog(this, fp, "Rate Complaint",
                    JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
            if (ok != JOptionPane.OK_OPTION) return;
            int n = 5 - stars.getSelectedIndex();
            try {
                AppContext.complaints.submitFeedback(id, student.getUsername(), n, comment.getText().trim());
                Theme.info(this, "Shukriya! Aap ki rating save ho gayi.");
                show("My Complaints");
            } catch (Exception ex) {
                Theme.error(this, ex.getMessage());
            }
        });
        JPanel bp = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bp.setOpaque(false);
        bp.add(view);
        bp.add(cancel);
        bp.add(rate);
        p.add(bp, BorderLayout.SOUTH);
        return p;
    }

    // ---------- Profile ----------
    private JPanel profilePanel() {
        JPanel p = base("My Profile");
        JPanel card = new JPanel(new GridLayout(0, 2, 10, 14));
        card.setBackground(Theme.CARD);
        card.setBorder(new EmptyBorder(24, 24, 24, 24));
        String[][] rows = {{"Full Name", student.getName()}, {"Student ID", student.getStudentId()},
            {"Username", student.getUsername()}, {"Email", student.getEmail()},
            {"Department", student.getDepartment()}, {"Role", student.getRole()}};
        for (String[] r : rows) {
            JLabel k = Theme.label(r[0]);
            k.setForeground(Theme.MUTED);
            JLabel v = Theme.label(r[1]);
            v.setFont(new Font("SansSerif", Font.BOLD, 14));
            card.add(k);
            card.add(v);
        }
        JPanel wrap = new JPanel(new BorderLayout());
        wrap.setOpaque(false);
        wrap.add(card, BorderLayout.NORTH);
        p.add(wrap, BorderLayout.CENTER);
        return p;
    }
}
