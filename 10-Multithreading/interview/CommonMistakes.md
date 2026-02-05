# Common Mistakes with Multithreading

## 1. Not Synchronizing Shared Data

### Mistake
```java
class Counter {
    private int count = 0;
    
    public void increment() {
        count++; // Race condition
    }
    
    public int getCount() {
        return count;
    }
}
```

### Problem
Multiple threads can read and modify count simultaneously, leading to race conditions.

### Solution
```java
class Counter {
    private int count = 0;
    
    public synchronized void increment() {
        count++;
    }
    
    public synchronized int getCount() {
        return count;
    }
}

// Or use AtomicInteger
class Counter {
    private final AtomicInteger count = new AtomicInteger(0);
    
    public void increment() {
        count.incrementAndGet();
    }
    
    public int getCount() {
        return count.get();
    }
}
```

### Best Practice
Always synchronize access to shared mutable data or use atomic classes.

## 2. Calling run() Instead of start()

### Mistake
```java
Thread thread = new MyThread();
thread.run(); // Executes in current thread
```

### Problem
run() executes in current thread, not creating a new thread.

### Solution
```java
Thread thread = new MyThread();
thread.start(); // Creates new thread and calls run()
```

### Best Practice
Always call start() to create and start a new thread.

## 3. Forgetting to Handle InterruptedException

### Mistake
```java
public void run() {
    try {
        Thread.sleep(1000);
    } catch (InterruptedException e) {
        // Ignore exception
    }
}
```

### Problem
Interrupted status is lost, thread may not terminate properly.

### Solution
```java
public void run() {
    try {
        Thread.sleep(1000);
    } catch (InterruptedException e) {
        Thread.currentThread().interrupt(); // Restore interrupt status
        return; // Exit gracefully
    }
}
```

### Best Practice
Always handle InterruptedException properly by restoring interrupt status.

## 4. Using synchronized on This When Not Needed

### Mistake
```java
class BankAccount {
    private double balance;
    
    public synchronized void deposit(double amount) {
        balance += amount;
    }
    
    public synchronized double getBalance() {
        return balance;
    }
}
```

### Problem
Synchronization may be too coarse-grained, hurting performance.

### Solution
```java
class BankAccount {
    private final Object lock = new Object();
    private double balance;
    
    public void deposit(double amount) {
        synchronized (lock) {
            balance += amount;
        }
    }
    
    public double getBalance() {
        synchronized (lock) {
            return balance;
        }
    }
}
```

### Best Practice
Use fine-grained synchronization for better performance.

## 5. Not Using volatile for Flags

### Mistake
```java
class StoppableThread implements Runnable {
    private boolean running = true; // Not volatile
    
    public void stop() {
        running = false;
    }
    
    @Override
    public void run() {
        while (running) { // May never see running = false
            // Do work
        }
    }
}
```

### Problem
Changes to running may not be visible to other threads.

### Solution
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
        }
    }
}
```

### Best Practice
Use volatile for flags that control thread execution.

## 6. Creating Too Many Threads

### Mistake
```java
for (int i = 0; i < 1000; i++) {
    new Thread(() -> {
        // Do work
    }).start();
}
```

### Problem
Creating too many threads can overwhelm the system.

### Solution
```java
ExecutorService executor = Executors.newFixedThreadPool(10);
for (int i = 0; i < 1000; i++) {
    executor.submit(() -> {
        // Do work
    });
}
executor.shutdown();
```

### Best Practice
Use thread pools to limit the number of concurrent threads.

## 7. Not Shutting Down ExecutorService

### Mistake
```java
ExecutorService executor = Executors.newFixedThreadPool(10);
executor.submit(task);
// Forget to shutdown
```

### Problem
Application may not terminate, resources leaked.

### Solution
```java
ExecutorService executor = Executors.newFixedThreadPool(10);
executor.submit(task);
executor.shutdown(); // Always shutdown
try {
    if (!executor.awaitTermination(60, TimeUnit.SECONDS)) {
        executor.shutdownNow();
    }
} catch (InterruptedException e) {
    executor.shutdownNow();
}
```

### Best Practice
Always shutdown ExecutorService when done.

## 8. Using notify() Instead of notifyAll()

### Mistake
```java
synchronized (lock) {
    // Multiple threads waiting
    lock.notify(); // Only one thread wakes up
}
```

### Problem
Only one waiting thread is notified, others may wait indefinitely.

### Solution
```java
synchronized (lock) {
    lock.notifyAll(); // Wake up all waiting threads
}
```

### Best Practice
Use notifyAll() unless you're sure only one thread should proceed.

## 9. Holding Locks During Long Operations

### Mistake
```java
public synchronized void processLargeFile() {
    // Read large file
    // Process data
    // Write results
}
```

### Problem
Other threads blocked for long duration.

### Solution
```java
public void processLargeFile() {
    Data data;
    synchronized (lock) {
        data = readData(); // Minimal synchronized work
    }
    processData(data); // Outside synchronized block
    synchronized (lock) {
        writeResults(data); // Minimal synchronized work
    }
}
```

### Best Practice
Minimize time spent holding locks.

## 10. Using wait() Outside synchronized Context

### Mistake
```java
public void waitForCondition() {
    if (!condition) {
        wait(); // IllegalMonitorStateException
    }
}
```

### Problem
wait() must be called within synchronized context.

### Solution
```java
public synchronized void waitForCondition() {
    while (!condition) {
        wait(); // Correct
    }
}
```

### Best Practice
Always call wait() within synchronized block on the same object.

## 11. Not Using while Loop with wait()

### Mistake
```java
public synchronized void waitForCondition() {
    if (!condition) {
        wait(); // May wake up spuriously
    }
}
```

### Problem
Thread may wake up when condition is still false.

### Solution
```java
public synchronized void waitForCondition() {
    while (!condition) {
        wait(); // Always use while loop
    }
}
```

### Best Practice
Always use while loop with wait() to handle spurious wakeups.

## 12. Mixing synchronized and Lock APIs

### Mistake
```java
class MixedLocking {
    private final Lock lock = new ReentrantLock();
    
    public synchronized void method1() {
        // Do work
    }
    
    public void method2() {
        lock.lock();
        try {
            // Do work
        } finally {
            lock.unlock();
        }
    }
}
```

### Problem
Different locking mechanisms can cause deadlocks.

### Solution
```java
class ConsistentLocking {
    private final Lock lock = new ReentrantLock();
    
    public void method1() {
        lock.lock();
        try {
            // Do work
        } finally {
            lock.unlock();
        }
    }
    
    public void method2() {
        lock.lock();
        try {
            // Do work
        } finally {
            lock.unlock();
        }
    }
}
```

### Best Practice
Use consistent locking mechanism throughout the class.

## 13. Not Handling Future Exceptions

### Mistake
```java
Future<?> future = executor.submit(() -> {
    throw new RuntimeException("Task failed");
});
// Forget to handle exception
```

### Problem
Exceptions are lost if not retrieved from Future.

### Solution
```java
Future<?> future = executor.submit(() -> {
    throw new RuntimeException("Task failed");
});
try {
    future.get(); // This will throw ExecutionException
} catch (ExecutionException e) {
    System.out.println("Task failed: " + e.getCause());
}
```

### Best Practice
Always handle exceptions from Future.get().

## 14. Using Thread.sleep() for Synchronization

### Mistake
```java
// Thread 1
sharedData = "ready";
Thread.sleep(1000); // Hope other thread sees change

// Thread 2
Thread.sleep(1000); // Hope data is ready
String data = sharedData;
```

### Problem
Sleep-based synchronization is unreliable.

### Solution
```java
// Use proper synchronization
synchronized (lock) {
    sharedData = "ready";
    lock.notifyAll();
}

synchronized (lock) {
    while (!"ready".equals(sharedData)) {
        lock.wait();
    }
    String data = sharedData;
}
```

### Best Practice
Use proper synchronization primitives, not sleep.

## 15. Not Understanding Thread Safety of Collections

### Mistake
```java
List<String> list = new ArrayList<>();
// Multiple threads adding to list
list.add(item);
```

### Problem
ArrayList is not thread-safe.

### Solution
```java
List<String> list = new CopyOnWriteArrayList<>();
// Or
List<String> list = Collections.synchronizedList(new ArrayList<>());
```

### Best Practice
Use thread-safe collections for shared data structures.

## 16. Creating Deadlocks with Nested Locks

### Mistake
```java
// Thread 1
synchronized (lock1) {
    synchronized (lock2) {
        // Do work
    }
}

// Thread 2
synchronized (lock2) {
    synchronized (lock1) {
        // Do work
    }
}
```

### Problem
Classic deadlock scenario.

### Solution
```java
// Always acquire locks in same order
synchronized (lock1) {
    synchronized (lock2) {
        // Do work
    }
}
```

### Best Practice
Always acquire locks in consistent order.

## 17. Not Using try-finally with Locks

### Mistake
```java
public void method() {
    lock.lock();
    // Do work that might throw exception
    lock.unlock(); // May not be called
}
```

### Problem
Lock may not be released if exception occurs.

### Solution
```java
public void method() {
    lock.lock();
    try {
        // Do work that might throw exception
    } finally {
        lock.unlock();
    }
}
```

### Best Practice
Always use try-finally with explicit locks.

## 18. Using synchronized on String Literals

### Mistake
```java
public void method() {
    synchronized ("LOCK") { // String literal
        // Do work
    }
}
```

### Problem
String literals are interned, may cause unintended sharing.

### Solution
```java
private final Object lock = new Object();

public void method() {
    synchronized (lock) {
        // Do work
    }
}
```

### Best Practice
Use dedicated lock objects, not shared literals.

## 19. Not Considering Memory Visibility

### Mistake
```java
class DataHolder {
    private boolean flag = false;
    private int value;
    
    public void setValue(int value) {
        this.value = value;
        flag = true; // May not be visible
    }
    
    public int getValue() {
        if (flag) { // May see stale value
            return value;
        }
        return 0;
    }
}
```

### Problem
Changes may not be visible to other threads.

### Solution
```java
class DataHolder {
    private volatile boolean flag = false;
    private int value;
    
    public synchronized void setValue(int value) {
        this.value = value;
        this.flag = true;
    }
    
    public synchronized int getValue() {
        if (flag) {
            return value;
        }
        return 0;
    }
}
```

### Best Practice
Ensure proper memory visibility with volatile or synchronization.

## 20. Not Using Thread-Safe Random

### Mistake
```java
// Multiple threads using same Random instance
private Random random = new Random();

public int getRandomNumber() {
    return random.nextInt(); // Not thread-safe
}
```

### Problem
Random is not thread-safe.

### Solution
```java
// Option 1: ThreadLocal Random
private ThreadLocal<Random> random = ThreadLocal.withInitial(Random::new);

public int getRandomNumber() {
    return random.get().nextInt();
}

// Option 2: Thread-safe Random
private ThreadLocalRandom random = ThreadLocalRandom.current();

public int getRandomNumber() {
    return random.nextInt();
}
```

### Best Practice
Use ThreadLocalRandom for thread-safe random number generation.

## Prevention Strategies

### Code Review Checklist
- [ ] Shared data is properly synchronized
- [ ] start() is called instead of run()
- [ ] InterruptedException is handled properly
- [ ] ExecutorService is shutdown
- [ ] volatile is used for flags
- [ ] Thread pools are used instead of creating many threads
- [ ] wait() is used with while loop
- [ ] notifyAll() is used when appropriate
- [ ] Locks are released in finally blocks
- [ ] Thread-safe collections are used

### Testing Strategies
1. **Concurrency Testing**: Use multiple threads to test race conditions
2. **Stress Testing**: Test with high thread counts
3. **Deadlock Detection**: Use tools to detect deadlocks
4. **Performance Testing**: Measure throughput and latency
5. **Long-running Tests**: Test for resource leaks

### Development Best Practices
1. **Static Analysis**: Use tools to detect concurrency issues
2. **Code Reviews**: Focus on synchronization and shared state
3. **Documentation**: Document thread safety guarantees
4. **Testing**: Write comprehensive concurrency tests
5. **Profiling**: Use profilers to identify bottlenecks

### Refactoring Guidelines
1. **Extract Synchronization**: Move synchronization to boundary
2. **Immutable Objects**: Prefer immutable shared data
3. **Thread-Local Storage**: Use for thread-specific data
4. **Concurrent Collections**: Replace synchronized collections
5. **Atomic Operations**: Use atomic classes for simple operations

By avoiding these common mistakes and following best practices, you can write correct, efficient, and maintainable multithreaded Java applications.
