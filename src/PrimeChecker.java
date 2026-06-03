/**
 * Task 7: Prime Number Checker
 * Purpose: Determine if a number is prime.
 * Concepts: Boolean flag usage, efficient looping (Math.sqrt optimization),
 *           break statement for early termination.
 *
 * A prime number is divisible only by 1 and itself.
 * Optimization: only check divisors up to √n, because if n = a × b
 * and a > √n, then b < √n — so we would have already found b earlier.
 */
public class PrimeChecker {

    /**
     * Tests whether a given number is prime.
     *
     * @param n the number to test
     * @return true if prime, false otherwise
     */
    public static boolean isPrime(int n) {
        // Numbers less than 2 are not prime by definition
        if (n < 2) return false;
        if (n == 2) return true;    // 2 is the only even prime
        if (n % 2 == 0) return false; // skip all other even numbers

        // Check only odd divisors from 3 up to √n
        int limit = (int) Math.sqrt(n); // Math.sqrt optimization
        for (int divisor = 3; divisor <= limit; divisor += 2) {
            if (n % divisor == 0) {
                return false; // break early — found a factor
            }
        }
        return true; // no divisor found → prime
    }

    public static void main(String[] args) {
        System.out.println("=== Prime Number Checker ===");

        // Check individual numbers
        int[] candidates = {1, 2, 3, 4, 17, 18, 97, 100, 101};
        for (int n : candidates) {
            System.out.printf("%4d is %s%n", n, isPrime(n) ? "PRIME" : "NOT prime");
        }

        // Print all primes up to 50
        System.out.println("\n--- All primes up to 50 ---");
        for (int i = 2; i <= 50; i++) {
            if (isPrime(i)) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }
}