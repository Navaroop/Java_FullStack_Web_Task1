/**
 * Task 10: Circle Operations
 * Purpose: Calculate circle properties using methods.
 * Concepts: Method declaration (static double), parameter passing (double r),
 *           code organization with methods, Math.PI constant.
 */
public class CircleOperations {

    // --- Static helper methods (reusable, no object needed) ---

    /**
     * Calculates the area of a circle.
     * Formula: A = π × r²
     *
     * @param r radius (must be positive)
     * @return area in square units
     */
    public static double calculateArea(double r) {
        return Math.PI * r * r;  // Math.PI = 3.14159265358979...
    }

    /**
     * Calculates the circumference (perimeter) of a circle.
     * Formula: C = 2 × π × r
     *
     * @param r radius
     * @return circumference in linear units
     */
    public static double calculateCircumference(double r) {
        return 2 * Math.PI * r;
    }

    /**
     * Calculates the diameter of a circle.
     * Formula: D = 2 × r
     *
     * @param r radius
     * @return diameter
     */
    public static double calculateDiameter(double r) {
        return 2 * r;
    }

    // --- Main method: uses the helpers above ---
    public static void main(String[] args) {
        System.out.println("=== Circle Operations ===\n");

        // Test with several different radii
        double[] radii = {1.0, 5.0, 7.5, 10.0, 3.14};

        for (double r : radii) {
            System.out.printf("Radius        : %.2f%n",   r);
            System.out.printf("Diameter      : %.4f%n",   calculateDiameter(r));
            System.out.printf("Circumference : %.4f%n",   calculateCircumference(r));
            System.out.printf("Area          : %.4f%n%n", calculateArea(r));
        }

        // Show Math.PI value for reference
        System.out.printf("Using Math.PI = %.15f%n", Math.PI);
    }
}