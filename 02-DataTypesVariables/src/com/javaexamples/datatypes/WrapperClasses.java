package com.javaexamples.datatypes;

/**
 * WrapperClasses - Demonstrates wrapper classes and autoboxing/unboxing
 * 
 * This program shows:
 * - All 8 wrapper classes
 * - Autoboxing (primitive to wrapper)
 * - Unboxing (wrapper to primitive)
 * - Wrapper class methods
 * - Utility methods (parsing, conversion)
 * - Performance considerations
 * - Common use cases
 * 
 * @author Java Examples
 * @version 1.0
 * @since 1.0
 */
public class WrapperClasses {
    
    /**
     * Main method to demonstrate wrapper classes
     * 
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        System.out.println("=== Wrapper Classes Demo ===\n");
        
        // Demonstrate all wrapper classes
        demonstrateAllWrappers();
        
        // Show autoboxing and unboxing
        demonstrateAutoboxingUnboxing();
        
        // Demonstrate wrapper class methods
        demonstrateWrapperMethods();
        
        // Show parsing and conversion
        demonstrateParsingConversion();
        
        // Performance considerations
        demonstratePerformance();
        
        // Common use cases
        demonstrateUseCases();
    }
    
    /**
     * Demonstrates all 8 wrapper classes
     */
    private static void demonstrateAllWrappers() {
        System.out.println("1. All Wrapper Classes:");
        
        // Byte wrapper
        byte bytePrimitive = 100;
        Byte byteWrapper = Byte.valueOf(bytePrimitive);
        System.out.println("Byte: " + byteWrapper + " (size: " + Byte.BYTES + " bytes)");
        
        // Short wrapper
        short shortPrimitive = 1000;
        Short shortWrapper = Short.valueOf(shortPrimitive);
        System.out.println("Short: " + shortWrapper + " (size: " + Short.BYTES + " bytes)");
        
        // Integer wrapper
        int intPrimitive = 10000;
        Integer intWrapper = Integer.valueOf(intPrimitive);
        System.out.println("Integer: " + intWrapper + " (size: " + Integer.BYTES + " bytes)");
        
        // Long wrapper
        long longPrimitive = 100000L;
        Long longWrapper = Long.valueOf(longPrimitive);
        System.out.println("Long: " + longWrapper + " (size: " + Long.BYTES + " bytes)");
        
        // Float wrapper
        float floatPrimitive = 3.14f;
        Float floatWrapper = Float.valueOf(floatPrimitive);
        System.out.println("Float: " + floatWrapper + " (size: " + Float.BYTES + " bytes)");
        
        // Double wrapper
        double doublePrimitive = 3.14159;
        Double doubleWrapper = Double.valueOf(doublePrimitive);
        System.out.println("Double: " + doubleWrapper + " (size: " + Double.BYTES + " bytes)");
        
        // Boolean wrapper
        boolean booleanPrimitive = true;
        Boolean booleanWrapper = Boolean.valueOf(booleanPrimitive);
        System.out.println("Boolean: " + booleanWrapper);
        
        // Character wrapper
        char charPrimitive = 'A';
        Character charWrapper = Character.valueOf(charPrimitive);
        System.out.println("Character: '" + charWrapper + "' (size: " + Character.BYTES + " bytes)");
        
        System.out.println();
    }
    
    /**
     * Demonstrates autoboxing and unboxing
     */
    private static void demonstrateAutoboxingUnboxing() {
        System.out.println("2. Autoboxing and Unboxing:");
        
        // Autoboxing - primitive to wrapper (automatic)
        int primitiveInt = 100;
        Integer wrapperInt = primitiveInt;  // Autoboxing
        System.out.println("Autoboxing: int " + primitiveInt + " → Integer " + wrapperInt);
        
        // Unboxing - wrapper to primitive (automatic)
        Integer wrapperInt2 = 200;
        int primitiveInt2 = wrapperInt2;  // Unboxing
        System.out.println("Unboxing: Integer " + wrapperInt2 + " → int " + primitiveInt2);
        
        // Autoboxing in expressions
        Integer a = 10;
        Integer b = 20;
        Integer sum = a + b;  // Unboxing, addition, autoboxing
        System.out.println("Expression: " + a + " + " + b + " = " + sum);
        
        // Autoboxing in method calls
        printInteger(300);  // int autoboxed to Integer
        printInt(Integer.valueOf(400));  // Integer unboxed to int
        
        // Autoboxing with collections
        java.util.ArrayList<Integer> list = new java.util.ArrayList<>();
        list.add(500);  // int autoboxed to Integer
        list.add(Integer.valueOf(600));  // Already Integer
        System.out.println("ArrayList: " + list);
        
        System.out.println();
    }
    
    /**
     * Demonstrates wrapper class methods
     */
    private static void demonstrateWrapperMethods() {
        System.out.println("3. Wrapper Class Methods:");
        
        // Integer methods
        System.out.println("Integer Methods:");
        System.out.println("  MAX_VALUE: " + Integer.MAX_VALUE);
        System.out.println("  MIN_VALUE: " + Integer.MIN_VALUE);
        System.out.println("  SIZE: " + Integer.SIZE + " bits");
        System.out.println("  BYTES: " + Integer.BYTES + " bytes");
        System.out.println("  TYPE: " + Integer.TYPE);
        
        // Double methods
        System.out.println("\nDouble Methods:");
        System.out.println("  MAX_VALUE: " + Double.MAX_VALUE);
        System.out.println("  MIN_VALUE: " + Double.MIN_VALUE);
        System.out.println("  POSITIVE_INFINITY: " + Double.POSITIVE_INFINITY);
        System.out.println("  NEGATIVE_INFINITY: " + Double.NEGATIVE_INFINITY);
        System.out.println("  NaN: " + Double.NaN);
        System.out.println("  isNaN(0.0/0.0): " + Double.isNaN(0.0/0.0));
        System.out.println("  isInfinite(1.0/0.0): " + Double.isInfinite(1.0/0.0));
        
        // Character methods
        System.out.println("\nCharacter Methods:");
        char testChar = 'A';
        System.out.println("  isDigit('5'): " + Character.isDigit('5'));
        System.out.println("  isLetter('A'): " + Character.isLetter('A'));
        System.out.println("  isUpperCase('A'): " + Character.isUpperCase(testChar));
        System.out.println("  toLowerCase('A'): " + Character.toLowerCase(testChar));
        System.out.println("  getNumericValue('5'): " + Character.getNumericValue('5'));
        
        // Boolean methods
        System.out.println("\nBoolean Methods:");
        System.out.println("  logicalAnd(true, false): " + Boolean.logicalAnd(true, false));
        System.out.println("  logicalOr(true, false): " + Boolean.logicalOr(true, false));
        System.out.println("  logicalXor(true, false): " + Boolean.logicalXor(true, false));
        
        System.out.println();
    }
    
    /**
     * Demonstrates parsing and conversion methods
     */
    private static void demonstrateParsingConversion() {
        System.out.println("4. Parsing and Conversion:");
        
        // String to primitive
        String intString = "123";
        String doubleString = "3.14";
        String booleanString = "true";
        
        int parsedInt = Integer.parseInt(intString);
        double parsedDouble = Double.parseDouble(doubleString);
        boolean parsedBoolean = Boolean.parseBoolean(booleanString);
        
        System.out.println("String to primitive:");
        System.out.println("  \"" + intString + "\" → " + parsedInt);
        System.out.println("  \"" + doubleString + "\" → " + parsedDouble);
        System.out.println("  \"" + booleanString + "\" → " + parsedBoolean);
        
        // String to wrapper
        Integer wrappedInt = Integer.valueOf(intString);
        Double wrappedDouble = Double.valueOf(doubleString);
        Boolean wrappedBoolean = Boolean.valueOf(booleanString);
        
        System.out.println("\nString to wrapper:");
        System.out.println("  \"" + intString + "\" → " + wrappedInt);
        System.out.println("  \"" + doubleString + "\" → " + wrappedDouble);
        System.out.println("  \"" + booleanString + "\" → " + wrappedBoolean);
        
        // Primitive to String
        String intToString = Integer.toString(parsedInt);
        String doubleToString = Double.toString(parsedDouble);
        String booleanToString = Boolean.toString(parsedBoolean);
        
        System.out.println("\nPrimitive to String:");
        System.out.println("  " + parsedInt + " → \"" + intToString + "\"");
        System.out.println("  " + parsedDouble + " → \"" + doubleToString + "\"");
        System.out.println("  " + parsedBoolean + " → \"" + booleanToString + "\"");
        
        // Base conversion
        int number = 255;
        System.out.println("\nBase Conversion (number = " + number + "):");
        System.out.println("  Binary: " + Integer.toBinaryString(number));
        System.out.println("  Octal: " + Integer.toOctalString(number));
        System.out.println("  Hexadecimal: " + Integer.toHexString(number));
        System.out.println("  From binary: " + Integer.parseInt("11111111", 2));
        System.out.println("  From hex: " + Integer.parseInt("FF", 16));
        
        System.out.println();
    }
    
    /**
     * Demonstrates performance considerations
     */
    private static void demonstratePerformance() {
        System.out.println("5. Performance Considerations:");
        
        // Primitive vs Wrapper performance
        long startTime, endTime;
        
        // Primitive operations
        startTime = System.nanoTime();
        int sumPrimitive = 0;
        for (int i = 0; i < 1000000; i++) {
            sumPrimitive += i;
        }
        endTime = System.nanoTime();
        System.out.println("Primitive operations: " + (endTime - startTime) + " ns");
        
        // Wrapper operations (autoboxing/unboxing)
        startTime = System.nanoTime();
        Integer sumWrapper = 0;
        for (int i = 0; i < 1000000; i++) {
            sumWrapper += i;  // Autoboxing/unboxing in each iteration
        }
        endTime = System.nanoTime();
        System.out.println("Wrapper operations: " + (endTime - startTime) + " ns");
        
        // Memory usage
        System.out.println("\nMemory Usage:");
        System.out.println("  int: 4 bytes");
        System.out.println("  Integer: ~16 bytes (object overhead + value)");
        System.out.println("  int[1000]: ~4 KB");
        System.out.println("  Integer[1000]: ~16 KB + object overhead");
        
        // Cache for Integer
        System.out.println("\nInteger Cache:");
        Integer int1 = 100;
        Integer int2 = 100;
        Integer int3 = 200;
        Integer int4 = 200;
        
        System.out.println("  100 == 100: " + (int1 == int2));  // True (cached)
        System.out.println("  200 == 200: " + (int3 == int4));  // False (not cached)
        System.out.println("  100.equals(100): " + int1.equals(int2));  // Always true
        System.out.println("  200.equals(200): " + int3.equals(int4));  // Always true
        
        System.out.println();
    }
    
    /**
     * Demonstrates common use cases for wrapper classes
     */
    private static void demonstrateUseCases() {
        System.out.println("6. Common Use Cases:");
        
        // Collections (only objects, not primitives)
        java.util.List<Integer> numberList = new java.util.ArrayList<>();
        numberList.add(10);
        numberList.add(20);
        numberList.add(30);
        System.out.println("Collections: " + numberList);
        
        // Null values (primitives cannot be null)
        Integer nullableInt = null;
        if (nullableInt != null) {
            System.out.println("Nullable value: " + nullableInt);
        } else {
            System.out.println("Nullable value is null");
        }
        
        // Method return types that can indicate absence
        Integer result = findValue("key2");
        if (result != null) {
            System.out.println("Found value: " + result);
        } else {
            System.out.println("Value not found");
        }
        
        // Optional (modern alternative to null)
        java.util.Optional<Integer> optionalResult = findOptionalValue("key3");
        optionalResult.ifPresentOrElse(
            value -> System.out.println("Optional found: " + value),
            () -> System.out.println("Optional not found")
        );
        
        // Generic types
        java.util.Map<String, Integer> map = new java.util.HashMap<>();
        map.put("one", 1);
        map.put("two", 2);
        System.out.println("Generic Map: " + map);
        
        System.out.println();
    }
    
    // Helper method that may return null
    private static Integer findValue(String key) {
        java.util.Map<String, Integer> data = new java.util.HashMap<>();
        data.put("key1", 100);
        return data.get(key);  // Returns null if key not found
    }
    
    // Helper method using Optional
    private static java.util.Optional<Integer> findOptionalValue(String key) {
        java.util.Map<String, Integer> data = new java.util.HashMap<>();
        data.put("key3", 300);
        return java.util.Optional.ofNullable(data.get(key));
    }
    
    // Method overloading with wrapper types
    public static void printInteger(Integer value) {
        System.out.println("Integer parameter: " + value);
    }
    
    public static void printInt(int value) {
        System.out.println("int parameter: " + value);
    }
    
    /**
     * Demonstrates comparison between wrapper objects
     */
    public static void demonstrateComparison() {
        System.out.println("7. Wrapper Comparison:");
        
        Integer a = 100;
        Integer b = 100;
        Integer c = new Integer(100);
        Integer d = 200;
        
        System.out.println("a = 100, b = 100, c = new Integer(100), d = 200");
        System.out.println("a == b: " + (a == b));        // True (cached)
        System.out.println("a == c: " + (a == c));        // False (different objects)
        System.out.println("a.equals(b): " + a.equals(b)); // True
        System.out.println("a.equals(c): " + a.equals(c)); // True
        System.out.println("a.compareTo(b): " + a.compareTo(b)); // 0
        System.out.println("a.compareTo(d): " + a.compareTo(d)); // -1
        
        System.out.println();
    }
}
