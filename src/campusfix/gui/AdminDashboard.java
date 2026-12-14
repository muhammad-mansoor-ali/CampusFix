package campusfix.gui;

import campusfix.manager.AppContext;
import campusfix.manager.DashboardManager;
import campusfix.model.Admin;
import campusfix.model.Complaint;
import campusfix.model.Student;
import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

/** Admin ka dashboard (student dashboard se bilkul different). */
public class AdminDashboard extends JFrame {

    private Admin admin;
    private CardLayout cards = new CardLayout();
    private JPanel content = new JPanel(cards);
    private java.util.Map<String, JButton> navButtons = new java.util.LinkedHashMap<String, JButton>();

    public AdminDashboard(Admin admin) {
        this.admin = admin;
        setTitle("CampusFix - Admin Dashboard");
        setSize(1200, 650);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel side = new JPanel();
        side.setBackground(Theme.NAVY);
        side.setPreferredSize(new Dimension(210, 0));
        side.setLayout(new BoxLayout(side, BoxLayout.Y_AXIS));
        JLabel logo = new JLabel("  CampusFix");
        logo.setFont(new Font("SansSerif", Font.BOLD, 24));
        logo.setForeground(Theme.GOLD);
        logo.setBorder(new EmptyBorder(24, 10, 4, 10));
        JLabel tag = new JLabel("    ADMIN PANEL");
        tag.setForeground(Color.LIGHT_GRAY);
        tag.setBorder(new EmptyBorder(0, 10, 20, 10));
        side.add(logo);
        side.add(tag);

        String[] pages = {"Dashboard", "Manage Complaints", "Student Records", "Reports", "Profile"};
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

        add(side, BorderLayout.WEST);
        add(content, BorderLayout.CENTER);
        show("Dashboard");
        // Overdue alert: admin login par pop-up
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                int n = AppContext.complaints.getOverdue().size();
                if (n > 0) {
                    JOptionPane.showMessageDialog(AdminDashboard.this,
                            "ALERT: " + n + " complaint(s) ki expected date guzar chuki hai aur kaam abhi tak mukammal nahi hua.\nManage Complaints mein laal (OVERDUE) rows dekhein.",
                            "Overdue Complaints", JOptionPane.WARNING_MESSAGE);
                }
            }
        });
    }

    private void show(String name) {
        content.removeAll();
        Theme.highlight(navButtons.get(name), navButtons.values());
        JPanel panel;
        if (name.equals("Dashboard")) panel = dashboardPanel();
        else if (name.equals("Manage Complaints")) panel = manageEnter();
        else if (name.equals("Student Records")) panel = studentsPanel();
        else if (name.equals("Reports")) panel = reportsPanel();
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
        ArrayList<Complaint> all = AppContext.complaints.getAll();
        JPanel p = base(Theme.banner("Admin Overview", "Administrator  |  CampusFix control panel", "A"));
        JPanel center = new JPanel(new BorderLayout(0, 16));
        center.setOpaque(false);

        JPanel stats = new JPanel(new GridLayout(1, 5, 12, 0));
        stats.setOpaque(false);
        stats.setPreferredSize(new Dimension(0, 95));
        stats.add(Theme.statCard("Total Students", AppContext.users.getStudents().size(), Color.WHITE));
        stats.add(Theme.statCard("Total Complaints", all.size(), Theme.GOLD));
        stats.add(Theme.statCard("Pending", DashboardManager.countByStatus(all, Complaint.PENDING), Theme.ORANGE));
        stats.add(Theme.statCard("In Progress", DashboardManager.countByStatus(all, Complaint.IN_PROGRESS), Theme.BLUE));
        stats.add(Theme.statCard("Resolved", DashboardManager.countByStatus(all, Complaint.RESOLVED), Theme.GREEN));
        center.add(stats, BorderLayout.NORTH);

        // Priority overview
        JPanel pri = new JPanel(new GridLayout(1, 5, 12, 0));
        pri.setOpaque(false);
        pri.setPreferredSize(new Dimension(0, 95));
        pri.add(Theme.statCard("High Priority", DashboardManager.countByPriority(all, "High"), Theme.RED));
        pri.add(Theme.statCard("Medium Priority", DashboardManager.countByPriority(all, "Medium"), Theme.ORANGE));
        pri.add(Theme.statCard("Low Priority", DashboardManager.countByPriority(all, "Low"), Theme.GREEN));
        int overdue = DashboardManager.countOverdue(all);
        pri.add(Theme.statCard("Overdue", overdue, overdue > 0 ? Theme.RED : Theme.MUTED));
        double avg = AppContext.complaints.getAverageRating();
        pri.add(Theme.statCard("Avg Rating", avg == 0 ? "-" : String.format("%.1f / 5", avg), Theme.EMERALD_LIGHT));

        DefaultTableModel m = Theme.model("ID", "Student", "Title", "Priority", "Status", "Date");
        int start = Math.max(0, all.size() - 6);
        for (int i = all.size() - 1; i >= start; i--) {
            Complaint c = all.get(i);
            m.addRow(new Object[]{c.getComplaintId(), c.getStudentName(), c.getTitle(),
                c.getPriority(), c.getStatus(), c.getSubmissionDate()});
        }
        JPanel low = new JPanel(new BorderLayout(0, 8));
        low.setOpaque(false);
        JLabel rl = new JLabel("Recent Submissions");
        rl.setFont(new Font("SansSerif", Font.BOLD, 15));
        low.add(pri, BorderLayout.NORTH);
        JPanel tp = new JPanel(new BorderLayout(0, 6));
        tp.setOpaque(false);
        tp.add(rl, BorderLayout.NORTH);
        tp.add(new JScrollPane(Theme.table(m)), BorderLayout.CENTER);
        low.add(tp, BorderLayout.CENTER);
        center.add(low, BorderLayout.CENTER);
        p.add(center, BorderLayout.CENTER);
        return p;
    }

    // ---------- Manage Complaints ----------
    private JTable mTable;
    private DefaultTableModel mModel;
    private JTextField searchF;
    private JComboBox<String> statusF, catF, priF;

    private JPanel manageEnter() {
        JPanel p = base("Manage Complaints");

        searchF = new JTextField(10);
        statusF = new JComboBox<String>(withAll(Theme.STATUSES));
        catF = new JComboBox<String>(withAll(Theme.CATEGORIES));
        priF = new JComboBox<String>(withAll(Theme.PRIORITIES));
        JButton go = Theme.button("Search / Filter", Theme.EMERALD_DARK, Color.WHITE);
        JButton reset = Theme.button("Reset", Color.GRAY, Color.WHITE);

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 4));
        top.setOpaque(false);
        top.add(Theme.label("Search:"));
        top.add(searchF);
        top.add(Theme.label("Status:"));
        top.add(statusF);
        top.add(Theme.label("Category:"));
        top.add(catF);
        top.add(Theme.label("Priority:"));
        top.add(priF);
        top.add(go);
        top.add(reset);

        mModel = Theme.model("ID", "Student", "Title", "Category", "Priority", "Status", "Expected By", "Date");
        mTable = Theme.table(mModel);
        mTable.getColumn("ID").setPreferredWidth(70);
        mTable.getColumn("Expected By").setPreferredWidth(190);
        mTable.getColumn("Date").setPreferredWidth(130);

        JPanel center = new JPanel(new BorderLayout(0, 8));
        center.setOpaque(false);
        center.add(top, BorderLayout.NORTH);
        center.add(new JScrollPane(mTable), BorderLayout.CENTER);
        p.add(center, BorderLayout.CENTER);

        JButton view = Theme.button("View Details", Theme.EMERALD_DARK, Color.WHITE);
        JButton approve = Theme.button("Approve (In Progress)", Theme.BLUE, Color.WHITE);
        JButton resolve = Theme.button("Mark Resolved", Theme.GREEN, Color.WHITE);
        JButton reject = Theme.button("Reject", Theme.RED, Color.WHITE);
        JButton update = Theme.button("Reply / Update", Theme.GOLD, Theme.NAVY);
        JPanel bp = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bp.setOpaque(false);
        bp.add(view);
        bp.add(approve);
        bp.add(resolve);
        bp.add(reject);
        bp.add(update);
        p.add(bp, BorderLayout.SOUTH);

        go.addActionListener(e -> reloadTable());
        reset.addActionListener(e -> {
            searchF.setText("");
            statusF.setSelectedIndex(0);
            catF.setSelectedIndex(0);
            priF.setSelectedIndex(0);
            reloadTable();
        });
        view.addActionListener(e -> {
            Complaint c = selected();
            if (c != null) new ComplaintDetailsDialog(this, c).setVisible(true);
        });
        update.addActionListener(e -> {
            Complaint c = selected();
            if (c != null) updateDialog(c, null);
        });
        approve.addActionListener(e -> {
            Complaint c = selected();
            if (c != null) updateDialog(c, Complaint.IN_PROGRESS);
        });
        resolve.addActionListener(e -> {
            Complaint c = selected();
            if (c != null) updateDialog(c, Complaint.RESOLVED);
        });
        reject.addActionListener(e -> {
            Complaint c = selected();
            if (c != null) updateDialog(c, Complaint.REJECTED);
        });
        reloadTable();
        return p;
    }

    private String[] withAll(String[] items) {
        String[] r = new String[items.length + 1];
        r[0] = "All";
        System.arraycopy(items, 0, r, 1, items.length);
        return r;
    }

    private void reloadTable() {
        mModel.setRowCount(0);
        ArrayList<Complaint> list = AppContext.complaints.filter(searchF.getText(),
                (String) statusF.getSelectedItem(), (String) catF.getSelectedItem(),
                (String) priF.getSelectedItem());
        for (Complaint c : list) {
            mModel.addRow(new Object[]{c.getComplaintId(), c.getStudentName(), c.getTitle(),
                c.getCategory(), c.getPriority(), c.getStatus(), c.getExpectedDisplay(), c.getSubmissionDate()});
        }
    }

    private Complaint selected() {
        int r = mTable.getSelectedRow();
        if (r < 0) {
            Theme.error(this, "Pehle table se complaint select karein.");
            return null;
        }
        return AppContext.complaints.searchComplaint((String) mTable.getValueAt(r, 0));
    }

    /** presetStatus: quick button se aaya status (null ho to admin khud chunega). */
    private void updateDialog(Complaint c, String presetStatus) {
        JComboBox<String> status = new JComboBox<String>(Theme.STATUSES);
        status.setSelectedItem(presetStatus != null ? presetStatus : c.getStatus());
        JTextField expected = new JTextField(c.getExpectedDate().equals("-") ? "" : c.getExpectedDate());
        String old = c.getAdminRemarks() == null ? "" : c.getAdminRemarks();
        JTextArea reply = new JTextArea(old, 4, 25);
        reply.setLineWrap(true);
        reply.setWrapStyleWord(true);
        JPanel p = new JPanel(new BorderLayout(0, 6));
        JPanel top = new JPanel(new GridLayout(0, 1, 0, 4));
        top.add(new JLabel(c.getComplaintId() + " - " + c.getTitle()));
        top.add(new JLabel("Status:"));
        top.add(status);
        top.add(new JLabel("Expected completion date (dd-MM-yyyy, jaise 30-11-2026):"));
        top.add(expected);
        top.add(new JLabel("Reply to student:"));
        p.add(top, BorderLayout.NORTH);
        p.add(new JScrollPane(reply), BorderLayout.CENTER);

        int ok = JOptionPane.showConfirmDialog(this, p, "Reply / Update Complaint",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (ok == JOptionPane.OK_OPTION) {
            String exp = expected.getText().trim();
            if (!exp.isEmpty() && !Complaint.isValidDate(exp)) {
                Theme.error(this, "Date ka format dd-MM-yyyy hona chahiye (jaise 30-11-2026).");
                return;
            }
            AppContext.complaints.updateStatus(c.getComplaintId(),
                    (String) status.getSelectedItem(), reply.getText().trim(), exp);
            reloadTable();
            Theme.info(this, "Update save ho gaya. Student ko apne portal par nazar aayega.");
        }
    }

    // ---------- Reports ----------
    private JPanel reportsPanel() {
        final ArrayList<Complaint> all = AppContext.complaints.getAll();
        JPanel p = base("Reports");
        JPanel center = new JPanel(new BorderLayout(0, 14));
        center.setOpaque(false);

        double avg = AppContext.complaints.getAverageRating();
        JPanel cards = new JPanel(new GridLayout(1, 4, 12, 0));
        cards.setOpaque(false);
        cards.setPreferredSize(new Dimension(0, 95));
        cards.add(Theme.statCard("Total Complaints", all.size(), Color.WHITE));
        cards.add(Theme.statCard("Resolved", DashboardManager.countByStatus(all, Complaint.RESOLVED), Theme.GREEN));
        cards.add(Theme.statCard("Overdue", DashboardManager.countOverdue(all), Theme.RED));
        cards.add(Theme.statCard("Avg Rating", avg == 0 ? "-" : String.format("%.1f / 5", avg), Theme.EMERALD_LIGHT));
        center.add(cards, BorderLayout.NORTH);

        int[] sv = new int[Theme.STATUSES.length];
        for (int i = 0; i < sv.length; i++) sv[i] = DashboardManager.countByStatus(all, Theme.STATUSES[i]);
        int[] cv = new int[Theme.CATEGORIES.length];
        for (int i = 0; i < cv.length; i++) cv[i] = DashboardManager.countByCategory(all, Theme.CATEGORIES[i]);
        JPanel charts = new JPanel(new GridLayout(1, 2, 12, 0));
        charts.setOpaque(false);
        charts.add(new BarChartPanel("Complaints by Status", Theme.STATUSES, sv,
                new Color[]{Theme.ORANGE, Theme.BLUE, Theme.GREEN, Theme.RED, Theme.MUTED}));
        charts.add(new BarChartPanel("Complaints by Category", Theme.CATEGORIES, cv,
                new Color[]{Theme.GOLD, Theme.EMERALD_LIGHT, Theme.EMERALD_DARK}));
        center.add(charts, BorderLayout.CENTER);
        p.add(center, BorderLayout.CENTER);

        JButton export = Theme.button("Export Report (.txt)", Theme.GOLD, Theme.NAVY);
        export.addActionListener(e -> {
            try {
                String text = DashboardManager.buildReport(all, AppContext.users.getStudents().size(),
                        AppContext.complaints.getAverageRating(), Theme.STATUSES, Theme.CATEGORIES);
                String path = AppContext.files.saveReport(text);
                Theme.info(this, "Report save ho gayi:\n" + new java.io.File(path).getAbsolutePath());
            } catch (Exception ex) {
                Theme.error(this, "Report save nahi hui: " + ex.getMessage());
            }
        });
        JPanel bp = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bp.setOpaque(false);
        bp.add(export);
        p.add(bp, BorderLayout.SOUTH);
        return p;
    }

    // ---------- Students ----------
    private JPanel studentsPanel() {
        JPanel p = base("Student Records");
        DefaultTableModel m = Theme.model("Student ID", "Name", "Username", "Email", "Department", "Complaints");
        for (Student s : AppContext.users.getStudents()) {
            int n = AppContext.complaints.getByStudent(s.getUsername()).size();
            m.addRow(new Object[]{s.getStudentId(), s.getName(), s.getUsername(),
                s.getEmail(), s.getDepartment(), n});
        }
        p.add(new JScrollPane(Theme.table(m)), BorderLayout.CENTER);
        return p;
    }

    // ---------- Profile ----------
    private JPanel profilePanel() {
        JPanel p = base("Admin Profile");
        JPanel card = new JPanel(new GridLayout(0, 2, 10, 14));
        card.setBackground(Theme.CARD);
        card.setBorder(new EmptyBorder(24, 24, 24, 24));
        String[][] rows = {{"Name", admin.getName()}, {"Admin ID", admin.getAdminId()},
            {"Username", admin.getUsername()}, {"Email", admin.getEmail()}, {"Role", admin.getRole()}};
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
