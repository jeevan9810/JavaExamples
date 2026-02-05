package com.javaexamples.strings;

/**
 * StringManipulation - Demonstrates string manipulation techniques in Java
 * 
 * This program shows:
 * - String concatenation methods
 * - Substring extraction
 * - Case conversion operations
 * - Trimming and padding
 * - Replacing and removing characters
 * - String reversal and palindrome checking
 * - String splitting and joining
 * - Regular expression operations
 * - Performance comparisons
 * 
 * @author Java Examples
 * @version 1.0
 * @since 1.0
 */
public class StringManipulation {
    
    /**
     * Main method to demonstrate string manipulation
     * 
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        System.out.println("=== String Manipulation Demonstration ===\n");
        
        // Demonstrate concatenation
        demonstrateConcatenation();
        
        // Show substring operations
        demonstrateSubstrings();
        
        // Demonstrate case conversion
        demonstrateCaseConversion();
        
        // Show trimming and padding
        demonstrateTrimmingAndPadding();
        
        // Demonstrate replacement operations
        demonstrateReplacement();
        
        // Show string reversal
        demonstrateReversal();
        
        // Demonstrate palindrome checking
        demonstratePalindromeChecking();
        
        // Show splitting and joining
        demonstrateSplittingAndJoining();
        
        // Show regular expressions
        demonstrateRegularExpressions();
        
        // Performance comparison
        demonstratePerformance();
    }
    
    /**
     * Demonstrates string concatenation methods
     */
    private static void demonstrateConcatenation() {
        System.out.println("1. String Concatenation Methods:");
        
        // Using + operator
        String str1 = "Hello" + " " + "World";
        System.out.println("Using + operator: " + str1);
        
        // Using concat method
        String str2 = "Hello".concat(" ").concat("World");
        System.out.println("Using concat method: " + str2);
        
        // Using StringBuilder (efficient)
        StringBuilder sb = new StringBuilder();
        sb.append("Hello").append(" ").append("World");
        String str3 = sb.toString();
        System.out.println("Using StringBuilder: " + str3);
        
        // Using String.join (Java 8+)
        String str4 = String.join(" ", "Hello", "World");
        System.out.println("Using String.join: " + str4);
        
        // Concatenating arrays of strings
        String[] words = {"Java", "is", "awesome"};
        String str5 = String.join(" ", words);
        System.out.println("Joining array: " + str5);
        
        // Performance comparison
        System.out.println("\nPerformance comparison:");
        long startTime = System.nanoTime();
        String result1 = "";
        for (int i = 0; i < 1000; i++) {
            result1 += "test";
        }
        long plusTime = System.nanoTime() - startTime;
        
        startTime = System.nanoTime();
        StringBuilder sb2 = new StringBuilder();
        for (int i = 0; i < 1000; i++) {
            sb2.append("test");
        }
        String result2 = sb2.toString();
        long builderTime = System.nanoTime() - startTime;
        
        System.out.println("  + operator: " + plusTime + " ns");
        System.out.println("  StringBuilder: " + builderTime + " ns");
        System.out.println("  Performance gain: " + (plusTime / builderTime) + "x");
        
        System.out.println();
    }
    
    /**
     * Demonstrates substring operations
     */
    private static void demonstrateSubstrings() {
        System.out.println("2. Substring Operations:");
        
        String text = "Java Programming Language";
        System.out.println("Original: " + text);
        
        // Basic substring
        String sub1 = text.substring(0, 4);
        System.out.println("substring(0, 4): " + sub1);
        
        String sub2 = text.substring(5);
        System.out.println("substring(5): " + sub2);
        
        String sub3 = text.substring(5, 16);
        System.out.println("substring(5, 16): " + sub3);
        
        // Substring with validation
        try {
            String invalid = text.substring(0, 30); // Index out of bounds
            System.out.println("Invalid substring: " + invalid);
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("Caught exception: " + e.getMessage());
        }
        
        // Using subSequence
        CharSequence seq = text.subSequence(0, 4);
        System.out.println("subSequence(0, 4): " + seq);
        
        // Extract words
        String[] words = text.split(" ");
        System.out.println("Words: " + java.util.Arrays.toString(words));
        System.out.println("First word: " + words[0]);
        System.out.println("Last word: " + words[words.length - 1]);
        
        // Extract characters at specific positions
        System.out.println("\nCharacters at specific positions:");
        for (int i = 0; i < text.length(); i += 5) {
            System.out.println("  Position " + i + ": '" + text.charAt(i) + "'");
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates case conversion operations
     */
    private static void demonstrateCaseConversion() {
        System.out.println("3. Case Conversion Operations:");
        
        String text = "Hello World";
        System.out.println("Original: " + text);
        
        // To uppercase
        String upper = text.toUpperCase();
        System.out.println("toUpperCase(): " + upper);
        
        // To lowercase
        String lower = text.toLowerCase();
        System.out.println("toLowerCase(): " + lower);
        
        // Capitalize first letter
        String capitalized = capitalize(text);
        System.out.println("Capitalized: " + capitalized);
        
        // Toggle case
        String toggled = toggleCase(text);
        System.out.println("Toggled case: " + toggled);
        
        // Case conversion with locale
        String turkishUpper = text.toUpperCase(new java.util.Locale("tr", "TR"));
        String turkishLower = text.toLowerCase(new java.util.Locale("tr", "TR"));
        System.out.println("\nLocale-specific (Turkish):");
        System.out.println("  toUpperCase(tr): " + turkishUpper);
        System.out.println("  toLowerCase(tr): " + turkishLower);
        
        // Character by character conversion
        System.out.println("\nCharacter by character conversion:");
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (i % 2 == 0) {
                result.append(Character.toUpperCase(c));
            } else {
                result.append(Character.toLowerCase(c));
            }
        }
        System.out.println("  Alternating case: " + result.toString());
        
        System.out.println();
    }
    
    /**
     * Demonstrates trimming and padding operations
     */
    private static void demonstrateTrimmingAndPadding() {
        System.out.println("4. Trimming and Padding Operations:");
        
        // Trimming examples
        String padded = "   Hello World   ";
        System.out.println("Original: '" + padded + "'");
        System.out.println("trim(): '" + padded.trim() + "'");
        System.out.println("strip(): '" + padded.strip() + "'"); // Java 11+
        
        // Strip specific characters
        String withDots = "...Hello World...";
        System.out.println("\nStrip specific characters:");
        System.out.println("Original: '" + withDots + "'");
        System.out.println("stripLeading('.'): '" + withDots.stripLeading(".") + "'");
        System.out.println("stripTrailing('.'): '" + withDots.stripTrailing(".") + "'");
        System.out.println("stripBoth('.'): '" + withDots.stripBoth(".") + "'");
        
        // Padding examples
        String text = "Java";
        System.out.println("\nPadding examples:");
        System.out.println("Original: '" + text + "'");
        
        // Left padding
        String leftPadded = String.format("%10s", text);
        System.out.println("Left padded to 10: '" + leftPadded + "'");
        
        // Right padding
        String rightPadded = String.format("%-10s", text);
        System.out.println("Right padded to 10: '" + rightPadded + "'");
        
        // Center padding
        String centered = String.format("%10s", "Java").replace("Java", " Java ");
        System.out.println("Centered in 10: '" + centered + "'");
        
        // Custom padding
        String customPadded = padString(text, '*', 12);
        System.out.println("Custom padded: '" + customPadded + "'");
        
        // Zero padding
        String number = "42";
        String zeroPadded = String.format("%08d", 42);
        System.out.println("Zero padded number: '" + zeroPadded + "'");
        
        System.out.println();
    }
    
    /**
     * Demonstrates replacement operations
     */
    private static void demonstrateReplacement() {
        System.out.println("5. Replacement Operations:");
        
        String text = "Hello World, Hello Java";
        System.out.println("Original: " + text);
        
        // Simple replace
        String replaced1 = text.replace("Hello", "Hi");
        System.out.println("replace('Hello', 'Hi'): " + replaced1);
        
        // Replace all occurrences
        String replaced2 = text.replaceAll("Hello", "Hi");
        System.out.println("replaceAll('Hello', 'Hi'): " + replaced2);
        
        // Replace first occurrence
        String replaced3 = text.replaceFirst("Hello", "Hi");
        System.out.println("replaceFirst('Hello', 'Hi'): " + replaced3);
        
        // Replace with regular expression
        String replaced4 = text.replaceAll("Hello", "Hi");
        System.out.println("Regex replace: " + replaced4);
        
        // Remove characters
        String cleaned = text.replaceAll("[,\\s]+", " ");
        System.out.println("Remove punctuation and extra spaces: " + cleaned);
        
        // Replace multiple characters
        String multiReplace = "Java123".replaceAll("[0-9]", "#");
        System.out.println("Replace digits with #: " + multiReplace);
        
        // Character replacement
        String charReplaced = text.replace('o', '0');
        System.out.println("Replace 'o' with '0': " + charReplaced);
        
        // Using StringBuilder for complex replacement
        StringBuilder sb = new StringBuilder(text);
        int index = sb.indexOf("World");
        if (index != -1) {
            sb.replace(index, index + 5, "Universe");
        }
        System.out.println("StringBuilder replace: " + sb.toString());
        
        System.out.println();
    }
    
    /**
     * Demonstrates string reversal
     */
    private static void demonstrateReversal() {
        System.out.println("6. String Reversal:");
        
        String text = "Hello World";
        System.out.println("Original: " + text);
        
        // Using StringBuilder
        String reversed1 = new StringBuilder(text).reverse().toString();
        System.out.println("StringBuilder reverse: " + reversed1);
        
        // Manual reversal
        char[] chars = text.toCharArray();
        for (int i = 0; i < chars.length / 2; i++) {
            char temp = chars[i];
            chars[i] = chars[chars.length - 1 - i];
            chars[chars.length - 1 - i] = temp;
        }
        String reversed2 = new String(chars);
        System.out.println("Manual reverse: " + reversed2);
        
        // Using char array
        char[] reversedChars = new char[chars.length];
        for (int i = 0; i < chars.length; i++) {
            reversedChars[i] = chars[chars.length - 1 - i];
        }
        String reversed3 = new String(reversedChars);
        System.out.println("Char array reverse: " + reversed3);
        
        // Reverse words in sentence
        String sentence = "Java is fun";
        String[] words = sentence.split(" ");
        StringBuilder sb = new StringBuilder();
        for (int i = words.length - 1; i >= 0; i--) {
            if (i < words.length - 1) {
                sb.append(words[i]).append(" ");
            } else {
                sb.append(words[i]);
            }
        }
        System.out.println("Reverse words: " + sb.toString());
        
        // Reverse each word
        sb = new StringBuilder();
        for (String word : words) {
            sb.append(new StringBuilder(word).reverse().toString()).append(" ");
        }
        System.out.println("Reverse each word: " + sb.toString().trim());
        
        System.out.println();
    }
    
    /**
     * Demonstrates palindrome checking
     */
    private static void demonstratePalindromeChecking() {
        System.out.println("7. Palindrome Checking:");
        
        String[] testStrings = {
            "racecar", "hello", "A man, a plan, a canal: Panama", "Java", "madam"
        };
        
        for (String test : testStrings) {
            System.out.println("\nTesting: \"" + test + "\"");
            
            // Simple palindrome check
            String normalized = test.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
            boolean isPalindrome = isPalindrome(normalized);
            System.out.println("  Is palindrome: " + isPalindrome);
            
            // Case-insensitive palindrome
            String reversed = new StringBuilder(normalized).reverse().toString();
            boolean caseInsensitive = normalized.equalsIgnoreCase(reversed);
            System.out.println("  Case-insensitive: " + caseInsensitive);
            
            // Ignore punctuation and spaces
            String cleaned = test.replaceAll("[^a-zA-Z]", "").toLowerCase();
            boolean cleanedPalindrome = isPalindrome(cleaned);
            System.out.println("  Cleaned palindrome: " + cleanedPalindrome);
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates splitting and joining operations
     */
    private static void demonstrateSplittingAndJoining() {
        System.out.println("8. Splitting and Joining Operations:");
        
        // Basic split
        String text = "Java,Python,C++,JavaScript";
        String[] languages = text.split(",");
        System.out.println("Split by comma: " + java.util.Arrays.toString(languages));
        
        // Split with limit
        String[] limited = text.split(",", 2);
        System.out.println("Split with limit 2: " + java.util.Arrays.toString(limited));
        
        // Split with regex
        String sentence = "Hello   World   Java";
        String[] words = sentence.split("\\s+");
        System.out.println("Split by whitespace: " + java.util.Arrays.toString(words));
        
        // Split with multiple delimiters
        String data = "name=John;age=25;city=NY";
        String[] pairs = data.split(";");
        System.out.println("Split by semicolon: " + java.util.Arrays.toString(pairs));
        
        // Joining with delimiter
        String joined1 = String.join(", ", languages);
        System.out.println("Join with comma: " + joined1);
        
        // Join with prefix and suffix
        String joined2 = String.join(" | ", languages);
        System.out.println("Join with pipe: " + joined2);
        
        // Join from array
        String[] words = {"Java", "is", "awesome"};
        String sentence = String.join(" ", words);
        System.out.println("Join words: " + sentence);
        
        // Join with collector (Java 8+)
        String collected = java.util.Arrays.asList(languages)
                .stream()
                .collect(java.util.stream.Collectors.joining(", "));
        System.out.println("Join with collector: " + collected);
        
        // Custom join implementation
        String customJoin = customJoin(languages, ", ");
        System.out.println("Custom join: " + customJoin);
        
        System.out.println();
    }
    
    /**
     * Demonstrates regular expression operations
     */
    private static void demonstrateRegularExpressions() {
        System.out.println("9. Regular Expression Operations:");
        
        String text = "Contact us at support@example.com or admin@test.org";
        System.out.println("Original: " + text);
        
        // Email validation
        boolean isValidEmail = text.matches(".*[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}.*");
        System.out.println("Is valid email: " + isValidEmail);
        
        // Extract emails
        java.util.regex.Pattern emailPattern = java.util.regex.Pattern.compile("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}");
        java.util.regex.Matcher matcher = emailPattern.matcher(text);
        
        System.out.println("Extracted emails:");
        while (matcher.find()) {
            System.out.println("  " + matcher.group());
        }
        
        // Extract numbers
        String textWithNumbers = "Order #12345 for $67.89 items";
        java.util.regex.Pattern numberPattern = java.util.regex.Pattern.compile("\\d+(?:\\.\\d+)?");
        java.util.regex.Matcher numberMatcher = numberPattern.matcher(textWithNumbers);
        
        System.out.println("\nExtracted numbers:");
        while (numberMatcher.find()) {
            System.out.println("  " + numberMatcher.group());
        }
        
        // Replace all non-digits
        String onlyDigits = textWithNumbers.replaceAll("[^\\d.]", "");
        System.out.println("Only digits: " + onlyDigits);
        
        // Split by word boundaries
        String[] words = text.split("\\s+");
        System.out.println("\nSplit by word boundaries:");
        for (String word : words) {
            System.out.println("  " + word);
        }
        
        // Validate phone number format
        String phone = "123-456-7890";
        boolean isValidPhone = phone.matches("\\d{3}-\\d{3}-\\d{4}");
        System.out.println("\nPhone validation:");
        System.out.println("  Phone: " + phone);
        System.out.println("  Valid format: " + isValidPhone);
        
        System.out.println();
    }
    
    /**
     * Demonstrates performance comparison
     */
    private static void demonstratePerformance() {
        System.out.println("10. Performance Comparison:");
        
        int iterations = 10000;
        String base = "test";
        
        // String concatenation with +
        long startTime = System.nanoTime();
        String result1 = "";
        for (int i = 0; i < iterations; i++) {
            result1 += base + i;
        }
        long plusTime = System.nanoTime() - startTime;
        
        // StringBuilder
        startTime = System.nanoTime();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < iterations; i++) {
            sb.append(base).append(i);
        }
        String result2 = sb.toString();
        long builderTime = System.nanoTime() - startTime;
        
        // StringBuffer (thread-safe)
        startTime = System.nanoTime();
        StringBuffer buffer = new StringBuffer();
        for (int i = 0; i < iterations; i++) {
            buffer.append(base).append(i);
        }
        String result3 = buffer.toString();
        long bufferTime = System.nanoTime() - startTime;
        
        // String.concat
        startTime = System.nanoTime();
        String result4 = "";
        for (int i = 0; i < iterations; i++) {
            result4 = result4.concat(base + i);
        }
        long concatTime = System.nanoTime() - startTime;
        
        System.out.println("Performance comparison (" + iterations + " iterations):");
        System.out.println("  String +: " + plusTime + " ns");
        System.out.println("  StringBuilder: " + builderTime + " ns");
        System.out.println("  StringBuffer: " + bufferTime + " ns");
        System.out.println("  String.concat: " + concatTime + " ns");
        
        System.out.println("\nRelative performance (StringBuilder = 1.0x):");
        System.out.println("  String +: " + String.format("%.1fx", (double) plusTime / builderTime));
        System.out.println("  StringBuffer: " + String.format("%.1fx", (double) bufferTime / builderTime));
        System.out.println("  String.concat: " + String.format("%.1fx", (double) concatTime / builderTime));
        
        // Memory usage comparison
        System.out.println("\nMemory usage comparison:");
        Runtime runtime = Runtime.getRuntime();
        
        // Test string literals (pooled)
        runtime.gc();
        long beforePool = runtime.totalMemory() - runtime.freeMemory();
        String[] pooled = new String[1000];
        for (int i = 0; i < 1000; i++) {
            pooled[i] = "test"; // Uses string pool
        }
        long afterPool = runtime.totalMemory() - runtime.freeMemory();
        long poolMemory = afterPool - beforePool;
        
        // Test new strings (heap)
        runtime.gc();
        long beforeHeap = runtime.totalMemory() - runtime.freeMemory();
        String[] heap = new String[1000];
        for (int i = 0; i < 1000; i++) {
            heap[i] = new String("test"); // Creates new objects
        }
        long afterHeap = runtime.totalMemory() - runtime.freeMemory();
        long heapMemory = afterHeap - beforeHeap;
        
        System.out.println("  String literals (pooled): " + poolMemory + " bytes");
        System.out.println("  New strings (heap): " + heapMemory + " bytes");
        System.out.println("  Memory difference: " + (heapMemory - poolMemory) + " bytes");
        
        System.out.println();
    }
    
    // Helper methods
    
    /**
     * Capitalize first letter of string
     */
    private static String capitalize(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        return str.substring(0, 1).toUpperCase() + str.substring(1);
    }
    
    /**
     * Toggle case of each character
     */
    private static String toggleCase(String str) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (Character.isUpperCase(c)) {
                result.append(Character.toLowerCase(c));
            } else {
                result.append(Character.toUpperCase(c));
            }
        }
        return result.toString();
    }
    
    /**
     * Check if string is palindrome
     */
    private static boolean isPalindrome(String str) {
        int left = 0;
        int right = str.length() - 1;
        
        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        
        return true;
    }
    
    /**
     * Custom string join implementation
     */
    private static String customJoin(String[] array, String delimiter) {
        if (array.length == 0) {
            return "";
        }
        
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < array.length; i++) {
            if (i > 0) {
                result.append(delimiter);
            }
            result.append(array[i]);
        }
        
        return result.toString();
    }
    
    /**
     * Pad string with specified character
     */
    private static String padString(String str, char padChar, int totalLength) {
        if (str.length() >= totalLength) {
            return str;
        }
        
        int paddingLength = totalLength - str.length();
        StringBuilder padding = new StringBuilder();
        for (int i = 0; i < paddingLength; i++) {
            padding.append(padChar);
        }
        
        return padding.append(str).toString();
    }
}
