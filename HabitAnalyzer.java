/*
 * DATA TREND OBSERVATION:
 * Across the 15 days of speed-bridging runs, getting 7+ hours of sleep, warming up in
 * Minecraft beforehand (preMine = true), and playing in quieter environments strongly
 * correlate with faster speed-bridge times (lower mineTime in seconds). Quiet library
 * sessions produced the fastest average bridge times (~10.91 sec), whereas low-sleep,
 * noisy dorm sessions without warm-up produced the slowest times (~14-17 sec).
 */
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Calculates averages, best/worst sessions, correlations, and category groupings.
 *
 * @author Your Name
 * @version 2026-12-09
 */
public class HabitAnalyzer {

    /**
     * METHOD OVERLOADING (1 of 2): Calculates average polymorphic performance score.
     *
     * @param records list of ActivityLog entries
     * @return average score
     */
    public static double getAverage(List<ActivityLog> records) {
        return records.stream()
                .mapToDouble(ActivityLog::calculateBalanceScore)
                .average()
                .orElse(0.0);
    }

    /**
     * METHOD OVERLOADING (2 of 2): Calculates average of a chosen numeric field.
     *
     * @param records list of ActivityLog entries
     * @param field   "sleep", "homework", "screentime", "minetime", or "noise"
     * @return average of that field
     */
    public static double getAverage(List<ActivityLog> records, String field) {
        switch (field.toLowerCase()) {
            case "sleep":
                return records.stream().mapToInt(ActivityLog::getSleep).average().orElse(0.0);
            case "homework":
                return records.stream().mapToDouble(ActivityLog::getHomework).average().orElse(0.0);
            case "screentime":
                return records.stream().mapToDouble(ActivityLog::getScreenTime).average().orElse(0.0);
            case "minetime":
                return records.stream().mapToDouble(ActivityLog::getMineTime).average().orElse(0.0);
            case "noise":
                return records.stream().mapToInt(ActivityLog::getNoise).average().orElse(0.0);
            default:
                return getAverage(records);
        }
    }

    /**
     * Finds the highest-scoring session using Streams.
     *
     * @param records list of ActivityLog entries
     * @return best ActivityLog session, or null if empty
     */
    public static ActivityLog getBestSession(List<ActivityLog> records) {
        return records.stream()
                .max(Comparator.comparingDouble(ActivityLog::calculateBalanceScore))
                .orElse(null);
    }

    /**
     * Finds the lowest-scoring session using Streams.
     *
     * @param records list of ActivityLog entries
     * @return worst ActivityLog session, or null if empty
     */
    public static ActivityLog getWorstSession(List<ActivityLog> records) {
        return records.stream()
                .min(Comparator.comparingDouble(ActivityLog::calculateBalanceScore))
                .orElse(null);
    }

    /**
     * Calculates Pearson correlation coefficient between two numeric arrays.
     *
     * @param x first variable values
     * @param y second variable values
     * @return correlation r between -1.0 and 1.0
     */
    public static double correlation(double[] x, double[] y) {
        int n = x.length;
        if (n < 2) return 0.0;
        double sumX = 0, sumY = 0, sumXY = 0, sumX2 = 0, sumY2 = 0;
        for (int i = 0; i < n; i++) {
            sumX += x[i];
            sumY += y[i];
            sumXY += x[i] * y[i];
            sumX2 += x[i] * x[i];
            sumY2 += y[i] * y[i];
        }
        double num = (n * sumXY) - (sumX * sumY);
        double den = Math.sqrt((n * sumX2 - sumX * sumX) * (n * sumY2 - sumY * sumY));
        return (den == 0) ? 0.0 : num / den;
    }

    /**
     * Groups records by location ("where") and calculates average speed-bridge time.
     * HashMap is the right choice for fast key-value lookup by location name.
     *
     * @param records list of ActivityLog entries
     * @return HashMap of location to average speed-bridge time in seconds
     */
    public static HashMap<String, Double> avgMineTimeByLocation(List<ActivityLog> records) {
        Map<String, Double> grouped = records.stream()
                .collect(Collectors.groupingBy(
                        ActivityLog::getWhere,
                        Collectors.averagingDouble(ActivityLog::getMineTime)
                ));
        return new HashMap<>(grouped);
    }

    /**
     * Builds the full statistical summary report.
     *
     * @param ext populated dataExtracter instance
     * @return formatted report string
     */
    public static String buildReport(dataExtracter ext) {
        List<ActivityLog> list = ext.getAllRecords();
        if (list.isEmpty()) return "No data found in file.";

        double[] sleep = new double[list.size()];
        double[] hw = new double[list.size()];
        double[] bridgeTime = new double[list.size()];
        double[] noise = new double[list.size()];

        for (int i = 0; i < list.size(); i++) {
            ActivityLog r = list.get(i);
            sleep[i] = r.getSleep();
            hw[i] = r.getHomework();
            bridgeTime[i] = r.getMineTime();
            noise[i] = r.getNoise();
        }

        ActivityLog best = getBestSession(list);
        ActivityLog worst = getWorstSession(list);
        long warmedUpCount = list.stream().filter(ActivityLog::getPreMine).count();

        StringBuilder sb = new StringBuilder();
        sb.append("=== STUDENT HABIT & SPEED-BRIDGE ANALYSIS REPORT ===\n");
        sb.append(String.format("Total Runs: %d across %d days (%s to %s)\n",
                list.size(), ext.getChronologicalDates().size(),
                ext.getChronologicalDates().first(), ext.getChronologicalDates().last()));
        sb.append("Locations Visited: ").append(ext.getUniqueLocations()).append("\n");
        sb.append(String.format("Warmed Up Beforehand (preMine): %d / %d runs\n\n", warmedUpCount, list.size()));

        sb.append("--- Averages ---\n");
        sb.append(String.format("Average Sleep:       %.2f hrs\n", getAverage(list, "sleep")));
        sb.append(String.format("Average Homework:    %.2f hrs\n", getAverage(list, "homework")));
        sb.append(String.format("Average Screen Time: %.2f hrs\n", getAverage(list, "screentime")));
        sb.append(String.format("Average Bridge Time: %.2f sec (lower is faster)\n", getAverage(list, "minetime")));
        sb.append(String.format("Average Score:       %.2f / 100\n\n", getAverage(list)));

        sb.append("--- Best & Worst Runs ---\n");
        sb.append(String.format("Best:  [%s] Where=%s, Sleep=%d, Bridge=%.2fs -> Score: %.1f\n",
                best.getSessionType(), best.getWhere(), best.getSleep(),
                best.getMineTime(), best.calculateBalanceScore()));
        sb.append(String.format("Worst: [%s] Where=%s, Sleep=%d, Bridge=%.2fs -> Score: %.1f\n\n",
                worst.getSessionType(), worst.getWhere(), worst.getSleep(),
                worst.getMineTime(), worst.calculateBalanceScore()));

        sb.append("--- Correlations (Pearson r) ---\n");
        sb.append(String.format("1. Sleep vs. Bridge Time:    r = %.3f (negative = more sleep, faster bridge)\n", correlation(sleep, bridgeTime)));
        sb.append(String.format("2. Noise vs. Bridge Time:    r = %.3f (positive = louder room, slower bridge)\n", correlation(noise, bridgeTime)));
        sb.append(String.format("3. Homework vs. Bridge Time: r = %.3f\n\n", correlation(hw, bridgeTime)));

        sb.append("--- Average Speed-Bridge Time by Location ---\n");
        avgMineTimeByLocation(list).forEach((loc, avg) ->
                sb.append(String.format("  %-10s : %.2f sec\n", loc, avg)));

        return sb.toString();
    }
}