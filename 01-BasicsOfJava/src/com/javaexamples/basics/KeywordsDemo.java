package com.javaexamples.basics;

/**
 * KeywordsDemo - Demonstrates Java reserved keywords
 * 
 * This program shows examples of various Java keywords:
 * - Data type keywords
 * - Control flow keywords
 * - Modifier keywords
 * - Object-oriented keywords
 * - Exception handling keywords
 * - Other important keywords
 * 
 * Note: This program demonstrates usage of keywords, not all 67 keywords
 * as some cannot be practically shown in a simple program.
 * 
 * @author Java Examples
 * @version 1.0
 * @since 1.0
 */
public class KeywordsDemo {
    
    // Static variable - demonstrates 'static' keyword
    private static int instanceCount = 0;
    
    // Final variable - demonstrates 'final' keyword
    private final int id;
    
    // Volatile variable - demonstrates 'volatile' keyword
    private volatile boolean isActive = false;
    
    /**
     * Constructor - demonstrates 'this' keyword
     * 
     * @param id Unique identifier for the object
     */
    public KeywordsDemo(int id) {
        this.id = id; // 'this' refers to current instance
        instanceCount++; // Access static variable
    }
    
    /**
     * Main method - entry point of the program
     * Demonstrates various keywords in action
     * 
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        // Create instances to demonstrate 'new' keyword
        KeywordsDemo obj1 = new KeywordsDemo(1);
        KeywordsDemo obj2 = new KeywordsDemo(2);
        
        // Demonstrate control flow keywords
        demonstrateControlFlow();
        
        // Demonstrate exception handling keywords
        demonstrateExceptionHandling();
        
        // Demonstrate other keywords
        demonstrateOtherKeywords();
        
        // Display final information
        System.out.println("Total instances created: " + instanceCount);
    }
    
    /**
     * Demonstrates control flow keywords: if, else, switch, for, while, break, continue
     */
    private static void demonstrateControlFlow() {
        System.out.println("\n=== Control Flow Keywords ===");
        
        // if-else keywords
        int number = 10;
        if (number > 5) {
            System.out.println("Number is greater than 5");
        } else {
            System.out.println("Number is not greater than 5");
        }
        
        // switch keyword
        int day = 3;
        switch (day) {
            case 1:
                System.out.println("Monday");
                break; // break keyword
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            default:
                System.out.println("Other day");
        }
        
        // for loop keyword
        System.out.print("For loop: ");
        for (int i = 0; i < 3; i++) {
            if (i == 1) {
                continue; // continue keyword
            }
            System.out.print(i + " ");
        }
        System.out.println();
        
        // while loop keyword
        int count = 0;
        System.out.print("While loop: ");
        while (count < 3) {
            System.out.print(count + " ");
            count++;
        }
        System.out.println();
    }
    
    /**
     * Demonstrates exception handling keywords: try, catch, finally, throw, throws
     */
    private static void demonstrateExceptionHandling() {
        System.out.println("\n=== Exception Handling Keywords ===");
        
        try {
            // try keyword - start of exception handling block
            demonstrateThrow();
        } catch (Exception e) {
            // catch keyword - handle exception
            System.out.println("Caught exception: " + e.getMessage());
        } finally {
            // finally keyword - always executed
            System.out.println("Finally block executed");
        }
    }
    
    /**
     * Method that demonstrates 'throw' and 'throws' keywords
     * 
     * @throws Exception Demonstrates throws keyword
     */
    private static void demonstrateThrow() throws Exception {
        // throw keyword - explicitly throw an exception
        throw new Exception("This is a manually thrown exception");
    }
    
    /**
     * Demonstrates other important keywords
     */
    private static void demonstrateOtherKeywords() {
        System.out.println("\n=== Other Keywords ===");
        
        // Data type keywords
        byte byteVar = 127;
        short shortVar = 32767;
        int intVar = 2147483647;
        long longVar = 9223372036854775807L;
        float floatVar = 3.14f;
        double doubleVar = 3.14159;
        char charVar = 'A';
        boolean booleanVar = true;
        
        System.out.println("Data Types:");
        System.out.println("byte: " + byteVar);
        System.out.println("short: " + shortVar);
        System.out.println("int: " + intVar);
        System.out.println("long: " + longVar);
        System.out.println("float: " + floatVar);
        System.out.println("double: " + doubleVar);
        System.out.println("char: " + charVar);
        System.out.println("boolean: " + booleanVar);
        
        // return keyword
        String result = getGreeting();
        System.out.println("Method return: " + result);
        
        // instanceof keyword
        Object obj = "Hello";
        if (obj instanceof String) {
            System.out.println("obj is an instance of String");
        }
    }
    
    /**
     * Method demonstrating 'return' keyword
     * 
     * @return A greeting message
     */
    private static String getGreeting() {
        return "Hello from return keyword!"; // return keyword
    }
    
    /**
     * Override toString() method - demonstrates 'override' concept
     * 
     * @return String representation of the object
     */
    @Override // Annotation indicating method override
    public String toString() {
        return "KeywordsDemo{id=" + id + "}";
    }
}
