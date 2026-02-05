package com.javaexamples.operators;

/**
 * BitwiseOperators - Demonstrates bitwise operations in Java
 * 
 * This program shows:
 * - Bitwise AND (&), OR (|), XOR (^), NOT (~)
 * - Left shift (<<), Right shift (>>), Unsigned right shift (>>>)
 * - Binary representation
 * - Bit manipulation techniques
 * - Flags and bit masks
 * - Performance optimization with bitwise operations
 * - Real-world applications
 * 
 * @author Java Examples
 * @version 1.0
 * @since 1.0
 */
public class BitwiseOperators {
    
    /**
     * Main method to demonstrate bitwise operators
     * 
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        System.out.println("=== Bitwise Operators Demo ===\n");
        
        // Demonstrate basic bitwise operators
        demonstrateBasicBitwiseOperators();
        
        // Show shift operators
        demonstrateShiftOperators();
        
        // Demonstrate bit manipulation techniques
        demonstrateBitManipulation();
        
        // Show flags and bit masks
        demonstrateFlagsAndMasks();
        
        // Real-world applications
        demonstrateRealWorldApplications();
        
        // Performance considerations
        demonstratePerformanceOptimizations();
    }
    
    /**
     * Demonstrates basic bitwise operators
     */
    private static void demonstrateBasicBitwiseOperators() {
        System.out.println("1. Basic Bitwise Operators:");
        
        int a = 12;  // Binary: 1100
        int b = 10;  // Binary: 1010
        
        System.out.println("Binary representations:");
        System.out.println("  a = " + a + " = " + toBinaryString(a));
        System.out.println("  b = " + b + " = " + toBinaryString(b));
        
        // Bitwise AND (&)
        int andResult = a & b;  // 1100 & 1010 = 1000 (8)
        System.out.println("\nBitwise AND (&):");
        System.out.println("  " + toBinaryString(a));
        System.out.println("& " + toBinaryString(b));
        System.out.println("  " + toBinaryString(andResult) + " = " + andResult);
        
        // Bitwise OR (|)
        int orResult = a | b;  // 1100 | 1010 = 1110 (14)
        System.out.println("\nBitwise OR (|):");
        System.out.println("  " + toBinaryString(a));
        System.out.println("| " + toBinaryString(b));
        System.out.println("  " + toBinaryString(orResult) + " = " + orResult);
        
        // Bitwise XOR (^)
        int xorResult = a ^ b;  // 1100 ^ 1010 = 0110 (6)
        System.out.println("\nBitwise XOR (^):");
        System.out.println("  " + toBinaryString(a));
        System.out.println("^ " + toBinaryString(b));
        System.out.println("  " + toBinaryString(xorResult) + " = " + xorResult);
        
        // Bitwise NOT (~)
        int notResult = ~a;  // ~1100 = 0011 (with sign extension)
        System.out.println("\nBitwise NOT (~):");
        System.out.println("  ~" + toBinaryString(a));
        System.out.println("  " + toBinaryString(notResult) + " = " + notResult);
        
        System.out.println();
    }
    
    /**
     * Demonstrates shift operators
     */
    private static void demonstrateShiftOperators() {
        System.out.println("2. Shift Operators:");
        
        int num = 16;  // Binary: 10000
        
        System.out.println("Original number: " + num + " = " + toBinaryString(num));
        
        // Left shift (<<)
        int leftShift1 = num << 1;   // 10000 << 1 = 100000 (32)
        int leftShift2 = num << 2;   // 10000 << 2 = 1000000 (64)
        int leftShift3 = num << 3;   // 10000 << 3 = 10000000 (128)
        
        System.out.println("\nLeft Shift (<<):");
        System.out.println("  " + num + " << 1 = " + leftShift1 + " = " + toBinaryString(leftShift1));
        System.out.println("  " + num + " << 2 = " + leftShift2 + " = " + toBinaryString(leftShift2));
        System.out.println("  " + num + " << 3 = " + leftShift3 + " = " + toBinaryString(leftShift3));
        
        // Right shift (>>) - sign extension
        int positiveNum = 20;  // Binary: 10100
        int negativeNum = -20; // Binary (two's complement)
        
        int rightShiftPos = positiveNum >> 2;  // 10100 >> 2 = 101 (5)
        int rightShiftNeg = negativeNum >> 2;  // Sign-extended right shift
        
        System.out.println("\nRight Shift (>>) - Sign Extension:");
        System.out.println("  " + positiveNum + " >> 2 = " + rightShiftPos + " = " + toBinaryString(rightShiftPos));
        System.out.println("  " + negativeNum + " >> 2 = " + rightShiftNeg + " = " + toBinaryString(rightShiftNeg));
        
        // Unsigned right shift (>>>) - zero extension
        int unsignedRightShiftPos = positiveNum >>> 2;  // 10100 >>> 2 = 101 (5)
        int unsignedRightShiftNeg = negativeNum >>> 2;  // Zero-extended right shift
        
        System.out.println("\nUnsigned Right Shift (>>>) - Zero Extension:");
        System.out.println("  " + positiveNum + " >>> 2 = " + unsignedRightShiftPos + " = " + toBinaryString(unsignedRightShiftPos));
        System.out.println("  " + negativeNum + " >>> 2 = " + unsignedRightShiftNeg + " = " + toBinaryString(unsignedRightShiftNeg));
        
        System.out.println();
    }
    
    /**
     * Demonstrates common bit manipulation techniques
     */
    private static void demonstrateBitManipulation() {
        System.out.println("3. Bit Manipulation Techniques:");
        
        int num = 42;  // Binary: 00101010
        
        System.out.println("Working with number: " + num + " = " + toBinaryString(num));
        
        // Check if a bit is set at position n (0-based from right)
        int position = 3;
        boolean bitSet = ((num >> position) & 1) == 1;
        System.out.println("\nCheck if bit " + position + " is set: " + bitSet);
        
        // Set a bit at position n
        int setBit = num | (1 << position);
        System.out.println("Set bit " + position + ": " + setBit + " = " + toBinaryString(setBit));
        
        // Clear a bit at position n
        int clearBit = num & ~(1 << position);
        System.out.println("Clear bit " + position + ": " + clearBit + " = " + toBinaryString(clearBit));
        
        // Toggle a bit at position n
        int toggleBit = num ^ (1 << position);
        System.out.println("Toggle bit " + position + ": " + toggleBit + " = " + toBinaryString(toggleBit));
        
        // Get the least significant bit
        int lsb = num & 1;
        System.out.println("\nLeast Significant Bit: " + lsb);
        
        // Get the most significant bit (for 32-bit int)
        int msb = (num >> 31) & 1;
        System.out.println("Most Significant Bit: " + msb);
        
        // Count set bits (Brian Kernighan's algorithm)
        int count = countSetBits(num);
        System.out.println("Number of set bits in " + num + ": " + count);
        
        // Reverse bits
        int reversed = reverseBits(num);
        System.out.println("Reverse bits of " + num + ": " + reversed + " = " + toBinaryString(reversed));
        
        System.out.println();
    }
    
    /**
     * Counts the number of set bits using Brian Kernighan's algorithm
     */
    private static int countSetBits(int n) {
        int count = 0;
        while (n > 0) {
            n &= (n - 1);  // Clear the least significant set bit
            count++;
        }
        return count;
    }
    
    /**
     * Reverses the bits of an integer
     */
    private static int reverseBits(int n) {
        int reversed = 0;
        for (int i = 0; i < 32; i++) {
            reversed = (reversed << 1) | (n & 1);
            n >>= 1;
        }
        return reversed;
    }
    
    /**
     * Demonstrates flags and bit masks
     */
    private static void demonstrateFlagsAndMasks() {
        System.out.println("4. Flags and Bit Masks:");
        
        // Define flag constants
        final int FLAG_READ = 1;    // 001
        final int FLAG_WRITE = 2;   // 010
        final int FLAG_EXECUTE = 4; // 100
        
        System.out.println("Flag constants:");
        System.out.println("  FLAG_READ: " + FLAG_READ + " = " + toBinaryString(FLAG_READ));
        System.out.println("  FLAG_WRITE: " + FLAG_WRITE + " = " + toBinaryString(FLAG_WRITE));
        System.out.println("  FLAG_EXECUTE: " + FLAG_EXECUTE + " = " + toBinaryString(FLAG_EXECUTE));
        
        // Set multiple flags
        int permissions = FLAG_READ | FLAG_WRITE;
        System.out.println("\nCombined permissions (READ | WRITE): " + permissions + " = " + toBinaryString(permissions));
        
        // Add another flag
        permissions |= FLAG_EXECUTE;
        System.out.println("Add EXECUTE: " + permissions + " = " + toBinaryString(permissions));
        
        // Check if a flag is set
        boolean hasRead = (permissions & FLAG_READ) != 0;
        boolean hasWrite = (permissions & FLAG_WRITE) != 0;
        boolean hasExecute = (permissions & FLAG_EXECUTE) != 0;
        
        System.out.println("\nPermission checks:");
        System.out.println("  Has READ: " + hasRead);
        System.out.println("  Has WRITE: " + hasWrite);
        System.out.println("  Has EXECUTE: " + hasExecute);
        
        // Remove a flag
        permissions &= ~FLAG_WRITE;
        System.out.println("\nRemove WRITE: " + permissions + " = " + toBinaryString(permissions));
        System.out.println("  Has WRITE after removal: " + ((permissions & FLAG_WRITE) != 0));
        
        // Toggle a flag
        permissions ^= FLAG_READ;
        System.out.println("\nToggle READ: " + permissions + " = " + toBinaryString(permissions));
        System.out.println("  Has READ after toggle: " + ((permissions & FLAG_READ) != 0));
        
        System.out.println();
    }
    
    /**
     * Demonstrates real-world applications of bitwise operations
     */
    private static void demonstrateRealWorldApplications() {
        System.out.println("5. Real-World Applications:");
        
        // Color manipulation (RGB)
        System.out.println("Color Manipulation (RGB):");
        int color = 0xFF336699;  // Blue-ish color
        
        int red = (color >> 16) & 0xFF;
        int green = (color >> 8) & 0xFF;
        int blue = color & 0xFF;
        int alpha = (color >> 24) & 0xFF;
        
        System.out.println("  Original color: 0x" + Integer.toHexString(color));
        System.out.println("  Red: " + red);
        System.out.println("  Green: " + green);
        System.out.println("  Blue: " + blue);
        System.out.println("  Alpha: " + alpha);
        
        // Network address calculations
        System.out.println("\nNetwork Address Calculations:");
        int ipAddress = 0xC0A80101;  // 192.168.1.1
        
        int ip1 = (ipAddress >> 24) & 0xFF;
        int ip2 = (ipAddress >> 16) & 0xFF;
        int ip3 = (ipAddress >> 8) & 0xFF;
        int ip4 = ipAddress & 0xFF;
        
        System.out.println("  IP Address: " + ip1 + "." + ip2 + "." + ip3 + "." + ip4);
        
        // Power of two check
        System.out.println("\nPower of Two Check:");
        int[] numbers = {1, 2, 3, 4, 5, 8, 16, 31, 32, 64};
        for (int n : numbers) {
            boolean isPowerOfTwo = (n > 0) && ((n & (n - 1)) == 0);
            System.out.println("  " + n + " is power of 2: " + isPowerOfTwo);
        }
        
        // Fast multiplication/division by powers of 2
        System.out.println("\nFast Multiplication/Division by Powers of 2:");
        int value = 25;
        System.out.println("  Original value: " + value);
        System.out.println("  Multiply by 4 (<< 2): " + (value << 2));
        System.out.println("  Divide by 4 (>> 2): " + (value >> 2));
        
        // Swap two numbers without temporary variable
        System.out.println("\nSwap Without Temporary Variable:");
        int x = 15, y = 27;
        System.out.println("  Before: x = " + x + ", y = " + y);
        x = x ^ y;
        y = x ^ y;
        x = x ^ y;
        System.out.println("  After: x = " + x + ", y = " + y);
        
        System.out.println();
    }
    
    /**
     * Demonstrates performance optimizations with bitwise operations
     */
    private static void demonstratePerformanceOptimizations() {
        System.out.println("6. Performance Optimizations:");
        
        // Modulo operation with power of 2
        int number = 37;
        int powerOf2 = 8;
        
        long startTime, endTime;
        
        // Standard modulo
        startTime = System.nanoTime();
        for (int i = 0; i < 1000000; i++) {
            int result = number % powerOf2;
        }
        endTime = System.nanoTime();
        System.out.println("Standard modulo (%): " + (endTime - startTime) + " ns");
        
        // Bitwise modulo (only works with powers of 2)
        startTime = System.nanoTime();
        for (int i = 0; i < 1000000; i++) {
            int result = number & (powerOf2 - 1);
        }
        endTime = System.nanoTime();
        System.out.println("Bitwise modulo (&): " + (endTime - startTime) + " ns");
        
        // Absolute value without branching
        int testValue = -42;
        int absValue = (testValue ^ (testValue >> 31)) - (testValue >> 31);
        System.out.println("\nAbsolute value without branching:");
        System.out.println("  Original: " + testValue);
        System.out.println("  Absolute: " + absValue);
        System.out.println("  Math.abs(): " + Math.abs(testValue));
        
        // Maximum of two numbers without branching
        int a = 15, b = 27;
        int max = a - ((a - b) & ((a - b) >> 31));
        System.out.println("\nMaximum without branching:");
        System.out.println("  Max(" + a + ", " + b + "): " + max);
        System.out.println("  Math.max(): " + Math.max(a, b));
        
        // Check if number is odd/even
        int testNumber = 24;
        boolean isEvenBitwise = (testNumber & 1) == 0;
        boolean isEvenModulo = testNumber % 2 == 0;
        
        System.out.println("\nEven/Odd Check:");
        System.out.println("  " + testNumber + " is even (bitwise): " + isEvenBitwise);
        System.out.println("  " + testNumber + " is even (modulo): " + isEvenModulo);
        
        System.out.println();
    }
    
    /**
     * Helper method to convert integer to binary string with leading zeros
     */
    private static String toBinaryString(int n) {
        return String.format("%32s", Integer.toBinaryString(n)).replace(' ', '0');
    }
    
    /**
     * Demonstrates advanced bitwise techniques
     */
    public static void demonstrateAdvancedTechniques() {
        System.out.println("7. Advanced Bitwise Techniques:");
        
        // Find the rightmost set bit
        int num = 20;  // Binary: 10100
        int rightmostSetBit = num & -num;
        System.out.println("Rightmost set bit of " + num + ": " + rightmostSetBit + " = " + toBinaryString(rightmostSetBit));
        
        // Clear the rightmost set bit
        int clearedRightmost = num & (num - 1);
        System.out.println("Clear rightmost set bit: " + clearedRightmost + " = " + toBinaryString(clearedRightmost));
        
        // Check if number is a power of 2 (alternative method)
        boolean isPowerOf2 = (num & (num - 1)) == 0;
        System.out.println("Is " + num + " a power of 2: " + isPowerOf2);
        
        // Round up to next power of 2
        int nextPowerOf2 = Integer.highestOneBit(num) << 1;
        if (nextPowerOf2 == 0) nextPowerOf2 = 1;
        System.out.println("Next power of 2 after " + num + ": " + nextPowerOf2);
        
        // Gray code conversion
        int grayCode = num ^ (num >> 1);
        System.out.println("Gray code of " + num + ": " + grayCode + " = " + toBinaryString(grayCode));
        
        // Reverse gray code back to binary
        int binary = grayCode;
        for (int shift = 1; shift < 32; shift <<= 1) {
            binary ^= binary >> shift;
        }
        System.out.println("Binary from gray code: " + binary);
        
        System.out.println();
    }
}
