/**
 * Task 5: Digit Counter
 * Purpose: Count digits in an integer using a while-loop.
 * Concepts: while loop with condition, integer division (/= 10),
 *           counter variable usage.
 */
public class DigitCounter {

    /**
     * Counts the number of digits in a given integer.
     * Uses integer division to peel off one digit per iteration.
     *
     * @param number any integer (handles negatives and zero)
     * @return the count of digits
     */
    public static int countDigits(int number) {
        // Edge case: 0 has exactly 1 digit
        if (number == 0) {
            return 1;
        }

        // Negative numbers have the same digit count as their positive counterpart
        if (number < 0) {
            number = -number;  // Math.abs(number) works too
        }

        int count = 0;

        // Divide by 10 repeatedly until the number becomes 0.
        // Each division removes the last digit; count tracks iterations.
        while (number > 0) {
            number /= 10;  // integer division: 1234 / 10 = 123
            count++;
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println("=== Digit Counter ===");

        int[] testValues = {0, 5, 42, 100, 9999, -356, 1000000};

        for (int value : testValues) {
            int digits = countDigits(value);
            System.out.printf("countDigits(%8d) = %d digit(s)%n", value, digits);
        }
    }
}