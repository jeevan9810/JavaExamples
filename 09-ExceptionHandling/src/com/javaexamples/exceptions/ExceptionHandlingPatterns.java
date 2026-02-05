/**
 * ExceptionHandlingPatterns - Common exception handling patterns and anti-patterns
 * 
 * This program demonstrates:
 * - Exception handling patterns
 * - Common anti-patterns to avoid
 * - Resource management patterns
 * - Error recovery strategies
 * - Exception handling in different contexts
 */

import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;

public class ExceptionHandlingPatterns {
    
    public static void main(String[] args) {
        System.out.println("=== Exception Handling Patterns ===\n");
        
        // Demonstrate patterns
        demonstrateNullCheckPattern();
        demonstrateOptionalPattern();
        demonstrateTryCatchPattern();
        demonstrateResourceManagementPattern();
        demonstrateRetryPattern();
        demonstrateCircuitBreakerPattern();
        demonstrateValidationPattern();
        demonstrateAsyncExceptionHandling();
        
        // Demonstrate anti-patterns
        demonstrateAntiPatterns();
        
        System.out.println("Exception handling patterns demonstration completed!");
    }
    
    // Pattern 1: Null Check Pattern
    private static void demonstrateNullCheckPattern() {
        System.out.println("--- Null Check Pattern ---");
        
        // Bad approach: Multiple null checks
        String result1 = processWithNullChecksOld("Hello");
        System.out.println("Old approach result: " + result1);
        
        String result2 = processWithNullChecksOld(null);
        System.out.println("Old approach with null: " + result2);
        
        // Good approach: Objects.requireNonNull
        try {
            String result3 = processWithNullChecksNew("Hello");
            System.out.println("New approach result: " + result3);
        } catch (NullPointerException e) {
            System.out.println("New approach error: " + e.getMessage());
        }
        
        try {
            String result4 = processWithNullChecksNew(null);
            System.out.println("New approach result: " + result4);
        } catch (NullPointerException e) {
            System.out.println("New approach error: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // Pattern 2: Optional Pattern
    private static void demonstrateOptionalPattern() {
        System.out.println("--- Optional Pattern ---");
        
        // Traditional null handling
        String traditionalResult = findUserTraditional(123);
        System.out.println("Traditional approach: " + traditionalResult);
        
        // Optional-based approach
        Optional<String> optionalResult = findUserOptional(123);
        System.out.println("Optional approach: " + optionalResult.orElse("User not found"));
        
        // Optional with chaining
        String chainedResult = findUserOptional(456)
            .map(String::toUpperCase)
            .filter(s -> s.length() > 5)
            .orElse("DEFAULT");
        System.out.println("Optional chaining: " + chainedResult);
        
        System.out.println();
    }
    
    // Pattern 3: Try-Catch Pattern
    private static void demonstrateTryCatchPattern() {
        System.out.println("--- Try-Catch Pattern ---");
        
        // Pattern: Try-catch for specific operations
        List<String> results = new ArrayList<>();
        String[] inputs = {"123", "abc", "456", "def", "789"};
        
        for (String input : inputs) {
            try {
                int number = Integer.parseInt(input);
                results.add("Processed: " + number);
            } catch (NumberFormatException e) {
                results.add("Skipped invalid input: " + input);
            }
        }
        
        results.forEach(System.out::println);
        
        // Pattern: Centralized exception handling
        try {
            processWithCentralizedHandling("valid");
            processWithCentralizedHandling("invalid");
        } catch (ProcessingException e) {
            System.out.println("Centralized handling: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // Pattern 4: Resource Management Pattern
    private static void demonstrateResourceManagementPattern() {
        System.out.println("--- Resource Management Pattern ---");
        
        // Pattern: Try-with-resources for automatic cleanup
        try {
            String content = readFileWithResources("test.txt");
            System.out.println("File content: " + content);
        } catch (IOException e) {
            System.out.println("File operation failed: " + e.getMessage());
        }
        
        // Pattern: Template method for resource management
        try {
            String result = executeWithResource(writer -> {
                writer.write("Hello, World!");
                return "Success";
            });
            System.out.println("Template method result: " + result);
        } catch (IOException e) {
            System.out.println("Template method failed: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // Pattern 5: Retry Pattern
    private static void demonstrateRetryPattern() {
        System.out.println("--- Retry Pattern ---");
        
        // Simple retry pattern
        try {
            String result = executeWithRetry(() -> {
                if (Math.random() < 0.7) { // 70% chance of failure
                    throw new RuntimeException("Random failure");
                }
                return "Operation succeeded";
            }, 3);
            System.out.println("Retry result: " + result);
        } catch (RuntimeException e) {
            System.out.println("Retry failed after all attempts: " + e.getMessage());
        }
        
        // Exponential backoff retry
        try {
            String result = executeWithBackoff(() -> {
                if (Math.random() < 0.8) { // 80% chance of failure
                    throw new RuntimeException("Random failure");
                }
                return "Operation succeeded with backoff";
            }, 3);
            System.out.println("Backoff retry result: " + result);
        } catch (RuntimeException e) {
            System.out.println("Backoff retry failed: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // Pattern 6: Circuit Breaker Pattern
    private static void demonstrateCircuitBreakerPattern() {
        System.out.println("--- Circuit Breaker Pattern ---");
        
        CircuitBreaker circuitBreaker = new CircuitBreaker(3, 1000); // 3 failures, 1 second timeout
        
        for (int i = 0; i < 10; i++) {
            try {
                String result = circuitBreaker.execute(() -> {
                    if (Math.random() < 0.6) { // 60% chance of failure
                        throw new RuntimeException("Service failure");
                    }
                    return "Service response " + i;
                });
                System.out.println("Attempt " + i + ": " + result);
            } catch (Exception e) {
                System.out.println("Attempt " + i + ": Failed - " + e.getMessage());
            }
            
            try {
                Thread.sleep(100); // Small delay between attempts
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        
        System.out.println();
    }
    
    // Pattern 7: Validation Pattern
    private static void demonstrateValidationPattern() {
        System.out.println("--- Validation Pattern ---");
        
        // Fluent validation pattern
        try {
            User user = new UserValidator()
                .validateName("John Doe")
                .validateEmail("john@example.com")
                .validateAge(25)
                .getUser();
            System.out.println("Validated user: " + user);
        } catch (ValidationException e) {
            System.out.println("Validation failed: " + e.getMessage());
        }
        
        try {
            User invalidUser = new UserValidator()
                .validateName("") // Invalid
                .validateEmail("invalid-email") // Invalid
                .validateAge(-5) // Invalid
                .getUser();
            System.out.println("Validated user: " + invalidUser);
        } catch (ValidationException e) {
            System.out.println("Validation failed: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // Pattern 8: Async Exception Handling
    private static void demonstrateAsyncExceptionHandling() {
        System.out.println("--- Async Exception Handling ---");
        
        // CompletableFuture with exception handling
        CompletableFuture<String> future = CompletableFuture
            .supplyAsync(() -> {
                if (Math.random() < 0.5) {
                    throw new RuntimeException("Async operation failed");
                }
                return "Async operation succeeded";
            })
            .handle((result, ex) -> {
                if (ex != null) {
                    return "Error handled: " + ex.getMessage();
                }
                return result;
            });
        
        try {
            String result = future.get(1, TimeUnit.SECONDS);
            System.out.println("Async result: " + result);
        } catch (Exception e) {
            System.out.println("Async error: " + e.getMessage());
        }
        
        // Exceptionally and recover
        CompletableFuture<String> recoveryFuture = CompletableFuture
            .supplyAsync(() -> {
                throw new RuntimeException("Primary operation failed");
            })
            .exceptionally(ex -> {
                return "Recovered from: " + ex.getMessage();
            });
        
        try {
            String recoveryResult = recoveryFuture.get(1, TimeUnit.SECONDS);
            System.out.println("Recovery result: " + recoveryResult);
        } catch (Exception e) {
            System.out.println("Recovery error: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // Anti-patterns demonstration
    private static void demonstrateAntiPatterns() {
        System.out.println("--- Anti-Patterns to Avoid ---");
        
        // Anti-pattern 1: Catching Exception
        demonstrateCatchExceptionAntiPattern();
        
        // Anti-pattern 2: Empty catch blocks
        demonstrateEmptyCatchAntiPattern();
        
        // Anti-pattern 3: Return null instead of Optional
        demonstrateReturnNullAntiPattern();
        
        // Anti-pattern 4: Exception for flow control
        demonstrateExceptionFlowControlAntiPattern();
        
        System.out.println();
    }
    
    // Helper methods for patterns
    private static String processWithNullChecksOld(String input) {
        if (input != null) {
            if (!input.isEmpty()) {
                return input.toUpperCase();
            } else {
                return "EMPTY";
            }
        } else {
            return "NULL";
        }
    }
    
    private static String processWithNullChecksNew(String input) {
        Objects.requireNonNull(input, "Input cannot be null");
        return input.isEmpty() ? "EMPTY" : input.toUpperCase();
    }
    
    private static String findUserTraditional(int userId) {
        // Simulate database lookup
        if (userId == 123) {
            return "John Doe";
        }
        return null;
    }
    
    private static Optional<String> findUserOptional(int userId) {
        // Simulate database lookup
        if (userId == 123) {
            return Optional.of("John Doe");
        }
        return Optional.empty();
    }
    
    private static void processWithCentralizedHandling(String input) throws ProcessingException {
        try {
            if ("invalid".equals(input)) {
                throw new IllegalArgumentException("Invalid input");
            }
            System.out.println("Processed: " + input);
        } catch (Exception e) {
            throw new ProcessingException("Failed to process input: " + input, e);
        }
    }
    
    private static String readFileWithResources(String filename) throws IOException {
        try (BufferedReader reader = Files.newBufferedReader(Paths.get(filename))) {
            return reader.lines().findFirst().orElse("Empty file");
        }
    }
    
    private static <T> T executeWithResource(IOFunction<T, BufferedWriter> operation) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new StringWriter())) {
            return operation.apply(writer);
        }
    }
    
    private static String executeWithRetry(Supplier<String> operation, int maxRetries) {
        RuntimeException lastException = null;
        
        for (int i = 0; i < maxRetries; i++) {
            try {
                return operation.get();
            } catch (RuntimeException e) {
                lastException = e;
                System.out.println("Attempt " + (i + 1) + " failed: " + e.getMessage());
            }
        }
        
        throw new RuntimeException("Operation failed after " + maxRetries + " attempts", lastException);
    }
    
    private static String executeWithBackoff(Supplier<String> operation, int maxRetries) {
        RuntimeException lastException = null;
        
        for (int i = 0; i < maxRetries; i++) {
            try {
                return operation.get();
            } catch (RuntimeException e) {
                lastException = e;
                if (i < maxRetries - 1) {
                    try {
                        long delay = (long) Math.pow(2, i) * 100; // Exponential backoff
                        Thread.sleep(delay);
                        System.out.println("Attempt " + (i + 1) + " failed, retrying after " + delay + "ms");
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                        throw new RuntimeException("Interrupted during retry", ie);
                    }
                }
            }
        }
        
        throw new RuntimeException("Operation failed after " + maxRetries + " attempts", lastException);
    }
    
    // Anti-pattern implementations
    private static void demonstrateCatchExceptionAntiPattern() {
        System.out.println("Anti-pattern 1: Catching Exception");
        
        try {
            int result = 10 / 0;
        } catch (Exception e) { // Too broad
            System.out.println("Caught Exception: " + e.getMessage());
        }
        
        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) { // Specific
            System.out.println("Caught ArithmeticException: " + e.getMessage());
        }
    }
    
    private static void demonstrateEmptyCatchAntiPattern() {
        System.out.println("Anti-pattern 2: Empty catch blocks");
        
        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            // Bad: Empty catch block - swallows exception
        }
        
        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Good: Handle exception - " + e.getMessage());
        }
    }
    
    private static void demonstrateReturnNullAntiPattern() {
        System.out.println("Anti-pattern 3: Return null instead of Optional");
        
        String result1 = findUserTraditional(999);
        if (result1 != null) {
            System.out.println("User found: " + result1);
        } else {
            System.out.println("User not found");
        }
        
        Optional<String> result2 = findUserOptional(999);
        System.out.println("User found: " + result2.orElse("Not found"));
    }
    
    private static void demonstrateExceptionFlowControlAntiPattern() {
        System.out.println("Anti-pattern 4: Exception for flow control");
        
        // Bad: Using exception for normal flow
        try {
            for (int i = 0; i < 10; i++) {
                if (i == 5) {
                    throw new RuntimeException("Break condition");
                }
                System.out.print(i + " ");
            }
        } catch (RuntimeException e) {
            System.out.println("\nUsed exception to break loop");
        }
        
        // Good: Normal control flow
        for (int i = 0; i < 10; i++) {
            if (i == 5) {
                break;
            }
            System.out.print(i + " ");
        }
        System.out.println("\nUsed normal break statement");
    }
    
    // Functional interface for resource operations
    @FunctionalInterface
    interface IOFunction<T, R> {
        R apply(T t) throws IOException;
    }
    
    // Custom exception classes
    static class ProcessingException extends Exception {
        public ProcessingException(String message) {
            super(message);
        }
        
        public ProcessingException(String message, Throwable cause) {
            super(message, cause);
        }
    }
    
    static class ValidationException extends Exception {
        public ValidationException(String message) {
            super(message);
        }
    }
    
    // User class for validation demo
    static class User {
        private final String name;
        private final String email;
        private final int age;
        
        public User(String name, String email, int age) {
            this.name = name;
            this.email = email;
            this.age = age;
        }
        
        @Override
        public String toString() {
            return String.format("User{name='%s', email='%s', age=%d}", name, email, age);
        }
    }
    
    // Fluent validator
    static class UserValidator {
        private String name;
        private String email;
        private int age;
        
        public UserValidator validateName(String name) throws ValidationException {
            if (name == null || name.trim().isEmpty()) {
                throw new ValidationException("Name cannot be null or empty");
            }
            this.name = name;
            return this;
        }
        
        public UserValidator validateEmail(String email) throws ValidationException {
            if (email == null || !email.contains("@")) {
                throw new ValidationException("Invalid email format");
            }
            this.email = email;
            return this;
        }
        
        public UserValidator validateAge(int age) throws ValidationException {
            if (age < 0 || age > 150) {
                throw new ValidationException("Age must be between 0 and 150");
            }
            this.age = age;
            return this;
        }
        
        public User getUser() {
            return new User(name, email, age);
        }
    }
    
    // Simple Circuit Breaker implementation
    static class CircuitBreaker {
        private final int failureThreshold;
        private final long timeoutMillis;
        private int failureCount;
        private long lastFailureTime;
        private State state = State.CLOSED;
        
        enum State {
            CLOSED, OPEN, HALF_OPEN
        }
        
        public CircuitBreaker(int failureThreshold, long timeoutMillis) {
            this.failureThreshold = failureThreshold;
            this.timeoutMillis = timeoutMillis;
        }
        
        public <T> T execute(Supplier<T> operation) throws Exception {
            if (state == State.OPEN) {
                if (System.currentTimeMillis() - lastFailureTime > timeoutMillis) {
                    state = State.HALF_OPEN;
                } else {
                    throw new RuntimeException("Circuit breaker is OPEN");
                }
            }
            
            try {
                T result = operation.get();
                onSuccess();
                return result;
            } catch (Exception e) {
                onFailure();
                throw e;
            }
        }
        
        private void onSuccess() {
            failureCount = 0;
            state = State.CLOSED;
        }
        
        private void onFailure() {
            failureCount++;
            lastFailureTime = System.currentTimeMillis();
            
            if (failureCount >= failureThreshold) {
                state = State.OPEN;
            }
        }
    }
}
