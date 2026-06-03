/**
 * Task 9: Array Operations
 * Purpose: Perform calculations on array elements.
 * Concepts: Array initialization (int[] numbers), enhanced for-loop
 *           (for(int n : numbers)), aggregate operations (summing).
 */
public class ArrayOperations {

    public static void main(String[] args) {
        System.out.println("=== Array Operations ===");

        // Array initialization with literal values
        int[] numbers = {15, 3, 9, 22, 7, 41, 6, 18, 5, 30};

        // --- Display all elements ---
        System.out.print("Array: [");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i]);
            if (i < numbers.length - 1) System.out.print(", ");
        }
        System.out.println("]");

        // --- Aggregate operations using enhanced for-loop ---
        int sum = 0;
        int min = numbers[0];  // start with first element as initial reference
        int max = numbers[0];

        // Enhanced for-loop ("for-each") iterates every element without an index
        for (int n : numbers) {
            sum += n;                      // running total
            if (n < min) min = n;         // track smallest
            if (n > max) max = n;         // track largest
        }

        double average = (double) sum / numbers.length; // cast to double for decimal result

        System.out.println("\n--- Results ---");
        System.out.println("Count   : " + numbers.length);
        System.out.println("Sum     : " + sum);
        System.out.printf( "Average : %.2f%n", average);
        System.out.println("Min     : " + min);
        System.out.println("Max     : " + max);
        System.out.println("Range   : " + (max - min));

        // --- Find even and odd counts ---
        int evenCount = 0, oddCount = 0;
        for (int n : numbers) {
            if (n % 2 == 0) evenCount++;
            else oddCount++;
        }
        System.out.println("\nEven numbers: " + evenCount);
        System.out.println("Odd  numbers: " + oddCount);
    }
}