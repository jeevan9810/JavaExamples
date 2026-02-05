package com.javaexamples.strings;

/**
 * StringBasics - Demonstrates fundamental string operations in Java
 * 
 * This program shows:
 * - String creation methods
 * - String immutability concepts
 * - String pool behavior
 * - Basic string properties
 * - Character access and manipulation
 * - Unicode and encoding examples
 * - String comparison basics
 * - Memory and performance considerations
 * 
 * @author Java Examples
 * @version 1.0
 * @since 1.0
 */
public class StringBasics {
    
    /**
     * Main method to demonstrate string basics
     * 
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        System.out.println("=== String Basics Demonstration ===\n");
        
        // Demonstrate string creation
        demonstrateStringCreation();
        
        // Show string immutability
        demonstrateImmutability();
        
        // Demonstrate string pool
        demonstrateStringPool();
        
        // Show basic properties
        demonstrateBasicProperties();
        
        // Demonstrate character access
        demonstrateCharacterAccess();
        
        // Show Unicode handling
        demonstrateUnicodeHandling();
        
        // Show encoding examples
        demonstrateEncoding();
        
        // Performance considerations
        demonstratePerformance();
    }
    
    /**
     * Demonstrates different string creation methods
     */
    private static void demonstrateStringCreation() {
        System.out.println("1. String Creation Methods:");
        
        // String literals
        String literal1 = "Hello World";
        String literal2 = "Java Programming";
        System.out.println("String literals:");
        System.out.println("  literal1: " + literal1);
        System.out.println("  literal2: " + literal2);
        
        // Using new keyword
        String fromNew = new String("Hello World");
        String fromNew2 = new String("Java Programming");
        System.out.println("\nUsing new keyword:");
        System.out.println("  fromNew: " + fromNew);
        System.out.println("  fromNew2: " + fromNew2);
        
        // From character array
        char[] chars = {'H', 'e', 'l', 'l', 'o'};
        String fromChars = new String(chars);
        System.out.println("\nFrom character array:");
        System.out.println("  Character array: " + java.util.Arrays.toString(chars));
        System.out.println("  fromChars: " + fromChars);
        
        // From byte array
        byte[] bytes = {72, 101, 108, 108, 111}; // "Hello"
        String fromBytes = new String(bytes);
        System.out.println("\nFrom byte array:");
        System.out.println("  Byte array: " + java.util.Arrays.toString(bytes));
        System.out.println("  fromBytes: " + fromBytes);
        
        // From character array with offset and length
        char[] subChars = {'P', 'r', 'o', 'g', 'r', 'a', 'm'};
        String fromSubChars = new String(subChars, 0, 4); // "Prog"
        System.out.println("\nFrom character array (offset, length):");
        System.out.println("  Sub-array: " + new String(subChars, 0, 4));
        System.out.println("  fromSubChars: " + fromSubChars);
        
        // Using valueOf methods
        String fromInt = String.valueOf(42);
        String fromDouble = String.valueOf(3.14);
        String fromBoolean = String.valueOf(true);
        System.out.println("\nUsing valueOf methods:");
        System.out.println("  fromInt: " + fromInt);
        System.out.println("  fromDouble: " + fromDouble);
        System.out.println("  fromBoolean: " + fromBoolean);
        
        System.out.println();
    }
    
    /**
     * Demonstrates string immutability
     */
    private static void demonstrateImmutability() {
        System.out.println("2. String Immutability:");
        
        String original = "Hello";
        System.out.println("Original string: " + original);
        System.out.println("Original hash code: " + original.hashCode());
        
        // Attempt to modify (actually creates new strings)
        String concatResult = original.concat(" World");
        System.out.println("After concat: " + concatResult);
        System.out.println("Original still: " + original);
        System.out.println("Concat result hash: " + concatResult.hashCode());
        
        // Reassignment
        original = original + " World";
        System.out.println("After reassignment: " + original);
        System.out.println("New hash code: " + original.hashCode());
        
        // Demonstrate with methods that appear to modify
        String upper = original.toUpperCase();
        System.out.println("\ntoUpperCase(): " + upper);
        System.out.println("Original unchanged: " + original);
        
        String replaced = original.replace('H', 'J');
        System.out.println("replace(): " + replaced);
        System.out.println("Original unchanged: " + original);
        
        System.out.println();
    }
    
    /**
     * Demonstrates string pool behavior
     */
    private static void demonstrateStringPool() {
        System.out.println("3. String Pool Behavior:");
        
        // String literals (pooled)
        String literal1 = "Hello";
        String literal2 = "Hello";
        System.out.println("String literals:");
        System.out.println("  literal1: " + literal1);
        System.out.println("  literal2: " + literal2);
        System.out.println("  Same reference: " + (literal1 == literal2));
        System.out.println("  literal1 hash: " + literal1.hashCode());
        System.out.println("  literal2 hash: " + literal2.hashCode());
        
        // New strings (not pooled)
        String new1 = new String("Hello");
        String new2 = new String("Hello");
        System.out.println("\nNew strings:");
        System.out.println("  new1: " + new1);
        System.out.println("  new2: " + new2);
        System.out.println("  Same reference: " + (new1 == new2));
        System.out.println("  new1 hash: " + new1.hashCode());
        System.out.println("  new2 hash: " + new2.hashCode());
        
        // Comparison
        System.out.println("\nComparisons:");
        System.out.println("  literal == new: " + (literal1 == new1));
        System.out.println("  literal.equals(new): " + literal1.equals(new1));
        
        // Interning
        String interned = new1.intern();
        System.out.println("\nInterning:");
        System.out.println("  interned: " + interned);
        System.out.println("  literal == interned: " + (literal1 == interned));
        
        System.out.println();
    }
    
    /**
     * Demonstrates basic string properties
     */
    private static void demonstrateBasicProperties() {
        System.out.println("4. Basic String Properties:");
        
        String text = "Java Programming";
        System.out.println("String: \"" + text + "\"");
        
        // Length
        int length = text.length();
        System.out.println("Length: " + length);
        
        // Is empty
        String empty = "";
        String nonEmpty = "Hello";
        System.out.println("\nEmpty checks:");
        System.out.println("  empty.isEmpty(): " + empty.isEmpty());
        System.out.println("  nonEmpty.isEmpty(): " + nonEmpty.isEmpty());
        
        // Is blank (Java 11+)
        String blank = "   ";
        String nonBlank = "Hello";
        System.out.println("\nBlank checks:");
        System.out.println("  blank.isBlank(): " + blank.isBlank());
        System.out.println("  nonBlank.isBlank(): " + nonBlank.isBlank());
        
        // Character at specific position
        System.out.println("\nCharacter access:");
        System.out.println("  text.charAt(0): " + text.charAt(0));
        System.out.println("  text.charAt(5): " + text.charAt(5));
        
        // Get bytes
        byte[] textBytes = text.getBytes();
        System.out.println("\nByte representation:");
        System.out.println("  Byte array length: " + textBytes.length);
        System.out.println("  First 5 bytes: " + java.util.Arrays.toString(java.util.Arrays.copyOf(textBytes, 5)));
        
        // Get character array
        char[] textChars = text.toCharArray();
        System.out.println("\nCharacter array:");
        System.out.println("  Character array: " + java.util.Arrays.toString(textChars));
        
        System.out.println();
    }
    
    /**
     * Demonstrates character access and manipulation
     */
    private static void demonstrateCharacterAccess() {
        System.out.println("5. Character Access and Manipulation:");
        
        String text = "Hello World";
        System.out.println("Original: \"" + text + "\"");
        
        // Character iteration
        System.out.println("\nCharacter iteration:");
        for (int i = 0; i < text.length(); i++) {
            System.out.println("  Character " + i + ": '" + text.charAt(i) + "' (ASCII: " + (int) text.charAt(i) + ")");
        }
        
        // Enhanced for loop over characters
        System.out.println("\nEnhanced for loop:");
        for (char c : text.toCharArray()) {
            System.out.println("  Character: '" + c + "'");
        }
        
        // Character code points
        System.out.println("\nCode points:");
        for (int i = 0; i < text.length(); ) {
            int codePoint = text.codePointAt(i);
            System.out.println("  Index " + i + ": " + codePoint + " (Character: '" + (char) codePoint + "')");
            if (Character.isSupplementaryCodePoint(codePoint)) {
                i += 2; // Supplementary character uses 2 char units
            } else {
                i++;
            }
        }
        
        // Character properties
        char testChar = 'A';
        System.out.println("\nCharacter properties for '" + testChar + "':");
        System.out.println("  isDigit: " + Character.isDigit(testChar));
        System.out.println("  isLetter: " + Character.isLetter(testChar));
        System.out.println("  isUpperCase: " + Character.isUpperCase(testChar));
        System.out.println("  isLowerCase: " + Character.isLowerCase(testChar));
        System.out.println("  isWhitespace: " + Character.isWhitespace(testChar));
        
        System.out.println();
    }
    
    /**
     * Demonstrates Unicode handling
     */
    private static void demonstrateUnicodeHandling() {
        System.out.println("6. Unicode Handling:");
        
        // Unicode literals
        String unicode = "Hello \u4F60\u754C"; // Hello 世界
        System.out.println("Unicode string: " + unicode);
        System.out.println("Length: " + unicode.length());
        System.out.println("Byte length (UTF-8): " + unicode.getBytes(java.nio.charset.StandardCharsets.UTF_8).length);
        
        // Emoji and supplementary characters
        String emoji = "Java 👍🚀";
        System.out.println("\nEmoji string: " + emoji);
        System.out.println("Length: " + emoji.length());
        System.out.println("Code point count: " + emoji.codePointCount(0, emoji.length()));
        
        // Iterate over code points
        System.out.println("\nCode point iteration:");
        for (int i = 0; i < emoji.codePointCount(0, emoji.length()); i++) {
            int codePoint = emoji.codePointAt(i);
            System.out.println("  Code point " + i + ": " + codePoint + " (Character: '" + new String(Character.toChars(codePoint)) + "')");
        }
        
        // Different Unicode encodings
        String testString = "Café";
        System.out.println("\nDifferent encodings:");
        
        try {
            byte[] utf8Bytes = testString.getBytes("UTF-8");
            byte[] isoBytes = testString.getBytes("ISO-8859-1");
            byte[] asciiBytes = testString.getBytes("US-ASCII");
            
            System.out.println("  UTF-8 bytes: " + java.util.Arrays.toString(utf8Bytes));
            System.out.println("  ISO-8859-1 bytes: " + java.util.Arrays.toString(isoBytes));
            System.out.println("  US-ASCII bytes: " + java.util.Arrays.toString(asciiBytes));
            
            // Reconstruct from different encodings
            String fromUtf8 = new String(utf8Bytes, "UTF-8");
            String fromIso = new String(isoBytes, "ISO-8859-1");
            String fromAscii = new String(asciiBytes, "US-ASCII");
            
            System.out.println("  From UTF-8: " + fromUtf8);
            System.out.println("  From ISO-8859-1: " + fromIso);
            System.out.println("  From US-ASCII: " + fromAscii);
            
        } catch (java.io.UnsupportedEncodingException e) {
            System.out.println("Encoding error: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates encoding examples
     */
    private static void demonstrateEncoding() {
        System.out.println("7. Encoding Examples:");
        
        String text = "Hello World";
        
        // Default encoding
        byte[] defaultBytes = text.getBytes();
        System.out.println("Default encoding bytes: " + java.util.Arrays.toString(defaultBytes));
        
        // Specific encodings
        try {
            byte[] utf8Bytes = text.getBytes("UTF-8");
            byte[] utf16Bytes = text.getBytes("UTF-16");
            byte[] asciiBytes = text.getBytes("US-ASCII");
            
            System.out.println("\nSpecific encodings:");
            System.out.println("  UTF-8: " + java.util.Arrays.toString(utf8Bytes));
            System.out.println("  UTF-16: " + java.util.Arrays.toString(utf16Bytes));
            System.out.println("  US-ASCII: " + java.util.Arrays.toString(asciiBytes));
            
            // Available charsets
            System.out.println("\nAvailable charsets:");
            java.nio.charset.Charset.availableCharsets().keySet().stream()
                .sorted()
                .limit(10)
                .forEach(charset -> System.out.println("  " + charset));
            
        } catch (java.io.UnsupportedEncodingException e) {
            System.out.println("Encoding error: " + e.getMessage());
        }
        
        // Character set detection
        String encodedText = "Café";
        byte[] bytes = encodedText.getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
        String decoded = new String(bytes, java.nio.charset.StandardCharsets.ISO_8859_1);
        
        System.out.println("\nEncoding detection:");
        System.out.println("  Original: " + encodedText);
        System.out.println("  ISO-8859-1 bytes: " + java.util.Arrays.toString(bytes));
        System.out.println("  Decoded: " + decoded);
        
        System.out.println();
    }
    
    /**
     * Demonstrates performance considerations
     */
    private static void demonstratePerformance() {
        System.out.println("8. Performance Considerations:");
        
        // String concatenation performance
        System.out.println("String concatenation performance:");
        
        // Inefficient concatenation
        long startTime = System.nanoTime();
        String inefficient = "";
        for (int i = 0; i < 1000; i++) {
            inefficient += "Item " + i + ", ";
        }
        long inefficientTime = System.nanoTime() - startTime;
        
        // Efficient concatenation with StringBuilder
        startTime = System.nanoTime();
        StringBuilder efficient = new StringBuilder();
        for (int i = 0; i < 1000; i++) {
            efficient.append("Item ").append(i).append(", ");
        }
        String result = efficient.toString();
        long efficientTime = System.nanoTime() - startTime;
        
        System.out.println("  Inefficient (+ operator): " + inefficientTime + " ns");
        System.out.println("  Efficient (StringBuilder): " + efficientTime + " ns");
        System.out.println("  Performance gain: " + (inefficientTime / efficientTime) + "x");
        
        // String vs StringBuilder for modifications
        System.out.println("\nString vs StringBuilder for modifications:");
        
        String str = "Hello";
        StringBuilder sb = new StringBuilder("Hello");
        
        startTime = System.nanoTime();
        for (int i = 0; i < 100; i++) {
            str = str + " " + i; // Creates new string each time
        }
        long stringTime = System.nanoTime() - startTime;
        
        startTime = System.nanoTime();
        for (int i = 0; i < 100; i++) {
            sb.append(" ").append(i); // Modifies existing builder
        }
        long builderTime = System.nanoTime() - startTime;
        
        System.out.println("  String modifications: " + stringTime + " ns");
        System.out.println("  StringBuilder modifications: " + builderTime + " ns");
        System.out.println("  Performance gain: " + (stringTime / builderTime) + "x");
        
        // Memory usage
        System.out.println("\nMemory usage:");
        Runtime runtime = Runtime.getRuntime();
        
        // String literals (pooled)
        String[] literals = new String[1000];
        for (int i = 0; i < 1000; i++) {
            literals[i] = "Item " + i;
        }
        
        runtime.gc(); // Suggest garbage collection
        long memoryBefore = runtime.totalMemory() - runtime.freeMemory();
        
        // New strings (heap)
        String[] heapStrings = new String[1000];
        for (int i = 0; i < 1000; i++) {
            heapStrings[i] = new String("Item " + i);
        }
        
        runtime.gc();
        long memoryAfter = runtime.totalMemory() - runtime.freeMemory();
        
        System.out.println("  String literals memory: " + (memoryAfter - memoryBefore) + " bytes");
        
        runtime.gc();
        memoryBefore = runtime.totalMemory() - runtime.freeMemory();
        
        // Clear references
        heapStrings = null;
        runtime.gc();
        memoryAfter = runtime.totalMemory() - runtime.freeMemory();
        
        System.out.println("  Heap strings memory: " + (memoryAfter - memoryBefore) + " bytes");
        
        System.out.println();
    }
    
    /**
     * Demonstrates advanced string concepts
     */
    private static void demonstrateAdvancedConcepts() {
        System.out.println("9. Advanced String Concepts:");
        
        // String formatting
        String name = "Alice";
        int age = 25;
        double score = 95.5;
        
        String formatted = String.format("Name: %s, Age: %d, Score: %.1f", name, age, score);
        System.out.println("String formatting:");
        System.out.println("  " + formatted);
        
        // Substring operations
        String text = "Hello World Programming";
        System.out.println("\nSubstring operations:");
        System.out.println("  Original: " + text);
        System.out.println("  Substring(0,5): " + text.substring(0, 5));
        System.out.println("  Substring(6): " + text.substring(6));
        System.out.println("  Substring(6,11): " + text.substring(6, 11));
        
        // String comparison
        String str1 = "hello";
        String str2 = "HELLO";
        System.out.println("\nString comparison:");
        System.out.println("  str1: " + str1);
        System.out.println("  str2: " + str2);
        System.out.println("  equals: " + str1.equals(str2));
        System.out.println("  equalsIgnoreCase: " + str1.equalsIgnoreCase(str2));
        System.out.println("  compareTo: " + str1.compareTo(str2));
        System.out.println("  compareToIgnoreCase: " + str1.compareToIgnoreCase(str2));
        
        // String trimming and padding
        String padded = "Java";
        System.out.println("\nTrimming and padding:");
        System.out.println("  Original: '" + padded + "'");
        System.out.println("  Padded to 10: '" + String.format("%-10s", padded) + "'");
        System.out.println("  Padded to 10 (center): '" + String.format("%10s", padded) + "'");
        System.out.println("  Padded to 10 (right): '" + String.format("%10s", padded) + "'");
        
        System.out.println();
    }
}
