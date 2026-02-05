# Common Mistakes with JVM Internals

## 1. Not Understanding Memory Management

### Mistake
```java
// Creating too many objects unnecessarily
public String concatenate(String[] strings) {
    String result = "";
    for (String s : strings) {
        result += s; // Creates new String object each time
    }
    return result;
}
```

### Problem
String concatenation in loops creates many temporary objects, causing GC pressure.

### Solution
```java
// Use StringBuilder for efficient concatenation
public String concatenate(String[] strings) {
    StringBuilder sb = new StringBuilder();
    for (String s : strings) {
        sb.append(s);
    }
    return sb.toString();
}

// Or use String.join
return String.join("", strings);
```

### Best Practice
Use StringBuilder for string manipulation in loops, or use String.join().

## 2. Ignoring Garbage Collection Impact

### Mistake
```java
// Creating many short-lived objects
public void processItems(List<Item> items) {
    for (Item item : items) {
        String processed = item.getName() + ":" + item.getValue().toString();
        // processed is discarded after each iteration
        System.out.println(processed);
    }
}
```

### Problem
Creating many temporary objects puts pressure on the garbage collector.

### Solution
```java
// Reuse objects or use primitive types
public void processItems(List<Item> items) {
    StringBuilder sb = new StringBuilder();
    for (Item item : items) {
        sb.setLength(0); // Reuse StringBuilder
        sb.append(item.getName())
           .append(":")
           .append(item.getValue());
        System.out.println(sb.toString());
    }
}
```

### Best Practice
Minimize object creation in performance-critical code, reuse objects when possible.

## 3. Memory Leaks

### Mistake
```java
// Static collection that grows indefinitely
public class Cache {
    private static final Map<String, Object> cache = new HashMap<>();
    
    public void addToCache(String key, Object value) {
        cache.put(key, value);
        // Never removes entries - memory leak
    }
}
```

### Problem
Static collections that grow without bounds cause memory leaks.

### Solution
```java
public class Cache {
    private static final Map<String, Object> cache = new HashMap<>();
    private static final int MAX_SIZE = 1000;
    
    public void addToCache(String key, Object value) {
        if (cache.size() >= MAX_SIZE) {
            cache.clear(); // Prevent unbounded growth
        }
        cache.put(key, value);
    }
    
    public void cleanup() {
        cache.clear(); // Manual cleanup
    }
}
```

### Best Practice
Use bounded collections, implement cleanup strategies, use weak references for caches.

## 4. Incorrect Thread Usage

### Mistake
```java
// Unsynchronized shared state
public class Counter {
    private int count = 0;
    
    public void increment() {
        count++; // Not thread-safe
    }
    
    public int getCount() {
        return count;
    }
}
```

### Problem
Unsynchronized access to shared state causes race conditions and data corruption.

### Solution
```java
public class Counter {
    private int count = 0;
    
    public synchronized void increment() {
        count++;
    }
    
    public synchronized int getCount() {
        return count;
    }
}

// Or use AtomicInteger
private final AtomicInteger count = new AtomicInteger(0);

public void increment() {
    count.incrementAndGet();
}
```

### Best Practice
Use proper synchronization or atomic classes for shared mutable state.

## 5. Ignoring JVM Parameters

### Mistake
```java
// Running with default JVM parameters
// No heap size specified
// No garbage collector specified
// No performance tuning
```

### Problem
Default JVM parameters may not be optimal for the application.

### Solution
```bash
# Appropriate JVM parameters for server application
java -Xms2g -Xmx4g \
     -XX:+UseG1GC \
     -XX:MaxGCPauseMillis=200 \
     -XX:+UseStringDeduplication \
     -XX:+UseCompressedOops \
     MyApp
```

### Best Practice
Configure JVM parameters based on application requirements and testing.

## 6. Incorrect Exception Handling

### Mistake
```java
// Swallowing exceptions without cleanup
public void processFile(String filename) {
    try {
        FileInputStream fis = new FileInputStream(filename);
        // Process file
        fis.close(); // May not execute if exception occurs
    } catch (IOException e) {
        // Exception swallowed, resource leak
    }
}
```

### Problem
Improper exception handling can cause resource leaks and hide important errors.

### Solution
```java
public void processFile(String filename) {
    try (FileInputStream fis = new FileInputStream(filename)) {
        // Process file
    } catch (IOException e) {
        // Log exception properly
        logger.error("Error processing file: " + filename, e);
        throw new RuntimeException("Processing failed", e);
    }
}
```

### Best Practice
Always use try-with-resources for proper cleanup and handle exceptions appropriately.

## 7. Misunderstanding Class Loading

### Mistake
```java
// Creating multiple class loaders unnecessarily
public class DynamicLoader {
    public void loadClasses() {
        for (String className : classNames) {
            ClassLoader loader = new URLClassLoader(new URL[0]);
            Class<?> clazz = loader.loadClass(className);
            // Creates new loader for each class
        }
    }
}
```

### Problem
Multiple class loaders can cause memory overhead and class loading conflicts.

### Solution
```java
public class DynamicLoader {
    private final ClassLoader loader = new URLClassLoader(new URL[0]);
    
    public void loadClasses() {
        for (String className : classNames) {
            Class<?> clazz = loader.loadClass(className);
            // Reuse the same class loader
        }
    }
}
```

### Best Practice
Reuse class loaders when possible, understand class loader hierarchy.

## 8. Native Method Issues

### Mistake
```java
// Not checking for native library availability
public class NativeLib {
    static {
        System.loadLibrary("nonexistent"); // Will throw UnsatisfiedLinkError
    }
    
    public native void nativeMethod();
}
```

### Problem
Native library issues can cause application startup failures.

### Solution
```java
public class NativeLib {
    static {
        try {
            System.loadLibrary("nativelib");
        } catch (UnsatisfiedLinkError e) {
            System.err.println("Native library not found: " + e.getMessage());
            // Provide fallback implementation
        }
    }
    
    public native void nativeMethod();
    
    // Check if native method is available
    public boolean isNativeAvailable() {
        try {
            System.loadLibrary("nativelib");
            return true;
        } catch (UnsatisfiedLinkError e) {
            return false;
        }
    }
}
```

### Best Practice
Always check for native library availability and provide fallbacks.

## 9. Performance Monitoring Mistakes

### Mistake
```java
// Not monitoring in production
public class PerformanceMonitor {
    public void doWork() {
        // No performance monitoring
        // No metrics collection
        // No alerts for issues
    }
}
```

### Problem
Without monitoring, performance issues go undetected in production.

### Solution
```java
public class PerformanceMonitor {
    private final MemoryMXBean memoryMxBean = ManagementFactory.getMemoryMXBean();
    private final ThreadMXBean threadMxBean = ManagementFactory.getThreadMXBean();
    
    public void doWork() {
        long startTime = System.currentTimeMillis();
        
        // Do work
        long endTime = System.currentTimeMillis();
        
        // Monitor metrics
        MemoryUsage heapUsage = memoryMxBean.getHeapMemoryUsage();
        System.out.println("Work time: " + (endTime - startTime) + "ms");
        System.out.println("Heap used: " + heapUsage.getUsed());
    }
}
```

### Best Practice
Implement comprehensive monitoring for production applications.

## 10. JVM Tuning Mistakes

### Mistake
```bash
# Using inappropriate JVM parameters
java -Xmx512m -XX:+UseSerialGC LargeApplication

# Using too much memory
java -Xms8g -Xmx8g SmallApp

# Using wrong garbage collector
java -XX:+UseSerialGC HighConcurrencyApp
```

### Problem
Inappropriate JVM parameters can cause poor performance or out-of-memory errors.

### Solution
```bash
# Appropriate parameters for large application
java -Xms4g -Xmx4g \
     -XX:+UseG1GC \
     -XX:MaxGCPauseMillis=200 \
     -XX:+UseStringDeduplication \
     LargeApplication

# Appropriate parameters for small application
java -Xms128m -Xmx256m SmallApp
```

### Best Practice
Tune JVM parameters based on application characteristics and testing.

## 11. String Interning Abuse

### Mistake
```java
// Interning too many strings
public class StringIntern {
    public void processStrings(List<String> strings) {
        for (String s : strings) {
            String interned = s.intern(); // Interns all strings
            // Can cause memory issues with many unique strings
        }
    }
}
```

### Problem
Excessive string interning can cause PermGen/Metaspace memory issues.

### Solution
```java
public class StringIntern {
    // Only intern frequently used, short strings
    private static final Set<String> COMMON_STRINGS = Set.of("true", "false", "yes", "no");
    
    public void processStrings(List<String> strings) {
        for (String s : strings) {
            if (COMMON_STRINGS.contains(s) && s.length() < 10) {
                String interned = s.intern();
            }
        }
    }
}
```

### Best Practice
Use string interning judiciously, only for frequently repeated short strings.

## 12. Collection Usage Mistakes

### Mistake
```java
// Using wrong collection type for use case
public class CollectionMistake {
    public void processItems() {
        // Using LinkedList for random access
        List<Integer> list = new LinkedList<>();
        for (int i = 0; i < 10000; i++) {
            list.get(i); // O(n) access
        }
        
        // Using ArrayList for frequent modifications
        List<Integer> list2 = new ArrayList<>();
        for (int i = 0; i < 10000; i++) {
            list2.add(0, i); // O(n) insertion
        }
    }
}
```

### Problem
Wrong collection types can cause performance issues.

### Solution
```java
public class CollectionOptimized {
    public void processItems() {
        // Use ArrayList for random access
        List<Integer> list = new ArrayList<>(10000);
        for (int i = 0; i < 10000; i++) {
            list.add(i);
        }
        for (int i = 0; i < 10000; i++) {
            list.get(i); // O(1) access
        }
        
        // Use LinkedList for frequent modifications
        List<Integer> list2 = new LinkedList<>();
        for (int i = 0; i < 10000; i++) {
            list2.add(0, i); // O(1) insertion
        }
    }
}
```

### Best Practice
Choose appropriate collection types based on usage patterns.

## 13. Synchronization Overhead

### Mistake
```java
// Over-synchronization
public class OverSynchronized {
    private final Object lock = new Object();
    private int value = 0;
    
    public synchronized int getValue() {
        return value; // Unnecessary synchronization for read
    }
    
    public void setValue(int value) {
        synchronized(lock) {
            this.value = value;
        }
    }
}
```

### Problem
Unnecessary synchronization causes performance overhead and potential deadlocks.

### Solution
```java
public class ProperSynchronization {
    private volatile int value = 0; // Use volatile for simple reads
    private final Object lock = new Object();
    
    public int getValue() {
        return value; // No synchronization needed for volatile read
    }
    
    public void setValue(int value) {
        synchronized(lock) {
            this.value = value;
        }
    }
}
```

### Best Practice
Use appropriate synchronization levels and consider lock-free alternatives.

## 14. Resource Management Mistakes

### Mistake
```java
// Not closing resources properly
public class ResourceLeak {
    public void processFile(String filename) {
        try {
            FileInputStream fis = new FileInputStream(filename);
            // Process file
            // Resource not closed if exception occurs
        } catch (IOException e) {
            // Handle exception
        }
    }
}
```

### Problem
Resource leaks can cause file handle exhaustion and memory issues.

### Solution
```java
public class ProperResourceManagement {
    public void processFile(String filename) {
        try (FileInputStream fis = new FileInputStream(filename)) {
            // Process file
        } catch (IOException e) {
            // Handle exception
        }
    }
}
```

### Best Practice
Always use try-with-resources or finally blocks for proper cleanup.

## 15. Monitoring and Debugging Mistakes

### Mistake
```java
// Not enabling appropriate JVM monitoring
// Not collecting performance metrics
// Not logging errors appropriately
// Not using appropriate diagnostic tools
```

### Problem
Without proper monitoring and debugging, issues are hard to diagnose and fix.

### Solution
```java
// Enable comprehensive monitoring
-XX:+PrintGCDetails
-XX:+PrintCompilation
-XX:+PrintInlining
-Djava.util.logging.config.file=logging.properties

// Use JMX for runtime monitoring
ManagementFactory.getMemoryMXBean()
ManagementFactory.getThreadMXBean()
ManagementFactory.getGarbageCollectorMXBeans()
```

### Best Practice
Implement comprehensive monitoring and logging for production applications.

## Prevention Strategies

### Code Review Checklist
- [ ] Minimize object creation in loops
- [ ] Use appropriate collection types
- [ ] Proper resource cleanup
- [ ] Thread-safe shared state access
- [ ] Appropriate JVM parameters
- [ ] Memory leak prevention
- [ ] Proper exception handling
- [ ] Performance monitoring
- [ ] Native method error handling

### Testing Strategies
1. **Memory Testing**: Use profilers to detect leaks
2. **Performance Testing**: Benchmark critical code paths
3. **Concurrency Testing**: Test with multiple threads
4. **Load Testing**: Test under high load
5. **Long-running Tests**: Test for memory leaks

### Development Best Practices
1. **Profiling**: Regular profile memory and performance
2. **Monitoring**: Use JMX and logging in production
3. **Testing**: Comprehensive unit and integration testing
4. **Code Reviews**: Focus on memory and performance
5. **Documentation**: Document tuning decisions and trade-offs

### Refactoring Guidelines
1. **Object Pooling**: Implement for frequently used objects
2. **Collection Optimization**: Choose appropriate collection types
3. **String Optimization**: Use StringBuilder and judicious interning
4. **Synchronization**: Minimize lock contention
5. **Resource Management**: Ensure proper cleanup

By avoiding these common mistakes and following best practices, you can write efficient, reliable Java applications that make optimal use of JVM resources.
