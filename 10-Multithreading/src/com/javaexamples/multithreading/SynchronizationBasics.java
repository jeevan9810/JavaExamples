/**
 * SynchronizationBasics - Comprehensive demonstration of thread synchronization
 * 
 * This program demonstrates:
 * - Synchronized methods
 * - Synchronized blocks
 * - Static synchronization
 * - Inter-thread communication (wait/notify)
 * - Deadlock scenarios
 * - Thread safety issues
 * - Volatile keyword
 * - Atomic operations
 */

import java.util.concurrent.atomic.AtomicInteger;

public class SynchronizationBasics {
    
    private static int counter = 0;
    private static AtomicInteger atomicCounter = new AtomicInteger(0);
    private static volatile boolean flag = false;
    private static final Object lock = new Object();
    
    public static void main(String[] args) {
        System.out.println("=== Thread Synchronization ===\n");
        
        // Demonstrate race condition
        demonstrateRaceCondition();
        
        // Demonstrate synchronized methods
        demonstrateSynchronizedMethods();
        
        // Demonstrate synchronized blocks
        demonstrateSynchronizedBlocks();
        
        // Demonstrate static synchronization
        demonstrateStaticSynchronization();
        
        // Demonstrate wait/notify
        demonstrateWaitNotify();
        
        // Demonstrate volatile keyword
        demonstrateVolatile();
        
        // Demonstrate atomic operations
        demonstrateAtomicOperations();
        
        // Demonstrate deadlock
        demonstrateDeadlock();
        
        System.out.println("Synchronization basics demonstration completed!");
    }
    
    // Demonstrate race condition
    private static void demonstrateRaceCondition() {
        System.out.println("--- Race Condition Demonstration ---");
        
        counter = 0; // Reset counter
        
        Thread[] threads = new Thread[10];
        
        // Create threads that increment counter
        for (int i = 0; i < threads.length; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < 1000; j++) {
                    counter++; // Race condition here
                }
            });
        }
        
        // Start all threads
        for (Thread thread : threads) {
            thread.start();
        }
        
        // Wait for all threads to complete
        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted during join");
            }
        }
        
        System.out.println("Expected counter value: 10000");
        System.out.println("Actual counter value: " + counter);
        System.out.println("Race condition occurred: " + (counter != 10000));
        
        System.out.println();
    }
    
    // Demonstrate synchronized methods
    private static void demonstrateSynchronizedMethods() {
        System.out.println("--- Synchronized Methods ---");
        
        SynchronizedCounter syncCounter = new SynchronizedCounter();
        
        Thread[] threads = new Thread[10];
        
        // Create threads that increment synchronized counter
        for (int i = 0; i < threads.length; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < 1000; j++) {
                    syncCounter.increment();
                }
            });
        }
        
        // Start all threads
        for (Thread thread : threads) {
            thread.start();
        }
        
        // Wait for all threads to complete
        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted during join");
            }
        }
        
        System.out.println("Synchronized counter value: " + syncCounter.getValue());
        System.out.println("No race condition: " + (syncCounter.getValue() == 10000));
        
        System.out.println();
    }
    
    // Demonstrate synchronized blocks
    private static void demonstrateSynchronizedBlocks() {
        System.out.println("--- Synchronized Blocks ---");
        
        BlockCounter blockCounter = new BlockCounter();
        
        Thread[] threads = new Thread[10];
        
        // Create threads that increment block counter
        for (int i = 0; i < threads.length; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < 1000; j++) {
                    blockCounter.increment();
                }
            });
        }
        
        // Start all threads
        for (Thread thread : threads) {
            thread.start();
        }
        
        // Wait for all threads to complete
        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted during join");
            }
        }
        
        System.out.println("Block synchronized counter value: " + blockCounter.getValue());
        System.out.println("No race condition: " + (blockCounter.getValue() == 10000));
        
        System.out.println();
    }
    
    // Demonstrate static synchronization
    private static void demonstrateStaticSynchronization() {
        System.out.println("--- Static Synchronization ---");
        
        Thread[] threads = new Thread[10];
        
        // Create threads that use static synchronized methods
        for (int i = 0; i < threads.length; i++) {
            threads[i] = new Thread(() -> {
                StaticCounter.increment();
            });
        }
        
        // Start all threads
        for (Thread thread : threads) {
            thread.start();
        }
        
        // Wait for all threads to complete
        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted during join");
            }
        }
        
        System.out.println("Static synchronized counter value: " + StaticCounter.getValue());
        System.out.println("No race condition: " + (StaticCounter.getValue() == 10));
        
        System.out.println();
    }
    
    // Demonstrate wait/notify
    private static void demonstrateWaitNotify() {
        System.out.println("--- Wait/Notify Demonstration ---");
        
        SharedResource resource = new SharedResource();
        
        // Producer thread
        Thread producer = new Thread(() -> {
            try {
                for (int i = 0; i < 5; i++) {
                    resource.produce(i);
                    Thread.sleep(1000);
                }
            } catch (InterruptedException e) {
                System.out.println("Producer interrupted");
            }
        }, "Producer");
        
        // Consumer thread
        Thread consumer = new Thread(() -> {
            try {
                for (int i = 0; i < 5; i++) {
                    resource.consume();
                    Thread.sleep(1500);
                }
            } catch (InterruptedException e) {
                System.out.println("Consumer interrupted");
            }
        }, "Consumer");
        
        consumer.start();
        producer.start();
        
        try {
            producer.join();
            consumer.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted");
        }
        
        System.out.println();
    }
    
    // Demonstrate volatile keyword
    private static void demonstrateVolatile() {
        System.out.println("--- Volatile Keyword ---");
        
        flag = false;
        
        // Writer thread
        Thread writer = new Thread(() -> {
            try {
                Thread.sleep(2000);
                flag = true;
                System.out.println("Writer set flag to true");
            } catch (InterruptedException e) {
                System.out.println("Writer interrupted");
            }
        }, "Writer");
        
        // Reader thread
        Thread reader = new Thread(() -> {
            while (!flag) {
                // Busy wait
            }
            System.out.println("Reader detected flag change");
        }, "Reader");
        
        reader.start();
        writer.start();
        
        try {
            writer.join();
            reader.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted");
        }
        
        System.out.println();
    }
    
    // Demonstrate atomic operations
    private static void demonstrateAtomicOperations() {
        System.out.println("--- Atomic Operations ---");
        
        atomicCounter.set(0);
        
        Thread[] threads = new Thread[10];
        
        // Create threads that increment atomic counter
        for (int i = 0; i < threads.length; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < 1000; j++) {
                    atomicCounter.incrementAndGet();
                }
            });
        }
        
        // Start all threads
        for (Thread thread : threads) {
            thread.start();
        }
        
        // Wait for all threads to complete
        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted during join");
            }
        }
        
        System.out.println("Atomic counter value: " + atomicCounter.get());
        System.out.println("No race condition: " + (atomicCounter.get() == 10000));
        
        System.out.println();
    }
    
    // Demonstrate deadlock
    private static void demonstrateDeadlock() {
        System.out.println("--- Deadlock Demonstration ---");
        
        Object lock1 = new Object();
        Object lock2 = new Object();
        
        // Thread 1 - acquires lock1 then lock2
        Thread thread1 = new Thread(() -> {
            synchronized (lock1) {
                System.out.println("Thread 1: Acquired lock1");
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    System.out.println("Thread 1 interrupted");
                }
                
                System.out.println("Thread 1: Waiting for lock2");
                synchronized (lock2) {
                    System.out.println("Thread 1: Acquired lock2");
                }
            }
        }, "Thread-1");
        
        // Thread 2 - acquires lock2 then lock1
        Thread thread2 = new Thread(() -> {
            synchronized (lock2) {
                System.out.println("Thread 2: Acquired lock2");
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    System.out.println("Thread 2 interrupted");
                }
                
                System.out.println("Thread 2: Waiting for lock1");
                synchronized (lock1) {
                    System.out.println("Thread 2: Acquired lock1");
                }
            }
        }, "Thread-2");
        
        thread1.start();
        thread2.start();
        
        // Wait for deadlock to occur
        try {
            Thread.sleep(3000);
            System.out.println("Deadlock likely occurred - threads are waiting indefinitely");
            
            // Interrupt threads to break deadlock
            thread1.interrupt();
            thread2.interrupt();
            
            thread1.join(1000);
            thread2.join(1000);
            
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted");
        }
        
        System.out.println();
    }
}

// Class with synchronized methods
class SynchronizedCounter {
    private int value = 0;
    
    public synchronized void increment() {
        value++;
    }
    
    public synchronized int getValue() {
        return value;
    }
    
    public synchronized void setValue(int value) {
        this.value = value;
    }
}

// Class with synchronized blocks
class BlockCounter {
    private int value = 0;
    private final Object lock = new Object();
    
    public void increment() {
        synchronized (lock) {
            value++;
        }
    }
    
    public int getValue() {
        synchronized (lock) {
            return value;
        }
    }
}

// Class with static synchronized methods
class StaticCounter {
    private static int value = 0;
    
    public static synchronized void increment() {
        value++;
        System.out.println(Thread.currentThread().getName() + " incremented static counter to " + value);
    }
    
    public static synchronized int getValue() {
        return value;
    }
}

// Shared resource for wait/notify demonstration
class SharedResource {
    private int data;
    private boolean hasData = false;
    
    public synchronized void produce(int value) throws InterruptedException {
        while (hasData) {
            wait(); // Wait if data is already available
        }
        
        data = value;
        hasData = true;
        System.out.println("Produced: " + value);
        
        notify(); // Notify consumer
    }
    
    public synchronized void consume() throws InterruptedException {
        while (!hasData) {
            wait(); // Wait if no data is available
        }
        
        System.out.println("Consumed: " + data);
        hasData = false;
        
        notify(); // Notify producer
    }
}
