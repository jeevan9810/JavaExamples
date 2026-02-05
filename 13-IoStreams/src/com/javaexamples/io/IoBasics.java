/**
 * IoBasics - Comprehensive demonstration of Java I/O fundamentals
 * 
 * This program demonstrates:
 * - File I/O operations
 * - Stream I/O (byte and character streams)
 * - Reader and Writer classes
 * - Buffering for performance
 * - File operations (create, delete, copy, move)
 * - Directory operations
 * - Path operations (NIO.2)
 * - Serialization and deserialization
 * - Resource management with try-with-resources
 */

import java.io.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class IoBasics {
    
    public static void main(String[] args) {
        System.out.println("=== Java I/O Fundamentals ===\n");
        
        // Demonstrate file I/O
        demonstrateFileIO();
        
        // Demonstrate stream I/O
        demonstrateStreamIO();
        
        // Demonstrate reader/writer
        demonstrateReaderWriter();
        
        // Demonstrate buffering
        demonstrateBuffering();
        
        // Demonstrate file operations
        demonstrateFileOperations();
        
        // Demonstrate directory operations
        demonstrateDirectoryOperations();
        
        // Demonstrate NIO.2 Path operations
        demonstrateNioPathOperations();
        
        // Demonstrate serialization
        demonstrateSerialization();
        
        // Demonstrate resource management
        demonstrateResourceManagement();
        
        System.out.println("I/O basics demonstration completed!");
    }
    
    // Demonstrate basic file I/O
    private static void demonstrateFileIO() {
        System.out.println("--- File I/O ---");
        
        try {
            // Write to file using FileOutputStream
            String content = "Hello, File I/O World!\nThis is a test file.";
            String fileName = "test_output.txt";
            
            try (FileOutputStream fos = new FileOutputStream(fileName)) {
                fos.write(content.getBytes(StandardCharsets.UTF_8));
            }
            
            System.out.println("Written to file: " + fileName);
            
            // Read from file using FileInputStream
            try (FileInputStream fis = new FileInputStream(fileName)) {
                byte[] buffer = new byte[fis.available()];
                fis.read(buffer);
                String readContent = new String(buffer, StandardCharsets.UTF_8);
                System.out.println("Read from file: " + readContent);
            }
            
            // File properties
            File file = new File(fileName);
            System.out.println("File exists: " + file.exists());
            System.out.println("File size: " + file.length() + " bytes");
            System.out.println("File path: " + file.getAbsolutePath());
            
        } catch (IOException e) {
            System.out.println("File I/O error: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // Demonstrate stream I/O
    private static void demonstrateStreamIO() {
        System.out.println("--- Stream I/O ---");
        
        try {
            String fileName = "stream_test.txt";
            
            // Write using DataOutputStream
            try (DataOutputStream dos = new DataOutputStream(
                    new FileOutputStream(fileName))) {
                
                dos.writeUTF("Hello");
                dos.writeInt(42);
                dos.writeDouble(3.14);
                dos.writeBoolean(true);
            }
            
            System.out.println("Written data to file: " + fileName);
            
            // Read using DataInputStream
            try (DataInputStream dis = new DataInputStream(
                    new FileInputStream(fileName))) {
                
                String text = dis.readUTF();
                int number = dis.readInt();
                double decimal = dis.readDouble();
                boolean flag = dis.readBoolean();
                
                System.out.println("Read from file:");
                System.out.println("  Text: " + text);
                System.out.println("  Number: " + number);
                System.out.println("  Double: " + decimal);
                System.out.println("  Boolean: " + flag);
            }
            
        } catch (IOException e) {
            System.out.println("Stream I/O error: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // Demonstrate Reader and Writer
    private static void demonstrateReaderWriter() {
        System.out.println("--- Reader and Writer ---");
        
        try {
            String fileName = "reader_writer_test.txt";
            String[] lines = {
                "First line of text",
                "Second line of text",
                "Third line of text"
            };
            
            // Write using BufferedWriter
            try (BufferedWriter writer = new BufferedWriter(
                    new FileWriter(fileName))) {
                
                for (String line : lines) {
                    writer.write(line);
                    writer.newLine();
                }
            }
            
            System.out.println("Written lines to file: " + fileName);
            
            // Read using BufferedReader
            try (BufferedReader reader = new BufferedReader(
                    new FileReader(fileName))) {
                
                System.out.println("Read from file:");
                String line;
                int lineNumber = 1;
                while ((line = reader.readLine()) != null) {
                    System.out.println("  Line " + lineNumber + ": " + line);
                    lineNumber++;
                }
            }
            
        } catch (IOException e) {
            System.out.println("Reader/Writer error: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // Demonstrate buffering
    private static void demonstrateBuffering() {
        System.out.println("--- Buffering ---");
        
        try {
            String fileName = "buffer_test.txt";
            String content = "This is a test of buffering functionality.\n".repeat(1000);
            
            // Write without buffering
            long startTime = System.currentTimeMillis();
            try (FileWriter writer = new FileWriter(fileName + "_unbuffered")) {
                writer.write(content);
            }
            long unbufferedTime = System.currentTimeMillis() - startTime;
            
            // Write with buffering
            startTime = System.currentTimeMillis();
            try (BufferedWriter bufferedWriter = new BufferedWriter(
                    new FileWriter(fileName + "_buffered"))) {
                bufferedWriter.write(content);
            }
            long bufferedTime = System.currentTimeMillis() - startTime;
            
            System.out.println("Unbuffered write time: " + unbufferedTime + " ms");
            System.out.println("Buffered write time: " + bufferedTime + " ms");
            System.out.println("Buffering is " + 
                             (unbufferedTime / bufferedTime) + "x faster");
            
            // Read with buffering
            try (BufferedReader reader = new BufferedReader(
                    new FileReader(fileName + "_buffered"))) {
                
                String line;
                int count = 0;
                while ((line = reader.readLine()) != null && count < 5) {
                    System.out.println("  Buffered read " + (++count) + ": " + line);
                }
            }
            
        } catch (IOException e) {
            System.out.println("Buffering error: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // Demonstrate file operations
    private static void demonstrateFileOperations() {
        System.out.println("--- File Operations ---");
        
        try {
            // Create new file
            File newFile = new File("new_file.txt");
            if (newFile.createNewFile()) {
                System.out.println("Created new file: " + newFile.getName());
            } else {
                System.out.println("File already exists: " + newFile.getName());
            }
            
            // Write content to new file
            try (FileWriter writer = new FileWriter(newFile)) {
                writer.write("This is a new file for testing operations.");
            }
            
            // Copy file
            File copiedFile = new File("copied_file.txt");
            Files.copy(newFile.toPath(), copiedFile.toPath());
            System.out.println("Copied file: " + copiedFile.getName());
            
            // Move file
            File movedFile = new File("moved_file.txt");
            Files.move(newFile.toPath(), movedFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Moved file: " + movedFile.getName());
            
            // Get file information
            BasicFileAttributes attrs = Files.readAttributes(newFile.toPath());
            System.out.println("File size: " + attrs.size());
            System.out.println("Creation time: " + attrs.creationTime());
            System.out.println("Last modified: " + attrs.lastModifiedTime());
            
            // Delete files
            Files.deleteIfExists(copiedFile.toPath());
            Files.deleteIfExists(movedFile.toPath());
            System.out.println("Cleaned up test files");
            
        } catch (IOException e) {
            System.out.println("File operations error: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // Demonstrate directory operations
    private static void demonstrateDirectoryOperations() {
        System.out.println("--- Directory Operations ---");
        
        try {
            // Create directory
            Path newDir = Paths.get("test_directory");
            Files.createDirectories(newDir);
            System.out.println("Created directory: " + newDir);
            
            // Create files in directory
            for (int i = 1; i <= 3; i++) {
                Path file = newDir.resolve("file" + i + ".txt");
                Files.write(file, ("Content of file " + i).getBytes());
            }
            
            // List directory contents
            System.out.println("Directory contents:");
            try (DirectoryStream<Path> stream = Files.newDirectoryStream(newDir)) {
                for (Path path : stream) {
                    System.out.println("  " + path.getFileName() + 
                                     " (" + Files.size(path) + " bytes)");
                }
            }
            
            // Filter directory contents
            System.out.println("\nText files only:");
            try (DirectoryStream<Path> stream = Files.newDirectoryStream(
                    newDir, "*.txt")) {
                for (Path path : stream) {
                    System.out.println("  " + path.getFileName());
                }
            }
            
            // Delete directory and contents
            Files.walk(newDir)
                .sorted(Comparator.reverseOrder())
                .forEach(path -> {
                    try {
                        Files.delete(path);
                        System.out.println("Deleted: " + path);
                    } catch (IOException e) {
                        System.out.println("Failed to delete: " + path);
                    }
                });
            
        } catch (IOException e) {
            System.out.println("Directory operations error: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // Demonstrate NIO.2 Path operations
    private static void demonstrateNioPathOperations() {
        System.out.println("--- NIO.2 Path Operations ---");
        
        try {
            // Path operations
            Path path = Paths.get("nio_test.txt");
            Path absolutePath = path.toAbsolutePath();
            Path normalizedPath = path.normalize();
            Path parentPath = path.getParent();
            Path fileName = path.getFileName();
            
            System.out.println("Path: " + path);
            System.out.println("Absolute path: " + absolutePath);
            System.out.println("Normalized path: " + normalizedPath);
            System.out.println("Parent: " + parentPath);
            System.out.println("Filename: " + fileName);
            
            // Path operations
            Path resolvedPath = parentPath.resolve("sibling.txt");
            System.out.println("Resolved path: " + resolvedPath);
            
            // Create directories and files
            Path dirPath = Paths.get("nio_directory");
            Files.createDirectories(dirPath);
            
            Path filePath = dirPath.resolve("subdir").resolve("file.txt");
            Files.createDirectories(filePath.getParent());
            Files.write(filePath, "NIO.2 Path test content".getBytes());
            
            System.out.println("Created: " + filePath);
            
            // Copy with options
            Path copiedPath = dirPath.resolve("copied.txt");
            Files.copy(filePath, copiedPath, StandardCopyOption.COPY_ATTRIBUTES);
            
            System.out.println("Copied to: " + copiedPath);
            
            // Clean up
            Files.walk(dirPath)
                .sorted(Comparator.reverseOrder())
                .forEach(p -> {
                    try {
                        Files.delete(p);
                    } catch (IOException e) {
                        System.out.println("Failed to delete: " + p);
                    }
                });
            
        } catch (IOException e) {
            System.out.println("NIO.2 operations error: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // Demonstrate serialization
    private static void demonstrateSerialization() {
        System.out.println("--- Serialization ---");
        
        try {
            // Create test object
            SerializablePerson person = new SerializablePerson(
                "John Doe", 30, Arrays.asList("Java", "Python", "JavaScript"));
            
            // Serialize object
            String fileName = "serialized_person.dat";
            try (ObjectOutputStream oos = new ObjectOutputStream(
                    new FileOutputStream(fileName))) {
                
                oos.writeObject(person);
                System.out.println("Serialized object to: " + fileName);
            }
            
            // Deserialize object
            try (ObjectInputStream ois = new ObjectInputStream(
                    new FileInputStream(fileName))) {
                
                SerializablePerson deserializedPerson = (SerializablePerson) ois.readObject();
                System.out.println("Deserialized object: " + deserializedPerson);
                
                // Verify data integrity
                System.out.println("Objects equal: " + person.equals(deserializedPerson));
            }
            
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Serialization error: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // Demonstrate resource management
    private static void demonstrateResourceManagement() {
        System.out.println("--- Resource Management ---");
        
        // Traditional resource management
        System.out.println("Traditional resource management:");
        BufferedReader reader1 = null;
        try {
            reader1 = new BufferedReader(new FileReader("reader_writer_test.txt"));
            String line;
            int count = 0;
            while ((line = reader1.readLine()) != null && count < 3) {
                System.out.println("  " + line);
                count++;
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            if (reader1 != null) {
                try {
                    reader1.close();
                    System.out.println("Resource closed in finally block");
                } catch (IOException e) {
                    System.out.println("Error closing resource: " + e.getMessage());
                }
            }
        }
        
        // Try-with-resources (Java 7+)
        System.out.println("\nTry-with-resources:");
        try (BufferedReader reader2 = new BufferedReader(new FileReader("reader_writer_test.txt"))) {
            String line;
            int count = 0;
            while ((line = reader2.readLine()) != null && count < 3) {
                System.out.println("  " + line);
                count++;
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        // Resource automatically closed
        
        System.out.println("Resource automatically closed");
        
        System.out.println();
    }
}

// Serializable person class
class SerializablePerson implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String name;
    private int age;
    private List<String> skills;
    
    public SerializablePerson(String name, int age, List<String> skills) {
        this.name = name;
        this.age = age;
        this.skills = new ArrayList<>(skills);
    }
    
    public String getName() { return name; }
    public int getAge() { return age; }
    public List<String> getSkills() { return new ArrayList<>(skills); }
    
    @Override
    public String toString() {
        return String.format("Person{name='%s', age=%d, skills=%s}", 
                           name, age, skills);
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        SerializablePerson other = (SerializablePerson) obj;
        return age == other.age && 
               Objects.equals(name, other.name) && 
               Objects.equals(skills, other.skills);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(name, age, skills);
    }
}
