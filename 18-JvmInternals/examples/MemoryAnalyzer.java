/**
 * MemoryAnalyzer - Tool for analyzing JVM memory usage and patterns
 * 
 * This program demonstrates:
 * - Memory allocation patterns
 * - Memory leak detection
 * - Object lifecycle analysis
 * - Heap dump analysis concepts
 * - Memory profiling techniques
 * - Garbage collection behavior
 * - Memory optimization strategies
 */

import java.lang.management.*;
import java.lang.ref.*;
import java.util.*;
import java.util.concurrent.*;

public class MemoryAnalyzer {
    
    public static void main(String[] args) {
        System.out.println("=== Memory Analyzer ===\n");
        
        // Demonstrate memory allocation patterns
        demonstrateMemoryAllocation();
        
        // Demonstrate memory leak detection
        demonstrateMemoryLeakDetection();
        
        // Demonstrate object lifecycle
        demonstrateObjectLifecycle();
        
        // Demonstrate memory profiling
        demonstrateMemoryProfiling();
        
        // Demonstrate GC behavior
        demonstrateGarbageCollectionBehavior();
        
        // Demonstrate memory optimization
        demonstrateMemoryOptimization();
        
        System.out.println("Memory analyzer demonstration completed!");
    }
    
    // Demonstrate memory allocation patterns
    private static void demonstrateMemoryAllocation() {
        System.out.println("--- Memory Allocation Patterns ---");
        
        // Small object allocation
        List<SmallObject> smallObjects = new ArrayList<>();
        long startTime = System.currentTimeMillis();
        
        for (int i = 0; i < 100000; i++) {
            smallObjects.add(new SmallObject(i));
        }
        
        long endTime = System.currentTimeMillis();
        System.out.println("Allocated " + smallObjects.size() + " small objects in " + 
                         (endTime - startTime) + "ms");
        
        // Large object allocation
        List<LargeObject> largeObjects = new ArrayList<>();
        startTime = System.currentTimeMillis();
        
        for (int i = 0; i < 1000; i++) {
            largeObjects.add(new LargeObject(i));
        }
        
        endTime = System.currentTimeMillis();
        System.out.println("Allocated " + largeObjects.size() + " large objects in " + 
                         (endTime - startTime) + "ms");
        
        // Array allocation
        startTime = System.currentTimeMillis();
        int[][] arrays = new int[1000][100];
        for (int i = 0; i < 1000; i++) {
            for (int j = 0; j < 1000; j++) {
                arrays[i][j] = i * j;
            }
        }
        endTime = System.currentTimeMillis();
        System.out.println("Allocated 2D array in " + (endTime - startTime) + "ms");
        
        // Memory usage after allocations
        MemoryMXBean memoryMxBean = ManagementFactory.getMemoryMXBean();
        MemoryUsage heapUsage = memoryMxBean.getHeapMemoryUsage();
        System.out.println("Heap after allocations: " + 
                         (heapUsage.getUsed() / 1024 / 1024) + " MB");
        
        System.out.println();
    }
    
    // Demonstrate memory leak detection
    private static void demonstrateMemoryLeakDetection() {
        System.out.println("--- Memory Leak Detection ---");
        
        // Potential memory leak with static collection
        MemoryLeakDetector.leakyObjects.add(new LeakyObject("Leak 1"));
        MemoryLeakDetector.leakyObjects.add(new LeakyObject("Leak 2"));
        
        System.out.println("Added objects to static collection: " + 
                         MemoryLeakDetector.leakyObjects.size());
        
        // Force GC
        System.gc();
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        // Check if objects are still reachable
        System.out.println("Objects still reachable after GC: " + 
                         MemoryLeakDetector.leakyObjects.size());
        
        // Memory leak with thread-local storage
        MemoryLeakDetector.threadLocal.set(new LeakyObject("ThreadLocal Leak"));
        System.out.println("Added object to ThreadLocal");
        
        // Clean up thread-local
        MemoryLeakDetector.threadLocal.remove();
        
        // Circular reference leak
        CircularReference circular = new CircularReference();
        System.out.println("Created circular reference: " + circular);
        
        // Clear circular reference
        circular.clear();
        System.out.println("Cleared circular reference");
        
        System.out.println();
    }
    
    // Demonstrate object lifecycle
    private static void demonstrateObjectLifecycle() {
        System.out.println("--- Object Lifecycle ---");
        
        // Object creation and finalization
        List<FinalizableObject> objects = new ArrayList<>();
        
        for (int i = 0; i < 10; i++) {
            objects.add(new FinalizableObject("Object " + i));
        }
        
        System.out.println("Created " + objects.size() + " finalizable objects");
        
        // Clear references to trigger finalization
        objects.clear();
        
        // Force GC to trigger finalization
        System.gc();
        
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        System.out.println("Finalized objects count: " + 
                         FinalizableObject.finalizedCount);
        
        System.out.println();
    }
    
    // Demonstrate memory profiling
    private static void demonstrateMemoryProfiling() {
        System.out.println("--- Memory Profiling ---");
        
        // Memory usage monitoring
        MemoryMXBean memoryMxBean = ManagementFactory.getMemoryMXBean();
        
        // Baseline memory
        MemoryUsage baseline = memoryMxBean.getHeapMemoryUsage();
        System.out.println("Baseline heap usage: " + 
                         (baseline.getUsed() / 1024 / 1024) + " MB");
        
        // Create objects and monitor memory growth
        List<ProfilingObject> objects = new ArrayList<>();
        for (int i = 0; i < 10000; i++) {
            objects.add(new ProfilingObject(i));
            
            if (i % 1000 == 0) {
                MemoryUsage current = memoryMxBean.getHeapMemoryUsage();
                System.out.println("After " + i + " objects: " + 
                                 (current.getUsed() / 1024 / 1024) + " MB");
            }
        }
        
        // Memory pool analysis
        analyzeMemoryPools();
        
        // Reference queue analysis
        analyzeReferenceQueues();
        
        System.out.println();
    }
    
    // Demonstrate GC behavior
    private static void demonstrateGarbageCollectionBehavior() {
        System.out.println("--- Garbage Collection Behavior ---");
        
        // GC monitoring
        List<GarbageCollectorMXBean> gcBeans = ManagementFactory.getGarbageCollectorMXBeans();
        
        // Reset GC statistics
        for (GarbageCollectorMXBean gcBean : gcBeans) {
            if (gcBean instanceof MemoryManagerMXBean) {
                MemoryManagerMXBean memoryManager = (MemoryManagerMXBean) gcBean;
                try {
                    memoryManager.setVerbose(true);
                    System.out.println("Enabled GC verbose for " + gcBean.getName());
                } catch (Exception e) {
                    System.err.println("Cannot enable GC verbose: " + e.getMessage());
                }
            }
        }
        
        // Generate garbage and monitor GC
        System.out.println("Generating garbage...");
        
        for (int i = 0; i < 1000; i++) {
            // Create temporary objects
            String temp = new String("Temporary object " + i);
            temp = temp + " modified";
        }
        
        // Force GC
        System.gc();
        
        // Wait for GC to complete
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        // Check GC statistics
        for (GarbageCollectorMXBean gcBean : gcBeans) {
            System.out.println("GC " + gcBean.getName() + ":");
            System.out.println("  Collections: " + gcBean.getCollectionCount());
            System.out.println("  Collection time: " + gcBean.getCollectionTime() + "ms");
        }
        
        System.out.println();
    }
    
    // Demonstrate memory optimization
    private static void demonstrateMemoryOptimization() {
        System.out.println("--- Memory Optimization ---");
        
        // Object reuse patterns
        demonstrateObjectReuse();
        
        // Primitive vs object comparison
        demonstratePrimitiveVsObject();
        
        // String optimization
        demonstrateStringOptimization();
        
        // Collection optimization
        demonstrateCollectionOptimization();
        
        // Weak reference usage
        demonstrateWeakReferenceUsage();
        
        System.out.println();
    }
    
    // Helper methods for memory analysis
    
    private static void analyzeMemoryPools() {
        System.out.println("Memory Pool Analysis:");
        
        // String interning
        String interned1 = "Interned String".intern();
        String interned2 = "Interned String".intern();
        boolean sameInterned = (interned1 == interned2);
        System.out.println("String interning same reference: " + sameInterned);
        
        // Constant pool
        Integer int1 = Integer.valueOf(127);
        Integer int2 = Integer.valueOf(127);
        boolean sameInt = (int1 == int2);
        System.out.println("Integer.valueOf(127) same reference: " + sameInt);
        
        Integer int3 = Integer.valueOf(128);
        Integer int4 = Integer.valueOf(128);
        boolean sameInt2 = (int3 == int4);
        System.out.println("Integer.valueOf(128) same reference: " + sameInt2);
    }
    
    private static void analyzeReferenceQueues() {
        System.out.println("Reference Queue Analysis:");
        
        ReferenceQueue<Object> queue = new ReferenceQueue<>();
        List<WeakReference<Object>> weakRefs = new ArrayList<>();
        
        // Create weak references
        for (int i = 0; i < 5; i++) {
            Object obj = new Object();
            weakRefs.add(new WeakReference<>(obj, queue));
        }
        
        // Clear strong references
        weakRefs.clear();
        
        // Force GC
        System.gc();
        
        // Check queue
        int enqueuedCount = 0;
        Reference<?> ref;
        while ((ref = queue.poll()) != null) {
            enqueuedCount++;
        }
        
        System.out.println("Enqueued references: " + enqueuedCount);
    }
    
    private static void demonstrateObjectReuse() {
        System.out.println("Object Reuse:");
        
        // StringBuilder reuse
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 100; i++) {
            sb.setLength(0); // Reuse instead of creating new
            sb.append("Item ").append(i);
        }
        
        // Object pool usage
        ObjectPool<ReusableObject> pool = new ObjectPool<>(ReusableObject::new);
        
        ReusableObject obj1 = pool.acquire();
        ReusableObject obj2 = pool.acquire();
        
        pool.release(obj1);
        pool.release(obj2);
        
        System.out.println("Object pool demonstration completed");
    }
    
    private static void demonstratePrimitiveVsObject() {
        System.out.println("Primitive vs Object:");
        
        // Memory usage with objects
        long startMem = getUsedMemory();
        List<Integer> objectList = new ArrayList<>();
        for (int i = 0; i < 100000; i++) {
            objectList.add(Integer.valueOf(i));
        }
        long objectMemory = getUsedMemory() - startMem;
        
        // Memory usage with primitives
        startMem = getUsedMemory();
        int[] primitiveArray = new int[100000];
        for (int i = 0; i < 100000; i++) {
            primitiveArray[i] = i;
        }
        long primitiveMemory = getUsedMemory() - startMem;
        
        System.out.println("Object list memory: " + objectMemory + " bytes");
        System.out.println("Primitive array memory: " + primitiveMemory + " bytes");
        System.out.println("Memory savings: " + (objectMemory - primitiveMemory) + " bytes");
    }
    
    private static void demonstrateStringOptimization() {
        System.out.println("String Optimization:");
        
        // String concatenation
        long startTime = System.currentTimeMillis();
        String result = "";
        for (int i = 0; i < 1000; i++) {
            result += "Item " + i; // Inefficient
        }
        long concatTime = System.currentTimeMillis() - startTime;
        
        startTime = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 1000; i++) {
            sb.append("Item ").append(i); // Efficient
        }
        String builderResult = sb.toString();
        long builderTime = System.currentTimeMillis() - startTime;
        
        System.out.println("Concatenation time: " + concatTime + "ms");
        System.out.println("StringBuilder time: " + builderTime + "ms");
        System.out.println("Performance improvement: " + (double) concatTime / builderTime + "x");
        
        // String interning
        String interned = "Frequently Used String".intern();
        System.out.println("Interned string: " + interned);
    }
    
    private static void demonstrateCollectionOptimization() {
        System.out.println("Collection Optimization:");
        
        // Initial capacity
        long startTime = System.currentTimeMillis();
        List<String> list1 = new ArrayList<>();
        for (int i = 0; i < 10000; i++) {
            list1.add("Item " + i);
        }
        long noCapacityTime = System.currentTimeMillis() - startTime;
        
        startTime = System.currentTimeMillis();
        List<String> list2 = new ArrayList<>(10000);
        for (int i = 0; i < 10000; i++) {
            list2.add("Item " + i);
        }
        long withCapacityTime = System.currentTimeMillis() - startTime;
        
        System.out.println("No initial capacity time: " + noCapacityTime + "ms");
        System.out.println("With initial capacity time: " + withCapacityTime + "ms");
        System.out.println("Performance improvement: " + (double) noCapacityTime / withCapacityTime + "x");
        
        // Collection types
        List<Integer> arrayList = new ArrayList<>();
        LinkedList<Integer> linkedList = new LinkedList<>();
        
        // Add elements
        for (int i = 0; i < 10000; i++) {
            arrayList.add(i);
            linkedList.add(i);
        }
        
        // Random access
        startTime = System.currentTimeMillis();
        for (int i = 0; i < 1000; i++) {
            arrayList.get(i);
        }
        long arrayListTime = System.currentTimeMillis() - startTime;
        
        startTime = System.currentTimeMillis();
        for (int i = 0; i < 1000; i++) {
            linkedList.get(i);
        }
        long linkedListTime = System.currentTimeMillis() - startTime;
        
        System.out.println("ArrayList random access: " + arrayListTime + "ms");
        System.out.println("LinkedList random access: " + linkedListTime + "ms");
    }
    
    private static void demonstrateWeakReferenceUsage() {
        System.out.println("Weak Reference Usage:");
        
        // Cache with weak references
        Map<String, WeakReference<LargeObject>> cache = new HashMap<>();
        
        // Add to cache
        cache.put("key1", new WeakReference<>(new LargeObject("Object 1")));
        cache.put("key2", new WeakReference<>(new LargeObject("Object 2")));
        
        // Retrieve from cache
        WeakReference<LargeObject> ref1 = cache.get("key1");
        WeakReference<LargeObject> ref2 = cache.get("key2");
        
        LargeObject obj1 = ref1 != null ? ref1.get() : null;
        LargeObject obj2 = ref2 != null ? ref2.get() : null;
        
        System.out.println("Retrieved from cache: " + obj1 + ", " + obj2);
        
        // Force GC
        System.gc();
        
        // Check if objects are still in cache
        ref1 = cache.get("key1");
        ref2 = cache.get("key2");
        
        obj1 = ref1 != null ? ref1.get() : null;
        obj2 = ref2 != null ? ref2.get() : null;
        
        System.out.println("After GC from cache: " + obj1 + ", " + obj2);
    }
    
    private static long getUsedMemory() {
        Runtime runtime = Runtime.getRuntime();
        return runtime.totalMemory() - runtime.freeMemory();
    }
}

// Supporting classes for memory analysis

class SmallObject {
    private final int id;
    private final byte[] data;
    
    public SmallObject(int id) {
        this.id = id;
        this.data = new byte[100]; // 100 bytes
    }
}

class LargeObject {
    private final String name;
    private final byte[] data;
    
    public LargeObject(String name) {
        this.name = name;
        this.data = new byte[10000]; // 10KB
    }
    
    @Override
    public String toString() {
        return name;
    }
}

class LeakyObject {
    private final String name;
    
    public LeakyObject(String name) {
        this.name = name;
    }
    
    @Override
    public String toString() {
        return name;
    }
}

class MemoryLeakDetector {
    static final List<LeakyObject> leakyObjects = new ArrayList<>();
    static final ThreadLocal<LeakyObject> threadLocal = new ThreadLocal<>();
}

class FinalizableObject {
    private final String name;
    private static int finalizedCount = 0;
    
    public FinalizableObject(String name) {
        this.name = name;
    }
    
    @Override
    protected void finalize() throws Throwable {
        finalizedCount++;
        System.out.println("Finalizing: " + name);
        super.finalize();
    }
}

class CircularReference {
    private CircularReference other;
    
    public CircularReference() {
        this.other = null;
    }
    
    public void setOther(CircularReference other) {
        this.other = other;
        if (other.other == null) {
            other.setOther(this);
        }
    }
    
    public void clear() {
        if (other != null) {
            other.other = null;
        }
        this.other = null;
    }
    
    @Override
    public String toString() {
        return "CircularReference{other=" + (other != null ? "set" : "null") + "}";
    }
}

class ProfilingObject {
    private final int id;
    private final byte[] data;
    
    public ProfilingObject(int id) {
        this.id = id;
        this.data = new byte[1024]; // 1KB per object
    }
    
    @Override
    public String toString() {
        return "ProfilingObject{id=" + id + "}";
    }
}

class ReusableObject {
    private String data;
    
    public void reset(String data) {
        this.data = data;
    }
    
    public void setData(String data) {
        this.data = data;
    }
    
    public String getData() {
        return data;
    }
}
