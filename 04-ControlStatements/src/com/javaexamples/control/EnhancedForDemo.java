package com.javaexamples.control;

/**
 * EnhancedForDemo - Demonstrates enhanced for loop (for-each) in Java
 * 
 * This program shows:
 * - Basic enhanced for loop syntax
 * - Enhanced for with arrays
 * - Enhanced for with collections
 * - Enhanced for with 2D arrays
 * - Enhanced for with custom objects
 * - Limitations of enhanced for loop
 * - When to use enhanced vs traditional for
 * - Performance considerations
 * - Common patterns and best practices
 * 
 * @author Java Examples
 * @version 1.0
 * @since 1.0
 */
public class EnhancedForDemo {
    
    /**
     * Main method to demonstrate enhanced for loops
     * 
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        System.out.println("=== Enhanced For Loop (For-Each) Demo ===\n");
        
        // Demonstrate basic enhanced for with arrays
        demonstrateBasicEnhancedFor();
        
        // Show enhanced for with different data types
        demonstrateDifferentDataTypes();
        
        // Demonstrate enhanced for with 2D arrays
        demonstrate2DArrays();
        
        // Show enhanced for with collections
        demonstrateCollections();
        
        // Demonstrate custom objects
        demonstrateCustomObjects();
        
        // Show limitations and considerations
        demonstrateLimitations();
        
        // Performance comparison
        demonstratePerformance();
        
        // Common patterns
        demonstrateCommonPatterns();
    }
    
    /**
     * Demonstrates basic enhanced for loop with arrays
     */
    private static void demonstrateBasicEnhancedFor() {
        System.out.println("1. Basic Enhanced For Loop:");
        
        // Integer array
        int[] numbers = {10, 20, 30, 40, 50};
        System.out.println("Integer array:");
        for (int num : numbers) {
            System.out.println("  Number: " + num);
        }
        
        // String array
        String[] fruits = {"Apple", "Banana", "Orange", "Grape"};
        System.out.println("\nString array:");
        for (String fruit : fruits) {
            System.out.println("  Fruit: " + fruit);
        }
        
        // Double array
        double[] prices = {19.99, 29.99, 39.99, 49.99};
        double total = 0;
        System.out.println("\nDouble array with calculation:");
        for (double price : prices) {
            total += price;
            System.out.println("  Price: $" + String.format("%.2f", price));
        }
        System.out.println("  Total: $" + String.format("%.2f", total));
        
        // Character array
        char[] vowels = {'a', 'e', 'i', 'o', 'u'};
        System.out.println("\nCharacter array:");
        for (char vowel : vowels) {
            System.out.println("  Vowel: " + vowel);
        }
        
        // Boolean array
        boolean[] flags = {true, false, true, true, false};
        int trueCount = 0;
        System.out.println("\nBoolean array:");
        for (boolean flag : flags) {
            System.out.println("  Flag: " + flag);
            if (flag) trueCount++;
        }
        System.out.println("  True flags count: " + trueCount);
        
        System.out.println();
    }
    
    /**
     * Demonstrates enhanced for with different data types
     */
    private static void demonstrateDifferentDataTypes() {
        System.out.println("2. Enhanced For with Different Data Types:");
        
        // Byte array
        byte[] bytes = {10, 20, 30, 40};
        System.out.println("Byte array:");
        for (byte b : bytes) {
            System.out.println("  Byte: " + b);
        }
        
        // Short array
        short[] shorts = {100, 200, 300};
        System.out.println("\nShort array:");
        for (short s : shorts) {
            System.out.println("  Short: " + s);
        }
        
        // Long array
        long[] longs = {1000L, 2000L, 3000L};
        System.out.println("\nLong array:");
        for (long l : longs) {
            System.out.println("  Long: " + l);
        }
        
        // Float array
        float[] floats = {1.1f, 2.2f, 3.3f};
        System.out.println("\nFloat array:");
        for (float f : floats) {
            System.out.println("  Float: " + f);
        }
        
        // Object array
        Object[] objects = {"Hello", 42, 3.14, true};
        System.out.println("\nObject array:");
        for (Object obj : objects) {
            System.out.println("  Object: " + obj + " (Type: " + obj.getClass().getSimpleName() + ")");
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates enhanced for with 2D arrays
     */
    private static void demonstrate2DArrays() {
        System.out.println("3. Enhanced For with 2D Arrays:");
        
        // 2D integer array
        int[][] matrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        System.out.println("2D integer array:");
        for (int[] row : matrix) {
            System.out.print("  ");
            for (int element : row) {
                System.out.print(element + " ");
            }
            System.out.println();
        }
        
        // Jagged array
        int[][] jagged = {{1, 2}, {3, 4, 5}, {6}};
        System.out.println("\nJagged array:");
        for (int[] row : jagged) {
            System.out.print("  ");
            for (int element : row) {
                System.out.print(element + " ");
            }
            System.out.println();
        }
        
        // 2D string array
        String[][] names = {{"John", "Doe"}, {"Jane", "Smith"}, {"Bob", "Johnson"}};
        System.out.println("\n2D string array:");
        for (String[] namePair : names) {
            System.out.println("  " + namePair[0] + " " + namePair[1]);
        }
        
        // Calculate sum of each row
        System.out.println("\nRow sums:");
        for (int[] row : matrix) {
            int rowSum = 0;
            for (int element : row) {
                rowSum += element;
            }
            System.out.println("  Row sum: " + rowSum);
        }
        
        // Find maximum in each row
        System.out.println("\nRow maximums:");
        for (int[] row : matrix) {
            int max = row[0];
            for (int element : row) {
                if (element > max) {
                    max = element;
                }
            }
            System.out.println("  Row max: " + max);
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates enhanced for with collections
     */
    private static void demonstrateCollections() {
        System.out.println("4. Enhanced For with Collections:");
        
        // ArrayList
        java.util.ArrayList<String> list = new java.util.ArrayList<>();
        list.add("First");
        list.add("Second");
        list.add("Third");
        
        System.out.println("ArrayList:");
        for (String item : list) {
            System.out.println("  Item: " + item);
        }
        
        // HashSet
        java.util.HashSet<Integer> set = new java.util.HashSet<>();
        set.add(10);
        set.add(20);
        set.add(30);
        set.add(20); // Duplicate, won't be added
        
        System.out.println("\nHashSet:");
        for (Integer num : set) {
            System.out.println("  Number: " + num);
        }
        
        // HashMap (iterating over values)
        java.util.HashMap<String, Integer> map = new java.util.HashMap<>();
        map.put("One", 1);
        map.put("Two", 2);
        map.put("Three", 3);
        
        System.out.println("\nHashMap values:");
        for (Integer value : map.values()) {
            System.out.println("  Value: " + value);
        }
        
        // HashMap (iterating over keys)
        System.out.println("\nHashMap keys:");
        for (String key : map.keySet()) {
            System.out.println("  Key: " + key);
        }
        
        // HashMap (iterating over entries)
        System.out.println("\nHashMap entries:");
        for (java.util.Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println("  " + entry.getKey() + " = " + entry.getValue());
        }
        
        // LinkedList
        java.util.LinkedList<Double> linkedList = new java.util.LinkedList<>();
        linkedList.add(1.1);
        linkedList.add(2.2);
        linkedList.add(3.3);
        
        System.out.println("\nLinkedList:");
        for (Double value : linkedList) {
            System.out.println("  Value: " + value);
        }
        
        // TreeSet (sorted order)
        java.util.TreeSet<String> treeSet = new java.util.TreeSet<>();
        treeSet.add("Banana");
        treeSet.add("Apple");
        treeSet.add("Orange");
        
        System.out.println("\nTreeSet (sorted):");
        for (String fruit : treeSet) {
            System.out.println("  Fruit: " + fruit);
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates enhanced for with custom objects
     */
    private static void demonstrateCustomObjects() {
        System.out.println("5. Enhanced For with Custom Objects:");
        
        // Custom Person class
        Person[] people = {
            new Person("John", 25),
            new Person("Jane", 30),
            new Person("Bob", 35)
        };
        
        System.out.println("Custom Person objects:");
        for (Person person : people) {
            System.out.println("  " + person);
        }
        
        // Custom Product class
        java.util.ArrayList<Product> products = new java.util.ArrayList<>();
        products.add(new Product("Laptop", 999.99));
        products.add(new Product("Phone", 699.99));
        products.add(new Product("Tablet", 399.99));
        
        System.out.println("\nCustom Product objects:");
        for (Product product : products) {
            System.out.println("  " + product);
        }
        
        // Array of custom objects with calculation
        System.out.println("\nCalculating total value:");
        double totalValue = 0;
        for (Product product : products) {
            totalValue += product.getPrice();
        }
        System.out.println("  Total value: $" + String.format("%.2f", totalValue));
        
        // Filtering with enhanced for
        System.out.println("\nFiltering expensive products:");
        for (Product product : products) {
            if (product.getPrice() > 500) {
                System.out.println("  Expensive: " + product.getName() + " - $" + product.getPrice());
            }
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates limitations of enhanced for loop
     */
    private static void demonstrateLimitations() {
        System.out.println("6. Limitations of Enhanced For Loop:");
        
        // Cannot modify array elements directly
        int[] numbers = {1, 2, 3, 4, 5};
        System.out.println("Original array: " + java.util.Arrays.toString(numbers));
        
        // This won't modify the original array
        for (int num : numbers) {
            num = num * 2; // Only modifies the copy, not the original
        }
        System.out.println("After enhanced for: " + java.util.Arrays.toString(numbers));
        
        // Need traditional for loop to modify
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = numbers[i] * 2;
        }
        System.out.println("After traditional for: " + java.util.Arrays.toString(numbers));
        
        // Cannot access index directly
        System.out.println("\nCannot access index directly:");
        String[] words = {"Hello", "World", "Java"};
        int index = 0;
        for (String word : words) {
            System.out.println("  Word " + index + ": " + word);
            index++; // Need separate counter
        }
        
        // Cannot remove elements while iterating
        System.out.println("\nCannot remove while iterating:");
        java.util.ArrayList<String> list = new java.util.ArrayList<>();
        list.add("A");
        list.add("B");
        list.add("C");
        
        // This would cause ConcurrentModificationException
        try {
            for (String item : list) {
                if (item.equals("B")) {
                    list.remove(item); // This would cause an error
                }
            }
        } catch (java.util.ConcurrentModificationException e) {
            System.out.println("  Cannot modify collection while iterating with enhanced for");
        }
        
        // Need Iterator for safe removal
        java.util.Iterator<String> iterator = list.iterator();
        while (iterator.hasNext()) {
            String item = iterator.next();
            if (item.equals("B")) {
                iterator.remove();
            }
        }
        System.out.println("  After safe removal: " + list);
        
        // Cannot iterate backwards
        System.out.println("\nCannot iterate backwards:");
        System.out.println("  Enhanced for only goes forward");
        System.out.println("  Use traditional for loop for reverse iteration");
        
        System.out.println();
    }
    
    /**
     * Demonstrates performance comparison
     */
    private static void demonstratePerformance() {
        System.out.println("7. Performance Comparison:");
        
        int[] largeArray = new int[100000];
        for (int i = 0; i < largeArray.length; i++) {
            largeArray[i] = i;
        }
        
        // Enhanced for loop
        long startTime = System.nanoTime();
        long sum1 = 0;
        for (int num : largeArray) {
            sum1 += num;
        }
        long enhancedTime = System.nanoTime() - startTime;
        
        // Traditional for loop
        startTime = System.nanoTime();
        long sum2 = 0;
        for (int i = 0; i < largeArray.length; i++) {
            sum2 += largeArray[i];
        }
        long traditionalTime = System.nanoTime() - startTime;
        
        System.out.println("Performance comparison (100,000 elements):");
        System.out.println("  Enhanced for loop: " + enhancedTime + " ns");
        System.out.println("  Traditional for loop: " + traditionalTime + " ns");
        System.out.println("  Results match: " + (sum1 == sum2));
        
        // Collection iteration
        java.util.ArrayList<Integer> list = new java.util.ArrayList<>();
        for (int i = 0; i < 10000; i++) {
            list.add(i);
        }
        
        // Enhanced for with ArrayList
        startTime = System.nanoTime();
        long listSum1 = 0;
        for (Integer num : list) {
            listSum1 += num;
        }
        long listEnhancedTime = System.nanoTime() - startTime;
        
        // Iterator with ArrayList
        startTime = System.nanoTime();
        long listSum2 = 0;
        java.util.Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            listSum2 += it.next();
        }
        long listIteratorTime = System.nanoTime() - startTime;
        
        System.out.println("\nArrayList iteration (10,000 elements):");
        System.out.println("  Enhanced for: " + listEnhancedTime + " ns");
        System.out.println("  Iterator: " + listIteratorTime + " ns");
        System.out.println("  Results match: " + (listSum1 == listSum2));
        
        System.out.println();
    }
    
    /**
     * Demonstrates common enhanced for patterns
     */
    private static void demonstrateCommonPatterns() {
        System.out.println("8. Common Enhanced For Patterns:");
        
        // Pattern 1: Summation
        System.out.println("Summation pattern:");
        int[] values = {1, 2, 3, 4, 5};
        int sum = 0;
        for (int val : values) {
            sum += val;
        }
        System.out.println("  Sum: " + sum);
        
        // Pattern 2: Searching
        System.out.println("\nSearch pattern:");
        int[] searchArray = {10, 20, 30, 40, 50};
        int target = 30;
        boolean found = false;
        for (int val : searchArray) {
            if (val == target) {
                found = true;
                break;
            }
        }
        System.out.println("  Found " + target + ": " + found);
        
        // Pattern 3: Filtering
        System.out.println("\nFiltering pattern:");
        int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        java.util.ArrayList<Integer> evens = new java.util.ArrayList<>();
        java.util.ArrayList<Integer> odds = new java.util.ArrayList<>();
        
        for (int num : numbers) {
            if (num % 2 == 0) {
                evens.add(num);
            } else {
                odds.add(num);
            }
        }
        System.out.println("  Even numbers: " + evens);
        System.out.println("  Odd numbers: " + odds);
        
        // Pattern 4: Transformation
        System.out.println("\nTransformation pattern:");
        String[] words = {"hello", "world", "java"};
        java.util.ArrayList<String> upperWords = new java.util.ArrayList<>();
        
        for (String word : words) {
            upperWords.add(word.toUpperCase());
        }
        System.out.println("  Original: " + java.util.Arrays.toString(words));
        System.out.println("  Uppercase: " + upperWords);
        
        // Pattern 5: Validation
        System.out.println("\nValidation pattern:");
        int[] scores = {85, 92, 78, 95, 88};
        int validScores = 0;
        int invalidScores = 0;
        
        for (int score : scores) {
            if (score >= 0 && score <= 100) {
                validScores++;
            } else {
                invalidScores++;
            }
        }
        System.out.println("  Valid scores: " + validScores);
        System.out.println("  Invalid scores: " + invalidScores);
        
        // Pattern 6: Aggregation
        System.out.println("\nAggregation pattern:");
        Product[] products = {
            new Product("Book", 15.99),
            new Product("Pen", 2.99),
            new Product("Notebook", 5.99)
        };
        
        double totalCost = 0;
        Product mostExpensive = products[0];
        Product cheapest = products[0];
        
        for (Product product : products) {
            totalCost += product.getPrice();
            if (product.getPrice() > mostExpensive.getPrice()) {
                mostExpensive = product;
            }
            if (product.getPrice() < cheapest.getPrice()) {
                cheapest = product;
            }
        }
        
        System.out.println("  Total cost: $" + String.format("%.2f", totalCost));
        System.out.println("  Most expensive: " + mostExpensive);
        System.out.println("  Cheapest: " + cheapest);
        
        System.out.println();
    }
    
    /**
     * Simple Person class for demonstration
     */
    static class Person {
        private String name;
        private int age;
        
        public Person(String name, int age) {
            this.name = name;
            this.age = age;
        }
        
        public String getName() {
            return name;
        }
        
        public int getAge() {
            return age;
        }
        
        @Override
        public String toString() {
            return "Person{name='" + name + "', age=" + age + "}";
        }
    }
    
    /**
     * Simple Product class for demonstration
     */
    static class Product {
        private String name;
        private double price;
        
        public Product(String name, double price) {
            this.name = name;
            this.price = price;
        }
        
        public String getName() {
            return name;
        }
        
        public double getPrice() {
            return price;
        }
        
        @Override
        public String toString() {
            return "Product{name='" + name + "', price=$" + String.format("%.2f", price) + "}";
        }
    }
    
    /**
     * Demonstrates advanced enhanced for techniques
     */
    public static void demonstrateAdvancedTechniques() {
        System.out.println("9. Advanced Enhanced For Techniques:");
        
        // Enhanced for with var (Java 10+)
        System.out.println("Enhanced for with var:");
        var numbers = new int[]{1, 2, 3, 4, 5};
        for (var num : numbers) {
            System.out.println("  Number: " + num);
        }
        
        // Enhanced for with nested collections
        System.out.println("\nEnhanced for with nested collections:");
        java.util.Map<String, java.util.List<String>> nestedMap = new java.util.HashMap<>();
        nestedMap.put("Fruits", java.util.Arrays.asList("Apple", "Banana"));
        nestedMap.put("Colors", java.util.Arrays.asList("Red", "Blue"));
        
        for (var entry : nestedMap.entrySet()) {
            System.out.println("  " + entry.getKey() + ":");
            for (var item : entry.getValue()) {
                System.out.println("    " + item);
            }
        }
        
        // Enhanced for with filtering and streaming
        System.out.println("\nEnhanced for with filtering:");
        var allNumbers = java.util.Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        
        // Traditional filtering
        java.util.List<Integer> filtered = new java.util.ArrayList<>();
        for (var num : allNumbers) {
            if (num % 2 == 0) {
                filtered.add(num);
            }
        }
        System.out.println("  Even numbers: " + filtered);
        
        // Stream API alternative (more concise)
        var evens = allNumbers.stream()
                           .filter(num -> num % 2 == 0)
                           .toList();
        System.out.println("  Even numbers (stream): " + evens);
        
        // Enhanced for with parallel processing hint
        System.out.println("\nEnhanced for with parallel processing:");
        var largeList = java.util.IntStream.range(0, 1000).boxed().toList();
        
        // Sequential processing
        long startTime = System.nanoTime();
        long sequentialSum = 0;
        for (var num : largeList) {
            sequentialSum += num;
        }
        long sequentialTime = System.nanoTime() - startTime;
        
        System.out.println("  Sequential sum: " + sequentialSum + " (" + sequentialTime + " ns)");
        
        // Parallel stream (for comparison)
        startTime = System.nanoTime();
        long parallelSum = largeList.parallelStream().mapToLong(Integer::longValue).sum();
        long parallelTime = System.nanoTime() - startTime;
        
        System.out.println("  Parallel sum: " + parallelSum + " (" + parallelTime + " ns)");
        
        System.out.println();
    }
}
