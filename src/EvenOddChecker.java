/**
 * Task 3: Even/Odd Checker
 * Purpose: Determine if a number is even or odd.
 * Concepts: Modulo operator (%), ternary operator, conditional execution.
 */
public class EvenOddChecker {

    public static void main(String[] args) {
        System.out.println("=== Even / Odd Checker ===");

        // Test a variety of numbers
        int[] testNumbers = {0, 1, 7, 42, -3, -8, 100};

        for (int number : testNumbers) {
            // Modulo (%) gives the remainder of integer division.
            // Any number % 2 == 0 has no remainder → even.
            // Ternary syntax: condition ? valueIfTrue : valueIfFalse
            String result = (number % 2 == 0) ? "Even" : "Odd";

            System.out.printf("%4d is %s%n", number, result);
        }

        // Demonstrate the same logic with explicit if-else for clarity
        System.out.println("\n--- if-else style for comparison ---");
        int sample = 15;
        if (sample % 2 == 0) {
            System.out.println(sample + " is Even");
        } else {
            System.out.println(sample + " is Odd");
        }
    }
}