/**
 * Task 8: Day Finder
 * Purpose: Map integer values (1-7) to weekday names.
 * Concepts: switch statement with arrow syntax, case fall-through prevention,
 *           default case handling.
 */
public class DayFinder {

    /**
     * Returns the weekday name for a given day number (1 = Monday ... 7 = Sunday).
     * Uses modern switch expression syntax (Java 14+) with arrow cases.
     * Arrow cases automatically prevent fall-through — no break needed.
     *
     * @param dayNumber integer 1–7
     * @return day name, or an error message for invalid input
     */
    public static String getDayName(int dayNumber) {
        // Switch expression: each arrow case returns a value directly
        return switch (dayNumber) {
            case 1 -> "Monday";
            case 2 -> "Tuesday";
            case 3 -> "Wednesday";
            case 4 -> "Thursday";
            case 5 -> "Friday";
            case 6 -> "Saturday";
            case 7 -> "Sunday";
            // Default handles all unexpected inputs gracefully
            default -> "Invalid day number (expected 1-7)";
        };
    }

    public static void main(String[] args) {
        System.out.println("=== Day Finder ===");

        // Test all valid days
        for (int day = 1; day <= 7; day++) {
            System.out.printf("Day %d -> %s%n", day, getDayName(day));
        }

        // Test invalid inputs
        System.out.println("\n--- Edge Cases ---");
        int[] invalidInputs = {0, 8, -1, 100};
        for (int invalid : invalidInputs) {
            System.out.printf("Day %d -> %s%n", invalid, getDayName(invalid));
        }
    }
}