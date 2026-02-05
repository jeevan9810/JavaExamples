/**
 * JvmInternals - Comprehensive demonstration of JVM internals and memory management
 * 
 * This program demonstrates:
 * - Memory management and garbage collection
 * - Class loading and bytecode
 * - JVM architecture and runtime
 * - Performance monitoring and profiling
 * - JIT compilation and optimization
 * - Native methods and JNI
 * - Security manager and permissions
 * - JVM tuning and configuration
 */

import java.lang.management.*;
import java.lang.reflect.*;
import java.util.*;
import java.util.concurrent.*;

public class JvmInternals {
    
    public static void main(String[] args) {
        System.out.println("=== JVM Internals ===\n");
        
        // Demonstrate memory management
        demonstrateMemoryManagement();
        
        // Demonstrate garbage collection
        demonstrateGarbageCollection();
        
        // Demonstrate class loading
        demonstrateClassLoading();
        
        // Demonstrate JVM runtime information
        demonstrateJvmRuntime();
        
        // Demonstrate performance monitoring
        demonstratePerformanceMonitoring();
        
        // Demonstrate JIT compilation
        demonstrateJitCompilation();
        
        // Demonstrate native methods
        demonstrateNativeMethods();
        
        // Demonstrate security manager
        demonstrateSecurityManager();
        
        System.out.println("JVM internals demonstration completed!");
    }
    
    // Demonstrate memory management
    private static void demonstrateMemoryManagement() {
        System.out.println("--- Memory Management ---");
        
        // Memory usage
        Runtime runtime = Runtime.getRuntime();
        long totalMemory = runtime.totalMemory();
        long freeMemory = runtime.freeMemory();
        long maxMemory = runtime.maxMemory();
        
        System.out.println("Total memory: " + (totalMemory / 1024 / 1024) + " MB");
        System.out.println("Free memory: " + (freeMemory / 1024 / 1024) + " MB");
        System.out.println("Max memory: " + (maxMemory / 1024 / 1024) + " MB");
        System.out.println("Used memory: " + ((totalMemory - freeMemory) / 1024 / 1024) + " MB");
        
        // Memory allocation
        List<byte[]> allocations = new ArrayList<>();
        for (int i = 0; i < 100; i++) {
            byte[] array = new byte[1024 * 10]; // 10KB
            allocations.add(array);
        }
        
        System.out.println("Allocated " + allocations.size() + " arrays of 10KB each");
        
        // Memory pools
        demonstrateMemoryPools();
        
        // Weak references
        demonstrateWeakReferences();
        
        // Soft references
        demonstrateSoftReferences();
        
        // Phantom references
        demonstratePhantomReferences();
        
        System.out.println();
    }
    
    // Demonstrate garbage collection
    private static void demonstrateGarbageCollection() {
        System.out.println("--- Garbage Collection ---");
        
        // GC information
        MemoryMXBean memoryMxBean = ManagementFactory.getMemoryMXBean();
        System.out.println("Heap memory usage: " + memoryMxBean.getHeapMemoryUsage());
        System.out.println("Non-heap memory usage: " + memoryMxBean.getNonHeapMemoryUsage());
        
        // Garbage collection MXBeans
        List<GarbageCollectorMXBean> gcBeans = ManagementFactory.getGarbageCollectorMXBeans();
        System.out.println("Garbage collectors:");
        for (GarbageCollectorMXBean gcBean : gcBeans) {
            System.out.println("  " + gcBean.getName());
            System.out.println("    Collections: " + gcBean.getCollectionCount());
            System.out.println("    Collection time: " + gcBean.getCollectionTime() + "ms");
        }
        
        // Force garbage collection
        System.out.println("Forcing garbage collection...");
        System.gc();
        
        // Wait for GC to complete
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        System.out.println("Garbage collection completed");
        
        System.out.println();
    }
    
    // Demonstrate class loading
    private static void demonstrateClassLoading() {
        System.out.println("--- Class Loading ---");
        
        // Class loader hierarchy
        ClassLoader systemLoader = ClassLoader.getSystemClassLoader();
        ClassLoader parentLoader = systemLoader.getParent();
        
        System.out.println("System class loader: " + systemLoader);
        System.out.println("Parent class loader: " + parentLoader);
        
        // Dynamic class loading
        try {
            Class<?> loadedClass = Class.forName("java.util.ArrayList");
            System.out.println("Dynamically loaded: " + loadedClass.getName());
            
            // Custom class loading
            URLClassLoader urlLoader = new URLClassLoader(new URL[0]);
            Class<?> customClass = urlLoader.loadClass("java.util.HashMap");
            System.out.println("Custom loaded: " + customClass.getName());
            
        } catch (ClassNotFoundException e) {
            System.err.println("Class not found: " + e.getMessage());
        }
        
        // Class loading statistics
        ClassLoadingMXBean classLoaderMxBean = ManagementFactory.getClassLoadingMXBean();
        System.out.println("Loaded classes: " + classLoaderMxBean.getLoadedClassCount());
        System.out.println("Total loaded classes: " + classLoaderMxBean.getTotalLoadedClassCount());
        System.out.println("Unloaded classes: " + classLoaderMxBean.getUnloadedClassCount());
        
        System.out.println();
    }
    
    // Demonstrate JVM runtime information
    private static void demonstrateJvmRuntime() {
        System.out.println("--- JVM Runtime Information ---");
        
        // Runtime MXBean
        RuntimeMXBean runtimeMxBean = ManagementFactory.getRuntimeMXBean();
        
        System.out.println("JVM name: " + runtimeMxBean.getVmName());
        System.out.println("JVM vendor: " + runtimeMxBean.getVmVendor());
        System.out.println("JVM version: " + runtimeMxBean.getVmVersion());
        System.out.println("Java version: " + runtimeMxBean.getSpecVersion());
        System.out.println("Class path: " + runtimeMxBean.getClassPath());
        System.out.println("Library path: " + runtimeMxBean.getLibraryPath());
        
        // Input arguments
        List<String> inputArguments = runtimeMxBean.getInputArguments();
        System.out.println("JVM arguments:");
        for (String arg : inputArguments) {
            System.out.println("  " + arg);
        }
        
        // Boot class path
        System.out.println("Boot class path: " + runtimeMxBean.getBootClassPath());
        
        // Start time
        long startTime = runtimeMxBean.getStartTime();
        long uptime = runtimeMxBean.getUptime();
        System.out.println("JVM start time: " + new Date(startTime));
        System.out.println("JVM uptime: " + uptime + "ms");
        
        System.out.println();
    }
    
    // Demonstrate performance monitoring
    private static void demonstratePerformanceMonitoring() {
        System.out.println("--- Performance Monitoring ---");
        
        // Thread MXBean
        ThreadMXBean threadMxBean = ManagementFactory.getThreadMXBean();
        System.out.println("Thread count: " + threadMxBean.getThreadCount());
        System.out.println("Peak thread count: " + threadMxBean.getPeakThreadCount());
        System.out.println("Daemon thread count: " + threadMxBean.getDaemonThreadCount());
        
        // Operating system MXBean
        OperatingSystemMXBean osMxBean = ManagementFactory.getOperatingSystemMXBean();
        System.out.println("Available processors: " + osMxBean.getAvailableProcessors());
        System.out.println("System load average: " + Arrays.toString(osMxBean.getSystemLoadAverage()));
        
        // Compilation MXBean
        CompilationMXBean compilationMxBean = ManagementFactory.getCompilationMXBean();
        System.out.println("Compilation time monitoring supported: " + compilationMxBean.isCompilationTimeMonitoringSupported());
        if (compilationMxBean.isCompilationTimeMonitoringSupported()) {
            System.out.println("Total compilation time: " + compilationMxBean.getTotalCompilationTime());
        }
        
        // Thread CPU time
        ThreadMXBean threadCpuMxBean = ManagementFactory.getThreadMXBean();
        if (threadCpuMxBean.isThreadCpuTimeSupported()) {
            long[] ids = threadMxBean.getAllThreadIds();
            for (long id : ids) {
                long cpuTime = threadCpuMxBean.getThreadCpuTime(id);
                long userTime = threadCpuMxBean.getThreadUserTime(id);
                System.out.println("Thread " + id + " CPU time: " + cpuTime + "ns");
                System.out.println("Thread " + id + " user time: " + userTime + "ns");
            }
        }
        
        System.out.println();
    }
    
    // Demonstrate JIT compilation
    private static void demonstrateJitCompilation() {
        System.out.println("--- JIT Compilation ---");
        
        // JIT compilation monitoring
        CompilationMXBean compilationMxBean = ManagementFactory.getCompilationMXBean();
        System.out.println("JIT compilation name: " + compilationMxBean.getName());
        
        if (compilationMxBean.isCompilationTimeMonitoringSupported()) {
            System.out.println("JIT compilation time: " + compilationMxBean.getTotalCompilationTime() + "ms");
        }
        
        // Hot methods detection
        System.out.println("Detecting hot methods...");
        for (int i = 0; i < 10000; i++) {
            hotMethod(i);
        }
        
        // Method compilation information
        try {
            Method method = JvmInternals.class.getMethod("hotMethod", int.class);
            boolean isNative = Modifier.isNative(method.getModifiers());
            System.out.println("hotMethod is native: " + isNative);
            
            // Check if method is compiled
            if (method.isSynthetic()) {
                System.out.println("hotMethod is synthetic (likely JIT compiled)");
            }
            
        } catch (NoSuchMethodException e) {
            System.err.println("Method not found: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // Demonstrate native methods
    private static void demonstrateNativeMethods() {
        System.out.println("--- Native Methods ---");
        
        // Load native library
        try {
            System.loadLibrary("java"); // Load standard Java library
            
            // Call native method
            String systemInfo = getSystemInfo();
            System.out.println("System info: " + systemInfo);
            
        } catch (UnsatisfiedLinkError e) {
            System.err.println("Native library not found: " + e.getMessage());
        }
        
        // JNI demonstration
        System.out.println("JNI native method demonstration");
        
        System.out.println();
    }
    
    // Demonstrate security manager
    private static void demonstrateSecurityManager() {
        System.out.println("--- Security Manager ---");
        
        SecurityManager originalSecurityManager = System.getSecurityManager();
        System.out.println("Current security manager: " + originalSecurityManager);
        
        // Create custom security manager
        SecurityManager customSecurityManager = new CustomSecurityManager();
        
        try {
            System.setSecurityManager(customSecurityManager);
            System.out.println("Set custom security manager");
            
            // Test security restrictions
            System.getProperty("user.home"); // May be restricted
            
        } catch (SecurityException e) {
            System.out.println("Security exception: " + e.getMessage());
        } finally {
            // Restore original security manager
            System.setSecurityManager(originalSecurityManager);
            System.out.println("Restored original security manager");
        }
        
        System.out.println();
    }
    
    // Helper methods for demonstrations
    
    private static void demonstrateMemoryPools() {
        System.out.println("Memory Pools:");
        
        // Object pool example
        ObjectPool<String> stringPool = new ObjectPool<>(() -> "PooledString");
        
        String pooled1 = stringPool.acquire();
        String pooled2 = stringPool.acquire();
        
        System.out.println("Acquired from pool: " + pooled1 + ", " + pooled2);
        
        stringPool.release(pooled1);
        stringPool.release(pooled2);
        
        System.out.println("Released to pool");
    }
    
    private static void demonstrateWeakReferences() {
        System.out.println("Weak References:");
        
        Object obj = new Object();
        WeakReference<Object> weakRef = new WeakReference<>(obj);
        
        System.out.println("Weak reference before GC: " + weakRef.get());
        
        obj = null; // Make object eligible for GC
        System.gc();
        
        System.out.println("Weak reference after GC: " + weakRef.get());
    }
    
    private static void demonstrateSoftReferences() {
        System.out.println("Soft References:");
        
        Object obj = new Object();
        SoftReference<Object> softRef = new SoftReference<>(obj);
        
        System.out.println("Soft reference before GC: " + softRef.get());
        
        obj = null; // Make object eligible for GC
        System.gc();
        
        System.out.println("Soft reference after GC: " + softRef.get());
    }
    
    private static void demonstratePhantomReferences() {
        System.out.println("Phantom References:");
        
        Object obj = new Object();
        ReferenceQueue<Object> queue = new ReferenceQueue<>();
        PhantomReference<Object> phantomRef = new PhantomReference<>(obj, queue);
        
        System.out.println("Phantom reference created");
        
        obj = null; // Make object eligible for GC
        System.gc();
        
        try {
            Reference<?> ref = queue.remove(1000); // Wait for reference to be enqueued
            if (ref != null) {
                System.out.println("Phantom reference enqueued");
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    
    // Native method declaration
    private static native String getSystemInfo();
    
    // Hot method for JIT demonstration
    private static void hotMethod(int value) {
        // This method will be JIT compiled after repeated calls
        int result = value * 2;
        result = result + 10;
        result = result / 2;
    }
    
    // Custom security manager
    static class CustomSecurityManager extends SecurityManager {
        @Override
        public void checkPermission(Permission perm) {
            System.out.println("Checking permission: " + perm);
            super.checkPermission(perm);
        }
        
        @Override
        public void checkExec(String cmd) {
            System.out.println("Checking exec command: " + cmd);
            throw new SecurityException("Command execution not allowed");
        }
    }
}

// Object pool implementation
class ObjectPool<T> {
    private final Queue<T> pool = new ConcurrentLinkedQueue<>();
    private final Supplier<T> factory;
    private final int maxSize;
    
    public ObjectPool(Supplier<T> factory) {
        this(factory, 10);
    }
    
    public ObjectPool(Supplier<T> factory, int maxSize) {
        this.factory = factory;
        this.maxSize = maxSize;
    }
    
    public T acquire() {
        T obj = pool.poll();
        if (obj == null) {
            obj = factory.get();
        }
        return obj;
    }
    
    public void release(T obj) {
        if (pool.size() < maxSize) {
            pool.offer(obj);
        }
    }
}
