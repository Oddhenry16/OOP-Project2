/**
 * Custom exception thrown when habit or Minecraft speed-bridge data is invalid
 * (such as negative hours or out-of-range noise levels).
 *
 * @author Your Name
 * @version 2026-12-09
 */
public class InvalidHabitDataException extends Exception {
    /**
     * Creates a new exception with a helpful error message.
     *
     * @param message description of the invalid data
     */
    public InvalidHabitDataException(String message) {
        super(message);
    }
}