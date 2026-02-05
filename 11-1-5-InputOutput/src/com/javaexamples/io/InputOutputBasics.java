package com.javaexamples.io;

import java.io.*;
import java.util.Scanner;

/**
 * InputOutputBasics - Demonstrates fundamental I/O operations in Java
 * 
 * This class demonstrates:
 * - Standard input/output streams
 * - File operations
 * - Buffered I/O
 * - Character vs byte streams
 * - Resource management with try-with-resources
 * - Scanner for input parsing
 * - Console operations
 */

public class InputOutputBasics {
    
    public static void main(String[] args) {
        System.out.println("=== Input/Output Basics ===");
        
        demonstrateStandardIO();
        demonstrateFileIO();
        demonstrateBufferedIO();
        demonstrateCharacterStreams();
        demonstrateScanner();
        demonstrateConsoleIO();
        demonstrateResourceManagement();
        
        System.out.println("=== Input/Output Basics Completed ===");
    }
    
    /**
     * Demonstrates standard input/output streams
     */
    public static void demonstrateStandardIO() {
        System.out.println("\n--- Standard I/O ---");
        
        // Standard output
        System.out.println("This is printed to standard output");
        System.err.println("This is printed to standard error");
        
        // Standard input using BufferedReader
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in))) {
            System.out.print("Enter your name: ");
            String name = reader.readLine();
            System.out.println("Hello, " + name + "!");
        } catch (IOException e) {
            System.err.println("Error reading input: " + e.getMessage());
        }
    }
    
    /**
     * Demonstrates basic file I/O operations
     */
    public static void demonstrateFileIO() {
        System.out.println("\n--- File I/O ---");
        
        String fileName = "test.txt";
        
        // Write to file
        try (FileOutputStream fos = new FileOutputStream(fileName)) {
            String content = "Hello, File I/O!\nThis is a test file.\n";
            fos.write(content.getBytes());
            System.out.println("Content written to " + fileName);
        } catch (IOException e) {
            System.err.println("Error writing to file: " + e.getMessage());
        }
        
        // Read from file
        try (FileInputStream fis = new FileInputStream(fileName)) {
            System.out.println("Reading from " + fileName + ":");
            
            byte[] buffer = new byte[1024];
            int bytesRead;
            
            while ((bytesRead = fis.read(buffer)) != -1) {
                System.out.print(new String(buffer, 0, bytesRead));
            }
        } catch (IOException e) {
            System.err.println("Error reading from file: " + e.getMessage());
        }
        
        // Clean up
        new File(fileName).delete();
    }
    
    /**
     * Demonstrates buffered I/O operations
     */
    public static void demonstrateBufferedIO() {
        System.out.println("\n--- Buffered I/O ---");
        
        String fileName = "buffered_test.txt";
        
        // Buffered output
        try (BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(fileName))) {
            String content = "This is buffered output.\nIt's more efficient for large files.\n";
            bos.write(content.getBytes());
            System.out.println("Content written using buffered output");
        } catch (IOException e) {
            System.err.println("Error with buffered output: " + e.getMessage());
        }
        
        // Buffered input
        try (BufferedInputStream bis = new BufferedInputStream(new FileInputStream(fileName))) {
            System.out.println("Reading using buffered input:");
            
            byte[] buffer = new byte[1024];
            int bytesRead;
            
            while ((bytesRead = bis.read(buffer)) != -1) {
                System.out.print(new String(buffer, 0, bytesRead));
            }
        } catch (IOException e) {
            System.err.println("Error with buffered input: " + e.getMessage());
        }
        
        // Clean up
        new File(fileName).delete();
    }
    
    /**
     * Demonstrates character streams
     */
    public static void demonstrateCharacterStreams() {
        System.out.println("\n--- Character Streams ---");
        
        String fileName = "character_test.txt";
        
        // FileWriter (character output)
        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write("This is character stream output.\n");
            writer.write("It handles characters and encoding automatically.\n");
            writer.write("Special characters: é, ñ, ü, 中文\n");
            System.out.println("Content written using FileWriter");
        } catch (IOException e) {
            System.err.println("Error with FileWriter: " + e.getMessage());
        }
        
        // FileReader (character input)
        try (FileReader reader = new FileReader(fileName)) {
            System.out.println("Reading using FileReader:");
            
            char[] buffer = new char[1024];
            int charsRead;
            
            while ((charsRead = reader.read(buffer)) != -1) {
                System.out.print(new String(buffer, 0, charsRead));
            }
        } catch (IOException e) {
            System.err.println("Error with FileReader: " + e.getMessage());
        }
        
        // BufferedReader with FileReader
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            System.out.println("\nReading line by line:");
            
            String line;
            int lineNumber = 1;
            
            while ((line = reader.readLine()) != null) {
                System.out.println("Line " + lineNumber + ": " + line);
                lineNumber++;
            }
        } catch (IOException e) {
            System.err.println("Error with BufferedReader: " + e.getMessage());
        }
        
        // Clean up
        new File(fileName).delete();
    }
    
    /**
     * Demonstrates Scanner for input parsing
     */
    public static void demonstrateScanner() {
        System.out.println("\n--- Scanner Usage ---");
        
        // Scanner with string input
        String input = "John 25 3.8 true";
        Scanner scanner = new Scanner(input);
        
        System.out.println("Parsing string: " + input);
        System.out.println("Name: " + scanner.next()); // String
        System.out.println("Age: " + scanner.nextInt()); // int
        System.out.println("GPA: " + scanner.nextDouble()); // double
        System.out.println("Active: " + scanner.nextBoolean()); // boolean
        
        scanner.close();
        
        // Scanner with file input
        String fileName = "scanner_test.txt";
        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write("Apple 1.99\n");
            writer.write("Banana 0.99\n");
            writer.write("Orange 2.49\n");
        } catch (IOException e) {
            System.err.println("Error creating test file: " + e.getMessage());
        }
        
        try (Scanner fileScanner = new Scanner(new File(fileName))) {
            System.out.println("\nReading file with Scanner:");
            
            while (fileScanner.hasNext()) {
                String item = fileScanner.next();
                double price = fileScanner.nextDouble();
                System.out.printf("%s: $%.2f\n", item, price);
            }
        } catch (IOException e) {
            System.err.println("Error reading file with Scanner: " + e.getMessage());
        }
        
        // Clean up
        new File(fileName).delete();
    }
    
    /**
     * Demonstrates console operations
     */
    public static void demonstrateConsoleIO() {
        System.out.println("\n--- Console I/O ---");
        
        Console console = System.console();
        
        if (console != null) {
            // Read password securely
            char[] password = console.readPassword("Enter password: ");
            System.out.println("Password entered (length: " + password.length + ")");
            
            // Read line
            String username = console.readLine("Enter username: ");
            System.out.println("Username: " + username);
            
            // Format output
            console.printf("Welcome, %s!%n", username);
            
            // Clear password from memory
            Arrays.fill(password, ' ');
        } else {
            System.out.println("Console not available (running in IDE)");
        }
    }
    
    /**
     * Demonstrates proper resource management
     */
    public static void demonstrateResourceManagement() {
        System.out.println("\n--- Resource Management ---");
        
        // Traditional way (before Java 7)
        System.out.println("Traditional resource management:");
        FileInputStream fis = null;
        try {
            fis = new FileInputStream("test.txt");
            // Use the resource
            System.out.println("File opened successfully");
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        } finally {
            if (fis != null) {
                try {
                    fis.close();
                    System.out.println("File closed in finally block");
                } catch (IOException e) {
                    System.err.println("Error closing file: " + e.getMessage());
                }
            }
        }
        
        // Try-with-resources (Java 7+)
        System.out.println("\nTry-with-resources:");
        try (FileInputStream fis2 = new FileInputStream("test.txt");
             BufferedInputStream bis = new BufferedInputStream(fis2)) {
            
            System.out.println("Multiple resources managed automatically");
            // Use resources
            
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
        // Resources automatically closed
        
        // Custom resource with AutoCloseable
        try (CustomResource resource = new CustomResource()) {
            resource.doSomething();
            System.out.println("Custom resource used");
        } catch (Exception e) {
            System.err.println("Error with custom resource: " + e.getMessage());
        }
    }
    
    /**
     * Custom resource implementing AutoCloseable
     */
    static class CustomResource implements AutoCloseable {
        
        public CustomResource() {
            System.out.println("Custom resource created");
        }
        
        public void doSomething() {
            System.out.println("Doing something with custom resource");
        }
        
        @Override
        public void close() throws Exception {
            System.out.println("Custom resource closed automatically");
        }
    }
    
    /**
     * Demonstrates different encoding options
     */
    public static void demonstrateEncoding() {
        System.out.println("\n--- Character Encoding ---");
        
        String fileName = "encoding_test.txt";
        String content = "Special characters: é, ñ, ü, 中文, русский, العربية";
        
        // Write with UTF-8 encoding
        try (OutputStreamWriter writer = new OutputStreamWriter(
                new FileOutputStream(fileName), "UTF-8")) {
            writer.write(content);
            System.out.println("Content written with UTF-8 encoding");
        } catch (IOException e) {
            System.err.println("Error writing with UTF-8: " + e.getMessage());
        }
        
        // Read with UTF-8 encoding
        try (InputStreamReader reader = new InputStreamReader(
                new FileInputStream(fileName), "UTF-8")) {
            
            char[] buffer = new char[1024];
            int charsRead = reader.read(buffer);
            String readContent = new String(buffer, 0, charsRead);
            
            System.out.println("Content read with UTF-8 encoding:");
            System.out.println(readContent);
            
        } catch (IOException e) {
            System.err.println("Error reading with UTF-8: " + e.getMessage());
        }
        
        // Clean up
        new File(fileName).delete();
    }
    
    /**
     * Demonstrates file operations
     */
    public static void demonstrateFileOperations() {
        System.out.println("\n--- File Operations ---");
        
        File file = new File("operations_test.txt");
        
        try {
            // Create file
            if (file.createNewFile()) {
                System.out.println("File created: " + file.getName());
            } else {
                System.out.println("File already exists");
            }
            
            // Write content
            try (FileWriter writer = new FileWriter(file)) {
                writer.write("File operations test\n");
                writer.write("This file demonstrates various file operations\n");
            }
            
            // File information
            System.out.println("File information:");
            System.out.println("  Path: " + file.getPath());
            System.out.println("  Absolute path: " + file.getAbsolutePath());
            System.out.println("  Size: " + file.length() + " bytes");
            System.out.println("  Last modified: " + new Date(file.lastModified()));
            System.out.println("  Readable: " + file.canRead());
            System.out.println("  Writable: " + file.canWrite());
            System.out.println("  Hidden: " + file.isHidden());
            
            // Rename file
            File renamedFile = new File("renamed_test.txt");
            if (file.renameTo(renamedFile)) {
                System.out.println("File renamed to: " + renamedFile.getName());
                file = renamedFile; // Update reference
            }
            
            // Delete file
            if (file.delete()) {
                System.out.println("File deleted successfully");
            }
            
        } catch (IOException e) {
            System.err.println("Error with file operations: " + e.getMessage());
        }
    }
    
    /**
     * Demonstrates directory operations
     */
    public static void demonstrateDirectoryOperations() {
        System.out.println("\n--- Directory Operations ---");
        
        File dir = new File("test_directory");
        
        // Create directory
        if (dir.mkdir()) {
            System.out.println("Directory created: " + dir.getName());
        }
        
        // Create files in directory
        try {
            File file1 = new File(dir, "file1.txt");
            File file2 = new File(dir, "file2.txt");
            
            file1.createNewFile();
            file2.createNewFile();
            
            System.out.println("Files created in directory");
            
            // List directory contents
            System.out.println("Directory contents:");
            File[] files = dir.listFiles();
            if (files != null) {
                for (File f : files) {
                    System.out.println("  " + f.getName() + 
                                     (f.isDirectory() ? " (dir)" : " (file)"));
                }
            }
            
            // Clean up
            file1.delete();
            file2.delete();
            dir.delete();
            System.out.println("Directory and files deleted");
            
        } catch (IOException e) {
            System.err.println("Error with directory operations: " + e.getMessage());
        }
    }
}
