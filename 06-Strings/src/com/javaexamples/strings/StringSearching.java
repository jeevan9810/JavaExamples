package com.javaexamples.strings;

/**
 * StringSearching - Demonstrates string searching techniques in Java
 * 
 * This program shows:
 * - Basic character and substring searching
 * - Index-based search methods
 * - Regular expression searching
 * - Pattern matching and extraction
 * - Counting occurrences
 * - Finding all matches
 * - Search and replace operations
 * - Performance comparison of search methods
 * - Advanced search patterns
 * 
 * @author Java Examples
 * @version 1.0
 * @since 1.0
 */
public class StringSearching {
    
    /**
     * Main method to demonstrate string searching
     * 
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        System.out.println("=== String Searching Demonstration ===\n");
        
        // Demonstrate basic searching
        demonstrateBasicSearching();
        
        // Show index-based searching
        demonstrateIndexSearching();
        
        // Demonstrate regular expression searching
        demonstrateRegularExpressionSearching();
        
        // Show pattern matching
        demonstratePatternMatching();
        
        // Demonstrate counting occurrences
        demonstrateCountingOccurrences();
        
        // Show finding all matches
        demonstrateFindingAllMatches();
        
        // Demonstrate search and replace
        demonstrateSearchAndReplace();
        
        // Performance comparison
        demonstratePerformanceComparison();
        
        // Advanced search patterns
        demonstrateAdvancedSearchPatterns();
    }
    
    /**
     * Demonstrates basic string searching
     */
    private static void demonstrateBasicSearching() {
        System.out.println("1. Basic String Searching:");
        
        String text = "Java Programming Language Tutorial";
        System.out.println("Search text: " + text);
        
        // Character search
        char targetChar = 'a';
        int charIndex = text.indexOf(targetChar);
        System.out.println("\nCharacter search:");
        System.out.println("  Searching for '" + targetChar + "': " + charIndex);
        System.out.println("  Found at index: " + (charIndex != -1 ? charIndex : -1));
        
        // Last occurrence of character
        int lastCharIndex = text.lastIndexOf(targetChar);
        System.out.println("  Last occurrence: " + lastCharIndex);
        
        // Substring search
        String targetStr = "Java";
        int strIndex = text.indexOf(targetStr);
        System.out.println("\nSubstring search:");
        System.out.println("  Searching for '" + targetStr + "': " + strIndex);
        System.out.println("  Found at index: " + (strIndex != -1 ? strIndex : -1));
        
        // Last occurrence of substring
        int lastStrIndex = text.lastIndexOf(targetStr);
        System.out.println("  Last occurrence: " + lastStrIndex);
        
        // Case-insensitive search
        int caseInsensitiveIndex = text.toLowerCase().indexOf(targetStr.toLowerCase());
        System.out.println("  Case-insensitive: " + caseInsensitiveIndex);
        
        // Multiple character search
        String vowels = "aeiouAEIOU";
        int firstVowel = -1;
        for (int i = 0; i < text.length(); i++) {
            if (vowels.indexOf(text.charAt(i)) != -1) {
                firstVowel = i;
                break;
            }
        }
        System.out.println("  First vowel at index: " + firstVowel);
        
        System.out.println();
    }
    
    /**
     * Demonstrates index-based searching methods
     */
    private static void demonstrateIndexSearching() {
        System.out.println("2. Index-Based Searching Methods:");
        
        String text = "Hello World Hello Java";
        System.out.println("Search text: " + text);
        
        // Different search scenarios
        String[] searchTerms = {"Hello", "World", "Java", "Python", "C++"};
        
        System.out.println("\nMultiple search terms:");
        for (String term : searchTerms) {
            int index = text.indexOf(term);
            System.out.println("  '" + term + "': " + (index != -1 ? "found at " + index : "not found"));
        }
        
        // Search with starting position
        String target = "Hello";
        int fromIndex = 6; // Start searching from position 6
        int foundIndex = text.indexOf(target, fromIndex);
        System.out.println("\nSearch from index " + fromIndex + ":");
        System.out.println("  '" + target + "': " + (foundIndex != -1 ? "found at " + foundIndex : "not found"));
        
        // Last occurrence with starting position
        int lastIndex = text.lastIndexOf(target, fromIndex);
        System.out.println("  Last occurrence from index " + fromIndex + ": " + lastIndex);
        
        // Contains method
        boolean contains = text.contains(target);
        System.out.println("\nContains method:");
        System.out.println("  Contains '" + target + "': " + contains);
        
        // Contains with ignore case
        boolean containsIgnoreCase = text.toLowerCase().contains(target.toLowerCase());
        System.out.println("  Contains (ignore case): " + containsIgnoreCase);
        
        // StartsWith and EndsWith
        String prefix = "Hello";
        String suffix = "Java";
        boolean startsWith = text.startsWith(prefix);
        boolean endsWith = text.endsWith(suffix);
        System.out.println("\nPrefix/Suffix:");
        System.out.println("  Starts with '" + prefix + "': " + startsWith);
        System.out.println("  Ends with '" + suffix + "': " + endsWith);
        
        // Multiple prefix/suffix checks
        String[] prefixes = {"Hello", "Java", "Python"};
        int matchingPrefix = -1;
        for (int i = 0; i < prefixes.length; i++) {
            if (text.startsWith(prefixes[i])) {
                matchingPrefix = i;
                break;
            }
        }
        System.out.println("  Matching prefix index: " + matchingPrefix);
        
        System.out.println();
    }
    
    /**
     * Demonstrates regular expression searching
     */
    private static void demonstrateRegularExpressionSearching() {
        System.out.println("3. Regular Expression Searching:");
        
        String text = "Contact us at support@example.com or sales@test.org for help";
        System.out.println("Search text: " + text);
        
        // Email pattern matching
        String emailPattern = "[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}";
        boolean emailMatch = text.matches(".*" + emailPattern + ".*");
        System.out.println("Email pattern match: " + emailMatch);
        
        // Extract all emails using regex
        java.util.regex.Pattern pattern = java.util.regex.Pattern.compile(emailPattern);
        java.util.regex.Matcher matcher = pattern.matcher(text);
        
        System.out.println("\nExtracted emails:");
        while (matcher.find()) {
            System.out.println("  " + matcher.group());
        }
        
        // Phone number pattern
        String phoneText = "Call us at 123-456-7890 or 555-123-4567";
        String phonePattern = "\\d{3}-\\d{3}-\\d{4}";
        java.util.regex.Matcher phoneMatcher = java.util.regex.Pattern.compile(phonePattern).matcher(phoneText);
        
        System.out.println("\nPhone numbers:");
        while (phoneMatcher.find()) {
            System.out.println("  " + phoneMatcher.group());
        }
        
        // Word boundary matching
        String wordText = "Java is a programming language";
        java.util.regex.Matcher wordMatcher = java.util.regex.Pattern.compile("\\bJava\\b").matcher(wordText);
        boolean exactWordMatch = wordMatcher.find();
        System.out.println("\nExact word match 'Java': " + exactWordMatch);
        
        // Number extraction
        String numberText = "Order #12345 for $67.89 items";
        java.util.regex.Matcher numberMatcher = java.util.regex.Pattern.compile("\\d+(?:\\.\\d+)?").matcher(numberText);
        
        System.out.println("\nExtracted numbers:");
        while (numberMatcher.find()) {
            System.out.println("  " + numberMatcher.group());
        }
        
        // Replace with regex
        String replaced = text.replaceAll(emailPattern, "[REDACTED]");
        System.out.println("\nRedacted emails: " + replaced);
        
        // Split with regex
        String[] parts = text.split("\\s+at\\s+");
        System.out.println("Split by 'at': " + java.util.Arrays.toString(parts));
        
        System.out.println();
    }
    
    /**
     * Demonstrates pattern matching
     */
    private static void demonstratePatternMatching() {
        System.out.println("4. Pattern Matching:");
        
        String text = "The quick brown fox jumps over the lazy dog";
        System.out.println("Text: " + text);
        
        // Find all words
        java.util.regex.Pattern wordPattern = java.util.regex.Pattern.compile("\\b\\w+\\b");
        java.util.regex.Matcher wordMatcher = wordPattern.matcher(text);
        
        System.out.println("\nAll words:");
        java.util.List<String> words = new java.util.ArrayList<>();
        while (wordMatcher.find()) {
            words.add(wordMatcher.group());
        }
        System.out.println("  " + words);
        
        // Find words with specific length
        System.out.println("\nWords with 3 letters:");
        for (String word : words) {
            if (word.length() == 3) {
                System.out.println("  " + word);
            }
        }
        
        // Find words starting with specific letter
        System.out.println("\nWords starting with 'j':");
        for (String word : words) {
            if (word.toLowerCase().startsWith("j")) {
                System.out.println("  " + word);
            }
        }
        
        // Complex pattern: words with vowels
        String vowelPattern = ".*[aeiou].*";
        System.out.println("\nWords containing vowels:");
        for (String word : words) {
            if (word.toLowerCase().matches(vowelPattern)) {
                System.out.println("  " + word);
            }
        }
        
        // Group matching
        String dateText = "Today is 2023-12-25 and tomorrow is 2023-12-26";
        java.util.regex.Pattern datePattern = java.util.regex.Pattern.compile("(\\d{4})-(\\d{2})-(\\d{2})");
        java.util.regex.Matcher dateMatcher = datePattern.matcher(dateText);
        
        System.out.println("\nDate extraction:");
        while (dateMatcher.find()) {
            System.out.println("  Date: " + dateMatcher.group());
            System.out.println("    Year: " + dateMatcher.group(1));
            System.out.println("    Month: " + dateMatcher.group(2));
            System.out.println("    Day: " + dateMatcher.group(3));
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates counting occurrences
     */
    private static void demonstrateCountingOccurrences() {
        System.out.println("5. Counting Occurrences:");
        
        String text = "Java is powerful. Java is versatile. Java is popular.";
        System.out.println("Text: " + text);
        
        // Count specific character
        char targetChar = 'a';
        int charCount = 0;
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == targetChar) {
                charCount++;
            }
        }
        System.out.println("Character '" + targetChar + "' count: " + charCount);
        
        // Count substring occurrences
        String targetStr = "Java";
        int strCount = 0;
        int index = text.indexOf(targetStr);
        while (index != -1) {
            strCount++;
            index = text.indexOf(targetStr, index + 1);
        }
        System.out.println("Substring '" + targetStr + "' count: " + strCount);
        
        // Count using split
        String[] parts = text.split(targetStr);
        int splitCount = parts.length - 1;
        System.out.println("Count using split: " + splitCount);
        
        // Count using regex
        java.util.regex.Pattern pattern = java.util.regex.Pattern.compile(targetStr);
        java.util.regex.Matcher matcher = pattern.matcher(text);
        int regexCount = 0;
        while (matcher.find()) {
            regexCount++;
        }
        System.out.println("Count using regex: " + regexCount);
        
        // Count multiple characters
        String vowels = "aeiouAEIOU";
        int[] vowelCounts = new int[vowels.length()];
        for (int i = 0; i < text.length(); i++) {
            int vowelIndex = vowels.indexOf(text.charAt(i));
            if (vowelIndex != -1) {
                vowelCounts[vowelIndex]++;
            }
        }
        
        System.out.println("\nVowel counts:");
        for (int i = 0; i < vowels.length(); i++) {
            System.out.println("  " + vowels.charAt(i) + ": " + vowelCounts[i]);
        }
        
        // Count words
        String[] words = text.split("\\s+");
        System.out.println("\nWord count: " + words.length);
        
        // Count lines
        String multiLineText = "Line 1\nLine 2\nLine 3";
        String[] lines = multiLineText.split("\n");
        System.out.println("Line count: " + lines.length);
        
        System.out.println();
    }
    
    /**
     * Demonstrates finding all matches
     */
    private static void demonstrateFindingAllMatches() {
        System.out.println("6. Finding All Matches:");
        
        String text = "Java Python Java C++ Java JavaScript";
        System.out.println("Text: " + text);
        
        // Find all occurrences of substring
        String target = "Java";
        java.util.List<Integer> indices = new java.util.ArrayList<>();
        int index = text.indexOf(target);
        
        while (index != -1) {
            indices.add(index);
            index = text.indexOf(target, index + 1);
        }
        
        System.out.println("All indices of '" + target + "': " + indices);
        
        // Find all matches using regex
        java.util.regex.Pattern pattern = java.util.regex.Pattern.compile("\\b\\w+\\b");
        java.util.regex.Matcher matcher = pattern.matcher(text);
        
        System.out.println("\nAll word matches:");
        java.util.List<String> matches = new java.util.ArrayList<>();
        while (matcher.find()) {
            matches.add(matcher.group());
        }
        System.out.println("  " + matches);
        
        // Find all words with specific property
        System.out.println("\nWords with 4+ letters:");
        for (String word : matches) {
            if (word.length() >= 4) {
                System.out.println("  " + word + " (length: " + word.length() + ")");
            }
        }
        
        // Find all unique words
        java.util.Set<String> uniqueWords = new java.util.LinkedHashSet<>(matches);
        System.out.println("\nUnique words:");
        for (String word : uniqueWords) {
            System.out.println("  " + word);
        }
        
        // Find all matches with positions
        matcher.reset();
        System.out.println("\nMatches with positions:");
        while (matcher.find()) {
            System.out.println("  " + matcher.group() + " at " + matcher.start() + "-" + matcher.end());
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates search and replace operations
     */
    private static void demonstrateSearchAndReplace() {
        System.out.println("7. Search and Replace Operations:");
        
        String text = "Hello World, Hello Java, Hello Programming";
        System.out.println("Original: " + text);
        
        // Replace first occurrence
        String replaced1 = text.replaceFirst("Hello", "Hi");
        System.out.println("Replace first 'Hello': " + replaced1);
        
        // Replace all occurrences
        String replaced2 = text.replaceAll("Hello", "Hi");
        System.out.println("Replace all 'Hello': " + replaced2);
        
        // Replace with character
        String replaced3 = text.replace('o', '0');
        System.out.println("Replace 'o' with '0': " + replaced3);
        
        // Replace multiple different strings
        String replaced4 = text.replaceAll("Hello|Java", "Awesome");
        System.out.println("Replace 'Hello' or 'Java': " + replaced4);
        
        // Replace with regex pattern
        String replaced5 = text.replaceAll("\\b\\w{4,}\\b", "****");
        System.out.println("Replace 4+ letter words: " + replaced5);
        
        // Remove all digits
        String replaced6 = text.replaceAll("\\d+", "");
        System.out.println("Remove all digits: " + replaced6);
        
        // Remove all non-alphabetic
        String replaced7 = text.replaceAll("[^a-zA-Z\\s]", "");
        System.out.println("Keep only letters and spaces: " + replaced7);
        
        // Replace with callback simulation
        String replaced8 = replaceWithCallback(text, "Hello", (match -> {
            return match.toUpperCase();
        }));
        System.out.println("Replace with callback: " + replaced8);
        
        // Chain multiple replacements
        String result = text
            .replace("World", "Universe")
            .replace("Programming", "Coding")
            .replace("Java", "Python");
        System.out.println("Chain replacements: " + result);
        
        System.out.println();
    }
    
    /**
     * Demonstrates performance comparison
     */
    private static void demonstratePerformanceComparison() {
        System.out.println("8. Performance Comparison:");
        
        String text = "The quick brown fox jumps over the lazy dog";
        String target = "fox";
        int iterations = 10000;
        
        // indexOf performance
        long startTime = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            text.indexOf(target);
        }
        long indexOfTime = System.nanoTime() - startTime;
        
        // contains performance
        startTime = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            text.contains(target);
        }
        long containsTime = System.nanoTime() - startTime;
        
        // matches performance
        startTime = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            text.matches(".*" + target + ".*");
        }
        long matchesTime = System.nanoTime() - startTime;
        
        // regex performance
        java.util.regex.Pattern pattern = java.util.regex.Pattern.compile(target);
        startTime = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            pattern.matcher(text).find();
        }
        long regexTime = System.nanoTime() - startTime;
        
        // Custom search
        startTime = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            customSearch(text, target);
        }
        long customTime = System.nanoTime() - startTime;
        
        System.out.println("Performance comparison (" + iterations + " iterations):");
        System.out.println("  indexOf: " + indexOfTime + " ns");
        System.out.println("  contains: " + containsTime + " ns");
        System.out.println("  matches: " + matchesTime + " ns");
        System.out.println("  regex: " + regexTime + " ns");
        System.out.println("  custom: " + customTime + " ns");
        
        System.out.println("\nRelative performance (indexOf = 1.0x):");
        System.out.println("  contains: " + String.format("%.1fx", (double) containsTime / indexOfTime));
        System.out.println("  matches: " + String.format("%.1fx", (double) matchesTime / indexOfTime));
        System.out.println("  regex: " + String.format("%.1fx", (double) regexTime / indexOfTime));
        System.out.println("  custom: " + String.format("%.1fx", (double) customTime / indexOfTime));
        
        System.out.println();
    }
    
    /**
     * Demonstrates advanced search patterns
     */
    private static void demonstrateAdvancedSearchPatterns() {
        System.out.println("9. Advanced Search Patterns:");
        
        // Fuzzy search
        String text = "Jvaa Progrmming Lnguage";
        String target = "Java Programming Language";
        System.out.println("Fuzzy search:");
        System.out.println("  Text: " + text);
        System.out.println("  Target: " + target);
        System.out.println("  Similarity: " + calculateSimilarity(text, target));
        
        // Wildcard search
        String pattern = "J*va";
        System.out.println("\nWildcard search '" + pattern + "':");
        String[] words = {"Java", "JavaScript", "Javadoc", "JVM"};
        for (String word : words) {
            if (matchesWildcard(word, pattern)) {
                System.out.println("  " + word);
            }
        }
        
        // Search in multiple strings
        String[] texts = {
            "Java is awesome",
            "Python is powerful",
            "JavaScript is versatile"
        };
        String searchTerm = "is";
        
        System.out.println("\nSearch in multiple texts:");
        for (int i = 0; i < texts.length; i++) {
            int index = texts[i].indexOf(searchTerm);
            if (index != -1) {
                System.out.println("  Text " + (i + 1) + ": found at " + index);
            }
        }
        
        // Search with context
        String contextText = "Java Programming Language Tutorial";
        String contextTarget = "Programming";
        System.out.println("\nSearch with context:");
        int contextIndex = contextText.indexOf(contextTarget);
        if (contextIndex != -1) {
            int start = Math.max(0, contextIndex - 10);
            int end = Math.min(contextText.length(), contextIndex + contextTarget.length() + 10);
            String context = contextText.substring(start, end);
            System.out.println("  Context: " + context);
        }
        
        // Search and extract
        String extractText = "Version 1.2.3 Released on 2023-12-25";
        java.util.regex.Pattern versionPattern = java.util.regex.Pattern.compile("Version (\\d+\\.\\d+\\.\\d+)");
        java.util.regex.Matcher versionMatcher = versionPattern.matcher(extractText);
        
        System.out.println("\nExtract version:");
        if (versionMatcher.find()) {
            System.out.println("  Version: " + versionMatcher.group(1));
        }
        
        // Search with multiple criteria
        String[] searchTerms = {"Java", "Programming", "Language"};
        System.out.println("\nMultiple criteria search:");
        for (String term : searchTerms) {
            if (contextText.contains(term)) {
                System.out.println("  Found: " + term);
            }
        }
        
        System.out.println();
    }
    
    // Helper methods
    
    /**
     * Custom search implementation
     */
    private static boolean customSearch(String text, String target) {
        if (text == null || target == null) {
            return false;
        }
        
        if (target.length() > text.length()) {
            return false;
        }
        
        for (int i = 0; i <= text.length() - target.length(); i++) {
            boolean match = true;
            for (int j = 0; j < target.length(); j++) {
                if (text.charAt(i + j) != target.charAt(j)) {
                    match = false;
                    break;
                }
            }
            if (match) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Calculate similarity between two strings
     */
    private static double calculateSimilarity(String s1, String s2) {
        if (s1 == null || s2 == null) {
            return 0.0;
        }
        
        int maxLength = Math.max(s1.length(), s2.length());
        int matches = 0;
        
        for (int i = 0; i < maxLength; i++) {
            if (i < s1.length() && i < s2.length() && s1.charAt(i) == s2.charAt(i)) {
                matches++;
            }
        }
        
        return (double) matches / maxLength;
    }
    
    /**
     * Match string against wildcard pattern
     */
    private static boolean matchesWildcard(String str, String pattern) {
        if (pattern == null) {
            return str == null;
        }
        
        // Convert wildcard to regex
        String regex = pattern.replace("*", ".*").replace("?", ".");
        return str.matches(regex);
    }
    
    /**
     * Replace with callback simulation
     */
    private static String replaceWithCallback(String text, String target, java.util.function.Function<String, String> replacer) {
        if (text == null || target == null) {
            return text;
        }
        
        StringBuilder result = new StringBuilder();
        int index = text.indexOf(target);
        
        if (index == -1) {
            return text;
        }
        
        result.append(text.substring(0, index));
        result.append(replacer.apply(target));
        result.append(text.substring(index + target.length()));
        
        return result.toString();
    }
    
    /**
     * Extract text around match
     */
    private static String extractContext(String text, int index, int contextSize) {
        int start = Math.max(0, index - contextSize);
        int end = Math.min(text.length(), index + contextSize);
        return text.substring(start, end);
    }
}
