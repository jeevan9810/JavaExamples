/**
 * PerformanceComparison - Performance comparison of different approaches
 * 
 * This program demonstrates:
 * - Traditional loops vs streams
 * - Sequential vs parallel streams
 * - Object streams vs primitive streams
 * Different collection types
 * Lambda vs anonymous classes
 * Memory allocation patterns
 * Benchmarking different operations
 * JIT compilation effects
 */

import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.stream.*;

public class PerformanceComparison {
    
    private static final int WARMUP_ITERATIONS = 10000;
    private static final int LARGE_DATASET_SIZE = 1000000;
    
    public static void main(String[] args) {
        System.out.println("=== Performance Comparison ===\n");
        
        // Compare traditional loops vs streams
        compareLoopsVsStreams();
        
        // Compare sequential vs parallel streams
        compareSequentialVsParallel();
        
        // Compare object vs primitive streams
        compareObjectVsPrimitiveStreams();
        
        // Compare collection types
        compareCollectionTypes();
        
        // Compare lambda vs anonymous classes
        compareLambdaVsAnonymousClasses();
        
        // Benchmark different operations
        benchmarkOperations();
        
        // Memory allocation patterns
        demonstrateMemoryAllocation();
        
        System.out.println("Performance comparison completed!");
    }
    
    // Compare traditional loops vs streams
    private static void compareLoopsVsStreams() {
        System.out.println("--- Traditional Loops vs Streams ---");
        
        List<Integer> numbers = new ArrayList<>();
        for (int i = 0; i < WARMUP_ITERATIONS; i++) {
            numbers.add(i);
        }
        
        // Traditional for loop
        long startTime = System.nanoTime();
        long traditionalTime = 0;
        for (int i = 0; i < WARMUP_ITERATIONS; i++) {
            traditionalTime += measureTime(() -> {
                int sum = 0;
                for (int n : numbers) {
                    sum += n;
                }
                return sum;
            });
        }
        
        // Stream processing
        long streamTime = measureTime(() -> {
            return numbers.stream()
                .mapToInt(Integer::intValue)
                .sum();
        });
        
        System.out.println("Traditional loop time: " + traditionalTime + " ms");
        System.out.println("Stream processing time: " + streamTime + " ms");
        System.out.println("Speedup: " + 
                         (double) traditionalTime / streamTime) + "x");
        
        System.out.println();
    }
    
    // Compare sequential vs parallel streams
    private static void compareSequentialVsParallel() {
        System.out.println("--- Sequential vs Parallel Streams ---");
        
        List<Integer> numbers = new ArrayList<>();
        for (int i = 0; i < LARGE_DATASET_SIZE; i++) {
            numbers.add(i);
        }
        
        // Sequential stream
        long sequentialTime = measureTime(() -> 
            numbers.stream()
                .mapToInt(Integer::intValue)
                .sum());
        
        // Parallel stream
        long parallelTime = measureTime(() -> 
            numbers.parallelStream()
                .mapToInt(Integer::intValue)
                .sum());
        
        // Parallel stream with custom thread pool
        ExecutorService executor = Executors.newFixedThreadPool(4);
        long threadPoolTime = measureTime(() -> {
            List<Integer> results = numbers.parallelStream()
                .collect(Collectors.toList());
            return results.stream()
                .stream()
                .mapToInt(Integer::intValue)
                .sum();
        });
        
        System.out.println("Sequential stream time: " + sequentialTime + " ms");
        System.out.println("Parallel stream time: " + parallelTime + " ms");
        System.out.println("Thread pool time: " + threadPoolTime + " ms");
        System.out.println("Parallel pool speedup: " + 
                         (double) sequentialTime / threadPoolTime) + "x");
        
        System.out.println();
    }
    
    // Compare object vs primitive streams
    private static void compareObjectVsPrimitiveStreams() {
        System.out.println("--- Object vs Primitive Streams ---");
        
        List<Integer> numbers = new ArrayList<>();
        for (int i = 0; i < 100000; i++) {
            numbers.add(i);
        }
        
        // Object stream (with boxing)
        long objectStreamTime = measureTime(() -> 
            numbers.stream()
                .mapToInt(Integer::intValue)
                .sum());
        
        // Primitive stream
        long primitiveStreamTime = measureTime(() -> 
            numbers.stream()
                .mapToInt(Integer::intValue)
                .sum());
        
        System.out.println("Object stream time: " + objectStreamTime + " ms");
        System.out.println("Primitive stream time: " + primitiveStreamTime + " ms");
        System.out.println("Object stream speedup: " + 
                         (double) objectStreamTime / primitiveStreamTime + "x");
        
        System.out.println();
    }
    
    // Compare collection types
    private static void compareCollectionTypes() {
        System.out.println("--- Collection Types Performance ---");
        
        // Test data
        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();
        Set<Integer> hashSet = new HashSet<>();
        int iterations = 100000;
        
        // ArrayList
        long arrayListTime = measureTime(() -> {
            for (int i = 0; i < iterations; i++) {
                arrayList.add(i);
            }
            return arrayList.size();
        });
        
        // LinkedList
        long linkedListTime = measureTime(() -> {
            for (int i = 0; i < iterations; i++) {
                linkedList.add(i);
            }
            return linkedList.size();
        });
        
        // HashSet
        long hashSetTime = measureTime(() -> {
            for (int i = 0; i < iterations; i++) {
                hashSet.add(i);
            }
            return hashSet.size();
        });
        
        System.out.println("ArrayList time: " + arrayListTime + " ms");
        System.out.println("LinkedList time: " + linkedListTime + " ms");
        System.out.println("HashSet time: " + hashSetTime + " ms");
        
        System.out.println("LinkedList vs ArrayList: " + 
                         (double) linkedListTime / arrayListTime) + "x faster");
        System.out.println("HashSet vs ArrayList: " + 
                         (double) hashSetTime / arrayListTime + "x faster");
        
        System.out.println();
    }
    
    // Compare lambda vs anonymous classes
    private static void compareLambdaVsAnonymousClasses() {
        System.out.println("--- Lambda vs Anonymous Classes ---");
        
        // Simple operation
        Runnable lambdaRunnable = () -> {
            // Simple operation
        };
        
        Runnable anonymousRunnable = new Runnable() {
            @Override
            public void run() {
                // Simple operation
            }
        };
        
        // Performance comparison
        long lambdaTime = measureTime(lambdaRunnable);
        long anonymousTime = measureTime(anonymousRunnable);
        
        System.out.println("Lambda time: " + lambdaTime + " ms");
        System.out.println("Anonymous class time: " + anonymousTime + " ms");
        System.out.println("Lambda speedup: " + 
                         (double) anonymousTime / lambdaTime + "x");
        
        System.out.println();
    }
    
    // Benchmark different operations
    private static void benchmarkOperations() {
        System.out.println("--- Operation Benchmarking ---");
        
        // Test different operations
        List<Integer> numbers = new ArrayList<>();
        for (int i = 0; i < 100000; i++) {
            numbers.add(i);
        }
        
        // Map operations
        Map<String, Integer> map = new HashMap<>();
        for (int i = 0; i < 1000; i++) {
            map.put("key" + i, i * 100);
        }
        
        // Sorting operations
        long sortTime = measureTime(() -> {
            List<Integer> sorted = new ArrayList<>(numbers);
            Collections.sort(sorted);
            return sorted.size();
        });
        
        // Search operations
        List<String> searchList = new ArrayList<>();
        for (int i = 0; i < 1000; i++) {
            searchList.add("item" + i);
        }
        
        long searchTime = measureTime(() -> {
            return searchList.contains("item500");
        });
        
        // Filter operations
        long filterTime = measureTime(() -> 
            numbers.stream()
                .filter(n -> n % 100 == 0)
                .count());
        
        System.out.println("Filter time: " + filterTime + " ms");
        
        System.out.println();
    }
    
    // Memory allocation patterns
    private static void demonstrateMemoryAllocation() {
        System.out.println("--- Memory Allocation Patterns ---");
        
        int iterations = 100000;
        
        // Direct allocation
        long directTime = measureTime(() -> {
            for (int i = 0; i < iterations; i++) {
                String str = "String " + i;
                // Direct allocation each time
            }
            return iterations;
        });
        
        // String concatenation patterns
        long concatTime = measureTime(() -> {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < iterations; i++) {
                sb.append("Item ").append(i).append(" ");
            }
            return sb.toString().length();
        });
        
        // String array concatenation
        String[] array = new String[iterations];
        long arrayTime = measureTime(() -> {
            for (int i = 0; i < iterations; i++) {
                array[i] = "Item " + i;
            }
            return new String(array).toString();
        });
        
        System.out.println("Direct allocation: " + directTime + " ms");
        System.out.println("StringBuilder: " + concatTime + " ms");
        System.out.println("String array: " + arrayTime + " ms");
        System.out.println("StringBuilder speedup: " + 
                         (double) concatTime / directTime + "x");
        
        System.out.println();
    }
    
    // Helper method to measure execution time
    private static long measureTime(Runnable task) {
        long startTime = System.nanoTime();
        task.run();
        return System.nanoTime() - startTime;
    }
    
    // Helper method to create test data
    private static List<Integer> createTestData(int size) {
        List<Integer> data = new ArrayList<>();
        Random random = new Random();
        for (int i = 0; i < size; i++) {
            data.add(random.nextInt(1000));
        }
        return data;
    }
    
    // Helper method to format time
    private static String formatTime(long nanos) {
        return String.format("%.2f ms", nanos / 1_000_000.0);
    }
    
    // Helper method to format ratio
    private static String formatRatio(double numerator, double denominator) {
        return String.format("%.2f", numerator / denominator);
    }
    
    System.out.println();
    }
}
