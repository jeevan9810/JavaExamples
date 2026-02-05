package com.javaexamples.strings;

/**
 * StringFormatting - Demonstrates string formatting techniques in Java
 * 
 * This program shows:
 * - Number formatting with printf and String.format
 * - Date and time formatting
 * - Currency and percentage formatting
 * - Padding and alignment
 * - Custom formatting patterns
 * - Locale-specific formatting
 * - Parsing strings to numbers
 * - Advanced formatting techniques
 * - Performance considerations
 * 
 * @author Java Examples
 * @version 1.0
 * @since 1.0
 */
public class StringFormatting {
    
    /**
     * Main method to demonstrate string formatting
     * 
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        System.out.println("=== String Formatting Demonstration ===\n");
        
        // Demonstrate basic formatting
        demonstrateBasicFormatting();
        
        // Show number formatting
        demonstrateNumberFormatting();
        
        // Demonstrate date and time formatting
        demonstrateDateTimeFormatting();
        
        // Show currency and percentage formatting
        demonstrateCurrencyAndPercentageFormatting();
        
        // Demonstrate padding and alignment
        demonstratePaddingAndAlignment();
        
        // Show custom formatting patterns
        demonstrateCustomFormatting();
        
        // Show locale-specific formatting
        demonstrateLocaleSpecificFormatting();
        
        // Demonstrate parsing
        demonstrateParsing();
        
        // Advanced formatting techniques
        demonstrateAdvancedFormatting();
    }
    
    /**
     * Demonstrates basic formatting methods
     */
    private static void demonstrateBasicFormatting() {
        System.out.println("1. Basic Formatting Methods:");
        
        // Simple string formatting
        String name = "Alice";
        int age = 25;
        String formatted = String.format("Name: %s, Age: %d", name, age);
        System.out.println("String.format: " + formatted);
        
        // printf formatting
        System.out.println("printf formatting:");
        System.out.printf("Name: %s, Age: %d%n", name, age);
        
        // Multiple arguments
        String city = "New York";
        double temperature = 23.5;
        String multiFormatted = String.format("City: %s, Temperature: %.1f°F", city, temperature);
        System.out.println("Multiple arguments: " + multiFormatted);
        
        // Format with different types
        boolean isActive = true;
        double score = 95.7;
        String mixedFormat = String.format("Active: %b, Score: %.2f", isActive, score);
        System.out.println("Mixed types: " + mixedFormat);
        
        // Using format specifiers
        String formatted2 = String.format("%-10s | %8.2f | %5b", "Product", 123.456, true);
        System.out.println("With specifiers: " + formatted2);
        
        // Escape characters in format
        String percentFormat = String.format("Progress: %d%%", 75);
        System.out.println("Percent sign: " + percentFormat);
        
        System.out.println();
    }
    
    /**
     * Demonstrates number formatting
     */
    private static void demonstrateNumberFormatting() {
        System.out.println("2. Number Formatting:");
        
        // Integer formatting
        int number = 42;
        System.out.println("Integer formatting:");
        System.out.printf("  Decimal: %d%n", number);
        System.out.printf("  Hexadecimal: %x%n", number);
        System.out.printf("  Octal: %o%n", number);
        System.out.printf("  Binary: %s%n", Integer.toBinaryString(number));
        
        // Floating point formatting
        double pi = 3.14159265359;
        System.out.println("\nFloating point formatting:");
        System.out.printf("  Default: %f%n", pi);
        System.out.printf("  2 decimal places: %.2f%n", pi);
        System.out.printf("  4 decimal places: %.4f%n", pi);
        System.out.printf("  Scientific: %e%n", pi);
        System.out.printf("  Comma separated: %,.2f%n", 1234567.89);
        
        // Padding numbers
        int smallNumber = 7;
        System.out.println("\nNumber padding:");
        System.out.printf("  Zero-padded: %05d%n", smallNumber);
        System.out.printf("  Space-padded: %5d%n", smallNumber);
        System.out.printf("  Left-aligned: %-5d%n", smallNumber);
        System.out.printf("  Right-aligned: %5d%n", smallNumber);
        
        // Grouping digits
        int largeNumber = 1234567;
        System.out.println("\nNumber grouping:");
        System.out.printf("  Grouped: %,d%n", largeNumber);
        System.out.printf("  Grouped with custom: %,d%n", largeNumber);
        
        // Precision and width
        double value = 123.456789;
        System.out.println("\nPrecision and width:");
        System.out.printf("  Width 10, 2 decimal: %10.2f%n", value);
        System.out.printf("  Width 10, 4 decimal: %10.4f%n", value);
        System.out.printf("  Width 10, scientific: %10.4e%n", value);
        
        System.out.println();
    }
    
    /**
     * Demonstrates date and time formatting
     */
    private static void demonstrateDateTimeFormatting() {
        System.out.println("3. Date and Time Formatting:");
        
        // Current date and time
        java.time.LocalDateTime now = java.time.LocalDateTime.now();
        System.out.println("Current date and time: " + now);
        
        // Basic date formatting
        System.out.println("\nDate formatting:");
        System.out.printf("  ISO date: %tF%n", now);
        System.out.printf("  US date: %tD%n", now);
        System.out.printf("  Month name: %tB%n", now);
        System.out.printf("  Day of month: %td%n", now);
        System.out.printf("  Year: %tY%n", now);
        
        // Time formatting
        System.out.println("\nTime formatting:");
        System.out.printf("  24-hour: %tH%n", now);
        System.out.printf("  12-hour: %tI%n", now);
        System.out.printf("  Minutes: %tM%n", now);
        System.out.printf("  Seconds: %tS%n", now);
        System.out.printf("  AM/PM: %tp%n", now);
        
        // Combined date and time
        System.out.println("\nCombined date and time:");
        System.out.printf("  Full: %tc%n", now);
        System.out.printf("  Date and time: %tF %tT%n", now, now);
        System.out.printf("  Custom: %1$td-%2$tm-%4$tY %tH:%tM%n", now, now, now, now);
        
        // Specific date
        java.time.LocalDate specificDate = java.time.LocalDate.of(2023, 12, 25);
        System.out.println("\nSpecific date (2023-12-25):");
        System.out.printf("  Day of week: %tA%n", specificDate);
        System.out.printf("  Week of year: %tW%n", specificDate);
        System.out.printf("  Day of year: %tj%n", specificDate);
        
        // Duration formatting
        java.time.Duration duration = java.time.Duration.ofHours(2).plusMinutes(30);
        System.out.println("\nDuration formatting:");
        System.out.printf("  Hours and minutes: %tH:%tM%n", 
            java.time.LocalDateTime.ofEpochSecond(duration.getSeconds()));
        
        System.out.println();
    }
    
    /**
     * Demonstrates currency and percentage formatting
     */
    private static void demonstrateCurrencyAndPercentageFormatting() {
        System.out.println("4. Currency and Percentage Formatting:");
        
        // Currency formatting
        double price = 1234.56;
        System.out.println("Currency formatting:");
        System.out.printf("  Default: %.2f%n", price);
        System.out.printf("  US currency: $%,.2f%n", price);
        System.out.printf("  Euro currency: €%,.2f%n", price);
        System.out.printf("  British currency: £%,.2f%n", price);
        
        // Different currency formats
        System.out.println("\nDifferent currency formats:");
        java.text.NumberFormat usFormat = java.text.NumberFormat.getCurrencyInstance(java.util.Locale.US);
        java.text.NumberFormat euFormat = java.text.NumberFormat.getCurrencyInstance(java.util.Locale.GERMANY);
        java.text.NumberFormat jpFormat = java.text.NumberFormat.getCurrencyInstance(java.util.Locale.JAPAN);
        
        System.out.println("  US format: " + usFormat.format(price));
        System.out.println("  EU format: " + euFormat.format(price));
        System.out.println("  Japanese format: " + jpFormat.format(price));
        
        // Percentage formatting
        double percentage = 0.7543;
        System.out.println("\nPercentage formatting:");
        System.out.printf("  Default: %.2f%%%n", percentage * 100);
        System.out.printf("  With sign: %+.2f%%%n", percentage * 100);
        System.out.printf("  Padded: %6.2f%%%n", percentage * 100);
        
        // Fraction percentage
        double fraction = 2.0 / 3.0;
        System.out.println("\nFraction percentage:");
        System.out.printf("  Fraction: %.1f%%%n", fraction * 100);
        System.out.printf("  As fraction: %.1f/%.1f%n", 2.0, 3.0);
        
        // Progress bar
        int progress = 65;
        System.out.println("\nProgress bar:");
        System.out.printf("  Progress: [%-20s] %d%%%n", 
            "=".repeat(progress / 5), progress);
        
        System.out.println();
    }
    
    /**
     * Demonstrates padding and alignment
     */
    private static void demonstratePaddingAndAlignment() {
        System.out.println("5. Padding and Alignment:");
        
        String[] items = {"Apple", "Banana", "Orange", "Grape"};
        
        // Left alignment
        System.out.println("Left alignment:");
        for (String item : items) {
            System.out.printf("  %-10s%n", item);
        }
        
        // Right alignment
        System.out.println("\nRight alignment:");
        for (String item : items) {
            System.out.printf("  %10s%n", item);
        }
        
        // Center alignment
        System.out.println("\nCenter alignment:");
        for (String item : items) {
            System.out.printf("  %s%n", centerString(item, 10));
        }
        
        // Custom padding
        System.out.println("\nCustom padding:");
        for (String item : items) {
            System.out.printf("  [%s]%n", padString(item, ' ', 12));
        }
        
        // Table formatting
        System.out.println("\nTable formatting:");
        System.out.printf("  %-10s | %8s | %6s%n", "Item", "Price", "Stock");
        System.out.printf("  %-10s | %8.2f | %6d%n", "Product", 99.99, 50);
        System.out.printf("  %-10s | %8.2f | %6d%n", "Service", 149.99, 25);
        
        // Box drawing
        System.out.println("\nBox drawing:");
        String[] boxItems = {"Item 1", "Item 2", "Item 3"};
        for (String item : boxItems) {
            System.out.println("  +------------------+");
            System.out.printf("  | %-14s |%n", item);
        }
        System.out.println("  +------------------+");
        
        // Column headers
        System.out.println("\nColumn headers:");
        System.out.printf("  %-20s | %-10s | %-8s%n", "Description", "Price", "Quantity");
        System.out.println("  %-20s | %-10s | %-8s%n", "--------------------", "----------", "--------");
        System.out.printf("  %-20s | %-10.2f | %-8d%n", "Premium Product", 299.99, 100);
        System.out.printf("  %-20s | %-10.2f | %-8d%n", "Standard Product", 99.99, 500);
        
        System.out.println();
    }
    
    /**
     * Demonstrates custom formatting patterns
     */
    private static void demonstrateCustomFormatting() {
        System.out.println("6. Custom Formatting Patterns:");
        
        // File size formatting
        long fileSize = 123456789;
        System.out.println("File size formatting:");
        System.out.printf("  Bytes: %,d%n", fileSize);
        System.out.printf("  KB: %,.2f%n", fileSize / 1024.0);
        System.out.printf("  MB: %,.2f%n", fileSize / (1024.0 * 1024.0));
        System.out.printf("  GB: %.2f%n", fileSize / (1024.0 * 1024.0 * 1024.0));
        
        // Phone number formatting
        String phoneNumber = "1234567890";
        System.out.println("\nPhone number formatting:");
        System.out.printf("  US format: (%s) %s-%s%n", 
            phoneNumber.substring(0, 3), 
            phoneNumber.substring(3, 6), 
            phoneNumber.substring(6));
        System.out.printf("  International: +%s %s %s %s%n", 
            "1", phoneNumber.substring(0, 3), 
            phoneNumber.substring(3, 6), 
            phoneNumber.substring(6));
        
        // Credit card formatting
        String cardNumber = "1234567890123456";
        System.out.println("\nCredit card formatting:");
        System.out.printf("  Hidden: ****-****-****-%s%n", cardNumber.substring(12));
        System.out.printf("  Grouped: %s-%s-%s-%s%n", 
            cardNumber.substring(0, 4), 
            cardNumber.substring(4, 8), 
            cardNumber.substring(8, 12), 
            cardNumber.substring(12));
        
        // Social security number
        String ssn = "123456789";
        System.out.println("\nSSN formatting:");
        System.out.printf("  Format: %s-%s-%s%n", 
            ssn.substring(0, 3), ssn.substring(3, 5), ssn.substring(5));
        
        // Binary representation
        int number = 255;
        System.out.println("\nBinary representation:");
        System.out.printf("  Decimal: %d%n", number);
        System.out.printf("  Binary: %s%n", Integer.toBinaryString(number));
        System.out.printf("  Hex: 0x%08X%n", number);
        System.out.printf("  Octal: 0%03o%n", number);
        
        // Memory address
        int address = 0x7FFF1234;
        System.out.println("\nMemory address:");
        System.out.printf("  Hex: 0x%08X%n", address);
        System.out.printf("  Segments: 0x%04X:0x%04X%n", 
            (address >> 16) & 0xFFFF, address & 0xFFFF);
        
        System.out.println();
    }
    
    /**
     * Demonstrates locale-specific formatting
     */
    private static void demonstrateLocaleSpecificFormatting() {
        System.out.println("7. Locale-Specific Formatting:");
        
        double amount = 1234.56;
        java.time.LocalDate date = java.time.LocalDate.of(2023, 12, 25);
        
        // Different locales for currency
        System.out.println("Currency in different locales:");
        java.text.NumberFormat usCurrency = java.text.NumberFormat.getCurrencyInstance(java.util.Locale.US);
        java.text.NumberFormat euCurrency = java.text.NumberFormat.getCurrencyInstance(java.util.Locale.GERMANY);
        java.text.NumberFormat jpCurrency = java.text.NumberFormat.getCurrencyInstance(java.util.Locale.JAPAN);
        java.text.NumberFormat ukCurrency = java.text.NumberFormat.getCurrencyInstance(java.util.Locale.UK);
        
        System.out.printf("  US: %s%n", usCurrency.format(amount));
        System.out.printf("  EU: %s%n", euCurrency.format(amount));
        System.out.printf("  Japan: %s%n", jpCurrency.format(amount));
        System.out.printf("  UK: %s%n", ukCurrency.format(amount));
        
        // Different locales for date
        System.out.println("\nDate in different locales:");
        java.text.DateFormat usDate = java.text.DateFormat.getDateInstance(java.text.DateFormat.FULL, java.util.Locale.US);
        java.text.DateFormat frDate = java.text.DateFormat.getDateInstance(java.text.DateFormat.FULL, java.util.Locale.FRANCE);
        java.text.DateFormat deDate = java.text.DateFormat.getDateInstance(java.text.DateFormat.FULL, java.util.Locale.GERMANY);
        
        System.out.printf("  US: %s%n", usDate.format(date));
        System.out.printf("  France: %s%n", frDate.format(date));
        System.out.printf("  Germany: %s%n", deDate.format(date));
        
        // Number formatting with locale
        java.text.NumberFormat usNumber = java.text.NumberFormat.getNumberInstance(java.util.Locale.US);
        java.text.NumberFormat frNumber = java.text.NumberFormat.getNumberInstance(java.util.Locale.FRANCE);
        
        System.out.println("\nNumber formatting:");
        System.out.printf("  US: %s%n", usNumber.format(amount));
        System.out.printf("  France: %s%n", frNumber.format(amount));
        
        // Custom locale patterns
        System.out.println("\nCustom locale patterns:");
        java.util.Locale customLocale = new java.util.Locale("en", "US");
        java.text.NumberFormat customCurrency = java.text.NumberFormat.getCurrencyInstance(customLocale);
        
        System.out.printf("  Custom locale currency: %s%n", customCurrency.format(amount));
        
        // RTL (Right-to-Left) consideration
        System.out.println("\nRTL considerations:");
        String rtlText = "مرحبا"; // Arabic "Hello"
        System.out.printf("  RTL text: %s%n", rtlText);
        System.out.printf("  Length: %d%n", rtlText.length());
        
        System.out.println();
    }
    
    /**
     * Demonstrates parsing strings to numbers
     */
    private static void demonstrateParsing() {
        System.out.println("8. Parsing Strings to Numbers:");
        
        // Integer parsing
        String intString = "42";
        try {
            int parsedInt = Integer.parseInt(intString);
            System.out.println("Integer parsing:");
            System.out.println("  String: " + intString);
            System.out.println("  Parsed: " + parsedInt);
        } catch (NumberFormatException e) {
            System.out.println("  Error: " + e.getMessage());
        }
        
        // Parsing with radix
        String hexString = "FF";
        try {
            int hexValue = Integer.parseInt(hexString, 16);
            System.out.println("\nHexadecimal parsing:");
            System.out.println("  String: " + hexString);
            System.out.println("  Parsed: " + hexValue);
        } catch (NumberFormatException e) {
            System.out.println("  Error: " + e.getMessage());
        }
        
        // Double parsing
        String doubleString = "3.14159";
        try {
            double parsedDouble = Double.parseDouble(doubleString);
            System.out.println("\nDouble parsing:");
            System.out.println("  String: " + doubleString);
            System.out.println("  Parsed: " + parsedDouble);
        } catch (NumberFormatException e) {
            System.out.println("  Error: " + e.getMessage());
        }
        
        // Safe parsing
        String[] numberStrings = {"42", "3.14", "invalid", "123.456"};
        System.out.println("\nSafe parsing:");
        for (String str : numberStrings) {
            try {
                double value = Double.parseDouble(str);
                System.out.println("  " + str + " -> " + value);
            } catch (NumberFormatException e) {
                System.out.println("  " + str + " -> Error: " + e.getMessage());
            }
        }
        
        // Parsing with NumberFormat
        String percentString = "75%";
        try {
            java.text.NumberFormat percentFormat = java.text.NumberFormat.getPercentInstance();
            Number percentValue = percentFormat.parse(percentString);
            System.out.println("\nPercent parsing:");
            System.out.println("  String: " + percentString);
            System.out.println("  Parsed: " + percentValue.doubleValue() / 100.0);
        } catch (java.text.ParseException e) {
            System.out.println("  Error: " + e.getMessage());
        }
        
        // Currency parsing
        String currencyString = "$1,234.56";
        try {
            java.text.NumberFormat currencyFormat = java.text.NumberFormat.getCurrencyInstance(java.util.Locale.US);
            Number currencyValue = currencyFormat.parse(currencyString);
            System.out.println("\nCurrency parsing:");
            System.out.println("  String: " + currencyString);
            System.out.println("  Parsed: " + currencyValue.doubleValue());
        } catch (java.text.ParseException e) {
            System.out.println("  Error: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates advanced formatting techniques
     */
    private static void demonstrateAdvancedFormatting() {
        System.out.println("9. Advanced Formatting Techniques:");
        
        // Conditional formatting
        int score = 85;
        String grade = score >= 90 ? "A" : score >= 80 ? "B" : score >= 70 ? "C" : score >= 60 ? "D" : "F";
        System.out.println("Conditional formatting:");
        System.out.printf("  Score %d -> Grade %s%n", score, grade);
        
        // Nested formatting
        String name = "Alice";
        int age = 25;
        double gpa = 3.8;
        String nestedFormat = String.format("Student: %s (Age: %d, GPA: %.1f)", name, age, gpa);
        System.out.println("Nested formatting:");
        System.out.println("  " + nestedFormat);
        
        // Reusable format templates
        String[] names = {"Alice", "Bob", "Charlie"};
        int[] ages = {25, 30, 35};
        
        System.out.println("\nReusable templates:");
        for (int i = 0; i < names.length; i++) {
            String formatted = String.format("Name: %-10s | Age: %3d", names[i], ages[i]);
            System.out.println("  " + formatted);
        }
        
        // Dynamic formatting
        java.util.Map<String, Object> data = new java.util.HashMap<>();
        data.put("name", "Product");
        data.put("price", 99.99);
        data.put("stock", 50);
        
        String dynamicFormat = String.format("%s: %-10s | Price: $%8.2f | Stock: %d", 
            data.get("name"), data.get("price"), data.get("stock"));
        System.out.println("Dynamic formatting:");
        System.out.println("  " + dynamicFormat);
        
        // Format with validation
        int[] validScores = {85, 92, 78, 95};
        int[] invalidScores = {150, -5, 105, -10};
        
        System.out.println("\nFormatting with validation:");
        System.out.println("Valid scores:");
        for (int score : validScores) {
            String status = score >= 90 ? "Excellent" : score >= 80 ? "Good" : score >= 70 ? "Average" : "Needs Improvement";
            System.out.printf("  Score %3d -> %s%n", score, status);
        }
        
        System.out.println("Invalid scores:");
        for (int score : invalidScores) {
            String status = score > 100 ? "Too High" : score < 0 ? "Too Low" : "Invalid";
            System.out.printf("  Score %3d -> %s%n", score, status);
        }
        
        // Color coding (ANSI escape codes)
        String[] logLevels = {"ERROR", "WARN", "INFO", "DEBUG"};
        String[] colors = {"\u001B[31m", "\u001B[33m", "\u001B[32m", "\u001B[36m"};
        
        System.out.println("\nColor coding:");
        for (int i = 0; i < logLevels.length; i++) {
            System.out.println(colors[i] + logLevels[i] + "\u001B[0m");
        }
        
        // Progress indicators
        int progress = 65;
        System.out.println("\nProgress indicators:");
        System.out.printf("  Bar: [%-20s] %d%%%n", "█".repeat(progress / 5), progress);
        System.out.printf("  Dots: [%-20s] %d%%%n", "•".repeat(progress / 5), progress);
        System.out.printf("  Mixed: [%-20s] %d%%%n", 
            "█".repeat(progress / 10) + "░".repeat((20 - progress / 10)), progress);
        
        System.out.println();
    }
    
    // Helper methods
    
    /**
     * Center string in specified width
     */
    private static String centerString(String str, int width) {
        if (str.length() >= width) {
            return str;
        }
        
        int padding = width - str.length();
        int leftPadding = padding / 2;
        int rightPadding = padding - leftPadding;
        
        return String.format("%s%s%s", 
            " ".repeat(leftPadding), str, " ".repeat(rightPadding));
    }
    
    /**
     * Pad string with specified character
     */
    private static String padString(String str, char padChar, int totalLength) {
        if (str.length() >= totalLength) {
            return str;
        }
        
        int paddingLength = totalLength - str.length();
        return str + String.valueOf(padChar).repeat(paddingLength);
    }
    
    /**
     * Format file size with appropriate unit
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
     * Create progress bar
     */
    private static String createProgressBar(int progress, int total, char fillChar) {
        int barWidth = 20;
        int filled = (int) ((double) progress / total * barWidth);
        return String.format("[%s%s] %d%%", 
            String.valueOf(fillChar).repeat(filled), 
            " ".repeat(barWidth - filled), 
            (int) ((double) progress / total * 100));
    }
    
    /**
     * Format number with color coding
     */
    private static String formatNumberWithColor(int number) {
        String color;
        if (number >= 90) {
            color = "\u001B[32m"; // Green
        } else if (number >= 70) {
            color = "\u001B[33m"; // Yellow
        } else {
            color = "\u001B[31m"; // Red
        }
        return color + number + "\u001B[0m";
    }
    
    /**
     * Format table row
     */
    private static String formatTableRow(String... columns) {
        StringBuilder row = new StringBuilder("  |");
        for (String column : columns) {
            row.append(String.format(" %-15s |", column));
        }
        return row.toString();
    }
    
    /**
     * Create table header
     */
    private static String createTableHeader(String... headers) {
        StringBuilder header = new StringBuilder("  |");
        for (String header : headers) {
            header.append(String.format(" %-15s |", header));
        }
        header.append("\n");
        header.append("  " + "-".repeat(headers.length * 17));
        return header.toString();
    }
}
