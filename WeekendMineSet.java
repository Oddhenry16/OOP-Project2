/**
 * High-rest or weekend speed-bridging session record.
 * OOP PILLAR - INHERITANCE: Second subclass extending ActivityLog.
 *
 * @author Your Name
 * @version 2026-12-09
 */
public class WeekendMineSet extends ActivityLog {
    private boolean coOpWithFriends;

    /**
     * Constructs a WeekendMineSet session record.
     *
     * @param noise           ambient noise level (0-120 dB)
     * @param sleep           hours slept (0-24)
     * @param homework        hours of homework (0-24)
     * @param screenTime      hours of screen time (0-24)
     * @param mineTime        speed-bridge time in seconds (0-120)
     * @param food            true if user was eating while playing
     * @param preMine         true if warmed up in Minecraft earlier
     * @param where           session location
     * @param coOpWithFriends true if playing co-op with friends
     * @throws InvalidHabitDataException if validation fails
     */
    public WeekendMineSet(int noise, int sleep, double homework, double screenTime,
                          double mineTime, boolean food, boolean preMine, String where,
                          boolean coOpWithFriends) throws InvalidHabitDataException {
        super(noise, sleep, homework, screenTime, mineTime, food, preMine, where);
        this.coOpWithFriends = coOpWithFriends;
    }

    /** @return true if co-op session */
    public boolean isCoOpWithFriends() { return coOpWithFriends; }

    /** @param coOpWithFriends sets co-op status */
    public void setCoOpWithFriends(boolean coOpWithFriends) { this.coOpWithFriends = coOpWithFriends; }

    // OOP PILLAR - POLYMORPHISM: Overriding superclass methods
    @Override
    public String getSessionType() {
        return coOpWithFriends ? "Rest Day (Co-op)" : "Rest Day (Solo)";
    }

    @Override
    public double calculateBalanceScore() {
        double speedBonus = Math.max(0.0, (20.0 - getMineTime()) * 2.5);
        double score = (getSleep() * 6.5)
                + (getFood() ? 6.0 : 0.0)
                + (getPreMine() ? 8.0 : 0.0)
                + (coOpWithFriends ? 6.0 : 2.0)
                + speedBonus
                - (getNoise() * 0.2);
        return Math.max(0.0, Math.min(100.0, score));
    }
}