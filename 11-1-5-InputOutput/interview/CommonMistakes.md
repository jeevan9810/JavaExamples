# Common Mistakes with Input/Output

## 1. Not Closing Resources Properly

### Mistake
```java
public void readFile(String fileName) throws IOException {
    FileInputStream fis = new FileInputStream(fileName);
    // Use the stream
    byte[] buffer = new byte[1024];
    fis.read(buffer);
    // Forgot to close the stream!
}
```

### Problem
Not closing resources can lead to memory leaks and file handle exhaustion.

### Solution
```java
public void readFile(String fileName) throws IOException {
    try (FileInputStream fis = new FileInputStream(fileName)) {
        // Use the stream
        byte[] buffer = new byte[1024];
        fis.read(buffer);
    } // Automatically closed
}

// Or with finally block (before Java 7)
public void readFileLegacy(String fileName) throws IOException {
    FileInputStream fis = null;
    try {
        fis = new FileInputStream(fileName);
        byte[] buffer = new byte[1024];
        fis.read(buffer);
    } finally {
        if (fis != null) {
            try {
                fis.close();
            } catch (IOException e) {
                // Log error
            }
        }
    }
}
```

### Best Practice
Always use try-with-resources for automatic resource management.

## 2. Using Wrong Stream Type

### Mistake
```java
public void readTextFile(String fileName) throws IOException {
    // Using byte stream for text file
    FileInputStream fis = new FileInputStream(fileName);
    byte[] buffer = new byte[1024];
    fis.read(buffer);
    String content = new String(buffer); // Wrong encoding!
}
```

### Problem
Using byte streams for text files can cause encoding issues and incorrect character handling.

### Solution
```java
public void readTextFile(String fileName) throws IOException {
    // Use character stream for text files
    try (FileReader reader = new FileReader(fileName, StandardCharsets.UTF_8)) {
        char[] buffer = new char[1024];
        reader.read(buffer);
        String content = new String(buffer);
    }
}

// Or use BufferedReader for line-by-line reading
public void readTextFileLines(String fileName) throws IOException {
    try (BufferedReader reader = new BufferedReader(
            new FileReader(fileName, StandardCharsets.UTF_8))) {
        
        String line;
        while ((line = reader.readLine()) != null) {
            // Process line
        }
    }
}
```

### Best Practice
Use character streams for text files and byte streams for binary files.

## 3. Not Specifying Character Encoding

### Mistake
```java
public void writeFile(String fileName, String content) throws IOException {
    // Using platform default encoding
    try (FileWriter writer = new FileWriter(fileName)) {
        writer.write(content);
    }
}
```

### Problem
Not specifying encoding can cause issues when running on different platforms.

### Solution
```java
public void writeFile(String fileName, String content) throws IOException {
    // Specify UTF-8 encoding explicitly
    try (OutputStreamWriter writer = new OutputStreamWriter(
            new FileOutputStream(fileName), StandardCharsets.UTF_8)) {
        writer.write(content);
    }
}

// Or using Files class with encoding
public void writeFileModern(String fileName, String content) throws IOException {
    Files.write(Paths.get(fileName), 
               content.getBytes(StandardCharsets.UTF_8));
}
```

### Best Practice
Always specify character encoding explicitly, preferably UTF-8.

## 4. Not Handling I/O Exceptions Properly

### Mistake
```java
public void processFile(String fileName) {
    try {
        // File operations
        FileInputStream fis = new FileInputStream(fileName);
        // Process file
    } catch (Exception e) {
        // Generic exception handling
        System.out.println("Error occurred");
    }
}
```

### Problem
Generic exception handling doesn't provide useful information for debugging.

### Solution
```java
public void processFile(String fileName) {
    try (FileInputStream fis = new FileInputStream(fileName)) {
        // Process file
    } catch (FileNotFoundException e) {
        System.err.println("File not found: " + fileName);
    } catch (IOException e) {
        System.err.println("I/O error processing file: " + e.getMessage());
    } catch (Exception e) {
        System.err.println("Unexpected error: " + e.getMessage());
    }
}
```

### Best Practice
Handle specific exceptions appropriately and provide meaningful error messages.

## 5. Reading Large Files Inefficiently

### Mistake
```java
public String readLargeFile(String fileName) throws IOException {
    // Reading entire file into memory
    try (FileInputStream fis = new FileInputStream(fileName);
         ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
        
        byte[] buffer = new byte[1024];
        int bytesRead;
        while ((bytesRead = fis.read(buffer)) != -1) {
            baos.write(buffer, 0, bytesRead);
        }
        
        return baos.toString(); // Can cause OutOfMemoryError!
    }
}
```

### Problem
Loading large files entirely into memory can cause OutOfMemoryError.

### Solution
```java
public void processLargeFile(String fileName) throws IOException {
    // Process file line by line or in chunks
    try (BufferedReader reader = new BufferedReader(
            new FileReader(fileName, StandardCharsets.UTF_8))) {
        
        String line;
        while ((line = reader.readLine()) != null) {
            // Process each line individually
            processLine(line);
        }
    }
}

// Or process in chunks for binary files
public void processLargeBinaryFile(String fileName) throws IOException {
    try (FileInputStream fis = new FileInputStream(fileName)) {
        byte[] buffer = new byte[8192]; // 8KB buffer
        int bytesRead;
        
        while ((bytesRead = fis.read(buffer)) != -1) {
            // Process chunk
            processChunk(buffer, bytesRead);
        }
    }
}
```

### Best Practice
Process large files incrementally rather than loading them entirely into memory.

## 6. Not Using Buffered I/O

### Mistake
```java
public void writeManySmallWrites(String fileName) throws IOException {
    try (FileOutputStream fos = new FileOutputStream(fileName)) {
        // Many small writes - inefficient!
        for (int i = 0; i < 10000; i++) {
            fos.write(("Line " + i + "\n").getBytes());
        }
    }
}
```

### Problem
Many small writes without buffering are inefficient due to frequent system calls.

### Solution
```java
public void writeManySmallWrites(String fileName) throws IOException {
    // Use buffered output
    try (BufferedOutputStream bos = new BufferedOutputStream(
            new FileOutputStream(fileName))) {
        
        for (int i = 0; i < 10000; i++) {
            bos.write(("Line " + i + "\n").getBytes());
        }
    }
}

// Or use BufferedWriter for text
public void writeManyTextLines(String fileName) throws IOException {
    try (BufferedWriter writer = new BufferedWriter(
            new FileWriter(fileName, StandardCharsets.UTF_8))) {
        
        for (int i = 0; i < 10000; i++) {
            writer.write("Line " + i);
            writer.newLine();
        }
    }
}
```

### Best Practice
Use buffered streams for better performance with frequent I/O operations.

## 7. Not Checking File Existence Before Operations

### Mistake
```java
public void readFile(String fileName) throws IOException {
    // Assuming file exists
    try (FileInputStream fis = new FileInputStream(fileName)) {
        // Read file
    }
}
```

### Problem
Not checking file existence can lead to unexpected exceptions.

### Solution
```java
public void readFile(String fileName) throws IOException {
    File file = new File(fileName);
    
    if (!file.exists()) {
        throw new FileNotFoundException("File does not exist: " + fileName);
    }
    
    if (!file.canRead()) {
        throw new IOException("Cannot read file: " + fileName);
    }
    
    try (FileInputStream fis = new FileInputStream(file)) {
        // Read file
    }
}

// Or handle the exception gracefully
public Optional<String> readFileIfExists(String fileName) {
    File file = new File(fileName);
    
    if (!file.exists() || !file.canRead()) {
        return Optional.empty();
    }
    
    try (BufferedReader reader = new BufferedReader(
            new FileReader(file, StandardCharsets.UTF_8))) {
        
        StringBuilder content = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            content.append(line).append("\n");
        }
        
        return Optional.of(content.toString());
    } catch (IOException e) {
        return Optional.empty();
    }
}
```

### Best Practice
Check file existence and permissions before performing operations.

## 8. Mixing Character and Byte Streams Incorrectly

### Mistake
```java
public void mixedStreams(String fileName) throws IOException {
    // Wrong: mixing byte and character streams
    FileInputStream fis = new FileInputStream(fileName);
    InputStreamReader isr = new InputStreamReader(fis);
    
    // Then trying to read as bytes again
    byte[] buffer = new byte[1024];
    fis.read(buffer); // Stream already consumed by reader!
}
```

### Problem
Mixing streams incorrectly can cause data corruption and unexpected behavior.

### Solution
```java
public void correctStreamUsage(String fileName) throws IOException {
    // Use either byte streams or character streams, not both
    try (FileInputStream fis = new FileInputStream(fileName)) {
        // Use as byte stream
        byte[] buffer = new byte[1024];
        int bytesRead = fis.read(buffer);
    }
    
    // Or use as character stream
    try (FileReader reader = new FileReader(fileName, StandardCharsets.UTF_8)) {
        // Use as character stream
        char[] buffer = new char[1024];
        int charsRead = reader.read(buffer);
    }
}
```

### Best Practice
Choose one stream type and stick with it for the entire operation.

## 9. Not Handling End-of-Stream Properly

### Mistake
```java
public void readUntilEnd(String fileName) throws IOException {
    try (FileInputStream fis = new FileInputStream(fileName)) {
        byte[] buffer = new byte[1024];
        while (true) {
            int bytesRead = fis.read(buffer);
            // Not checking for -1 (end of stream)
            System.out.println("Read " + bytesRead + " bytes");
        }
    }
}
```

### Problem
Not checking for end-of-stream can cause infinite loops.

### Solution
```java
public void readUntilEnd(String fileName) throws IOException {
    try (FileInputStream fis = new FileInputStream(fileName)) {
        byte[] buffer = new byte[1024];
        int bytesRead;
        
        while ((bytesRead = fis.read(buffer)) != -1) {
            // Process bytesRead bytes
            processBytes(buffer, bytesRead);
        }
    }
}

// For character streams
public void readLinesUntilEnd(String fileName) throws IOException {
    try (BufferedReader reader = new BufferedReader(
            new FileReader(fileName, StandardCharsets.UTF_8))) {
        
        String line;
        while ((line = reader.readLine()) != null) {
            // Process line
            processLine(line);
        }
    }
}
```

### Best Practice
Always check for -1 (byte streams) or null (character streams) to detect end-of-stream.

## 10. Not Using Appropriate Buffer Size

### Mistake
```java
public void readWithSmallBuffer(String fileName) throws IOException {
    try (FileInputStream fis = new FileInputStream(fileName)) {
        byte[] buffer = new byte[1]; // Too small!
        
        int bytesRead;
        while ((bytesRead = fis.read(buffer)) != -1) {
            // Process one byte at a time - very inefficient
        }
    }
}
```

### Problem
Using very small buffers is inefficient due to frequent system calls.

### Solution
```java
public void readWithOptimalBuffer(String fileName) throws IOException {
    try (FileInputStream fis = new FileInputStream(fileName)) {
        // Use appropriate buffer size (typically 4KB-8KB)
        byte[] buffer = new byte[8192];
        
        int bytesRead;
        while ((bytesRead = fis.read(buffer)) != -1) {
            // Process chunk efficiently
            processBytes(buffer, bytesRead);
        }
    }
}

// Or let the system decide with buffered streams
public void readWithBufferedStream(String fileName) throws IOException {
    try (BufferedInputStream bis = new BufferedInputStream(
            new FileInputStream(fileName))) {
        
        byte[] buffer = new byte[8192];
        int bytesRead;
        
        while ((bytesRead = bis.read(buffer)) != -1) {
            processBytes(buffer, bytesRead);
        }
    }
}
```

### Best Practice
Use appropriate buffer sizes (typically 4KB-8KB) or let buffered streams handle it.

## 11. Not Handling File Permissions

### Mistake
```java
public void writeToProtectedFile(String fileName) throws IOException {
    // Assuming write permissions
    try (FileWriter writer = new FileWriter(fileName)) {
        writer.write("Content");
    }
}
```

### Problem
Not checking permissions can lead to unexpected exceptions.

### Solution
```java
public void writeToProtectedFile(String fileName) throws IOException {
    File file = new File(fileName);
    
    // Check if file exists and is writable
    if (file.exists() && !file.canWrite()) {
        throw new IOException("Cannot write to file: " + fileName);
    }
    
    // Check if parent directory is writable
    File parent = file.getParentFile();
    if (parent != null && !parent.canWrite()) {
        throw new IOException("Cannot create file in directory: " + parent.getPath());
    }
    
    try (FileWriter writer = new FileWriter(fileName)) {
        writer.write("Content");
    }
}
```

### Best Practice
Check file and directory permissions before performing operations.

## 12. Not Using Modern I/O APIs

### Mistake
```java
public void copyFileLegacy(String source, String destination) throws IOException {
    // Using old I/O API
    try (FileInputStream fis = new FileInputStream(source);
         FileOutputStream fos = new FileOutputStream(destination)) {
        
        byte[] buffer = new byte[1024];
        int bytesRead;
        
        while ((bytesRead = fis.read(buffer)) != -1) {
            fos.write(buffer, 0, bytesRead);
        }
    }
}
```

### Problem
Not using modern I/O APIs misses out on improved functionality and performance.

### Solution
```java
public void copyFileModern(String source, String destination) throws IOException {
    // Using NIO.2 API
    Files.copy(Paths.get(source), 
              Paths.get(destination),
              StandardCopyOption.REPLACE_EXISTING);
}

// Or with more options
public void copyFileWithOptions(String source, String destination) throws IOException {
    Path sourcePath = Paths.get(source);
    Path destPath = Paths.get(destination);
    
    // Copy with attributes
    Files.copy(sourcePath, destPath, 
              StandardCopyOption.COPY_ATTRIBUTES,
              StandardCopyOption.REPLACE_EXISTING);
}
```

### Best Practice
Use modern I/O APIs (NIO.2) when available for better functionality and performance.

## 13. Not Handling Concurrent Access

### Mistake
```java
public void sharedFileAccess(String fileName) throws IOException {
    // No synchronization for shared file access
    try (FileWriter writer = new FileWriter(fileName, true)) {
        writer.write("Data from thread " + Thread.currentThread().getId());
        writer.newLine();
    }
}
```

### Problem
Concurrent file access without synchronization can cause data corruption.

### Solution
```java
public void synchronizedFileAccess(String fileName) throws IOException {
    // Use file locking for concurrent access
    try (RandomAccessFile raf = new RandomAccessFile(fileName, "rw");
         FileChannel channel = raf.getChannel();
         FileLock lock = channel.lock()) { // Exclusive lock
        
        // Write data while holding lock
        raf.seek(raf.length()); // Append to end
        raf.writeBytes("Data from thread " + Thread.currentThread().getId() + "\n");
        
    } // Lock automatically released
}

// Or use synchronized method
public synchronized void synchronizedWrite(String fileName, String data) throws IOException {
    try (FileWriter writer = new FileWriter(fileName, true)) {
        writer.write(data);
        writer.newLine();
    }
}
```

### Best Practice
Use file locking or synchronization for concurrent file access.

## 14. Not Validating File Paths

### Mistake
```java
public void processUserFile(String userPath) throws IOException {
    // Using user-provided path without validation
    File file = new File(userPath);
    try (FileInputStream fis = new FileInputStream(file)) {
        // Process file
    }
}
```

### Problem
Not validating file paths can lead to security vulnerabilities and errors.

### Solution
```java
public void processUserFile(String userPath) throws IOException {
    // Validate and sanitize user path
    if (userPath == null || userPath.trim().isEmpty()) {
        throw new IllegalArgumentException("Invalid file path");
    }
    
    // Prevent path traversal attacks
    Path normalizedPath = Paths.get(userPath).normalize();
    if (normalizedPath.startsWith("../") || normalizedPath.isAbsolute()) {
        throw new SecurityException("Path traversal attempt detected");
    }
    
    // Restrict to specific directory
    Path baseDir = Paths.get("/safe/directory");
    Path fullPath = baseDir.resolve(normalizedPath).normalize();
    
    if (!fullPath.startsWith(baseDir)) {
        throw new SecurityException("Access denied to path: " + fullPath);
    }
    
    File file = fullPath.toFile();
    
    // Additional validation
    if (!file.exists()) {
        throw new FileNotFoundException("File not found: " + fullPath);
    }
    
    if (!file.canRead()) {
        throw new IOException("Cannot read file: " + fullPath);
    }
    
    try (FileInputStream fis = new FileInputStream(file)) {
        // Process file
    }
}
```

### Best Practice
Always validate and sanitize user-provided file paths.

## 15. Not Handling Temporary Files Properly

### Mistake
```java
public void processWithTempFile() throws IOException {
    // Creating temp file but not cleaning up
    File tempFile = File.createTempFile("temp", ".txt");
    
    // Use temp file
    try (FileWriter writer = new FileWriter(tempFile)) {
        writer.write("Temporary data");
    }
    
    // Forgot to delete temp file!
}
```

### Problem
Not cleaning up temporary files can waste disk space.

### Solution
```java
public void processWithTempFile() throws IOException {
    // Create temp file with delete-on-exit
    File tempFile = File.createTempFile("temp", ".txt");
    tempFile.deleteOnExit();
    
    try {
        // Use temp file
        try (FileWriter writer = new FileWriter(tempFile)) {
            writer.write("Temporary data");
        }
        
        // Process temp file
        processFile(tempFile);
        
    } finally {
        // Explicitly delete if possible
        if (tempFile.exists()) {
            tempFile.delete();
        }
    }
}

// Or use try-with-resources with custom AutoCloseable
public class TempFile implements AutoCloseable {
    private final File file;
    
    public TempFile(String prefix, String suffix) throws IOException {
        this.file = File.createTempFile(prefix, suffix);
    }
    
    public File getFile() {
        return file;
    }
    
    @Override
    public void close() {
        if (file.exists()) {
            file.delete();
        }
    }
}

// Usage
public void processWithAutoCloseableTempFile() throws IOException {
    try (TempFile tempFile = new TempFile("temp", ".txt")) {
        File file = tempFile.getFile();
        
        try (FileWriter writer = new FileWriter(file)) {
            writer.write("Temporary data");
        }
        
        processFile(file);
    } // Automatically deleted
}
```

### Best Practice
Always clean up temporary files, preferably using delete-on-exit or try-with-resources.

## Prevention Strategies

### Code Review Checklist
- [ ] Resources are properly closed (try-with-resources)
- [ ] Appropriate stream types are used
- [ ] Character encoding is specified
- [ ] Exceptions are handled specifically
- [ ] Large files are processed incrementally
- [ ] Buffered I/O is used for performance
- [ ] File existence is checked before operations
- [ ] Stream types are not mixed incorrectly
- [ ] End-of-stream is properly handled
- [ ] Appropriate buffer sizes are used
- [ ] File permissions are checked
- [ ] Modern I/O APIs are used when possible
- [ ] Concurrent access is handled properly
- [ ] File paths are validated
- [ ] Temporary files are cleaned up

### Development Best Practices
1. **Resource Management**: Always use try-with-resources
2. **Stream Selection**: Choose appropriate stream types
3. **Encoding**: Always specify character encoding
4. **Error Handling**: Handle exceptions specifically
5. **Performance**: Use buffered I/O and appropriate buffer sizes
6. **Security**: Validate file paths and check permissions
7. **Modern APIs**: Prefer NIO.2 over legacy I/O
8. **Concurrency**: Use file locking for shared access

### Testing Strategies
1. **Resource Testing**: Verify resources are closed
2. **Encoding Testing**: Test with different character sets
3. **Performance Testing**: Test with large files
4. **Error Testing**: Test error conditions
5. **Security Testing**: Test path traversal and permissions
6. **Concurrency Testing**: Test concurrent access

### Refactoring Guidelines
1. **Extract Resource Management**: Use try-with-resources
2. **Add Buffering**: Add buffered streams for performance
3. **Specify Encoding**: Add explicit character encoding
4. **Improve Error Handling**: Add specific exception handling
5. **Modernize APIs**: Replace legacy I/O with NIO.2

By avoiding these common mistakes and following best practices, you can create robust, efficient, and secure I/O operations in Java.
