/**
 * ExceptionBasics - Comprehensive demonstration of exception handling fundamentals
 * 
 * This program demonstrates:
 * - Try-catch blocks
 * - Different types of exceptions
 * - Finally blocks
 * - Throw and throws keywords
 * - Exception hierarchy
 * - Custom exceptions
 * - Best practices
 */

import java.io.*;
import java.util.Scanner;

public class ExceptionBasics {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== Exception Handling Fundamentals ===\n");
        
        // Demonstrate basic exception handling
        demonstrateBasicExceptionHandling();
        
        // Demonstrate multiple catch blocks
        demonstrateMultipleCatchBlocks();
        
        // Demonstrate finally block
        demonstrateFinallyBlock();
        
        // Demonstrate custom exceptions
        demonstrateCustomExceptions();
        
        // Demonstrate throws keyword
        demonstrateThrowsKeyword();
        
        // Demonstrate exception hierarchy
        demonstrateExceptionHierarchy();
        
        // Interactive demonstration
        interactiveExceptionDemo(scanner);
        
        scanner.close();
    }
    
    // Basic try-catch demonstration
    private static void demonstrateBasicExceptionHandling() {
        System.out.println("--- Basic Exception Handling ---");
        
        try {
            int result = 10 / 0; // This will throw ArithmeticException
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Caught ArithmeticException: " + e.getMessage());
        }
        
        // Array index out of bounds
        try {
            int[] array = {1, 2, 3};
            System.out.println("Element at index 5: " + array[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught ArrayIndexOutOfBoundsException: " + e.getMessage());
        }
        
        // Null pointer exception
        try {
            String str = null;
            System.out.println("String length: " + str.length());
        } catch (NullPointerException e) {
            System.out.println("Caught NullPointerException: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // Multiple catch blocks demonstration
    private static void demonstrateMultipleCatchBlocks() {
        System.out.println("--- Multiple Catch Blocks ---");
        
        String[] testCases = {"123", "abc", null, "45.67"};
        
        for (String testCase : testCases) {
            try {
                System.out.println("Processing: " + testCase);
                int number = Integer.parseInt(testCase);
                int result = 100 / number;
                System.out.println("100 / " + number + " = " + result);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number format: " + e.getMessage());
            } catch (ArithmeticException e) {
                System.out.println("Division by zero: " + e.getMessage());
            } catch (NullPointerException e) {
                System.out.println("Null input: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Unexpected error: " + e.getMessage());
            }
        }
        
        System.out.println();
    }
    
    // Finally block demonstration
    private static void demonstrateFinallyBlock() {
        System.out.println("--- Finally Block Demonstration ---");
        
        // Case 1: No exception
        try {
            System.out.println("Trying to execute code without exception");
            String result = "Hello".toUpperCase();
            System.out.println("Result: " + result);
        } catch (Exception e) {
            System.out.println("Caught exception: " + e.getMessage());
        } finally {
            System.out.println("Finally block executed (no exception case)");
        }
        
        // Case 2: With exception
        try {
            System.out.println("Trying to execute code with exception");
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Caught exception: " + e.getMessage());
        } finally {
            System.out.println("Finally block executed (exception case)");
        }
        
        // Case 3: File handling with finally
        FileReader reader = null;
        try {
            reader = new FileReader("nonexistent.txt");
            // Read file content
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                    System.out.println("File closed in finally block");
                } catch (IOException e) {
                    System.out.println("Error closing file: " + e.getMessage());
                }
            } else {
                System.out.println("File was never opened, nothing to close");
            }
        }
        
        System.out.println();
    }
    
    // Custom exceptions demonstration
    private static void demonstrateCustomExceptions() {
        System.out.println("--- Custom Exceptions ---");
        
        try {
            validateAge(25);
            System.out.println("Age 25 is valid");
            
            validateAge(-5);
            System.out.println("Age -5 is valid"); // This won't execute
        } catch (InvalidAgeException e) {
            System.out.println("Caught InvalidAgeException: " + e.getMessage());
        }
        
        try {
            validateEmail("user@example.com");
            System.out.println("Email user@example.com is valid");
            
            validateEmail("invalid-email");
            System.out.println("Email invalid-email is valid"); // This won't execute
        } catch (InvalidEmailException e) {
            System.out.println("Caught InvalidEmailException: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // Method that throws exceptions
    private static void demonstrateThrowsKeyword() {
        System.out.println("--- Throws Keyword Demonstration ---");
        
        try {
            processFile("nonexistent.txt");
        } catch (IOException e) {
            System.out.println("Caught IOException: " + e.getMessage());
        }
        
        try {
            connectToDatabase("invalid_url");
        } catch (DatabaseConnectionException e) {
            System.out.println("Caught DatabaseConnectionException: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // Exception hierarchy demonstration
    private static void demonstrateExceptionHierarchy() {
        System.out.println("--- Exception Hierarchy ---");
        
        try {
            // This will throw ArithmeticException
            int result = 10 / 0;
        } catch (RuntimeException e) {
            System.out.println("Caught as RuntimeException: " + e.getClass().getSimpleName());
        }
        
        try {
            // This will throw ArithmeticException
            int result = 10 / 0;
        } catch (Exception e) {
            System.out.println("Caught as Exception: " + e.getClass().getSimpleName());
        }
        
        try {
            // This will throw ArithmeticException
            int result = 10 / 0;
        } catch (Throwable e) {
            System.out.println("Caught as Throwable: " + e.getClass().getSimpleName());
        }
        
        // Demonstrate exception hierarchy methods
        try {
            int result = 10 / 0;
        } catch (Exception e) {
            System.out.println("\nException Information:");
            System.out.println("Class: " + e.getClass().getName());
            System.out.println("Message: " + e.getMessage());
            System.out.println("Cause: " + e.getCause());
            System.out.println("String representation: " + e.toString());
            
            System.out.println("\nStack trace:");
            e.printStackTrace();
        }
        
        System.out.println();
    }
    
    // Interactive exception demonstration
    private static void interactiveExceptionDemo(Scanner scanner) {
        System.out.println("--- Interactive Exception Demo ---");
        
        while (true) {
            System.out.println("\nChoose an exception to demonstrate:");
            System.out.println("1. ArithmeticException");
            System.out.println("2. NullPointerException");
            System.out.println("3. ArrayIndexOutOfBoundsException");
            System.out.println("4. NumberFormatException");
            System.out.println("5. Custom Exception");
            System.out.println("0. Exit");
            System.out.print("Your choice: ");
            
            try {
                int choice = Integer.parseInt(scanner.nextLine());
                
                switch (choice) {
                    case 1:
                        demonstrateArithmeticException(scanner);
                        break;
                    case 2:
                        demonstrateNullPointerException(scanner);
                        break;
                    case 3:
                        demonstrateArrayIndexException(scanner);
                        break;
                    case 4:
                        demonstrateNumberFormatException(scanner);
                        break;
                    case 5:
                        demonstrateCustomExceptionInteractive(scanner);
                        break;
                    case 0:
                        System.out.println("Exiting interactive demo");
                        return;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number");
            } catch (Exception e) {
                System.out.println("Unexpected error: " + e.getMessage());
            }
        }
    }
    
    // Interactive demonstrations
    private static void demonstrateArithmeticException(Scanner scanner) {
        try {
            System.out.print("Enter first number: ");
            int num1 = Integer.parseInt(scanner.nextLine());
            
            System.out.print("Enter second number: ");
            int num2 = Integer.parseInt(scanner.nextLine());
            
            int result = num1 / num2;
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("NumberFormatException: " + e.getMessage());
        }
    }
    
    private static void demonstrateNullPointerException(Scanner scanner) {
        try {
            System.out.print("Enter a string (or press Enter for null): ");
            String input = scanner.nextLine();
            
            String str = input.isEmpty() ? null : input;
            System.out.println("String length: " + str.length());
        } catch (NullPointerException e) {
            System.out.println("NullPointerException: Cannot get length of null string");
        }
    }
    
    private static void demonstrateArrayIndexException(Scanner scanner) {
        try {
            int[] array = {10, 20, 30, 40, 50};
            System.out.print("Enter index (0-4): ");
            int index = Integer.parseInt(scanner.nextLine());
            
            System.out.println("Element at index " + index + ": " + array[index]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("NumberFormatException: " + e.getMessage());
        }
    }
    
    private static void demonstrateNumberFormatException(Scanner scanner) {
        try {
            System.out.print("Enter a number: ");
            String input = scanner.nextLine();
            
            int number = Integer.parseInt(input);
            System.out.println("Number: " + number);
        } catch (NumberFormatException e) {
            System.out.println("NumberFormatException: '" + scanner.nextLine() + "' is not a valid integer");
        }
    }
    
    private static void demonstrateCustomExceptionInteractive(Scanner scanner) {
        try {
            System.out.print("Enter your age: ");
            int age = Integer.parseInt(scanner.nextLine());
            validateAge(age);
            System.out.println("Valid age: " + age);
        } catch (InvalidAgeException e) {
            System.out.println("InvalidAgeException: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("NumberFormatException: " + e.getMessage());
        }
    }
    
    // Helper methods for demonstrations
    private static void validateAge(int age) throws InvalidAgeException {
        if (age < 0) {
            throw new InvalidAgeException("Age cannot be negative: " + age);
        }
        if (age > 150) {
            throw new InvalidAgeException("Age cannot be greater than 150: " + age);
        }
    }
    
    private static void validateEmail(String email) throws InvalidEmailException {
        if (email == null || email.trim().isEmpty()) {
            throw new InvalidEmailException("Email cannot be null or empty");
        }
        if (!email.contains("@")) {
            throw new InvalidEmailException("Email must contain '@' symbol: " + email);
        }
        if (!email.contains(".")) {
            throw new InvalidEmailException("Email must contain '.' symbol: " + email);
        }
    }
    
    private static void processFile(String filename) throws IOException {
        FileReader reader = null;
        try {
            reader = new FileReader(filename);
            // Process file
            System.out.println("File processed successfully");
        } finally {
            if (reader != null) {
                reader.close();
            }
        }
    }
    
    private static void connectToDatabase(String url) throws DatabaseConnectionException {
        if (url == null || url.trim().isEmpty()) {
            throw new DatabaseConnectionException("Database URL cannot be null or empty");
        }
        if (!url.startsWith("jdbc:")) {
            throw new DatabaseConnectionException("Invalid database URL format: " + url);
        }
        // Simulate connection attempt
        System.out.println("Connected to database: " + url);
    }
}

// Custom exception classes
class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
    
    public InvalidAgeException(String message, Throwable cause) {
        super(message, cause);
    }
}

class InvalidEmailException extends Exception {
    public InvalidEmailException(String message) {
        super(message);
    }
    
    public InvalidEmailException(String message, Throwable cause) {
        super(message, cause);
    }
}

class DatabaseConnectionException extends Exception {
    public DatabaseConnectionException(String message) {
        super(message);
    }
    
    public DatabaseConnectionException(String message, Throwable cause) {
        super(message, cause);
    }
}
