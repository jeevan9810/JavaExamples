package com.javaexamples.datatypes;

/**
 * LiteralsDemo - Demonstrates different types of literals in Java
 * 
 * This program shows:
 * - Integer literals (decimal, octal, hexadecimal, binary)
 * - Floating-point literals
 * - Character literals and escape sequences
 * - Boolean literals
 * - String literals
 * - Special literals (null)
 * - Underscore usage in numeric literals
 * - Literal type specifications
 * 
 * @author Java Examples
 * @version 1.0
 * @since 1.0
 */
public class LiteralsDemo {
    
    /**
     * Main method to demonstrate literals
     * 
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        System.out.println("=== Literals Demo ===\n");
        
        // Demonstrate integer literals
        demonstrateIntegerLiterals();
        
        // Demonstrate floating-point literals
        demonstrateFloatingPointLiterals();
        
        // Demonstrate character literals
        demonstrateCharacterLiterals();
        
        // Demonstrate boolean literals
        demonstrateBooleanLiterals();
        
        // Demonstrate string literals
        demonstrateStringLiterals();
        
        // Show underscore usage in numeric literals
        demonstrateUnderscoreLiterals();
        
        // Demonstrate special literals
        demonstrateSpecialLiterals();
    }
    
    /**
     * Demonstrates integer literals in different bases
     */
    private static void demonstrateIntegerLiterals() {
        System.out.println("1. Integer Literals:");
        
        // Decimal literals (base 10)
        int decimal1 = 100;
        int decimal2 = 0;      // Zero
        int decimal3 = -50;    // Negative
        int decimal4 = 1_000_000;  // With underscore
        
        System.out.println("Decimal literals:");
        System.out.println("  100 → " + decimal1);
        System.out.println("  0 → " + decimal2);
        System.out.println("  -50 → " + decimal3);
        System.out.println("  1_000_000 → " + decimal4);
        
        // Octal literals (base 8) - prefix 0
        int octal1 = 0100;     // 64 in decimal
        int octal2 = 077;      // 63 in decimal
        
        System.out.println("\nOctal literals (prefix 0):");
        System.out.println("  0100 → " + octal1 + " (decimal)");
        System.out.println("  077 → " + octal2 + " (decimal)");
        System.out.println("  Verification: 0100 = " + (8*8) + " in decimal");
        
        // Hexadecimal literals (base 16) - prefix 0x or 0X
        int hex1 = 0x100;      // 256 in decimal
        int hex2 = 0xFF;       // 255 in decimal
        int hex3 = 0X1A;       // 26 in decimal
        
        System.out.println("\nHexadecimal literals (prefix 0x):");
        System.out.println("  0x100 → " + hex1 + " (decimal)");
        System.out.println("  0xFF → " + hex2 + " (decimal)");
        System.out.println("  0X1A → " + hex3 + " (decimal)");
        System.out.println("  Verification: 0xFF = " + (15*16 + 15) + " in decimal");
        
        // Binary literals (base 2) - prefix 0b or 0B (Java 7+)
        int binary1 = 0b1010;  // 10 in decimal
        int binary2 = 0b11111111;  // 255 in decimal
        int binary3 = 0B1000000;   // 64 in decimal
        
        System.out.println("\nBinary literals (prefix 0b):");
        System.out.println("  0b1010 → " + binary1 + " (decimal)");
        System.out.println("  0b11111111 → " + binary2 + " (decimal)");
        System.out.println("  0B1000000 → " + binary3 + " (decimal)");
        
        // Long literals - suffix L or l
        long long1 = 100L;     // Long literal
        long long2 = 100l;     // Also valid but L is preferred
        long long3 = 0x100L;  // Hexadecimal long
        long long4 = 0b1000L;  // Binary long
        
        System.out.println("\nLong literals (suffix L):");
        System.out.println("  100L → " + long1);
        System.out.println("  0x100L → " + long3);
        System.out.println("  0b1000L → " + long4);
        
        System.out.println();
    }
    
    /**
     * Demonstrates floating-point literals
     */
    private static void demonstrateFloatingPointLiterals() {
        System.out.println("2. Floating-Point Literals:");
        
        // Double literals (default)
        double double1 = 3.14;
        double double2 = 0.0;
        double double3 = -2.5;
        double double4 = 1.0e10;    // Scientific notation
        double double5 = 1E-5;      // Scientific notation (negative exponent)
        double double6 = 100.0d;     // Explicit double with suffix d
        
        System.out.println("Double literals (default):");
        System.out.println("  3.14 → " + double1);
        System.out.println("  1.0e10 → " + double4);
        System.out.println("  1E-5 → " + double5);
        System.out.println("  100.0d → " + double6);
        
        // Float literals - suffix f or F
        float float1 = 3.14f;
        float float2 = 1.0e5f;
        float float3 = 100.0F;
        
        System.out.println("\nFloat literals (suffix f):");
        System.out.println("  3.14f → " + float1);
        System.out.println("  1.0e5f → " + float2);
        System.out.println("  100.0F → " + float3);
        
        // Special floating-point literals
        double infinity = Double.POSITIVE_INFINITY;
        double negInfinity = Double.NEGATIVE_INFINITY;
        double nan = Double.NaN;
        
        System.out.println("\nSpecial floating-point literals:");
        System.out.println("  Double.POSITIVE_INFINITY → " + infinity);
        System.out.println("  Double.NEGATIVE_INFINITY → " + negInfinity);
        System.out.println("  Double.NaN → " + nan);
        System.out.println("  NaN == NaN: " + (nan == nan));  // Always false
        
        // Hexadecimal floating-point literals (Java 7+)
        double hexFloat1 = 0x1.1p2;   // 1.0625 * 2^2 = 4.25
        double hexFloat2 = 0X1.8P1;   // 1.5 * 2^1 = 3.0
        
        System.out.println("\nHexadecimal floating-point literals:");
        System.out.println("  0x1.1p2 → " + hexFloat1);
        System.out.println("  0X1.8P1 → " + hexFloat2);
        
        System.out.println();
    }
    
    /**
     * Demonstrates character literals and escape sequences
     */
    private static void demonstrateCharacterLiterals() {
        System.out.println("3. Character Literals:");
        
        // Simple character literals
        char char1 = 'A';
        char char2 = 'a';
        char char3 = '1';
        char char4 = '$';
        
        System.out.println("Simple character literals:");
        System.out.println("  'A' → '" + char1 + "' (ASCII: " + (int)char1 + ")");
        System.out.println("  'a' → '" + char2 + "' (ASCII: " + (int)char2 + ")");
        System.out.println("  '1' → '" + char3 + "' (ASCII: " + (int)char3 + ")");
        System.out.println("  '$' → '" + char4 + "' (ASCII: " + (int)char4 + ")");
        
        // Unicode character literals
        char unicode1 = '\u0041';    // 'A'
        char unicode2 = '\u03A9';    // Greek Omega (Ω)
        char unicode3 = '\u20AC';    // Euro symbol (€)
        char unicode4 = '\u263A';    // Smiley face (☺)
        
        System.out.println("\nUnicode character literals:");
        System.out.println("  \\u0041 → '" + unicode1 + "'");
        System.out.println("  \\u03A9 → '" + unicode2 + "'");
        System.out.println("  \\u20AC → '" + unicode3 + "'");
        System.out.println("  \\u263A → '" + unicode4 + "'");
        
        // Escape sequences
        char newline = '\n';
        char tab = '\t';
        char backspace = '\b';
        char carriageReturn = '\r';
        char formFeed = '\f';
        char backslash = '\\';
        char singleQuote = '\'';
        char doubleQuote = '\"';
        
        System.out.println("\nEscape sequences:");
        System.out.println("  \\n (newline):" + newline + "  New line");
        System.out.println("  \\t (tab):" + tab + "  Tabbed");
        System.out.println("  \\\\ (backslash): " + backslash);
        System.out.println("  \\' (single quote): '" + singleQuote + "'");
        System.out.println("  \\\" (double quote): \"" + doubleQuote + "\"");
        
        // Octal escape sequences
        char octalEscape1 = '\101';   // 'A' in octal
        char octalEscape2 = '\141';   // 'a' in octal
        
        System.out.println("\nOctal escape sequences:");
        System.out.println("  \\101 → '" + octalEscape1 + "'");
        System.out.println("  \\141 → '" + octalEscape2 + "'");
        
        System.out.println();
    }
    
    /**
     * Demonstrates boolean literals
     */
    private static void demonstrateBooleanLiterals() {
        System.out.println("4. Boolean Literals:");
        
        // Boolean literals
        boolean bool1 = true;
        boolean bool2 = false;
        
        System.out.println("Boolean literals:");
        System.out.println("  true → " + bool1);
        System.out.println("  false → " + bool2);
        
        // Boolean in expressions
        boolean result1 = (5 > 3);    // true
        boolean result2 = (5 < 3);    // false
        
        System.out.println("\nBoolean expressions:");
        System.out.println("  (5 > 3) → " + result1);
        System.out.println("  (5 < 3) → " + result2);
        
        // Boolean operations
        boolean andResult = true && false;
        boolean orResult = true || false;
        boolean notResult = !true;
        
        System.out.println("\nBoolean operations:");
        System.out.println("  true && false → " + andResult);
        System.out.println("  true || false → " + orResult);
        System.out.println("  !true → " + notResult);
        
        System.out.println();
    }
    
    /**
     * Demonstrates string literals
     */
    private static void demonstrateStringLiterals() {
        System.out.println("5. String Literals:");
        
        // Simple string literals
        String string1 = "Hello, World!";
        String string2 = "Java Programming";
        String string3 = "";           // Empty string
        String string4 = " ";          // String with space
        
        System.out.println("Simple string literals:");
        System.out.println("  \"Hello, World!\" → " + string1);
        System.out.println("  \"Java Programming\" → " + string2);
        System.out.println("  \"\" (empty) → \"" + string3 + "\"");
        System.out.println("  \" \" (space) → \"" + string4 + "\"");
        
        // String literals with escape sequences
        String multiline = "Line 1\nLine 2\nLine 3";
        String withTabs = "Column1\tColumn2\tColumn3";
        String withQuotes = "He said, \"Hello!\"";
        String withBackslash = "C:\\Program Files\\Java";
        
        System.out.println("\nString literals with escape sequences:");
        System.out.println("  \"Line 1\\nLine 2\\nLine 3\":");
        System.out.println(multiline);
        System.out.println("  \"Column1\\tColumn2\\tColumn3\": " + withTabs);
        System.out.println("  \"He said, \\\"Hello!\\\"\": " + withQuotes);
        System.out.println("  \"C:\\\\Program Files\\\\Java\": " + withBackslash);
        
        // Unicode in string literals
        String unicodeString = "Unicode: \u03A9\u20AC\u263A";
        
        System.out.println("\nUnicode in string literals:");
        System.out.println("  \"Unicode: \\u03A9\\u20AC\\u263A\": " + unicodeString);
        
        System.out.println();
    }
    
    /**
     * Demonstrates underscore usage in numeric literals (Java 7+)
     */
    private static void demonstrateUnderscoreLiterals() {
        System.out.println("6. Underscore in Numeric Literals:");
        
        // Integer literals with underscores
        int readableInt1 = 1_000_000;
        int readableInt2 = 123_456_789;
        int readableInt3 = 1_2_3_4_5;
        
        System.out.println("Integer literals with underscores:");
        System.out.println("  1_000_000 → " + readableInt1);
        System.out.println("  123_456_789 → " + readableInt2);
        System.out.println("  1_2_3_4_5 → " + readableInt3);
        
        // Long literals with underscores
        long readableLong = 9_876_543_210L;
        
        System.out.println("\nLong literals with underscores:");
        System.out.println("  9_876_543_210L → " + readableLong);
        
        // Floating-point literals with underscores
        double readableDouble1 = 3.141_592_653;
        double readableDouble2 = 1_000.000_1;
        float readableFloat = 1_234.567_890f;
        
        System.out.println("\nFloating-point literals with underscores:");
        System.out.println("  3.141_592_653 → " + readableDouble1);
        System.out.println("  1_000.000_1 → " + readableDouble2);
        System.out.println("  1_234.567_890f → " + readableFloat);
        
        // Binary literals with underscores
        int binaryReadable = 0b1010_1100_1111_0000;
        
        System.out.println("\nBinary literals with underscores:");
        System.out.println("  0b1010_1100_1111_0000 → " + binaryReadable);
        
        // Hexadecimal literals with underscores
        int hexReadable = 0xAB_CD_EF;
        
        System.out.println("\nHexadecimal literals with underscores:");
        System.out.println("  0xAB_CD_EF → " + hexReadable);
        
        // Invalid underscore placements (commented out as they cause compilation errors)
        /*
        int invalid1 = _123;        // Cannot start with underscore
        int invalid2 = 123_;        // Cannot end with underscore
        int invalid3 = 12__3;       // Cannot have consecutive underscores
        int invalid4 = 0x_123;      // Cannot be right after 0x
        float invalid5 = 123._45;   // Cannot be before decimal point
        float invalid6 = 123.45_;   // Cannot be at the end
        */
        
        System.out.println();
    }
    
    /**
     * Demonstrates special literals
     */
    private static void demonstrateSpecialLiterals() {
        System.out.println("7. Special Literals:");
        
        // null literal
        String nullString = null;
        Object nullObject = null;
        
        System.out.println("null literal:");
        System.out.println("  String nullString = null → " + nullString);
        System.out.println("  nullString == null → " + (nullString == null));
        
        // Using null safely
        if (nullString != null) {
            System.out.println("  String length: " + nullString.length());
        } else {
            System.out.println("  String is null, cannot get length");
        }
        
        // Class literals
        Class<String> stringClass = String.class;
        Class<Integer> intClass = int.class;
        Class<LiteralsDemo> thisClass = LiteralsDemo.class;
        
        System.out.println("\nClass literals:");
        System.out.println("  String.class → " + stringClass);
        System.out.println("  int.class → " + intClass);
        System.out.println("  LiteralsDemo.class → " + thisClass);
        
        System.out.println();
    }
    
    /**
     * Demonstrates literal type inference
     */
    public static void demonstrateTypeInference() {
        System.out.println("8. Literal Type Inference:");
        
        // Integer literals are int by default
        // If too large for int, must specify long
        // int tooLarge = 2147483648;  // Compilation error
        long largeNumber = 2147483648L;  // OK with L suffix
        
        System.out.println("Large number: " + largeNumber);
        
        // Floating-point literals are double by default
        // float f = 3.14;  // Compilation error
        float f = 3.14f;    // OK with f suffix
        
        System.out.println("Float literal: " + f);
        
        System.out.println();
    }
}
