package com.javaexamples.basics;

/**
 * JavaHistory - Demonstrates Java version information and features
 * 
 * This program shows:
 * - How to check Java version
 * - Java features evolution
 * - System properties related to Java
 * 
 * @author Java Examples
 * @version 1.0
 * @since 1.0
 */
public class JavaHistory {
    
    /**
     * Main method to demonstrate Java version and history
     * 
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        // Display Java version information
        System.out.println("=== Java Version Information ===");
        System.out.println("Java Version: " + System.getProperty("java.version"));
        System.out.println("Java Vendor: " + System.getProperty("java.vendor"));
        System.out.println("Java Home: " + System.getProperty("java.home"));
        System.out.println("Java VM Name: " + System.getProperty("java.vm.name"));
        
        // Display current Java specification
        System.out.println("\n=== Java Specification ===");
        System.out.println("Specification Version: " + System.getProperty("java.specification.version"));
        System.out.println("Specification Vendor: " + System.getProperty("java.specification.vendor"));
        System.out.println("Specification Name: " + System.getProperty("java.specification.name"));
        
        // Display important Java milestones
        System.out.println("\n=== Java History Timeline ===");
        displayJavaHistory();
        
        // Display key features of modern Java
        System.out.println("\n=== Modern Java Features ===");
        displayModernFeatures();
    }
    
    /**
     * Displays important milestones in Java history
     */
    private static void displayJavaHistory() {
        System.out.println("1991: Project 'Oak' started by James Gosling");
        System.out.println("1995: Java 1.0 officially released");
        System.out.println("1998: Java 1.2 (Java 2) with Swing and Collections");
        System.out.println("2004: Java 5.0 with Generics, Annotations, Enums");
        System.out.println("2011: Java 7 with try-with-resources and Diamond operator");
        System.out.println("2014: Java 8 with Lambda expressions and Streams");
        System.out.println("2018: Java 11 LTS with var keyword and HTTP Client");
        System.out.println("2021: Java 17 LTS with Sealed Classes and Pattern Matching");
        System.out.println("2023: Java 21 LTS with Virtual Threads and Record Patterns");
    }
    
    /**
     * Displays key features of modern Java versions
     */
    private static void displayModernFeatures() {
        System.out.println("Lambda Expressions: Functional programming support");
        System.out.println("Stream API: Functional-style operations on collections");
        System.out.println("Optional: Container object for nullable values");
        System.out.println("Modules: Better organization and encapsulation");
        System.out.println("Records: Concise data carrier classes");
        System.out.println("Pattern Matching: Enhanced instanceof and switch expressions");
        System.out.println("Virtual Threads: Lightweight concurrency");
        System.out.println("Sealed Classes: Controlled inheritance hierarchies");
    }
}
