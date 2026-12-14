package campusfix.gui;

import campusfix.model.Complaint;
import java.awt.*;
import java.io.File;
import javax.swing.*;

/** Complaint ki poori details (aur image agar ho) dikhata hai. */
public class ComplaintDetailsDialog extends JDialog {

    public ComplaintDetailsDialog(Window parent, Complaint c) {
        super(parent, "Complaint " + c.getComplaintId(), ModalityType.APPLICATION_MODAL);
        setSize(560, 700);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout(10, 10));

        JTextArea area = new JTextArea(c.getComplaintDetails());
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setFont(new Font("SansSerif", Font.PLAIN, 13));
        area.setMargin(new Insets(10, 10, 10, 10));
        add(new JScrollPane(area), BorderLayout.CENTER);

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setBackground(Theme.BG);
        String path = c.getImagePath();
        if (path != null && !path.isEmpty() && new File(path).exists()) {
            ImageIcon icon = new ImageIcon(path);
            if (icon.getIconWidth() > 0) {
                int w = Math.min(300, icon.getIconWidth());
                int h = icon.getIconHeight() * w / icon.getIconWidth();
                Image scaled = icon.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
                JLabel img = new JLabel(new ImageIcon(scaled), SwingConstants.CENTER);
                bottom.add(img, BorderLayout.CENTER);
            }
        }
        JButton close = Theme.button("Close", Theme.EMERALD_DARK, Color.WHITE);
        close.addActionListener(e -> dispose());
        JPanel cp = new JPanel();
        cp.setOpaque(false);
        cp.add(close);
        bottom.add(cp, BorderLayout.SOUTH);
        add(bottom, BorderLayout.SOUTH);
    }
}
