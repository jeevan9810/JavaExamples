/**
 * StreamAPIExamples - Comprehensive Stream API demonstrations
 * 
 * This program demonstrates:
 * - Stream creation and operations
 * - Intermediate operations
 * - Terminal operations
 * - Parallel streams
 * - Custom collectors
 * - Primitive streams
 * - Stream performance considerations
 * - Real-world stream patterns
 */

import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.stream.*;

public class StreamAPIExamples {
    
    public static void main(String[] args) {
        System.out.println("=== Stream API Examples ===\n");
        
        // Demonstrate stream creation
        demonstrateStreamCreation();
        
        // Demonstrate intermediate operations
        demonstrateIntermediateOperations();
        
        // Demonstrate terminal operations
        demonstrateTerminalOperations();
        
        // Demonstrate collectors
        demonstrateCollectors();
        
        // Demonstrate parallel streams
        demonstrateParallelStreams();
        
        // Demonstrate primitive streams
        demonstratePrimitiveStreams();
        
        // Demonstrate custom collectors
        demonstrateCustomCollectors();
        
        // Demonstrate real-world patterns
        demonstrateRealWorldPatterns();
        
        System.out.println("Stream API examples completed!");
    }
    
    // Demonstrate stream creation
    private static void demonstrateStreamCreation() {
        System.out.println("--- Stream Creation ---");
        
        // From collection
        List<String> list = Arrays.asList("a", "b", "c");
        Stream<String> fromList = list.stream();
        System.out.println("From list: " + fromList.collect(Collectors.toList()));
        
        // From array
        String[] array = {"x", "y", "z"};
        Stream<String> fromArray = Arrays.stream(array);
        System.out.println("From array: " + fromArray.collect(Collectors.toList()));
        
        // From values
        Stream<Integer> fromValues = Stream.of(1, 2, 3, 4, 5);
        System.out.println("From values: " + fromValues.collect(Collectors.toList()));
        
        // Empty stream
        Stream<String> empty = Stream.empty();
        System.out.println("Empty stream count: " + empty.count());
        
        // Infinite stream
        Stream<Integer> infinite = Stream.generate(() -> (int) (Math.random() * 100));
        List<Integer> firstFive = infinite.limit(5).collect(Collectors.toList());
        System.out.println("First 5 from infinite: " + firstFive);
        
        // Iterate stream
        Stream<Integer> iterate = Stream.iterate(0, n -> n + 2).limit(5);
        System.out.println("Iterate: " + iterate.collect(Collectors.toList()));
        
        // Concatenate streams
        Stream<String> concatenated = Stream.concat(
            Stream.of("a", "b"),
            Stream.of("c", "d")
        );
        System.out.println("Concatenated: " + concatenated.collect(Collectors.toList()));
        
        // Builder pattern
        Stream<String> built = Stream.<String>builder()
            .add("first")
            .add("second")
            .add("third")
            .build();
        System.out.println("Built stream: " + built.collect(Collectors.toList()));
        
        System.out.println();
    }
    
    // Demonstrate intermediate operations
    private static void demonstrateIntermediateOperations() {
        System.out.println("--- Intermediate Operations ---");
        
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        
        // Filter
        List<Integer> even = numbers.stream()
            .filter(n -> n % 2 == 0)
            .collect(Collectors.toList());
        System.out.println("Even numbers: " + even);
        
        // Map
        List<Integer> squares = numbers.stream()
            .map(n -> n * n)
            .collect(Collectors.toList());
        System.out.println("Squares: " + squares);
        
        // FlatMap
        List<String> words = Arrays.asList("hello", "world", "java", "stream");
        List<String> letters = words.stream()
            .flatMap(word -> Arrays.stream(word.split("")))
            .distinct()
            .collect(Collectors.toList());
        System.out.println("Unique letters: " + letters);
        
        // Distinct
        List<Integer> distinct = Arrays.asList(1, 2, 2, 3, 3, 4).stream()
            .distinct()
            .collect(Collectors.toList());
        System.out.println("Distinct: " + distinct);
        
        // Sorted
        List<Integer> sorted = Arrays.asList(3, 1, 4, 2).stream()
            .sorted()
            .collect(Collectors.toList());
        System.out.println("Sorted: " + sorted);
        
        // Sorted with comparator
        List<String> sortedByLength = Arrays.asList("apple", "banana", "cherry").stream()
            .sorted(Comparator.comparingInt(String::length))
            .collect(Collectors.toList());
        System.out.println("Sorted by length: " + sortedByLength);
        
        // Peek
        List<Integer> peeked = numbers.stream()
            .peek(n -> System.out.println("Processing: " + n))
            .limit(3)
            .collect(Collectors.toList());
        System.out.println("Peeked: " + peeked);
        
        // Limit
        List<Integer> limited = numbers.stream()
            .limit(5)
            .collect(Collectors.toList());
        System.out.println("Limited to 5: " + limited);
        
        // Skip
        List<Integer> skipped = numbers.stream()
            .skip(5)
            .collect(Collectors.toList());
        System.out.println("Skipped first 5: " + skipped);
        
        System.out.println();
    }
    
    // Demonstrate terminal operations
    private static void demonstrateTerminalOperations() {
        System.out.println("--- Terminal Operations ---");
        
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        
        // ForEach
        System.out.println("ForEach:");
        numbers.stream().forEach(n -> System.out.println("  " + n));
        
        // Reduce
        Optional<Integer> sum = numbers.stream().reduce(Integer::sum);
        System.out.println("Sum: " + sum.orElse(0));
        
        int product = numbers.stream().reduce(1, (a, b) -> a * b);
        System.out.println("Product: " + product);
        
        // Collect
        List<Integer> collected = numbers.stream()
            .filter(n -> n % 2 == 0)
            .collect(Collectors.toList());
        System.out.println("Collected evens: " + collected);
        
        // Min/Max
        Optional<Integer> min = numbers.stream().min(Integer::compare);
        Optional<Integer> max = numbers.stream().max(Integer::compare);
        System.out.println("Min: " + min.orElse(-1));
        System.out.println("Max: " + max.orElse(-1));
        
        // Count
        long count = numbers.stream().filter(n -> n > 3).count();
        System.out.println("Count > 3: " + count);
        
        // Any/None/AllMatch
        boolean anyEven = numbers.stream().anyMatch(n -> n % 2 == 0);
        boolean allEven = numbers.stream().allMatch(n -> n % 2 == 0);
        boolean noneNegative = numbers.stream().noneMatch(n -> n < 0);
        
        System.out.println("Any even: " + anyEven);
        System.out.println("All even: " + allEven);
        System.out.println("None negative: " + noneNegative);
        
        // FindFirst/FindAny
        Optional<Integer> first = numbers.stream().findFirst();
        Optional<Integer> any = numbers.stream().findAny();
        System.out.println("First: " + first.orElse(-1));
        System.out.println("Any: " + any.orElse(-1));
        
        // ToArray
        Integer[] array = numbers.stream().toArray(Integer[]::new);
        System.out.println("To array: " + Arrays.toString(array));
        
        System.out.println();
    }
    
    // Demonstrate collectors
    private static void demonstrateCollectors() {
        System.out.println("--- Collectors ---");
        
        List<String> words = Arrays.asList("apple", "banana", "cherry", "date", "elderberry");
        
        // ToList
        List<String> list = words.stream().collect(Collectors.toList());
        System.out.println("To list: " + list);
        
        // ToSet
        Set<String> set = words.stream().collect(Collectors.toSet());
        System.out.println("To set: " + set);
        
        // ToMap
        Map<String, Integer> toMap = words.stream()
            .collect(Collectors.toMap(
                word -> word,
                String::length
            ));
        System.out.println("To map: " + toMap);
        
        // GroupingBy
        Map<Integer, List<String>> groupedByLength = words.stream()
            .collect(Collectors.groupingBy(String::length));
        System.out.println("Grouped by length: " + groupedByLength);
        
        // PartitioningBy
        Map<Boolean, List<String>> partitioned = words.stream()
            .collect(Collectors.partitioningBy(word -> word.length() > 5));
        System.out.println("Partitioned by length > 5: " + partitioned);
        
        // Joining
        String joined = words.stream().collect(Collectors.joining(", "));
        System.out.println("Joined: " + joined);
        
        // Summarizing
        IntSummaryStatistics stats = words.stream()
            .collect(Collectors.summarizingInt(String::length));
        System.out.println("Length statistics: " + stats);
        
        // Reducing
        Optional<String> longest = words.stream()
            .collect(Collectors.reducing((s1, s2) -> 
                s1.length() > s2.length() ? s1 : s2));
        System.out.println("Longest word: " + longest.orElse("None"));
        
        // Mapping collector
        Map<Integer, Long> countByLength = words.stream()
            .collect(Collectors.groupingBy(
                String::length,
                Collectors.counting()
            ));
        System.out.println("Count by length: " + countByLength);
        
        System.out.println();
    }
    
    // Demonstrate parallel streams
    private static void demonstrateParallelStreams() {
        System.out.println("--- Parallel Streams ---");
        
        List<Integer> numbers = IntStream.range(1, 1000001).boxed().collect(Collectors.toList());
        
        // Sequential processing
        long startTime = System.currentTimeMillis();
        long sequentialSum = numbers.stream()
            .mapToLong(n -> n * n)
            .sum();
        long sequentialTime = System.currentTimeMillis() - startTime;
        
        // Parallel processing
        startTime = System.currentTimeMillis();
        long parallelSum = numbers.parallelStream()
            .mapToLong(n -> n * n)
            .sum();
        long parallelTime = System.currentTimeMillis() - startTime;
        
        System.out.println("Sequential sum: " + sequentialSum + " (time: " + sequentialTime + "ms)");
        System.out.println("Parallel sum: " + parallelSum + " (time: " + parallelTime + "ms)");
        System.out.println("Speedup: " + (double) sequentialTime / parallelTime + "x");
        
        // Parallel stream with custom thread pool
        ForkJoinPool customPool = new ForkJoinPool(4);
        try {
            long customParallelSum = customPool.submit(() ->
                numbers.parallelStream()
                    .mapToLong(n -> n * n)
                    .sum()
            ).get();
            System.out.println("Custom parallel sum: " + customParallelSum);
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        } finally {
            customPool.shutdown();
        }
        
        // Parallel stream ordering
        List<String> ordered = Arrays.asList("c", "a", "b", "d").parallelStream()
            .sorted()
            .collect(Collectors.toList());
        System.out.println("Parallel sorted: " + ordered);
        
        System.out.println();
    }
    
    // Demonstrate primitive streams
    private static void demonstratePrimitiveStreams() {
        System.out.println("--- Primitive Streams ---");
        
        // IntStream
        IntStream intStream = IntStream.range(1, 10);
        int[] intArray = intStream.filter(n -> n % 2 == 0).toArray();
        System.out.println("Even numbers: " + Arrays.toString(intArray));
        
        // LongStream
        LongStream longStream = LongStream.rangeClosed(1L, 5L);
        long sum = longStream.sum();
        System.out.println("Sum 1-5: " + sum);
        
        // DoubleStream
        DoubleStream doubleStream = DoubleStream.generate(() -> Math.random() * 100).limit(5);
        double[] doubleArray = doubleStream.toArray();
        System.out.println("Random doubles: " + Arrays.toString(doubleArray));
        
        // Boxed streams
        Stream<Integer> boxed = IntStream.range(1, 6).boxed();
        List<Integer> list = boxed.collect(Collectors.toList());
        System.out.println("Boxed to list: " + list);
        
        // Primitive operations
        IntSummaryStatistics intStats = IntStream.range(1, 101).summaryStatistics();
        System.out.println("Int statistics 1-100: " + intStats);
        
        // Map to obj stream
        Stream<Integer> mapped = IntStream.range(1, 6).mapToObj(Integer::valueOf);
        List<Integer> mappedList = mapped.collect(Collectors.toList());
        System.out.println("Mapped to objects: " + mappedList);
        
        // FlatMap to primitive
        int[][] matrix = {{1, 2}, {3, 4}, {5, 6}};
        IntStream flattened = Arrays.stream(matrix)
            .flatMapToInt(Arrays::stream);
        System.out.println("Flattened matrix sum: " + flattened.sum());
        
        System.out.println();
    }
    
    // Demonstrate custom collectors
    private static void demonstrateCustomCollectors() {
        System.out.println("--- Custom Collectors ---");
        
        List<String> words = Arrays.asList("apple", "banana", "cherry", "date");
        
        // Custom joining collector
        Collector<String, ?, String> customJoining = Collector.of(
            StringBuilder::new,
            (sb, s) -> {
                if (sb.length() > 0) sb.append(", ");
                sb.append(s);
            },
            StringBuilder::append,
            StringBuilder::toString
        );
        
        String customJoined = words.stream().collect(customJoining);
        System.out.println("Custom joined: " + customJoined);
        
        // Custom grouping collector
        Collector<String, ?, Map<Integer, List<String>>> customGrouping = 
            Collector.of(
                HashMap::new,
                (map, s) -> {
                    int length = s.length();
                    map.computeIfAbsent(length, k -> new ArrayList<>()).add(s);
                },
                (map1, map2) -> {
                    map2.forEach((k, v) -> 
                        map1.merge(k, v, (v1, v2) -> {
                            ArrayList<String> list = new ArrayList<>(v1);
                            list.addAll(v2);
                            return list;
                        })
                    );
                }
            );
        
        Map<Integer, List<String>> customGrouped = words.stream().collect(customGrouping);
        System.out.println("Custom grouped: " + customGrouped);
        
        // Custom reducing collector
        Collector<String, ?, Optional<String>> customReducing = 
            Collector.of(
                () -> Optional.empty(),
                (opt, s) -> opt = opt.map(o -> 
                    o.length() > s.length() ? o : s).or(() -> s),
                (opt1, opt2) -> opt1.flatMap(o1 -> 
                    opt2.map(o2 -> o1.length() > o2.length() ? o1 : o2))
            );
        
        Optional<String> longest = words.stream().collect(customReducing);
        System.out.println("Custom reduced longest: " + longest.orElse("None"));
        
        System.out.println();
    }
    
    // Demonstrate real-world patterns
    private static void demonstrateRealWorldPatterns() {
        System.out.println("--- Real-World Patterns ---");
        
        // Data processing pipeline
        List<Transaction> transactions = Arrays.asList(
            new Transaction("Groceries", 50.0, "FOOD"),
            new Transaction("Gas", 40.0, "TRANSPORT"),
            new Transaction("Restaurant", 80.0, "FOOD"),
            new Transaction("Movies", 30.0, "ENTERTAINMENT"),
            new Transaction("Utilities", 100.0, "UTILITIES")
        );
        
        // Group by category and sum amounts
        Map<String, Double> spendingByCategory = transactions.stream()
            .collect(Collectors.groupingBy(
                Transaction::getCategory,
                Collectors.summingDouble(Transaction::getAmount)
            ));
        System.out.println("Spending by category: " + spendingByCategory);
        
        // Filter expensive transactions
        List<Transaction> expensive = transactions.stream()
            .filter(t -> t.getAmount() > 50.0)
            .collect(Collectors.toList());
        System.out.println("Expensive transactions: " + expensive);
        
        // Sort by amount descending
        List<Transaction> sortedByAmount = transactions.stream()
            .sorted(Comparator.comparingDouble(Transaction::getAmount).reversed())
            .collect(Collectors.toList());
        System.out.println("Sorted by amount: " + sortedByAmount);
        
        // Word frequency count
        String text = "hello world hello java world stream api hello";
        Map<String, Long> wordFrequency = Arrays.stream(text.toLowerCase().split("\\s+"))
            .collect(Collectors.groupingBy(
                word -> word,
                Collectors.counting()
            ));
        System.out.println("Word frequency: " + wordFrequency);
        
        // Data transformation
        List<Product> products = Arrays.asList(
            new Product("Laptop", 999.99, "Electronics"),
            new Product("Phone", 699.99, "Electronics"),
            new Product("Book", 29.99, "Books"),
            new Product("Tablet", 399.99, "Electronics")
        );
        
        // Calculate total by category
        Map<String, Double> totalByCategory = products.stream()
            .collect(Collectors.groupingBy(
                Product::getCategory,
                Collectors.summingDouble(Product::getPrice)
            ));
        
        // Apply discount
        List<Product> discounted = products.stream()
            .map(p -> new Product(p.getName(), p.getPrice() * 0.9, p.getCategory()))
            .collect(Collectors.toList());
        
        System.out.println("Total by category: " + totalByCategory);
        System.out.println("Discounted products: " + discounted);
        
        // Find most expensive product
        Optional<Product> mostExpensive = products.stream()
            .max(Comparator.comparingDouble(Product::getPrice));
        mostExpensive.ifPresent(p -> 
            System.out.println("Most expensive: " + p.getName() + " ($" + p.getPrice() + ")"));
        
        System.out.println();
    }
}

// Supporting classes for demonstrations

class Transaction {
    private final String description;
    private final double amount;
    private final String category;
    
    public Transaction(String description, double amount, String category) {
        this.description = description;
        this.amount = amount;
        this.category = category;
    }
    
    public String getDescription() { return description; }
    public double getAmount() { return amount; }
    public String getCategory() { return category; }
    
    @Override
    public String toString() {
        return String.format("Transaction{description='%s', amount=%.2f, category='%s'}", 
                           description, amount, category);
    }
}

class Product {
    private final String name;
    private final double price;
    private final String category;
    
    public Product(String name, double price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }
    
    public String getName() { return name; }
    public double getPrice() { return price; }
    public String getCategory() { return category; }
    
    @Override
    public String toString() {
        return String.format("Product{name='%s', price=%.2f, category='%s'}", 
                           name, price, category);
    }
}
