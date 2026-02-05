/**
 * FileProcessor - Comprehensive file processing system demonstrating I/O and Streams
 * 
 * This program demonstrates:
 * - File reading and writing with different approaches
 * - Stream-based file processing
 * - Large file handling with memory efficiency
 * - File search and filtering
 * - File transformation and conversion
 * - Batch processing of multiple files
 * - Progress monitoring for long operations
 * - Error handling and recovery
 * - Performance comparison of different methods
 */

import java.io.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.zip.*;

public class FileProcessor {
    
    private static final int BUFFER_SIZE = 8192;
    private static final Pattern LOG_PATTERN = 
        Pattern.compile("(\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}) (.+)");
    
    public static void main(String[] args) {
        System.out.println("=== File Processor ===\n");
        
        if (args.length < 2) {
            System.out.println("Usage: java FileProcessor <input-dir> <output-dir>");
            return;
        }
        
        Path inputDir = Paths.get(args[0]);
        Path outputDir = Paths.get(args[1]);
        
        try {
            // Demonstrate different file processing approaches
            demonstrateBasicFileProcessing(inputDir, outputDir);
            demonstrateStreamProcessing(inputDir, outputDir);
            demonstrateLargeFileProcessing(inputDir, outputDir);
            demonstrateFileSearch(inputDir, outputDir);
            demonstrateFileTransformation(inputDir, outputDir);
            demonstrateBatchProcessing(inputDir, outputDir);
            demonstratePerformanceComparison(inputDir);
            
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
        
        System.out.println("File processing completed!");
    }
    
    // Demonstrate basic file processing
    private static void demonstrateBasicFileProcessing(Path inputDir, Path outputDir) throws IOException {
        System.out.println("--- Basic File Processing ---");
        
        // Create output directory
        Files.createDirectories(outputDir);
        
        // Process all .txt files
        try (Stream<Path> files = Files.list(inputDir)) {
            List<Path> textFiles = files
                .filter(path -> path.toString().endsWith(".txt"))
                .collect(Collectors.toList());
            
            System.out.println("Found " + textFiles.size() + " text files");
            
            for (Path file : textFiles) {
                System.out.println("Processing: " + file.getFileName());
                
                // Read entire file
                String content = Files.readString(file);
                int lineCount = content.split("\n").length;
                int wordCount = content.split("\\s+").length;
                int charCount = content.length();
                
                // Write statistics
                Path statsFile = outputDir.resolve(file.getFileName().replace(".txt", "_stats.txt"));
                String stats = String.format(
                    "File: %s\nLines: %d\nWords: %d\nCharacters: %d\n",
                    file.getFileName(), lineCount, wordCount, charCount
                );
                Files.writeString(statsFile, stats);
                
                // Create processed version
                Path processedFile = outputDir.resolve("processed_" + file.getFileName());
                String processedContent = content.toUpperCase();
                Files.writeString(processedFile, processedContent);
                
                System.out.println("  Statistics: " + lineCount + " lines, " + wordCount + " words, " + charCount + " chars");
            }
        }
        
        System.out.println();
    }
    
    // Demonstrate stream-based file processing
    private static void demonstrateStreamProcessing(Path inputDir, Path outputDir) throws IOException {
        System.out.println("--- Stream-Based File Processing ---");
        
        Path logFile = outputDir.resolve("stream_analysis.txt");
        
        // Find all log files and process them with streams
        try (Stream<Path> files = Files.walk(inputDir)) {
            Map<String, Long> errorCounts = files
                .filter(path -> path.toString().endsWith(".log"))
                .flatMap(path -> {
                    try {
                        return Files.lines(path)
                            .filter(line -> line.contains("ERROR"))
                            .map(line -> extractErrorCode(line))
                            .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
                    } catch (IOException e) {
                        return Stream.empty();
                    }
                })
                .flatMap(Map::values)
                .collect(Collectors.groupingBy(
                    errorCode -> errorCode -> errorCode,
                    Collectors.summingLong()
                ));
            
            // Write analysis results
            try (BufferedWriter writer = new BufferedWriter(
                    new FileWriter(logFile))) {
                
                writer.write("Error Code Analysis\n");
                writer.write("===================\n");
                
                errorCounts.entrySet().stream()
                    .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                    .forEach(entry -> {
                        writer.write(String.format("Error %s: %d occurrences\n", 
                                               entry.getKey(), entry.getValue()));
                    });
                
                long totalErrors = errorCounts.values().stream().mapToLong(Long::longValue).sum();
                writer.write(String.format("Total errors: %d\n", totalErrors));
            }
        }
        
        System.out.println("Stream analysis completed: " + logFile);
        System.out.println();
    }
    
    // Demonstrate large file processing
    private static void demonstrateLargeFileProcessing(Path inputDir, Path outputDir) throws IOException {
        System.out.println("--- Large File Processing ---");
        
        // Find the largest file
        Path largestFile = Files.walk(inputDir)
                .filter(Files::isRegularFile)
                .max(Comparator.comparingLong((Path p1, Path p2) -> {
                    try {
                        return Files.size(p1) - Files.size(p2);
                    } catch (IOException e) {
                        return 0L;
                    }
                }))
                .orElse(null);
        
        if (largestFile != null) {
            System.out.println("Processing large file: " + largestFile.getFileName());
            
            // Process large file in chunks
            Path outputFile = outputDir.resolve("large_file_processed.txt");
            ProgressMonitor monitor = new ProgressMonitor();
            
            try (Stream<String> lines = Files.lines(largestFile)) {
                lines.parallel()  // Parallel processing for large file
                    .map(line -> processLine(line, monitor))
                    .forEach(line -> {
                        try {
                            Files.writeString(outputFile, line + "\n", 
                                          StandardOpenOption.CREATE, 
                                          StandardOpenOption.APPEND);
                        } catch (IOException e) {
                            System.err.println("Error writing line: " + e.getMessage());
                        }
                    });
            }
            
            System.out.println("Large file processing completed");
            System.out.println("Lines processed: " + monitor.getProcessedLines());
            System.out.println("Errors encountered: " + monitor.getErrorCount());
        }
        
        System.out.println();
    }
    
    // Demonstrate file search and filtering
    private static void demonstrateFileSearch(Path inputDir, Path outputDir) throws IOException {
        System.out.println("--- File Search and Filtering ---");
        
        String searchTerm = "ERROR";
        Path searchResults = outputDir.resolve("search_results.txt");
        
        // Search for files containing specific content
        List<Path> matchingFiles = new ArrayList<>();
        
        try (Stream<Path> files = Files.walk(inputDir)) {
            matchingFiles = files
                .filter(Files::isRegularFile)
                .filter(path -> {
                    try {
                        return Files.lines(path)
                            .anyMatch(line -> line.contains(searchTerm));
                    } catch (IOException e) {
                        return false;
                    }
                })
                .collect(Collectors.toList());
        }
        
        // Write search results
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(searchResults))) {
            writer.write("Search Results for: " + searchTerm + "\n");
            writer.write("===================\n");
            
            if (matchingFiles.isEmpty()) {
                writer.write("No files found containing: " + searchTerm + "\n");
            } else {
                for (Path file : matchingFiles) {
                    writer.write(file.getFileName() + "\n");
                    
                    // Show matching lines
                    try (Stream<String> lines = Files.lines(file)) {
                        lines.filter(line -> line.contains(searchTerm))
                            .limit(3)  // Show first 3 matches
                            .forEach(line -> writer.write("  " + line + "\n"));
                    } catch (IOException e) {
                        writer.write("  Error reading file: " + e.getMessage() + "\n");
                    }
                    writer.write("\n");
                }
            }
            
            writer.write("Total files found: " + matchingFiles.size() + "\n");
        }
        
        System.out.println("Search completed: " + searchResults);
        System.out.println();
    }
    
    // Demonstrate file transformation
    private static void demonstrateFileTransformation(Path inputDir, Path outputDir) throws IOException {
        System.out.println("--- File Transformation ---");
        
        // Transform CSV to JSON
        Path csvFile = inputDir.resolve("data.csv");
        Path jsonFile = outputDir.resolve("data.json");
        
        if (Files.exists(csvFile)) {
            try (Stream<String> lines = Files.lines(csvFile)) {
                // Skip header
                Stream<String> dataLines = lines.skip(1);
                
                // Convert CSV to JSON objects
                List<Map<String, Object>> jsonData = dataLines
                    .map(line -> parseCsvLine(line))
                    .collect(Collectors.toList());
                
                // Write JSON
                String jsonContent = formatJson(jsonData);
                Files.writeString(jsonFile, jsonContent);
            }
            
            System.out.println("CSV to JSON conversion completed: " + jsonFile);
        }
        
        System.out.println();
    }
    
    // Demonstrate batch processing
    private static void demonstrateBatchProcessing(Path inputDir, Path outputDir) throws IOException {
        System.out.println("--- Batch Processing ---");
        
        // Process multiple files in parallel
        ExecutorService executor = Executors.newFixedThreadPool(4);
        List<Future<FileProcessResult>> futures = new ArrayList<>();
        
        try (Stream<Path> files = Files.list(inputDir)) {
            List<Path> textFiles = files
                    .filter(path -> path.toString().endsWith(".txt"))
                    .collect(Collectors.toList());
            
            for (Path file : textFiles) {
                Future<FileProcessResult> future = executor.submit(() -> 
                    processFile(file, outputDir));
                futures.add(future);
            }
            
            // Wait for all tasks to complete
            for (Future<FileProcessResult> future : futures) {
                FileProcessResult result = future.get();
                System.out.println("Processed: " + result.getFileName() + 
                                 " - Lines: " + result.getLineCount() + 
                                 " - Words: " + result.getWordCount() + 
                                 " - Status: " + result.getStatus());
            }
        }
        
        executor.shutdown();
        
        System.out.println("Batch processing completed");
        System.out.println();
    }
    
    // Demonstrate performance comparison
    private static void demonstratePerformanceComparison(Path inputDir, Path outputDir) throws IOException {
        System.out.println("--- Performance Comparison ---");
        
        Path testFile = inputDir.resolve("performance_test.txt");
        
        // Create test file
        List<String> lines = new ArrayList<>();
        for (int i = 1; i <= 10000; i++) {
            lines.add("Test line " + i + " with some content for performance testing");
        }
        Files.writeString(testFile, String.join("\n", lines));
        
        // Test different reading methods
        long startTime, endTime;
        
        // Method 1: Files.readAllBytes
        startTime = System.nanoTime();
        byte[] allBytes = Files.readAllBytes(testFile);
        endTime = System.nanoTime();
        long readAllBytesTime = endTime - startTime;
        
        // Method 2: Files.lines
        startTime = System.nanoTime();
        long lineCount = Files.lines(testFile).count();
        endTime = System.nanoTime();
        long linesTime = endTime - startTime;
        
        // Method 3: Buffered reader
        startTime = System.nanoTime();
        try (BufferedReader reader = Files.newBufferedReader(testFile)) {
            long bufferedCount = 0;
            while (reader.readLine() != null) {
                bufferedCount++;
            }
        }
        endTime = System.nanoTime();
        long bufferedTime = endTime - startTime;
        
        // Method 4: FileChannel
        startTime = System.nanoTime();
        try (FileChannel channel = FileChannel.open(testFile)) {
            ByteBuffer buffer = ByteBuffer.allocate((int) channel.size());
            channel.read(buffer);
            buffer.flip();
            
            byte[] channelBytes = new byte[buffer.limit()];
            buffer.get(channelBytes);
        }
        endTime = System.nanoTime();
        long channelTime = endTime - startTime;
        
        // Write performance results
        Path perfFile = outputDir.resolve("performance_results.txt");
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(perfFile))) {
            writer.write("Performance Comparison Results\n");
            writer.write("==========================\n");
            writer.write("File size: " + allBytes.length + " bytes\n");
            writer.write("Lines: " + lineCount + "\n");
            writer.write("\nTiming Results:\n");
            writer.write(String.format("Files.readAllBytes(): %d ns (%.2f ms)\n", 
                                     readAllBytesTime, readAllBytesTime / 1_000_000.0));
            writer.write(String.format("Files.lines(): %d ns (%.2f ms)\n", 
                                     linesTime, linesTime / 1_000_000.0));
            writer.write(String.format("BufferedReader(): %d ns (%.2f ms)\n", 
                                     bufferedTime, bufferedTime / 1_000_000.0));
            writer.write(String.format("FileChannel(): %d ns (%.2f ms)\n", 
                                     channelTime, channelTime / 1_000_000.0));
            
            writer.write("\nPerformance Analysis:\n");
            writer.write("Fastest method: " + getFastestMethod(readAllBytesTime, linesTime, bufferedTime, channelTime));
            writer.write("Recommendation: Use " + getRecommendation(readAllBytesTime, linesTime, bufferedTime, channelTime));
        }
        
        // Clean up
        Files.deleteIfExists(testFile);
    }
    
    // Helper methods
    private static String extractErrorCode(String logLine) {
        Matcher matcher = LOG_PATTERN.matcher(logLine);
        if (matcher.matches()) {
            return matcher.group(1);
        }
        return "UNKNOWN";
    }
    
    private static String processLine(String line, ProgressMonitor monitor) {
        monitor.incrementProcessed();
        
        // Simulate processing
        try {
            Thread.sleep(1); // Simulate work
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        if (line.contains("CRITICAL")) {
            monitor.incrementError();
        }
        
        return line.toUpperCase();
    }
    
    private static Map<String, Object> parseCsvLine(String line) {
        String[] parts = line.split(",");
        Map<String, Object> map = new LinkedHashMap<>();
        
        if (parts.length >= 3) {
            map.put("id", parts[0].trim());
            map.put("name", parts[1].trim());
            map.put("value", Integer.parseInt(parts[2].trim()));
        }
        
        return map;
    }
    
    private static String formatJson(List<Map<String, Object>> data) {
        StringBuilder json = new StringBuilder();
        json.append("[\n");
        
        for (int i = 0; i < data.size(); i++) {
            if (i > 0) json.append(",\n");
            
            Map<String, Object> item = data.get(i);
            json.append("  {\n");
            
            item.forEach((key, value) -> {
                json.append(String.format("    \"%s\": \"%s\"", key, value.toString()));
            });
            
            json.append("  }");
        }
        
        json.append("]\n");
        return json.toString();
    }
    
    private static FileProcessResult processFile(Path file, Path outputDir) {
        String status = "SUCCESS";
        int lineCount = 0;
        int wordCount = 0;
        int errorCount = 0;
        
        try {
            lineCount = (int) Files.lines(file).count();
            wordCount = (int) Files.lines(file)
                .flatMap(line -> Arrays.stream(line.split("\\s+")))
                .count();
            errorCount = (int) Files.lines(file)
                .filter(line -> line.contains("ERROR"))
                .count();
            
            // Create processed file
            Path processedFile = outputDir.resolve("processed_" + file.getFileName());
            Files.writeString(processedFile, "PROCESSED: " + file.getFileName());
            
        } catch (IOException e) {
            status = "ERROR: " + e.getMessage();
        }
        
        return new FileProcessResult(file.getFileName(), lineCount, wordCount, status, errorCount);
    }
    
    private static String getFastestMethod(long... times) {
        long minTime = Long.MAX_VALUE;
        int minIndex = 0;
        
        for (int i = 0; i < times.length; i++) {
            if (times[i] < minTime) {
                minTime = times[i];
                minIndex = i;
            }
        }
        
        String[] methods = {"Files.readAllBytes()", "Files.lines()", 
                           "BufferedReader()", "FileChannel()"};
        return methods[minIndex];
    }
    
    private static String getRecommendation(long... times) {
        long minTime = Arrays.stream(times).min().orElse(0L);
        double threshold = minTime * 1.2; // 20% threshold
        
        StringBuilder recommendation = new StringBuilder();
        recommendation.append("Recommendation: ");
        
        for (int i = 0; i < times.length; i++) {
            if (times[i] > threshold) {
                recommendation.append(methods[i])
                    .append(" is slow, consider optimization");
                if (i < times.length - 1) recommendation.append("; ");
            }
        }
        
        if (recommendation.length() == "Recommendation: ") {
            recommendation.append("All methods are performing well");
        }
        
        return recommendation.toString();
    }
}

// Progress monitor for long operations
class ProgressMonitor {
    private long processedLines;
    private long errorCount;
    private long startTime;
    
    public ProgressMonitor() {
        this.processedLines = 0;
        this.errorCount = 0;
        this.startTime = System.currentTimeMillis();
    }
    
    public synchronized void incrementProcessed() {
        processedLines++;
    }
    
    public synchronized void incrementError() {
        errorCount++;
    }
    
    public synchronized long getProcessedLines() {
        return processedLines;
    }
    
    public synchronized long getErrorCount() {
        return errorCount;
    }
    
    public synchronized double getProgressPercentage(long totalLines) {
        return totalLines > 0 ? (double) processedLines / totalLines * 100 : 0.0;
    }
    
    public synchronized long getElapsedTime() {
        return System.currentTimeMillis() - startTime;
    }
}

// File processing result
class FileProcessResult {
    private final String fileName;
    private final int lineCount;
    private final int wordCount;
    private final String status;
    private final int errorCount;
    
    public FileProcessResult(String fileName, int lineCount, int wordCount, 
                         String status, int errorCount) {
        this.fileName = fileName;
        this.lineCount = lineCount;
        this.wordCount = wordCount;
        this.status = status;
        this.errorCount = errorCount;
    }
    
    public String getFileName() { return fileName; }
    public int getLineCount() { return lineCount; }
    public int getWordCount() { return wordCount; }
    public String getStatus() { return status; }
    public int getErrorCount() { return errorCount; }
    
    @Override
    public String toString() {
        return String.format("FileProcessResult{fileName='%s', lines=%d, words=%d, status='%s', errors=%d}", 
                           fileName, lineCount, wordCount, status, errorCount);
    }
}
