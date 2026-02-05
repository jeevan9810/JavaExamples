package com.javaexamples.operators;

/**
 * AssignmentOperators - Demonstrates assignment operations in Java
 * 
 * This program shows:
 * - Simple assignment operator (=)
 * - Compound assignment operators (+=, -=, *=, /=, %=, &=, |=, ^=, <<=, >>=, >>>=)
 * - Assignment with type conversion
 * - Chained assignments
 * - Assignment vs comparison
 * - Performance considerations
 * - Common pitfalls and best practices
 * 
 * @author Java Examples
 * @version 1.0
 * @since 1.0
 */
public class AssignmentOperators {
    
    /**
     * Main method to demonstrate assignment operators
     * 
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        System.out.println("=== Assignment Operators Demo ===\n");
        
        // Demonstrate simple assignment
        demonstrateSimpleAssignment();
        
        // Show compound assignment operators
        demonstrateCompoundAssignment();
        
        // Demonstrate assignment with type conversion
        demonstrateAssignmentWithConversion();
        
        // Show chained assignments
        demonstrateChainedAssignment();
        
        // Assignment vs comparison pitfalls
        demonstrateAssignmentVsComparison();
        
        // Performance considerations
        demonstratePerformanceConsiderations();
        
        // Common patterns and idioms
        demonstrateCommonPatterns();
    }
    
    /**
     * Demonstrates simple assignment operator
     */
    private static void demonstrateSimpleAssignment() {
        System.out.println("1. Simple Assignment Operator (=):");
        
        // Basic assignment
        int x = 10;
        double y = 3.14;
        boolean flag = true;
        char letter = 'A';
        String text = "Hello";
        
        System.out.println("Basic assignments:");
        System.out.println("  int x = " + x);
        System.out.println("  double y = " + y);
        System.out.println("  boolean flag = " + flag);
        System.out.println("  char letter = '" + letter + "'");
        System.out.println("  String text = \"" + text + "\"");
        
        // Assignment with expressions
        int sum = 5 + 3;
        double product = 2.5 * 4.0;
        boolean result = (x > 5) && (y < 4.0);
        
        System.out.println("\nAssignment with expressions:");
        System.out.println("  int sum = 5 + 3 = " + sum);
        System.out.println("  double product = 2.5 * 4.0 = " + product);
        System.out.println("  boolean result = (x > 5) && (y < 4.0) = " + result);
        
        // Assignment with method calls
        String upperText = text.toUpperCase();
        int textLength = text.length();
        
        System.out.println("\nAssignment with method calls:");
        System.out.println("  String upperText = text.toUpperCase() = \"" + upperText + "\"");
        System.out.println("  int textLength = text.length() = " + textLength);
        
        System.out.println();
    }
    
    /**
     * Demonstrates compound assignment operators
     */
    private static void demonstrateCompoundAssignment() {
        System.out.println("2. Compound Assignment Operators:");
        
        // Arithmetic compound assignments
        int num = 10;
        System.out.println("Arithmetic compound assignments (starting with num = " + num + "):");
        
        num += 5;  // num = num + 5
        System.out.println("  num += 5: " + num);
        
        num -= 3;  // num = num - 3
        System.out.println("  num -= 3: " + num);
        
        num *= 2;  // num = num * 2
        System.out.println("  num *= 2: " + num);
        
        num /= 4;  // num = num / 4
        System.out.println("  num /= 4: " + num);
        
        num %= 3;  // num = num % 3
        System.out.println("  num %= 3: " + num);
        
        // Floating-point compound assignments
        double d = 10.5;
        System.out.println("\nFloating-point compound assignments (starting with d = " + d + "):");
        
        d += 2.5;
        System.out.println("  d += 2.5: " + d);
        
        d *= 2;
        System.out.println("  d *= 2: " + d);
        
        // Bitwise compound assignments
        int bits = 12;  // Binary: 1100
        System.out.println("\nBitwise compound assignments (starting with bits = " + bits + "):");
        
        bits &= 10;  // bits = bits & 10 (1100 & 1010 = 1000 = 8)
        System.out.println("  bits &= 10: " + bits);
        
        bits |= 5;   // bits = bits | 5 (1000 | 0101 = 1101 = 13)
        System.out.println("  bits |= 5: " + bits);
        
        bits ^= 3;   // bits = bits ^ 3 (1101 ^ 0011 = 1110 = 14)
        System.out.println("  bits ^= 3: " + bits);
        
        // Shift compound assignments
        int shift = 8;
        System.out.println("\nShift compound assignments (starting with shift = " + shift + "):");
        
        shift <<= 2;  // shift = shift << 2 (8 << 2 = 32)
        System.out.println("  shift <<= 2: " + shift);
        
        shift >>= 1;  // shift = shift >> 1 (32 >> 1 = 16)
        System.out.println("  shift >>= 1: " + shift);
        
        shift >>>= 1; // shift = shift >>> 1 (16 >>> 1 = 8)
        System.out.println("  shift >>>= 1: " + shift);
        
        System.out.println();
    }
    
    /**
     * Demonstrates assignment with type conversion
     */
    private static void demonstrateAssignmentWithConversion() {
        System.out.println("3. Assignment with Type Conversion:");
        
        // Widening conversions (automatic)
        byte b = 100;
        short s = b;      // byte to short
        int i = s;        // short to int
        long l = i;        // int to long
        float f = l;       // long to float
        double d = f;      // float to double
        
        System.out.println("Widening conversions (automatic):");
        System.out.println("  byte b = " + b);
        System.out.println("  short s = b = " + s);
        System.out.println("  int i = s = " + i);
        System.out.println("  long l = i = " + l);
        System.out.println("  float f = l = " + f);
        System.out.println("  double d = f = " + d);
        
        // Narrowing conversions (explicit casting)
        double largeDouble = 123.456;
        float narrowedFloat = (float) largeDouble;
        long narrowedLong = (long) narrowedFloat;
        int narrowedInt = (int) narrowedLong;
        short narrowedShort = (short) narrowedInt;
        byte narrowedByte = (byte) narrowedShort;
        
        System.out.println("\nNarrowing conversions (explicit casting):");
        System.out.println("  double largeDouble = " + largeDouble);
        System.out.println("  float narrowedFloat = (float) largeDouble = " + narrowedFloat);
        System.out.println("  long narrowedLong = (long) narrowedFloat = " + narrowedLong);
        System.out.println("  int narrowedInt = (int) narrowedLong = " + narrowedInt);
        System.out.println("  short narrowedShort = (short) narrowedInt = " + narrowedShort);
        System.out.println("  byte narrowedByte = (byte) narrowedShort = " + narrowedByte);
        
        // Compound assignment with implicit casting
        byte compoundByte = 100;
        compoundByte += 50;  // Implicit casting: (byte)(compoundByte + 50)
        System.out.println("\nCompound assignment with implicit casting:");
        System.out.println("  byte compoundByte = 100");
        System.out.println("  compoundByte += 50 = " + compoundByte);
        System.out.println("  Note: Result is cast back to byte automatically");
        
        // Potential data loss
        int bigInt = 300;
        byte smallByte = (byte) bigInt;  // Data loss: 300 % 256 = 44
        System.out.println("\nPotential data loss:");
        System.out.println("  int bigInt = " + bigInt);
        System.out.println("  byte smallByte = (byte) bigInt = " + smallByte);
        System.out.println("  Data lost: " + (bigInt - smallByte));
        
        System.out.println();
    }
    
    /**
     * Demonstrates chained assignments
     */
    private static void demonstrateChainedAssignment() {
        System.out.println("4. Chained Assignments:");
        
        // Simple chained assignment
        int a, b, c;
        a = b = c = 10;
        System.out.println("Simple chained assignment:");
        System.out.println("  a = b = c = 10");
        System.out.println("  a = " + a + ", b = " + b + ", c = " + c);
        
        // Chained assignment with expressions
        int x, y, z;
        x = y = z = 5 * 2 + 1;
        System.out.println("\nChained assignment with expressions:");
        System.out.println("  x = y = z = 5 * 2 + 1");
        System.out.println("  x = " + x + ", y = " + y + ", z = " + z);
        
        // Chained assignment with different types (with casting)
        double d;
        int i;
        i = (int)(d = 3.14);
        System.out.println("\nChained assignment with different types:");
        System.out.println("  i = (int)(d = 3.14)");
        System.out.println("  d = " + d + ", i = " + i);
        
        // Assignment in expressions
        int value = 5;
        int result = (value = 10) * 2;
        System.out.println("\nAssignment in expressions:");
        System.out.println("  int result = (value = 10) * 2");
        System.out.println("  value = " + value + ", result = " + result);
        
        // Multiple variable declaration and assignment
        int p = 1, q = 2, r = 3;
        System.out.println("\nMultiple variable declaration and assignment:");
        System.out.println("  int p = 1, q = 2, r = 3");
        System.out.println("  p = " + p + ", q = " + q + ", r = " + r);
        
        System.out.println();
    }
    
    /**
     * Demonstrates common assignment vs comparison pitfalls
     */
    private static void demonstrateAssignmentVsComparison() {
        System.out.println("5. Assignment vs Comparison Pitfalls:");
        
        // Common mistake in if statements
        boolean flag = false;
        
        System.out.println("Common mistake in if statements:");
        System.out.println("  boolean flag = " + flag);
        
        // Wrong: assignment instead of comparison
        // if (flag = true) { ... }  // This would assign true to flag
        
        // Correct: comparison
        if (flag == true) {
            System.out.println("  flag == true: Correct comparison");
        }
        
        // Better: use boolean directly
        if (flag) {
            System.out.println("  if (flag): Better approach");
        }
        
        // Another common mistake with integers
        int number = 5;
        
        System.out.println("\nInteger comparison pitfalls:");
        System.out.println("  int number = " + number);
        
        // Wrong: assignment
        // if (number = 0) { ... }  // This would assign 0 to number
        
        // Correct: comparison
        if (number == 0) {
            System.out.println("  number == 0: Correct comparison");
        } else {
            System.out.println("  number == 0: False (number is " + number + ")");
        }
        
        // Yoda notation to avoid assignment mistakes
        if (0 == number) {
            System.out.println("  0 == number: Yoda notation (would cause compile error if = was used)");
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates performance considerations
     */
    private static void demonstratePerformanceConsiderations() {
        System.out.println("6. Performance Considerations:");
        
        int iterations = 1000000;
        int[] array = new int[iterations];
        
        // Initialize array
        for (int i = 0; i < iterations; i++) {
            array[i] = i;
        }
        
        // Test 1: Regular assignment
        long startTime = System.nanoTime();
        int sum1 = 0;
        for (int i = 0; i < iterations; i++) {
            sum1 = sum1 + array[i];
        }
        long endTime = System.nanoTime();
        System.out.println("Regular assignment (sum1 = sum1 + array[i]): " + (endTime - startTime) + " ns");
        
        // Test 2: Compound assignment
        startTime = System.nanoTime();
        int sum2 = 0;
        for (int i = 0; i < iterations; i++) {
            sum2 += array[i];
        }
        endTime = System.nanoTime();
        System.out.println("Compound assignment (sum2 += array[i]): " + (endTime - startTime) + " ns");
        
        // Memory allocation considerations
        System.out.println("\nMemory allocation considerations:");
        
        // Creating new objects vs reusing
        startTime = System.nanoTime();
        for (int i = 0; i < 100000; i++) {
            String temp = new String("Hello");  // Creates new object each time
        }
        endTime = System.nanoTime();
        System.out.println("Creating new objects: " + (endTime - startTime) + " ns");
        
        startTime = System.nanoTime();
        String reuse = "Hello";
        for (int i = 0; i < 100000; i++) {
            reuse = "Hello";  // Reuses string literal
        }
        endTime = System.nanoTime();
        System.out.println("Reusing objects: " + (endTime - startTime) + " ns");
        
        System.out.println();
    }
    
    /**
     * Demonstrates common patterns and idioms
     */
    private static void demonstrateCommonPatterns() {
        System.out.println("7. Common Patterns and Idioms:");
        
        // Swapping variables
        int a = 10, b = 20;
        System.out.println("Swapping variables:");
        System.out.println("  Before: a = " + a + ", b = " + b);
        
        // Method 1: Using temporary variable
        int temp = a;
        a = b;
        b = temp;
        System.out.println("  After (temp variable): a = " + a + ", b = " + b);
        
        // Method 2: Using arithmetic (no temp variable)
        a = a + b;  // a = 10 + 20 = 30
        b = a - b;  // b = 30 - 20 = 10
        a = a - b;  // a = 30 - 10 = 20
        System.out.println("  After (arithmetic): a = " + a + ", b = " + b);
        
        // Method 3: Using XOR (no temp variable)
        a = a ^ b;  // a = 20 ^ 10
        b = a ^ b;  // b = (20 ^ 10) ^ 10 = 20
        a = a ^ b;  // a = (20 ^ 10) ^ 20 = 10
        System.out.println("  After (XOR): a = " + a + ", b = " + b);
        
        // Accumulator pattern
        System.out.println("\nAccumulator pattern:");
        int[] numbers = {1, 2, 3, 4, 5};
        int sum = 0;
        for (int num : numbers) {
            sum += num;  // Compound assignment
        }
        System.out.println("  Sum of " + java.util.Arrays.toString(numbers) + " = " + sum);
        
        // Counter pattern
        System.out.println("\nCounter pattern:");
        int counter = 0;
        for (int i = 0; i < 10; i++) {
            if (i % 2 == 0) {
                counter++;  // Increment counter
            }
        }
        System.out.println("  Even numbers from 0 to 9: " + counter);
        
        // Toggle pattern
        System.out.println("\nToggle pattern:");
        boolean toggle = false;
        for (int i = 0; i < 5; i++) {
            toggle = !toggle;  // Toggle boolean
            System.out.println("  Iteration " + i + ": toggle = " + toggle);
        }
        
        // Running total
        System.out.println("\nRunning total:");
        int runningTotal = 0;
        for (int num : numbers) {
            runningTotal += num;
            System.out.println("  After adding " + num + ": total = " + runningTotal);
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates final variables and reassignment
     */
    public static void demonstrateFinalVariables() {
        System.out.println("8. Final Variables:");
        
        // Final primitive
        final int finalInt = 10;
        System.out.println("Final primitive: final int = " + finalInt);
        // finalInt = 20;  // Error: cannot assign a value to final variable
        
        // Final reference
        final StringBuilder finalBuilder = new StringBuilder("Hello");
        System.out.println("Final reference: " + finalBuilder.toString());
        
        // Can modify the object, but cannot reassign the reference
        finalBuilder.append(" World");
        System.out.println("After modification: " + finalBuilder.toString());
        // finalBuilder = new StringBuilder("New");  // Error: cannot reassign final reference
        
        // Final array
        final int[] finalArray = {1, 2, 3};
        System.out.println("Final array: " + java.util.Arrays.toString(finalArray));
        
        // Can modify array contents, but cannot reassign the array
        finalArray[0] = 100;
        System.out.println("After modification: " + java.util.Arrays.toString(finalArray));
        // finalArray = new int[4];  // Error: cannot reassign final array
        
        System.out.println();
    }
}
