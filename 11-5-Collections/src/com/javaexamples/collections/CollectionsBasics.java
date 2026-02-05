package com.javaexamples.collections;

import java.util.*;

/**
 * CollectionsBasics - Demonstrates fundamental Java Collections Framework concepts
 * 
 * This class demonstrates:
 * - List, Set, and Map interfaces
 * - ArrayList, LinkedList, HashSet, TreeSet, HashMap, TreeMap
 * - Collection operations and methods
 * - Iterators and enhanced for loops
 * - Generics and type safety
 * - Collection utilities and algorithms
 */

public class CollectionsBasics {
    
    public static void main(String[] args) {
        System.out.println("=== Collections Framework Basics ===");
        
        demonstrateLists();
        demonstrateSets();
        demonstrateMaps();
        demonstrateQueue();
        demonstrateIterators();
        demonstrateUtilities();
        demonstrateGenerics();
        
        System.out.println("=== Collections Framework Basics Completed ===");
    }
    
    /**
     * Demonstrates List interface and implementations
     */
    public static void demonstrateLists() {
        System.out.println("\n--- Lists ---");
        
        // ArrayList - dynamic array implementation
        List<String> arrayList = new ArrayList<>();
        arrayList.add("Apple");
        arrayList.add("Banana");
        arrayList.add("Orange");
        arrayList.add("Grape");
        
        System.out.println("ArrayList: " + arrayList);
        
        // Access by index
        System.out.println("Element at index 2: " + arrayList.get(2));
        
        // Add at specific position
        arrayList.add(1, "Mango");
        System.out.println("After adding at index 1: " + arrayList);
        
        // Remove by index
        arrayList.remove(3);
        System.out.println("After removing index 3: " + arrayList);
        
        // LinkedList - doubly-linked list implementation
        List<Integer> linkedList = new LinkedList<>();
        linkedList.add(10);
        linkedList.add(20);
        linkedList.add(30);
        linkedList.addFirst(5);
        linkedList.addLast(35);
        
        System.out.println("LinkedList: " + linkedList);
        
        // LinkedList specific methods
        ((LinkedList<Integer>) linkedList).removeFirst();
        ((LinkedList<Integer>) linkedList).removeLast();
        System.out.println("After removing first and last: " + linkedList);
        
        // Vector - synchronized legacy class
        Vector<String> vector = new Vector<>();
        vector.add("One");
        vector.add("Two");
        vector.add("Three");
        
        System.out.println("Vector: " + vector);
        System.out.println("Vector capacity: " + vector.capacity());
        System.out.println("Vector size: " + vector.size());
    }
    
    /**
     * Demonstrates Set interface and implementations
     */
    public static void demonstrateSets() {
        System.out.println("\n--- Sets ---");
        
        // HashSet - hash table implementation, no duplicates
        Set<String> hashSet = new HashSet<>();
        hashSet.add("Java");
        hashSet.add("Python");
        hashSet.add("JavaScript");
        hashSet.add("Java"); // Duplicate - won't be added
        
        System.out.println("HashSet: " + hashSet);
        System.out.println("Size: " + hashSet.size());
        
        // Check existence
        System.out.println("Contains 'Java': " + hashSet.contains("Java"));
        System.out.println("Contains 'C++': " + hashSet.contains("C++"));
        
        // TreeSet - sorted set (red-black tree)
        Set<Integer> treeSet = new TreeSet<>();
        treeSet.add(50);
        treeSet.add(10);
        treeSet.add(30);
        treeSet.add(20);
        treeSet.add(40);
        
        System.out.println("TreeSet (sorted): " + treeSet);
        
        // TreeSet specific operations
        System.out.println("First element: " + ((TreeSet<Integer>) treeSet).first());
        System.out.println("Last element: " + ((TreeSet<Integer>) treeSet).last());
        System.out.println("HeadSet (elements < 30): " + ((TreeSet<Integer>) treeSet).headSet(30));
        
        // LinkedHashSet - maintains insertion order
        Set<String> linkedHashSet = new LinkedHashSet<>();
        linkedHashSet.add("First");
        linkedHashSet.add("Second");
        linkedHashSet.add("Third");
        linkedHashSet.add("First"); // Duplicate
        
        System.out.println("LinkedHashSet (insertion order): " + linkedHashSet);
    }
    
    /**
     * Demonstrates Map interface and implementations
     */
    public static void demonstrateMaps() {
        System.out.println("\n--- Maps ---");
        
        // HashMap - hash table implementation
        Map<String, Integer> hashMap = new HashMap<>();
        hashMap.put("Alice", 25);
        hashMap.put("Bob", 30);
        hashMap.put("Charlie", 35);
        hashMap.put("Alice", 26); // Updates existing entry
        
        System.out.println("HashMap: " + hashMap);
        
        // Access values
        System.out.println("Alice's age: " + hashMap.get("Alice"));
        System.out.println("Bob's age: " + hashMap.getOrDefault("Bob", 0));
        System.out.println("David's age: " + hashMap.getOrDefault("David", 0));
        
        // Check key existence
        System.out.println("Contains key 'Alice': " + hashMap.containsKey("Alice"));
        System.out.println("Contains value 30: " + hashMap.containsValue(30));
        
        // TreeMap - sorted map (red-black tree)
        Map<String, String> treeMap = new TreeMap<>();
        treeMap.put("C", "Charlie");
        treeMap.put("A", "Alpha");
        treeMap.put("B", "Beta");
        treeMap.put("D", "Delta");
        
        System.out.println("TreeMap (sorted by keys): " + treeMap);
        
        // TreeMap specific operations
        System.out.println("First key: " + ((TreeMap<String, String>) treeMap).firstKey());
        System.out.println("Last key: " + ((TreeMap<String, String>) treeMap).lastKey());
        
        // LinkedHashMap - maintains insertion order
        Map<Integer, String> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put(3, "Three");
        linkedHashMap.put(1, "One");
        linkedHashMap.put(2, "Two");
        
        System.out.println("LinkedHashMap (insertion order): " + linkedHashMap);
        
        // Hashtable - synchronized legacy class
        Hashtable<String, Integer> hashtable = new Hashtable<>();
        hashtable.put("X", 10);
        hashtable.put("Y", 20);
        hashtable.put("Z", 30);
        
        System.out.println("Hashtable: " + hashtable);
    }
    
    /**
     * Demonstrates Queue interface and implementations
     */
    public static void demonstrateQueue() {
        System.out.println("\n--- Queues ---");
        
        // LinkedList as Queue
        Queue<String> queue = new LinkedList<>();
        queue.offer("First");
        queue.offer("Second");
        queue.offer("Third");
        
        System.out.println("Queue: " + queue);
        System.out.println("Front element: " + queue.peek());
        
        // Remove elements
        System.out.println("Removed: " + queue.poll());
        System.out.println("Queue after poll: " + queue);
        
        // PriorityQueue - priority queue
        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>();
        priorityQueue.offer(30);
        priorityQueue.offer(10);
        priorityQueue.offer(20);
        priorityQueue.offer(40);
        
        System.out.println("PriorityQueue: " + priorityQueue);
        System.out.println("PriorityQueue elements in order:");
        while (!priorityQueue.isEmpty()) {
            System.out.print(priorityQueue.poll() + " ");
        }
        System.out.println();
        
        // ArrayDeque - double-ended queue
        Deque<String> deque = new ArrayDeque<>();
        deque.addFirst("First");
        deque.addLast("Last");
        deque.addFirst("New First");
        deque.addLast("New Last");
        
        System.out.println("Deque: " + deque);
        System.out.println("First element: " + deque.getFirst());
        System.out.println("Last element: " + deque.getLast());
    }
    
    /**
     * Demonstrates different types of iterators
     */
    public static void demonstrateIterators() {
        System.out.println("\n--- Iterators ---");
        
        List<String> list = Arrays.asList("A", "B", "C", "D", "E");
        
        // Basic Iterator
        System.out.println("Using Iterator:");
        Iterator<String> iterator = list.iterator();
        while (iterator.hasNext()) {
            String element = iterator.next();
            System.out.print(element + " ");
        }
        System.out.println();
        
        // ListIterator (bidirectional)
        System.out.println("Using ListIterator (backward):");
        ListIterator<String> listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            String element = listIterator.previous();
            System.out.print(element + " ");
        }
        System.out.println();
        
        // Enhanced for loop
        System.out.println("Using enhanced for loop:");
        for (String element : list) {
            System.out.print(element + " ");
        }
        System.out.println();
        
        // forEach with lambda (Java 8+)
        System.out.println("Using forEach with lambda:");
        list.forEach(element -> System.out.print(element + " "));
        System.out.println();
        
        // Map iteration
        Map<String, Integer> map = new HashMap<>();
        map.put("One", 1);
        map.put("Two", 2);
        map.put("Three", 3);
        
        System.out.println("Map iteration:");
        map.forEach((key, value) -> System.out.println(key + " = " + value));
    }
    
    /**
     * Demonstrates Collections utility class
     */
    public static void demonstrateUtilities() {
        System.out.println("\n--- Collections Utilities ---");
        
        List<Integer> numbers = Arrays.asList(5, 2, 8, 1, 9, 3, 7, 4, 6);
        System.out.println("Original list: " + numbers);
        
        // Sorting
        List<Integer> mutableNumbers = new ArrayList<>(numbers);
        Collections.sort(mutableNumbers);
        System.out.println("Sorted: " + mutableNumbers);
        
        // Reverse sorting
        mutableNumbers.sort(Collections.reverseOrder());
        System.out.println("Reverse sorted: " + mutableNumbers);
        
        // Binary search
        Collections.sort(mutableNumbers);
        int index = Collections.binarySearch(mutableNumbers, 7);
        System.out.println("Binary search for 7: index " + index);
        
        // Shuffle
        Collections.shuffle(mutableNumbers);
        System.out.println("Shuffled: " + mutableNumbers);
        
        // Min and Max
        System.out.println("Min: " + Collections.min(numbers));
        System.out.println("Max: " + Collections.max(numbers));
        
        // Frequency
        List<String> words = Arrays.asList("apple", "banana", "apple", "orange", "banana", "apple");
        System.out.println("Words: " + words);
        System.out.println("Frequency of 'apple': " + Collections.frequency(words, "apple"));
        
        // Unmodifiable collections
        List<String> unmodifiableList = Collections.unmodifiableList(new ArrayList<>(words));
        System.out.println("Unmodifiable list: " + unmodifiableList);
        
        // Synchronized collections
        List<String> synchronizedList = Collections.synchronizedList(new ArrayList<>(words));
        System.out.println("Synchronized list created");
        
        // Empty collections
        List<String> emptyList = Collections.emptyList();
        Set<String> emptySet = Collections.emptySet();
        Map<String, Integer> emptyMap = Collections.emptyMap();
        
        System.out.println("Empty list: " + emptyList);
        System.out.println("Empty set: " + emptySet);
        System.out.println("Empty map: " + emptyMap);
        
        // Singleton collections
        Set<String> singletonSet = Collections.singleton("Only Element");
        List<String> singletonList = Collections.singletonList("Only Element");
        
        System.out.println("Singleton set: " + singletonSet);
        System.out.println("Singleton list: " + singletonList);
    }
    
    /**
     * Demonstrates generics and type safety
     */
    public static void demonstrateGenerics() {
        System.out.println("\n--- Generics ---");
        
        // Type-safe collections
        List<String> stringList = new ArrayList<>();
        stringList.add("Hello");
        stringList.add("World");
        // stringList.add(123); // Compile-time error
        
        System.out.println("String list: " + stringList);
        
        // Generic method
        List<Integer> intList = Arrays.asList(1, 2, 3, 4, 5);
        System.out.println("Sum of integers: " + sum(intList));
        
        List<Double> doubleList = Arrays.asList(1.5, 2.5, 3.5);
        System.out.println("Sum of doubles: " + sum(doubleList));
        
        // Wildcard types
        List<?> unknownList = new ArrayList<String>();
        // unknownList.add("Hello"); // Compile-time error
        
        // Upper bounded wildcard
        List<? extends Number> numberList = new ArrayList<Integer>();
        // numberList.add(10); // Compile-time error
        Number num = numberList.get(0); // OK
        
        // Lower bounded wildcard
        List<? super Integer> integerList = new ArrayList<Number>();
        integerList.add(10); // OK
        // Integer val = integerList.get(0); // Compile-time error
        
        // Generic class example
        Box<String> stringBox = new Box<>("Hello Generics");
        Box<Integer> integerBox = new Box<>(42);
        
        System.out.println("String box: " + stringBox.getContent());
        System.out.println("Integer box: " + integerBox.getContent());
    }
    
    /**
     * Generic method to sum numbers
     */
    public static <T extends Number> double sum(List<T> list) {
        double sum = 0;
        for (Number num : list) {
            sum += num.doubleValue();
        }
        return sum;
    }
    
    /**
     * Generic Box class
     */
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
    
    /**
     * Demonstrates collection conversions
     */
    public static void demonstrateConversions() {
        System.out.println("\n--- Collection Conversions ---");
        
        // Array to List
        String[] array = {"A", "B", "C"};
        List<String> listFromArray = Arrays.asList(array);
        System.out.println("Array to List: " + listFromArray);
        
        // List to Array
        List<String> list = new ArrayList<>(Arrays.asList("X", "Y", "Z"));
        String[] arrayFromList = list.toArray(new String[0]);
        System.out.println("List to Array: " + Arrays.toString(arrayFromList));
        
        // Set to List
        Set<String> set = new HashSet<>(Arrays.asList("Apple", "Banana", "Orange"));
        List<String> listFromSet = new ArrayList<>(set);
        System.out.println("Set to List: " + listFromSet);
        
        // List to Set
        List<String> listWithDuplicates = Arrays.asList("A", "B", "A", "C", "B");
        Set<String> setFromList = new HashSet<>(listWithDuplicates);
        System.out.println("List with duplicates: " + listWithDuplicates);
        System.out.println("List to Set (unique): " + setFromList);
        
        // Map keys to Set
        Map<String, Integer> map = new HashMap<>();
        map.put("One", 1);
        map.put("Two", 2);
        map.put("Three", 3);
        
        Set<String> keySet = map.keySet();
        Collection<Integer> values = map.values();
        Set<Map.Entry<String, Integer>> entrySet = map.entrySet();
        
        System.out.println("Map keys: " + keySet);
        System.out.println("Map values: " + values);
        System.out.println("Map entries: " + entrySet);
    }
    
    /**
     * Demonstrates collection performance considerations
     */
    public static void demonstratePerformance() {
        System.out.println("\n--- Performance Considerations ---");
        
        final int SIZE = 100000;
        
        // ArrayList vs LinkedList performance
        long startTime = System.nanoTime();
        List<Integer> arrayList = new ArrayList<>();
        for (int i = 0; i < SIZE; i++) {
            arrayList.add(i);
        }
        long arrayListTime = System.nanoTime() - startTime;
        
        startTime = System.nanoTime();
        List<Integer> linkedList = new LinkedList<>();
        for (int i = 0; i < SIZE; i++) {
            linkedList.add(i);
        }
        long linkedListTime = System.nanoTime() - startTime;
        
        System.out.println("ArrayList add time: " + (arrayListTime / 1000000) + " ms");
        System.out.println("LinkedList add time: " + (linkedListTime / 1000000) + " ms");
        
        // Random access performance
        startTime = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            arrayList.get(SIZE / 2);
        }
        long arrayListAccessTime = System.nanoTime() - startTime;
        
        startTime = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            linkedList.get(SIZE / 2);
        }
        long linkedListAccessTime = System.nanoTime() - startTime;
        
        System.out.println("ArrayList random access time: " + (arrayListAccessTime / 1000000) + " ms");
        System.out.println("LinkedList random access time: " + (linkedListAccessTime / 1000000) + " ms");
        
        // HashSet vs TreeSet performance
        startTime = System.nanoTime();
        Set<Integer> hashSet = new HashSet<>();
        for (int i = 0; i < SIZE; i++) {
            hashSet.add(i);
        }
        long hashSetTime = System.nanoTime() - startTime;
        
        startTime = System.nanoTime();
        Set<Integer> treeSet = new TreeSet<>();
        for (int i = 0; i < SIZE; i++) {
            treeSet.add(i);
        }
        long treeSetTime = System.nanoTime() - startTime;
        
        System.out.println("HashSet add time: " + (hashSetTime / 1000000) + " ms");
        System.out.println("TreeSet add time: " + (treeSetTime / 1000000) + " ms");
    }
}
