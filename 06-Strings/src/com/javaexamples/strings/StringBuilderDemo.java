package com.javaexamples.strings;

/**
 * StringBuilderDemo - Demonstrates StringBuilder usage in Java
 * 
 * This program shows:
 * - StringBuilder creation and initialization
 * - Basic append operations
 * - Insert, delete, and replace operations
 * - Reverse and capacity management
 * - StringBuilder vs String performance
 * - StringBuffer for thread safety
 * - Chaining operations
 * - Common use cases and patterns
 * - Best practices and optimization
 * 
 * @author Java Examples
 * @version 1.0
 * @since 1.0
 */
public class StringBuilderDemo {
    
    /**
     * Main method to demonstrate StringBuilder
     * 
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        System.out.println("=== StringBuilder Demonstration ===\n");
        
        // Demonstrate StringBuilder creation
        demonstrateStringBuilderCreation();
        
        // Show basic operations
        demonstrateBasicOperations();
        
        // Demonstrate insert, delete, replace
        demonstrateInsertDeleteReplace();
        
        // Show advanced operations
        demonstrateAdvancedOperations();
        
        // Performance comparison
        demonstratePerformanceComparison();
        
        // Thread safety
        demonstrateThreadSafety();
        
        // Common use cases
        demonstrateCommonUseCases();
        
        // Best practices
        demonstrateBestPractices();
    }
    
    /**
     * Demonstrates StringBuilder creation and initialization
     */
    private static void demonstrateStringBuilderCreation() {
        System.out.println("1. StringBuilder Creation:");
        
        // Default constructor
        StringBuilder sb1 = new StringBuilder();
        System.out.println("  Default constructor: '" + sb1 + "' (capacity: " + sb1.capacity() + ")");
        
        // With initial capacity
        StringBuilder sb2 = new StringBuilder(50);
        System.out.println("  With capacity 50: '" + sb2 + "' (capacity: " + sb2.capacity() + ")");
        
        // With initial string
        StringBuilder sb3 = new StringBuilder("Hello");
        System.out.println("  With initial string: '" + sb3 + "' (capacity: " + sb3.capacity() + ")");
        
        // From CharSequence
        CharSequence cs = "World";
        StringBuilder sb4 = new StringBuilder(cs);
        System.out.println("  From CharSequence: '" + sb4 + "' (capacity: " + sb4.capacity() + ")");
        
        // With initial string and capacity
        StringBuilder sb5 = new StringBuilder("Hello", 30);
        System.out.println("  With string and capacity: '" + sb5 + "' (capacity: " + sb5.capacity() + ")");
        
        System.out.println();
    }
    
    /**
     * Demonstrates basic StringBuilder operations
     */
    private static void demonstrateBasicOperations() {
        System.out.println("2. Basic Operations:");
        
        StringBuilder sb = new StringBuilder();
        
        // Append operations
        sb.append("Hello");
        sb.append(' ');
        sb.append("World");
        sb.append("!");
        System.out.println("Append operations: " + sb.toString());
        
        // Append different types
        sb.setLength(0);
        sb.append("Numbers: ");
        sb.append(42);
        sb.append(", ");
        sb.append(3.14);
        sb.append(", ");
        sb.append(true);
        System.out.println("Append different types: " + sb.toString());
        
        // Append char array
        char[] chars = {'J', 'a', 'v', 'a'};
        sb.setLength(0);
        sb.append("Chars: ");
        sb.append(chars);
        System.out.println("Append char array: " + sb.toString());
        
        // Append StringBuilder
        StringBuilder sb2 = new StringBuilder("Temp");
        sb.setLength(0);
        sb.append("Nested: ");
        sb.append(sb2);
        System.out.println("Append StringBuilder: " + sb.toString());
        
        // Append with formatting
        sb.setLength(0);
        sb.append("Formatted: ");
        sb.append(String.format("%s %d", "Value", 42));
        System.out.println("Append with formatting: " + sb.toString());
        
        // Insert operations
        sb.setLength(0);
        sb.append("Hello World");
        sb.insert(5, ",");
        System.out.println("Insert at position 5: " + sb.toString());
        
        sb.insert(6, "Java ");
        System.out.println("Insert at position 6: " + sb.toString());
        
        // Delete operations
        sb.deleteCharAt(5); // Remove comma
        sb.delete(11, 12); // Remove "World"
        System.out.println("After delete operations: " + sb.toString());
        
        // Replace operations
        sb.replace(0, 5, "Hi");
        System.out.println("Replace positions 0-5: " + sb.toString());
        
        sb.replace(6, 10, "Java");
        System.out.println("Replace positions 6-10: " + sb.toString());
        
        // Reverse operation
        sb.reverse();
        System.out.println("Reversed: " + sb.toString());
        
        System.out.println();
    }
    
    /**
     * Demonstrates insert, delete, and replace operations
     */
    private static void demonstrateInsertDeleteReplace() {
        System.out.println("3. Insert, Delete, and Replace:");
        
        StringBuilder sb = new StringBuilder("Hello World");
        System.out.println("Original: " + sb.toString());
        
        // Insert at different positions
        sb.insert(5, ",");
        System.out.println("Insert at 5: " + sb.toString());
        sb.insert(6, "Java ");
        System.out.println("Insert at 6: " + sb.toString());
        
        // Delete range
        sb.delete(6, 11);
        System.out.println("Delete 6-11: " + sb.toString());
        
        // Delete single character
        sb.deleteCharAt(0);
        System.out.println("Delete first character: " + sb.toString());
        
        // Replace range
        sb.replace(0, 5, "Hi");
        System.out.println("Replace 0-5: " + sb.toString());
        
        // Replace all occurrences
        sb.setLength(0);
        sb.append("Hello Hello Hello");
        sb.replace("Hello", "Hi");
        System.out.println("Replace all 'Hello': " + sb.toString());
        
        // Replace with char
        sb.setLength(0);
        sb.append("Java Programming");
        sb.replace('a', '4');
        System.out.println("Replace 'a' with '4': " + sb.toString());
        
        // Replace with char range
        sb.setLength(0);
        sb.append("abcdef");
        sb.replace(2, 5, "XYZ");
        System.out.println("Replace 2-5 with XYZ: " + sb.toString());
        
        System.out.println();
    }
    
    /**
     * Demonstrates advanced StringBuilder operations
     */
    private static void demonstrateAdvancedOperations() {
        System.out.println("4. Advanced Operations:");
        
        StringBuilder sb = new StringBuilder();
        
        // Capacity management
        sb.ensureCapacity(100);
        System.out.println("After ensureCapacity(100): capacity=" + sb.capacity());
        
        // Trim to size
        sb.append("Hello World");
        sb.trimToSize();
        System.out.println("After trimToSize(): '" + sb + "' (capacity=" + sb.capacity() + ")");
        
        // Set length
        sb.setLength(0);
        sb.append("Test");
        sb.setLength(10);
        System.out.println("After setLength(10): '" + sb + "' (capacity=" + sb.capacity() + ")");
        
        // Get and set char at
        sb.setCharAt(0, 'H');
        System.out.println("After setCharAt(0, 'H'): " + sb.toString());
        System.out.println("  charAt(0): " + sb.charAt(0));
        
        // Subsequence
        sb.setLength(0);
        sb.append("Hello World");
        CharSequence subsequence = sb.subSequence(0, 5);
        System.out.println("Subsequence(0,5): " + subsequence);
        
        // Chaining operations
        StringBuilder chained = new StringBuilder()
            .append("Numbers: ")
            .append(1)
            .append(", ")
            .append(2)
            .append(", ")
            .append(3)
            .append(" - Total: ")
            .append(1 + 2 + 3);
        
        System.out.println("Chained operations: " + chained.toString());
        
        // Conditional building
        StringBuilder conditional = new StringBuilder();
        boolean condition = true;
        
        conditional.append("Condition is ");
        conditional.append(condition ? "true" : "false");
        conditional.append(", so we ");
        conditional.append(condition ? "proceed" : "stop");
        
        System.out.println("Conditional building: " + conditional.toString());
        
        // Loop building
        StringBuilder loop = new StringBuilder();
        for (int i = 1; i <= 5; i++) {
            loop.append("Item ").append(i).append(", ");
        }
        System.out.println("Loop building: " + loop.toString());
        
        // Pattern-based building
        StringBuilder pattern = new StringBuilder();
        String template = "User %d: %s (Score: %d)%n";
        
        for (int i = 1; i <= 3; i++) {
            pattern.append(String.format(template, i, "User" + i, "Alice", 85 + i * 5));
        }
        System.out.println("Pattern-based building:");
        System.out.println(pattern.toString());
        
        // Buffer manipulation
        StringBuilder buffer = new StringBuilder("Buffer content");
        System.out.println("Original buffer: " + buffer.toString());
        
        // Simulate buffer operations
        buffer.delete(0, 6);
        System.out.println("After delete 0-6: " + buffer.toString());
        
        buffer.insert(0, "New");
        System.out.println("After insert at 0: " + buffer.toString());
        
        System.out.println();
    }
    
    /**
     * Demonstrates performance comparison
     */
    private static void demonstratePerformanceComparison() {
        System.out.println("5. Performance Comparison:");
        
        int iterations = 10000;
        String base = "test";
        
        // String concatenation
        long startTime = System.nanoTime();
        String result1 = "";
        for (int i = 0; i < iterations; i++) {
            result1 += base + i;
        }
        long stringTime = System.nanoTime() - startTime;
        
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
        System.out.println("  String +: " + stringTime + " ns");
        System.out.println("  StringBuilder: " + builderTime + " ns");
        System.out.println("  StringBuffer: " + bufferTime + " ns");
        System.out.println("  String.concat: " + concatTime + " ns");
        
        System.out.println("\nRelative performance (StringBuilder = 1.0x):");
        System.out.println("  String +: " + String.format("%.1fx", (double) stringTime / builderTime));
        System.out.println("  StringBuffer: " + String.format("%.1fx", (double) bufferTime / builderTime));
        System.out.println("  String.concat: " + String.format("%.1fx", (double) concatTime / builderTime));
        
        // Memory usage
        System.out.println("\nMemory usage comparison:");
        Runtime runtime = Runtime.getRuntime();
        
        // String concatenation memory
        runtime.gc();
        long beforeString = runtime.totalMemory() - runtime.freeMemory();
        
        String[] stringArray = new String[1000];
        for (int i = 0; i < 1000; i++) {
            stringArray[i] = base + i;
        }
        
        runtime.gc();
        long afterString = runtime.totalMemory() - runtime.freeMemory();
        long stringMemory = afterString - beforeString;
        
        // StringBuilder memory
        runtime.gc();
        long beforeBuilder = runtime.totalMemory() - runtime.freeMemory();
        
        StringBuilder[] builderArray = new StringBuilder[1000];
        for (int i = 0; i < 1000; i++) {
            builderArray[i] = new StringBuilder(base + i);
        }
        
        runtime.gc();
        long afterBuilder = runtime.totalMemory() - runtime.freeMemory();
        long builderMemory = afterBuilder - beforeBuilder;
        
        System.out.println("  String array memory: " + stringMemory + " bytes");
        System.out.println("  StringBuilder array memory: " + builderMemory + " bytes");
        System.out.println("  Memory difference: " + (stringMemory - builderMemory) + " bytes");
        
        System.out.println();
    }
    
    /**
     * Demonstrates thread safety
     */
    private static void demonstrateThreadSafety() {
        System.out.println("6. Thread Safety:");
        
        // StringBuilder is not thread-safe
        StringBuilder sharedBuilder = new StringBuilder("Initial");
        
        System.out.println("StringBuilder (not thread-safe):");
        System.out.println("  Initial: " + sharedBuilder.toString());
        
        // Simulate concurrent access
        Thread thread1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                sharedBuilder.append("T1");
                try {
                    Thread.sleep(1); // Small delay
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });
        
        Thread thread2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                sharedBuilder.append("T2");
                try {
                    Thread.sleep(1);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });
        
        try {
            thread1.start();
            thread2.start();
            
            thread1.join();
            thread2.join();
            
            System.out.println("  After concurrent access: " + sharedBuilder.toString());
        } catch (InterruptedException e) {
            System.out.println("  Thread interrupted: " + e.getMessage());
        }
        
        // StringBuffer is thread-safe
        StringBuffer sharedBuffer = new StringBuffer("Initial");
        
        System.out.println("\nStringBuffer (thread-safe):");
        System.out.println("  Initial: " + sharedBuffer.toString());
        
        Thread thread3 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                sharedBuffer.append("T3");
                try {
                    Thread.sleep(1);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });
        
        Thread thread4 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                sharedBuffer.append("T4");
                try {
                    Thread.sleep(1);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });
        
        try {
            thread3.start();
            thread4.start();
            
            thread3.join();
            thread4.join();
            
            System.out.println("  After concurrent access: " + sharedBuffer.toString());
        } catch (InterruptedException e) {
            System.out.println("  Thread interrupted: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates common use cases
     */
    private static void demonstrateCommonUseCases() {
        System.out.println("7. Common Use Cases:");
        
        // Building SQL queries
        String tableName = "users";
        String[] columns = {"id", "name", "email", "age"};
        
        StringBuilder query = new StringBuilder();
        query.append("SELECT ");
        
        // Column names
        for (int i = 0; i < columns.length; i++) {
            if (i > 0) query.append(", ");
            query.append(columns[i]);
        }
        
        query.append(" FROM ").append(tableName).append(" WHERE ");
        
        // Conditions
        String[] conditions = {"age > 18", "name LIKE 'A%'"};
        for (int i = 0; i < conditions.length; i++) {
            if (i > 0) query.append(" AND ");
            query.append(conditions[i]);
        }
        
        query.append(";");
        
        System.out.println("SQL query building:");
        System.out.println(query.toString());
        
        // Building JSON
        String[] keys = {"name", "age", "city"};
        String[] values = {"Alice", "25", "New York"};
        
        StringBuilder json = new StringBuilder();
        json.append("{");
        
        for (int i = 0; i < keys.length; i++) {
            if (i > 0) json.append(", ");
            json.append("\"").append(keys[i]).append("\": \"").append(values[i]).append("\"");
        }
        
        json.append("}");
        
        System.out.println("\nJSON building:");
        System.out.println(json.toString());
        
        // Building CSV
        String[] headers = {"Name", "Age", "City"};
        String[] data = {"John Doe", "30", "Boston"};
        
        StringBuilder csv = new StringBuilder();
        
        // Headers
        for (int i = 0; i < headers.length; i++) {
            if (i > 0) csv.append(",");
            csv.append(headers[i]);
        }
        csv.append("\n");
        
        // Data
        for (int i = 0; i < data.length; i++) {
            if (i > 0) csv.append(",");
            csv.append(data[i]);
        }
        
        System.out.println("\nCSV building:");
        System.out.println(csv.toString());
        
        // Building URL query string
        String baseUrl = "https://example.com/api";
        String[] params = {"search", "page", "limit"};
        String[] values = {"java", "1", "10"};
        
        StringBuilder url = new StringBuilder(baseUrl);
        url.append("?");
        
        for (int i = 0; i < params.length; i++) {
            if (i > 0) url.append("&");
            url.append(params[i]).append("=").append(values[i]);
        }
        
        System.out.println("\nURL query string:");
        System.out.println(url.toString());
        
        // Log message building
        String level = "ERROR";
        String message = "Failed to process request";
        String timestamp = java.time.LocalDateTime.now().toString();
        
        StringBuilder log = new StringBuilder();
        log.append("[").append(timestamp).append("] [").append(level).append("] ");
        log.append(message);
        log.append("]");
        
        System.out.println("\nLog message:");
        System.out.println(log.toString());
        
        // HTML building
        String title = "Welcome";
        String content = "This is a test page";
        
        StringBuilder html = new StringBuilder();
        html.append("<!DOCTYPE html>\n");
        html.append("<html>\n");
        html.append("<head>\n");
        html.append("  <title>").append(title).append("</title>\n");
        html.append("</head>\n");
        html.append("<body>\n");
        html.append("  <h1>").append(title).append("</h1>\n");
        html.append("  <p>").append(content).append("</p>\n");
        html.append("</body>\n");
        html.append("</html>");
        
        System.out.println("\nHTML building:");
        System.out.println(html.toString());
        
        System.out.println();
    }
    
    /**
     * Demonstrates best practices
     */
    private static void demonstrateBestPractices() {
        System.out.println("8. Best Practices:");
        
        // Pre-size when possible
        System.out.println("Pre-sizing when possible:");
        
        StringBuilder sb1 = new StringBuilder(100); // Known size
        for (int i = 0; i < 50; i++) {
            sb1.append("item");
        }
        System.out.println("  Pre-sized: capacity=" + sb1.capacity() + ", length=" + sb1.length());
        
        StringBuilder sb2 = new StringBuilder();
        for (int i = 0; i < 50; i++) {
            sb2.append("item");
        }
        System.out.println("  Default: capacity=" + sb2.capacity() + ", length=" + sb2.length());
        
        // Use appropriate capacity
        System.out.println("\nUse appropriate capacity:");
        int estimatedSize = 1000;
        StringBuilder sb3 = new StringBuilder(estimatedSize);
        System.out.println("  Estimated size: " + estimatedSize + ", capacity=" + sb3.capacity());
        
        // Avoid unnecessary operations
        System.out.println("\nAvoid unnecessary operations:");
        StringBuilder sb4 = new StringBuilder();
        
        // Bad: multiple append calls
        long startTime = System.nanoTime();
        sb4.append("Hello").append(" ").append("World").append("!");
        long badTime = System.nanoTime() - startTime;
        
        // Good: single append
        startTime = System.nanoTime();
        sb4.append("Hello World!");
        long goodTime = System.nanoTime() - startTime;
        
        System.out.println("  Multiple appends: " + badTime + " ns");
        System.out.println("  Single append: " + goodTime + " ns");
        System.out.println("  Performance gain: " + String.format("%.1fx", (double) badTime / goodTime));
        
        // Use StringBuilder for loops
        System.out.println("\nUse StringBuilder for loops:");
        
        startTime = System.nanoTime();
        String result1 = "";
        for (int i = 0; i < 1000; i++) {
            result1 += "item";
        }
        long stringTime = System.nanoTime() - startTime;
        
        startTime = System.nanoTime();
        StringBuilder sb5 = new StringBuilder();
        for (int i = 0; i < 1000; i++) {
            sb5.append("item");
        }
        String result2 = sb5.toString();
        long builderTime = System.nanoTime() - startTime;
        
        System.out.println("  String concatenation: " + stringTime + " ns");
        System.out.println("  StringBuilder: " + builderTime + " ns");
        System.out.println("  Performance gain: " + String.format("%.1fx", (double) stringTime / builderTime));
        
        // Reuse StringBuilder when possible
        System.out.println("\nReuse StringBuilder:");
        StringBuilder reusable = new StringBuilder();
        
        // Bad: create new each time
        startTime = System.nanoTime();
        for (int i = 0; i < 100; i++) {
            StringBuilder temp = new StringBuilder();
            temp.append("item").append(i);
            // Use temp...
        }
        long badReuseTime = System.nanoTime() - startTime;
        
        // Good: reuse same instance
        startTime = System.nanoTime();
        for (int i = 0; i < 100; i++) {
            reusable.setLength(0);
            reusable.append("item").append(i);
            // Use reusable...
        }
        long goodReuseTime = System.nanoTime() - startTime;
        
        System.out.println("  Create new each time: " + badReuseTime + " ns");
        System.out.println("  Reuse instance: " + goodReuseTime + " ns");
        System.out.println("  Performance gain: " + String.format("%.1fx", (double) badReuseTime / goodReuseTime));
        
        // Choose right data structure
        System.out.println("\nChoose right data structure:");
        System.out.println("  For frequent modifications: StringBuilder");
        System.out.println("  For immutable strings: String");
        System.out.println("  For thread-safety: StringBuffer");
        System.out.println("  For simple concatenation: String + operator");
        
        System.out.println();
    }
    
    // Helper methods
    
    /**
     * Create progress bar
     */
    private static String createProgressBar(int current, int total, char fillChar) {
        int barWidth = 20;
        int filled = (int) ((double) current / total * barWidth);
        return String.format("[%s%s] %d%%", 
            String.valueOf(fillChar).repeat(filled), 
            " ".repeat(barWidth - filled), 
            (int) ((double) current / total * 100));
    }
    
    /**
     * Format time duration
     */
    private static String formatDuration(long nanos) {
        long millis = nanos / 1_000_000;
        long seconds = millis / 1000;
        long minutes = seconds / 60;
        long hours = minutes / 60;
        
        if (hours > 0) {
            return String.format("%d hours, %d minutes, %d seconds", hours, minutes % 60, seconds % 60);
        } else if (minutes > 0) {
            return String.format("%d minutes, %d seconds", minutes, seconds % 60);
        } else {
            return String.format("%d seconds", seconds);
        }
    }
    
    /**
     * Escape HTML characters
     */
    private static String escapeHtml(String text) {
        return text.replace("&", "&amp;")
                  .replace("<", "&lt;")
                  .replace(">", "&gt;")
                  .replace("\"", "&quot;")
                  .replace("'", "&apos;");
    }
    
    /**
     * Escape JSON characters
     */
    private static String escapeJson(String text) {
        return text.replace("\\", "\\\\")
                  .replace("\"", "\\\"")
                  .replace("\b", "\\b")
                  .replace("\f", "\\f")
                  .replace("\n", "\\n")
                  .replace("\r", "\\r")
                  .replace("\t", "\\t");
    }
    
    /**
     * Validate and format input
     */
    private static String validateAndFormat(String input) {
        if (input == null || input.trim().isEmpty()) {
            return "N/A";
        }
        
        // Basic validation
        String cleaned = input.trim().replaceAll("[^a-zA-Z0-9\\s]", "");
        if (cleaned.isEmpty()) {
            return "N/A";
        }
        
        // Format for display
        return cleaned.substring(0, Math.min(cleaned.length(), 50));
    }
    
    /**
     * Create comma-separated list
     */
    private static String createCsvList(String[] items) {
        StringBuilder csv = new StringBuilder();
        for (int i = 0; i < items.length; i++) {
            if (i > 0) csv.append(", ");
            csv.append(items[i]);
        }
        return csv.toString();
    }
    
    /**
     * Create key-value pairs
     */
    private static String createKeyValuePairs(String[] keys, String[] values) {
        StringBuilder pairs = new StringBuilder();
        for (int i = 0; i < keys.length; i++) {
            if (i > 0) pairs.append(", ");
            pairs.append(keys[i]).append("=").append(values[i]);
        }
        return pairs.toString();
    }
    
    /**
     * Build query string with parameters
     */
    private static String buildQuery(String baseQuery, java.util.Map<String, String> params) {
        StringBuilder query = new StringBuilder(baseQuery);
        
        if (!params.isEmpty()) {
            return query.toString();
        }
        
        query.append("?");
        boolean first = true;
        for (java.util.Map.Entry<String, String> entry : params.entrySet()) {
            if (!first) {
                query.append(entry.getKey()).append("=").append(entry.getValue());
            } else {
                query.append("&").append(entry.getKey()).append("=").append(entry.getValue());
            }
            first = false;
        }
        
        return query.toString();
    }
    
    /**
     * Create XML element
     */
    private static String createXmlElement(String tag, String content) {
        StringBuilder xml = new StringBuilder();
        xml.append("<").append(tag).append(">");
        xml.append(escapeHtml(content));
        xml.append("</").append(tag).append(">");
        return xml.toString();
    }
    
    /**
     * Create XML document
     */
    private static String createXmlDocument(String root, java.util.Map<String, String> elements) {
        StringBuilder xml = new StringBuilder();
        xml.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
        xml.append("<").append(root).append(">\n");
        
        for (java.util.Map.Entry<String, String> entry : elements.entrySet()) {
            xml.append("  ").append(createXmlElement(entry.getKey(), entry.getValue())).append("\n");
        }
        
        xml.append("</").append(root).append(">");
        return xml.toString();
    }
    
    /**
     * Create table row
     */
    private static String createTableRow(String[] cells) {
        StringBuilder row = new StringBuilder();
        row.append("  <tr>\n");
        
        for (String cell : cells) {
            row.append("    <td>").append(escapeHtml(cell)).append("</td>\n");
        }
        
        row.append("  </tr>\n");
        return row.toString();
    }
    
    /**
     * Create HTML table
     */
    private static String createHtmlTable(String[] headers, String[][] rows) {
        StringBuilder table = new StringBuilder();
        table.append("<table border=\"1\">\n");
        
        // Header row
        table.append("  <tr>\n");
        for (String header : headers) {
            table.append("    <th>").append(escapeHtml(header)).append("</th>\n");
        }
        table.append("  </tr>\n");
        
        // Data rows
        for (String[] row : rows) {
            table.append(createTableRow(row));
        }
        
        table.append("</table>");
        return table.toString();
    }
    
    /**
     * Format file size
     */
    private static String formatFileSize(long bytes) {
        if (bytes < 1024) {
            return bytes + " B";
        } else if (bytes < 1024 * 1024) {
            return String.format("%.1f KB", bytes / 1024.0);
        } else if (bytes < 1024 * 1024 * 1024) {
            return String.format("%.1f MB", bytes / (1024.0 * 1024.0));
        } else {
            return String.format("%.1f GB", bytes / (1024.0 * 1024.0 * 1024.0));
        }
    }
    
    /**
     * Create log entry
     */
    private static String createLogEntry(String level, String message, String timestamp) {
        StringBuilder entry = new StringBuilder();
        entry.append("[").append(timestamp).append("] [").append(level).append("] ");
        entry.append(message);
        entry.append("\n");
        return entry.toString();
    }
    
    /**
     * Create URL with path
     */
    private static String createUrl(String baseUrl, String path) {
        StringBuilder url = new StringBuilder(baseUrl);
        if (!baseUrl.endsWith("/")) {
            url.append("/");
        }
        url.append(path);
        return url.toString();
    }
    
    /**
     * Create email with validation
     */
    private static String createEmail(String to, String subject, String body) {
        StringBuilder email = new StringBuilder();
        
        // Validate email format
        if (!to.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$")) {
            return "Invalid email format";
        }
        
        email.append("To: ").append(to).append("\n");
        email.append("Subject: ").append(subject).append("\n");
        email.append("Body: ").append(body);
        
        return email.toString();
    }
}
