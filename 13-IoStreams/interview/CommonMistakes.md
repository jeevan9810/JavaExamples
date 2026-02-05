# Common Mistakes with I/O and Streams

## 1. Not Closing Resources Properly

### Mistake
```java
// Forgetting to close resources
FileInputStream fis = new FileInputStream("file.txt");
byte[] data = new byte[fis.available()];
fis.read(data);
// fis.close() // Never called
```

### Problem
Resource leaks, file handles remain open, memory issues.

### Solution
```java
// Using try-with-resources (Java 7+)
try (FileInputStream fis = new FileInputStream("file.txt")) {
    byte[] data = new byte[fis.available()];
    fis.read(data);
    // Automatically closed
}

// Traditional approach with finally
FileInputStream fis = new FileInputStream("file.txt");
try {
    byte[] data = new byte[fis.available()];
    fis.read(data);
} finally {
    if (fis != null) {
        try {
            fis.close();
        } catch (IOException e) {
            // Log error
        }
    }
}
```

### Best Practice
Always use try-with-resources or proper finally blocks for resource management.

## 2. Using Wrong Stream for the Job

### Mistake
```java
// Using sequential stream for CPU-intensive task
List<Integer> numbers = new ArrayList<>();
for (int i = 0; i < 1000000; i++) {
    numbers.add(i);
}
long sum = numbers.stream().mapToInt(Integer::intValue).sum(); // Sequential
```

### Problem
Poor performance for large datasets, CPU-intensive operations.

### Solution
```java
// Using parallel stream for CPU-intensive task
long sum = numbers.parallelStream().mapToInt(Integer::intValue).sum(); // Parallel
```

### Best Practice
Choose stream type based on data size and operation characteristics.

## 3. Creating Infinite Streams Accidentally

### Mistake
```java
// Accidentally creating infinite stream
Stream<Integer> infiniteStream = Stream.generate(() -> 1);
infiniteStream.forEach(System.out::println); // Never terminates
```

### Problem
Program never terminates, consumes resources.

### Solution
```java
// Limit infinite streams
Stream<Integer> limitedStream = Stream.generate(() -> 1).limit(100);
limitedStream.forEach(System.out::println);

// Use findFirst() or findAny()
Optional<Integer> first = infiniteStream.findFirst();
```

### Best Practice
Always limit infinite streams or use short-circuiting operations.

## 4. Modifying Stream Source

### Mistake
```java
// Modifying collection while streaming
List<String> list = new ArrayList<>(Arrays.asList("A", "B", "C"));
list.stream().forEach(item -> {
    if (item.equals("B")) {
        list.add("D"); // ConcurrentModificationException
    }
});
```

### Problem
ConcurrentModificationException when modifying collection during iteration.

### Solution
```java
// Create new collection instead of modifying
List<String> result = list.stream()
    .map(item -> item.equals("B") ? "D" : item)
    .collect(Collectors.toList());

// Use removeIf with streams (Java 8+)
list.removeIf(item -> item.equals("B"));
```

### Best Practice
Don't modify the source collection while streaming.

## 5. Not Handling Stream Exceptions Properly

### Mistake
```java
// Ignoring checked exceptions in streams
List<String> numbers = Arrays.asList("1", "2", "three", "four");
numbers.stream()
    .map(Integer::parseInt) // Can throw NumberFormatException
    .collect(Collectors.toList()); // Exception not handled
```

### Problem
Unhandled exceptions cause program termination.

### Solution
```java
// Handle exceptions properly
List<Integer> numbers = Arrays.asList("1", "2", "three", "four");
List<Integer> parsed = numbers.stream()
    .map(str -> {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            return 0; // Default value
        }
    })
    .collect(Collectors.toList());

// Use exception handling methods
List<Integer> parsed = numbers.stream()
    .map(str -> {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            return 0;
        }
    })
    .collect(Collectors.toList());
```

### Best Practice
Always handle exceptions in stream operations appropriately.

## 6. Using Streams for Simple Operations

### Mistake
```java
// Using stream for simple sum
int sum = list.stream().mapToInt(Integer::intValue).sum();

// Using stream for finding maximum
Optional<Integer> max = list.stream().max(Integer::compareTo);
```

### Problem
Overhead of stream creation for simple operations.

### Solution
```java
// Use simple loops for simple operations
int sum = 0;
for (int num : list) {
    sum += num;
}

// Use built-in methods
int max = Collections.max(list);
```

### Best Practice
Use streams for complex operations, simple loops for basic ones.

## 7. Incorrect Buffer Usage

### Mistake
```java
// Not flushing buffer
BufferedWriter writer = new BufferedWriter(new FileWriter("file.txt"));
writer.write("Hello");
writer.write("World");
// writer.flush() // Never called
```

### Problem
Data may not be written to file immediately.

### Solution
```java
// Flush buffer when needed
BufferedWriter writer = new BufferedWriter(new FileWriter("file.txt"));
writer.write("Hello");
writer.write("World");
writer.flush(); // Ensure data is written
```

### Best Practice
Flush buffers appropriately, especially before closing.

## 8. Mixing Character and Byte Streams Incorrectly

### Mistake
```java
// Mixing Reader and InputStream incorrectly
try (InputStream is = new FileInputStream("file.txt");
     Reader reader = new InputStreamReader(is)) {
    // Reading bytes as characters without proper encoding
    int data = reader.read(); // May not work as expected
}
```

### Problem
Encoding issues, incorrect data interpretation.

### Solution
```java
// Specify encoding explicitly
try (InputStream is = new FileInputStream("file.txt");
     Reader reader = new InputStreamReader(is, StandardCharsets.UTF_8)) {
    int data = reader.read(); // Proper character reading
}
```

### Best Practice
Always specify character encoding when converting between byte and character streams.

## 9. Not Using NIO.2 Features Appropriately

### Mistake
```java
// Using traditional I/O for high-performance needs
FileInputStream fis = new FileInputStream("largefile.dat");
byte[] buffer = new byte[8192];
while (fis.read(buffer) != -1) {
    // Process buffer
}
```

### Problem
Missing benefits of NIO.2 channels and buffers.

### Solution
```java
// Using NIO.2 for better performance
try (FileChannel channel = FileChannel.open(Paths.get("largefile.dat"))) {
    ByteBuffer buffer = ByteBuffer.allocate(8192);
    while (channel.read(buffer) != -1) {
        buffer.flip();
        // Process buffer
        buffer.clear();
    }
}
```

### Best Practice
Use NIO.2 channels for high-performance I/O operations.

## 10. Stream Pipeline Inefficiency

### Mistake
```java
// Multiple passes over data
List<String> result = list.stream()
    .filter(s -> s.length() > 3)
    .map(String::toUpperCase)
    .filter(s -> s.startsWith("A"))
    .collect(Collectors.toList());
```

### Problem
Multiple iterations over data, poor performance.

### Solution
```java
// Combine operations efficiently
List<String> result = list.stream()
    .filter(s -> s.length() > 3 && s.startsWith("A"))
    .map(String::toUpperCase)
    .collect(Collectors.toList());
```

### Best Practice
Combine stream operations to minimize passes over data.

## 11. Not Considering Stream Short-Circuiting

### Mistake
```java
// Not using short-circuiting operations
List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David");
String found = names.stream()
    .filter(name -> name.startsWith("A"))
    .map(String::toUpperCase)
    .findFirst()
    .map(String::toLowerCase)
    .orElse("Not found"); // Unnecessary operation
```

### Problem
Unnecessary operations after finding result.

### Solution
```java
// Use short-circuiting properly
Optional<String> found = names.stream()
    .filter(name -> name.startsWith("A"))
    .findFirst();
```

### Best Practice
Use short-circuiting operations to avoid unnecessary processing.

## 12. Resource Cleanup Issues

### Mistake
```java
// Not cleaning up temporary files
Path tempFile = Files.createTempFile("temp", ".txt");
Files.write(tempFile, "data".getBytes());
// Process file...
// Files.deleteIfExists(tempFile); // Never called
```

### Problem
Temporary files accumulate, disk space issues.

### Solution
```java
// Use try-with-resources for temporary files
Path tempFile = null;
try {
    tempFile = Files.createTempFile("temp", ".txt");
    Files.write(tempFile, "data".getBytes());
    // Process file...
} finally {
    if (tempFile != null) {
        Files.deleteIfExists(tempFile);
    }
}
```

### Best Practice
Always clean up temporary resources, use try-with-resources.

## 13. Incorrect Exception Handling in I/O

### Mistake
```java
// Swallowing I/O exceptions
try {
    Files.copy(source, target);
} catch (IOException e) {
    // Empty catch block - exception lost
}
```

### Problem
Silent failures, debugging difficulties, data corruption.

### Solution
```java
// Proper exception handling
try {
    Files.copy(source, target);
} catch (IOException e) {
    logger.error("Failed to copy file", e);
    // Handle appropriately
    throw new RuntimeException("Copy failed", e);
}
```

### Best Practice
Always handle I/O exceptions properly, log errors, provide meaningful error messages.

## 14. Stream State Misuse

### Mistake
```java
// Reusing stream after terminal operation
Stream<String> stream = list.stream();
long count = stream.count();
List<String> collected = stream.collect(Collectors.toList()); // IllegalStateException
```

### Problem
Stream can only be used once after terminal operation.

### Solution
```java
// Create new stream if needed
Stream<String> stream1 = list.stream();
long count = stream1.count();

Stream<String> stream2 = list.stream();
List<String> collected = stream2.collect(Collectors.toList());
```

### Best Practice
Create new streams for each terminal operation.

## 15. Buffer Size Issues

### Mistake
```java
// Using very small buffer
byte[] buffer = new byte[1]; // Too small
FileInputStream fis = new FileInputStream("largefile.dat");
while (fis.read(buffer) != -1) {
    // Process single byte - inefficient
}
```

### Problem
Too many I/O operations, poor performance.

### Solution
```java
// Use appropriate buffer size
byte[] buffer = new byte[8192]; // 8K buffer
FileInputStream fis = new FileInputStream("largefile.dat");
while (fis.read(buffer) != -1) {
    // Process buffer efficiently
}
```

### Best Practice
Use appropriately sized buffers (8K, 16K, 32K) for I/O operations.

## 16. Not Considering Platform Differences

### Mistake
```java
// Assuming same line endings across platforms
String content = "Line1\nLine2\nLine3";
String[] lines = content.split("\n"); // May not work on Windows
```

### Problem
Platform-specific line ending issues.

### Solution
```java
// Use platform-independent line handling
try (BufferedReader reader = Files.newBufferedReader(Paths.get("file.txt"))) {
    String line;
    while ((line = reader.readLine()) != null) {
        // Process line - handles any platform
    }
}
```

### Best Practice
Use platform-independent I/O operations, handle line endings properly.

## 17. Stream Collector Misuse

### Mistake
```java
// Using wrong collector for the job
List<String> list = Arrays.asList("A", "B", "A", "C");
Set<String> set = list.stream().collect(Collectors.toSet()); // Loses duplicates
```

### Problem
Wrong collector choice, data loss.

### Solution
```java
// Use appropriate collector
Map<String, Long> counts = list.stream()
    .collect(Collectors.groupingBy(
        Function.identity(),
        Collectors.counting()
    ));
```

### Best Practice
Choose the right collector for the specific requirement.

## 18. File Encoding Issues

### Mistake
```java
// Assuming default encoding
FileReader reader = new FileReader("file.txt"); // Uses system default
String content = reader.readLine(); // May be garbled
```

### Problem
Encoding mismatches, data corruption.

### Solution
```java
// Specify encoding explicitly
try (BufferedReader reader = new BufferedReader(
        new InputStreamReader(
            new FileInputStream("file.txt"),
            StandardCharsets.UTF_8))) {
    String content = reader.readLine(); // Correct encoding
}
```

### Best Practice
Always specify character encoding when reading/writing text files.

## 19. Memory-Mapped File Issues

### Mistake
```java
// Memory-mapped file not unmapped
FileChannel channel = FileChannel.open(Paths.get("largefile.dat"));
MappedByteBuffer buffer = channel.map(
    FileChannel.MapMode.READ_WRITE, 0, channel.size());
// channel.close() never called
```

### Problem
Memory leak, file locked, platform issues.

### Solution
```java
// Properly manage memory-mapped files
try (FileChannel channel = FileChannel.open(Paths.get("largefile.dat"))) {
    MappedByteBuffer buffer = channel.map(
        FileChannel.MapMode.READ_WRITE, 0, channel.size());
    // Use buffer...
} finally {
    if (channel != null) {
        channel.close();
    }
}
```

### Best Practice
Always unmap memory-mapped files and close channels properly.

## 20. Parallel Stream Issues

### Mistake
```java
// Using parallel stream with shared mutable state
List<Integer> sharedList = new ArrayList<>();
list.stream().parallel()
    .forEach(num -> {
        sharedList.add(num * 2); // Race conditions
    });
```

### Problem
Race conditions, data corruption, unpredictable results.

### Solution
```java
// Use thread-safe operations or avoid shared state
List<Integer> result = list.stream()
    .parallel()
    .map(num -> num * 2)
    .collect(Collectors.toList()); // Thread-safe
```

### Best Practice
Avoid shared mutable state in parallel streams, use thread-safe operations.

## Prevention Strategies

### Code Review Checklist
- [ ] Resources properly closed (try-with-resources)
- [ ] Appropriate stream type (sequential vs parallel)
- [ ] Exceptions handled properly
- [ ] Buffer sizes appropriate
- [ ] Encoding specified explicitly
- [ ] No modification of stream source
- [ ] Short-circuiting operations used
- [ ] Memory-mapped files properly managed
- [ ] No shared mutable state in parallel streams
- [ ] Platform-independent I/O operations
- [ ] Appropriate collectors used

### Testing Strategies
1. **Resource Testing**: Verify resources are closed in all scenarios
2. **Exception Testing**: Test error handling paths
3. **Performance Testing**: Compare different approaches
4. **Platform Testing**: Test on different operating systems
5. **Large File Testing**: Test with large datasets

### Development Best Practices
1. **Static Analysis**: Use tools to detect I/O issues
2. **Code Reviews**: Focus on resource management and error handling
3. **Benchmarking**: Measure performance of I/O operations
4. **Logging**: Log I/O operations and errors appropriately
5. **Documentation**: Document I/O behavior and requirements

### Refactoring Guidelines
1. **Resource Management**: Use try-with-resources consistently
2. **Stream Optimization**: Combine operations, use appropriate stream types
3. **Error Handling**: Implement comprehensive exception handling
4. **Buffer Management**: Use appropriate buffer sizes
5. **Platform Independence**: Ensure cross-platform compatibility

By avoiding these common mistakes and following best practices, you can write efficient, reliable, and maintainable I/O and stream-based Java code.
