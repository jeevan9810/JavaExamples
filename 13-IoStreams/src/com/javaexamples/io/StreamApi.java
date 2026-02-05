/**
 * StreamApi - Comprehensive demonstration of Java Stream API
 * 
 * This program demonstrates:
 * - Creating streams from collections
 * - Intermediate operations (filter, map, sorted, distinct, etc.)
 * - Terminal operations (collect, reduce, forEach, etc.)
 * - Primitive streams (IntStream, LongStream, DoubleStream)
 * - Parallel streams
 * - Custom collectors
 * - Stream grouping and partitioning
 * - Stream performance considerations
 */

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class StreamApi {
    
    public static void main(String[] args) {
        System.out.println("=== Java Stream API ===\n");
        
        // Demonstrate stream creation
        demonstrateStreamCreation();
        
        // Demonstrate intermediate operations
        demonstrateIntermediateOperations();
        
        // Demonstrate terminal operations
        demonstrateTerminalOperations();
        
        // Demonstrate primitive streams
        demonstratePrimitiveStreams();
        
        // Demonstrate parallel streams
        demonstrateParallelStreams();
        
        // Demonstrate custom collectors
        demonstrateCustomCollectors();
        
        // Demonstrate grouping and partitioning
        demonstrateGroupingAndPartitioning();
        
        // Demonstrate stream performance
        demonstrateStreamPerformance();
        
        System.out.println("Stream API demonstration completed!");
    }
    
    // Demonstrate stream creation
    private static void demonstrateStreamCreation() {
        System.out.println("--- Stream Creation ---");
        
        // From collections
        List<String> list = Arrays.asList("A", "B", "C", "D", "E");
        Stream<String> listStream = list.stream();
        System.out.println("Stream from list: " + listStream.collect(Collectors.toList()));
        
        // From arrays
        String[] array = {"X", "Y", "Z"};
        Stream<String> arrayStream = Arrays.stream(array);
        System.out.println("Stream from array: " + arrayStream.collect(Collectors.toList()));
        
        // From values
        IntStream intStream = IntStream.of(1, 2, 3, 4, 5);
        System.out.println("IntStream from values: " + intStream.boxed().collect(Collectors.toList()));
        
        // Generate streams
        Stream<Integer> generatedStream = Stream.generate(() -> (int) (Math.random() * 100))
                                                   .limit(5);
        System.out.println("Generated stream: " + generatedStream.collect(Collectors.toList()));
        
        // Iterate streams
        Stream<Integer> iteratedStream = Stream.iterate(0, n -> n + 2)
                                                .limit(5);
        System.out.println("Iterated stream: " + iteratedStream.collect(Collectors.toList()));
        
        // Empty streams
        Stream<String> emptyStream = Stream.empty();
        System.out.println("Empty stream: " + emptyStream.count());
        
        // Concatenate streams
        Stream<String> concatenated = Stream.concat(listStream, arrayStream);
        System.out.println("Concatenated stream: " + concatenated.collect(Collectors.toList()));
        
        System.out.println();
    }
    
    // Demonstrate intermediate operations
    private static void demonstrateIntermediateOperations() {
        System.out.println("--- Intermediate Operations ---");
        
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        List<String> words = Arrays.asList("apple", "banana", "cherry", "date", "elderberry");
        
        // Filter
        List<Integer> evenNumbers = numbers.stream()
            .filter(n -> n % 2 == 0)
            .collect(Collectors.toList());
        System.out.println("Even numbers: " + evenNumbers);
        
        // Map
        List<Integer> squares = numbers.stream()
            .map(n -> n * n)
            .collect(Collectors.toList());
        System.out.println("Squares: " + squares);
        
        // FlatMap
        List<String> characters = words.stream()
            .flatMap(word -> Arrays.stream(word.split("")))
            .distinct()
            .sorted()
            .collect(Collectors.toList());
        System.out.println("Unique characters: " + characters);
        
        // Distinct
        List<Integer> distinctNumbers = numbers.stream()
            .distinct()
            .collect(Collectors.toList());
        System.out.println("Distinct numbers: " + distinctNumbers);
        
        // Sorted
        List<Integer> sortedNumbers = numbers.stream()
            .sorted()
            .collect(Collectors.toList());
        System.out.println("Sorted numbers: " + sortedNumbers);
        
        // Limit and skip
        List<Integer> firstThree = numbers.stream()
            .limit(3)
            .collect(Collectors.toList());
        List<Integer> lastFive = numbers.stream()
            .skip(5)
            .collect(Collectors.toList());
        System.out.println("First three: " + firstThree);
        System.out.println("Last five: " + lastFive);
        
        // Peek
        List<Integer> processed = numbers.stream()
            .peek(n -> System.out.println("Processing: " + n))
            .collect(Collectors.toList());
        System.out.println("Peek result: " + processed);
        
        System.out.println();
    }
    
    // Demonstrate terminal operations
    private static void demonstrateTerminalOperations() {
        System.out.println("--- Terminal Operations ---");
        
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        List<String> words = Arrays.asList("hello", "world", "java", "streams");
        
        // Collect
        List<Integer> collected = numbers.stream()
            .filter(n -> n % 2 == 0)
            .collect(Collectors.toList());
        System.out.println("Collected even numbers: " + collected);
        
        // Reduce
        Optional<Integer> sum = numbers.stream()
            .reduce(Integer::sum);
        System.out.println("Sum: " + sum.orElse(0));
        
        int product = numbers.stream()
            .reduce(1, (a, b) -> a * b);
        System.out.println("Product: " + product);
        
        // ForEach
        System.out.println("ForEach output:");
        words.stream()
            .forEach(word -> System.out.println("  " + word.toUpperCase()));
        
        // Count
        long count = words.stream()
            .filter(word -> word.length() > 4)
            .count();
        System.out.println("Words longer than 4 chars: " + count);
        
        // Min and Max
        Optional<Integer> min = numbers.stream()
            .min(Integer::compareTo);
        Optional<Integer> max = numbers.stream()
            .max(Integer::compareTo);
        System.out.println("Min: " + min.orElse(-1));
        System.out.println("Max: " + max.orElse(-1));
        
        // FindFirst and FindAny
        Optional<String> first = words.stream()
            .filter(word -> word.startsWith("j"))
            .findFirst();
        Optional<String> any = words.stream()
            .filter(word -> word.length() == 5)
            .findAny();
        System.out.println("First starting with 'j': " + first.orElse("Not found"));
        System.out.println("Any with length 5: " + any.orElse("Not found"));
        
        // Match
        boolean allMatch = numbers.stream()
            .allMatch(n -> n > 0);
        boolean anyMatch = numbers.stream()
            .anyMatch(n -> n > 8);
        boolean noneMatch = numbers.stream()
            .noneMatch(n -> n > 10);
        
        System.out.println("All positive: " + allMatch);
        System.out.println("Any > 8: " + anyMatch);
        System.out.println("None > 10: " + noneMatch);
        
        System.out.println();
    }
    
    // Demonstrate primitive streams
    private static void demonstratePrimitiveStreams() {
        System.out.println("--- Primitive Streams ---");
        
        // IntStream
        IntStream intStream = IntStream.range(1, 6);
        int[] intArray = intStream.toArray();
        System.out.println("IntStream array: " + Arrays.toString(intArray));
        
        int sum = intStream.sum();
        OptionalDouble average = intStream.average();
        System.out.println("Sum: " + sum);
        System.out.println("Average: " + average.orElse(0.0));
        
        // LongStream
        LongStream longStream = LongStream.rangeClosed(1L, 5L);
        long[] longArray = longStream.toArray();
        System.out.println("LongStream array: " + Arrays.toString(longArray));
        
        // DoubleStream
        DoubleStream doubleStream = DoubleStream.generate(() -> Math.random() * 100)
                                              .limit(5);
        double[] doubleArray = doubleStream.toArray();
        System.out.println("DoubleStream array: " + Arrays.toString(doubleArray));
        
        // Primitive stream operations
        IntStream squares = IntStream.range(1, 6)
            .map(n -> n * n);
        System.out.println("Squares: " + squares.boxed().collect(Collectors.toList()));
        
        // Boxed and unboxed
        List<Integer> boxed = IntStream.range(1, 4).boxed().collect(Collectors.toList());
        IntStream unboxed = boxed.stream().mapToInt(Integer::intValue);
        System.out.println("Boxed: " + boxed);
        System.out.println("Unboxed sum: " + unboxed.sum());
        
        System.out.println();
    }
    
    // Demonstrate parallel streams
    private static void demonstrateParallelStreams() {
        System.out.println("--- Parallel Streams ---");
        
        List<Integer> numbers = new ArrayList<>();
        for (int i = 1; i <= 1000000; i++) {
            numbers.add(i);
        }
        
        // Sequential stream
        long startTime = System.currentTimeMillis();
        long sequentialSum = numbers.stream()
            .mapToLong(Integer::longValue)
            .sum();
        long sequentialTime = System.currentTimeMillis() - startTime;
        
        // Parallel stream
        startTime = System.currentTimeMillis();
        long parallelSum = numbers.parallelStream()
            .mapToLong(Integer::longValue)
            .sum();
        long parallelTime = System.currentTimeMillis() - startTime;
        
        System.out.println("Sequential sum: " + sequentialSum + " (time: " + sequentialTime + "ms)");
        System.out.println("Parallel sum: " + parallelSum + " (time: " + parallelTime + "ms)");
        System.out.println("Speedup: " + (double) sequentialTime / parallelTime + "x");
        
        // Parallel operations
        List<Integer> parallelFiltered = numbers.parallelStream()
            .filter(n -> n % 2 == 0)
            .collect(Collectors.toList());
        
        System.out.println("Parallel filtered count: " + parallelFiltered.size());
        
        // Parallel forEach with synchronized list
        List<Integer> parallelCollected = Collections.synchronizedList(new ArrayList<>());
        numbers.parallelStream()
            .forEach(n -> {
                if (n % 3 == 0) {
                    parallelCollected.add(n);
                }
            });
        
        System.out.println("Parallel collected (multiples of 3): " + parallelCollected);
        
        System.out.println();
    }
    
    // Demonstrate custom collectors
    private static void demonstrateCustomCollectors() {
        System.out.println("--- Custom Collectors ---");
        
        List<String> words = Arrays.asList("hello", "world", "java", "streams", "programming");
        
        // Custom collector for string concatenation
        String concatenated = words.stream()
            .collect(CustomCollectors.joining(", "));
        System.out.println("Concatenated: " + concatenated);
        
        // Custom collector for statistics
        IntSummaryStatistics stats = words.stream()
            .collect(CustomCollectors.intStatistics(String::length));
        
        System.out.println("Word length statistics:");
        System.out.println("  Count: " + stats.getCount());
        System.out.println("  Sum: " + stats.getSum());
        System.out.println("  Average: " + stats.getAverage());
        System.out.println("  Min: " + stats.getMin());
        System.out.println("  Max: " + stats.getMax());
        
        // Custom collector for grouping
        Map<Integer, List<String>> byLength = words.stream()
            .collect(CustomCollectors.groupingBy(String::length));
        
        System.out.println("Words grouped by length:");
        byLength.forEach((length, wordList) -> 
            System.out.println("  Length " + length + ": " + wordList));
        
        // Custom collector for partitioning
        Map<Boolean, List<String>> partitioned = words.stream()
            .collect(CustomCollectors.partitioningBy(s -> s.length() > 4));
        
        System.out.println("Words partitioned by length > 4:");
        System.out.println("  True: " + partitioned.get(true));
        System.out.println("  False: " + partitioned.get(false));
        
        System.out.println();
    }
    
    // Demonstrate grouping and partitioning
    private static void demonstrateGroupingAndPartitioning() {
        System.out.println("--- Grouping and Partitioning ---");
        
        List<Person> people = Arrays.asList(
            new Person("Alice", 25, "Engineering"),
            new Person("Bob", 30, "Sales"),
            new Person("Charlie", 35, "Engineering"),
            new Person("Diana", 28, "Marketing"),
            new Person("Eve", 22, "Engineering"),
            new Person("Frank", 32, "Sales")
        );
        
        // Grouping by department
        Map<String, List<Person>> byDepartment = people.stream()
            .collect(Collectors.groupingBy(Person::getDepartment));
        
        System.out.println("People grouped by department:");
        byDepartment.forEach((dept, deptPeople) -> {
            System.out.println("  " + dept + ":");
            deptPeople.forEach(person -> 
                System.out.println("    " + person.getName() + " (" + person.getAge() + ")"));
        });
        
        // Grouping with multiple levels
        Map<String, Map<String, List<Person>>> byDeptThenAge = people.stream()
            .collect(Collectors.groupingBy(
                Person::getDepartment,
                Collectors.groupingBy(person -> person.getAge() < 30 ? "Young" : "Senior")
            ));
        
        System.out.println("\nPeople grouped by department then age:");
        byDeptThenAge.forEach((dept, ageMap) -> {
            System.out.println("  " + dept + ":");
            ageMap.forEach((age, agePeople) -> {
                System.out.println("    " + age + ": " + agePeople);
            });
        });
        
        // Partitioning by age
        Map<Boolean, List<Person>> partitionedByAge = people.stream()
            .collect(Collectors.partitioningBy(person -> person.getAge() >= 30));
        
        System.out.println("\nPeople partitioned by age (>=30):");
        System.out.println("  True (30+): " + partitionedByAge.get(true));
        System.out.println("  False (<30): " + partitionedByAge.get(false));
        
        // Counting by department
        Map<String, Long> countByDept = people.stream()
            .collect(Collectors.groupingBy(Person::getDepartment, Collectors.counting()));
        
        System.out.println("\nCount by department:");
        countByDept.forEach((dept, count) -> {
            System.out.println("  " + dept + ": " + count);
        });
        
        // Summing ages by department
        Map<String, Integer> totalAgeByDept = people.stream()
            .collect(Collectors.groupingBy(
                Person::getDepartment,
                Collectors.summingInt(Person::getAge)
            ));
        
        System.out.println("\nTotal age by department:");
        totalAgeByDept.forEach((dept, totalAge) -> {
            System.out.println("  " + dept + ": " + totalAge);
        });
        
        System.out.println();
    }
    
    // Demonstrate stream performance
    private static void demonstrateStreamPerformance() {
        System.out.println("--- Stream Performance ---");
        
        List<Integer> numbers = new ArrayList<>();
        for (int i = 1; i <= 100000; i++) {
            numbers.add(i);
        }
        
        // Traditional for loop
        long startTime = System.nanoTime();
        int sum1 = 0;
        for (int num : numbers) {
            sum1 += num;
        }
        long forLoopTime = System.nanoTime() - startTime;
        
        // Stream forEach
        startTime = System.nanoTime();
        int[] sum2 = {0};
        numbers.stream().forEach(num -> sum2[0] += num);
        long forEachTime = System.nanoTime() - startTime;
        
        // Stream reduce
        startTime = System.nanoTime();
        int sum3 = numbers.stream()
            .reduce(0, Integer::sum);
        long reduceTime = System.nanoTime() - startTime;
        
        // Parallel stream
        startTime = System.nanoTime();
        int sum4 = numbers.parallelStream()
            .reduce(0, Integer::sum);
        long parallelTime = System.nanoTime() - startTime;
        
        System.out.println("Performance comparison (100,000 elements):");
        System.out.printf("For loop: %d ns%n", forLoopTime);
        System.out.printf("Stream forEach: %d ns%n", forEachTime);
        System.out.printf("Stream reduce: %d ns%n", reduceTime);
        System.out.printf("Parallel reduce: %d ns%n", parallelTime);
        
        System.out.println("\nRelative performance:");
        System.out.printf("forEach vs for loop: %.2fx slower%n", 
                         (double) forEachTime / forLoopTime);
        System.out.printf("reduce vs for loop: %.2fx slower%n", 
                         (double) reduceTime / forLoopTime);
        System.out.printf("parallel vs sequential: %.2fx faster%n", 
                         (double) reduceTime / parallelTime);
        
        System.out.println();
    }
}

// Person class for examples
class Person {
    private String name;
    private int age;
    private String department;
    
    public Person(String name, int age, String department) {
        this.name = name;
        this.age = age;
        this.department = department;
    }
    
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getDepartment() { return department; }
    
    @Override
    public String toString() {
        return String.format("%s (%d, %s)", name, age, department);
    }
}

// Custom collectors
class CustomCollectors {
    
    // Joining collector
    public static Collector<String, ?, String> joining(String delimiter) {
        return Collector.of(
            StringBuilder::new,
            (sb, str) -> {
                if (sb.length() > 0) {
                    sb.append(delimiter);
                }
                sb.append(str);
            },
            StringBuilder::append,
            StringBuilder::toString
        );
    }
    
    // Integer statistics collector
    public static <T> Collector<T, ?, IntSummaryStatistics> intStatistics(ToIntFunction<T> mapper) {
        return Collector.of(
            IntSummaryStatistics::new,
            (stats, value) -> stats.accept(mapper.applyAsInt(value)),
            (stats1, stats2) -> {
                stats1.combine(stats2);
            },
            stats -> stats
        );
    }
    
    // Grouping by collector
    public static <T, K> Collector<T, ?, Map<K, List<T>>> groupingBy(Function<T, K> classifier) {
        return Collectors.groupingBy(classifier);
    }
    
    // Partitioning by collector
    public static <T> Collector<T, ?, Map<Boolean, List<T>>> partitioningBy(Predicate<T> predicate) {
        return Collectors.partitioningBy(predicate);
    }
}
