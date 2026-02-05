# Multithreading Interview Questions

## Basic Questions

### 1. What is a thread in Java?
A thread is a lightweight subprocess, the smallest unit of execution. Java programs run by default with one thread (main thread) but can create multiple threads for concurrent execution.

**Key characteristics**:
- Threads share the same memory space
- Each thread has its own stack and program counter
- Threads can communicate through shared memory
- Java provides built-in thread support

### 2. What is the difference between process and thread?
**Process**:
- Independent execution unit
- Has its own memory space
- Heavyweight, expensive to create
- Inter-process communication is complex

**Thread**:
- Subprocess within a process
- Shares memory with other threads
- Lightweight, cheap to create
- Easy communication through shared memory

### 3. What are the two ways to create a thread in Java?
**Method 1: Extending Thread class**
```java
class MyThread extends Thread {
    public void run() {
        // Thread logic
    }
}
MyThread thread = new MyThread();
thread.start();
```

**Method 2: Implementing Runnable interface**
```java
class MyRunnable implements Runnable {
    public void run() {
        // Thread logic
    }
}
Thread thread = new Thread(new MyRunnable());
thread.start();
```

### 4. What is the difference between start() and run() methods?
**start()**:
- Creates a new thread
- Calls run() in new thread
- Returns immediately
- Can be called only once

**run()**:
- Contains thread logic
- Executes in current thread
- Blocks until completion
- Can be called multiple times

### 5. What is the thread lifecycle in Java?
Thread states:
1. **NEW**: Thread created but not started
2. **RUNNABLE**: Ready to run, waiting for CPU
3. **RUNNING**: Currently executing
4. **BLOCKED**: Waiting for monitor lock
5. **WAITING**: Waiting indefinitely
6. **TIMED_WAITING**: Waiting for specified time
7. **TERMINATED**: Thread execution completed

## Intermediate Questions

### 6. What is synchronization in Java?
Synchronization is the mechanism to control access to shared resources by multiple threads, preventing race conditions and ensuring thread safety.

**Types**:
- **Synchronized methods**: Lock entire method
- **Synchronized blocks**: Lock specific code section
- **Static synchronization**: Lock class object

### 7. What is a race condition?
A race condition occurs when multiple threads access shared data concurrently, and the final result depends on the timing of thread execution.

**Example**:
```java
int counter = 0;
// Thread 1: counter++
// Thread 2: counter++
// Result might be 1 instead of 2
```

### 8. What is the difference between synchronized block and synchronized method?
**Synchronized method**:
- Locks entire method
- Uses object's intrinsic lock
- Simpler but may be slower

**Synchronized block**:
- Locks specific code section
- Can use any object as lock
- More granular control
- Better performance

### 9. What is the volatile keyword?
Volatile ensures that:
- Variable is always read from main memory
- Writes are immediately visible to other threads
- Prevents certain compiler optimizations
- Provides visibility but not atomicity

### 10. What is the difference between wait() and sleep()?
**wait()**:
- Releases lock
- Must be called in synchronized context
- Can be notified by notify()/notifyAll()
- Object method

**sleep()**:
- Doesn't release lock
- Can be called anywhere
- Wakes up after specified time
- Thread method

## Advanced Questions

### 11. What is the difference between notify() and notifyAll()?
**notify()**:
- Wakes up one waiting thread
- Choice is arbitrary
- Only one thread proceeds

**notifyAll()**:
- Wakes up all waiting threads
- All compete for lock
- Only one gets lock, others wait again

### 12. What is a deadlock?
A deadlock occurs when two or more threads are blocked forever, each waiting for a resource held by another thread.

**Conditions for deadlock**:
1. Mutual exclusion
2. Hold and wait
3. No preemption
4. Circular wait

### 13. What is thread starvation?
Thread starvation occurs when a thread is perpetually denied access to resources because other threads are constantly being scheduled.

**Causes**:
- High priority threads consuming CPU
- Unfair locking mechanisms
- Poor thread scheduling

### 14. What is the difference between Callable and Runnable?
**Runnable**:
- Cannot return result
- Cannot throw checked exceptions
- run() method

**Callable**:
- Can return result
- Can throw checked exceptions
- call() method
- Used with ExecutorService

### 15. What is a thread pool?
A thread pool is a collection of worker threads that can execute tasks repeatedly, avoiding the overhead of creating new threads for each task.

**Benefits**:
- Reuses threads
- Controls resource usage
- Improves performance
- Better queue management

## Practical Questions

### 16. How do you create a thread pool?
```java
// Fixed thread pool
ExecutorService executor = Executors.newFixedThreadPool(5);

// Cached thread pool
ExecutorService executor = Executors.newCachedThreadPool();

// Single thread executor
ExecutorService executor = Executors.newSingleThreadExecutor();

// Custom thread pool
ExecutorService executor = new ThreadPoolExecutor(
    corePoolSize, maximumPoolSize, keepAliveTime, 
    TimeUnit.SECONDS, workQueue);
```

### 17. How do you handle exceptions in threads?
```java
// Using Thread.UncaughtExceptionHandler
Thread thread = new Thread(() -> {
    throw new RuntimeException("Test exception");
});
thread.setUncaughtExceptionHandler((t, e) -> {
    System.out.println("Exception in thread " + t.getName() + ": " + e);
});
thread.start();

// Using ExecutorService
Future<?> future = executor.submit(() -> {
    throw new RuntimeException("Test exception");
});
try {
    future.get();
} catch (ExecutionException e) {
    System.out.println("Task failed: " + e.getCause());
}
```

### 18. How do you implement producer-consumer pattern?
```java
class ProducerConsumer {
    private final BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(10);
    
    public void produce() {
        try {
            queue.put(item); // Blocks if queue is full
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    
    public void consume() {
        try {
            Integer item = queue.take(); // Blocks if queue is empty
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
```

### 19. How do you stop a thread gracefully?
```java
class StoppableThread implements Runnable {
    private volatile boolean running = true;
    
    public void stop() {
        running = false;
    }
    
    @Override
    public void run() {
        while (running) {
            // Do work
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}
```

### 20. How do you implement a thread-safe singleton?
```java
// Eager initialization
class Singleton {
    private static final Singleton INSTANCE = new Singleton();
    private Singleton() {}
    public static Singleton getInstance() {
        return INSTANCE;
    }
}

// Double-checked locking
class Singleton {
    private static volatile Singleton INSTANCE;
    private Singleton() {}
    public static Singleton getInstance() {
        if (INSTANCE == null) {
            synchronized (Singleton.class) {
                if (INSTANCE == null) {
                    INSTANCE = new Singleton();
                }
            }
        }
        return INSTANCE;
    }
}
```

## Java 8+ Concurrency Questions

### 21. What is CompletableFuture?
CompletableFuture is a future that allows:
- Chaining operations
- Combining multiple futures
- Exception handling
- Non-blocking programming

```java
CompletableFuture.supplyAsync(() -> "Hello")
    .thenApply(s -> s + " World")
    .thenAccept(System.out::println);
```

### 22. What is the difference between CompletableFuture and Future?
**Future**:
- Blocking get() method
- Cannot be chained
- Limited exception handling
- No composition support

**CompletableFuture**:
- Non-blocking operations
- Chainable operations
- Rich exception handling
- Composition support

### 23. What are parallel streams?
Parallel streams use ForkJoinPool to process collections in parallel:
```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
int sum = numbers.parallelStream()
               .mapToInt(Integer::intValue)
               .sum();
```

### 24. What is the difference between parallel() and sequential()?
**parallel()**:
- Enables parallel processing
- Uses multiple threads
- Better for CPU-intensive tasks

**sequential()**:
- Disables parallel processing
- Uses single thread
- Better for I/O-bound tasks

### 25. What is the difference between CompletableFuture and parallel streams?
**CompletableFuture**:
- Asynchronous operations
- Fine-grained control
- Custom thread pools
- Complex workflows

**Parallel streams**:
- Data parallelism
- Simple operations
- Common ForkJoinPool
- Collection processing

## Performance Questions

### 26. What is the difference between synchronized and ReentrantLock?
**synchronized**:
- Built-in language feature
- Automatic lock release
- Simple syntax
- Limited features

**ReentrantLock**:
- Explicit lock management
- TryLock with timeout
- Fair lock option
- Condition variables

### 27. What is the difference between HashMap and ConcurrentHashMap?
**HashMap**:
- Not thread-safe
- Better performance single-threaded
- Null keys and values allowed

**ConcurrentHashMap**:
- Thread-safe
- Better performance multi-threaded
- No null keys or values
- Uses segment locking

### 28. What is the difference between ArrayList and CopyOnWriteArrayList?
**ArrayList**:
- Not thread-safe
- Fast reads and writes
- No synchronization overhead

**CopyOnWriteArrayList**:
- Thread-safe
- Fast reads, slow writes
- Creates copy on modification
- Good for read-heavy scenarios

### 29. What is the difference between ExecutorService and ForkJoinPool?
**ExecutorService**:
- General purpose
- Custom thread pools
- Task submission
- Future-based results

**ForkJoinPool**:
- Work-stealing algorithm
- Recursive tasks
- Parallel processing
- Divide-and-conquer

### 30. What is thread-local storage?
Thread-local storage provides each thread with its own copy of a variable:
```java
ThreadLocal<String> threadLocal = ThreadLocal.withInitial(() -> "Initial");
threadLocal.set("Value for this thread");
String value = threadLocal.get();
```

## Design Pattern Questions

### 31. What is the Producer-Consumer pattern?
Pattern where producers produce items and consumers consume them, using a shared buffer for coordination.

### 32. What is the Observer pattern in multithreading?
Pattern where multiple threads observe changes to shared state and react accordingly.

### 33. What is the Thread Pool pattern?
Pattern that reuses threads to execute multiple tasks, avoiding thread creation overhead.

### 34. What is the Future pattern?
Pattern representing the result of an asynchronous computation that may not be available yet.

### 35. What is the Active Object pattern?
Pattern that decouples method execution from method invocation using asynchronous message passing.

## Testing Questions

### 36. How do you test multithreaded code?
- Use CountDownLatch for synchronization
- Use CyclicBarrier for coordinated testing
- Use Thread.sleep for timing control
- Use mocking frameworks
- Use concurrency testing tools

### 37. What are common concurrency bugs?
- Race conditions
- Deadlocks
- Livelocks
- Starvation
- Memory consistency errors

### 38. How do you debug multithreaded applications?
- Use thread dumps
- Use debugging tools
- Use logging with thread information
- Use profiling tools
- Use static analysis tools

## Real-World Scenarios

### 39. How would you implement a thread-safe cache?
```java
class Cache<K, V> {
    private final ConcurrentHashMap<K, V> map = new ConcurrentHashMap<>();
    
    public V get(K key) {
        return map.get(key);
    }
    
    public void put(K key, V value) {
        map.put(key, value);
    }
}
```

### 40. How would you implement a rate limiter?
```java
class RateLimiter {
    private final Semaphore semaphore;
    private final ScheduledExecutorService scheduler;
    
    public RateLimiter(int permits, int period) {
        this.semaphore = new Semaphore(permits);
        this.scheduler = Executors.newScheduledThreadPool(1);
        scheduler.scheduleAtFixedRate(() -> {
            semaphore.release(permits);
        }, period, period, TimeUnit.SECONDS);
    }
    
    public boolean acquire() {
        return semaphore.tryAcquire();
    }
}
```

## Summary

Multithreading is crucial for building high-performance Java applications and understanding it thoroughly is essential for:
- Writing concurrent and parallel applications
- Improving application performance
- Building responsive user interfaces
- Handling I/O operations efficiently
- Creating scalable server applications

Mastering multithreading involves understanding:
- Thread creation and lifecycle
- Synchronization mechanisms
- Concurrency utilities
- Performance considerations
- Common concurrency problems
- Design patterns for concurrent systems
