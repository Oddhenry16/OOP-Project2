/**
 * Abstract superclass for a daily student habit and Minecraft speed-bridging session.
 * OOP PILLAR - ABSTRACTION: Defines shared fields and abstract methods
 * that subclasses must implement.
 *
 * @author Your Name
 * @version 2026-12-09
 */
public abstract class ActivityLog {
    // OOP PILLAR - ENCAPSULATION: Private fields with validated getters and setters
    private int noise;
    private int sleep;
    private double homework;
    private double screenTime;
    private double mineTime;
    private boolean food;
    private boolean preMine;
    private String where;

    /**
     * Constructs and validates an ActivityLog entry.
     *
     * @param noise      ambient noise level in decibels (0 to 120)
     * @param sleep      hours of sleep (0 to 24)
     * @param homework   hours of homework (0 to 24)
     * @param screenTime total screen time in hours (0 to 24)
     * @param mineTime   Minecraft speed-bridge time in seconds (0 to 120)
     * @param food       true if user was eating while playing
     * @param preMine    true if user warmed up by playing Minecraft earlier
     * @param where      location of the session
     * @throws InvalidHabitDataException if any value is out of range
     */
    public ActivityLog(int noise, int sleep, double homework, double screenTime,
                       double mineTime, boolean food, boolean preMine, String where)
            throws InvalidHabitDataException {
        setNoise(noise);
        setSleep(sleep);
        setHomework(homework);
        setScreenTime(screenTime);
        setMineTime(mineTime);
        setFood(food);
        setPreMine(preMine);
        setWhere(where);
    }

    /** @return ambient noise level in dB */
    public int getNoise() { return noise; }

    /**
     * Sets and validates noise level (0 to 120 dB).
     * @param noise noise level
     * @throws InvalidHabitDataException if outside 0 to 120
     */
    public void setNoise(int noise) throws InvalidHabitDataException {
        if (noise < 0 || noise > 120) {
            throw new InvalidHabitDataException("Noise must be between 0 and 120 dB.");
        }
        this.noise = noise;
    }

    /** @return hours of sleep */
    public int getSleep() { return sleep; }

    /**
     * Sets and validates hours of sleep (0 to 24).
     * @param sleep hours slept
     * @throws InvalidHabitDataException if outside 0 to 24
     */
    public void setSleep(int sleep) throws InvalidHabitDataException {
        if (sleep < 0 || sleep > 24) {
            throw new InvalidHabitDataException("Sleep must be between 0 and 24 hours.");
        }
        this.sleep = sleep;
    }

    /** @return homework hours */
    public double getHomework() { return homework; }

    /**
     * Sets and validates homework hours (0 to 24).
     * @param homework hours of homework
     * @throws InvalidHabitDataException if outside 0 to 24
     */
    public void setHomework(double homework) throws InvalidHabitDataException {
        if (homework < 0 || homework > 24) {
            throw new InvalidHabitDataException("Homework must be between 0 and 24 hours.");
        }
        this.homework = homework;
    }

    /** @return screen time hours */
    public double getScreenTime() { return screenTime; }

    /**
     * Sets and validates screen time hours (0 to 24).
     * @param screenTime hours of screen time
     * @throws InvalidHabitDataException if outside 0 to 24
     */
    public void setScreenTime(double screenTime) throws InvalidHabitDataException {
        if (screenTime < 0 || screenTime > 24) {
            throw new InvalidHabitDataException("Screen time must be between 0 and 24 hours.");
        }
        this.screenTime = screenTime;
    }

    /** @return speed-bridge time in seconds */
    public double getMineTime() { return mineTime; }

    /**
     * Sets and validates speed-bridge time in seconds (0 to 120).
     * @param mineTime bridge completion time in seconds
     * @throws InvalidHabitDataException if outside 0 to 120
     */
    public void setMineTime(double mineTime) throws InvalidHabitDataException {
        if (mineTime < 0 || mineTime > 120) {
            throw new InvalidHabitDataException("Speed-bridge time must be between 0 and 120 seconds.");
        }
        this.mineTime = mineTime;
    }

    /** @return true if eating while playing */
    public boolean getFood() { return food; }

    /** @param food whether user was eating while playing */
    public void setFood(boolean food) { this.food = food; }

    /** @return true if warmed up in Minecraft beforehand */
    public boolean getPreMine() { return preMine; }

    /** @param preMine whether user warmed up in Minecraft beforehand */
    public void setPreMine(boolean preMine) { this.preMine = preMine; }

    /** @return session location */
    public String getWhere() { return where; }

    /**
     * Sets and validates location string.
     * @param where location name
     * @throws InvalidHabitDataException if blank
     */
    public void setWhere(String where) throws InvalidHabitDataException {
        if (where == null || where.trim().isEmpty()) {
            throw new InvalidHabitDataException("Location ('where') cannot be empty.");
        }
        this.where = where.trim().replace(" ", "_");
    }

    /**
     * Abstract method returning the type of session.
     * @return session category label
     */
    public abstract String getSessionType();

    /**
     * Abstract method computing a performance/wellness score (0 to 100).
     * @return calculated score
     */
    public abstract double calculateBalanceScore();
}