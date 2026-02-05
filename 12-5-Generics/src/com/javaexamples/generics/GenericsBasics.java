package com.javaexamples.generics;

import java.util.*;

/**
 * GenericsBasics - Demonstrates fundamental Java Generics concepts
 * 
 * This class demonstrates:
 * - Generic classes and methods
 * - Type parameters and bounds
 * - Wildcards and their usage
 * - Generic interfaces
 * - Type erasure and its implications
 * - Generic collections
 * - Type safety and compile-time checking
 */

public class GenericsBasics {
    
    public static void main(String[] args) {
        System.out.println("=== Generics Basics ===");
        
        demonstrateGenericClasses();
        demonstrateGenericMethods();
        demonstrateBoundedTypeParameters();
        demonstrateWildcards();
        demonstrateGenericInterfaces();
        demonstrateTypeErasure();
        demonstrateGenericCollections();
        
        System.out.println("=== Generics Basics Completed ===");
    }
    
    /**
     * Demonstrates generic classes
     */
    public static void demonstrateGenericClasses() {
        System.out.println("\n--- Generic Classes ---");
        
        // Generic Box class with String type
        Box<String> stringBox = new Box<>("Hello Generics");
        System.out.println("String box: " + stringBox.getContent());
        
        // Generic Box class with Integer type
        Box<Integer> integerBox = new Box<>(42);
        System.out.println("Integer box: " + integerBox.getContent());
        
        // Generic Pair class
        Pair<String, Integer> pair = new Pair<>("Age", 25);
        System.out.println("Pair: " + pair.getKey() + " = " + pair.getValue());
        
        // Generic Triple class
        Triple<String, Integer, Double> triple = new Triple<>("Product", 100, 99.99);
        System.out.println("Triple: " + triple.getFirst() + ", " + 
                          triple.getSecond() + ", " + triple.getThird());
        
        // Type safety - compile-time checking
        Box<String> safeBox = new Box<>("Type Safe");
        // safeBox.setContent(123); // Compile-time error!
        
        // Raw type (not recommended)
        Box rawBox = new Box<>("Raw Type");
        rawBox.setContent(123); // No compile-time error, but loses type safety
        System.out.println("Raw box content: " + rawBox.getContent());
    }
    
    /**
     * Demonstrates generic methods
     */
    public static void demonstrateGenericMethods() {
        System.out.println("\n--- Generic Methods ---");
        
        // Generic method to swap elements
        String[] stringArray = {"A", "B", "C"};
        System.out.println("Before swap: " + Arrays.toString(stringArray));
        swap(stringArray, 0, 2);
        System.out.println("After swap: " + Arrays.toString(stringArray));
        
        // Generic method to find maximum
        Integer[] intArray = {3, 1, 4, 1, 5, 9};
        Integer maxInt = findMax(intArray);
        System.out.println("Maximum integer: " + maxInt);
        
        String[] strArray = {"Apple", "Banana", "Cherry"};
        String maxStr = findMax(strArray);
        System.out.println("Maximum string: " + maxStr);
        
        // Generic method with multiple type parameters
        Pair<String, Integer> result = createPair("Count", 42);
        System.out.println("Created pair: " + result.getKey() + " = " + result.getValue());
        
        // Generic method for counting occurrences
        List<String> words = Arrays.asList("apple", "banana", "apple", "cherry");
        int appleCount = countOccurrences(words, "apple");
        System.out.println("Count of 'apple': " + appleCount);
    }
    
    /**
     * Demonstrates bounded type parameters
     */
    public static void demonstrateBoundedTypeParameters() {
        System.out.println("\n--- Bounded Type Parameters ---");
        
        // Upper bounded wildcard
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        double sum = sum(numbers);
        System.out.println("Sum of numbers: " + sum);
        
        List<Double> doubles = Arrays.asList(1.5, 2.5, 3.5);
        double doubleSum = sum(doubles);
        System.out.println("Sum of doubles: " + doubleSum);
        
        // Multiple bounds
        List<String> strings = Arrays.asList("Hello", "World");
        printAll(strings);
        
        List<Integer> integers = Arrays.asList(1, 2, 3);
        printAll(integers);
        
        // Generic method with bounded type parameter
        Rectangle rectangle = new Rectangle(5, 3);
        double area = calculateArea(rectangle);
        System.out.println("Rectangle area: " + area);
        
        Circle circle = new Circle(2.5);
        double circleArea = calculateArea(circle);
        System.out.println("Circle area: " + circleArea);
    }
    
    /**
     * Demonstrates wildcards
     */
    public static void demonstrateWildcards() {
        System.out.println("\n--- Wildcards ---");
        
        // Unbounded wildcard
        List<?> unboundedList = Arrays.asList("A", "B", "C");
        printList(unboundedList);
        
        // Upper bounded wildcard
        List<Integer> intList = Arrays.asList(1, 2, 3);
        printNumbers(intList);
        
        List<Double> doubleList = Arrays.asList(1.1, 2.2, 3.3);
        printNumbers(doubleList);
        
        // Lower bounded wildcard
        List<Object> objectList = new ArrayList<>();
        objectList.add("Hello");
        objectList.add(123);
        addObject(objectList, "New Item");
        addObject(objectList, 456);
        System.out.println("Object list: " + objectList);
        
        // PECS (Producer Extends, Consumer Super)
        List<Integer> producerList = Arrays.asList(1, 2, 3);
        List<Number> consumerList = new ArrayList<>();
        copyElements(producerList, consumerList);
        System.out.println("Consumer list after copy: " + consumerList);
    }
    
    /**
     * Demonstrates generic interfaces
     */
    public static void demonstrateGenericInterfaces() {
        System.out.println("\n--- Generic Interfaces ---");
        
        // Generic Comparator interface
        Comparator<String> stringComparator = new LengthComparator();
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David");
        names.sort(stringComparator);
        System.out.println("Names sorted by length: " + names);
        
        // Generic Repository interface
        Repository<String> stringRepository = new InMemoryRepository<>();
        stringRepository.save("Item1");
        stringRepository.save("Item2");
        System.out.println("All items: " + stringRepository.findAll());
        
        Repository<Integer> intRepository = new InMemoryRepository<>();
        intRepository.save(100);
        intRepository.save(200);
        System.out.println("All integers: " + intRepository.findAll());
        
        // Generic Processor interface
        Processor<String> stringProcessor = new StringProcessor();
        String processed = stringProcessor.process("Hello");
        System.out.println("Processed string: " + processed);
        
        Processor<Integer> intProcessor = new NumberProcessor();
        Integer processedInt = intProcessor.process(42);
        System.out.println("Processed integer: " + processedInt);
    }
    
    /**
     * Demonstrates type erasure
     */
    public static void demonstrateTypeErasure() {
        System.out.println("\n--- Type Erasure ---");
        
        // Type erasure at runtime
        Box<String> stringBox = new Box<>("Hello");
        Box<Integer> integerBox = new Box<>(123);
        
        // At runtime, both are just Box type
        System.out.println("String box class: " + stringBox.getClass().getName());
        System.out.println("Integer box class: " + integerBox.getClass().getName());
        
        // Cannot check generic type at runtime
        // if (stringBox instanceof Box<String>) { } // Compile error
        
        // Can check raw type
        if (stringBox instanceof Box) {
            System.out.println("stringBox is instance of Box");
        }
        
        // Cannot create generic arrays
        // Box<String>[] boxes = new Box<String>[10]; // Compile error
        
        // Workaround with raw type and cast
        @SuppressWarnings("unchecked")
        Box<String>[] boxes = (Box<String>[]) new Box[10];
        boxes[0] = new Box<>("Item 1");
        boxes[1] = new Box<>("Item 2");
        
        System.out.println("Generic array workaround:");
        for (Box<String> box : boxes) {
            if (box != null) {
                System.out.println("  " + box.getContent());
            }
        }
        
        // Class object for generic type
        Class<?> stringBoxClass = stringBox.getClass();
        System.out.println("Generic type info not available at runtime: " + stringBoxClass);
    }
    
    /**
     * Demonstrates generic collections
     */
    public static void demonstrateGenericCollections() {
        System.out.println("\n--- Generic Collections ---");
        
        // Type-safe collections
        List<String> stringList = new ArrayList<>();
        stringList.add("Hello");
        stringList.add("World");
        // stringList.add(123); // Compile-time error!
        
        Map<String, Integer> scoreMap = new HashMap<>();
        scoreMap.put("Alice", 95);
        scoreMap.put("Bob", 87);
        // scoreMap.put(123, 95); // Compile-time error!
        
        // Nested generics
        Map<String, List<Integer>> nestedMap = new HashMap<>();
        nestedMap.put("Numbers", Arrays.asList(1, 2, 3));
        nestedMap.put("More Numbers", Arrays.asList(4, 5, 6));
        
        System.out.println("Nested map: " + nestedMap);
        
        // Complex generic types
        List<Map<String, Object>> complexList = new ArrayList<>();
        Map<String, Object> item1 = new HashMap<>();
        item1.put("name", "Item 1");
        item1.put("value", 100);
        item1.put("active", true);
        
        Map<String, Object> item2 = new HashMap<>();
        item2.put("name", "Item 2");
        item2.put("value", 200);
        item2.put("active", false);
        
        complexList.add(item1);
        complexList.add(item2);
        
        System.out.println("Complex list: " + complexList);
        
        // Generic methods with collections
        List<String> filtered = filter(stringList, s -> s.startsWith("H"));
        System.out.println("Filtered list: " + filtered);
        
        Map<String, Integer> filteredMap = filterMap(scoreMap, (k, v) -> v > 90);
        System.out.println("Filtered map: " + filteredMap);
    }
    
    // Generic classes
    
    static class Box<T> {
        private T content;
        
        public Box(T content) {
            this.content = content;
        }
        
        public T getContent() {
            return content;
        }
        
        public void setContent(T content) {
            this.content = content;
        }
        
        @Override
        public String toString() {
            return "Box{content=" + content + "}";
        }
    }
    
    static class Pair<K, V> {
        private K key;
        private V value;
        
        public Pair(K key, V value) {
            this.key = key;
            this.value = value;
        }
        
        public K getKey() { return key; }
        public V getValue() { return value; }
        
        @Override
        public String toString() {
            return "Pair{" + key + "=" + value + "}";
        }
    }
    
    static class Triple<A, B, C> {
        private A first;
        private B second;
        private C third;
        
        public Triple(A first, B second, C third) {
            this.first = first;
            this.second = second;
            this.third = third;
        }
        
        public A getFirst() { return first; }
        public B getSecond() { return second; }
        public C getThird() { return third; }
        
        @Override
        public String toString() {
            return "Triple{" + first + ", " + second + ", " + third + "}";
        }
    }
    
    // Generic methods
    
    public static <T> void swap(T[] array, int i, int j) {
        T temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }
    
    public static <T extends Comparable<T>> T findMax(T[] array) {
        T max = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i].compareTo(max) > 0) {
                max = array[i];
            }
        }
        return max;
    }
    
    public static <K, V> Pair<K, V> createPair(K key, V value) {
        return new Pair<>(key, value);
    }
    
    public static <T> int countOccurrences(List<T> list, T item) {
        int count = 0;
        for (T element : list) {
            if (element.equals(item)) {
                count++;
            }
        }
        return count;
    }
    
    public static <T extends Number> double sum(List<T> list) {
        double sum = 0;
        for (T number : list) {
            sum += number.doubleValue();
        }
        return sum;
    }
    
    public static <T extends Comparable<T> & Iterable<T>> void printAll(T collection) {
        for (T item : collection) {
            System.out.println(item);
        }
    }
    
    public static <T extends Shape> double calculateArea(T shape) {
        return shape.getArea();
    }
    
    // Wildcard methods
    
    public static void printList(List<?> list) {
        for (Object item : list) {
            System.out.print(item + " ");
        }
        System.out.println();
    }
    
    public static void printNumbers(List<? extends Number> list) {
        for (Number num : list) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
    
    public static void addObject(List<? super Integer> list, Integer item) {
        list.add(item);
    }
    
    public static <T> void copyElements(List<? extends T> source, List<? super T> destination) {
        for (T item : source) {
            destination.add(item);
        }
    }
    
    // Generic interfaces
    
    interface Comparator<T> {
        int compare(T a, T b);
    }
    
    interface Repository<T> {
        void save(T item);
        T findById(int id);
        List<T> findAll();
    }
    
    interface Processor<T> {
        T process(T input);
    }
    
    // Supporting classes
    
    static class LengthComparator implements Comparator<String> {
        @Override
        public int compare(String a, String b) {
            return Integer.compare(a.length(), b.length());
        }
    }
    
    static class InMemoryRepository<T> implements Repository<T> {
        private List<T> items = new ArrayList<>();
        
        @Override
        public void save(T item) {
            items.add(item);
        }
        
        @Override
        public T findById(int id) {
            return id >= 0 && id < items.size() ? items.get(id) : null;
        }
        
        @Override
        public List<T> findAll() {
            return new ArrayList<>(items);
        }
    }
    
    static class StringProcessor implements Processor<String> {
        @Override
        public String process(String input) {
            return input.toUpperCase();
        }
    }
    
    static class NumberProcessor implements Processor<Integer> {
        @Override
        public Integer process(Integer input) {
            return input * 2;
        }
    }
    
    // Shape hierarchy for bounded type examples
    
    static abstract class Shape {
        public abstract double getArea();
    }
    
    static class Rectangle extends Shape {
        private double width;
        private double height;
        
        public Rectangle(double width, double height) {
            this.width = width;
            this.height = height;
        }
        
        @Override
        public double getArea() {
            return width * height;
        }
    }
    
    static class Circle extends Shape {
        private double radius;
        
        public Circle(double radius) {
            this.radius = radius;
        }
        
        @Override
        public double getArea() {
            return Math.PI * radius * radius;
        }
    }
    
    // Utility methods
    
    public static <T> List<T> filter(List<T> list, Predicate<T> predicate) {
        List<T> result = new ArrayList<>();
        for (T item : list) {
            if (predicate.test(item)) {
                result.add(item);
            }
        }
        return result;
    }
    
    public static <K, V> Map<K, V> filterMap(Map<K, V> map, BiPredicate<K, V> predicate) {
        Map<K, V> result = new HashMap<>();
        for (Map.Entry<K, V> entry : map.entrySet()) {
            if (predicate.test(entry.getKey(), entry.getValue())) {
                result.put(entry.getKey(), entry.getValue());
            }
        }
        return result;
    }
    
    // Functional interfaces (simplified versions)
    
    @FunctionalInterface
    interface Predicate<T> {
        boolean test(T t);
    }
    
    @FunctionalInterface
    interface BiPredicate<T, U> {
        boolean test(T t, U u);
    }
}
