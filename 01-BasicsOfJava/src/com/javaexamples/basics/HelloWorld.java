package com.javaexamples.basics;

/**
 * HelloWorld - The classic first Java program
 * 
 * This program demonstrates the basic structure of a Java program including:
 * - Package declaration
 * - Class definition
 * - Main method (entry point)
 * - Print statement
 * - Comments
 * 
 * @author Java Examples
 * @version 1.0
 * @since 1.0
 */
public class HelloWorld {
    
    /**
     * The main method is the entry point of any Java application.
     * JVM starts execution from this method.
     * 
     * @param args Command line arguments passed to the program
     */
    public static void main(String[] args) {
        // Print "Hello, World!" to the console
        // System.out.println() prints the message and moves to next line
        System.out.println("Hello, World!");
        
        // Print a welcome message
        System.out.println("Welcome to Java Programming!");
        
        // Demonstrate basic output formatting
        System.out.println("This is your first Java program.");
        
        /* 
         * Multi-line comment explaining the program structure:
         * 1. Package: com.javaexamples.basics - Organizes related classes
         * 2. Import statements: Not needed for basic functionality
         * 3. Class: HelloWorld - Container for our code
         * 4. Main method: Entry point where execution begins
         * 5. Statements: Instructions that perform actions
         */
    }
}
