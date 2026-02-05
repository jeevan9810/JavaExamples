/**
 * ThreadBasics - Comprehensive demonstration of thread fundamentals
 * 
 * This program demonstrates:
 * - Creating threads (extending Thread vs implementing Runnable)
 * - Thread lifecycle states
 * - Thread methods (start, join, sleep, yield, interrupt)
 * - Thread priorities
 * - Daemon threads
 * - Thread synchronization basics
 * - Thread naming
 */

import java.util.concurrent.TimeUnit;

public class ThreadBasics {
    
    public static void main(String[] args) {
        System.out.println("=== Thread Fundamentals ===\n");
        
        // Demonstrate thread creation methods
        demonstrateThreadCreation();
        
        // Demonstrate thread lifecycle
        demonstrateThreadLifecycle();
        
        // Demonstrate thread methods
        demonstrateThreadMethods();
        
        // Demonstrate thread priorities
        demonstrateThreadPriorities();
        
        // Demonstrate daemon threads
        demonstrateDaemonThreads();
        
        // Demonstrate thread interruption
        demonstrateThreadInterruption();
        
        // Demonstrate thread naming
        demonstrateThreadNaming();
        
        System.out.println("Thread basics demonstration completed!");
    }
    
    // Demonstrate different ways to create threads
    private static void demonstrateThreadCreation() {
        System.out.println("--- Thread Creation Methods ---");
        
        // Method 1: Extending Thread class
        Thread thread1 = new MyThread("Thread-1");
        
        // Method 2: Implementing Runnable interface
        Thread thread2 = new Thread(new MyRunnable(), "Thread-2");
        
        // Method 3: Using lambda expression (Java 8+)
        Thread thread3 = new Thread(() -> {
            for (int i = 0; i < 3; i++) {
                System.out.println("Lambda thread: " + i);
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    System.out.println("Lambda thread interrupted");
                }
            }
        }, "Lambda-Thread");
        
        // Start all threads
        thread1.start();
        thread2.start();
        thread3.start();
        
        // Wait for all threads to complete
        try {
            thread1.join();
            thread2.join();
            thread3.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted while waiting");
        }
        
        System.out.println();
    }
    
    // Demonstrate thread lifecycle states
    private static void demonstrateThreadLifecycle() {
        System.out.println("--- Thread Lifecycle States ---");
        
        Thread lifecycleThread = new Thread(() -> {
            try {
                // NEW -> RUNNABLE -> RUNNING
                System.out.println("Thread state after start: " + Thread.currentThread().getState());
                
                // RUNNING -> TIMED_WAITING (sleep)
                Thread.sleep(1000);
                System.out.println("Thread state after sleep: " + Thread.currentThread().getState());
                
                // RUNNING -> BLOCKED (synchronized block)
                synchronized (ThreadBasics.class) {
                    System.out.println("Thread state in synchronized block: " + Thread.currentThread().getState());
                }
                
                // RUNNING -> TERMINATED
                System.out.println("Thread state before termination: " + Thread.currentThread().getState());
                
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted during lifecycle demo");
            }
        }, "Lifecycle-Thread");
        
        // NEW state
        System.out.println("Thread state before start: " + lifecycleThread.getState());
        
        lifecycleThread.start();
        
        // Wait for thread to complete
        try {
            lifecycleThread.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted");
        }
        
        // TERMINATED state
        System.out.println("Thread state after completion: " + lifecycleThread.getState());
        
        System.out.println();
    }
    
    // Demonstrate thread methods
    private static void demonstrateThreadMethods() {
        System.out.println("--- Thread Methods ---");
        
        Thread methodThread = new Thread(() -> {
            Thread current = Thread.currentThread();
            
            // Thread information
            System.out.println("Thread name: " + current.getName());
            System.out.println("Thread ID: " + current.getId());
            System.out.println("Thread priority: " + current.getPriority());
            System.out.println("Thread group: " + current.getThreadGroup().getName());
            System.out.println("Is daemon: " + current.isDaemon());
            System.out.println("Is alive: " + current.isAlive());
            
            // Thread sleep
            try {
                System.out.println("Thread going to sleep for 1 second...");
                Thread.sleep(1000);
                System.out.println("Thread woke up");
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted during sleep");
            }
            
            // Thread yield
            System.out.println("Thread yielding control...");
            Thread.yield();
            System.out.println("Thread resumed after yield");
            
        }, "Methods-Thread");
        
        methodThread.start();
        
        try {
            methodThread.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted");
        }
        
        System.out.println();
    }
    
    // Demonstrate thread priorities
    private static void demonstrateThreadPriorities() {
        System.out.println("--- Thread Priorities ---");
        
        Thread minPriorityThread = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                System.out.println("Min priority thread: " + i);
                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    System.out.println("Min priority thread interrupted");
                }
            }
        }, "Min-Priority");
        
        Thread maxPriorityThread = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                System.out.println("Max priority thread: " + i);
                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    System.out.println("Max priority thread interrupted");
                }
            }
        }, "Max-Priority");
        
        Thread normalPriorityThread = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                System.out.println("Normal priority thread: " + i);
                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    System.out.println("Normal priority thread interrupted");
                }
            }
        }, "Normal-Priority");
        
        // Set priorities
        minPriorityThread.setPriority(Thread.MIN_PRIORITY);
        maxPriorityThread.setPriority(Thread.MAX_PRIORITY);
        normalPriorityThread.setPriority(Thread.NORM_PRIORITY);
        
        System.out.println("Min priority: " + Thread.MIN_PRIORITY);
        System.out.println("Normal priority: " + Thread.NORM_PRIORITY);
        System.out.println("Max priority: " + Thread.MAX_PRIORITY);
        
        // Start threads
        minPriorityThread.start();
        normalPriorityThread.start();
        maxPriorityThread.start();
        
        try {
            minPriorityThread.join();
            normalPriorityThread.join();
            maxPriorityThread.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted during priority demo");
        }
        
        System.out.println();
    }
    
    // Demonstrate daemon threads
    private static void demonstrateDaemonThreads() {
        System.out.println("--- Daemon Threads ---");
        
        Thread daemonThread = new Thread(() -> {
            int count = 0;
            while (true) {
                System.out.println("Daemon thread working: " + count++);
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    System.out.println("Daemon thread interrupted");
                    break;
                }
            }
        }, "Daemon-Thread");
        
        // Set as daemon before starting
        daemonThread.setDaemon(true);
        System.out.println("Is daemon thread: " + daemonThread.isDaemon());
        
        daemonThread.start();
        
        // Main thread sleeps for 2 seconds then exits
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted");
        }
        
        System.out.println("Main thread exiting - daemon thread will terminate");
        System.out.println();
    }
    
    // Demonstrate thread interruption
    private static void demonstrateThreadInterruption() {
        System.out.println("--- Thread Interruption ---");
        
        Thread interruptibleThread = new Thread(() -> {
            System.out.println("Interruptible thread started");
            
            try {
                for (int i = 0; i < 10; i++) {
                    System.out.println("Working... " + i);
                    
                    // Check interruption status
                    if (Thread.currentThread().isInterrupted()) {
                        System.out.println("Thread was interrupted, stopping...");
                        break;
                    }
                    
                    Thread.sleep(500);
                }
            } catch (InterruptedException e) {
                System.out.println("Thread caught InterruptedException");
                // Restore interruption status
                Thread.currentThread().interrupt();
            }
            
            System.out.println("Interruptible thread finished");
        }, "Interruptible-Thread");
        
        interruptibleThread.start();
        
        // Interrupt the thread after 2 seconds
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted");
        }
        
        System.out.println("Main thread interrupting worker thread...");
        interruptibleThread.interrupt();
        
        try {
            interruptibleThread.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted while joining");
        }
        
        System.out.println();
    }
    
    // Demonstrate thread naming
    private static void demonstrateThreadNaming() {
        System.out.println("--- Thread Naming ---");
        
        // Thread with default name
        Thread defaultNameThread = new Thread(() -> {
            System.out.println("Default name: " + Thread.currentThread().getName());
        });
        
        // Thread with custom name
        Thread customNameThread = new Thread(() -> {
            System.out.println("Custom name: " + Thread.currentThread().getName());
        }, "Custom-Name-Thread");
        
        // Thread with name change
        Thread nameChangeThread = new Thread(() -> {
            Thread current = Thread.currentThread();
            System.out.println("Original name: " + current.getName());
            current.setName("Changed-Name");
            System.out.println("Changed name: " + current.getName());
        }, "Original-Name");
        
        defaultNameThread.start();
        customNameThread.start();
        nameChangeThread.start();
        
        try {
            defaultNameThread.join();
            customNameThread.join();
            nameChangeThread.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted during naming demo");
        }
        
        System.out.println();
    }
}

// Custom Thread class
class MyThread extends Thread {
    
    public MyThread(String name) {
        super(name);
    }
    
    @Override
    public void run() {
        System.out.println("MyThread " + getName() + " started");
        
        for (int i = 0; i < 3; i++) {
            System.out.println("MyThread " + getName() + ": " + i);
            try {
                Thread.sleep(700);
            } catch (InterruptedException e) {
                System.out.println("MyThread " + getName() + " interrupted");
            }
        }
        
        System.out.println("MyThread " + getName() + " finished");
    }
}

// Custom Runnable implementation
class MyRunnable implements Runnable {
    
    @Override
    public void run() {
        Thread current = Thread.currentThread();
        System.out.println("MyRunnable " + current.getName() + " started");
        
        for (int i = 0; i < 3; i++) {
            System.out.println("MyRunnable " + current.getName() + ": " + i);
            try {
                Thread.sleep(600);
            } catch (InterruptedException e) {
                System.out.println("MyRunnable " + current.getName() + " interrupted");
            }
        }
        
        System.out.println("MyRunnable " + current.getName() + " finished");
    }
}
