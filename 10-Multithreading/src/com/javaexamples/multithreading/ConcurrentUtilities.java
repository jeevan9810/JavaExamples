/**
 * ConcurrentUtilities - Comprehensive demonstration of Java concurrency utilities
 * 
 * This program demonstrates:
 * - ExecutorService and thread pools
 * - Callable and Future
 * - CompletableFuture
 * - CountDownLatch
 * - CyclicBarrier
 * - Semaphore
 * - BlockingQueue
 * - ThreadLocal
 * - Lock and Condition
 */

import java.util.concurrent.*;
import java.util.concurrent.locks.*;
import java.util.concurrent.atomic.*;
import java.util.*;

public class ConcurrentUtilities {
    
    public static void main(String[] args) {
        System.out.println("=== Java Concurrency Utilities ===\n");
        
        // Demonstrate ExecutorService
        demonstrateExecutorService();
        
        // Demonstrate Callable and Future
        demonstrateCallableFuture();
        
        // Demonstrate CompletableFuture
        demonstrateCompletableFuture();
        
        // Demonstrate CountDownLatch
        demonstrateCountDownLatch();
        
        // Demonstrate CyclicBarrier
        demonstrateCyclicBarrier();
        
        // Demonstrate Semaphore
        demonstrateSemaphore();
        
        // Demonstrate BlockingQueue
        demonstrateBlockingQueue();
        
        // Demonstrate ThreadLocal
        demonstrateThreadLocal();
        
        // Demonstrate Lock and Condition
        demonstrateLockCondition();
        
        System.out.println("Concurrent utilities demonstration completed!");
    }
    
    // Demonstrate ExecutorService
    private static void demonstrateExecutorService() {
        System.out.println("--- ExecutorService ---");
        
        // Create thread pool
        ExecutorService executor = Executors.newFixedThreadPool(3);
        
        // Submit tasks
        for (int i = 0; i < 5; i++) {
            final int taskId = i;
            executor.submit(() -> {
                System.out.println("Task " + taskId + " executed by " + 
                                 Thread.currentThread().getName());
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    System.out.println("Task " + taskId + " interrupted");
                }
                System.out.println("Task " + taskId + " completed");
            });
        }
        
        // Shutdown executor
        executor.shutdown();
        try {
            if (!executor.awaitTermination(5, TimeUnit.SECONDS)) {
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
        }
        
        System.out.println();
    }
    
    // Demonstrate Callable and Future
    private static void demonstrateCallableFuture() {
        System.out.println("--- Callable and Future ---");
        
        ExecutorService executor = Executors.newFixedThreadPool(3);
        List<Future<Integer>> futures = new ArrayList<>();
        
        // Submit callable tasks
        for (int i = 0; i < 5; i++) {
            final int taskId = i;
            Future<Integer> future = executor.submit(() -> {
                System.out.println("Callable task " + taskId + " started");
                Thread.sleep(1000);
                return taskId * 10;
            });
            futures.add(future);
        }
        
        // Get results
        for (int i = 0; i < futures.size(); i++) {
            try {
                Integer result = futures.get(i).get(2, TimeUnit.SECONDS);
                System.out.println("Future " + i + " result: " + result);
            } catch (TimeoutException e) {
                System.out.println("Future " + i + " timed out");
                futures.get(i).cancel(true);
            } catch (Exception e) {
                System.out.println("Future " + i + " failed: " + e.getMessage());
            }
        }
        
        executor.shutdown();
        System.out.println();
    }
    
    // Demonstrate CompletableFuture
    private static void demonstrateCompletableFuture() {
        System.out.println("--- CompletableFuture ---");
        
        // Create completable futures
        CompletableFuture<String> future1 = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return "Result 1";
        });
        
        CompletableFuture<String> future2 = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(800);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return "Result 2";
        });
        
        // Chain operations
        CompletableFuture<String> combined = future1
            .thenCombine(future2, (result1, result2) -> {
                return result1 + " + " + result2;
            })
            .thenApply(result -> "Combined: " + result)
            .exceptionally(ex -> "Error: " + ex.getMessage());
        
        // Handle result
        combined.thenAccept(result -> {
            System.out.println("CompletableFuture result: " + result);
        });
        
        // Wait for completion
        try {
            combined.get(3, TimeUnit.SECONDS);
        } catch (Exception e) {
            System.out.println("CompletableFuture failed: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // Demonstrate CountDownLatch
    private static void demonstrateCountDownLatch() {
        System.out.println("--- CountDownLatch ---");
        
        int workerCount = 3;
        CountDownLatch latch = new CountDownLatch(workerCount);
        
        // Create worker threads
        for (int i = 0; i < workerCount; i++) {
            final int workerId = i;
            new Thread(() -> {
                try {
                    System.out.println("Worker " + workerId + " started");
                    Thread.sleep(1000 + workerId * 500);
                    System.out.println("Worker " + workerId + " completed");
                } catch (InterruptedException e) {
                    System.out.println("Worker " + workerId + " interrupted");
                } finally {
                    latch.countDown();
                }
            }).start();
        }
        
        // Wait for all workers to complete
        try {
            System.out.println("Main thread waiting for workers...");
            latch.await();
            System.out.println("All workers completed!");
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted");
        }
        
        System.out.println();
    }
    
    // Demonstrate CyclicBarrier
    private static void demonstrateCyclicBarrier() {
        System.out.println("--- CyclicBarrier ---");
        
        int partyCount = 3;
        CyclicBarrier barrier = new CyclicBarrier(partyCount, () -> {
            System.out.println("All parties reached barrier - proceeding!");
        });
        
        // Create threads that use barrier
        for (int i = 0; i < partyCount; i++) {
            final int threadId = i;
            new Thread(() -> {
                try {
                    System.out.println("Thread " + threadId + " started work");
                    Thread.sleep(1000 + threadId * 200);
                    System.out.println("Thread " + threadId + " waiting at barrier");
                    
                    barrier.await();
                    
                    System.out.println("Thread " + threadId + " passed barrier");
                } catch (InterruptedException | BrokenBarrierException e) {
                    System.out.println("Thread " + threadId + " interrupted or barrier broken");
                }
            }).start();
        }
        
        // Wait for barrier action
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted");
        }
        
        System.out.println();
    }
    
    // Demonstrate Semaphore
    private static void demonstrateSemaphore() {
        System.out.println("--- Semaphore ---");
        
        int permits = 2;
        Semaphore semaphore = new Semaphore(permits);
        
        // Create threads that compete for permits
        for (int i = 0; i < 5; i++) {
            final int threadId = i;
            new Thread(() -> {
                try {
                    System.out.println("Thread " + threadId + " trying to acquire permit");
                    semaphore.acquire();
                    
                    System.out.println("Thread " + threadId + " acquired permit, working...");
                    Thread.sleep(2000);
                    
                    System.out.println("Thread " + threadId + " releasing permit");
                    semaphore.release();
                    
                } catch (InterruptedException e) {
                    System.out.println("Thread " + threadId + " interrupted");
                }
            }).start();
        }
        
        // Wait for all threads to complete
        try {
            Thread.sleep(8000);
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted");
        }
        
        System.out.println();
    }
    
    // Demonstrate BlockingQueue
    private static void demonstrateBlockingQueue() {
        System.out.println("--- BlockingQueue ---");
        
        BlockingQueue<String> queue = new ArrayBlockingQueue<>(3);
        
        // Producer thread
        Thread producer = new Thread(() -> {
            try {
                for (int i = 0; i < 5; i++) {
                    String item = "Item " + i;
                    System.out.println("Producing: " + item);
                    queue.put(item); // Blocks if queue is full
                    Thread.sleep(500);
                }
            } catch (InterruptedException e) {
                System.out.println("Producer interrupted");
            }
        });
        
        // Consumer thread
        Thread consumer = new Thread(() -> {
            try {
                for (int i = 0; i < 5; i++) {
                    String item = queue.take(); // Blocks if queue is empty
                    System.out.println("Consuming: " + item);
                    Thread.sleep(800);
                }
            } catch (InterruptedException e) {
                System.out.println("Consumer interrupted");
            }
        });
        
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
    
    // Demonstrate ThreadLocal
    private static void demonstrateThreadLocal() {
        System.out.println("--- ThreadLocal ---");
        
        ThreadLocal<String> threadLocal = ThreadLocal.withInitial(() -> "Initial Value");
        
        // Create threads with different ThreadLocal values
        for (int i = 0; i < 3; i++) {
            final int threadId = i;
            new Thread(() -> {
                System.out.println("Thread " + threadId + " initial value: " + threadLocal.get());
                
                threadLocal.set("Thread " + threadId + " Value");
                System.out.println("Thread " + threadId + " new value: " + threadLocal.get());
                
                threadLocal.remove();
                System.out.println("Thread " + threadId + " after remove: " + threadLocal.get());
            }).start();
        }
        
        // Wait for all threads to complete
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted");
        }
        
        System.out.println();
    }
    
    // Demonstrate Lock and Condition
    private static void demonstrateLockCondition() {
        System.out.println("--- Lock and Condition ---");
        
        Lock lock = new ReentrantLock();
        Condition condition = lock.newCondition();
        
        // Waiter thread
        Thread waiter = new Thread(() -> {
            lock.lock();
            try {
                System.out.println("Waiter thread waiting for condition");
                condition.await(); // Wait for signal
                System.out.println("Waiter thread woke up");
            } catch (InterruptedException e) {
                System.out.println("Waiter thread interrupted");
            } finally {
                lock.unlock();
            }
        });
        
        // Signaler thread
        Thread signaler = new Thread(() -> {
            try {
                Thread.sleep(2000);
                lock.lock();
                try {
                    System.out.println("Signaler thread signaling condition");
                    condition.signal(); // Signal waiting thread
                } finally {
                    lock.unlock();
                }
            } catch (InterruptedException e) {
                System.out.println("Signaler thread interrupted");
            }
        });
        
        waiter.start();
        signaler.start();
        
        try {
            waiter.join();
            signaler.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted");
        }
        
        System.out.println();
    }
}
