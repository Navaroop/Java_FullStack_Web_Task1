/**
 * Task 1: Hello World & Environment Test
 * Purpose: Validate Java installation and IDE configuration.
 * Concepts: Basic class structure, main method as entry point, console output.
 */
public class HelloWorld {

    public static void main(String[] args) {
        // Print a greeting to verify the JDK and IDE are working correctly
        System.out.println("Hello, World!");
        System.out.println("Java environment is set up successfully.");

        // Display Java version info for extra verification
        System.out.println("Java version: " + System.getProperty("java.version"));
    }
}