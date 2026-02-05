# Input/Output Interview Questions

## Basic Questions

### 1. What are the different types of streams in Java?
Java provides two main types of streams:
- **Byte Streams**: Handle raw binary data (8-bit bytes)
  - InputStream and OutputStream classes
  - FileInputStream, FileOutputStream
  - BufferedInputStream, BufferedOutputStream
- **Character Streams**: Handle character data (16-bit Unicode)
  - Reader and Writer classes
  - FileReader, FileWriter
  - BufferedReader, BufferedWriter

### 2. What is the difference between byte streams and character streams?
**Byte Streams**:
- Handle raw binary data
- Work with 8-bit bytes
- Used for images, audio, binary files
- Classes: InputStream, OutputStream

**Character Streams**:
- Handle character data with encoding
- Work with 16-bit Unicode characters
- Used for text files
- Classes: Reader, Writer
- Automatically handle character encoding

### 3. What is the purpose of buffered streams?
Buffered streams improve performance by:
- **Reducing I/O operations**: Buffer data in memory
- **Minimizing system calls**: Fewer calls to OS
- **Improving efficiency**: Especially for small, frequent reads/writes
- **Default buffer size**: Typically 8KB for most implementations

### 4. What are the standard I/O streams in Java?
Java provides three standard streams:
- **System.in**: Standard input (keyboard)
- **System.out**: Standard output (console)
- **System.err**: Standard error (console for error messages)

### 5. What is the difference between FileReader and FileInputStream?
**FileReader**:
- Character stream for reading text files
- Handles character encoding automatically
- Uses platform default encoding unless specified
- Reads characters, not bytes

**FileInputStream**:
- Byte stream for reading binary files
- Reads raw bytes
- No encoding handling
- Suitable for images, audio, binary data

## Intermediate Questions

### 6. What is try-with-resources?
Try-with-resources is a Java 7 feature that:
- **Automatically closes resources**: Implements AutoCloseable interface
- **Simplifies resource management**: No explicit close() needed
- **Guarantees closure**: Even if exceptions occur
- **Supports multiple resources**: Separated by semicolons

```java
try (BufferedReader reader = new BufferedReader(new FileReader("file.txt"))) {
    // Use reader
} // Automatically closed
```

### 7. What is the difference between File and Path?
**File** (java.io.File):
- Legacy file representation
- Platform-dependent path handling
- Limited functionality
- Mutable objects

**Path** (java.nio.file.Path):
- Modern file representation (NIO.2)
- Platform-independent path handling
- Rich functionality (copy, move, delete)
- Immutable objects

### 8. What are the different file access modes?
- **Read-only**: Only reading allowed
- **Write-only**: Only writing allowed
- **Read-write**: Both reading and writing
- **Append**: Writing at end of file
- **Binary**: Raw byte access
- **Text**: Character access with encoding

### 9. What is the purpose of the Scanner class?
Scanner class provides:
- **Token-based parsing**: Breaks input into tokens
- **Type-safe parsing**: nextInt(), nextDouble(), etc.
- **Multiple input sources**: Files, strings, streams
- **Pattern matching**: Regular expression support
- **Locale support**: Culture-specific parsing

### 10. What is character encoding?
Character encoding defines:
- **Character to byte mapping**: How characters are stored
- **Common encodings**: UTF-8, UTF-16, ISO-8859-1
- **UTF-8**: Variable-width, backward compatible with ASCII
- **UTF-16**: Fixed-width, efficient for non-Latin scripts
- **Importance**: Critical for correct text handling

## Advanced Questions

### 11. What is the difference between Serializable and Externalizable?
**Serializable**:
- Marker interface
- Default serialization
- Automatic field serialization
- Less control over process
- Includes serialVersionUID

**Externalizable**:
- Extends Serializable
- Custom serialization logic
- Programmer controls what to serialize
- Better performance
- Must implement readExternal() and writeExternal()

### 12. What are memory-mapped files?
Memory-mapped files provide:
- **Direct memory access**: File mapped to memory
- **High performance**: Zero-copy I/O
- **Large file support**: Files larger than available memory
- **OS-level optimization**: Uses virtual memory
- **Random access**: Efficient random access patterns

```java
try (RandomAccessFile file = new RandomAccessFile("large.dat", "rw");
     FileChannel channel = file.getChannel()) {
    
    MappedByteBuffer buffer = channel.map(
        FileChannel.MapMode.READ_WRITE, 0, channel.size());
    
    // Direct memory access
    buffer.put(0, (byte) 42);
}
```

### 13. What is the NIO.2 API?
NIO.2 (New I/O 2) introduced in Java 7:
- **Path interface**: Modern file path representation
- **Files utility class**: Static methods for file operations
- **Asynchronous I/O**: Non-blocking operations
- **WatchService**: File system change notifications
- **Better exception handling**: More specific exceptions

### 14. What is the difference between synchronous and asynchronous I/O?
**Synchronous I/O**:
- Blocking operations
- Thread waits for completion
- Simple programming model
- Lower throughput
- Traditional I/O approach

**Asynchronous I/O**:
- Non-blocking operations
- Callback or future-based
- Higher throughput
- More complex programming
- Modern I/O approach

### 15. What is the purpose of the Console class?
Console class provides:
- **Secure password input**: readPassword() method
- **Formatted output**: printf() and format() methods
- **Character encoding**: Proper encoding handling
- **Line editing**: Basic line editing capabilities
- **Platform-specific**: May not be available in all environments

## Practical Questions

### 16. How do you read a file line by line?
```java
// Using BufferedReader (traditional)
try (BufferedReader reader = new BufferedReader(new FileReader("file.txt"))) {
    String line;
    while ((line = reader.readLine()) != null) {
        System.out.println(line);
    }
}

// Using Files class (Java 8+)
List<String> lines = Files.readAllLines(Paths.get("file.txt"));
lines.forEach(System.out::println);

// Using streams (Java 8+)
try (Stream<String> lines = Files.lines(Paths.get("file.txt"))) {
    lines.forEach(System.out::println);
}
```

### 17. How do you write to a file?
```java
// Using FileWriter
try (FileWriter writer = new FileWriter("output.txt")) {
    writer.write("Hello, World!");
    writer.newLine();
    writer.write("This is a test.");
}

// Using BufferedWriter (more efficient)
try (BufferedWriter writer = new BufferedWriter(new FileWriter("output.txt"))) {
    writer.write("Hello, World!");
    writer.newLine();
    writer.write("This is a test.");
}

// Using Files class (Java 7+)
Files.write(Paths.get("output.txt"), 
           "Hello, World!".getBytes(StandardCharsets.UTF_8));
```

### 18. How do you copy a file?
```java
// Traditional way
try (InputStream in = new FileInputStream("source.txt");
     OutputStream out = new FileOutputStream("dest.txt")) {
    
    byte[] buffer = new byte[1024];
    int bytesRead;
    while ((bytesRead = in.read(buffer)) != -1) {
        out.write(buffer, 0, bytesRead);
    }
}

// Using NIO.2 (Java 7+)
Files.copy(Paths.get("source.txt"), 
          Paths.get("dest.txt"),
          StandardCopyOption.REPLACE_EXISTING);
```

### 19. How do you handle different character encodings?
```java
// Specify encoding when reading
try (InputStreamReader reader = new InputStreamReader(
        new FileInputStream("file.txt"), StandardCharsets.UTF_8)) {
    
    int ch;
    while ((ch = reader.read()) != -1) {
        System.out.print((char) ch);
    }
}

// Using Files class with encoding
List<String> lines = Files.readAllLines(
    Paths.get("file.txt"), 
    StandardCharsets.UTF_8);
```

### 20. How do you read a large file efficiently?
```java
// Using buffered reading
try (BufferedReader reader = new BufferedReader(
        new FileReader("large.txt"))) {
    
    String line;
    while ((line = reader.readLine()) != null) {
        // Process line
    }
}

// Using memory-mapped file for very large files
try (RandomAccessFile file = new RandomAccessFile("large.txt", "r");
     FileChannel channel = file.getChannel()) {
    
    MappedByteBuffer buffer = channel.map(
        FileChannel.MapMode.READ_ONLY, 0, channel.size());
    
    // Process buffer
}
```

### 21. How do you implement a custom file filter?
```java
// Using FilenameFilter
File[] txtFiles = dir.listFiles(new FilenameFilter() {
    @Override
    public boolean accept(File dir, String name) {
        return name.endsWith(".txt");
    }
});

// Using FileFilter
File[] directories = dir.listFiles(new FileFilter() {
    @Override
    public boolean accept(File pathname) {
        return pathname.isDirectory();
    }
});

// Using lambda expressions (Java 8+)
File[] txtFiles = dir.listFiles((dir, name) -> name.endsWith(".txt"));
File[] directories = dir.listFiles(File::isDirectory);
```

### 22. How do you monitor file system changes?
```java
try (WatchService watchService = FileSystems.getDefault().newWatchService()) {
    
    Path dir = Paths.get("watched_directory");
    dir.register(watchService, 
                StandardWatchEventKinds.ENTRY_CREATE,
                StandardWatchEventKinds.ENTRY_DELETE,
                StandardWatchEventKinds.ENTRY_MODIFY);
    
    while (true) {
        WatchKey key = watchService.take();
        
        for (WatchEvent<?> event : key.pollEvents()) {
            WatchEvent.Kind<?> kind = event.kind();
            Path fileName = (Path) event.context();
            
            System.out.println(kind + ": " + fileName);
        }
        
        key.reset();
    }
}
```

### 23. How do you implement asynchronous file I/O?
```java
// Using AsynchronousFileChannel
try (AsynchronousFileChannel channel = AsynchronousFileChannel.open(
        Paths.get("file.txt"), 
        StandardOpenOption.READ)) {
    
    ByteBuffer buffer = ByteBuffer.allocate(1024);
    
    Future<Integer> result = channel.read(buffer, 0);
    
    while (!result.isDone()) {
        // Do other work
    }
    
    int bytesRead = result.get();
    buffer.flip();
    
    // Process buffer
}
```

### 24. How do you compress and decompress files?
```java
// Compress file
try (FileOutputStream fos = new FileOutputStream("compressed.gz");
     GZIPOutputStream gzos = new GZIPOutputStream(fos);
     FileInputStream fis = new FileInputStream("file.txt")) {
    
    byte[] buffer = new byte[1024];
    int bytesRead;
    
    while ((bytesRead = fis.read(buffer)) != -1) {
        gzos.write(buffer, 0, bytesRead);
    }
}

// Decompress file
try (FileInputStream fis = new FileInputStream("compressed.gz");
     GZIPInputStream gzis = new GZIPInputStream(fis);
     FileOutputStream fos = new FileOutputStream("decompressed.txt")) {
    
    byte[] buffer = new byte[1024];
    int bytesRead;
    
    while ((bytesRead = gzis.read(buffer)) != -1) {
        fos.write(buffer, 0, bytesRead);
    }
}
```

### 25. How do you implement a file transfer protocol?
```java
public class FileTransfer {
    
    public static void sendFile(Socket socket, File file) throws IOException {
        try (FileInputStream fis = new FileInputStream(file);
             DataOutputStream dos = new DataOutputStream(socket.getOutputStream())) {
            
            // Send file name and size
            dos.writeUTF(file.getName());
            dos.writeLong(file.length());
            
            // Send file content
            byte[] buffer = new byte[4096];
            int bytesRead;
            
            while ((bytesRead = fis.read(buffer)) != -1) {
                dos.write(buffer, 0, bytesRead);
            }
        }
    }
    
    public static void receiveFile(Socket socket, String destination) throws IOException {
        try (DataInputStream dis = new DataInputStream(socket.getInputStream());
             FileOutputStream fos = new FileOutputStream(destination)) {
            
            // Receive file name and size
            String fileName = dis.readUTF();
            long fileSize = dis.readLong();
            
            // Receive file content
            byte[] buffer = new byte[4096];
            long totalRead = 0;
            int bytesRead;
            
            while (totalRead < fileSize && 
                   (bytesRead = dis.read(buffer)) != -1) {
                fos.write(buffer, 0, bytesRead);
                totalRead += bytesRead;
            }
        }
    }
}
```

## Performance Questions

### 26. How do you optimize file I/O performance?
**Buffering**: Use buffered streams
**Batch operations**: Read/write in chunks
**Memory mapping**: For large files
**Asynchronous I/O**: Non-blocking operations
**Appropriate buffer size**: Tune buffer size
**Avoid unnecessary operations**: Minimize I/O calls
**Use NIO.2**: Modern I/O API
**Compression**: For text files

### 27. What are the best practices for file I/O?
**Use try-with-resources**: Automatic resource management
**Choose appropriate stream type**: Byte vs character
**Specify encoding**: Explicit character encoding
**Buffer I/O operations**: Use buffered streams
**Handle exceptions**: Proper error handling
**Close resources**: Always close streams
**Validate paths**: Check file existence
**Use modern APIs**: Prefer NIO.2 over legacy I/O

### 28. How do you handle large file processing?
**Stream processing**: Process line by line
**Memory mapping**: For random access
**Chunked processing**: Process in chunks
**Temporary files**: Use intermediate storage
**Parallel processing**: Use multiple threads
**Progress tracking**: Monitor progress
**Memory management**: Avoid loading entire file

### 29. What is the difference between FileInputStream and Files.newInputStream?
**FileInputStream**:
- Traditional I/O API
- Blocking operations
- Simple interface
- Less flexible

**Files.newInputStream**:
- NIO.2 API
- More options (StandardOpenOption)
- Better integration with Path
- More flexible

### 30. How do you implement file locking?
```java
// Using FileChannel for file locking
try (FileChannel channel = FileChannel.open(
        Paths.get("file.txt"), 
        StandardOpenOption.WRITE)) {
    
    FileLock lock = channel.tryLock();
    
    if (lock != null) {
        try {
            // File operations while locked
            ByteBuffer buffer = ByteBuffer.wrap("Data".getBytes());
            channel.write(buffer);
        } finally {
            lock.release();
        }
    } else {
        System.out.println("File is locked by another process");
    }
}
```

## Real-World Scenarios

### 31. How would you implement a log file analyzer?
```java
public class LogAnalyzer {
    
    public static void analyzeLogFile(String logFile) throws IOException {
        Map<String, Integer> errorCounts = new HashMap<>();
        List<String> criticalErrors = new ArrayList<>();
        
        try (Stream<String> lines = Files.lines(Paths.get(logFile))) {
            lines.forEach(line -> {
                if (line.contains("ERROR")) {
                    String errorType = extractErrorType(line);
                    errorCounts.merge(errorType, 1, Integer::sum);
                    
                    if (line.contains("CRITICAL")) {
                        criticalErrors.add(line);
                    }
                }
            });
        }
        
        // Generate report
        System.out.println("Error Analysis:");
        errorCounts.entrySet().stream()
            .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
            .forEach(entry -> 
                System.out.println(entry.getKey() + ": " + entry.getValue()));
        
        System.out.println("\nCritical Errors:");
        criticalErrors.forEach(System.out::println);
    }
    
    private static String extractErrorType(String line) {
        // Extract error type from log line
        return line.split("\\s+")[3]; // Simplified
    }
}
```

### 32. How would you implement a file backup system?
```java
public class FileBackup {
    
    public static void backupDirectory(Path source, Path backup) throws IOException {
        if (!Files.exists(backup)) {
            Files.createDirectories(backup);
        }
        
        try (Stream<Path> paths = Files.walk(source)) {
            paths.filter(path -> !Files.isDirectory(path))
                 .forEach(path -> {
                     try {
                         Path relative = source.relativize(path);
                         Path target = backup.resolve(relative);
                         
                         Files.createDirectories(target.getParent());
                         Files.copy(path, target, StandardCopyOption.REPLACE_EXISTING);
                         
                         System.out.println("Backed up: " + path);
                     } catch (IOException e) {
                         System.err.println("Error backing up " + path + ": " + e.getMessage());
                     }
                 });
        }
    }
    
    public static void incrementalBackup(Path source, Path backup) throws IOException {
        Path timestampFile = backup.resolve(".last_backup");
        
        long lastBackup = 0;
        if (Files.exists(timestampFile)) {
            lastBackup = Files.getLastModifiedTime(timestampFile).toMillis();
        }
        
        try (Stream<Path> paths = Files.walk(source)) {
            paths.filter(path -> !Files.isDirectory(path))
                 .filter(path -> Files.getLastModifiedTime(path).toMillis() > lastBackup)
                 .forEach(path -> {
                     try {
                         Path relative = source.relativize(path);
                         Path target = backup.resolve(relative);
                         
                         Files.createDirectories(target.getParent());
                         Files.copy(path, target, StandardCopyOption.REPLACE_EXISTING);
                         
                         System.out.println("Incremental backup: " + path);
                     } catch (IOException e) {
                         System.err.println("Error in incremental backup " + path + ": " + e.getMessage());
                     }
                 });
        }
        
        // Update timestamp
        Files.write(timestampFile, String.valueOf(System.currentTimeMillis()).getBytes());
    }
}
```

### 33. How would you implement a configuration file parser?
```java
public class ConfigParser {
    
    public static Map<String, String> parseProperties(String configFile) throws IOException {
        Map<String, String> properties = new HashMap<>();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(configFile))) {
            String line;
            
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                
                // Skip comments and empty lines
                if (line.isEmpty() || line.startsWith("#")) {
                    continue;
                }
                
                // Parse key=value pairs
                int separatorIndex = line.indexOf('=');
                if (separatorIndex > 0) {
                    String key = line.substring(0, separatorIndex).trim();
                    String value = line.substring(separatorIndex + 1).trim();
                    
                    // Remove quotes if present
                    if (value.startsWith("\"") && value.endsWith("\"")) {
                        value = value.substring(1, value.length() - 1);
                    }
                    
                    properties.put(key, value);
                }
            }
        }
        
        return properties;
    }
    
    public static void saveProperties(Map<String, String> properties, String configFile) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(configFile))) {
            // Write header
            writer.write("# Configuration File");
            writer.newLine();
            writer.write("# Generated at: " + new Date());
            writer.newLine();
            writer.newLine();
            
            // Write properties
            for (Map.Entry<String, String> entry : properties.entrySet()) {
                writer.write(entry.getKey() + "=" + entry.getValue());
                writer.newLine();
            }
        }
    }
}
```

### 34. How would you implement a file synchronization system?
```java
public class FileSynchronizer {
    
    public static void synchronizeDirectories(Path source, Path target) throws IOException {
        if (!Files.exists(target)) {
            Files.createDirectories(target);
        }
        
        // Synchronize files from source to target
        try (Stream<Path> sourcePaths = Files.walk(source)) {
            sourcePaths.filter(path -> !Files.isDirectory(path))
                     .forEach(sourcePath -> {
                         try {
                             Path relative = source.relativize(sourcePath);
                             Path targetPath = target.resolve(relative);
                             
                             if (!Files.exists(targetPath) || 
                                 Files.getLastModifiedTime(sourcePath).compareTo(
                                     Files.getLastModifiedTime(targetPath)) > 0) {
                                 
                                 Files.createDirectories(targetPath.getParent());
                                 Files.copy(sourcePath, targetPath, 
                                           StandardCopyOption.REPLACE_EXISTING);
                                 
                                 System.out.println("Synced: " + sourcePath);
                             }
                         } catch (IOException e) {
                             System.err.println("Error syncing " + sourcePath + ": " + e.getMessage());
                         }
                     });
        }
        
        // Remove files from target that don't exist in source
        try (Stream<Path> targetPaths = Files.walk(target)) {
            targetPaths.filter(path -> !Files.isDirectory(path))
                     .forEach(targetPath -> {
                         try {
                             Path relative = target.relativize(targetPath);
                             Path sourcePath = source.resolve(relative);
                             
                             if (!Files.exists(sourcePath)) {
                                 Files.delete(targetPath);
                                 System.out.println("Removed: " + targetPath);
                             }
                         } catch (IOException e) {
                             System.err.println("Error removing " + targetPath + ": " + e.getMessage());
                         }
                     });
        }
    }
}
```

### 35. How would you implement a file compression utility?
```java
public class FileCompressor {
    
    public static void compressFile(String inputFile, String outputFile) throws IOException {
        try (FileInputStream fis = new FileInputStream(inputFile);
             FileOutputStream fos = new FileOutputStream(outputFile);
             GZIPOutputStream gzos = new GZIPOutputStream(fos)) {
            
            byte[] buffer = new byte[8192];
            int bytesRead;
            
            while ((bytesRead = fis.read(buffer)) != -1) {
                gzos.write(buffer, 0, bytesRead);
            }
            
            System.out.println("Compressed: " + inputFile + " -> " + outputFile);
        }
    }
    
    public static void decompressFile(String inputFile, String outputFile) throws IOException {
        try (FileInputStream fis = new FileInputStream(inputFile);
             GZIPInputStream gzis = new GZIPInputStream(fis);
             FileOutputStream fos = new FileOutputStream(outputFile)) {
            
            byte[] buffer = new byte[8192];
            int bytesRead;
            
            while ((bytesRead = gzis.read(buffer)) != -1) {
                fos.write(buffer, 0, bytesRead);
            }
            
            System.out.println("Decompressed: " + inputFile + " -> " + outputFile);
        }
    }
    
    public static void compressDirectory(String inputDir, String outputFile) throws IOException {
        try (FileOutputStream fos = new FileOutputStream(outputFile);
             ZipOutputStream zos = new ZipOutputStream(fos)) {
            
            Path inputPath = Paths.get(inputDir);
            
            try (Stream<Path> paths = Files.walk(inputPath)) {
                paths.filter(path -> !Files.isDirectory(path))
                     .forEach(path -> {
                         try {
                             String entryName = inputPath.relativize(path).toString();
                             ZipEntry entry = new ZipEntry(entryName);
                             
                             zos.putNextEntry(entry);
                             Files.copy(path, zos);
                             zos.closeEntry();
                             
                             System.out.println("Added to zip: " + entryName);
                         } catch (IOException e) {
                             System.err.println("Error adding " + path + " to zip: " + e.getMessage());
                         }
                     });
            }
        }
    }
}
```

## Summary

Java I/O is a fundamental aspect of Java programming. Key areas to master:
- **Stream Types**: Byte vs character streams
- **Buffering**: Performance optimization
- **Resource Management**: Try-with-resources
- **File Operations**: Create, read, write, delete
- **Character Encoding**: Proper text handling
- **NIO.2**: Modern I/O API
- **Asynchronous I/O**: Non-blocking operations
- **File System Operations**: Directory traversal, file watching
- **Performance**: Optimization techniques
- **Error Handling**: Proper exception management

Understanding I/O is essential for:
- File processing applications
- Network programming
- Data persistence
- Configuration management
- Logging systems
- Data compression
- File synchronization
- Performance optimization

Mastering Java I/O enables building robust, efficient applications that handle data effectively.
