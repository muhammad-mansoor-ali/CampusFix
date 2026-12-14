package campusfix.gui;

import java.awt.*;
import javax.swing.*;

/** Simple horizontal bar chart (paintComponent + fillRect). */
public class BarChartPanel extends JPanel {

    private static final long serialVersionUID = 1L;
    private final String title;
    private final String[] labels;
    private final int[] values;
    private final Color[] colors;

    public BarChartPanel(String title, String[] labels, int[] values, Color[] colors) {
        this.title = title;
        this.labels = labels;
        this.values = values;
        this.colors = colors;
        setBackground(Theme.CARD);
        setPreferredSize(new Dimension(300, 240));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("SansSerif", Font.BOLD, 15));
        g2.drawString(title, 16, 28);

        int max = 1;
        for (int v : values) max = Math.max(max, v);
        int labelW = 150, left = 16, top = 48;
        int rowH = Math.max(22, (getHeight() - top - 12) / labels.length);
        int barMax = getWidth() - labelW - left - 50;
        g2.setFont(new Font("SansSerif", Font.PLAIN, 12));
        for (int i = 0; i < labels.length; i++) {
            int y = top + i * rowH;
            g2.setColor(Theme.MUTED);
            g2.drawString(labels[i], left, y + 15);
            int w = values[i] * barMax / max;
            g2.setColor(colors[i % colors.length]);
            g2.fillRect(left + labelW, y + 3, Math.max(w, 2), rowH - 10);
            g2.setColor(Theme.TEXT);
            g2.drawString(String.valueOf(values[i]), left + labelW + Math.max(w, 2) + 8, y + 15);
        }
        g2.dispose();
    }
}
