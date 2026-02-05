/**
 * AdvancedExceptionHandling - Advanced exception handling concepts
 * 
 * This program demonstrates:
 * - Try-with-resources (AutoCloseable)
 * - Multi-catch statements
 * - Exception chaining
 * - Suppressed exceptions
 * - Custom exception hierarchies
 * - Performance considerations
 * - Best practices
 */

import java.io.*;
import java.nio.file.*;
import java.sql.*;
import java.util.*;

public class AdvancedExceptionHandling {
    
    public static void main(String[] args) {
        System.out.println("=== Advanced Exception Handling ===\n");
        
        // Demonstrate try-with-resources
        demonstrateTryWithResources();
        
        // Demonstrate multi-catch
        demonstrateMultiCatch();
        
        // Demonstrate exception chaining
        demonstrateExceptionChaining();
        
        // Demonstrate suppressed exceptions
        demonstrateSuppressedExceptions();
        
        // Demonstrate custom exception hierarchy
        demonstrateCustomExceptionHierarchy();
        
        // Demonstrate performance considerations
        demonstratePerformanceConsiderations();
        
        // Demonstrate best practices
        demonstrateBestPractices();
        
        System.out.println("Advanced exception handling demonstration completed!");
    }
    
    // Try-with-resources demonstration
    private static void demonstrateTryWithResources() {
        System.out.println("--- Try-with-Resources Demonstration ---");
        
        // Traditional approach (before Java 7)
        System.out.println("Traditional approach:");
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new StringReader("Hello, World!"));
            String line = reader.readLine();
            System.out.println("Read: " + line);
        } catch (IOException e) {
            System.out.println("IOException: " + e.getMessage());
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                    System.out.println("Reader closed in finally block");
                } catch (IOException e) {
                    System.out.println("Error closing reader: " + e.getMessage());
                }
            }
        }
        
        // Try-with-resources approach (Java 7+)
        System.out.println("\nTry-with-resources approach:");
        try (BufferedReader autoReader = new BufferedReader(new StringReader("Hello, AutoCloseable!"))) {
            String line = autoReader.readLine();
            System.out.println("Read: " + line);
        } catch (IOException e) {
            System.out.println("IOException: " + e.getMessage());
        }
        // No need for finally block - auto-closed
        
        // Multiple resources
        System.out.println("\nMultiple resources:");
        try (BufferedReader reader1 = new BufferedReader(new StringReader("First resource"));
             BufferedReader reader2 = new BufferedReader(new StringReader("Second resource"))) {
            
            System.out.println("Reader 1: " + reader1.readLine());
            System.out.println("Reader 2: " + reader2.readLine());
        } catch (IOException e) {
            System.out.println("IOException: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // Multi-catch demonstration
    private static void demonstrateMultiCatch() {
        System.out.println("--- Multi-Catch Demonstration ---");
        
        // Before Java 7 - multiple catch blocks
        System.out.println("Before Java 7 approach:");
        String[] testCases = {"123", "abc", "null", ""};
        
        for (String testCase : testCases) {
            try {
                processStringOld(testCase);
            } catch (NumberFormatException e) {
                System.out.println("NumberFormatException: " + e.getMessage());
            } catch (NullPointerException e) {
                System.out.println("NullPointerException: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("IllegalArgumentException: " + e.getMessage());
            }
        }
        
        // Java 7+ - multi-catch
        System.out.println("\nJava 7+ multi-catch approach:");
        for (String testCase : testCases) {
            try {
                processStringNew(testCase);
            } catch (NumberFormatException | NullPointerException | IllegalArgumentException e) {
                System.out.println("Exception caught: " + e.getClass().getSimpleName() + 
                                  " - " + e.getMessage());
            }
        }
        
        System.out.println();
    }
    
    // Exception chaining demonstration
    private static void demonstrateExceptionChaining() {
        System.out.println("--- Exception Chaining Demonstration ---");
        
        try {
            processData();
        } catch (DataProcessingException e) {
            System.out.println("Caught DataProcessingException: " + e.getMessage());
            System.out.println("Cause: " + e.getCause().getClass().getSimpleName() + 
                             " - " + e.getCause().getMessage());
            
            System.out.println("\nFull stack trace:");
            e.printStackTrace();
        }
        
        System.out.println();
    }
    
    // Suppressed exceptions demonstration
    private static void demonstrateSuppressedExceptions() {
        System.out.println("--- Suppressed Exceptions Demonstration ---");
        
        try {
            executeWithSuppressedExceptions();
        } catch (Exception e) {
            System.out.println("Main exception: " + e.getMessage());
            
            System.out.println("\nSuppressed exceptions:");
            for (Throwable suppressed : e.getSuppressed()) {
                System.out.println("- " + suppressed.getClass().getSimpleName() + 
                                  ": " + suppressed.getMessage());
            }
        }
        
        System.out.println();
    }
    
    // Custom exception hierarchy demonstration
    private static void demonstrateCustomExceptionHierarchy() {
        System.out.println("--- Custom Exception Hierarchy ---");
        
        try {
            validateUser("user", "pass");
        } catch (AuthenticationException e) {
            System.out.println("Authentication failed: " + e.getMessage());
            System.out.println("Exception type: " + e.getClass().getSimpleName());
            
            if (e instanceof InvalidCredentialsException) {
                System.out.println("Specific issue: Invalid credentials");
            } else if (e instanceof AccountLockedException) {
                System.out.println("Specific issue: Account locked");
            }
        }
        
        try {
            validateUser("locked_user", "wrong");
        } catch (AuthenticationException e) {
            System.out.println("Authentication failed: " + e.getMessage());
            System.out.println("Exception type: " + e.getClass().getSimpleName());
        }
        
        System.out.println();
    }
    
    // Performance considerations demonstration
    private static void demonstratePerformanceConsiderations() {
        System.out.println("--- Performance Considerations ---");
        
        int iterations = 100000;
        
        // Test 1: No exception handling
        long startTime = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            int result = i * 2;
        }
        long noExceptionTime = System.nanoTime() - startTime;
        
        // Test 2: With try-catch but no exception
        startTime = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            try {
                int result = i * 2;
            } catch (Exception e) {
                // No exception expected
            }
        }
        long tryCatchTime = System.nanoTime() - startTime;
        
        // Test 3: With exceptions being thrown
        startTime = System.nanoTime();
        for (int i = 0; i < 1000; i++) { // Fewer iterations due to overhead
            try {
                if (i % 10 == 0) {
                    throw new RuntimeException("Test exception");
                }
                int result = i * 2;
            } catch (Exception e) {
                // Handle exception
            }
        }
        long exceptionTime = System.nanoTime() - startTime;
        
        System.out.println("Performance comparison (per operation):");
        System.out.printf("No exception handling: %.2f ns%n", (double) noExceptionTime / iterations);
        System.out.printf("Try-catch (no exception): %.2f ns%n", (double) tryCatchTime / iterations);
        System.out.printf("With exceptions: %.2f ns%n", (double) exceptionTime / 1000);
        
        System.out.println("\nKey insights:");
        System.out.println("- Try-catch blocks have minimal overhead when no exception is thrown");
        System.out.println("- Creating and throwing exceptions is expensive");
        System.out.println("- Use exceptions for exceptional conditions, not normal flow control");
        
        System.out.println();
    }
    
    // Best practices demonstration
    private static void demonstrateBestPractices() {
        System.out.println("--- Exception Handling Best Practices ---");
        
        // Best Practice 1: Be specific with exceptions
        demonstrateSpecificExceptions();
        
        // Best Practice 2: Use finally for cleanup
        demonstrateFinallyCleanup();
        
        // Best Practice 3: Don't swallow exceptions
        demonstrateDontSwallowExceptions();
        
        // Best Practice 4: Provide meaningful error messages
        demonstrateMeaningfulMessages();
        
        // Best Practice 5: Log exceptions appropriately
        demonstrateExceptionLogging();
        
        System.out.println();
    }
    
    // Helper methods for demonstrations
    private static void processStringOld(String input) throws NumberFormatException, 
                                                   NullPointerException, 
                                                   IllegalArgumentException {
        if (input == null) {
            throw new NullPointerException("Input cannot be null");
        }
        if (input.isEmpty()) {
            throw new IllegalArgumentException("Input cannot be empty");
        }
        int number = Integer.parseInt(input);
        System.out.println("Processed number: " + number);
    }
    
    private static void processStringNew(String input) throws NumberFormatException, 
                                                   NullPointerException, 
                                                   IllegalArgumentException {
        if (input == null) {
            throw new NullPointerException("Input cannot be null");
        }
        if (input.isEmpty()) {
            throw new IllegalArgumentException("Input cannot be empty");
        }
        int number = Integer.parseInt(input);
        System.out.println("Processed number: " + number);
    }
    
    private static void processData() throws DataProcessingException {
        try {
            // Simulate some processing that might fail
            String data = "invalid_number";
            int number = Integer.parseInt(data);
        } catch (NumberFormatException e) {
            throw new DataProcessingException("Failed to process data", e);
        }
    }
    
    private static void executeWithSuppressedExceptions() throws Exception {
        try (AutoCloseableResource resource1 = new AutoCloseableResource("Resource1");
             AutoCloseableResource resource2 = new AutoCloseableResource("Resource2")) {
            
            // Do something that causes an exception
            throw new RuntimeException("Main operation failed");
        }
    }
    
    private static void validateUser(String username, String password) throws AuthenticationException {
        if (username == null || password == null) {
            throw new InvalidCredentialsException("Username and password cannot be null");
        }
        
        if ("locked_user".equals(username)) {
            throw new AccountLockedException("Account is locked");
        }
        
        if (!"admin".equals(username) || !"secret".equals(password)) {
            throw new InvalidCredentialsException("Invalid username or password");
        }
    }
    
    private static void demonstrateSpecificExceptions() {
        System.out.println("1. Be specific with exceptions:");
        
        try {
            // Good: Specific exception
            throw new IllegalArgumentException("Invalid parameter value");
        } catch (IllegalArgumentException e) {
            System.out.println("   Caught specific exception: " + e.getMessage());
        }
        
        try {
            // Bad: Generic exception (avoid this)
            throw new Exception("Something went wrong");
        } catch (Exception e) {
            System.out.println("   Caught generic exception: " + e.getMessage());
        }
    }
    
    private static void demonstrateFinallyCleanup() {
        System.out.println("2. Use finally for cleanup:");
        
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new StringReader("Test data"));
            // Simulate an exception
            throw new IOException("Simulated error");
        } catch (IOException e) {
            System.out.println("   Caught exception: " + e.getMessage());
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                    System.out.println("   Resource cleaned up in finally");
                } catch (IOException e) {
                    System.out.println("   Error during cleanup: " + e.getMessage());
                }
            }
        }
    }
    
    private static void demonstrateDontSwallowExceptions() {
        System.out.println("3. Don't swallow exceptions:");
        
        try {
            // Bad: Swallowing exception
            try {
                int result = 10 / 0;
            } catch (ArithmeticException e) {
                // Don't do this - empty catch block
                System.out.println("   Bad: Exception swallowed");
            }
            
            // Good: Handle or rethrow
            try {
                int result = 10 / 0;
            } catch (ArithmeticException e) {
                System.out.println("   Good: Exception handled - " + e.getMessage());
            }
            
        } catch (Exception e) {
            System.out.println("   Unexpected error: " + e.getMessage());
        }
    }
    
    private static void demonstrateMeaningfulMessages() {
        System.out.println("4. Provide meaningful error messages:");
        
        try {
            throw new IllegalArgumentException("X");
        } catch (IllegalArgumentException e) {
            System.out.println("   Bad message: " + e.getMessage());
        }
        
        try {
            throw new IllegalArgumentException("Age cannot be negative. Provided value: -5");
        } catch (IllegalArgumentException e) {
            System.out.println("   Good message: " + e.getMessage());
        }
    }
    
    private static void demonstrateExceptionLogging() {
        System.out.println("5. Log exceptions appropriately:");
        
        try {
            throw new RuntimeException("Test exception for logging");
        } catch (RuntimeException e) {
            System.out.println("   Exception logged: " + e.getMessage());
            System.out.println("   Stack trace available for debugging");
            // In real applications, use proper logging framework
            // logger.error("Operation failed", e);
        }
    }
}

// Custom exception hierarchy
class AuthenticationException extends Exception {
    public AuthenticationException(String message) {
        super(message);
    }
    
    public AuthenticationException(String message, Throwable cause) {
        super(message, cause);
    }
}

class InvalidCredentialsException extends AuthenticationException {
    public InvalidCredentialsException(String message) {
        super(message);
    }
}

class AccountLockedException extends AuthenticationException {
    public AccountLockedException(String message) {
        super(message);
    }
}

class DataProcessingException extends Exception {
    public DataProcessingException(String message) {
        super(message);
    }
    
    public DataProcessingException(String message, Throwable cause) {
        super(message, cause);
    }
}

// AutoCloseable resource for suppressed exceptions demo
class AutoCloseableResource implements AutoCloseable {
    private final String name;
    
    public AutoCloseableResource(String name) {
        this.name = name;
        System.out.println("Resource " + name + " created");
    }
    
    @Override
    public void close() throws Exception {
        System.out.println("Resource " + name + " closed");
        throw new RuntimeException("Failed to close " + name);
    }
}
