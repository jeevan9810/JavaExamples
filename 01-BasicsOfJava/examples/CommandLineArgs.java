/**
 * CommandLineArgs - Demonstrates command line arguments handling
 * 
 * This program shows how to:
 * 1. Accept command line arguments
 * 2. Process different types of arguments
 * 3. Handle missing arguments
 * 
 * How to run with arguments:
 * java CommandLineArgs arg1 arg2 arg3
 * java CommandLineArgs "Hello World" 123 true
 */

public class CommandLineArgs {
    
    public static void main(String[] args) {
        System.out.println("=== Command Line Arguments Demo ===");
        
        // Display total number of arguments
        System.out.println("Number of arguments: " + args.length);
        
        // Check if any arguments were provided
        if (args.length == 0) {
            System.out.println("No command line arguments provided.");
            System.out.println("Usage: java CommandLineArgs <arg1> <arg2> <arg3> ...");
            return;
        }
        
        // Display all arguments
        System.out.println("\nAll arguments:");
        for (int i = 0; i < args.length; i++) {
            System.out.println("Argument " + (i + 1) + ": " + args[i]);
        }
        
        // Process different types of arguments
        System.out.println("\nProcessing arguments:");
        processArguments(args);
        
        // Demonstrate argument parsing
        demonstrateParsing(args);
    }
    
    /**
     * Process and categorize arguments
     */
    private static void processArguments(String[] args) {
        for (String arg : args) {
            // Check if argument is a number
            if (isNumeric(arg)) {
                System.out.println("'" + arg + "' is a number");
            }
            // Check if argument is boolean
            else if (isBoolean(arg)) {
                System.out.println("'" + arg + "' is a boolean");
            }
            // Check if argument contains spaces (was quoted)
            else if (arg.contains(" ")) {
                System.out.println("'" + arg + "' contains spaces (was quoted)");
            }
            // Otherwise treat as string
            else {
                System.out.println("'" + arg + "' is a string");
            }
        }
    }
    
    /**
     * Demonstrate parsing arguments to different types
     */
    private static void demonstrateParsing(String[] args) {
        System.out.println("\nParsing examples:");
        
        for (String arg : args) {
            try {
                // Try to parse as integer
                int intValue = Integer.parseInt(arg);
                System.out.println("Parsed as integer: " + intValue + " (doubled: " + (intValue * 2) + ")");
            } catch (NumberFormatException e1) {
                try {
                    // Try to parse as double
                    double doubleValue = Double.parseDouble(arg);
                    System.out.println("Parsed as double: " + doubleValue + " (squared: " + (doubleValue * doubleValue) + ")");
                } catch (NumberFormatException e2) {
                    // Try to parse as boolean
                    if ("true".equalsIgnoreCase(arg) || "false".equalsIgnoreCase(arg)) {
                        boolean boolValue = Boolean.parseBoolean(arg);
                        System.out.println("Parsed as boolean: " + boolValue + " (negated: " + !boolValue + ")");
                    } else {
                        // Treat as string
                        System.out.println("Parsed as string: " + arg + " (uppercase: " + arg.toUpperCase() + ")");
                    }
                }
            }
        }
    }
    
    /**
     * Check if a string represents a number
     */
    private static boolean isNumeric(String str) {
        try {
            Double.parseDouble(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    
    /**
     * Check if a string represents a boolean
     */
    private static boolean isBoolean(String str) {
        return "true".equalsIgnoreCase(str) || "false".equalsIgnoreCase(str);
    }
}
