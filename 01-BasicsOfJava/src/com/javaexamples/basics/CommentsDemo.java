package com.javaexamples.basics;

/**
 * CommentsDemo - Demonstrates all types of comments in Java
 * 
 * This program shows:
 * 1. Single-line comments (//)
 * 2. Multi-line comments (/* */)
 * 3. Javadoc comments (/** */)
 * 4. Best practices for commenting
 * 
 * @author Java Examples
 * @version 1.0
 * @since 1.0
 * @see <a href="https://docs.oracle.com/javase/8/docs/technotes/tools/windows/javadoc.html">Javadoc Documentation</a>
 */
public class CommentsDemo {
    
    // Instance variable with single-line comment
    private String message = "This is a demonstration of comments";
    
    /*
     * Multi-line comment explaining the purpose of this variable.
     * This variable stores a counter that tracks how many times
     * the demonstrateComments method has been called.
     * It's initialized to zero and incremented with each call.
     */
    private int counter = 0;
    
    /**
     * Default constructor for CommentsDemo class.
     * 
     * This constructor initializes the object with default values.
     * The message is set to a default demonstration text,
     * and the counter starts at zero.
     * 
     * @since 1.0
     */
    public CommentsDemo() {
        // Constructor body - initialization happens here
        System.out.println("CommentsDemo object created");
    }
    
    /**
     * Main method - entry point of the program.
     * 
     * This method demonstrates all types of comments by:
     * 1. Creating an instance of CommentsDemo
     * 2. Calling methods that show different comment types
     * 3. Displaying the results
     * 
     * @param args Command line arguments passed to the program.
     *             This program doesn't use any command line arguments,
     *             but the parameter is required by Java specification.
     */
    public static void main(String[] args) {
        // Create an instance of CommentsDemo
        CommentsDemo demo = new CommentsDemo();
        
        // Demonstrate different types of comments
        demo.demonstrateComments();
        
        // Show Javadoc usage
        demo.showJavadocExamples();
        
        // Display final message
        System.out.println("Comment demonstration completed!");
    }
    
    /**
     * Demonstrates various types of comments in Java code.
     * 
     * This method shows practical examples of:
     * - Single-line comments for brief explanations
     * - Multi-line comments for detailed explanations
     * - Inline comments for specific line explanations
     * - Commented-out code (not recommended in production)
     * 
     * @return void - This method doesn't return any value
     */
    public void demonstrateComments() {
        System.out.println("\n=== Demonstrating Comments ===");
        
        // Single-line comment explaining the next line
        System.out.println("Single-line comments start with //");
        
        /* 
         * Multi-line comment explaining a block of code
         * The following lines demonstrate basic arithmetic operations
         * and show how comments can explain complex logic
         */
        int a = 10; // Inline comment explaining variable initialization
        int b = 20; // Another inline comment
        
        int sum = a + b; // Calculate sum of two numbers
        int product = a * b; // Calculate product of two numbers
        
        System.out.println("Sum: " + sum); // Display the sum
        System.out.println("Product: " + product); // Display the product
        
        /*
         * This is a multi-line comment that explains
         * a more complex concept. In this case, we're
         * demonstrating how comments can be used to
         * temporarily disable code during debugging.
         */
        
        // Commented-out code (not recommended for production)
        // System.out.println("This line is commented out");
        // int debugValue = 100;
        // System.out.println("Debug value: " + debugValue);
        
        // Increment the counter
        counter++;
        
        // Display current counter value
        System.out.println("Method called " + counter + " time(s)");
    }
    
    /**
     * Shows examples of Javadoc comments and their tags.
     * 
     * This method demonstrates common Javadoc tags:
     * @param input A string parameter to process
     * @return The processed string with additional information
     * @throws IllegalArgumentException if the input is null or empty
     * @see String#toUpperCase() for string conversion
     * @since 1.0
     * @deprecated This method is deprecated, use processInputV2 instead
     */
    @Deprecated
    public String showJavadocExamples(String input) {
        // Check for null or empty input
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("Input cannot be null or empty");
        }
        
        // Process the input
        String result = input.toUpperCase(); // Convert to uppercase
        result += " [PROCESSED]"; // Add processing indicator
        
        return result;
    }
    
    /**
     * Shows Javadoc examples without parameters.
     * 
     * This method demonstrates Javadoc comments for methods
     * without parameters and shows various comment styles.
     * 
     * @return A formatted string showing current status
     */
    public String showJavadocExamples() {
        System.out.println("\n=== Javadoc Examples ===");
        
        // Demonstrate Javadoc method with parameter
        try {
            String result = showJavadocExamples("hello world");
            System.out.println("Processed result: " + result);
        } catch (IllegalArgumentException e) {
            System.err.println("Error: " + e.getMessage());
        }
        
        // Return status information
        return "Javadoc demonstration completed. Counter: " + counter;
    }
    
    /**
     * Demonstrates best practices for commenting.
     * 
     * <p>This method shows examples of good commenting practices:
     * <ul>
     *   <li>Comment WHY, not WHAT</li>
     *   <li>Keep comments up-to-date</li>
     *   <li>Use meaningful variable names to reduce need for comments</li>
     *   <li>Use Javadoc for public APIs</li>
     * </ul>
     * </p>
     * 
     * <p>Bad comment example:</p>
     * <pre>
     * // Increment i by 1
     * i++;
     * </pre>
     * 
     * <p>Good comment example:</p>
     * <pre>
     * // Move to next array element
     * i++;
     * </pre>
     * 
     * @return void
     */
    public void showBestPractices() {
        // Good: Comment explains WHY, not WHAT
        int retryCount = 0;
        final int MAX_RETRIES = 3;
        
        while (retryCount < MAX_RETRIES) {
            // Attempt operation with exponential backoff
            // This prevents overwhelming the server during retries
            try {
                // Simulate operation that might fail
                Thread.sleep(100 * (long) Math.pow(2, retryCount));
                break; // Success - exit retry loop
            } catch (InterruptedException e) {
                retryCount++; // Increment retry counter for next attempt
                if (retryCount == MAX_RETRIES) {
                    // Log final failure after exhausting all retries
                    System.err.println("Operation failed after " + MAX_RETRIES + " attempts");
                }
            }
        }
    }
}
