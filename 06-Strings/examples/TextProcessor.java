/**
 * TextProcessor - Comprehensive text processing and analysis tool
 * 
 * This program demonstrates:
 * - String manipulation and processing
 * - Text analysis and statistics
 * - Pattern matching and searching
 * - Text formatting and validation
 * - File text processing
 * - Unicode and encoding handling
 * - Performance optimization techniques
 * - Menu-driven interface
 */

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.Set;
import java.util.HashSet;
import java.util.Arrays;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class TextProcessor {
    
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("=== Advanced Text Processor ===\n");
        
        boolean running = true;
        while (running) {
            showMainMenu();
            
            try {
                int choice = getIntInput("Enter your choice: ");
                
                switch (choice) {
                    case 1:
                        analyzeText();
                        break;
                    case 2:
                        manipulateText();
                        break;
                    case 3:
                        searchAndReplace();
                        break;
                    case 4:
                        validateText();
                        break;
                    case 5:
                        formatText();
                        break;
                    case 6:
                        performanceDemo();
                        break;
                    case 7:
                        unicodeDemo();
                        break;
                    case 8:
                        textStatistics();
                        break;
                    case 9:
                        batchProcessing();
                        break;
                    case 0:
                        running = false;
                        System.out.println("Thank you for using Text Processor!");
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
            
            System.out.println("\nPress Enter to continue...");
            scanner.nextLine();
        }
        
        scanner.close();
    }
    
    private static void showMainMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. Text Analysis");
        System.out.println("2. Text Manipulation");
        System.out.println("3. Search and Replace");
        System.out.println("4. Text Validation");
        System.out.println("5. Text Formatting");
        System.out.println("6. Performance Demo");
        System.out.println("7. Unicode Demo");
        System.out.println("8. Text Statistics");
        System.out.println("9. Batch Processing");
        System.out.println("0. Exit");
        System.out.print("Your choice: ");
    }
    
    private static void analyzeText() {
        System.out.println("\n--- Text Analysis ---");
        System.out.print("Enter text to analyze: ");
        String text = scanner.nextLine();
        
        if (text == null || text.trim().isEmpty()) {
            System.out.println("No text provided for analysis.");
            return;
        }
        
        System.out.println("\nAnalysis Results:");
        System.out.println("Original text: \"" + text + "\"");
        System.out.println("Length: " + text.length() + " characters");
        System.out.println("Words: " + countWords(text));
        System.out.println("Sentences: " + countSentences(text));
        System.out.println("Paragraphs: " + countParagraphs(text));
        System.out.println("Lines: " + text.split("\n").length);
        System.out.println("Vowels: " + countVowels(text));
        System.out.println("Consonants: " + countConsonants(text));
        System.out.println("Digits: " + countDigits(text));
        System.out.println("Spaces: " + countSpaces(text));
        System.out.println("Punctuation: " + countPunctuation(text));
        
        // Character frequency
        Map<Character, Integer> charFreq = getCharacterFrequency(text);
        System.out.println("\nMost frequent character: '" + getMostFrequentCharacter(charFreq) + "'");
        
        // Word frequency
        Map<String, Integer> wordFreq = getWordFrequency(text);
        System.out.println("Most frequent word: \"" + getMostFrequentWord(wordFreq) + "\"");
        
        // Reading complexity
        System.out.println("Average word length: " + getAverageWordLength(text));
        System.out.println("Reading level: " + getReadingLevel(text));
    }
    
    private static void manipulateText() {
        System.out.println("\n--- Text Manipulation ---");
        System.out.print("Enter text to manipulate: ");
        String text = scanner.nextLine();
        
        if (text == null || text.trim().isEmpty()) {
            System.out.println("No text provided for manipulation.");
            return;
        }
        
        System.out.println("\nManipulation Results:");
        System.out.println("Original: \"" + text + "\"");
        System.out.println("Uppercase: \"" + text.toUpperCase() + "\"");
        System.out.println("Lowercase: \"" + text.toLowerCase() + "\"");
        System.out.println("Reversed: \"" + reverseString(text) + "\"");
        System.out.println("Trimmed: \"" + text.trim() + "\"");
        System.out.println("Without spaces: \"" + text.replaceAll("\\s+", "") + "\"");
        System.out.println("Capitalized: \"" + capitalizeWords(text) + "\"");
        System.out.println("Alternating case: \"" + alternateCase(text) + "\"");
        System.out.println("Removed duplicates: \"" + removeDuplicateCharacters(text) + "\"");
        
        // Substring examples
        if (text.length() > 5) {
            System.out.println("First 5 chars: \"" + text.substring(0, 5) + "\"");
            System.out.println("Last 5 chars: \"" + text.substring(text.length() - 5) + "\"");
        }
        
        // Character manipulation
        System.out.println("Swapped case: \"" + swapCase(text) + "\"");
        System.out.println("Rot13: \"" + rot13(text) + "\"");
    }
    
    private static void searchAndReplace() {
        System.out.println("\n--- Search and Replace ---");
        System.out.print("Enter text: ");
        String text = scanner.nextLine();
        
        System.out.print("Enter search pattern: ");
        String search = scanner.nextLine();
        
        System.out.print("Enter replacement: ");
        String replacement = scanner.nextLine();
        
        if (text == null || search == null) {
            System.out.println("Invalid input.");
            return;
        }
        
        System.out.println("\nSearch and Replace Results:");
        System.out.println("Original: \"" + text + "\"");
        System.out.println("Search: \"" + search + "\"");
        System.out.println("Replacement: \"" + replacement + "\"");
        
        // Simple replace
        String simpleReplace = text.replace(search, replacement);
        System.out.println("Simple replace: \"" + simpleReplace + "\"");
        
        // Regex replace
        try {
            String regexReplace = text.replaceAll(Pattern.quote(search), replacement);
            System.out.println("Regex replace: \"" + regexReplace + "\"");
        } catch (Exception e) {
            System.out.println("Regex replace failed: " + e.getMessage());
        }
        
        // Case-insensitive replace
        String caseInsensitiveReplace = caseInsensitiveReplace(text, search, replacement);
        System.out.println("Case-insensitive replace: \"" + caseInsensitiveReplace + "\"");
        
        // Search statistics
        int occurrences = countOccurrences(text, search);
        System.out.println("Occurrences found: " + occurrences);
        
        // Find all positions
        List<Integer> positions = findAllPositions(text, search);
        System.out.println("Positions: " + positions);
    }
    
    private static void validateText() {
        System.out.println("\n--- Text Validation ---");
        System.out.print("Enter text to validate: ");
        String text = scanner.nextLine();
        
        System.out.println("\nValidation Results:");
        System.out.println("Is null: " + (text == null));
        System.out.println("Is empty: " + (text != null && text.isEmpty()));
        System.out.println("Is blank: " + (text != null && text.isBlank()));
        System.out.println("Is numeric: " + isNumeric(text));
        System.out.println("Is alphabetic: " + isAlphabetic(text));
        System.out.println("Is alphanumeric: " + isAlphanumeric(text));
        System.out.println("Is email: " + isValidEmail(text));
        System.out.println("Is phone: " + isValidPhone(text));
        System.out.println("Is URL: " + isValidURL(text));
        System.out.println("Is palindrome: " + isPalindrome(text));
        System.out.println("Contains only ASCII: " + isASCII(text));
        
        // Password strength
        if (text != null) {
            System.out.println("Password strength: " + getPasswordStrength(text));
        }
    }
    
    private static void formatText() {
        System.out.println("\n--- Text Formatting ---");
        System.out.print("Enter text to format: ");
        String text = scanner.nextLine();
        
        if (text == null || text.trim().isEmpty()) {
            System.out.println("No text provided for formatting.");
            return;
        }
        
        System.out.println("\nFormatting Results:");
        System.out.println("Original: \"" + text + "\"");
        
        // Alignment examples
        System.out.println("Left aligned (20 chars): |" + String.format("%-20s", text) + "|");
        System.out.println("Right aligned (20 chars): |" + String.format("%20s", text) + "|");
        System.out.println("Centered (20 chars): |" + centerString(text, 20) + "|");
        
        // Number formatting
        if (isNumeric(text)) {
            double number = Double.parseDouble(text);
            System.out.println("As currency: $" + String.format("%.2f", number));
            System.out.println("As percentage: " + String.format("%.2f%%", number * 100));
            System.out.println("Scientific notation: " + String.format("%.2e", number));
        }
        
        // Text wrapping
        System.out.println("Wrapped (30 chars per line):");
        System.out.println(wrapText(text, 30));
        
        // Indentation
        System.out.println("Indented (4 spaces):");
        System.out.println(indentText(text, 4));
        
        // Bullet points
        System.out.println("As bullet points:");
        System.out.println(toBulletPoints(text));
    }
    
    private static void performanceDemo() {
        System.out.println("\n--- Performance Demonstration ---");
        
        String baseText = "Hello World! This is a performance test. ";
        int iterations = 10000;
        
        // Test String concatenation
        long startTime = System.nanoTime();
        String result1 = "";
        for (int i = 0; i < iterations; i++) {
            result1 += baseText;
        }
        long stringConcatTime = System.nanoTime() - startTime;
        
        // Test StringBuilder
        startTime = System.nanoTime();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < iterations; i++) {
            sb.append(baseText);
        }
        String result2 = sb.toString();
        long stringBuilderTime = System.nanoTime() - startTime;
        
        // Test StringBuffer
        startTime = System.nanoTime();
        StringBuffer sbuff = new StringBuffer();
        for (int i = 0; i < iterations; i++) {
            sbuff.append(baseText);
        }
        String result3 = sbuff.toString();
        long stringBufferTime = System.nanoTime() - startTime;
        
        System.out.println("Performance Results (" + iterations + " iterations):");
        System.out.println("String concatenation: " + (stringConcatTime / 1_000_000) + " ms");
        System.out.println("StringBuilder: " + (stringBuilderTime / 1_000_000) + " ms");
        System.out.println("StringBuffer: " + (stringBufferTime / 1_000_000) + " ms");
        
        System.out.println("\nStringBuilder is " + 
            (stringConcatTime / stringBuilderTime) + "x faster than String concatenation");
        System.out.println("StringBuffer is " + 
            (stringBufferTime / stringBuilderTime) + "x slower than StringBuilder");
        
        // Memory usage
        System.out.println("\nMemory Usage:");
        System.out.println("String result length: " + result1.length());
        System.out.println("StringBuilder result length: " + result2.length());
        System.out.println("StringBuffer result length: " + result3.length());
    }
    
    private static void unicodeDemo() {
        System.out.println("\n--- Unicode Demonstration ---");
        
        String unicodeText = "Hello 世界 🌟 Café naïve résumé";
        System.out.println("Unicode text: " + unicodeText);
        System.out.println("Length (char count): " + unicodeText.length());
        System.out.println("Code point count: " + unicodeText.codePointCount(0, unicodeText.length()));
        
        System.out.println("\nCharacter details:");
        for (int i = 0; i < unicodeText.length(); ) {
            int codePoint = unicodeText.codePointAt(i);
            System.out.printf("U+%04X '%s' (char count: %d)%n", 
                codePoint, new String(Character.toChars(codePoint)), 
                Character.charCount(codePoint));
            i += Character.charCount(codePoint);
        }
        
        // Encoding examples
        try {
            byte[] utf8Bytes = unicodeText.getBytes("UTF-8");
            byte[] utf16Bytes = unicodeText.getBytes("UTF-16");
            byte[] asciiBytes = unicodeText.getBytes("ASCII");
            
            System.out.println("\nEncoding sizes:");
            System.out.println("UTF-8: " + utf8Bytes.length + " bytes");
            System.out.println("UTF-16: " + utf16Bytes.length + " bytes");
            System.out.println("ASCII: " + asciiBytes.length + " bytes (with data loss)");
        } catch (Exception e) {
            System.out.println("Encoding error: " + e.getMessage());
        }
    }
    
    private static void textStatistics() {
        System.out.println("\n--- Text Statistics ---");
        System.out.print("Enter text for statistics: ");
        String text = scanner.nextLine();
        
        if (text == null || text.trim().isEmpty()) {
            System.out.println("No text provided.");
            return;
        }
        
        // Basic statistics
        System.out.println("\nBasic Statistics:");
        System.out.println("Total characters: " + text.length());
        System.out.println("Total words: " + countWords(text));
        System.out.println("Unique words: " + getUniqueWords(text).size());
        System.out.println("Unique characters: " + getUniqueCharacters(text).size());
        
        // Word length statistics
        List<Integer> wordLengths = getWordLengths(text);
        if (!wordLengths.isEmpty()) {
            System.out.println("\nWord Length Statistics:");
            System.out.println("Average word length: " + getAverage(wordLengths));
            System.out.println("Shortest word: " + getMin(wordLengths) + " characters");
            System.out.println("Longest word: " + getMax(wordLengths) + " characters");
        }
        
        // Sentence statistics
        List<Integer> sentenceLengths = getSentenceLengths(text);
        if (!sentenceLengths.isEmpty()) {
            System.out.println("\nSentence Statistics:");
            System.out.println("Total sentences: " + sentenceLengths.size());
            System.out.println("Average sentence length: " + getAverage(sentenceLengths) + " words");
        }
        
        // Readability metrics
        System.out.println("\nReadability Metrics:");
        System.out.println("Flesch Reading Ease: " + calculateFleschReadingEase(text));
        System.out.println("Flesch-Kincaid Grade: " + calculateFleschKincaidGrade(text));
    }
    
    private static void batchProcessing() {
        System.out.println("\n--- Batch Processing ---");
        System.out.println("Enter multiple lines of text (enter 'END' to finish):");
        
        List<String> texts = new ArrayList<>();
        while (true) {
            String line = scanner.nextLine();
            if (line.equals("END")) {
                break;
            }
            texts.add(line);
        }
        
        if (texts.isEmpty()) {
            System.out.println("No text provided.");
            return;
        }
        
        System.out.println("\nBatch Processing Results:");
        
        // Process all texts
        int totalChars = 0;
        int totalWords = 0;
        Set<String> allWords = new HashSet<>();
        
        for (int i = 0; i < texts.size(); i++) {
            String text = texts.get(i);
            totalChars += text.length();
            totalWords += countWords(text);
            allWords.addAll(getUniqueWords(text));
            
            System.out.println("Line " + (i + 1) + ": " + text.length() + " chars, " + 
                countWords(text) + " words");
        }
        
        System.out.println("\nSummary:");
        System.out.println("Total lines: " + texts.size());
        System.out.println("Total characters: " + totalChars);
        System.out.println("Total words: " + totalWords);
        System.out.println("Unique words: " + allWords.size());
        System.out.println("Average characters per line: " + (double) totalChars / texts.size());
        System.out.println("Average words per line: " + (double) totalWords / texts.size());
        
        // Find longest and shortest lines
        String longestLine = texts.stream().max((a, b) -> Integer.compare(a.length(), b.length())).orElse("");
        String shortestLine = texts.stream().min((a, b) -> Integer.compare(a.length(), b.length())).orElse("");
        
        System.out.println("Longest line: " + longestLine.length() + " chars");
        System.out.println("Shortest line: " + shortestLine.length() + " chars");
    }
    
    // Helper methods
    private static int getIntInput(String prompt) {
        System.out.print(prompt);
        while (true) {
            try {
                int value = Integer.parseInt(scanner.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }
    
    private static int countWords(String text) {
        if (text == null || text.trim().isEmpty()) {
            return 0;
        }
        return text.trim().split("\\s+").length;
    }
    
    private static int countSentences(String text) {
        if (text == null || text.trim().isEmpty()) {
            return 0;
        }
        return text.split("[.!?]+").length;
    }
    
    private static int countParagraphs(String text) {
        if (text == null || text.trim().isEmpty()) {
            return 0;
        }
        return text.split("\n\n+").length;
    }
    
    private static int countVowels(String text) {
        if (text == null) return 0;
        return (int) text.toLowerCase().chars()
            .filter(c -> "aeiou".indexOf(c) != -1)
            .count();
    }
    
    private static int countConsonants(String text) {
        if (text == null) return 0;
        return (int) text.toLowerCase().chars()
            .filter(Character::isLetter)
            .filter(c -> "aeiou".indexOf(c) == -1)
            .count();
    }
    
    private static int countDigits(String text) {
        if (text == null) return 0;
        return (int) text.chars().filter(Character::isDigit).count();
    }
    
    private static int countSpaces(String text) {
        if (text == null) return 0;
        return (int) text.chars().filter(Character::isWhitespace).count();
    }
    
    private static int countPunctuation(String text) {
        if (text == null) return 0;
        return (int) text.chars()
            .filter(c -> !Character.isLetterOrDigit(c) && !Character.isWhitespace(c))
            .count();
    }
    
    private static Map<Character, Integer> getCharacterFrequency(String text) {
        Map<Character, Integer> frequency = new HashMap<>();
        if (text == null) return frequency;
        
        for (char c : text.toCharArray()) {
            frequency.put(c, frequency.getOrDefault(c, 0) + 1);
        }
        return frequency;
    }
    
    private static char getMostFrequentCharacter(Map<Character, Integer> frequency) {
        return frequency.entrySet().stream()
            .max(Map.Entry.comparingByValue())
            .map(Map.Entry::getKey)
            .orElse('\0');
    }
    
    private static Map<String, Integer> getWordFrequency(String text) {
        Map<String, Integer> frequency = new HashMap<>();
        if (text == null || text.trim().isEmpty()) return frequency;
        
        String[] words = text.toLowerCase().split("\\s+");
        for (String word : words) {
            String cleanWord = word.replaceAll("[^a-zA-Z]", "");
            if (!cleanWord.isEmpty()) {
                frequency.put(cleanWord, frequency.getOrDefault(cleanWord, 0) + 1);
            }
        }
        return frequency;
    }
    
    private static String getMostFrequentWord(Map<String, Integer> frequency) {
        return frequency.entrySet().stream()
            .max(Map.Entry.comparingByValue())
            .map(Map.Entry::getKey)
            .orElse("");
    }
    
    private static double getAverageWordLength(String text) {
        if (text == null || text.trim().isEmpty()) return 0;
        
        String[] words = text.split("\\s+");
        if (words.length == 0) return 0;
        
        int totalLength = Arrays.stream(words).mapToInt(String::length).sum();
        return (double) totalLength / words.length;
    }
    
    private static String getReadingLevel(String text) {
        double avgWordLength = getAverageWordLength(text);
        if (avgWordLength < 4) return "Easy";
        if (avgWordLength < 5) return "Medium";
        if (avgWordLength < 6) return "Hard";
        return "Very Hard";
    }
    
    private static String reverseString(String text) {
        if (text == null) return null;
        return new StringBuilder(text).reverse().toString();
    }
    
    private static String capitalizeWords(String text) {
        if (text == null) return null;
        String[] words = text.split("\\s+");
        StringBuilder result = new StringBuilder();
        
        for (int i = 0; i < words.length; i++) {
            if (!words[i].isEmpty()) {
                result.append(Character.toUpperCase(words[i].charAt(0)))
                      .append(words[i].substring(1).toLowerCase());
            }
            if (i < words.length - 1) {
                result.append(" ");
            }
        }
        return result.toString();
    }
    
    private static String alternateCase(String text) {
        if (text == null) return null;
        StringBuilder result = new StringBuilder();
        boolean upper = true;
        
        for (char c : text.toCharArray()) {
            if (Character.isLetter(c)) {
                result.append(upper ? Character.toUpperCase(c) : Character.toLowerCase(c));
                upper = !upper;
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }
    
    private static String removeDuplicateCharacters(String text) {
        if (text == null) return null;
        Set<Character> seen = new HashSet<>();
        StringBuilder result = new StringBuilder();
        
        for (char c : text.toCharArray()) {
            if (seen.add(c)) {
                result.append(c);
            }
        }
        return result.toString();
    }
    
    private static String swapCase(String text) {
        if (text == null) return null;
        StringBuilder result = new StringBuilder();
        
        for (char c : text.toCharArray()) {
            if (Character.isUpperCase(c)) {
                result.append(Character.toLowerCase(c));
            } else if (Character.isLowerCase(c)) {
                result.append(Character.toUpperCase(c));
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }
    
    private static String rot13(String text) {
        if (text == null) return null;
        StringBuilder result = new StringBuilder();
        
        for (char c : text.toCharArray()) {
            if (Character.isLetter(c)) {
                char base = Character.isUpperCase(c) ? 'A' : 'a';
                result.append((char) ((c - base + 13) % 26 + base));
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }
    
    private static String caseInsensitiveReplace(String text, String search, String replacement) {
        if (text == null || search == null) return text;
        
        Pattern pattern = Pattern.compile(Pattern.quote(search), Pattern.CASE_INSENSITIVE);
        return pattern.matcher(text).replaceAll(replacement);
    }
    
    private static int countOccurrences(String text, String search) {
        if (text == null || search == null || search.isEmpty()) return 0;
        
        int count = 0;
        int index = 0;
        while ((index = text.indexOf(search, index)) != -1) {
            count++;
            index += search.length();
        }
        return count;
    }
    
    private static List<Integer> findAllPositions(String text, String search) {
        List<Integer> positions = new ArrayList<>();
        if (text == null || search == null || search.isEmpty()) return positions;
        
        int index = 0;
        while ((index = text.indexOf(search, index)) != -1) {
            positions.add(index);
            index += search.length();
        }
        return positions;
    }
    
    private static boolean isNumeric(String text) {
        if (text == null || text.isEmpty()) return false;
        return text.matches("-?\\d+(\\.\\d+)?");
    }
    
    private static boolean isAlphabetic(String text) {
        if (text == null || text.isEmpty()) return false;
        return text.matches("[a-zA-Z]+");
    }
    
    private static boolean isAlphanumeric(String text) {
        if (text == null || text.isEmpty()) return false;
        return text.matches("[a-zA-Z0-9]+");
    }
    
    private static boolean isValidEmail(String text) {
        if (text == null || text.isEmpty()) return false;
        return text.matches("^[A-Za-z0-9+_.-]+@(.+)$");
    }
    
    private static boolean isValidPhone(String text) {
        if (text == null || text.isEmpty()) return false;
        return text.matches("^\\d{10}$") || text.matches("^\\+?\\d{1,3}?[-.\\s]?\\(?\\d{3}\\)?[-.\\s]?\\d{3}[-.\\s]?\\d{4}$");
    }
    
    private static boolean isValidURL(String text) {
        if (text == null || text.isEmpty()) return false;
        return text.matches("^(https?|ftp|file)://[-a-zA-Z0-9+&@#/%?=~_|!:,.;]*[-a-zA-Z0-9+&@#/%=~_|]");
    }
    
    private static boolean isPalindrome(String text) {
        if (text == null) return false;
        String clean = text.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        return clean.equals(new StringBuilder(clean).reverse().toString());
    }
    
    private static boolean isASCII(String text) {
        if (text == null) return true;
        return text.matches("\\A\\p{ASCII}*\\z");
    }
    
    private static String getPasswordStrength(String password) {
        if (password == null) return "Invalid";
        
        int score = 0;
        if (password.length() >= 8) score++;
        if (password.length() >= 12) score++;
        if (password.matches(".*[a-z].*")) score++;
        if (password.matches(".*[A-Z].*")) score++;
        if (password.matches(".*\\d.*")) score++;
        if (password.matches(".*[!@#$%^&*].*")) score++;
        
        if (score < 3) return "Weak";
        if (score < 5) return "Medium";
        return "Strong";
    }
    
    private static String centerString(String text, int width) {
        if (text == null) return null;
        int padding = width - text.length();
        if (padding <= 0) return text;
        
        int leftPadding = padding / 2;
        int rightPadding = padding - leftPadding;
        
        return " ".repeat(leftPadding) + text + " ".repeat(rightPadding);
    }
    
    private static String wrapText(String text, int width) {
        if (text == null) return null;
        StringBuilder result = new StringBuilder();
        int currentWidth = 0;
        
        String[] words = text.split("\\s+");
        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            
            if (currentWidth + word.length() > width) {
                result.append("\n");
                currentWidth = 0;
            }
            
            if (currentWidth > 0) {
                result.append(" ");
                currentWidth++;
            }
            
            result.append(word);
            currentWidth += word.length();
        }
        
        return result.toString();
    }
    
    private static String indentText(String text, int spaces) {
        if (text == null) return null;
        String indent = " ".repeat(spaces);
        return indent + text.replace("\n", "\n" + indent);
    }
    
    private static String toBulletPoints(String text) {
        if (text == null) return null;
        String[] sentences = text.split("[.!?]+");
        StringBuilder result = new StringBuilder();
        
        for (String sentence : sentences) {
            String trimmed = sentence.trim();
            if (!trimmed.isEmpty()) {
                result.append("• ").append(trimmed).append("\n");
            }
        }
        
        return result.toString();
    }
    
    private static Set<String> getUniqueWords(String text) {
        Set<String> uniqueWords = new HashSet<>();
        if (text == null || text.trim().isEmpty()) return uniqueWords;
        
        String[] words = text.toLowerCase().split("\\s+");
        for (String word : words) {
            String cleanWord = word.replaceAll("[^a-zA-Z]", "");
            if (!cleanWord.isEmpty()) {
                uniqueWords.add(cleanWord);
            }
        }
        return uniqueWords;
    }
    
    private static Set<Character> getUniqueCharacters(String text) {
        Set<Character> uniqueChars = new HashSet<>();
        if (text == null) return uniqueChars;
        
        for (char c : text.toCharArray()) {
            uniqueChars.add(c);
        }
        return uniqueChars;
    }
    
    private static List<Integer> getWordLengths(String text) {
        List<Integer> lengths = new ArrayList<>();
        if (text == null || text.trim().isEmpty()) return lengths;
        
        String[] words = text.split("\\s+");
        for (String word : words) {
            String cleanWord = word.replaceAll("[^a-zA-Z]", "");
            if (!cleanWord.isEmpty()) {
                lengths.add(cleanWord.length());
            }
        }
        return lengths;
    }
    
    private static List<Integer> getSentenceLengths(String text) {
        List<Integer> lengths = new ArrayList<>();
        if (text == null || text.trim().isEmpty()) return lengths;
        
        String[] sentences = text.split("[.!?]+");
        for (String sentence : sentences) {
            String trimmed = sentence.trim();
            if (!trimmed.isEmpty()) {
                lengths.add(countWords(trimmed));
            }
        }
        return lengths;
    }
    
    private static double getAverage(List<Integer> numbers) {
        if (numbers == null || numbers.isEmpty()) return 0;
        return numbers.stream().mapToInt(Integer::intValue).average().orElse(0);
    }
    
    private static int getMin(List<Integer> numbers) {
        if (numbers == null || numbers.isEmpty()) return 0;
        return numbers.stream().mapToInt(Integer::intValue).min().orElse(0);
    }
    
    private static int getMax(List<Integer> numbers) {
        if (numbers == null || numbers.isEmpty()) return 0;
        return numbers.stream().mapToInt(Integer::intValue).max().orElse(0);
    }
    
    private static double calculateFleschReadingEase(String text) {
        if (text == null || text.trim().isEmpty()) return 0;
        
        int words = countWords(text);
        int sentences = countSentences(text);
        int syllables = countSyllables(text);
        
        if (words == 0 || sentences == 0) return 0;
        
        return 206.835 - (1.015 * (words / sentences)) - (84.6 * (syllables / words));
    }
    
    private static double calculateFleschKincaidGrade(String text) {
        if (text == null || text.trim().isEmpty()) return 0;
        
        int words = countWords(text);
        int sentences = countSentences(text);
        int syllables = countSyllables(text);
        
        if (words == 0 || sentences == 0) return 0;
        
        return (0.39 * (words / sentences)) + (11.8 * (syllables / words)) - 15.59;
    }
    
    private static int countSyllables(String text) {
        if (text == null) return 0;
        
        String[] words = text.toLowerCase().split("\\s+");
        int totalSyllables = 0;
        
        for (String word : words) {
            String cleanWord = word.replaceAll("[^a-z]", "");
            if (!cleanWord.isEmpty()) {
                totalSyllables += countWordSyllables(cleanWord);
            }
        }
        
        return totalSyllables;
    }
    
    private static int countWordSyllables(String word) {
        if (word == null || word.isEmpty()) return 0;
        
        word = word.toLowerCase();
        int syllables = 0;
        boolean prevVowel = false;
        
        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            boolean isVowel = "aeiouy".indexOf(c) != -1;
            
            if (isVowel && !prevVowel) {
                syllables++;
            }
            prevVowel = isVowel;
        }
        
        // Adjust for silent 'e'
        if (word.endsWith("e") && syllables > 1) {
            syllables--;
        }
        
        return Math.max(1, syllables);
    }
}
