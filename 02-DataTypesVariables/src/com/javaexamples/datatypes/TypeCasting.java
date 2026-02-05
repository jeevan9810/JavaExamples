package com.javaexamples.datatypes;

/**
 * TypeCasting - Demonstrates type casting in Java
 * 
 * This program shows:
 * - Widening type casting (automatic)
 * - Narrowing type casting (manual)
 * - Type promotion in expressions
 * - Casting between primitive types
 * - Potential data loss
 * - Best practices for type casting
 * 
 * @author Java Examples
 * @version 1.0
 * @since 1.0
 */
public class TypeCasting {
    
    /**
     * Main method to demonstrate type casting
     * 
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        System.out.println("=== Type Casting Demo ===\n");
        
        // Demonstrate widening type casting
        demonstrateWideningCasting();
        
        // Demonstrate narrowing type casting
        demonstrateNarrowingCasting();
        
        // Show type promotion in expressions
        demonstrateTypePromotion();
        
        // Demonstrate casting with floating-point numbers
        demonstrateFloatingPointCasting();
        
        // Show potential data loss
        demonstrateDataLoss();
        
        // Best practices and common pitfalls
        demonstrateBestPractices();
    }
    
    /**
     * Demonstrates widening type casting (automatic)
     */
    private static void demonstrateWideningCasting() {
        System.out.println("1. Widening Type Casting (Automatic):");
        System.out.println("Conversion path: byte → short → int → long → float → double\n");
        
        // byte to int
        byte byteValue = 100;
        int intValue = byteValue;  // Automatic conversion
        System.out.println("byte to int: " + byteValue + " → " + intValue);
        
        // int to long
        long longValue = intValue;  // Automatic conversion
        System.out.println("int to long: " + intValue + " → " + longValue);
        
        // long to float
        float floatValue = longValue;  // Automatic conversion
        System.out.println("long to float: " + longValue + " → " + floatValue);
        
        // float to double
        double doubleValue = floatValue;  // Automatic conversion
        System.out.println("float to double: " + floatValue + " → " + doubleValue);
        
        // char to int
        char charValue = 'A';
        int charToInt = charValue;  // Automatic conversion
        System.out.println("char to int: '" + charValue + "' → " + charToInt + " (ASCII value)");
        
        System.out.println("✓ No data loss in widening conversion\n");
    }
    
    /**
     * Demonstrates narrowing type casting (manual)
     */
    private static void demonstrateNarrowingCasting() {
        System.out.println("2. Narrowing Type Casting (Manual):");
        System.out.println("Conversion path: double → float → long → int → short → byte\n");
        
        // double to float
        double doubleValue = 123.456;
        float floatValue = (float) doubleValue;  // Manual casting
        System.out.println("double to float: " + doubleValue + " → " + floatValue);
        
        // float to long
        long longValue = (long) floatValue;  // Manual casting (truncates decimal)
        System.out.println("float to long: " + floatValue + " → " + longValue);
        
        // long to int
        int intValue = (int) longValue;  // Manual casting
        System.out.println("long to int: " + longValue + " → " + intValue);
        
        // int to short
        short shortValue = (short) intValue;  // Manual casting
        System.out.println("int to short: " + intValue + " → " + shortValue);
        
        // short to byte
        byte byteValue = (byte) shortValue;  // Manual casting
        System.out.println("short to byte: " + shortValue + " → " + byteValue);
        
        // int to char
        int unicodeValue = 65;
        char charValue = (char) unicodeValue;  // Manual casting
        System.out.println("int to char: " + unicodeValue + " → '" + charValue + "'");
        
        System.out.println("⚠ Potential data loss in narrowing conversion\n");
    }
    
    /**
     * Demonstrates type promotion in expressions
     */
    private static void demonstrateTypePromotion() {
        System.out.println("3. Type Promotion in Expressions:");
        
        // Byte and byte operations
        byte b1 = 10, b2 = 20;
        // byte result = b1 + b2;  // Error: result promoted to int
        int result = b1 + b2;     // Correct: automatically promoted to int
        System.out.println("byte + byte = int: " + b1 + " + " + b2 + " = " + result);
        
        // Mixed type operations
        int intVal = 100;
        double doubleVal = 50.5;
        double mixedResult = intVal + doubleVal;  // int promoted to double
        System.out.println("int + double = double: " + intVal + " + " + doubleVal + " = " + mixedResult);
        
        // Character operations
        char c1 = 'A', c2 = 'B';
        int charResult = c1 + c2;  // chars promoted to int
        System.out.println("char + char = int: '" + c1 + "' + '" + c2 + "' = " + charResult);
        
        // Long operations
        long longVal = 1000L;
        int intVal2 = 500;
        long longResult = longVal + intVal2;  // int promoted to long
        System.out.println("long + int = long: " + longVal + " + " + intVal2 + " = " + longResult);
        
        System.out.println();
    }
    
    /**
     * Demonstrates casting with floating-point numbers
     */
    private static void demonstrateFloatingPointCasting() {
        System.out.println("4. Floating-Point Casting:");
        
        // Double to int (truncation)
        double pi = 3.14159;
        int intPi = (int) pi;  // Truncates decimal part
        System.out.println("double to int: " + pi + " → " + intPi + " (decimal truncated)");
        
        // Float to int
        float temperature = 98.6f;
        int intTemp = (int) temperature;
        System.out.println("float to int: " + temperature + " → " + intTemp + " (decimal truncated)");
        
        // Rounding instead of truncating
        int roundedPi = (int) Math.round(pi);
        System.out.println("Rounded: " + pi + " → " + roundedPi);
        
        // Scientific notation
        double scientific = 1.23e5;  // 123000.0
        int scientificInt = (int) scientific;
        System.out.println("Scientific notation: " + scientific + " → " + scientificInt);
        
        // Very large numbers
        double bigDouble = Double.MAX_VALUE;
        long bigLong = (long) bigDouble;
        System.out.println("Max double to long: " + bigDouble + " → " + bigLong);
        
        System.out.println();
    }
    
    /**
     * Demonstrates potential data loss in casting
     */
    private static void demonstrateDataLoss() {
        System.out.println("5. Data Loss Examples:");
        
        // Integer overflow
        int largeInt = 300;
        byte smallByte = (byte) largeInt;  // 300 % 256 = 44
        System.out.println("int to byte overflow: " + largeInt + " → " + smallByte);
        
        // Negative number conversion
        int negativeInt = -100;
        char negativeChar = (char) negativeInt;
        System.out.println("int to char (negative): " + negativeInt + " → " + (int)negativeChar);
        
        // Precision loss
        double precise = 123.456789;
        float lessPrecise = (float) precise;
        System.out.println("Precision loss: " + precise + " → " + lessPrecise);
        
        // Sign extension
        byte negativeByte = -1;
        int signExtended = negativeByte;  // Sign extension occurs
        int unsigned = negativeByte & 0xFF;  // No sign extension
        System.out.println("Sign extension: " + negativeByte + " → " + signExtended + " (signed)");
        System.out.println("No sign extension: " + negativeByte + " → " + unsigned + " (unsigned)");
        
        // Floating-point to integer overflow
        double tooLarge = 1e20;
        int overflowed = (int) tooLarge;
        System.out.println("Overflow: " + tooLarge + " → " + overflowed);
        
        System.out.println();
    }
    
    /**
     * Demonstrates best practices for type casting
     */
    private static void demonstrateBestPractices() {
        System.out.println("6. Best Practices:");
        
        // Safe casting with range checking
        double value = 150.0;
        if (value >= Byte.MIN_VALUE && value <= Byte.MAX_VALUE) {
            byte safeByte = (byte) value;
            System.out.println("Safe casting: " + value + " → " + safeByte);
        } else {
            System.out.println("Unsafe casting: " + value + " exceeds byte range");
        }
        
        // Using Math.round() for better rounding
        double decimalValue = 3.7;
        int roundedValue = (int) Math.round(decimalValue);
        System.out.println("Better rounding: " + decimalValue + " → " + roundedValue);
        
        // Avoiding magic numbers
        final double CONVERSION_FACTOR = 0.453592;  // kg to pounds
        double kilograms = 70.0;
        double pounds = kilograms / CONVERSION_FACTOR;
        System.out.println("Unit conversion: " + kilograms + " kg = " + pounds + " lbs");
        
        // Using appropriate data types
        long population = 7_800_000_000L;  // Use long for large numbers
        System.out.println("World population: " + population);
        
        // BigDecimal for precise decimal calculations
        double price1 = 0.1, price2 = 0.2;
        System.out.println("Floating-point precision: " + (price1 + price2));  // May not be exactly 0.3
        
        System.out.println();
    }
    
    /**
     * Demonstrates casting in method calls
     */
    public static void demonstrateMethodCasting() {
        System.out.println("7. Casting in Method Calls:");
        
        // Method overloading with different types
        printValue(100);        // Calls int version
        printValue(100L);       // Calls long version
        printValue(100.0);      // Calls double version
        printValue((byte) 100); // Calls byte version
        
        // Explicit casting for method parameters
        double doubleValue = 123.456;
        processIntValue((int) doubleValue);  // Cast to int
        
        System.out.println();
    }
    
    // Overloaded methods for demonstration
    public static void printValue(byte value) {
        System.out.println("Byte value: " + value);
    }
    
    public static void printValue(int value) {
        System.out.println("Int value: " + value);
    }
    
    public static void printValue(long value) {
        System.out.println("Long value: " + value);
    }
    
    public static void printValue(double value) {
        System.out.println("Double value: " + value);
    }
    
    public static void processIntValue(int value) {
        System.out.println("Processing int value: " + value);
    }
    
    /**
     * Demonstrates casting with arrays
     */
    public static void demonstrateArrayCasting() {
        System.out.println("8. Array Casting:");
        
        // Primitive array casting
        int[] intArray = {1, 2, 3};
        // long[] longArray = intArray;  // Error: cannot cast arrays of primitives
        
        // Need to copy and cast each element
        long[] longArray = new long[intArray.length];
        for (int i = 0; i < intArray.length; i++) {
            longArray[i] = intArray[i];  // Automatic casting (widening)
        }
        System.out.println("int[] to long[]: " + java.util.Arrays.toString(intArray) + 
                          " → " + java.util.Arrays.toString(longArray));
        
        System.out.println();
    }
}
