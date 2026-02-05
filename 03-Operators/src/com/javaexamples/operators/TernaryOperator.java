package com.javaexamples.operators;

/**
 * TernaryOperator - Demonstrates the ternary (conditional) operator in Java
 * 
 * This program shows:
 * - Basic ternary operator syntax
 * - Nested ternary operators
 * - Ternary vs if-else comparison
 * - Type inference in ternary expressions
 * - Common use cases and patterns
 * - Performance considerations
 * - Best practices and pitfalls
 * 
 * @author Java Examples
 * @version 1.0
 * @since 1.0
 */
public class TernaryOperator {
    
    /**
     * Main method to demonstrate ternary operator
     * 
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        System.out.println("=== Ternary Operator Demo ===\n");
        
        // Demonstrate basic ternary operator
        demonstrateBasicTernary();
        
        // Show nested ternary operators
        demonstrateNestedTernary();
        
        // Compare with if-else statements
        demonstrateTernaryVsIfElse();
        
        // Show type inference
        demonstrateTypeInference();
        
        // Common use cases
        demonstrateCommonUseCases();
        
        // Performance considerations
        demonstratePerformance();
        
        // Best practices and pitfalls
        demonstrateBestPractices();
    }
    
    /**
     * Demonstrates basic ternary operator usage
     */
    private static void demonstrateBasicTernary() {
        System.out.println("1. Basic Ternary Operator:");
        
        // Simple boolean condition
        int age = 20;
        String message = (age >= 18) ? "Adult" : "Minor";
        
        System.out.println("Basic usage:");
        System.out.println("  Age: " + age);
        System.out.println("  Result: " + message);
        System.out.println("  Expression: (age >= 18) ? \"Adult\" : \"Minor\"");
        
        // Numeric result
        int score = 85;
        int bonus = (score > 90) ? 100 : 50;
        
        System.out.println("\nNumeric result:");
        System.out.println("  Score: " + score);
        System.out.println("  Bonus: " + bonus);
        System.out.println("  Expression: (score > 90) ? 100 : 50");
        
        // Boolean result
        boolean isWeekend = true;
        String greeting = isWeekend ? "Have a great weekend!" : "Have a productive day!";
        
        System.out.println("\nBoolean condition:");
        System.out.println("  Is weekend: " + isWeekend);
        System.out.println("  Greeting: " + greeting);
        System.out.println("  Expression: isWeekend ? \"Have a great weekend!\" : \"Have a productive day!\"");
        
        // Character result
        char grade = 'B';
        String performance = (grade == 'A') ? "Excellent" : "Good";
        
        System.out.println("\nCharacter comparison:");
        System.out.println("  Grade: " + grade);
        System.out.println("  Performance: " + performance);
        System.out.println("  Expression: (grade == 'A') ? \"Excellent\" : \"Good\"");
        
        System.out.println();
    }
    
    /**
     * Demonstrates nested ternary operators
     */
    private static void demonstrateNestedTernary() {
        System.out.println("2. Nested Ternary Operators:");
        
        // Grade classification
        int score = 75;
        String grade = (score >= 90) ? "A" : 
                      (score >= 80) ? "B" : 
                      (score >= 70) ? "C" : 
                      (score >= 60) ? "D" : "F";
        
        System.out.println("Grade classification:");
        System.out.println("  Score: " + score);
        System.out.println("  Grade: " + grade);
        System.out.println("  Expression: (score >= 90) ? \"A\" : (score >= 80) ? \"B\" : (score >= 70) ? \"C\" : (score >= 60) ? \"D\" : \"F\"");
        
        // Number classification
        int number = 0;
        String classification = (number > 0) ? "Positive" : 
                             (number < 0) ? "Negative" : "Zero";
        
        System.out.println("\nNumber classification:");
        System.out.println("  Number: " + number);
        System.out.println("  Classification: " + classification);
        System.out.println("  Expression: (number > 0) ? \"Positive\" : (number < 0) ? \"Negative\" : \"Zero\"");
        
        // Temperature description
        double temperature = 22.5;
        String description = (temperature > 30) ? "Hot" : 
                           (temperature > 20) ? "Warm" : 
                           (temperature > 10) ? "Cool" : "Cold";
        
        System.out.println("\nTemperature description:");
        System.out.println("  Temperature: " + temperature + "°C");
        System.out.println("  Description: " + description);
        System.out.println("  Expression: (temperature > 30) ? \"Hot\" : (temperature > 20) ? \"Warm\" : (temperature > 10) ? \"Cool\" : \"Cold\"");
        
        System.out.println();
    }
    
    /**
     * Compares ternary operator with if-else statements
     */
    private static void demonstrateTernaryVsIfElse() {
        System.out.println("3. Ternary vs If-Else:");
        
        int value = 42;
        
        // Using ternary operator
        String ternaryResult = (value % 2 == 0) ? "Even" : "Odd";
        
        // Using if-else
        String ifElseResult;
        if (value % 2 == 0) {
            ifElseResult = "Even";
        } else {
            ifElseResult = "Odd";
        }
        
        System.out.println("Value: " + value);
        System.out.println("Ternary result: " + ternaryResult);
        System.out.println("If-else result: " + ifElseResult);
        
        // More complex example
        int age = 25;
        boolean hasLicense = true;
        
        // Ternary version
        String canDriveTernary = (age >= 18) ? 
                                (hasLicense ? "Can drive" : "Needs license") : 
                                "Too young to drive";
        
        // If-else version
        String canDriveIfElse;
        if (age >= 18) {
            if (hasLicense) {
                canDriveIfElse = "Can drive";
            } else {
                canDriveIfElse = "Needs license";
            }
        } else {
            canDriveIfElse = "Too young to drive";
        }
        
        System.out.println("\nComplex condition (Age: " + age + ", Has License: " + hasLicense + "):");
        System.out.println("Ternary: " + canDriveTernary);
        System.out.println("If-else: " + canDriveIfElse);
        
        System.out.println();
    }
    
    /**
     * Demonstrates type inference in ternary expressions
     */
    private static void demonstrateTypeInference() {
        System.out.println("4. Type Inference in Ternary:");
        
        // Same types - straightforward
        int a = 10, b = 20;
        int maxInt = (a > b) ? a : b;
        System.out.println("Same types (int): max = " + maxInt);
        
        // Different numeric types - promotion to larger type
        int x = 10;
        double y = 20.5;
        double maxMixed = (x > y) ? x : y;  // Result is double
        System.out.println("Different types (int, double): max = " + maxMixed);
        
        // Numeric and string - compilation error
        // String result = (true) ? 10 : "hello";  // Error: incompatible types
        
        // Object types
        String str1 = "Hello";
        String str2 = "World";
        Object result = (true) ? str1 : str2;  // Result is Object (common superclass)
        System.out.println("Object types: result = " + result);
        
        // Null and non-null
        String text = "Hello";
        String resultWithNull = (text != null) ? text : "Default";
        System.out.println("With null handling: " + resultWithNull);
        
        // Boxing in ternary
        int primitive = 10;
        Integer boxed = (primitive > 5) ? primitive : 0;  // Autoboxing occurs
        System.out.println("Boxing result: " + boxed + " (type: " + boxed.getClass().getSimpleName() + ")");
        
        // Character and integer
        char c = 'A';
        int charOrInt = (true) ? c : 65;  // Both promote to int
        System.out.println("Char and int: " + charOrInt);
        
        System.out.println();
    }
    
    /**
     * Demonstrates common use cases of ternary operator
     */
    private static void demonstrateCommonUseCases() {
        System.out.println("5. Common Use Cases:");
        
        // Default value assignment
        String username = null;
        String displayName = (username != null) ? username : "Guest";
        System.out.println("Default value: " + displayName);
        
        // Absolute value
        int number = -15;
        int absValue = (number >= 0) ? number : -number;
        System.out.println("Absolute value of " + number + ": " + absValue);
        
        // Maximum of two numbers
        int num1 = 25, num2 = 17;
        int maximum = (num1 > num2) ? num1 : num2;
        System.out.println("Maximum of " + num1 + " and " + num2 + ": " + maximum);
        
        // Minimum of two numbers
        int minimum = (num1 < num2) ? num1 : num2;
        System.out.println("Minimum of " + num1 + " and " + num2 + ": " + minimum);
        
        // Sign determination
        int testNum = -42;
        String sign = (testNum > 0) ? "Positive" : 
                     (testNum < 0) ? "Negative" : "Zero";
        System.out.println("Sign of " + testNum + ": " + sign);
        
        // Bounds checking
        int index = 5;
        int size = 10;
        String boundsMessage = (index >= 0 && index < size) ? 
                             "Valid index" : "Invalid index";
        System.out.println("Bounds check for index " + index + ": " + boundsMessage);
        
        // Conditional string formatting
        int itemCount = 1;
        String itemText = (itemCount == 1) ? "item" : "items";
        System.out.println("You have " + itemCount + " " + itemText);
        
        // Price formatting
        double price = 99.99;
        String priceDisplay = (price >= 100) ? 
                            String.format("$%.0f", price) : 
                            String.format("$%.2f", price);
        System.out.println("Price display: " + priceDisplay);
        
        // Status indicator
        boolean isActive = true;
        String status = isActive ? "🟢 Active" : "🔴 Inactive";
        System.out.println("Status: " + status);
        
        System.out.println();
    }
    
    /**
     * Demonstrates performance considerations
     */
    private static void demonstratePerformance() {
        System.out.println("6. Performance Considerations:");
        
        int iterations = 10000000;
        boolean condition = true;
        
        // Test ternary operator
        long startTime = System.nanoTime();
        int ternarySum = 0;
        for (int i = 0; i < iterations; i++) {
            ternarySum += condition ? 1 : 0;
        }
        long ternaryTime = System.nanoTime() - startTime;
        
        // Test if-else
        startTime = System.nanoTime();
        int ifElseSum = 0;
        for (int i = 0; i < iterations; i++) {
            if (condition) {
                ifElseSum += 1;
            } else {
                ifElseSum += 0;
            }
        }
        long ifElseTime = System.nanoTime() - startTime;
        
        System.out.println("Performance test (" + iterations + " iterations):");
        System.out.println("  Ternary operator: " + ternaryTime + " ns");
        System.out.println("  If-else statement: " + ifElseTime + " ns");
        System.out.println("  Difference: " + Math.abs(ternaryTime - ifElseTime) + " ns");
        System.out.println("  Results match: " + (ternarySum == ifElseSum));
        
        // Short-circuit evaluation
        String expensiveResult = expensiveOperation();
        String ternaryShortCircuit = true ? "fast" : expensiveResult;
        String ifElseShortCircuit;
        if (true) {
            ifElseShortCircuit = "fast";
        } else {
            ifElseShortCircuit = expensiveResult;
        }
        
        System.out.println("\nShort-circuit evaluation:");
        System.out.println("  Both ternary and if-else use short-circuit evaluation");
        System.out.println("  Expensive method not called when condition is true");
        
        System.out.println();
    }
    
    /**
     * Expensive operation method for performance testing
     */
    private static String expensiveOperation() {
        try {
            Thread.sleep(1);  // Simulate expensive operation
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return "expensive";
    }
    
    /**
     * Demonstrates best practices and common pitfalls
     */
    private static void demonstrateBestPractices() {
        System.out.println("7. Best Practices and Pitfalls:");
        
        // Good: Simple, readable ternary
        int age = 20;
        String category = (age >= 18) ? "Adult" : "Minor";
        System.out.println("Good practice - Simple: " + category);
        
        // Avoid: Too complex nested ternary
        int score = 85;
        // Bad: String badGrade = (score >= 90) ? "A" : (score >= 80) ? "B" : (score >= 70) ? "C" : (score >= 60) ? "D" : "F";
        
        // Better: Use if-else for complex logic
        String goodGrade;
        if (score >= 90) {
            goodGrade = "A";
        } else if (score >= 80) {
            goodGrade = "B";
        } else if (score >= 70) {
            goodGrade = "C";
        } else if (score >= 60) {
            goodGrade = "D";
        } else {
            goodGrade = "F";
        }
        System.out.println("Better practice - Complex logic: " + goodGrade);
        
        // Pitfall: Side effects in ternary
        int counter = 0;
        // Bad: String result = (counter++ > 0) ? "Positive" : "Zero";  // Side effect
        // Better: Separate the increment
        String result = (counter > 0) ? "Positive" : "Zero";
        counter++;
        System.out.println("Avoid side effects: " + result + ", counter: " + counter);
        
        // Good: Assignment with ternary
        String name = null;
        String safeName = (name != null) ? name : "Default";
        System.out.println("Null-safe assignment: " + safeName);
        
        // Pitfall: Incompatible types
        // Object badResult = (true) ? 10 : "hello";  // Compilation error
        
        // Good: Ensure compatible types
        Object goodResult = (true) ? Integer.valueOf(10) : "hello";
        System.out.println("Compatible types: " + goodResult);
        
        // Good: Using ternary for conditional return
        int max = getMax(15, 23);
        System.out.println("Conditional return: max(15, 23) = " + max);
        
        System.out.println();
    }
    
    /**
     * Helper method demonstrating ternary in return statement
     */
    private static int getMax(int a, int b) {
        return (a > b) ? a : b;
    }
    
    /**
     * Demonstrates advanced ternary patterns
     */
    public static void demonstrateAdvancedPatterns() {
        System.out.println("8. Advanced Ternary Patterns:");
        
        // Conditional method call
        boolean debug = true;
        String message = (debug) ? getDebugInfo() : "Production mode";
        System.out.println("Conditional method call: " + message);
        
        // Array bounds checking
        int[] array = {1, 2, 3};
        int index = 1;
        int value = (index >= 0 && index < array.length) ? array[index] : -1;
        System.out.println("Safe array access: " + value);
        
        // Conditional arithmetic
        int x = 10, y = 20;
        boolean add = true;
        int result = add ? (x + y) : (x - y);
        System.out.println("Conditional arithmetic: " + result);
        
        // String concatenation with condition
        String firstName = "John";
        String lastName = "Doe";
        String fullName = (lastName != null) ? firstName + " " + lastName : firstName;
        System.out.println("Conditional concatenation: " + fullName);
        
        // Multiple conditions in single ternary
        int score = 75;
        boolean passed = (score >= 60) ? true : false;
        String message2 = (score >= 90) ? "Excellent" : 
                         (score >= 80) ? "Good" : 
                         (passed) ? "Passed" : "Failed";
        System.out.println("Multi-condition result: " + message2);
        
        System.out.println();
    }
    
    /**
     * Helper method for debug info
     */
    private static String getDebugInfo() {
        return "Debug: " + System.currentTimeMillis();
    }
}
