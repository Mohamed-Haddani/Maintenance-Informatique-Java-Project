package ui.panels;

import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Color;
import java.util.Map;

public class BarChartPanel extends JPanel {

    private Map<String, Integer> data;

    public BarChartPanel(Map<String, Integer> data) {
        this.data = data;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (data == null || data.isEmpty()) return;

        int width = getWidth();
        int height = getHeight();
        int barWidth = width / (data.size() * 2);

        int max = data.values().stream().max(Integer::compare).orElse(1);

        int x = 50;
        for (String key : data.keySet()) {
            int value = data.get(key);
            int barHeight = (int) ((double) value / max * (height - 100));

            g.setColor(Color.BLUE);
            g.fillRect(x, height - barHeight - 50, barWidth, barHeight);

            g.setColor(Color.BLACK);
            g.drawString(key, x, height - 30);
            g.drawString(String.valueOf(value), x, height - barHeight - 60);

            x += barWidth * 2;
        }
    }
}
