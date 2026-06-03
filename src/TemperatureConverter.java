/**
 * Task 2: Temperature Converter
 * Purpose: Convert Fahrenheit to Celsius using arithmetic operations.
 * Concepts: Variable declaration, arithmetic operators (-, *, /), formatted output.
 */
public class TemperatureConverter {

    public static void main(String[] args) {
        // --- Static conversions demonstrating arithmetic operators ---
        double fahrenheit1 = 98.6;   // Normal body temperature
        double fahrenheit2 = 32.0;   // Freezing point of water
        double fahrenheit3 = 212.0;  // Boiling point of water

        // Formula: Celsius = (Fahrenheit - 32) * 5 / 9
        // Parentheses enforce correct operator precedence
        double celsius1 = (fahrenheit1 - 32) * 5 / 9;
        double celsius2 = (fahrenheit2 - 32) * 5 / 9;
        double celsius3 = (fahrenheit3 - 32) * 5 / 9;

        // printf formats output to 2 decimal places
        System.out.println("=== Temperature Converter ===");
        System.out.printf("%.1f°F = %.2f°C%n", fahrenheit1, celsius1);
        System.out.printf("%.1f°F = %.2f°C%n", fahrenheit2, celsius2);
        System.out.printf("%.1f°F = %.2f°C%n", fahrenheit3, celsius3);

        // Bonus: reverse conversion — Celsius to Fahrenheit
        System.out.println("\n--- Reverse: Celsius to Fahrenheit ---");
        double celsius4 = 100.0;
        double fahrenheitResult = (celsius4 * 9 / 5) + 32;
        System.out.printf("%.1f°C = %.2f°F%n", celsius4, fahrenheitResult);
    }
}