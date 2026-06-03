/**
 * Task 6: Fibonacci Series
 * Purpose: Generate the Fibonacci sequence where each number is the
 *          sum of the two preceding ones.
 * Concepts: Multiple variable assignment, variable value swapping,
 *           algorithm implementation.
 *
 * Sequence: 0, 1, 1, 2, 3, 5, 8, 13, 21, 34, ...
 */
public class FibonacciSeries {

    public static void main(String[] args) {
        System.out.println("=== Fibonacci Series ===");

        int terms = 15; // how many terms to generate

        // Start with the first two Fibonacci numbers
        long prev = 0;   // F(0)
        long curr = 1;   // F(1)

        System.out.print("First " + terms + " terms: ");

        for (int i = 0; i < terms; i++) {
            System.out.print(prev);
            if (i < terms - 1) System.out.print(", ");

            // Classic swap trick to advance the sequence:
            // next = prev + curr
            // then shift: prev becomes curr, curr becomes next
            long next = prev + curr;
            prev = curr;
            curr = next;
        }
        System.out.println(); // newline after the series

        // Display as a numbered table
        System.out.println("\n--- Indexed Table ---");
        prev = 0;
        curr = 1;
        for (int i = 0; i < terms; i++) {
            System.out.printf("F(%2d) = %d%n", i, prev);
            long next = prev + curr;
            prev = curr;
            curr = next;
        }
    }
}