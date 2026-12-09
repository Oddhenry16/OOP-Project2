import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.IOException;

/**
 * Main Swing GUI and CLI entry point for the Student Habit & Speed-Bridge Tracker.
 * Supports command-line arguments: [filename] [--report]
 *
 * @author Your Name
 * @version 2026-12-09
 */
public class HabitTrackerApp extends JFrame {
    private dataExtracter extracter;

    // 10 Swing GUI Components: JTabbedPane, JLabel, JTextField, JRadioButton,
    // JSlider, JComboBox, JCheckBox, JTextArea, JButton, JTable
    private JTextField dateField, timeField, sleepField, hwField, screenField, mineField;
    private JRadioButton standardRadio, restRadio;
    private JSlider noiseSlider;
    private JComboBox<String> whereCombo;
    private JCheckBox foodCheck, preMineCheck;
    private JTextArea reportArea;
    private DefaultTableModel tableModel;
    private grapghs chartPanel;

    /**
     * Constructs and displays the GUI window.
     *
     * @param filename data file path (defaults to "oop data.txt")
     */
    public HabitTrackerApp(String filename) {
        this.extracter = new dataExtracter(filename);
        setTitle("CS 205 Student Habit & Minecraft Speed-Bridge Tracker");
        setSize(950, 640);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        buildGUI();
        refreshViews();
    }

    private void buildGUI() {
        JTabbedPane tabs = new JTabbedPane();

        // TAB 1: Log New Run
        JPanel form = new JPanel(new GridLayout(11, 2, 8, 8));
        form.setBorder(BorderFactory.createEmptyBorder(12, 16, 12, 16));

        dateField = new JTextField("12/09/2026");
        timeField = new JTextField("10:15");

        standardRadio = new JRadioButton("Standard Session", true);
        restRadio = new JRadioButton("Rest Day (Co-op)");
        ButtonGroup bg = new ButtonGroup();
        bg.add(standardRadio);
        bg.add(restRadio);
        JPanel radioPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        radioPanel.add(standardRadio);
        radioPanel.add(restRadio);

        sleepField = new JTextField("7");
        hwField = new JTextField("1.5");
        screenField = new JTextField("3.5");
        mineField = new JTextField("11.50");

        noiseSlider = new JSlider(30, 80, 42);
        noiseSlider.setMajorTickSpacing(10);
        noiseSlider.setPaintTicks(true);
        noiseSlider.setPaintLabels(true);

        String[] locations = {"dorm", "library", "home", "lounge"};
        whereCombo = new JComboBox<>(locations);
        whereCombo.setEditable(true);

        foodCheck = new JCheckBox("Eating While Playing", false);
        preMineCheck = new JCheckBox("Warmed Up in Minecraft (Pre-Mine)", true);

        JButton saveBtn = new JButton("Save Run to File");
        saveBtn.addActionListener(e -> saveEntry());

        form.add(new JLabel("Date (MM/DD/YYYY):")); form.add(dateField);
        form.add(new JLabel("Time Run Finished (HH:MM):")); form.add(timeField);
        form.add(new JLabel("Session Type:")); form.add(radioPanel);
        form.add(new JLabel("Sleep Hours (0-24):")); form.add(sleepField);
        form.add(new JLabel("Homework Hours (0-24):")); form.add(hwField);
        form.add(new JLabel("Screen Time Hours (0-24):")); form.add(screenField);
        form.add(new JLabel("Speed-Bridge Time (sec):")); form.add(mineField);
        form.add(new JLabel("Noise Level (dB):")); form.add(noiseSlider);
        form.add(new JLabel("Location (Where):")); form.add(whereCombo);
        form.add(new JLabel("Food Status:")); form.add(foodCheck);
        form.add(new JLabel("Pre-Mine Warm-Up:")); form.add(preMineCheck);

        JPanel entryTab = new JPanel(new BorderLayout());
        entryTab.add(form, BorderLayout.CENTER);
        entryTab.add(saveBtn, BorderLayout.SOUTH);

        // TAB 2: Data Table
        String[] cols = {"Type", "Where", "Sleep", "Homework", "Screen", "Bridge (s)", "Noise", "Food", "PreMine", "Score"};
        tableModel = new DefaultTableModel(cols, 0);
        JTable table = new JTable(tableModel);

        // TAB 3: Analysis & Visual
        reportArea = new JTextArea(12, 45);
        reportArea.setEditable(false);
        reportArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        chartPanel = new grapghs(extracter.getSortedByDate());

        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT,
                new JScrollPane(reportArea), chartPanel);
        split.setDividerLocation(250);

        tabs.addTab("Log Run", entryTab);
        tabs.addTab("Data Table", new JScrollPane(table));
        tabs.addTab("Analysis & Visual", split);

        add(tabs);
    }

    private void saveEntry() {
        try {
            String date = dateField.getText().trim();
            String time = timeField.getText().trim();
            if (date.isEmpty() || time.isEmpty()) {
                throw new InvalidHabitDataException("Date and Time cannot be blank.");
            }

            int sleep = Integer.parseInt(sleepField.getText().trim());
            double hw = Double.parseDouble(hwField.getText().trim());
            double screen = Double.parseDouble(screenField.getText().trim());
            double mine = Double.parseDouble(mineField.getText().trim());
            int noise = noiseSlider.getValue();
            String where = String.valueOf(whereCombo.getSelectedItem());
            boolean food = foodCheck.isSelected();
            boolean preMine = preMineCheck.isSelected();

            ActivityLog log = standardRadio.isSelected()
                    ? new fullSet(noise, sleep, hw, screen, mine, food, preMine, where)
                    : new WeekendMineSet(noise, sleep, hw, screen, mine, food, preMine, where, true);

            extracter.appendRecord(date, time, log);
            refreshViews();
            JOptionPane.showMessageDialog(this, "Speed-bridge run saved to file!");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Please enter valid numbers for sleep, homework, screen time, and bridge time.",
                    "Input Error", JOptionPane.ERROR_MESSAGE);
        } catch (InvalidHabitDataException | IOException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Validation / File Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void refreshViews() {
        tableModel.setRowCount(0);
        // Enhanced for-each loop + Polymorphism
        for (ActivityLog r : extracter.getAllRecords()) {
            tableModel.addRow(new Object[]{
                    r.getSessionType(), r.getWhere(), r.getSleep(), r.getHomework(),
                    r.getScreenTime(), r.getMineTime(), r.getNoise(),
                    r.getFood(), r.getPreMine(),
                    String.format("%.1f", r.calculateBalanceScore())
            });
        }
        reportArea.setText(HabitAnalyzer.buildReport(extracter));
        chartPanel.setDailyData(extracter.getSortedByDate());
    }

    /**
     * Application entry point supporting optional command-line arguments.
     *
     * @param args args[0] = filename (optional), args[1] = "--report" for console output
     */
    public static void main(String[] args) {
        String filename = (args.length > 0) ? args[0] : "oop data.txt";
        boolean reportOnly = (args.length > 1 && args[1].equalsIgnoreCase("--report"));

        if (reportOnly) {
            dataExtracter ext = new dataExtracter(filename);
            System.out.println(HabitAnalyzer.buildReport(ext));
            return;
        }

        SwingUtilities.invokeLater(() -> new HabitTrackerApp(filename).setVisible(true));
    }
}