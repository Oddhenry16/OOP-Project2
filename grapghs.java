import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

/**
 * Custom JPanel that draws a daily bar chart comparing average Sleep Hours
 * and average Speed-Bridge Time (seconds) per date. Displays an error message if no data exists.
 *
 * @author Your Name
 * @version 2026-12-09
 */
public class grapghs extends JPanel {
    private TreeMap<String, ArrayList<ActivityLog>> dailyData;

    /**
     * Constructs the chart panel with date-grouped records.
     *
     * @param dailyData TreeMap mapping each date to its list of ActivityLog runs
     */
    public grapghs(TreeMap<String, ArrayList<ActivityLog>> dailyData) {
        this.dailyData = dailyData;
        setBackground(new Color(245, 247, 250));
    }

    /**
     * Updates the chart dataset and repaints.
     *
     * @param dailyData updated TreeMap of daily records
     */
    public void setDailyData(TreeMap<String, ArrayList<ActivityLog>> dailyData) {
        this.dailyData = dailyData;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Required error message instead of drawing when data is missing
        if (dailyData == null || dailyData.isEmpty()) {
            g2.setColor(new Color(185, 28, 28));
            g2.setFont(new Font("SansSerif", Font.BOLD, 18));
            g2.drawString("Error: No data found in file. Add entries to view the chart.", 40, 110);
            return;
        }

        // Heading
        g2.setColor(new Color(30, 41, 59));
        g2.setFont(new Font("SansSerif", Font.BOLD, 18));
        g2.drawString("Daily Average Sleep (Blue) vs. Speed-Bridge Time in Seconds (Green)", 40, 32);

        // Legend
        g2.setFont(new Font("SansSerif", Font.PLAIN, 12));
        g2.setColor(new Color(37, 99, 235));
        g2.fillRect(40, 44, 12, 12);
        g2.setColor(Color.DARK_GRAY);
        g2.drawString("Avg Sleep (hrs)", 58, 55);

        g2.setColor(new Color(22, 163, 74));
        g2.fillRect(170, 44, 12, 12);
        g2.setColor(Color.DARK_GRAY);
        g2.drawString("Avg Bridge Time (sec)", 188, 55);

        int leftMargin = 50;
        int bottomY = getHeight() - 45;
        int chartHeight = getHeight() - 115;
        int count = dailyData.size();
        int groupWidth = Math.max(36, (getWidth() - 90) / count);
        int barWidth = Math.max(8, groupWidth / 3);

        // Axes
        g2.setColor(Color.GRAY);
        g2.drawLine(leftMargin, 70, leftMargin, bottomY);
        g2.drawLine(leftMargin, bottomY, getWidth() - 30, bottomY);

        int index = 0;
        for (Map.Entry<String, ArrayList<ActivityLog>> entry : dailyData.entrySet()) {
            ArrayList<ActivityLog> runs = entry.getValue();
            double avgSleep = runs.stream().mapToInt(ActivityLog::getSleep).average().orElse(0);
            double avgBridge = runs.stream().mapToDouble(ActivityLog::getMineTime).average().orElse(0);

            int x = leftMargin + 10 + index * groupWidth;
            int sleepH = (int) ((Math.min(avgSleep, 20.0) / 20.0) * chartHeight);
            int bridgeH = (int) ((Math.min(avgBridge, 20.0) / 20.0) * chartHeight);

            g2.setColor(new Color(37, 99, 235));
            g2.fillRect(x, bottomY - sleepH, barWidth, sleepH);

            g2.setColor(new Color(22, 163, 74));
            g2.fillRect(x + barWidth + 2, bottomY - bridgeH, barWidth, bridgeH);

            // Date label (MM/DD)
            g2.setColor(Color.DARK_GRAY);
            g2.setFont(new Font("SansSerif", Font.PLAIN, 10));
            String shortDate = entry.getKey().length() >= 5 ? entry.getKey().substring(0, 5) : entry.getKey();
            g2.drawString(shortDate, x, bottomY + 15);
            index++;
        }
    }
}