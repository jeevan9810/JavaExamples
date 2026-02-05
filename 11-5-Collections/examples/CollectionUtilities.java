package com.javaexamples.collections.examples;

import java.util.*;
import java.util.function.*;
import java.util.stream.Collectors;

/**
 * CollectionUtilities - Comprehensive collection utility examples
 * 
 * This class demonstrates:
 * - Collection algorithms and operations
 * - Custom comparators and sorting
 * - Filtering and searching
 * - Collection transformations
 * - Performance optimization techniques
 * - Thread-safe collections
 * - Custom collection implementations
 */

public class CollectionUtilities {
    
    public static void main(String[] args) {
        System.out.println("=== Collection Utilities Demo ===");
        
        demonstrateSorting();
        demonstrateFiltering();
        demonstrateSearching();
        demonstrateTransformations();
        demonstrateAggregations();
        demonstrateThreadSafeCollections();
        demonstrateCustomComparators();
        demonstratePerformanceOptimizations();
        
        System.out.println("=== Collection Utilities Demo Completed ===");
    }
    
    /**
     * Demonstrates various sorting techniques
     */
    public static void demonstrateSorting() {
        System.out.println("\n--- Sorting Techniques ---");
        
        // Basic sorting
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David", "Eve");
        List<String> sortedNames = new ArrayList<>(names);
        Collections.sort(sortedNames);
        System.out.println("Alphabetical sort: " + sortedNames);
        
        // Reverse sorting
        List<String> reverseNames = new ArrayList<>(names);
        reverseNames.sort(Collections.reverseOrder());
        System.out.println("Reverse sort: " + reverseNames);
        
        // Custom sorting with Comparator
        List<Person> people = Arrays.asList(
            new Person("Alice", 25),
            new Person("Bob", 30),
            new Person("Charlie", 20),
            new Person("David", 35)
        );
        
        // Sort by age
        List<Person> sortedByAge = new ArrayList<>(people);
        sortedByAge.sort(Comparator.comparing(Person::getAge));
        System.out.println("Sorted by age: " + sortedByAge);
        
        // Sort by name then age
        List<Person> sortedByNameAge = new ArrayList<>(people);
        sortedByNameAge.sort(Comparator.comparing(Person::getName)
                                         .thenComparing(Person::getAge));
        System.out.println("Sorted by name then age: " + sortedByNameAge);
        
        // Sort with custom comparator
        List<Person> sortedByAgeDesc = new ArrayList<>(people);
        sortedByAgeDesc.sort((p1, p2) -> Integer.compare(p2.getAge(), p1.getAge()));
        System.out.println("Sorted by age (descending): " + sortedByAgeDesc);
        
        // Sort with lambda and multiple criteria
        List<Person> complexSort = new ArrayList<>(people);
        complexSort.sort(Comparator
            .comparing(Person::getName)
            .reversed()
            .thenComparingInt(Person::getAge));
        System.out.println("Complex sort (name desc, age asc): " + complexSort);
    }
    
    /**
     * Demonstrates filtering operations
     */
    public static void demonstrateFiltering() {
        System.out.println("\n--- Filtering Operations ---");
        
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        
        // Filter even numbers
        List<Integer> evenNumbers = numbers.stream()
            .filter(n -> n % 2 == 0)
            .collect(Collectors.toList());
        System.out.println("Even numbers: " + evenNumbers);
        
        // Filter with multiple conditions
        List<Integer> filteredNumbers = numbers.stream()
            .filter(n -> n > 3 && n < 8)
            .collect(Collectors.toList());
        System.out.println("Numbers between 3 and 8: " + filteredNumbers);
        
        // Filter strings
        List<String> words = Arrays.asList("apple", "banana", "cherry", "date", "elderberry");
        
        // Filter by length
        List<String> longWords = words.stream()
            .filter(word -> word.length() > 5)
            .collect(Collectors.toList());
        System.out.println("Words longer than 5 chars: " + longWords);
        
        // Filter by pattern
        List<String> wordsWithA = words.stream()
            .filter(word -> word.contains("a"))
            .collect(Collectors.toList());
        System.out.println("Words containing 'a': " + wordsWithA);
        
        // Custom filter with predicate
        Predicate<String> startsWithA = word -> word.startsWith("a");
        Predicate<String> longerThan4 = word -> word.length() > 4;
        
        List<String> complexFilter = words.stream()
            .filter(startsWithA.and(longerThan4))
            .collect(Collectors.toList());
        System.out.println("Words starting with 'a' and longer than 4: " + complexFilter);
        
        // Filter null values
        List<String> listWithNulls = Arrays.asList("one", null, "two", null, "three");
        List<String> withoutNulls = listWithNulls.stream()
            .filter(Objects::nonNull)
            .collect(Collectors.toList());
        System.out.println("Without nulls: " + withoutNulls);
    }
    
    /**
     * Demonstrates searching operations
     */
    public static void demonstrateSearching() {
        System.out.println("\n--- Searching Operations ---");
        
        List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 50, 60, 70, 80, 90, 100);
        
        // Binary search (requires sorted list)
        List<Integer> sortedNumbers = new ArrayList<>(numbers);
        int index = Collections.binarySearch(sortedNumbers, 50);
        System.out.println("Binary search for 50: index " + index);
        
        // Find first occurrence
        List<String> words = Arrays.asList("apple", "banana", "cherry", "apple", "date");
        int firstApple = words.indexOf("apple");
        System.out.println("First 'apple' at index: " + firstApple);
        
        // Find last occurrence
        int lastApple = words.lastIndexOf("apple");
        System.out.println("Last 'apple' at index: " + lastApple);
        
        // Find with streams
        Optional<String> foundWord = words.stream()
            .filter(word -> word.startsWith("b"))
            .findFirst();
        System.out.println("First word starting with 'b': " + foundWord.orElse("Not found"));
        
        // Find any matching element
        Optional<String> anyWord = words.stream()
            .filter(word -> word.length() > 5)
            .findAny();
        System.out.println("Any word longer than 5 chars: " + anyWord.orElse("Not found"));
        
        // Check if all elements match condition
        boolean allLongerThan3 = words.stream()
            .allMatch(word -> word.length() > 3);
        System.out.println("All words longer than 3 chars: " + allLongerThan3);
        
        // Check if any element matches condition
        boolean anyStartsWithA = words.stream()
            .anyMatch(word -> word.startsWith("a"));
        System.out.println("Any word starts with 'a': " + anyStartsWithA);
        
        // Check if no elements match condition
        boolean noneStartsWithZ = words.stream()
            .noneMatch(word -> word.startsWith("z"));
        System.out.println("No word starts with 'z': " + noneStartsWithZ);
        
        // Search in maps
        Map<String, Integer> map = new HashMap<>();
        map.put("Alice", 25);
        map.put("Bob", 30);
        map.put("Charlie", 35);
        
        // Find key by value
        Optional<String> keyByValue = map.entrySet().stream()
            .filter(entry -> entry.getValue() == 30)
            .map(Map.Entry::getKey)
            .findFirst();
        System.out.println("Key for value 30: " + keyByValue.orElse("Not found"));
    }
    
    /**
     * Demonstrates collection transformations
     */
    public static void demonstrateTransformations() {
        System.out.println("\n--- Collection Transformations ---");
        
        // Map transformation
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        List<Integer> squared = numbers.stream()
            .map(n -> n * n)
            .collect(Collectors.toList());
        System.out.println("Squared numbers: " + squared);
        
        // String transformation
        List<String> words = Arrays.asList("hello", "world", "java", "collections");
        List<String> upperCase = words.stream()
            .map(String::toUpperCase)
            .collect(Collectors.toList());
        System.out.println("Uppercase words: " + upperCase);
        
        // FlatMap transformation
        List<List<Integer>> nestedLists = Arrays.asList(
            Arrays.asList(1, 2),
            Arrays.asList(3, 4),
            Arrays.asList(5, 6)
        );
        
        List<Integer> flattened = nestedLists.stream()
            .flatMap(List::stream)
            .collect(Collectors.toList());
        System.out.println("Flattened list: " + flattened);
        
        // Object transformation
        List<Person> people = Arrays.asList(
            new Person("Alice", 25),
            new Person("Bob", 30),
            new Person("Charlie", 35)
        );
        
        List<String> names = people.stream()
            .map(Person::getName)
            .collect(Collectors.toList());
        System.out.println("Person names: " + names);
        
        // Map to list transformation
        Map<String, Integer> nameAgeMap = new HashMap<>();
        nameAgeMap.put("Alice", 25);
        nameAgeMap.put("Bob", 30);
        nameAgeMap.put("Charlie", 35);
        
        List<String> mapKeys = nameAgeMap.keySet().stream()
            .collect(Collectors.toList());
        System.out.println("Map keys as list: " + mapKeys);
        
        // Grouping transformation
        Map<Integer, List<String>> groupedByLength = words.stream()
            .collect(Collectors.groupingBy(String::length));
        System.out.println("Words grouped by length: " + groupedByLength);
        
        // Partitioning transformation
        Map<Boolean, List<Integer>> partitioned = numbers.stream()
            .collect(Collectors.partitioningBy(n -> n % 2 == 0));
        System.out.println("Partitioned by even/odd: " + partitioned);
    }
    
    /**
     * Demonstrates aggregation operations
     */
    public static void demonstrateAggregations() {
        System.out.println("\n--- Aggregation Operations ---");
        
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        
        // Sum
        int sum = numbers.stream().mapToInt(Integer::intValue).sum();
        System.out.println("Sum: " + sum);
        
        // Average
        OptionalDouble average = numbers.stream().mapToInt(Integer::intValue).average();
        System.out.println("Average: " + average.orElse(0));
        
        // Min and Max
        Optional<Integer> min = numbers.stream().min(Integer::compareTo);
        Optional<Integer> max = numbers.stream().max(Integer::compareTo);
        System.out.println("Min: " + min.orElse(0));
        System.out.println("Max: " + max.orElse(0));
        
        // Count
        long count = numbers.stream().count();
        System.out.println("Count: " + count);
        
        // Custom aggregation
        int product = numbers.stream()
            .reduce(1, (a, b) -> a * b);
        System.out.println("Product: " + product);
        
        // String joining
        List<String> words = Arrays.asList("Java", "is", "awesome");
        String joined = words.stream().collect(Collectors.joining(" "));
        System.out.println("Joined string: " + joined);
        
        // Grouping with aggregation
        List<Person> people = Arrays.asList(
            new Person("Alice", 25, "Engineering"),
            new Person("Bob", 30, "Engineering"),
            new Person("Charlie", 35, "Marketing"),
            new Person("David", 28, "Marketing"),
            new Person("Eve", 32, "Engineering")
        );
        
        Map<String, Long> countByDepartment = people.stream()
            .collect(Collectors.groupingBy(Person::getDepartment, Collectors.counting()));
        System.out.println("Count by department: " + countByDepartment);
        
        Map<String, Double> avgAgeByDepartment = people.stream()
            .collect(Collectors.groupingBy(Person::getDepartment, 
                Collectors.averagingInt(Person::getAge)));
        System.out.println("Average age by department: " + avgAgeByDepartment);
        
        // Multi-level grouping
        Map<String, Map<Integer, List<Person>>> complexGrouping = people.stream()
            .collect(Collectors.groupingBy(Person::getDepartment,
                Collectors.groupingBy(Person::getAge)));
        System.out.println("Complex grouping: " + complexGrouping);
    }
    
    /**
     * Demonstrates thread-safe collections
     */
    public static void demonstrateThreadSafeCollections() {
        System.out.println("\n--- Thread-Safe Collections ---");
        
        // Synchronized collections
        List<String> synchronizedList = Collections.synchronizedList(new ArrayList<>());
        synchronizedList.add("Thread-safe");
        synchronizedList.add("collection");
        
        // Must synchronize when iterating
        synchronized (synchronizedList) {
            for (String item : synchronizedList) {
                System.out.println("Synchronized item: " + item);
            }
        }
        
        // Concurrent collections
        Queue<String> concurrentQueue = new ConcurrentLinkedQueue<>();
        concurrentQueue.offer("Concurrent");
        concurrentQueue.offer("Queue");
        
        System.out.println("Concurrent queue: " + concurrentQueue);
        
        // CopyOnWriteArrayList
        List<String> copyOnWriteList = new CopyOnWriteArrayList<>();
        copyOnWriteList.add("CopyOnWrite");
        copyOnWriteList.add("ArrayList");
        
        System.out.println("CopyOnWriteArrayList: " + copyOnWriteList);
        
        // ConcurrentHashMap
        Map<String, Integer> concurrentMap = new ConcurrentHashMap<>();
        concurrentMap.put("Key1", 1);
        concurrentMap.put("Key2", 2);
        
        System.out.println("ConcurrentHashMap: " + concurrentMap);
        
        // Concurrent operations
        concurrentMap.putIfAbsent("Key3", 3);
        concurrentMap.replace("Key1", 1, 10);
        concurrentMap.remove("Key2", 2);
        
        System.out.println("After concurrent operations: " + concurrentMap);
        
        // BlockingQueue example
        BlockingQueue<String> blockingQueue = new ArrayBlockingQueue<>(3);
        try {
            blockingQueue.put("Item1");
            blockingQueue.put("Item2");
            blockingQueue.put("Item3");
            
            System.out.println("BlockingQueue: " + blockingQueue);
            
            String item = blockingQueue.take();
            System.out.println("Taken from queue: " + item);
            
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    
    /**
     * Demonstrates custom comparators
     */
    public static void demonstrateCustomComparators() {
        System.out.println("\n--- Custom Comparators ---");
        
        // Custom object
        List<Product> products = Arrays.asList(
            new Product("Laptop", 999.99, 4.5),
            new Product("Phone", 699.99, 4.3),
            new Product("Tablet", 399.99, 4.7),
            new Product("Watch", 199.99, 4.1)
        );
        
        // Sort by price
        List<Product> sortedByPrice = new ArrayList<>(products);
        sortedByPrice.sort(Comparator.comparing(Product::getPrice));
        System.out.println("Sorted by price: " + sortedByPrice);
        
        // Sort by rating
        List<Product> sortedByRating = new ArrayList<>(products);
        sortedByRating.sort(Comparator.comparing(Product::getRating).reversed());
        System.out.println("Sorted by rating (desc): " + sortedByRating);
        
        // Sort by price then rating
        List<Product> sortedByPriceRating = new ArrayList<>(products);
        sortedByPriceRating.sort(Comparator
            .comparing(Product::getPrice)
            .thenComparing(Product::getRating));
        System.out.println("Sorted by price then rating: " + sortedByPriceRating);
        
        // Custom comparator with null handling
        List<Product> productsWithNulls = Arrays.asList(
            new Product("Laptop", 999.99, 4.5),
            null,
            new Product("Phone", 699.99, null),
            new Product("Tablet", 399.99, 4.7)
        );
        
        List<Product> sortedWithNulls = productsWithNulls.stream()
            .filter(Objects::nonNull)
            .sorted(Comparator
                .comparing(Product::getPrice, Comparator.nullsLast(Double::compareTo))
                .thenComparing(Product::getRating, Comparator.nullsFirst(Double::compareTo)))
            .collect(Collectors.toList());
        
        System.out.println("Sorted with null handling: " + sortedWithNulls);
        
        // Custom comparator for complex objects
        Comparator<Product> complexComparator = (p1, p2) -> {
            int priceCompare = Double.compare(p1.getPrice(), p2.getPrice());
            if (priceCompare != 0) return priceCompare;
            
            if (p1.getRating() == null && p2.getRating() == null) return 0;
            if (p1.getRating() == null) return 1;
            if (p2.getRating() == null) return -1;
            
            return Double.compare(p2.getRating(), p1.getRating()); // Higher rating first
        };
        
        List<Product> complexSorted = new ArrayList<>(products);
        complexSorted.sort(complexComparator);
        System.out.println("Complex sorted: " + complexSorted);
    }
    
    /**
     * Demonstrates performance optimizations
     */
    public static void demonstratePerformanceOptimizations() {
        System.out.println("\n--- Performance Optimizations ---");
        
        final int SIZE = 100000;
        
        // Pre-size collections
        long startTime = System.nanoTime();
        List<Integer> preSizedList = new ArrayList<>(SIZE);
        for (int i = 0; i < SIZE; i++) {
            preSizedList.add(i);
        }
        long preSizedTime = System.nanoTime() - startTime;
        
        startTime = System.nanoTime();
        List<Integer> defaultList = new ArrayList<>();
        for (int i = 0; i < SIZE; i++) {
            defaultList.add(i);
        }
        long defaultTime = System.nanoTime() - startTime;
        
        System.out.println("Pre-sized list time: " + (preSizedTime / 1000000) + " ms");
        System.out.println("Default list time: " + (defaultTime / 1000000) + " ms");
        
        // Efficient iteration
        List<Integer> largeList = new ArrayList<>();
        for (int i = 0; i < SIZE; i++) {
            largeList.add(i);
        }
        
        // Traditional for loop
        startTime = System.nanoTime();
        int sum1 = 0;
        for (int i = 0; i < largeList.size(); i++) {
            sum1 += largeList.get(i);
        }
        long forLoopTime = System.nanoTime() - startTime;
        
        // Enhanced for loop
        startTime = System.nanoTime();
        int sum2 = 0;
        for (Integer num : largeList) {
            sum2 += num;
        }
        long enhancedForTime = System.nanoTime() - startTime;
        
        // Stream API
        startTime = System.nanoTime();
        int sum3 = largeList.stream().mapToInt(Integer::intValue).sum();
        long streamTime = System.nanoTime() - startTime;
        
        System.out.println("Traditional for loop: " + (forLoopTime / 1000000) + " ms");
        System.out.println("Enhanced for loop: " + (enhancedForTime / 1000000) + " ms");
        System.out.println("Stream API: " + (streamTime / 1000000) + " ms");
        
        // Parallel stream for large datasets
        startTime = System.nanoTime();
        int sum4 = largeList.parallelStream().mapToInt(Integer::intValue).sum();
        long parallelStreamTime = System.nanoTime() - startTime;
        
        System.out.println("Parallel stream: " + (parallelStreamTime / 1000000) + " ms");
        
        // Use appropriate collection type
        // ArrayList for random access
        List<Integer> arrayList = new ArrayList<>(largeList);
        startTime = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            arrayList.get(SIZE / 2);
        }
        long arrayListAccessTime = System.nanoTime() - startTime;
        
        // LinkedList for random access (inefficient)
        List<Integer> linkedList = new LinkedList<>(largeList);
        startTime = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            linkedList.get(SIZE / 2);
        }
        long linkedListAccessTime = System.nanoTime() - startTime;
        
        System.out.println("ArrayList random access: " + (arrayListAccessTime / 1000000) + " ms");
        System.out.println("LinkedList random access: " + (linkedListAccessTime / 1000000) + " ms");
    }
    
    // Supporting classes
    
    static class Person {
        private String name;
        private int age;
        private String department;
        
        public Person(String name, int age) {
            this(name, age, "General");
        }
        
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
    
    static class Product {
        private String name;
        private double price;
        private Double rating;
        
        public Product(String name, double price, Double rating) {
            this.name = name;
            this.price = price;
            this.rating = rating;
        }
        
        public String getName() { return name; }
        public double getPrice() { return price; }
        public Double getRating() { return rating; }
        
        @Override
        public String toString() {
            return String.format("%s ($%.2f, %.1f)", name, price, rating);
        }
    }
}
