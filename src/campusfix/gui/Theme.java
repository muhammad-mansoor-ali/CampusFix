package campusfix.gui;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

/** Emerald Black theme: colors, fonts aur chhote helper methods (sab screens ka common look). */
public class Theme {

    // ---- Palette (emerald + black) ----
    public static final Color BG = new Color(0x07120E);          // main background
    public static final Color NAVY = new Color(0x040B08);        // sidebar (naam purana, rang naya)
    public static final Color NAVY_LIGHT = new Color(0x12312A);  // borders / secondary buttons
    public static final Color CARD = new Color(0x0D1F19);        // cards
    public static final Color EMERALD_DARK = new Color(0x047857);// banner / primary buttons
    public static final Color GOLD = new Color(0x10B981);        // emerald accent (naam purana)
    public static final Color EMERALD_LIGHT = new Color(0x34D399);
    public static final Color TEXT = new Color(0xE6F4EE);
    public static final Color MUTED = new Color(0x8FB3A5);
    public static final Color GREEN = new Color(0x3ED598);
    public static final Color RED = new Color(0xF0605D);
    public static final Color BLUE = new Color(0x5B9BFF);
    public static final Color ORANGE = new Color(0xF5A83D);

    public static final String[] CATEGORIES = {"AC / Cooling", "Electrical", "IT / Computer Lab",
        "Projector / Multimedia", "Furniture", "Washroom", "Other"};
    public static final String[] PRIORITIES = {"Low", "Medium", "High"};
    public static final String[] STATUSES = {"Pending", "In Progress", "Resolved", "Rejected", "Cancelled"};

    /** Swing ke default colors dark kar deta hai (text fields, combo, dialogs sab ke liye). */
    public static void install() {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception e) {
            // default look chalega
        }
        Color field = new Color(0x10261F);
        Font f = new Font("SansSerif", Font.PLAIN, 13);
        Object[] keys = {"Panel.background", BG, "Label.foreground", TEXT, "Label.font", f,
            "OptionPane.background", BG, "OptionPane.messageForeground", TEXT,
            "OptionPane.messageFont", f, "OptionPane.buttonFont", f,
            "TextField.background", field, "TextField.foreground", TEXT,
            "TextField.caretForeground", TEXT, "TextField.selectionBackground", EMERALD_DARK,
            "TextField.selectionForeground", Color.WHITE,
            "PasswordField.background", field, "PasswordField.foreground", TEXT,
            "PasswordField.caretForeground", TEXT,
            "TextArea.background", field, "TextArea.foreground", TEXT,
            "TextArea.caretForeground", TEXT, "TextArea.selectionBackground", EMERALD_DARK,
            "ComboBox.background", field, "ComboBox.foreground", TEXT,
            "ComboBox.selectionBackground", EMERALD_DARK, "ComboBox.selectionForeground", Color.WHITE,
            "ComboBox.buttonBackground", NAVY_LIGHT, "ComboBox.buttonDarkShadow", NAVY_LIGHT,
            "ComboBox.buttonHighlight", NAVY_LIGHT, "ComboBox.buttonShadow", NAVY_LIGHT,
            "List.background", field, "List.foreground", TEXT,
            "List.selectionBackground", EMERALD_DARK, "List.selectionForeground", Color.WHITE,
            "ScrollPane.background", BG, "Viewport.background", BG,
            "ScrollBar.background", BG, "ScrollBar.thumb", NAVY_LIGHT, "ScrollBar.track", BG,
            "ScrollBar.thumbShadow", NAVY_LIGHT, "ScrollBar.thumbHighlight", NAVY_LIGHT,
            "ScrollBar.thumbDarkShadow", NAVY_LIGHT,
            "Button.background", NAVY_LIGHT, "Button.foreground", TEXT,
            "ToolTip.background", CARD, "ToolTip.foreground", TEXT,
            "TextField.border", BorderFactory.createCompoundBorder(
                new LineBorder(NAVY_LIGHT), new EmptyBorder(6, 8, 6, 8)),
            "PasswordField.border", BorderFactory.createCompoundBorder(
                new LineBorder(NAVY_LIGHT), new EmptyBorder(6, 8, 6, 8)),
            "ScrollPane.border", new LineBorder(NAVY_LIGHT),
            "TextArea.border", new EmptyBorder(6, 8, 6, 8)};
        for (int i = 0; i < keys.length; i += 2) {
            UIManager.put((String) keys[i], keys[i + 1]);
        }
    }

    public static JButton button(String text, Color bg, Color fg) {
        JButton b = new JButton(text);
        b.setBackground(bg);
        b.setForeground(fg);
        b.setFont(new Font("SansSerif", Font.BOLD, 13));
        b.setFocusPainted(false);
        b.setOpaque(true);
        b.setContentAreaFilled(true);
        b.setBorderPainted(false);
        b.setBorder(new EmptyBorder(9, 18, 9, 18));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    public static JButton navButton(String text) {
        JButton b = button(text, NAVY, TEXT);
        b.setHorizontalAlignment(SwingConstants.LEFT);
        b.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        b.setBorder(new EmptyBorder(10, 20, 10, 10));
        return b;
    }

    /** Selected page ka sidebar button emerald, baqi normal. */
    public static void highlight(JButton selected, java.util.Collection<JButton> all) {
        for (JButton b : all) {
            boolean on = (b == selected);
            b.setBackground(on ? GOLD : NAVY);
            b.setForeground(on ? NAVY : TEXT);
        }
    }

    public static JLabel heading(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("SansSerif", Font.BOLD, 24));
        l.setForeground(Color.WHITE);
        return l;
    }

    public static JLabel label(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("SansSerif", Font.PLAIN, 13));
        l.setForeground(TEXT);
        return l;
    }

    /** Gol avatar: naam ka pehla harf (paintComponent override + fillOval). */
    public static class Avatar extends JPanel {
        private static final long serialVersionUID = 1L;
        private final String letter;
        private final Color fill;

        public Avatar(String letter, int size, Color fill) {
            this.letter = letter.toUpperCase();
            this.fill = fill;
            setPreferredSize(new Dimension(size, size));
            setMinimumSize(new Dimension(size, size));
            setMaximumSize(new Dimension(size, size));
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            g2.setColor(fill);
            g2.fillOval(0, 0, getWidth() - 1, getHeight() - 1);
            g2.setColor(NAVY);
            g2.setFont(new Font("SansSerif", Font.BOLD, getWidth() / 2));
            FontMetrics fm = g2.getFontMetrics();
            int x = (getWidth() - fm.stringWidth(letter)) / 2;
            int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
            g2.drawString(letter, x, y);
            g2.dispose();
        }
    }

    /** Dashboard ka upar wala bara welcome banner. */
    public static JPanel banner(String title, String subtitle, String initial) {
        JPanel p = new JPanel(new BorderLayout(14, 0));
        p.setBackground(EMERALD_DARK);
        p.setBorder(new EmptyBorder(18, 22, 18, 22));
        JPanel text = new JPanel(new GridLayout(2, 1, 0, 2));
        text.setOpaque(false);
        JLabel t = new JLabel(title);
        t.setFont(new Font("SansSerif", Font.BOLD, 24));
        t.setForeground(Color.WHITE);
        JLabel s = new JLabel(subtitle);
        s.setFont(new Font("SansSerif", Font.PLAIN, 13));
        s.setForeground(new Color(0xC6F1DF));
        text.add(t);
        text.add(s);
        p.add(text, BorderLayout.CENTER);
        JPanel av = new JPanel(new GridBagLayout()); // avatar ko gol rakhne ke liye
        av.setOpaque(false);
        av.add(new Avatar(initial, 52, EMERALD_LIGHT));
        p.add(av, BorderLayout.EAST);
        return p;
    }

    /** Dashboard ka stat card (number + title, side par rang ki patti). */
    public static JPanel statCard(String title, int value, Color accent) {
        return statCard(title, String.valueOf(value), accent);
    }

    public static JPanel statCard(String title, String value, Color accent) {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(CARD);
        p.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 5, 0, 0, accent),
                new EmptyBorder(14, 16, 14, 16)));
        JLabel num = new JLabel(value);
        num.setFont(new Font("SansSerif", Font.BOLD, 32));
        num.setForeground(accent);
        JLabel t = new JLabel(title);
        t.setFont(new Font("SansSerif", Font.PLAIN, 13));
        t.setForeground(MUTED);
        p.add(num, BorderLayout.CENTER);
        p.add(t, BorderLayout.SOUTH);
        return p;
    }

    public static DefaultTableModel model(String... cols) {
        return new DefaultTableModel(cols, 0) {
            private static final long serialVersionUID = 1L;
            @Override
            public boolean isCellEditable(int r, int c) { return false; }
        };
    }

    /** Dark table: alternate rows, status/priority ka rang. */
    public static JTable table(DefaultTableModel m) {
        JTable t = new JTable(m);
        t.setRowHeight(32);
        t.setFont(new Font("SansSerif", Font.PLAIN, 13));
        t.setBackground(CARD);
        t.setForeground(TEXT);
        t.setSelectionBackground(EMERALD_DARK);
        t.setSelectionForeground(Color.WHITE);
        t.setShowGrid(false);
        t.setIntercellSpacing(new Dimension(0, 0));
        t.setFillsViewportHeight(true);
        t.getTableHeader().setBackground(EMERALD_DARK);
        t.getTableHeader().setForeground(Color.WHITE);
        t.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));
        t.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            private static final long serialVersionUID = 1L;
            @Override
            public Component getTableCellRendererComponent(JTable tb, Object v, boolean sel,
                    boolean foc, int row, int col) {
                super.getTableCellRendererComponent(tb, v, sel, foc, row, col);
                setBorder(new EmptyBorder(0, 10, 0, 10));
                String name = tb.getColumnName(col);
                String val = (v == null) ? "" : v.toString();
                if (sel) {
                    setBackground(EMERALD_DARK);
                    setForeground(Color.WHITE);
                } else {
                    setBackground(row % 2 == 0 ? CARD : new Color(0x0A1914));
                    setForeground(TEXT);
                    if (name.equals("Expected By") && val.contains("OVERDUE")) {
                        setForeground(RED);
                    } else if (name.equals("Status")) {
                        setForeground(statusColor(val));
                    } else if (name.equals("Priority")) {
                        setForeground(val.equals("High") ? RED : val.equals("Medium") ? ORANGE : GREEN);
                    }
                }
                return this;
            }
        });
        return t;
    }

    public static Color statusColor(String status) {
        if (status.equals("Pending")) return ORANGE;
        if (status.equals("In Progress")) return BLUE;
        if (status.equals("Resolved")) return GREEN;
        return RED;
    }

    public static void error(Component parent, String msg) {
        JOptionPane.showMessageDialog(parent, msg, "Error", JOptionPane.ERROR_MESSAGE);
    }

    public static void info(Component parent, String msg) {
        JOptionPane.showMessageDialog(parent, msg, "CampusFix", JOptionPane.INFORMATION_MESSAGE);
    }
}
