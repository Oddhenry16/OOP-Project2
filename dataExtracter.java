import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.InputMismatchException;
import java.util.Iterator;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.TreeSet;

/**
 * Reads, stores, queries, and appends student habit records from "oop data.txt".
 *
 * @author Your Name
 * @version 2026-12-09
 */
public class dataExtracter {
    private static final String DEFAULT_FILE = "oop data.txt";

    // HashMap is the right choice for O(1) instant lookup by a unique "date time" key.
    private HashMap<String, ActivityLog> finder;

    // TreeMap is the right choice to group multiple runs per day while keeping dates sorted.
    private TreeMap<String, ArrayList<ActivityLog>> sortedByDate;

    // HashSet is the right choice to store unique locations ("where") without duplicates
    // when ordering does not matter.
    private HashSet<String> uniqueLocations;

    // TreeSet is the right choice to store unique dates in chronological (sorted) order.
    private TreeSet<String> chronologicalDates;

    private ArrayList<ActivityLog> allRecords;
    private String filename;

    /**
     * Default constructor loading from "oop data.txt".
     */
    public dataExtracter() {
        this(DEFAULT_FILE);
    }

    /**
     * Overloaded constructor allowing a custom filename from command-line arguments.
     *
     * @param filename path to the data file
     */
    public dataExtracter(String filename) {
        this.filename = filename;
        this.finder = new HashMap<>();
        this.sortedByDate = new TreeMap<>();
        this.uniqueLocations = new HashSet<>();
        this.chronologicalDates = new TreeSet<>();
        this.allRecords = new ArrayList<>();
        loadData();
    }

    /**
     * Reads the data file in one pass and populates all collections safely.
     */
    public void loadData() {
        finder.clear();
        sortedByDate.clear();
        uniqueLocations.clear();
        chronologicalDates.clear();
        allRecords.clear();

        try (Scanner file = new Scanner(new File(filename))) {
            for (int i = 0; i < 10 && file.hasNext(); i++) {
                file.next(); // Skip the 10 header tokens
            }

            while (file.hasNext()) {
                try {
                    String timeString = file.next();
                    int timeTested = Integer.parseInt(timeString.replace(":", ""));
                    double homework = file.nextDouble();
                    double screenTime = file.nextDouble();
                    boolean food = file.nextBoolean();
                    String where = file.next();
                    String date = file.next();
                    int noise = file.nextInt();
                    boolean preMine = file.nextBoolean();
                    int sleep = file.nextInt();
                    double mineTime = file.nextDouble();

                    // Polymorphism: store subclass instances under ActivityLog reference
                    ActivityLog entry = (sleep >= 8)
                            ? new WeekendMineSet(noise, sleep, homework, screenTime,
                                    mineTime, food, preMine, where, true)
                            : new fullSet(noise, sleep, homework, screenTime,
                                    mineTime, food, preMine, where);

                    finder.put(date + " " + timeTested, entry);
                    sortedByDate.putIfAbsent(date, new ArrayList<>());
                    sortedByDate.get(date).add(entry);
                    uniqueLocations.add(where);
                    chronologicalDates.add(date);
                    allRecords.add(entry);

                } catch (InputMismatchException | NumberFormatException | InvalidHabitDataException e) {
                    System.err.println("Skipping invalid row: " + e.getMessage());
                    if (file.hasNextLine()) {
                        file.nextLine();
                    }
                }
            }
        } catch (FileNotFoundException e) {
            System.err.println("File not found: " + filename);
        }
    }

    /**
     * Appends a new session entry to the data file and refreshes collections.
     *
     * @param date       date string (e.g., "12/09/2026")
     * @param timeString time when the run finished (e.g., "9:30")
     * @param record     ActivityLog subclass object to write
     * @throws IOException if writing fails
     */
    public void appendRecord(String date, String timeString, ActivityLog record) throws IOException {
        try (PrintWriter out = new PrintWriter(new FileWriter(filename, true))) {
            out.printf("%n%s\t%.2f\t%.2f\t%b\t%s\t%s\t%d\t%b\t%d\t%.2f",
                    timeString, record.getHomework(), record.getScreenTime(),
                    record.getFood(), record.getWhere(), date,
                    record.getNoise(), record.getPreMine(),
                    record.getSleep(), record.getMineTime());
        }
        loadData();
    }

    /**
     * METHOD OVERLOADING (1 of 2): Finds all sessions on a given date.
     *
     * @param searchDate date string to search
     * @return list of matching ActivityLog objects
     */
    public ArrayList<ActivityLog> find(String searchDate) {
        return sortedByDate.getOrDefault(searchDate, new ArrayList<>());
    }

    /**
     * METHOD OVERLOADING (2 of 2): Finds a specific session by date and time.
     *
     * @param searchDate date string to search
     * @param searchTime time string (e.g., "9:00" or "900")
     * @return matching ActivityLog, or null if not found
     */
    public ActivityLog find(String searchDate, String searchTime) {
        String cleanTime = searchTime.replace(":", "");
        return finder.get(searchDate + " " + cleanTime);
    }

    /**
     * Console lookup by date using an Iterator.
     */
    public void findByDate() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the date (e.g., 12/09/2026): ");
        String searchDate = input.next();
        ArrayList<ActivityLog> runs = find(searchDate);

        if (!runs.isEmpty()) {
            Iterator<ActivityLog> it = runs.iterator();
            int count = 1;
            while (it.hasNext()) {
                ActivityLog r = it.next();
                System.out.printf("Run %d [%s]: Sleep=%d, HW=%.1f, Bridge=%.2fs, Where=%s%n",
                        count++, r.getSessionType(), r.getSleep(),
                        r.getHomework(), r.getMineTime(), r.getWhere());
            }
        } else {
            System.out.println("Date not found.");
        }
    }

    /** @return TreeMap of records grouped and sorted by date */
    public TreeMap<String, ArrayList<ActivityLog>> getSortedByDate() { return sortedByDate; }

    /** @return ArrayList of all loaded records */
    public ArrayList<ActivityLog> getAllRecords() { return allRecords; }

    /** @return HashSet of unique locations */
    public HashSet<String> getUniqueLocations() { return uniqueLocations; }

    /** @return TreeSet of unique dates in chronological order */
    public TreeSet<String> getChronologicalDates() { return chronologicalDates; }
}