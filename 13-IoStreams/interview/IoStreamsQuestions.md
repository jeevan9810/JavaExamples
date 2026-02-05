# I/O and Streams Interview Questions

## Basic Questions

### 1. What is the difference between I/O and Streams?
**I/O (Input/Output)**:
- Focuses on reading/writing data
- File operations, network communication
- Stream-based and byte-based operations
- Resource management

**Streams API (Java 8+)**:
- Focuses on processing collections of data
- Functional programming paradigm
- Data transformation operations
- Pipeline processing

### 2. What are the main I/O classes in Java?
**Byte Streams**:
- InputStream/OutputStream
- FileInputStream/FileOutputStream
- BufferedInputStream/BufferedOutputStream

**Character Streams**:
- Reader/Writer
- FileReader/FileWriter
- BufferedReader/BufferedWriter

**NIO.2 Classes**:
- FileChannel, SocketChannel, ServerSocketChannel
- ByteBuffer, CharBuffer
- Path, Files

### 3. What is the difference between InputStream and Reader?
**InputStream**:
- Reads bytes (8-bit)
- Binary data processing
- Lower-level operations

**Reader**:
- Reads characters (16-bit Unicode)
- Text data processing
- Handles character encoding
- Higher-level operations

### 4. What is the difference between File and Path?
**File (java.io.File)**:
- Legacy class
- Limited functionality
- String-based operations

**Path (java.nio.file.Path)**:
- Modern NIO.2 class
- Rich functionality
- Platform-independent
- Better integration with NIO.2

### 5. What is the difference between stream() and parallelStream()?
**stream()**:
- Sequential processing
- Single thread
- Deterministic order
- Better for small collections

**parallelStream()**:
- Parallel processing
- Multiple threads
- Non-deterministic order
- Better for large collections, CPU-intensive tasks

## Intermediate Questions

### 6. What are intermediate operations in streams?
Operations that transform a stream and return another stream:
- **filter()**: Removes elements based on predicate
- **map()**: Transforms each element
- **sorted()**: Orders elements
- **distinct()**: Removes duplicates
- **limit()**: Limits number of elements
- **skip()**: Skips first n elements

### 7. What are terminal operations in streams?
Operations that consume a stream and produce a result:
- **collect()**: Accumulates elements into collection
- **reduce()**: Reduces elements to single value
- **forEach()**: Performs action on each element
- **count()**: Counts elements
- **min()/max()**: Finds minimum/maximum
- **findFirst()/findAny()**: Finds elements

### 8. What is the difference between map() and flatMap()?
**map()**:
- One-to-one transformation
- Each input element produces one output element
- Preserves stream size

**flatMap()**:
- One-to-many transformation
- Each input element can produce multiple output elements
- Stream size can change

### 9. What are collectors in streams?
Collectors are used to accumulate stream elements into collections or other data structures:
- **Collectors.toList()**: Collect into List
- **Collectors.toSet()**: Collect into Set
- **Collectors.toMap()**: Collect into Map
- **Collectors.groupingBy()**: Group elements by key
- **Collectors.partitioningBy()**: Partition by predicate

### 10. What is the difference between reduce() and collect()?
**reduce()**:
- Reduces to single value
- Mutable reduction can be problematic
- Simpler for simple aggregations

**collect()**:
- Accumulates into collections
- Thread-safe with proper collectors
- More flexible and powerful
- Better for complex operations

## Advanced Questions

### 11. What is NIO.2 and how does it differ from traditional I/O?
**NIO.2 Features**:
- Channels and Buffers
- Non-blocking I/O
- Selectors for multiplexing
- Memory-mapped files
- File locks

**Differences from traditional I/O**:
- Channel-based vs stream-based
- Buffer-oriented vs stream-oriented
- Non-blocking capabilities
- Better performance for I/O-intensive operations

### 12. What are memory-mapped files?
Memory-mapped files map file content directly into memory:
- **Benefits**:
  - Fast access for large files
  - OS-level memory management
  - Shared memory between processes
- **Limitations**:
  - Platform-dependent
  - Limited to certain file operations
  - Requires careful synchronization

### 13. What is the difference between ByteBuffer and MappedByteBuffer?
**ByteBuffer**:
- In-memory buffer
- Manual management
- Can be heap or direct

**MappedByteBuffer**:
- Memory-mapped file buffer
- OS-managed memory
- Backed by file on disk
- Limited operations

### 14. What is the difference between synchronous and asynchronous I/O?
**Synchronous I/O**:
- Blocking operations
- Thread waits for completion
- Simple programming model
- Sequential execution

**Asynchronous I/O**:
- Non-blocking operations
- Callback or Future-based
- Better resource utilization
- Complex programming model

### 15. What are primitive streams?
Specialized streams for primitive types:
- **IntStream**: For int values
- **LongStream**: For long values
- **DoubleStream**: For double values
- **Benefits**:
  - No boxing/unboxing overhead
  - Better performance
  - Specialized operations

## Practical Questions

### 16. How do you read a file line by line?
```java
// Using BufferedReader (traditional)
try (BufferedReader reader = new BufferedReader(new FileReader("file.txt"))) {
    String line;
    while ((line = reader.readLine()) != null) {
        // Process line
    }
}

// Using Files.lines() (Java 8+)
try (Stream<String> lines = Files.lines(Paths.get("file.txt"))) {
    lines.forEach(line -> {
        // Process line
    });
}
```

### 17. How do you write to a file efficiently?
```java
// Using BufferedWriter
try (BufferedWriter writer = new BufferedWriter(new FileWriter("file.txt"))) {
    writer.write("Content");
    writer.newLine();
}

// Using Files.write() (Java 7+)
Files.write(Paths.get("file.txt"), "Content".getBytes());
```

### 18. How do you process large files with streams?
```java
// Memory-efficient processing
try (Stream<String> lines = Files.lines(Paths.get("largefile.txt"))) {
    lines.parallel()  // Parallel processing
        .filter(line -> line.contains("keyword"))
        .count();
}

// Line-by-line processing
try (BufferedReader reader = Files.newBufferedReader(Paths.get("largefile.txt"))) {
    String line;
    while ((line = reader.readLine()) != null) {
        // Process line
    }
}
```

### 19. How do you use collectors for custom operations?
```java
// Custom collector
Collector<String, ?, String> joining = Collector.of(
    StringBuilder::new,
    (sb, str) -> sb.append(str).append(","),
    StringBuilder::append,
    StringBuilder::toString
);

// Using custom collector
String result = stream.collect(joining);
```

### 20. How do you handle exceptions in streams?
```java
// Using checked exceptions
List<Integer> numbers = Arrays.asList(1, 2, 3);
try {
    List<Integer> result = numbers.stream()
        .map(n -> {
            if (n < 0) throw new IllegalArgumentException("Negative number");
            return n * 2;
        })
        .collect(Collectors.toList());
} catch (RuntimeException e) {
    // Handle exception
}

// Using exception handling methods
List<Integer> result = numbers.stream()
    .map(n -> {
        try {
            return riskyOperation(n);
        } catch (Exception e) {
            return 0; // Default value
        }
    })
    .collect(Collectors.toList());
```

## Java 8+ Stream Questions

### 21. What is the difference between Optional and null?
**Optional**:
- Container that may or may not contain value
- Null-safe operations
- Functional programming support
- Explicit empty/present states

**null**:
- Absence of value
- Requires explicit null checks
- Can lead to NullPointerException
- Traditional approach

### 22. What is the difference between Stream and Collection?
**Stream**:
- Lazy evaluation
- Single-use pipeline
- Functional operations
- Can be infinite

**Collection**:
- Eager evaluation
- Reusable elements
- Traditional operations
- Always finite

### 23. What are method references in streams?
Method references provide shorthand for lambda expressions:
```java
// Lambda
list.stream().map(s -> s.toUpperCase())

// Method reference
list.stream().map(String::toUpperCase)

// Static method reference
list.stream().map(Integer::parseInt)

// Instance method reference
list.stream().map(String::length)
```

### 24. What are primitive specializations in streams?
Specialized functional interfaces for primitive types:
- **IntPredicate**: boolean test(int)
- **IntFunction**: R apply(int)
- **IntUnaryOperator**: int applyAsInt(int)
- **ObjIntConsumer**: void accept(int, Object)

### 25. What is the difference between findFirst() and findAny()?
**findFirst()**:
- Returns first element in encounter order
- Deterministic result
- Returns Optional.empty() if stream is empty

**findAny()**:
- Returns any element
- Non-deterministic for parallel streams
- Useful when any element is acceptable

## Performance Questions

### 26. When should you use parallel streams?
Use parallel streams when:
- Large datasets (>10,000 elements)
- CPU-intensive operations
- Independent operations
- Stateless lambdas

Avoid for:
- Small datasets
- I/O-bound operations
- Shared mutable state
- Ordered operations required

### 27. What is the cost of boxing in streams?
Boxing primitive types in streams creates overhead:
- **Memory overhead**: Object creation
- **CPU overhead**: Boxing/unboxing operations
- **GC pressure**: More objects to collect

**Solutions**:
- Use primitive streams (IntStream, LongStream, DoubleStream)
- Use specialized functional interfaces
- Avoid mixed primitive/object operations

### 28. How do you optimize stream performance?
```java
// Use primitive streams
IntStream.range(0, 1000).sum();

// Avoid intermediate operations
long count = list.stream().count(); // Better than list.stream().collect(Collectors.counting());

// Use appropriate collectors
Set<String> unique = list.stream().collect(Collectors.toSet()); // Better than distinct().collect(Collectors.toList());

// Limit stream size
list.stream().limit(100).forEach(...); // Process in chunks
```

### 29. What is the difference between sequential and parallel stream performance?
**Sequential**:
- Lower overhead
- Predictable order
- Better for small datasets
- Single-threaded

**Parallel**:
- Higher overhead (thread coordination)
- Non-deterministic order
- Better for large datasets
- Multi-threaded

### 30. How do you measure stream performance?
```java
// Measure execution time
long startTime = System.nanoTime();
stream.operation();
long endTime = System.nanoTime();
long duration = endTime - startTime;

// Use JMH for microbenchmarks
@Benchmark
public void streamBenchmark() {
    // Benchmark code
}
```

## Design Pattern Questions

### 31. What is the Pipeline pattern in streams?
Creating reusable stream operations:
```java
StreamPipeline<T> pipeline = StreamPipeline.of(source)
    .filter(predicate)
    .map(mapper)
    .collect(collector);
```

### 32. What is the Builder pattern with collectors?
Creating complex collectors incrementally:
```java
Collector<T, ?, Result> collector = CustomCollector.builder()
    .supplier(supplier)
    .accumulator(accumulator)
    .finisher(finisher)
    .build();
```

### 33. What is the Strategy pattern with stream operations?
Encapsulating different algorithms:
```java
interface SortingStrategy<T> {
    Stream<T> sort(Stream<T> stream);
}

class QuickSortStrategy<T> implements SortingStrategy<T> {
    public Stream<T> sort(Stream<T> stream) {
        return stream.sorted();
    }
}
```

### 34. What is the Observer pattern with reactive streams?
Reacting to stream events:
```java
interface StreamObserver<T> {
    void onNext(T item);
    void onError(Throwable error);
    void onComplete();
}
```

### 35. What is the Template Method pattern with streams?
Defining stream processing skeleton:
```java
abstract class StreamProcessor<T> {
    public final void process(Stream<T> stream) {
        Stream<T> filtered = filter(stream);
        Stream<R> mapped = map(filtered);
        R result = reduce(mapped);
        postProcess(result);
    }
    
    protected abstract Stream<T> filter(Stream<T> stream);
    protected abstract Stream<R> map(Stream<T> stream);
    protected abstract R reduce(Stream<R> stream);
    protected abstract void postProcess(R result);
}
```

## Real-World Scenarios

### 36. How would you implement a log file processor?
```java
try (Stream<String> lines = Files.lines(Paths.get("app.log"))) {
    Map<String, Long> logLevels = lines
        .filter(line -> line.contains("ERROR"))
        .collect(Collectors.groupingBy(
            line -> line.split("\\s+")[0],
            Collectors.counting()
        ));
    
    logLevels.forEach((level, count) -> 
        System.out.println(level + ": " + count));
}
```

### 37. How would you implement a CSV parser using streams?
```java
List<Person> people = Files.lines(Paths.get("people.csv"))
    .skip(1) // Skip header
    .map(line -> Arrays.asList(line.split(",")))
    .map(fields -> new Person(
        fields[0].trim(),
        Integer.parseInt(fields[1].trim()),
        fields[2].trim()
    ))
    .collect(Collectors.toList());
```

### 38. How would you implement a file search utility?
```java
List<Path> matchingFiles = Files.walk(Paths.get("."))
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
```

### 39. How would you implement a data transformation pipeline?
```java
List<Result> results = dataSource.stream()
    .filter(this::isValid)
    .map(this::transform)
    .flatMap(this::expand)
    .collect(Collectors.toList());
```

### 40. How would you implement a real-time data processor?
```java
// Using reactive streams or custom implementation
Stream<Data> dataStream = dataSource.stream()
    .filter(data -> data.isValid())
    .window(100) // Process in batches
    .forEach(batch -> processBatch(batch));
```

## Summary

I/O and Streams are fundamental to modern Java programming and understanding them thoroughly is essential for:
- Building efficient I/O applications
- Processing large datasets effectively
- Writing functional, maintainable code
- Implementing data processing pipelines
- Optimizing performance for different scenarios

Mastering I/O and Streams involves understanding:
- Traditional I/O vs NIO.2 differences
- Stream API operations and patterns
- Performance considerations and optimizations
- Resource management and error handling
- Parallel processing capabilities
- Integration with modern Java features
