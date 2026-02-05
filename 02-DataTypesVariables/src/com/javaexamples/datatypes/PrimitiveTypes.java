package com.javaexamples.datatypes;

/**
 * PrimitiveTypes - Demonstrates all 8 primitive data types in Java
 * 
 * This program shows:
 * - Declaration and initialization of primitive types
 * - Default values
 * - Size and range information
 * - Memory usage
 * - Common operations with primitives
 * 
 * @author Java Examples
 * @version 1.0
 * @since 1.0
 */
public class PrimitiveTypes {
    
    // Instance variables with default values
    private byte byteVar;           // Default: 0
    private short shortVar;         // Default: 0
    private int intVar;             // Default: 0
    private long longVar;           // Default: 0L
    private float floatVar;         // Default: 0.0f
    private double doubleVar;       // Default: 0.0d
    private boolean booleanVar;     // Default: false
    private char charVar;           // Default: '\u0000'
    
    /**
     * Main method to demonstrate primitive data types
     * 
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        // Create an instance to show default values
        PrimitiveTypes demo = new PrimitiveTypes();
        
        System.out.println("=== Primitive Data Types Demo ===\n");
        
        // Display default values
        demo.displayDefaultValues();
        
        // Demonstrate initialized values
        demo.displayInitializedValues();
        
        // Show size and range information
        demo.displaySizeAndRange();
        
        // Demonstrate common operations
        demo.demonstrateOperations();
        
        // Show special cases
        demo.demonstrateSpecialCases();
    }
    
    /**
     * Displays default values of primitive data types
     */
    public void displayDefaultValues() {
        System.out.println("1. Default Values:");
        System.out.println("byteVar: " + byteVar);
        System.out.println("shortVar: " + shortVar);
        System.out.println("intVar: " + intVar);
        System.out.println("longVar: " + longVar);
        System.out.println("floatVar: " + floatVar);
        System.out.println("doubleVar: " + doubleVar);
        System.out.println("booleanVar: " + booleanVar);
        System.out.println("charVar: '" + charVar + "' (Unicode: " + (int)charVar + ")");
        System.out.println();
    }
    
    /**
     * Displays initialized values of primitive data types
     */
    public void displayInitializedValues() {
        System.out.println("2. Initialized Values:");
        
        // Integer types with various values
        byte byteValue = 127;              // Maximum byte value
        short shortValue = 32767;          // Maximum short value
        int intValue = 2147483647;         // Maximum int value
        long longValue = 9223372036854775807L;  // Maximum long value (note L suffix)
        
        // Floating-point types
        float floatValue = 3.14159f;       // Float value (note f suffix)
        double doubleValue = 3.141592653589793;  // Double value
        
        // Boolean and character
        boolean booleanValue = true;
        char charValue = 'A';              // Character
        char unicodeChar = '\u03A9';       // Greek letter Omega (Ω)
        
        // Display all values
        System.out.println("byteValue: " + byteValue);
        System.out.println("shortValue: " + shortValue);
        System.out.println("intValue: " + intValue);
        System.out.println("longValue: " + longValue);
        System.out.println("floatValue: " + floatValue);
        System.out.println("doubleValue: " + doubleValue);
        System.out.println("booleanValue: " + booleanValue);
        System.out.println("charValue: '" + charValue + "'");
        System.out.println("unicodeChar: '" + unicodeChar + "' (Unicode: " + (int)unicodeChar + ")");
        System.out.println();
    }
    
    /**
     * Displays size and range information for primitive types
     */
    public void displaySizeAndRange() {
        System.out.println("3. Size and Range Information:");
        
        // Use wrapper classes to get size information
        System.out.println("byte: " + Byte.BYTES + " bytes, Range: " + Byte.MIN_VALUE + " to " + Byte.MAX_VALUE);
        System.out.println("short: " + Short.BYTES + " bytes, Range: " + Short.MIN_VALUE + " to " + Short.MAX_VALUE);
        System.out.println("int: " + Integer.BYTES + " bytes, Range: " + Integer.MIN_VALUE + " to " + Integer.MAX_VALUE);
        System.out.println("long: " + Long.BYTES + " bytes, Range: " + Long.MIN_VALUE + " to " + Long.MAX_VALUE);
        System.out.println("float: " + Float.BYTES + " bytes, Range: " + Float.MIN_VALUE + " to " + Float.MAX_VALUE);
        System.out.println("double: " + Double.BYTES + " bytes, Range: " + Double.MIN_VALUE + " to " + Double.MAX_VALUE);
        System.out.println("boolean: 1 bit (theoretically), Values: " + Boolean.FALSE + " to " + Boolean.TRUE);
        System.out.println("char: " + Character.BYTES + " bytes, Range: " + (int)Character.MIN_VALUE + " to " + (int)Character.MAX_VALUE);
        System.out.println();
    }
    
    /**
     * Demonstrates common operations with primitive types
     */
    public void demonstrateOperations() {
        System.out.println("4. Common Operations:");
        
        // Arithmetic operations
        int a = 10, b = 3;
        System.out.println("Arithmetic Operations (a=10, b=3):");
        System.out.println("a + b = " + (a + b));      // Addition
        System.out.println("a - b = " + (a - b));      // Subtraction
        System.out.println("a * b = " + (a * b));      // Multiplication
        System.out.println("a / b = " + (a / b));      // Integer division
        System.out.println("a % b = " + (a % b));      // Modulus
        
        // Floating-point operations
        double x = 10.5, y = 3.2;
        System.out.println("\nFloating-point Operations (x=10.5, y=3.2):");
        System.out.println("x / y = " + (x / y));      // Double division
        System.out.println("x % y = " + (x % y));      // Double modulus
        
        // Character operations
        char c1 = 'A', c2 = 'B';
        System.out.println("\nCharacter Operations:");
        System.out.println("c1 = '" + c1 + "', c2 = '" + c2 + "'");
        System.out.println("c1 + c2 = " + (c1 + c2));  // Character addition (ASCII values)
        System.out.println("(char)(c1 + 1) = '" + (char)(c1 + 1) + "'");  // Next character
        
        // Boolean operations
        boolean bool1 = true, bool2 = false;
        System.out.println("\nBoolean Operations:");
        System.out.println("bool1 = " + bool1 + ", bool2 = " + bool2);
        System.out.println("bool1 && bool2 = " + (bool1 && bool2));  // Logical AND
        System.out.println("bool1 || bool2 = " + (bool1 || bool2));  // Logical OR
        System.out.println("!bool1 = " + (!bool1));                  // Logical NOT
        System.out.println();
    }
    
    /**
     * Demonstrates special cases and edge scenarios
     */
    public void demonstrateSpecialCases() {
        System.out.println("5. Special Cases:");
        
        // Integer overflow and underflow
        System.out.println("Integer Overflow/Underflow:");
        int maxInt = Integer.MAX_VALUE;
        int minInt = Integer.MIN_VALUE;
        System.out.println("MAX_VALUE: " + maxInt);
        System.out.println("MAX_VALUE + 1: " + (maxInt + 1));  // Overflow
        System.out.println("MIN_VALUE: " + minInt);
        System.out.println("MIN_VALUE - 1: " + (minInt - 1));  // Underflow
        
        // Floating-point special values
        System.out.println("\nFloating-point Special Values:");
        System.out.println("Double.POSITIVE_INFINITY: " + Double.POSITIVE_INFINITY);
        System.out.println("Double.NEGATIVE_INFINITY: " + Double.NEGATIVE_INFINITY);
        System.out.println("Double.NaN: " + Double.NaN);
        System.out.println("0.0 / 0.0: " + (0.0 / 0.0));  // NaN
        System.out.println("1.0 / 0.0: " + (1.0 / 0.0));  // Infinity
        
        // Character escape sequences
        System.out.println("\nCharacter Escape Sequences:");
        System.out.println("Newline: \\n -> " + "Hello\nWorld");
        System.out.println("Tab: \\t -> " + "Hello\tWorld");
        System.out.println("Backslash: \\\\ -> " + "Hello\\World");
        System.out.println("Quote: \\\" -> " + "Hello\"World");
        System.out.println("Single quote: \\' -> " + "Hello\'World");
        
        // Type promotion in expressions
        System.out.println("\nType Promotion:");
        byte b1 = 10, b2 = 20;
        // byte result = b1 + b2;  // Error: result promoted to int
        int result = b1 + b2;       // Correct: promoted to int
        System.out.println("byte + byte = int: " + b1 + " + " + b2 + " = " + result);
        
        // Long literal with L suffix
        long bigNumber = 1234567890123456789L;  // Must use L for long literals
        System.out.println("Long literal with L: " + bigNumber);
        
        // Float literal with F suffix
        float pi = 3.14159f;  // Must use f for float literals
        System.out.println("Float literal with f: " + pi);
        
        System.out.println();
    }
}
