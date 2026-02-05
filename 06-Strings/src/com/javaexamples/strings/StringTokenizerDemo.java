package com.javaexamples.strings;

/**
 * StringTokenizerDemo - Demonstrates StringTokenizer usage in Java
 * 
 * This program shows:
 * - Basic tokenization with StringTokenizer
 * - StringTokenizer with different delimiters
 * - StringTokenizer vs String.split()
 * - Custom tokenization patterns
 * - CSV parsing with StringTokenizer
 * - File parsing examples
 * - Performance comparison
 * - Modern alternatives (String.split, regex)
 * - Best practices and when to use
 * 
 * @author Java Examples
 * @version 1.0
 * @since 1.0
 */
public class StringTokenizerDemo {
    
    /**
     * Main method to demonstrate StringTokenizer
     * 
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        System.out.println("=== StringTokenizer Demonstration ===\n");
        
        // Demonstrate basic tokenization
        demonstrateBasicTokenization();
        
        // Show different delimiters
        demonstrateDifferentDelimiters();
        
        // Compare with String.split()
        demonstrateComparisonWithSplit();
        
        // Show CSV parsing
        demonstrateCSVParsing();
        
        // Show custom tokenization
        demonstrateCustomTokenization();
        
        // Performance comparison
        demonstratePerformanceComparison();
        
        // Modern alternatives
        demonstrateModernAlternatives();
        
        // Best practices
        demonstrateBestPractices();
    }
    
    /**
     * Demonstrates basic StringTokenizer usage
     */
    private static void demonstrateBasicTokenization() {
        System.out.println("1. Basic StringTokenizer Usage:");
        
        String text = "Java,Programming,Language,Tutorial";
        System.out.println("Original text: " + text);
        
        // Default delimiter (whitespace)
        java.util.StringTokenizer st1 = new java.util.StringTokenizer(text);
        System.out.println("\nDefault delimiter (whitespace):");
        while (st1.hasMoreTokens()) {
            System.out.println("  Token: '" + st1.nextToken() + "'");
        }
        
        // Custom delimiter (comma)
        java.util.StringTokenizer st2 = new java.util StringTokenizer(text, ",");
        System.out.println("\nComma delimiter:");
        while (st2.hasMoreTokens()) {
            System.out.println("  Token: '" + st2.nextToken() + "'");
        }
        
        // Multiple delimiters
        java.util.StringTokenizer st3 = new java.util.StringTokenizer(text, ",;");
        System.out.println("\nMultiple delimiters (comma and semicolon):");
        while (st3.hasMoreTokens()) {
            System.out.println("  Token: '" + st3.nextToken() + "'");
        }
        
        // Return delimiters
        java.util.StringTokenizer st4 = new java.util.StringTokenizer(text, ",");
        String[] delimiters = st4.getTokenArray();
        System.out.println("\nDelimiters array:");
        System.out.println("  " + java.util.Arrays.toString(delimiters));
        
        // Count tokens
        java.util.StringTokenizer st5 = new java.util.StringTokenizer(text, ",");
        int count = st5.countTokens();
        System.out.println("\nToken count: " + count);
        
        // Has more tokens
        java.util.StringTokenizer st6 = new java.util.StringTokenizer(text, ",");
        System.out.println("\nHas more tokens check:");
        while (st6.hasMoreTokens()) {
            System.out.println("  Has more: " + st6.hasMoreTokens());
            if (st6.hasMoreTokens()) {
                System.out.println("  Next token: '" + st6.nextToken() + "'");
            }
        }
        
        // Next token without advancing
        java.util.StringTokenizer st7 = new java.util.StringTokenizer(text, ",");
        System.out.println("\nNext token without advancing:");
        System.out.println("  Next token: '" + st7.nextToken() + "'");
        System.out.println("  Has more: " + st7.hasMoreTokens());
        
        // Reset tokenizer
        java.util.StringTokenizer st8 = new java.util.StringTokenizer(text, ",");
        System.out.println("\nAfter consuming some tokens:");
        while (st8.hasMoreTokens()) {
            System.out.println("  Token: '" + st8.nextToken() + "'");
            if (st8.countTokens() == 2) {
                break; // Stop after 2 tokens
            }
        }
        
        st8.reset(); // Reset to start
        System.out.println("\nAfter reset:");
        while (st8.hasMoreTokens()) {
            System.out.println("  Token: '" + st8.nextToken() + "'");
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates StringTokenizer with different delimiters
     */
    private static void demonstrateDifferentDelimiters() {
        System.out.println("2. Different Delimiters:");
        
        // Multiple character delimiters
        String text1 = "apple,orange;banana;grape";
        java.util.StringTokenizer st1 = new java.util.StringTokenizer(text1, ",;");
        System.out.println("Multiple character delimiters:");
        while (st1.hasMoreTokens()) {
            System.out.println("  Token: '" + st1.nextToken() + "'");
        }
        
        // String delimiter
        String text2 = "one|two|three|four";
        java.util.StringTokenizer st2 = new java.util.StringTokenizer(text2, "|");
        System.out.println("\nString delimiter:");
        while (st2.hasMoreTokens()) {
            System.out.println("  Token: '" + st2.nextToken() + "'");
        }
        
        // Whitespace and tab delimiters
        String text3 = "item1\titem2\titem3";
        java.util.StringTokenizer st3 = new java.util.StringTokenizer(text3, "\t");
        System.out.println("\nTab delimiter:");
        while (st3.hasMoreTokens()) {
            System.out.println("  Token: '" + st3.nextToken() + "'");
        }
        
        // Custom delimiter set
        String text4 = "param1=value1;param2=value2;param3=value3";
        java.util.StringTokenizer st4 = new java.util.StringTokenizer(text4, "=;");
        System.out.println("\nCustom delimiter set (=;):");
        while (st4.hasMoreTokens()) {
            System.out.println("  Token: '" + st4.nextToken() + "'");
        }
        
        // Complex delimiter
        String text5 = "name=John&age=25&city=New York";
        java.util.StringTokenizer st5 = new java.util.StringTokenizer(text5, "&");
        System.out.println("\nComplex delimiter (&):");
        while (st5.hasMoreTokens()) {
            String token = st5.nextToken();
            System.out.println("  Token: '" + token + "'");
            if (token.contains("=")) {
                String[] parts = token.split("=", 2);
                System.out.println("    Key: '" + parts[0] + "', Value: '" + parts[1] + "'");
            }
        }
        
        System.out.println();
    }
    
    /**
     * Compares StringTokenizer with String.split()
     */
    private static void demonstrateComparisonWithSplit() {
        System.out.println("3. StringTokenizer vs String.split():");
        
        String text = "Java,Programming,Language,Tutorial";
        System.out.println("Text: " + text);
        
        // StringTokenizer approach
        java.util.StringTokenizer st = new java.util.text.StringTokenizer(text, ",");
        System.out.println("StringTokenizer:");
        java.util.List<String> stTokens = new java.util.ArrayList<>();
        while (st.hasMoreTokens()) {
            stTokens.add(st.nextToken());
        }
        System.out.println("  Tokens: " + stTokens);
        
        // String.split() approach
        String[] splitTokens = text.split(",");
        System.out.println("String.split():");
        System.out.println("  Tokens: " + java.util.Arrays.toString(splitTokens));
        
        // Performance comparison
        int iterations = 10000;
        
        long startTime = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            java.util.StringTokenizer tempST = new java.util.StringTokenizer(text, ",");
            while (tempST.hasMoreTokens()) {
                tempST.nextToken();
            }
        }
        long stTime = System.nanoTime() - startTime;
        
        startTime = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            text.split(",");
        }
        long splitTime = System.nanoTime() - startTime;
        
        System.out.println("\nPerformance comparison (" + iterations + " iterations):");
        System.out.println("  StringTokenizer: " + stTime + " ns");
        System.out.println("  String.split(): " + splitTime + " ns");
        System.out.println("  Performance difference: " + String.format("%.1fx", (double) splitTime / stTime));
        
        // Feature differences
        System.out.println("\nFeature differences:");
        System.out.println("  StringTokenizer:");
        System.out.println("    - Returns tokens in order");
        System.out.println("    - Can return delimiters");
        System.out.println("    - Count tokens without iterating");
        System.out.println("    - Legacy class (deprecated in Java 1.1)");
        
        System.out.println("  String.split():");
        System.out.println("    - Returns array of strings");
        System.out.println("    - Uses regular expressions");
        System.out.println("    - More flexible");
        System.out.println("    - Better performance for simple cases");
        System.out.println("    - Thread-safe");
        
        System.out.println();
    }
    
    /**
     * Demonstrates CSV parsing with StringTokenizer
     */
    private static void demonstrateCSVParsing() {
        System.out.println("4. CSV Parsing with StringTokenizer:");
        
        String csvData = "Name,Age,City,Country\nAlice,25,New York,USA\nBob,30,London,UK\nCharlie,35,Paris,France";
        System.out.println("CSV data:");
        System.out.println(csvData);
        
        // Parse CSV with StringTokenizer
        java.util.StringTokenizer csv = new java.util.StringTokenizer(csvData, "\n,");
        System.out.println("Parsed CSV:");
        
        int recordCount = 0;
        while (csv.hasMoreTokens()) {
            String line = csv.nextToken();
            java.util.StringTokenizer lineParser = new java.util.StringTokenizer(line, ",");
            
            System.out.println("Record " + (++recordCount) + ":");
            System.out.println("  Raw line: " + line);
            
            java.util.List<String> fields = new java.util.ArrayList<>();
            while (lineParser.hasMoreTokens()) {
                fields.add(lineParser.nextToken());
            }
            
            System.out.println("  Fields: " + fields);
            System.out.println("  Name: " + fields.get(0));
            System.out.println("  Age: " + fields.get(1));
            System.out.println("  City: " + fields.get(2));
            System.out.println("  Country: " + fields.get(3));
        }
        
        // Parse CSV with quoted fields
        String quotedCsv = "Name,\"John Doe\",Age,30,City,\"New York\"";
        System.out.println("\nQuoted CSV:");
        System.out.println(quotedCsv);
        
        java.util.StringTokenizer quotedParser = new java.util.StringTokenizer(quotedCsv, ",");
        System.out.println("Parsed quoted CSV:");
        
        while (quotedParser.hasMoreTokens()) {
            System.out.println("  Token: '" + quotedParser.nextToken() + "'");
        }
        
        // Parse CSV with mixed delimiters
        String mixedCsv = "Name;Age;City,Country\nAlice;25;Boston;USA;Bob;30;London;UK";
        System.out.println("\nMixed delimiters (; and \\n):");
        System.out.println(mixedCsv);
        
        java.util.StringTokenizer mixedParser = new java.util.StringTokenizer(mixedCsv, ";,\n");
        System.out.println("Parsed mixed CSV:");
        
        int mixedRecordCount = 0;
        while (mixedParser.hasMoreTokens()) {
            String token = mixedParser.nextToken();
            if (token.contains(";")) {
                // New line
                mixedRecordCount++;
                System.out.println("Record " + mixedRecordCount + ": " + token);
            } else {
                System.out.println("  Field: " + token);
            }
        }
        
        // Handle empty fields
        String emptyFieldsCsv = "Name,,Age,,City";
        System.out.println("\nEmpty fields:");
        System.out.println(emptyFieldsCsv);
        
        java.util.StringTokenizer emptyParser = new java.util.StringTokenizer(emptyFieldsCsv, ",");
        
        System.out.println("Parsed empty fields:");
        while (emptyParser.hasMoreTokens()) {
            String token = emptyParser.nextToken();
            System.out.println("  Field " + (emptyParser.countTokens() + 1) + ": '" + token + "'");
            if (token.trim().isEmpty()) {
                System.out.println("    (empty)");
            }
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates custom tokenization patterns
     */
    private static void demonstrateCustomTokenization() {
        System.out.println("5. Custom Tokenization Patterns:");
        
        // Parse key-value pairs
        String kvData = "name=John&age=25&city=New York";
        System.out.println("Key-value data: " + kvData);
        
        java.util.StringTokenizer kvParser = new java.util.StringTokenizer(kvData, "&");
        System.out.println("Parsed key-value pairs:");
        
        java.util.Map<String, String> kvMap = new java.util.HashMap<>();
        while (kvParser.hasMoreTokens()) {
            String token = kvParser.nextToken();
            if (token.contains("=")) {
                String[] parts = token.split("=", 2);
                kvMap.put(parts[0], parts[1]);
            }
        }
        
        for (java.util.Map.Entry<String, String> entry : kvMap.entrySet()) {
            System.out.println("  " + entry.getKey() + " = " + entry.getValue());
        }
        
        // Parse URL parameters
        String urlData = "name=Alice&age=25&city=New York&country=USA";
        System.out.println("URL parameters: " + urlData);
        
        java.util.StringTokenizer urlParser = new java.util.StringTokenizer(urlData, "&");
        System.out.println("Parsed URL parameters:");
        
        while (urlParser.hasMoreTokens()) {
            String param = urlParser.nextToken();
            System.out.println("  " + param);
        }
        
        // Parse log entries
        String logData = "INFO:Application started\nWARN:Low memory\nERROR:Connection failed";
        System.out.println("Log entries:");
        
        java.util.StringTokenizer logParser = new java.util.StringTokenizer(logData, "\n");
        System.out.println("Parsed log entries:");
        
        while (logParser.hasMoreTokens()) {
            String entry = logParser.nextToken();
            System.out.println("  " + entry);
        }
        
        // Parse configuration file
        String configData = "server.port=8080\nserver.host=localhost\ndebug=true\nmax.connections=100";
        System.out.println("Configuration data:");
        System.out.println(configData);
        
        java.util.StringTokenizer configParser = new java.util.StringTokenizer(configData, "\n");
        System.out.println("Parsed configuration:");
        
        java.util.Map<String, String> configMap = new java.util.HashMap<>();
        while (configParser.hasMoreTokens()) {
            String line = configParser.nextToken();
            if (line.contains("=")) {
                String[] parts = line.split("=", 2);
                configMap.put(parts[0], parts[1]);
            }
        }
        
        for (java.util.Map.Entry<String, String> entry : configMap.entrySet()) {
            System.out.println("  " + entry.getKey() + " = " + entry.getValue());
        }
        
        // Parse path components
        String path = "/usr/local/bin/java";
        System.out.println("Path components:");
        
        java.util.StringTokenizer pathParser = new java.util.StringTokenizer(path, "/");
        System.out.println("Parsed path:");
        
        while (pathParser.hasMoreTokens()) {
            System.out.println("  " + pathParser.nextToken());
        }
        
        // Parse command line arguments
        String commandLine = "java -jar app.jar --option1 value1 --option2 value2";
        System.out.println("Command line:");
        System.out.println(commandLine);
        
        java.util.StringTokenizer cmdParser = new java.util.StringTokenizer(commandLine);
        System.out.println("Parsed arguments:");
        
        java.util.List<String> argsList = new java.util.ArrayList<>();
        while (cmdParser.hasMoreTokens()) {
            argsList.add(cmdParser.nextToken());
        }
        
        for (int i = 0; i < argsList.size(); i++) {
            System.out.println("  Arg " + (i + 1) + ": " + argsList.get(i));
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates performance comparison
     */
    private static void demonstratePerformanceComparison() {
        System.out.println("6. Performance Comparison:");
        
        String text = "word1,word2,word3,word4,word5";
        int iterations = 10000;
        
        // StringTokenizer performance
        long startTime = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            java.util.StringTokenizer st = new java.util.StringTokenizer(text);
            while (st.hasMoreTokens()) {
                st.nextToken();
            }
        }
        long stTime = System.nanoTime() - startTime;
        
        // String.split() performance
        startTime = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            text.split(",");
        }
        long splitTime = System.nanoTime() - startTime;
        
        // Scanner performance
        startTime = System.nanoTime();
        java.util.Scanner scanner = new java.util.Scanner(text);
        scanner.useDelimiter(",");
        while (scanner.hasNext()) {
            scanner.next();
        }
        scanner.close();
        long scannerTime = System.nanoTime() - startTime;
        
        // Pattern.splitAsStream performance (Java 8+)
        startTime = System.nanoTime();
        long streamTime = 0;
        for (int i = 0; i < iterations; i++) {
            java.util.Arrays.stream(text.split(",")).count();
        }
        streamTime = System.nanoTime() - startTime;
        
        // Manual split
        startTime = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            text.split(",");
        }
        long manualSplitTime = System.nanoTime() - startTime;
        
        System.out.println("Performance comparison (" + iterations + " iterations):");
        System.out.println("  StringTokenizer: " + stTime + " ns");
        System.out.println("  String.split(): " + splitTime + " ns");
        System.out.println("  Scanner: " + scannerTime + " ns");
        System.out.println("  Stream API: " + streamTime + " ns");
        System.out.println("  Manual split: " + manualSplitTime + " ns");
        
        System.out.println("\nRelative performance (StringTokenizer = 1.0x):");
        System.out.println("  String.split(): " + String.format("%.1fx", (double) splitTime / stTime));
        System.out.println("  Scanner: " + String.format("%.1fx", (double) scannerTime / stTime));
        System.out.println("  Stream API: " + String.format("%.1fx", (double) streamTime / stTime));
        System.out.println("  Manual split: " + String.format("%.1fx", (double) manualSplitTime / stTime));
        
        System.out.println();
    }
    
    /**
     * Demonstrates modern alternatives to StringTokenizer
     */
    private static void demonstrateModernAlternatives() {
        System.out.println("7. Modern Alternatives:");
        
        String text = "Java,Programming,Language,Tutorial";
        System.out.println("Text: " + text);
        
        // String.split() with regex
        System.out.println("String.split() with regex:");
        String[] words = text.split("\\s+");
        System.out.println("  Words: " + java.util.Arrays.toString(words));
        
        // Pattern.splitAsStream (Java 8+)
        System.out.println("\nPattern.splitAsStream (Java 8+):");
        java.util.Arrays.stream(text.split("\\s+")).forEach(System.out::println);
        
        // Scanner with delimiter
        System.out.println("\nScanner with delimiter:");
        java.util.Scanner scanner = new java.util.Scanner(text);
        scanner.useDelimiter(",");
        while (scanner.hasNext()) {
            System.out.println("  Token: " + scanner.next());
        }
        scanner.close();
        
        // Split with limit
        System.out.println("\nSplit with limit:");
        String[] limited = text.split(",", 3);
        System.out.println("  First 3 tokens: " + java.util.Arrays.toString(java.util.Arrays.copyOf(limited, 3)));
        System.out.println("  Remaining: " + java.util.Arrays.toString(java.util.Arrays.copyOfRange(limited, 3, limited.length)));
        
        // Split with multiple delimiters
        System.out.println("\nSplit with multiple delimiters:");
        String[] multiDelimited = text.split("[,;]+");
        System.out.println("  Tokens: " + java.util.Arrays.toString(multiDelimited));
        
        // Regex for complex patterns
        System.out.println("\nRegex for complex patterns:");
        String complexText = "item1, item2; item3; item4";
        java.util.regex.Pattern pattern = java.util.regex.compile("item(\\d+)");
        java.util.regex.Matcher matcher = pattern.matcher(complexText);
        
        System.out.println("  Items with numbers:");
        while (matcher.find()) {
            System.out.println("  " + matcher.group());
        }
        
        // Split with capture groups
        String dataText = "name=John age=25 city=New York";
        java.util.regex.Pattern dataPattern = java.util.regex.compile("(\\w+)=(\\d+)");
        java.util.regex.Matcher dataMatcher = dataPattern.matcher(dataText);
        
        System.out.println("\nSplit with capture groups:");
        while (dataMatcher.find()) {
            System.out.println("  Key: " + dataMatcher.group(1) + ", Value: " + dataMatcher.group(2));
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates best practices
     */
    private static void demonstrateBestPractices() {
        System.out.println("8. Best Practices:");
        
        System.out.println("When to use StringTokenizer:");
        System.out.println("  Legacy code maintenance");
        System.out.println("  Simple tokenization needs");
        System.out.println("  Fixed delimiter requirements");
        System.out.println("  No regular expression support");
        
        System.out.println("\nWhen to use alternatives:");
        System.out.println("  New code development");
        System.out.println("  Regular expression support");
        System        System.out.println("  Better performance for simple cases");
        System.out.println("  More flexible and powerful");
        System.out.println("  Thread-safe options available");
        
        System.out.println("\nGeneral recommendations:");
        System.out.println("  Use String.split() for new code");
        System.out.println("  Use regex patterns for complex parsing");
        System.out.println("  Use Scanner for interactive input");
        System.out.println("  Consider third-party libraries for complex CSV/JSON parsing");
        
        System.out.println("\nStringTokenizer limitations:");
        System.out.println("  Cannot handle quoted fields");
        System.out.println("  Limited to single-character delimiters");
        System.out.println("  No regular expression support");
        System.out.println("  Legacy class (deprecated)");
        System.out.println("  Performance issues with large data");
        
        System.out.println("\nMigration path:");
        System.out.println("  StringTokenizer -> String.split()");
        System.out.println("  StringTokenizer -> Pattern.compile().splitAsStream()");
        System.out.println("  StringTokenizer -> Scanner");
        System.out.println("  StringTokenizer -> Third-party libraries (OpenCSV, Jackson, Gson)");
        
        System.out.println();
    }
    
    // Helper methods
    
    /**
     * Parse CSV line and return as array
     */
    private static String[] parseCsvLine(String line) {
        java.util.StringTokenizer st = new java.util.StringTokenizer(line, ",");
        String[] tokens = new String[st.countTokens()];
        int i = 0;
        while (st.hasMoreTokens()) {
            tokens[i++] = st.nextToken();
        }
        return tokens;
    }
    
    /**
     * Parse key-value pairs from string
     */
    private static java.util.Map<String, String> parseKeyValuePairs(String data, String delimiter) {
        java.util.Map<String, String> map = new java.util.HashMap<>();
        java.util.StringTokenizer st = new java.util.StringTokenizer(data, delimiter);
        
        while (st.hasMoreTokens()) {
            String token = st.nextToken();
            if (token.contains("=")) {
                String[] parts = token.split("=", 2);
                if (parts.length == 2) {
                    map.put(parts[0], parts[1]);
                }
            }
        }
        
        return map;
    }
    
    /**
     * Parse URL parameters from query string
     */
    private static java.util.Map<String, String> parseUrlParameters(String url) {
        java.util.Map<String, String> params = new java.util.LinkedHashMap<>();
        
        if (url.contains("?")) {
            String queryString = url.substring(url.indexOf('?') + 1);
            java.util.StringTokenizer st = new java.util.StringTokenizer(queryString, "&");
            
            while (st.hasMoreTokens()) {
                String param = st.nextToken();
                if (param.contains("=")) {
                    String[] parts = param.split("=", 2);
                    if (parts.length == 2) {
                        params.put(parts[0], parts[1]);
                    }
                } else {
                    params.put(param, "true");
                }
            }
        }
        
        return params;
    }
    
    /**
     * Create CSV from 2D array
     */
    private static String createCsvFrom2DArray(String[][] data) {
        StringBuilder csv = new StringBuilder();
        
        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                if (j > 0) csv.append(",");
                csv.append("\"").append(data[i][j]).append("\"");
            }
            csv.append("\n");
        }
        
        return csv.toString();
    }
    
    /**
     * Validate and escape CSV field
     */
    private static String escapeCsvField(String field) {
        if (field == null) return "";
        
        // Check if field needs quoting
        boolean needsQuotes = field.contains(",") || field.contains("\"") || 
                             field.contains("\n") || field.contains("\r");
        
        if (needsQuotes) {
            return "\"" + field.replace("\"", "\"\"") + "\"";
        } else {
            return field;
        }
    }
    
    /**
     * Create CSV line from fields
     */
    private static String createCsvLine(String[] fields) {
        StringBuilder line = new StringBuilder();
        
        for (int i = 0; i < fields.length; i++) {
            if (i > 0) line.append(",");
            line.append(escapeCsvField(fields[i]));
        }
        
        return line.toString();
    }
    
    /**
     * Count tokens in string
     */
    private static int countTokens(String text, String delimiter) {
        if (text == null || text.isEmpty()) {
            return 0;
        }
        
        java.util.StringTokenizer st = new java.util.StringTokenizer(text, delimiter);
        int count = 0;
        while (st.hasMoreTokens()) {
            st.nextToken();
            count++;
        }
        
        return count;
    }
    
    /**
     * Get tokens as list
     */
    private static java.util.List<String> getTokensAsList(String text, String delimiter) {
        java.util.List<String> tokens = new java.util.ArrayList<>();
        java.util.StringTokenizer st = new java.util.StringTokenizer(text, delimiter);
        
        while (st.hasMoreTokens()) {
            tokens.add(st.nextToken());
        }
        
        return tokens;
    }
    
    /**
     * Get tokens as array
     */
    private static String[] getTokensAsArray(String text, String delimiter) {
        return getTokensAsList(text, delimiter).toArray(new String[0]);
    }
    
    /**
     * Join tokens into string
     */
    private static String joinTokens(java.util.List<String> tokens, String delimiter) {
        return String.join(delimiter, tokens);
    }
    
    /**
     * Find token containing specific text
     */
    private static String findTokenContaining(java.util.List<String> tokens, String searchText) {
        for (String token : tokens) {
            if (token.contains(searchText)) {
                return token;
            }
        }
        return null;
    }
    
    /**
     * Filter tokens by predicate
     */
    private static java.util.List<String> filterTokens(java.util.List<String> tokens, java.util.function.Predicate<String> predicate) {
        java.util.List<String> filtered = new java.util.ArrayList<>();
        for (String token : tokens) {
            if (predicate.test(token)) {
                filtered.add(token);
            }
        }
        return filtered;
    }
    
    /**
     * Get unique tokens
     */
    private static java.util.Set<String> getUniqueTokens(java.util.List<String> tokens) {
        return new java.util.LinkedHashSet<>(tokens);
    }
    
    /**
     * Sort tokens
     */
    private static java.util.List<String> sortTokens(java.util.List<String> tokens) {
        java.util.Collections.sort(tokens);
        return tokens;
    }
    
    /**
     * Format tokens for display
     */
    private static String formatTokensForDisplay(java.util.List<String> tokens) {
        StringBuilder formatted = new StringBuilder();
        for (int i = 0; i < tokens.size(); i++) {
            formatted.append(String.format("%d. %s", i + 1, tokens.get(i)));
            if (i < tokens.size() - 1) {
                formatted.append(", ");
            }
        }
        return formatted.toString();
    }
    
    /**
     * Validate CSV structure
     */
    private static boolean isValidCsvStructure(String csvData) {
        try {
            java.util.StringTokenizer st = new java.util.StringTokenizer(csvData, "\n");
            int lineCount = 0;
            int fieldCount = 0;
            
            while (st.hasMoreTokens()) {
                String line = st.nextToken();
                lineCount++;
                int currentFieldCount = line.split(",").length;
                fieldCount = Math.max(fieldCount, currentFieldCount);
                
                // Check for uneven rows
                if (currentFieldCount != fieldCount) {
                    System.out.println("  Invalid CSV: Line " + lineCount + " has " + currentFieldCount + " fields (expected " + fieldCount + ")");
                    return false;
                }
            }
            
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Parse CSV with header support
     */
    private static java.util.Map<String, Integer> parseCsvWithHeader(String csvData) {
        java.util.StringTokenizer st = new java.util.StringTokenizer(csvData, "\n");
        
        // First line should contain headers
        if (!st.hasMoreTokens()) {
            return new java.util.HashMap<>();
        }
        
        String[] headers = st.nextToken().split(",");
        java.util.Map<String, Integer> headerMap = new java.util.HashMap<>();
        for (int i = 0; i < headers.length; i++) {
            headerMap.put(headers[i], i);
        }
        
        java.util.Map<String, Integer> dataMap = new java.util.LinkedHashMap<>();
        int lineNum = 1;
        
        while (st.hasMoreTokens()) {
            String line = st.nextToken();
            String[] values = line.split(",");
            
            if (values.length != headerMap.size()) {
                System.out.println("  Warning: Line " + lineNum + " has " + values.length + " fields (expected " + headerMap.size() + ")");
                continue;
            }
            
            for (int i = 0; i < values.length; i++) {
                String header = headers[i];
                String value = values[i];
                dataMap.put(header, Integer.parseInt(value));
            }
            
            lineNum++;
        }
        
        return dataMap;
    }
    
    /**
     * Create CSV from data map
     */
    private static String createCsvFromMap(java.util.Map<String, ?> data) {
        StringBuilder csv = new StringBuilder();
        
        boolean first = true;
        for (java.util.Map.Entry<String, ?> entry : data.entrySet()) {
            if (!first) {
                csv.append(",");
            }
            csv.append(entry.getKey()).append("=").append(entry.getValue().toString());
            first = false;
        }
        
        return csv.toString();
    }
    
    /**
     * Parse and validate CSV data
     */
    private static java.util.List<java.util.Map<String, String>> parseAndValidateCsv(String csvData) {
        java.util.List<java.util.Map<String, String>> records = new java.util.ArrayList<>();
        
        java.util.StringTokenizer st = new java.util.StringTokenizer(csvData, "\n");
        
        while (st.hasMoreTokens()) {
            String line = st.nextToken();
            String[] fields = line.split(",");
            
            // Validate field count
            if (fields.length != 4) { // Expecting 4 fields
                System.out.println("  Invalid line: " + line);
                continue;
            }
            
            // Validate field types
            java.util.Map<String, String> record = new java.util.HashMap<>();
            String[] headers = {"name", "age", "city", "country"};
            
            for (int i = 0; i < fields.length; i++) {
                String header = headers[i];
                String value = fields[i];
                
                // Validate name
                if (!value.matches("[a-zA-Z\\s]+")) {
                    System.out.println("  Invalid name in line: " + line);
                    continue;
                }
                
                // Validate age
                try {
                    int age = Integer.parseInt(value);
                    if (age < 0 || age > 150) {
                        System.out.println("  Invalid age in line: " + line);
                        continue;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("  Invalid age format in line: " + line);
                    continue;
                }
                
                record.put(header, value);
            }
            
            records.add(record);
        }
        
        return records;
    }
}
