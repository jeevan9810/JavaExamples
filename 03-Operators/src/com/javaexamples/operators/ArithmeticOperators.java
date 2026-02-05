package com.javaexamples.operators;

/**
 * ArithmeticOperators - Demonstrates arithmetic operations in Java
 * 
 * This program shows:
 * - Basic arithmetic operations (+, -, *, /, %)
 * - Integer vs floating-point division
 * - Operator precedence
 * - Type promotion in arithmetic expressions
 * - Special cases (overflow, division by zero)
 * - Real-world calculation examples
 * 
 * @author Java Examples
 * @version 1.0
 * @since 1.0
 */
public class ArithmeticOperators {
    
    /**
     * Main method to demonstrate arithmetic operators
     * 
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        System.out.println("=== Arithmetic Operators Demo ===\n");
        
        // Demonstrate basic arithmetic operations
        demonstrateBasicArithmetic();
        
        // Show integer vs floating-point division
        demonstrateDivisionTypes();
        
        // Demonstrate modulus operator
        demonstrateModulus();
        
        // Show operator precedence
        demonstratePrecedence();
        
        // Demonstrate type promotion
        demonstrateTypePromotion();
        
        // Show special cases
        demonstrateSpecialCases();
        
        // Real-world calculation examples
        demonstrateRealWorldCalculations();
    }
    
    /**
     * Demonstrates basic arithmetic operations
     */
    private static void demonstrateBasicArithmetic() {
        System.out.println("1. Basic Arithmetic Operations:");
        
        // Integer arithmetic
        int a = 15, b = 4;
        System.out.println("Integer arithmetic (a = " + a + ", b = " + b + "):");
        System.out.println("  Addition: " + a + " + " + b + " = " + (a + b));
        System.out.println("  Subtraction: " + a + " - " + b + " = " + (a - b));
        System.out.println("  Multiplication: " + a + " * " + b + " = " + (a * b));
        System.out.println("  Division: " + a + " / " + b + " = " + (a / b));
        System.out.println("  Modulus: " + a + " % " + b + " = " + (a % b));
        
        // Floating-point arithmetic
        double x = 15.5, y = 4.2;
        System.out.println("\nFloating-point arithmetic (x = " + x + ", y = " + y + "):");
        System.out.println("  Addition: " + x + " + " + y + " = " + (x + y));
        System.out.println("  Subtraction: " + x + " - " + y + " = " + (x - y));
        System.out.println("  Multiplication: " + x + " * " + y + " = " + (x * y));
        System.out.println("  Division: " + x + " / " + y + " = " + (x / y));
        System.out.println("  Modulus: " + x + " % " + y + " = " + (x % y));
        
        System.out.println();
    }
    
    /**
     * Demonstrates difference between integer and floating-point division
     */
    private static void demonstrateDivisionTypes() {
        System.out.println("2. Integer vs Floating-Point Division:");
        
        // Integer division (truncates decimal)
        int intDiv1 = 10 / 3;
        int intDiv2 = 10 / 4;
        int intDiv3 = -10 / 3;
        
        System.out.println("Integer division (truncates):");
        System.out.println("  10 / 3 = " + intDiv1);
        System.out.println("  10 / 4 = " + intDiv2);
        System.out.println("  -10 / 3 = " + intDiv3);
        
        // Floating-point division (preserves decimal)
        double floatDiv1 = 10.0 / 3;
        double floatDiv2 = 10 / 4.0;
        double floatDiv3 = -10.0 / 3;
        
        System.out.println("\nFloating-point division (preserves decimal):");
        System.out.println("  10.0 / 3 = " + floatDiv1);
        System.out.println("  10 / 4.0 = " + floatDiv2);
        System.out.println("  -10.0 / 3 = " + floatDiv3);
        
        // Mixed type division
        double mixedDiv = 10 / 3;  // Still integer division, then promoted to double
        double correctMixed = 10.0 / 3;  // Floating-point division
        
        System.out.println("\nMixed type division:");
        System.out.println("  10 / 3 (as double) = " + mixedDiv);
        System.out.println("  10.0 / 3 = " + correctMixed);
        
        System.out.println();
    }
    
    /**
     * Demonstrates modulus operator with different scenarios
     */
    private static void demonstrateModulus() {
        System.out.println("3. Modulus Operator Examples:");
        
        // Positive numbers
        System.out.println("Positive numbers:");
        for (int i = 0; i < 5; i++) {
            System.out.println("  " + i + " % 3 = " + (i % 3));
        }
        
        // Negative numbers
        System.out.println("\nNegative numbers:");
        System.out.println("  -10 % 3 = " + (-10 % 3));
        System.out.println("  10 % -3 = " + (10 % -3));
        System.out.println("  -10 % -3 = " + (-10 % -3));
        
        // Floating-point modulus
        System.out.println("\nFloating-point modulus:");
        System.out.println("  10.5 % 3.2 = " + (10.5 % 3.2));
        System.out.println("  7.8 % 2.5 = " + (7.8 % 2.5));
        
        // Practical uses of modulus
        System.out.println("\nPractical uses:");
        int number = 12345;
        System.out.println("  Last digit of " + number + ": " + (number % 10));
        System.out.println("  Is " + number + " even? " + (number % 2 == 0));
        System.out.println("  Is " + number + " divisible by 3? " + (number % 3 == 0));
        
        System.out.println();
    }
    
    /**
     * Demonstrates operator precedence
     */
    private static void demonstratePrecedence() {
        System.out.println("4. Operator Precedence:");
        
        int a = 10, b = 5, c = 2;
        
        // Multiplication before addition
        int result1 = a + b * c;  // 10 + (5 * 2) = 20
        int result2 = (a + b) * c;  // (10 + 5) * 2 = 30
        
        System.out.println("Precedence examples (a = " + a + ", b = " + b + ", c = " + c + "):");
        System.out.println("  a + b * c = " + result1 + " (multiplication first)");
        System.out.println("  (a + b) * c = " + result2 + " (addition first due to parentheses)");
        
        // Complex expression
        int complex = a + b * c - a / b + c;
        int complexWithParens = (a + (b * c)) - (a / b) + c;
        
        System.out.println("\nComplex expression:");
        System.out.println("  a + b * c - a / b + c = " + complex);
        System.out.println("  (a + (b * c)) - (a / b) + c = " + complexWithParens);
        
        // Floating-point precedence
        double fpResult = 10.0 + 5.0 * 2.0 - 8.0 / 4.0;
        System.out.println("\nFloating-point precedence:");
        System.out.println("  10.0 + 5.0 * 2.0 - 8.0 / 4.0 = " + fpResult);
        
        System.out.println();
    }
    
    /**
     * Demonstrates type promotion in arithmetic expressions
     */
    private static void demonstrateTypePromotion() {
        System.out.println("5. Type Promotion in Arithmetic:");
        
        // byte and byte operations
        byte b1 = 10, b2 = 20;
        // byte byteResult = b1 + b2;  // Error: result promoted to int
        int byteResult = b1 + b2;     // Correct: result is int
        System.out.println("byte + byte = int: " + b1 + " + " + b2 + " = " + byteResult);
        
        // char and int operations
        char c = 'A';  // ASCII 65
        int charResult = c + 5;  // 65 + 5 = 70
        System.out.println("char + int = int: '" + c + "' + 5 = " + charResult + " (char: '" + (char)charResult + "')");
        
        // Mixed types
        short s = 100;
        long l = 200L;
        float f = 300.5f;
        double d = 400.75;
        
        double mixedResult = s + l + f + d;  // All promoted to double
        System.out.println("Mixed types (short + long + float + double): " + mixedResult);
        
        // Integer overflow demonstration
        int maxInt = Integer.MAX_VALUE;
        int overflowed = maxInt + 1;
        System.out.println("\nInteger overflow:");
        System.out.println("  MAX_VALUE: " + maxInt);
        System.out.println("  MAX_VALUE + 1: " + overflowed);
        
        // Using long to avoid overflow
        long safeAdd = (long) maxInt + 1;
        System.out.println("  (long)MAX_VALUE + 1: " + safeAdd);
        
        System.out.println();
    }
    
    /**
     * Demonstrates special cases and edge scenarios
     */
    private static void demonstrateSpecialCases() {
        System.out.println("6. Special Cases:");
        
        // Division by zero
        System.out.println("Division by zero:");
        
        try {
            int zeroDiv = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("  Integer division by zero: " + e.getMessage());
        }
        
        double infinityDiv = 10.0 / 0.0;
        double nanDiv = 0.0 / 0.0;
        System.out.println("  Floating-point 10.0 / 0.0: " + infinityDiv);
        System.out.println("  Floating-point 0.0 / 0.0: " + nanDiv);
        System.out.println("  Is NaN: " + Double.isNaN(nanDiv));
        System.out.println("  Is infinite: " + Double.isInfinite(infinityDiv));
        
        // Modulus with zero
        try {
            int modZero = 10 % 0;
        } catch (ArithmeticException e) {
            System.out.println("  Modulus by zero: " + e.getMessage());
        }
        
        double modZeroFloat = 10.0 % 0.0;
        System.out.println("  Floating-point modulus by zero: " + modZeroFloat);
        
        // Very large numbers
        System.out.println("\nVery large numbers:");
        double large1 = 1e308;
        double large2 = 1e308;
        double largeSum = large1 + large2;
        System.out.println("  1e308 + 1e308 = " + largeSum);
        System.out.println("  Is infinite: " + Double.isInfinite(largeSum));
        
        // Very small numbers
        System.out.println("\nVery small numbers:");
        double small1 = 1e-323;
        double small2 = 1e-323;
        double smallProduct = small1 * small2;
        System.out.println("  1e-323 * 1e-323 = " + smallProduct);
        System.out.println("  Is zero: " + (smallProduct == 0.0));
        
        System.out.println();
    }
    
    /**
     * Demonstrates real-world calculation examples
     */
    private static void demonstrateRealWorldCalculations() {
        System.out.println("7. Real-World Calculation Examples:");
        
        // Temperature conversion
        double celsius = 25.0;
        double fahrenheit = (celsius * 9.0 / 5.0) + 32.0;
        System.out.println("Temperature conversion:");
        System.out.println("  " + celsius + "°C = " + String.format("%.1f", fahrenheit) + "°F");
        
        // Simple interest calculation
        double principal = 1000.0;
        double rate = 5.0;  // 5%
        int time = 2;  // 2 years
        double interest = principal * rate * time / 100.0;
        double total = principal + interest;
        System.out.println("\nSimple interest calculation:");
        System.out.println("  Principal: $" + principal);
        System.out.println("  Rate: " + rate + "%");
        System.out.println("  Time: " + time + " years");
        System.out.println("  Interest: $" + String.format("%.2f", interest));
        System.out.println("  Total: $" + String.format("%.2f", total));
        
        // BMI calculation
        double weight = 70.5;  // kg
        double height = 1.75;  // meters
        double bmi = weight / (height * height);
        System.out.println("\nBMI calculation:");
        System.out.println("  Weight: " + weight + " kg");
        System.out.println("  Height: " + height + " m");
        System.out.println("  BMI: " + String.format("%.1f", bmi));
        
        // Distance calculation
        double speed = 60.0;  // km/h
        double timeHours = 2.5;  // hours
        double distance = speed * timeHours;
        System.out.println("\nDistance calculation:");
        System.out.println("  Speed: " + speed + " km/h");
        System.out.println("  Time: " + timeHours + " hours");
        System.out.println("  Distance: " + distance + " km");
        
        // Area calculations
        double radius = 5.0;
        double circleArea = Math.PI * radius * radius;
        double squareSide = 10.0;
        double squareArea = squareSide * squareSide;
        System.out.println("\nArea calculations:");
        System.out.println("  Circle (radius " + radius + "): " + String.format("%.2f", circleArea) + " square units");
        System.out.println("  Square (side " + squareSide + "): " + squareArea + " square units");
        
        System.out.println();
    }
    
    /**
     * Demonstrates compound assignment operators
     */
    public static void demonstrateCompoundAssignment() {
        System.out.println("8. Compound Assignment Operators:");
        
        int x = 10;
        System.out.println("Initial value: x = " + x);
        
        x += 5;  // x = x + 5
        System.out.println("x += 5: " + x);
        
        x -= 3;  // x = x - 3
        System.out.println("x -= 3: " + x);
        
        x *= 2;  // x = x * 2
        System.out.println("x *= 2: " + x);
        
        x /= 4;  // x = x / 4
        System.out.println("x /= 4: " + x);
        
        x %= 3;  // x = x % 3
        System.out.println("x %= 3: " + x);
        
        System.out.println();
    }
}
