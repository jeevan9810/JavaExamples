package com.javaexamples.io.examples;

import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.stream.Collectors;

/**
 * FileProcessor - Comprehensive file processing example
 * 
 * This class demonstrates:
 * - File reading and writing
 * - Text processing and analysis
 * - File copying and moving
 * - Directory traversal
 * - File filtering
 * - Batch processing
 * - Error handling and recovery
 */

public class FileProcessor {
    
    public static void main(String[] args) {
        System.out.println("=== File Processor Demo ===");
        
        demonstrateFileProcessing();
        demonstrateTextAnalysis();
        demonstrateFileOperations();
        demonstrateDirectoryTraversal();
        demonstrateBatchProcessing();
        demonstrateFileFiltering();
        
        System.out.println("=== File Processor Demo Completed ===");
    }
    
    /**
     * Demonstrates basic file processing
     */
    public static void demonstrateFileProcessing() {
        System.out.println("\n--- File Processing ---");
        
        String inputFileName = "input.txt";
        String outputFileName = "output.txt";
        
        // Create sample input file
        createSampleFile(inputFileName);
        
        // Process file: count words and create summary
        try (BufferedReader reader = new BufferedReader(new FileReader(inputFileName));
             BufferedWriter writer = new BufferedWriter(new FileWriter(outputFileName))) {
            
            String line;
            int lineCount = 0;
            int wordCount = 0;
            int charCount = 0;
            
            // Process each line
            while ((line = reader.readLine()) != null) {
                lineCount++;
                charCount += line.length();
                wordCount += line.split("\\s+").length;
                
                // Write processed line to output
                writer.write("Line " + lineCount + ": " + line);
                writer.newLine();
            }
            
            // Write summary
            writer.newLine();
            writer.write("=== File Summary ===");
            writer.newLine();
            writer.write("Lines: " + lineCount);
            writer.newLine();
            writer.write("Words: " + wordCount);
            writer.newLine();
            writer.write("Characters: " + charCount);
            writer.newLine();
            
            System.out.println("File processed successfully");
            System.out.println("  Lines: " + lineCount);
            System.out.println("  Words: " + wordCount);
            System.out.println("  Characters: " + charCount);
            
        } catch (IOException e) {
            System.err.println("Error processing file: " + e.getMessage());
        }
        
        // Clean up
        new File(inputFileName).delete();
        new File(outputFileName).delete();
    }
    
    /**
     * Demonstrates text analysis
     */
    public static void demonstrateTextAnalysis() {
        System.out.println("\n--- Text Analysis ---");
        
        String fileName = "analysis.txt";
        
        // Create sample text file
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            writer.write("Java is a programming language.");
            writer.newLine();
            writer.write("Java is widely used in enterprise applications.");
            writer.newLine();
            writer.write("Programming with Java is fun and productive.");
            writer.newLine();
            writer.write("Java programs run on the Java Virtual Machine.");
            writer.newLine();
        } catch (IOException e) {
            System.err.println("Error creating sample file: " + e.getMessage());
        }
        
        // Analyze text
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            
            Map<String, Integer> wordFrequency = new HashMap<>();
            Set<String> uniqueWords = new HashSet<>();
            List<String> lines = new ArrayList<>();
            
            String line;
            while ((line = reader.readLine()) != null) {
                lines.add(line);
                
                // Process words
                String[] words = line.toLowerCase().replaceAll("[^a-zA-Z\\s]", "").split("\\s+");
                
                for (String word : words) {
                    if (!word.isEmpty()) {
                        uniqueWords.add(word);
                        wordFrequency.put(word, wordFrequency.getOrDefault(word, 0) + 1);
                    }
                }
            }
            
            // Display analysis results
            System.out.println("Text Analysis Results:");
            System.out.println("  Total lines: " + lines.size());
            System.out.println("  Unique words: " + uniqueWords.size());
            
            System.out.println("\nWord frequency (top 10):");
            wordFrequency.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .limit(10)
                .forEach(entry -> 
                    System.out.printf("  %s: %d%n", entry.getKey(), entry.getValue()));
            
            // Find longest word
            String longestWord = uniqueWords.stream()
                .max(Comparator.comparingInt(String::length))
                .orElse("");
            
            System.out.println("\nLongest word: " + longestWord);
            
        } catch (IOException e) {
            System.err.println("Error analyzing text: " + e.getMessage());
        }
        
        // Clean up
        new File(fileName).delete();
    }
    
    /**
     * Demonstrates file operations
     */
    public static void demonstrateFileOperations() {
        System.out.println("\n--- File Operations ---");
        
        String sourceFile = "source.txt";
        String destFile = "destination.txt";
        String backupFile = "backup.txt";
        
        // Create source file
        createSampleFile(sourceFile);
        
        try {
            // Copy file
            copyFile(sourceFile, destFile);
            System.out.println("File copied successfully");
            
            // Verify copy
            if (Files.size(Paths.get(sourceFile)) == Files.size(Paths.get(destFile))) {
                System.out.println("File sizes match - copy verified");
            }
            
            // Create backup
            copyFile(destFile, backupFile);
            System.out.println("Backup created");
            
            // Modify destination file
            appendToFile(destFile, "\n--- Appended content ---");
            System.out.println("Content appended to destination file");
            
            // Compare files
            if (!compareFiles(sourceFile, destFile)) {
                System.out.println("Files are different (as expected after modification)");
            }
            
            // Move file
            String movedFile = "moved.txt";
            Files.move(Paths.get(destFile), Paths.get(movedFile), StandardCopyOption.REPLACE_EXISTING);
            System.out.println("File moved successfully");
            
            // Clean up
            new File(sourceFile).delete();
            new File(backupFile).delete();
            new File(movedFile).delete();
            
        } catch (IOException e) {
            System.err.println("Error with file operations: " + e.getMessage());
        }
    }
    
    /**
     * Demonstrates directory traversal
     */
    public static void demonstrateDirectoryTraversal() {
        System.out.println("\n--- Directory Traversal ---");
        
        String baseDir = "test_dir";
        
        // Create directory structure
        createDirectoryStructure(baseDir);
        
        // Traverse directory
        System.out.println("Directory structure:");
        traverseDirectory(new File(baseDir), 0);
        
        // Find all .txt files
        System.out.println("\nAll .txt files:");
        List<File> txtFiles = findFilesByExtension(new File(baseDir), ".txt");
        txtFiles.forEach(file -> System.out.println("  " + file.getPath()));
        
        // Calculate total size
        long totalSize = calculateDirectorySize(new File(baseDir));
        System.out.println("\nTotal directory size: " + totalSize + " bytes");
        
        // Clean up
        deleteDirectory(new File(baseDir));
        System.out.println("Directory structure cleaned up");
    }
    
    /**
     * Demonstrates batch processing
     */
    public static void demonstrateBatchProcessing() {
        System.out.println("\n--- Batch Processing ---");
        
        String batchDir = "batch_processing";
        new File(batchDir).mkdir();
        
        // Create multiple files
        List<String> fileNames = Arrays.asList("file1.txt", "file2.txt", "file3.txt");
        
        for (String fileName : fileNames) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(batchDir + "/" + fileName))) {
                writer.write("Content of " + fileName);
                writer.newLine();
                writer.write("Generated at: " + new Date());
                writer.newLine();
            } catch (IOException e) {
                System.err.println("Error creating " + fileName + ": " + e.getMessage());
            }
        }
        
        // Process all files in batch
        System.out.println("Processing files in batch:");
        File dir = new File(batchDir);
        File[] files = dir.listFiles();
        
        if (files != null) {
            for (File file : files) {
                try {
                    String content = readFileContent(file);
                    System.out.println("  Processed: " + file.getName() + 
                                     " (Size: " + file.length() + " bytes)");
                    
                    // Add processing timestamp
                    appendToFile(file.getPath(), "\nProcessed at: " + new Date());
                    
                } catch (IOException e) {
                    System.err.println("Error processing " + file.getName() + ": " + e.getMessage());
                }
            }
        }
        
        // Create combined output file
        String combinedFile = "combined_output.txt";
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(combinedFile))) {
            writer.write("=== Combined Output ===");
            writer.newLine();
            writer.write("Generated at: " + new Date());
            writer.newLine();
            writer.newLine();
            
            if (files != null) {
                for (File file : files) {
                    writer.write("=== " + file.getName() + " ===");
                    writer.newLine();
                    writer.write(readFileContent(file));
                    writer.newLine();
                    writer.newLine();
                }
            }
            
            System.out.println("Combined output created: " + combinedFile);
            
        } catch (IOException e) {
            System.err.println("Error creating combined output: " + e.getMessage());
        }
        
        // Clean up
        deleteDirectory(new File(batchDir));
        new File(combinedFile).delete();
    }
    
    /**
     * Demonstrates file filtering
     */
    public static void demonstrateFileFiltering() {
        System.out.println("\n--- File Filtering ---");
        
        String filterDir = "filter_test";
        new File(filterDir).mkdir();
        
        // Create files with different extensions and sizes
        createTestFiles(filterDir);
        
        // Filter by extension
        System.out.println("Text files only:");
        File dir = new File(filterDir);
        File[] textFiles = dir.listFiles((d, name) -> name.endsWith(".txt"));
        
        if (textFiles != null) {
            for (File file : textFiles) {
                System.out.println("  " + file.getName());
            }
        }
        
        // Filter by size
        System.out.println("\nFiles larger than 50 bytes:");
        File[] largeFiles = dir.listFiles((d, name) -> {
            File file = new File(d, name);
            return file.length() > 50;
        });
        
        if (largeFiles != null) {
            for (File file : largeFiles) {
                System.out.println("  " + file.getName() + " (" + file.length() + " bytes)");
            }
        }
        
        // Filter with custom criteria
        System.out.println("\nFiles containing 'sample':");
        File[] sampleFiles = dir.listFiles((d, name) -> {
            File file = new File(d, name);
            if (!file.isFile()) return false;
            
            try {
                String content = readFileContent(file);
                return content.contains("sample");
            } catch (IOException e) {
                return false;
            }
        });
        
        if (sampleFiles != null) {
            for (File file : sampleFiles) {
                System.out.println("  " + file.getName());
            }
        }
        
        // Clean up
        deleteDirectory(new File(filterDir));
    }
    
    // Helper methods
    
    private static void createSampleFile(String fileName) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            writer.write("This is a sample file for testing.");
            writer.newLine();
            writer.write("It contains multiple lines of text.");
            writer.newLine();
            writer.write("Each line has different content.");
            writer.newLine();
            writer.write("File processing is an important skill.");
            writer.newLine();
        } catch (IOException e) {
            System.err.println("Error creating sample file: " + e.getMessage());
        }
    }
    
    private static void copyFile(String source, String destination) throws IOException {
        try (InputStream in = new FileInputStream(source);
             OutputStream out = new FileOutputStream(destination)) {
            
            byte[] buffer = new byte[1024];
            int bytesRead;
            
            while ((bytesRead = in.read(buffer)) != -1) {
                out.write(buffer, 0, bytesRead);
            }
        }
    }
    
    private static boolean compareFiles(String file1, String file2) throws IOException {
        try (BufferedReader reader1 = new BufferedReader(new FileReader(file1));
             BufferedReader reader2 = new BufferedReader(new FileReader(file2))) {
            
            String line1, line2;
            
            while ((line1 = reader1.readLine()) != null) {
                line2 = reader2.readLine();
                if (line2 == null || !line1.equals(line2)) {
                    return false;
                }
            }
            
            return reader2.readLine() == null;
        }
    }
    
    private static void appendToFile(String fileName, String content) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true))) {
            writer.write(content);
            writer.newLine();
        }
    }
    
    private static String readFileContent(File file) throws IOException {
        StringBuilder content = new StringBuilder();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }
        }
        
        return content.toString();
    }
    
    private static void createDirectoryStructure(String baseDir) {
        File base = new File(baseDir);
        base.mkdir();
        
        // Create subdirectories and files
        try {
            new File(baseDir, "subdir1").mkdir();
            new File(baseDir, "subdir2").mkdir();
            
            new File(baseDir, "file1.txt").createNewFile();
            new File(baseDir, "file2.txt").createNewFile();
            new File(baseDir, "subdir1/file3.txt").createNewFile();
            new File(baseDir, "subdir2/file4.txt").createNewFile();
            new File(baseDir, "subdir2/data.dat").createNewFile();
            
        } catch (IOException e) {
            System.err.println("Error creating directory structure: " + e.getMessage());
        }
    }
    
    private static void traverseDirectory(File dir, int depth) {
        if (!dir.exists()) return;
        
        String indent = "  ".repeat(depth);
        System.out.println(indent + (dir.isDirectory() ? "[DIR] " : "[FILE] ") + dir.getName());
        
        if (dir.isDirectory()) {
            File[] files = dir.listFiles();
            if (files != null) {
                for (File file : files) {
                    traverseDirectory(file, depth + 1);
                }
            }
        }
    }
    
    private static List<File> findFilesByExtension(File dir, String extension) {
        List<File> result = new ArrayList<>();
        findFilesByExtensionRecursive(dir, extension, result);
        return result;
    }
    
    private static void findFilesByExtensionRecursive(File dir, String extension, List<File> result) {
        File[] files = dir.listFiles();
        if (files != null) {
            for (File file : files) {
                if (file.isFile() && file.getName().endsWith(extension)) {
                    result.add(file);
                } else if (file.isDirectory()) {
                    findFilesByExtensionRecursive(file, extension, result);
                }
            }
        }
    }
    
    private static long calculateDirectorySize(File dir) {
        long size = 0;
        File[] files = dir.listFiles();
        
        if (files != null) {
            for (File file : files) {
                if (file.isFile()) {
                    size += file.length();
                } else if (file.isDirectory()) {
                    size += calculateDirectorySize(file);
                }
            }
        }
        
        return size;
    }
    
    private static void deleteDirectory(File dir) {
        if (!dir.exists()) return;
        
        File[] files = dir.listFiles();
        if (files != null) {
            for (File file : files) {
                if (file.isDirectory()) {
                    deleteDirectory(file);
                } else {
                    file.delete();
                }
            }
        }
        
        dir.delete();
    }
    
    private static void createTestFiles(String dir) {
        try {
            // Create files with different extensions
            createFileWithContent(dir + "/test1.txt", "This is a sample text file.");
            createFileWithContent(dir + "/test2.txt", "Another sample file with sample content.");
            createFileWithContent(dir + "/data1.dat", "Binary data content here.");
            createFileWithContent(dir + "/config.properties", "key=value\nname=test");
            
            // Create a larger file
            StringBuilder largeContent = new StringBuilder();
            for (int i = 0; i < 10; i++) {
                largeContent.append("This is line ").append(i).append(" of the large file.\n");
            }
            createFileWithContent(dir + "/large.txt", largeContent.toString());
            
        } catch (IOException e) {
            System.err.println("Error creating test files: " + e.getMessage());
        }
    }
    
    private static void createFileWithContent(String fileName, String content) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            writer.write(content);
        }
    }
}
