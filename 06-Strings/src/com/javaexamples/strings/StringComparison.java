package com.javaexamples.strings;

/**
 * StringComparison - Demonstrates string comparison techniques in Java
 * 
 * This program shows:
 * - Equality comparison (equals vs ==)
 * - Lexicographical comparison (compareTo)
 * - Case-insensitive comparison
 * - Region comparison
 * - Collator for locale-aware comparison
 * - Performance comparison of methods
 * - Custom comparison logic
 * - Unicode and encoding considerations
 * - Best practices for string comparison
 * 
 * @author Java Examples
 * @version 1.0
 * @since 1.0
 */
public class StringComparison {
    
    /**
     * Main method to demonstrate string comparison
     * 
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        System.out.println("=== String Comparison Demonstration ===\n");
        
        // Demonstrate equality comparison
        demonstrateEqualityComparison();
        
        // Show lexicographical comparison
        demonstrateLexicographicalComparison();
        
        // Demonstrate case-insensitive comparison
        demonstrateCaseInsensitiveComparison();
        
        // Show region comparison
        demonstrateRegionComparison();
        
        // Demonstrate locale-aware comparison
        demonstrateLocaleAwareComparison();
        
        // Performance comparison
        demonstratePerformanceComparison();
        
        // Custom comparison logic
        demonstrateCustomComparison();
        
        // Unicode considerations
        demonstrateUnicodeConsiderations();
    }
    
    /**
     * Demonstrates equality comparison methods
     */
    private static void demonstrateEqualityComparison() {
        System.out.println("1. Equality Comparison:");
        
        // String literals (pooled)
        String literal1 = "Hello";
        String literal2 = "Hello";
        System.out.println("String literals:");
        System.out.println("  literal1: " + literal1);
        System.out.println("  literal2: " + literal2);
        System.out.println("  literal1 == literal2: " + (literal1 == literal2));
        System.out.println("  literal1.equals(literal2): " + literal1.equals(literal2));
        System.out.println("  literal1.hashCode(): " + literal1.hashCode());
        System.out.println("  literal2.hashCode(): " + literal2.hashCode());
        
        // New strings (not pooled)
        String new1 = new String("Hello");
        String new2 = new String("Hello");
        System.out.println("\nNew strings:");
        System.out.println("  new1: " + new1);
        System.out.println("  new2: " + new2);
        System.out.println("  new1 == new2: " + (new1 == new2));
        System.out.println("  new1.equals(new2): " + new1.equals(new2));
        System.out.println("  new1.hashCode(): " + new1.hashCode());
        System.out.println("  new2.hashCode(): " + new2.hashCode());
        
        // Cross comparison
        System.out.println("\nCross comparison:");
        System.out.println("  literal == new: " + (literal1 == new1));
        System.out.println("  literal.equals(new): " + literal1.equals(new1));
        System.out.println("  Objects.equals(literal, new): " + java.util.Objects.equals(literal1, new1));
        
        // Null safety
        String nullString = null;
        System.out.println("\nNull safety:");
        System.out.println("  null == null: " + (nullString == null));
        try {
            System.out.println("  null.equals(null): " + nullString.equals(null));
        } catch (NullPointerException e) {
            System.out.println("  null.equals(null) threw NPE");
        }
        
        System.out.println("  Objects.equals(null, null): " + java.util.Objects.equals(nullString, null));
        
        // Empty string comparison
        String empty1 = "";
        String empty2 = "";
        System.out.println("\nEmpty string comparison:");
        System.out.println("  empty1 == empty2: " + (empty1 == empty2));
        System.out.println("  empty1.equals(empty2): " + empty1.equals(empty2));
        System.out.println("  empty1.isEmpty(): " + empty1.isEmpty());
        System.out.println("  empty1.length(): " + empty1.length());
        
        System.out.println();
    }
    
    /**
     * Demonstrates lexicographical comparison
     */
    private static void demonstrateLexicographicalComparison() {
        System.out.println("2. Lexicographical Comparison:");
        
        String[] words = {"Apple", "Banana", "Cherry", "Date"};
        System.out.println("Words for comparison: " + java.util.Arrays.toString(words));
        
        // compareTo examples
        System.out.println("\ncompareTo examples:");
        for (int i = 0; i < words.length; i++) {
            for (int j = i + 1; j < words.length; j++) {
                int result = words[i].compareTo(words[j]);
                String relation = result < 0 ? "comes before" : result > 0 ? "comes after" : "equals";
                System.out.printf("  %s %s %s%n", words[i], relation, words[j]);
            }
        }
        
        // compareToIgnoreCase
        System.out.println("\ncompareToIgnoreCase examples:");
        String str1 = "apple";
        String str2 = "APPLE";
        int result = str1.compareToIgnoreCase(str2);
        System.out.printf("  %s vs %s: %d (equal)%n", str1, str2, result);
        
        // Sorting with compareTo
        String[] unsorted = {"Banana", "Apple", "Cherry", "Date"};
        String[] sorted = unsorted.clone();
        java.util.Arrays.sort(sorted);
        
        System.out.println("\nSorting with compareTo:");
        System.out.println("  Unsorted: " + java.util.Arrays.toString(unsorted));
        System.out.println("  Sorted: " + java.util.Arrays.toString(sorted));
        
        // Natural ordering
        System.out.println("\nNatural ordering:");
        java.util.List<String> list = java.util.Arrays.asList(words);
        java.util.Collections.sort(list);
        System.out.println("  Sorted: " + list);
        
        // Custom comparator
        System.out.println("\nCustom comparator:");
        java.util.List<String> customList = java.util.Arrays.asList(words);
        customList.sort((a, b) -> Integer.compare(a.length(), b.length()));
        System.out.println("  Sorted by length: " + customList);
        
        // Reverse order
        System.out.println("\nReverse order:");
        java.util.List<String> reverseList = java.util.Arrays.asList(words);
        reverseList.sort(java.util.Collections.reverseOrder());
        System.out.println("  Reverse sorted: " + reverseList);
        
        System.out.println();
    }
    
    /**
     * Demonstrates case-insensitive comparison
     */
    private static void demonstrateCaseInsensitiveComparison() {
        System.out.println("3. Case-Insensitive Comparison:");
        
        String[] testStrings = {"java", "JAVA", "JaVa", "Java"};
        String target = "java";
        
        System.out.println("Target: " + target);
        System.out.println("Test strings: " + java.util.Arrays.toString(testStrings));
        
        // equalsIgnoreCase
        System.out.println("\nequalsIgnoreCase:");
        for (String test : testStrings) {
            boolean matches = test.equalsIgnoreCase(target);
            System.out.println("  " + test + " equalsIgnoreCase " + target + ": " + matches);
        }
        
        // compareToIgnoreCase
        System.out.println("\ncompareToIgnoreCase:");
        for (String test : testStrings) {
            int result = test.compareToIgnoreCase(target);
            System.out.println("  " + test + " compareToIgnoreCase " + target + ": " + result);
        }
        
        // Region comparison with case insensitivity
        String text = "Hello World";
        String region = "hello";
        System.out.println("\nRegion comparison (case-insensitive):");
        boolean regionMatches = text.regionMatches(true, 0, 5, region);
        System.out.println("  'hello' matches 'Hello' (case-insensitive): " + regionMatches);
        
        // Custom case-insensitive comparison
        System.out.println("\nCustom case-insensitive comparison:");
        for (String test : testStrings) {
            boolean customMatches = caseInsensitiveEquals(test, target);
            System.out.println("  " + test + " custom equals " + target + ": " + customMatches);
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates region comparison
     */
    private static void demonstrateRegionComparison() {
        System.out.println("4. Region Comparison:");
        
        String text = "Hello World Programming";
        System.out.println("Text: " + text);
        
        // Basic region comparison
        boolean region1 = text.regionMatches(0, 5, "World");
        boolean region2 = text.regionMatches(6, 11, "Program");
        System.out.println("Region 'World' matches: " + region1);
        System.out.println("Region 'Program' matches: " + region2);
        
        // regionEquals
        String otherText = "Hello World Universe";
        boolean regionEquals1 = text.regionEquals(0, 11, otherText, 0, 11);
        System.out.println("\nRegion equality:");
        System.out.println("  'Hello World' equals 'Hello World': " + regionEquals1);
        
        // Case-sensitive vs case-insensitive
        boolean regionCaseSensitive = text.regionMatches(false, 0, 5, "world");
        boolean regionCaseInsensitive = text.regionMatches(true, 0, 5, "world");
        System.out.println("  'world' case-sensitive: " + regionCaseSensitive);
        System.out.println("  'world' case-insensitive: " + regionCaseInsensitive);
        
        // Overlapping regions
        boolean overlapping1 = text.regionMatches(0, 10, "World Prog");
        boolean overlapping2 = text.regionMatches(6, 16, "World Prog");
        System.out.println("\nOverlapping regions:");
        System.out.println("  Region 0-10: " + overlapping1);
        System.out.println("  Region 6-16: " + overlapping2);
        
        // Region bounds checking
        try {
            text.substring(0, 20); // Valid
            System.out.println("  Substring 0-20: valid");
            
            text.substring(0, 30); // Invalid
            System.out.println("  Substring 0-30: valid");
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("  Substring 0-30: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates locale-aware comparison
     */
    private static void demonstrateLocaleAwareComparison() {
        System.out.println("5. Locale-Aware Comparison:");
        
        // Different locales
        java.util.Locale[] locales = {
            java.util.Locale.US,
            java.util.Locale.UK,
            java.util.Locale.FRANCE,
            java.util.Locale.GERMANY
        };
        
        String[] words = {"café", "cafe", "naïve", "naive"};
        
        System.out.println("Words to compare: " + java.util.Arrays.toString(words));
        
        for (java.util.Locale locale : locales) {
            System.out.println("\nLocale: " + locale);
            
            java.text.Collator collator = java.text.Collator.getInstance(locale);
            
            for (int i = 0; i < words.length; i++) {
                for (int j = i + 1; j < words.length; j++) {
                    int result = collator.compare(words[i], words[j]);
                    String relation = result < 0 ? "<" : result > 0 ? ">" : "=";
                    System.out.printf("  %s %s %s%n", words[i], relation, words[j]);
                }
            }
        }
        
        // Strength comparison
        System.out.println("\nCollator strength comparison:");
        java.text.Collator strongCollator = java.text.Collator.getInstance(java.util.Locale.US);
        java.text.Collator weakCollator = java.text.Collator.getInstance(java.util.Locale.US);
        weakCollator.setStrength(java.text.Collator.PRIMARY);
        
        String str1 = "café";
        String str2 = "cafe";
        
        int strongResult = strongCollator.compare(str1, str2);
        int weakResult = weakCollator.compare(str1, str2);
        
        System.out.printf("  Strong comparison: café %s cafe: %d%n", 
            strongResult < 0 ? "<" : strongResult > 0 ? ">" : "=");
        System.out.printf("  Weak comparison: café %s cafe: %d%n", 
            weakResult < 0 ? "<" : weakResult > 0 ? ">" : "=");
        
        // Decomposition
        System.out.println("\nDecomposition:");
        java.text.BreakIterator iterator = java.text.BreakIterator.getCharacterInstance();
        iterator.setText("café");
        
        System.out.println("  Character boundaries:");
        int start = iterator.first();
        while (start != java.text.BreakIterator.DONE) {
            int end = iterator.next();
            System.out.printf("    [%d, %d): '%s'%n", start, end, text.substring(start, end));
            start = end;
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates performance comparison
     */
    private static void demonstratePerformanceComparison() {
        System.out.println("6. Performance Comparison:");
        
        String str1 = "Hello World";
        String str2 = "Hello World";
        int iterations = 1000000;
        
        // equals() performance
        long startTime = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            str1.equals(str2);
        }
        long equalsTime = System.nanoTime() - startTime;
        
        // == performance
        startTime = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            str1 == str2;
        }
        long equalsOpTime = System.nanoTime() - startTime;
        
        // compareTo() performance
        startTime = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            str1.compareTo(str2);
        }
        long compareToTime = System.nanoTime() - startTime;
        
        // equalsIgnoreCase() performance
        startTime = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            str1.equalsIgnoreCase(str2);
        }
        long equalsIgnoreCaseTime = System.nanoTime() - startTime;
        
        // hashCode() performance
        startTime = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            str1.hashCode();
            str2.hashCode();
        }
        long hashCodeTime = System.nanoTime() - startTime;
        
        // compareToIgnoreCase() performance
        startTime = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            str1.compareToIgnoreCase(str2);
        }
        long compareToIgnoreCaseTime = System.nanoTime() - startTime;
        
        System.out.println("Performance comparison (" + iterations + " iterations):");
        System.out.println("  equals(): " + equalsTime + " ns");
        System.out.println("  ==: " + equalsOpTime + " ns");
        System.out.println("  compareTo(): " + compareToTime + " ns");
        System.out.println("  equalsIgnoreCase(): " + equalsIgnoreCaseTime + " ns");
        System.out.println("  hashCode(): " + hashCodeTime + " ns");
        System.out.println("  compareToIgnoreCase(): " + compareToIgnoreCaseTime + " ns");
        
        System.out.println("\nRelative performance (equals = 1.0x):");
        System.out.println("  ==: " + String.format("%.1fx", (double) equalsOpTime / equalsTime));
        System.out.println("  compareTo: " + String.format("%.1fx", (double) compareToTime / equalsTime));
        System.out.println("  equalsIgnoreCase: " + String.format("%.1fx", (double) equalsIgnoreCaseTime / equalsTime));
        System.out.println("  compareToIgnoreCase: " + String.format("%.1fx", (double) compareToIgnoreCaseTime / equalsTime));
        
        // String interning effect
        String interned1 = str1.intern();
        String interned2 = str2.intern();
        
        startTime = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            interned1 == interned2;
        }
        long internedTime = System.nanoTime() - startTime;
        
        System.out.println("\nInterned string comparison:");
        System.out.println("  interned == interned: " + internedTime + " ns");
        
        System.out.println();
    }
    
    /**
     * Demonstrates custom comparison logic
     */
    private static void demonstrateCustomComparison() {
        System.out.println("7. Custom Comparison Logic:");
        
        // Fuzzy string matching
        String[] dictionary = {"apple", "application", "apply", "ape", "appeal"};
        String target = "appel";
        
        System.out.println("Fuzzy matching:");
        System.out.println("Target: " + target);
        System.out.println("Dictionary: " + java.util.Arrays.toString(dictionary));
        
        String bestMatch = null;
        int bestScore = -1;
        
        for (String word : dictionary) {
            int score = calculateLevenshteinDistance(target, word);
            System.out.printf("  %s: distance %d%n", word, score);
            
            if (bestScore == -1 || score < bestScore) {
                bestScore = score;
                bestMatch = word;
            }
        }
        
        System.out.println("Best match: " + bestMatch + " (distance: " + bestScore + ")");
        
        // Partial matching
        String[] patterns = {"Java", "Programming", "Language"};
        String text = "Java Programming Language Tutorial";
        
        System.out.println("\nPartial matching:");
        for (String pattern : patterns) {
            if (text.contains(pattern)) {
                int index = text.indexOf(pattern);
                System.out.printf("  Found '%s' at index %d%n", pattern, index);
            }
        }
        
        // Similarity scoring
        String[] candidates = {"Java Programming", "Java Language", "Programming Language"};
        String reference = "Java Programming Language";
        
        System.out.println("\nSimilarity scoring:");
        for (String candidate : candidates) {
            double similarity = calculateSimilarity(reference, candidate);
            System.out.printf("  %s: %.2f%% similar%n", candidate, similarity * 100);
        }
        
        // Custom comparison with multiple criteria
        String[] products = {"Java Book", "Java Tutorial", "Java Guide"};
        
        System.out.println("\nMulti-criteria comparison:");
        for (String product : products) {
            int score = 0;
            if (product.contains("Book")) score += 3;
            if (product.contains("Tutorial")) score += 2;
            if (product.contains("Guide")) score += 1;
            if (product.startsWith("Java")) score += 2;
            
            System.out.printf("  %s: score %d%n", product, score);
        }
        
        // Anagram checking
        String word1 = "listen";
        String word2 = "silent";
        
        System.out.println("\nAnagram checking:");
        boolean areAnagrams = areAnagrams(word1, word2);
        System.out.println("  " + word1 + " and " + word2 + " are anagrams: " + areAnagrams);
        
        // Palindrome with variations
        String[] testStrings = {"Racecar", "A man, a plan, a canal: Panama", "hello"};
        
        System.out.println("\nPalindrome variations:");
        for (String test : testStrings) {
            String normalized = test.replaceAll("[^a-zA-Z]", "").toLowerCase();
            boolean isPalindrome = isPalindrome(normalized);
            boolean isPalindromeIgnoreCase = isPalindromeIgnoreCase(test);
            
            System.out.printf("  %s: palindrome=%s, ignore-case=%s%n", 
                test, isPalindrome, isPalindromeIgnoreCase);
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates Unicode considerations
     */
    private static void demonstrateUnicodeConsiderations() {
        System.out.println("8. Unicode Considerations:");
        
        // Unicode normalization
        String composed = "é"; // Can be composed or single code point
        String decomposed = "\u0065\u0301"; // 'e' + combining acute accent
        
        System.out.println("Unicode normalization:");
        System.out.println("  Composed: " + composed);
        System.out.println("  Decomposed: " + decomposed);
        System.out.println("  Equal: " + composed.equals(decomposed));
        System.out.println("  Normalized equal: " + composed.normalize().equals(decomposed.normalize()));
        
        // Different Unicode representations
        String[] representations = {
            "café", // 'café' with é
            "cafe\u0301", // 'café' with combining accent
            "CAFÉ", // 'CAFÉ' with É
            "café".toUpperCase(), // 'CAFÉ'
            "café".toLowerCase()  // 'café' with é
        };
        
        System.out.println("\nDifferent Unicode representations:");
        for (String repr : representations) {
            System.out.println("  " + repr + " (length: " + repr.length() + ")");
        }
        
        // Normalization forms
        System.out.println("\nNormalization forms:");
        String text = "café";
        System.out.println("  Original: " + text);
        System.out.println("  NFC: " + text.normalize(java.text.Normalizer.Form.NFC));
        System.out.println("  NFD: " + text.normalize(java.text.Normalizer.Form.NFD));
        System.out.println("  NFKC: " + text.normalize(java.text.Normalizer.Form.NFKC));
        System.out.println("  NFKD: " + text.normalize(java.text.Normalizer.Form.NFKD));
        
        // Supplementary characters
        String emoji = "👍🚀"; // Two emoji characters
        System.out.println("\nSupplementary characters:");
        System.out.println("  String: " + emoji);
        System.out.println("  Length: " + emoji.length());
        System.out.println("  Code points: " + emoji.codePointCount(0, emoji.length()));
        
        // Code point access
        System.out.println("\nCode point access:");
        for (int i = 0; i < emoji.codePointCount(0, emoji.length()); i++) {
            int codePoint = emoji.codePointAt(i);
            System.out.printf("  [%d]: U+%04X%n", i, codePoint);
        }
        
        // Character properties
        char testChar = 'ñ';
        System.out.println("\nCharacter properties:");
        System.out.println("  Character: " + testChar);
        System.out.println("  Unicode: U+%04X%n", (int) testChar);
        System.out.println("  Name: " + Character.getName(testChar));
        System.out.println("  isLetter: " + Character.isLetter(testChar));
        System.out.println("  isDigit: " + Character.isDigit(testChar));
        System.out.println("  isWhitespace: " + Character.isWhitespace(testChar));
        System.out.println("  isISOControl: " + Character.isISOControl(testChar));
        System.out.println("  isMirrored: " + Character.isMirrored(testChar));
        
        // Text direction
        String arabic = "مرحبا"; // Arabic "Hello"
        String hebrew = "שלום"; // Hebrew "Hello"
        
        System.out.println("\nText direction:");
        System.out.println("  Arabic: " + arabic);
        System.out.println("  Hebrew: " + hebrew);
        System.out.println("  Arabic is RTL: " + Character.getDirectionality(arabic.charAt(0)));
        System.out.println("  Hebrew is RTL: " + Character.getDirectionality(hebrew.charAt(0)));
        
        // Locale-sensitive comparison
        java.util.Locale turkishLocale = new java.util.Locale("tr", "TR");
        java.text.Collator turkishCollator = java.text.Collator.getInstance(turkishLocale);
        
        String dottedI = "ı"; // Turkish dotted i
        String dotlessI = "i"; // Turkish dotless i
        
        int turkishResult = turkishCollator.compare(dottedI, dotlessI);
        System.out.println("\nLocale-sensitive comparison (Turkish):");
        System.out.println("  ı vs i: " + turkishResult);
        System.out.println("  Turkish treats them as different");
        
        System.out.println();
    }
    
    // Helper methods
    
    /**
     * Custom case-insensitive equals
     */
    private static boolean caseInsensitiveEquals(String str1, String str2) {
        if (str1 == null || str2 == null) {
            return str1 == str2;
        }
        
        return str1.length() == str2.length() &&
               str1.equalsIgnoreCase(str2);
    }
    
    /**
     * Calculate Levenshtein distance between two strings
     */
    private static int calculateLevenshteinDistance(String str1, String str2) {
        if (str1 == null || str2 == null) {
            return str1 == null ? str2.length() : str1.length();
        }
        
        int m = str1.length();
        int n = str2.length();
        int[][] dp = new int[m + 1][n + 1];
        
        // Initialize DP table
        for (int i = 0; i <= m; i++) {
            dp[i][0] = i;
        }
        for (int j = 0; j <= n; j++) {
            dp[0][j] = j;
        }
        
        // Fill DP table
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (str1.charAt(i - 1) == str2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1];
                } else {
                    int cost1 = dp[i - 1][j] + 1;
                    int cost2 = dp[i][j - 1] + 1;
                    int cost3 = dp[i - 1][j - 1] + 1;
                    dp[i][j] = Math.min(Math.min(cost1, cost2), cost3);
                }
            }
        }
        
        return dp[m][n];
    }
    
    /**
     * Calculate similarity between two strings (0.0 to 1.0)
     */
    private static double calculateSimilarity(String str1, String str2) {
        if (str1 == null || str2 == null) {
            return str1 == str2 ? 1.0 : 0.0;
        }
        
        int maxLength = Math.max(str1.length(), str2.length());
        if (maxLength == 0) {
            return 1.0;
        }
        
        int matches = 0;
        for (int i = 0; i < maxLength; i++) {
            if (i < str1.length() && i < str2.length() && str1.charAt(i) == str2.charAt(i)) {
                matches++;
            }
        }
        
        return (double) matches / maxLength;
    }
    
    /**
     * Check if two strings are anagrams
     */
    private static boolean areAnagrams(String str1, String str2) {
        if (str1 == null || str2 == null) {
            return str1 == str2;
        }
        
        char[] chars1 = str1.replaceAll("[^a-zA-Z]", "").toLowerCase().toCharArray();
        char[] chars2 = str2.replaceAll("[^a-zA-Z]", "").toLowerCase().toCharArray();
        
        java.util.Arrays.sort(chars1);
        java.util.Arrays.sort(chars2);
        
        return java.util.Arrays.equals(chars1, chars2);
    }
    
    /**
     * Check if string is palindrome
     */
    private static boolean isPalindrome(String str) {
        if (str == null) {
            return false;
        }
        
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
     * Check if string is palindrome (case-insensitive)
     */
    private static boolean isPalindromeIgnoreCase(String str) {
        if (str == null) {
            return false;
        }
        
        String normalized = str.replaceAll("[^a-zA-Z]", "").toLowerCase();
        return isPalindrome(normalized);
    }
    
    /**
     * Safe string comparison
     */
    private static boolean safeEquals(String str1, String str2) {
        if (str1 == str2) {
            return true;
        }
        if (str1 == null || str2 == null) {
            return false;
        }
        
        return str1.equals(str2);
    }
    
    /**
     * Compare strings with null safety
     */
    private static int safeCompareTo(String str1, String str2) {
        if (str1 == str2) {
            return 0;
        }
        if (str1 == null) {
            return str2 == null ? 0 : -1;
        }
        if (str2 == null) {
            return 1;
        }
        
        return str1.compareTo(str2);
    }
    
    /**
     * Compare strings with locale awareness
     */
    private static boolean localeAwareEquals(String str1, String str2, java.util.Locale locale) {
        if (str1 == null || str2 == null) {
            return str1 == str2;
        }
        
        java.text.Collator collator = java.text.Collator.getInstance(locale);
        return collator.compare(str1, str2) == 0;
    }
    
    /**
     * Check if string contains another string (case-insensitive)
     */
    private static boolean containsIgnoreCase(String text, String search) {
        if (text == null || search == null) {
            return false;
        }
        
        return text.toLowerCase().contains(search.toLowerCase());
    }
    
    /**
     * Find common prefix between two strings
     */
    private static String findCommonPrefix(String str1, String str2) {
        if (str1 == null || str2 == null) {
            return "";
        }
        
        int minLength = Math.min(str1.length(), str2.length());
        int i = 0;
        
        while (i < minLength && str1.charAt(i) == str2.charAt(i)) {
            i++;
        }
        
        return str1.substring(0, i);
    }
    
    /**
     * Check if string starts with prefix (case-insensitive)
     */
    private static boolean startsWithIgnoreCase(String str, String prefix) {
        if (str == null || prefix == null) {
            return false;
        }
        
        return str.toLowerCase().startsWith(prefix.toLowerCase());
    }
    
    /**
     * Check if string ends with suffix (case-insensitive)
     */
    private static boolean endsWithIgnoreCase(String str, String suffix) {
        if (str == null || suffix == null) {
            return false;
        }
        
        return str.toLowerCase().endsWith(suffix.toLowerCase());
    }
    
    /**
     * Format comparison result
     */
    private static String formatComparisonResult(String str1, String str2, int result) {
        String relation = result < 0 ? "<" : result > 0 ? ">" : "=";
        return String.format("%s %s %s", str1, relation, str2);
    }
}
