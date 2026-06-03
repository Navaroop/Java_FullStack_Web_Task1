/**
 * Task 4: Multiplication Table
 * Purpose: Generate multiplication tables using loops.
 * Concepts: for loop control structure, loop variable initialization/increment,
 *           formatted string output.
 */
public class MultiplicationTable {

    public static void main(String[] args) {
        System.out.println("=== Multiplication Table ===\n");

        // Print tables for numbers 1 through 5
        for (int tableOf = 1; tableOf <= 5; tableOf++) {
            System.out.println("--- Table of " + tableOf + " ---");

            // Inner loop: multiply by 1 through 10
            for (int multiplier = 1; multiplier <= 10; multiplier++) {
                int product = tableOf * multiplier;
                // %2d right-aligns numbers in a 2-character field for neat columns
                System.out.printf("%2d x %2d = %3d%n", tableOf, multiplier, product);
            }
            System.out.println(); // blank line between tables
        }

        // Bonus: full 10×10 grid
        System.out.println("=== Full 10×10 Grid ===");
        System.out.print("   |"); // header row
        for (int col = 1; col <= 10; col++) {
            System.out.printf("%4d", col);
        }
        System.out.println("\n" + "-".repeat(45));

        for (int row = 1; row <= 10; row++) {
            System.out.printf("%3d|", row); // row label
            for (int col = 1; col <= 10; col++) {
                System.out.printf("%4d", row * col);
            }
            System.out.println();
        }
    }
}