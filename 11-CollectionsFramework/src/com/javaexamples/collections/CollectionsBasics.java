/**
 * CollectionsBasics - Comprehensive demonstration of Java Collections Framework
 * 
 * This program demonstrates:
 * - List interface and implementations (ArrayList, LinkedList, Vector)
 * - Set interface and implementations (HashSet, TreeSet, LinkedHashSet)
 * - Map interface and implementations (HashMap, TreeMap, LinkedHashMap)
 * - Queue interface and implementations (LinkedList, PriorityQueue)
 * - Collection utility methods
 * - Iterators and ListIterators
 * - Comparable and Comparator interfaces
 * - Collections class utility methods
 */

import java.util.*;
import java.util.stream.Collectors;

public class CollectionsBasics {
    
    public static void main(String[] args) {
        System.out.println("=== Java Collections Framework ===\n");
        
        // Demonstrate Lists
        demonstrateLists();
        
        // Demonstrate Sets
        demonstrateSets();
        
        // Demonstrate Maps
        demonstrateMaps();
        
        // Demonstrate Queues
        demonstrateQueues();
        
        // Demonstrate Collections utility class
        demonstrateCollectionsUtility();
        
        // Demonstrate Iterators
        demonstrateIterators();
        
        // Demonstrate Comparators
        demonstrateComparators();
        
        // Demonstrate collection conversions
        demonstrateCollectionConversions();
        
        System.out.println("Collections basics demonstration completed!");
    }
    
    // Demonstrate List implementations
    private static void demonstrateLists() {
        System.out.println("--- List Implementations ---");
        
        // ArrayList
        List<String> arrayList = new ArrayList<>();
        arrayList.add("Apple");
        arrayList.add("Banana");
        arrayList.add("Orange");
        arrayList.add("Apple"); // Duplicate allowed
        arrayList.add(1, "Grape"); // Insert at index
        
        System.out.println("ArrayList: " + arrayList);
        System.out.println("Size: " + arrayList.size());
        System.out.println("Get element at index 2: " + arrayList.get(2));
        System.out.println("Contains 'Apple': " + arrayList.contains("Apple"));
        System.out.println("Index of 'Apple': " + arrayList.indexOf("Apple"));
        
        // LinkedList
        List<Integer> linkedList = new LinkedList<>();
        linkedList.add(10);
        linkedList.add(20);
        linkedList.add(30);
        linkedList.addFirst(5);
        linkedList.addLast(40);
        
        System.out.println("\nLinkedList: " + linkedList);
        System.out.println("First element: " + ((LinkedList<Integer>) linkedList).getFirst());
        System.out.println("Last element: " + ((LinkedList<Integer>) linkedList).getLast());
        
        // Vector (legacy, synchronized)
        Vector<String> vector = new Vector<>();
        vector.add("Red");
        vector.add("Green");
        vector.add("Blue");
        
        System.out.println("\nVector: " + vector);
        System.out.println("Capacity: " + vector.capacity());
        
        // List operations
        System.out.println("\n--- List Operations ---");
        List<String> fruits = new ArrayList<>(arrayList);
        fruits.remove("Apple"); // Remove first occurrence
        fruits.remove(2); // Remove by index
        fruits.set(0, "Mango"); // Replace element
        
        System.out.println("Modified list: " + fruits);
        System.out.println("Sublist (1-3): " + fruits.subList(1, 3));
        
        // List sorting
        Collections.sort(fruits);
        System.out.println("Sorted list: " + fruits);
        
        System.out.println();
    }
    
    // Demonstrate Set implementations
    private static void demonstrateSets() {
        System.out.println("--- Set Implementations ---");
        
        // HashSet - unordered, no duplicates
        Set<String> hashSet = new HashSet<>();
        hashSet.add("Java");
        hashSet.add("Python");
        hashSet.add("C++");
        hashSet.add("Java"); // Duplicate ignored
        hashSet.add("JavaScript");
        
        System.out.println("HashSet: " + hashSet);
        System.out.println("Size: " + hashSet.size());
        System.out.println("Contains 'Java': " + hashSet.contains("Java"));
        
        // TreeSet - sorted, no duplicates
        Set<Integer> treeSet = new TreeSet<>();
        treeSet.add(50);
        treeSet.add(20);
        treeSet.add(80);
        treeSet.add(30);
        treeSet.add(50); // Duplicate ignored
        
        System.out.println("\nTreeSet: " + treeSet);
        System.out.println("First element: " + treeSet.first());
        System.out.println("Last element: " + treeSet.last());
        System.out.println("HeadSet (< 50): " + treeSet.headSet(50));
        System.out.println("TailSet (>= 50): " + treeSet.tailSet(50));
        
        // LinkedHashSet - insertion order, no duplicates
        Set<String> linkedHashSet = new LinkedHashSet<>();
        linkedHashSet.add("First");
        linkedHashSet.add("Second");
        linkedHashSet.add("Third");
        linkedHashSet.add("First"); // Duplicate ignored
        
        System.out.println("\nLinkedHashSet: " + linkedHashSet);
        System.out.println("Maintains insertion order: " + 
                         linkedHashSet.stream().collect(Collectors.toList()));
        
        // Set operations
        System.out.println("\n--- Set Operations ---");
        Set<String> set1 = new HashSet<>(Arrays.asList("A", "B", "C"));
        Set<String> set2 = new HashSet<>(Arrays.asList("B", "C", "D", "E"));
        
        Set<String> union = new HashSet<>(set1);
        union.addAll(set2);
        System.out.println("Union: " + union);
        
        Set<String> intersection = new HashSet<>(set1);
        intersection.retainAll(set2);
        System.out.println("Intersection: " + intersection);
        
        Set<String> difference = new HashSet<>(set1);
        difference.removeAll(set2);
        System.out.println("Difference (set1 - set2): " + difference);
        
        System.out.println();
    }
    
    // Demonstrate Map implementations
    private static void demonstrateMaps() {
        System.out.println("--- Map Implementations ---");
        
        // HashMap - unordered, allows null key/value
        Map<String, Integer> hashMap = new HashMap<>();
        hashMap.put("Alice", 25);
        hashMap.put("Bob", 30);
        hashMap.put("Charlie", 35);
        hashMap.put("Alice", 26); // Updates existing key
        hashMap.put(null, 100); // Null key allowed
        
        System.out.println("HashMap: " + hashMap);
        System.out.println("Size: " + hashMap.size());
        System.out.println("Get Alice's age: " + hashMap.get("Alice"));
        System.out.println("Contains key 'Bob': " + hashMap.containsKey("Bob"));
        System.out.println("Contains value 30: " + hashMap.containsValue(30));
        
        // TreeMap - sorted by key
        Map<String, String> treeMap = new TreeMap<>();
        treeMap.put("Zebra", "Animal");
        treeMap.put("Apple", "Fruit");
        treeMap.put("Banana", "Fruit");
        treeMap.put("Cat", "Animal");
        
        System.out.println("\nTreeMap: " + treeMap);
        System.out.println("First key: " + treeMap.firstKey());
        System.out.println("Last key: " + treeMap.lastKey());
        System.out.println("HeadMap (< 'Cat'): " + treeMap.headMap("Cat"));
        System.out.println("TailMap (>= 'Cat'): " + treeMap.tailMap("Cat"));
        
        // LinkedHashMap - insertion order
        Map<Integer, String> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put(3, "Third");
        linkedHashMap.put(1, "First");
        linkedHashMap.put(4, "Fourth");
        linkedHashMap.put(2, "Second");
        
        System.out.println("\nLinkedHashMap: " + linkedHashMap);
        System.out.println("Maintains insertion order");
        
        // Map operations
        System.out.println("\n--- Map Operations ---");
        Map<String, Integer> scores = new HashMap<>(hashMap);
        scores.put("David", 40);
        scores.putIfAbsent("Alice", 27); // Won't overwrite
        scores.replace("Bob", 31); // Update existing
        scores.remove("Charlie"); // Remove entry
        
        System.out.println("Modified map: " + scores);
        System.out.println("Keys: " + scores.keySet());
        System.out.println("Values: " + scores.values());
        System.out.println("Entries: " + scores.entrySet());
        
        // Map iteration
        System.out.println("\nIterating map:");
        scores.forEach((name, age) -> 
            System.out.println(name + " is " + age + " years old"));
        
        System.out.println();
    }
    
    // Demonstrate Queue implementations
    private static void demonstrateQueues() {
        System.out.println("--- Queue Implementations ---");
        
        // LinkedList as Queue
        Queue<String> queue = new LinkedList<>();
        queue.offer("First");
        queue.offer("Second");
        queue.offer("Third");
        queue.offer("Fourth");
        
        System.out.println("Queue: " + queue);
        System.out.println("Front element: " + queue.peek());
        System.out.println("Remove front: " + queue.poll());
        System.out.println("Queue after poll: " + queue);
        System.out.println("New front: " + queue.peek());
        
        // PriorityQueue - priority ordering
        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>();
        priorityQueue.offer(30);
        priorityQueue.offer(10);
        priorityQueue.offer(50);
        priorityQueue.offer(20);
        priorityQueue.offer(40);
        
        System.out.println("\nPriorityQueue: " + priorityQueue);
        System.out.println("Front (highest priority): " + priorityQueue.peek());
        
        System.out.println("Removing elements in priority order:");
        while (!priorityQueue.isEmpty()) {
            System.out.print(priorityQueue.poll() + " ");
        }
        System.out.println();
        
        // Deque (Double-ended queue)
        Deque<String> deque = new ArrayDeque<>();
        deque.addFirst("Front");
        deque.addLast("Back");
        deque.addFirst("New Front");
        deque.addLast("New Back");
        
        System.out.println("\nDeque: " + deque);
        System.out.println("First: " + deque.getFirst());
        System.out.println("Last: " + deque.getLast());
        System.out.println("Remove first: " + deque.removeFirst());
        System.out.println("Deque after removal: " + deque);
        
        System.out.println();
    }
    
    // Demonstrate Collections utility class
    private static void demonstrateCollectionsUtility() {
        System.out.println("--- Collections Utility Class ---");
        
        List<Integer> numbers = Arrays.asList(5, 2, 8, 1, 9, 3, 7, 4, 6);
        
        System.out.println("Original list: " + numbers);
        
        // Sorting
        List<Integer> sorted = new ArrayList<>(numbers);
        Collections.sort(sorted);
        System.out.println("Sorted: " + sorted);
        
        // Reverse
        List<Integer> reversed = new ArrayList<>(sorted);
        Collections.reverse(reversed);
        System.out.println("Reversed: " + reversed);
        
        // Shuffle
        List<Integer> shuffled = new ArrayList<>(numbers);
        Collections.shuffle(shuffled);
        System.out.println("Shuffled: " + shuffled);
        
        // Binary search
        int index = Collections.binarySearch(sorted, 7);
        System.out.println("Binary search for 7: " + index);
        
        // Min and Max
        System.out.println("Min: " + Collections.min(numbers));
        System.out.println("Max: " + Collections.max(numbers));
        
        // Frequency
        System.out.println("Frequency of 5: " + Collections.frequency(numbers, 5));
        
        // Disjoint
        List<Integer> other = Arrays.asList(10, 20, 30);
        System.out.println("Disjoint with " + other + ": " + 
                         Collections.disjoint(numbers, other));
        
        // Unmodifiable collection
        List<Integer> unmodifiable = Collections.unmodifiableList(numbers);
        System.out.println("Unmodifiable list: " + unmodifiable);
        
        // Synchronized collection
        List<Integer> synchronizedList = Collections.synchronizedList(new ArrayList<>());
        synchronizedList.add(100);
        System.out.println("Synchronized list: " + synchronizedList);
        
        System.out.println();
    }
    
    // Demonstrate Iterators
    private static void demonstrateIterators() {
        System.out.println("--- Iterators ---");
        
        List<String> colors = Arrays.asList("Red", "Green", "Blue", "Yellow");
        
        // Basic Iterator
        System.out.println("Using Iterator:");
        Iterator<String> iterator = colors.iterator();
        while (iterator.hasNext()) {
            String color = iterator.next();
            System.out.println("  " + color);
        }
        
        // ListIterator (bidirectional)
        System.out.println("\nUsing ListIterator (forward):");
        ListIterator<String> listIterator = colors.listIterator();
        while (listIterator.hasNext()) {
            System.out.println("  " + listIterator.next());
        }
        
        System.out.println("\nUsing ListIterator (backward):");
        while (listIterator.hasPrevious()) {
            System.out.println("  " + listIterator.previous());
        }
        
        // Removing elements while iterating
        System.out.println("\nRemoving elements while iterating:");
        List<String> mutableColors = new ArrayList<>(colors);
        Iterator<String> removeIterator = mutableColors.iterator();
        while (removeIterator.hasNext()) {
            String color = removeIterator.next();
            if (color.startsWith("B")) {
                removeIterator.remove();
                System.out.println("  Removed: " + color);
            }
        }
        System.out.println("After removal: " + mutableColors);
        
        // For-each loop
        System.out.println("\nUsing for-each loop:");
        for (String color : colors) {
            System.out.println("  " + color);
        }
        
        System.out.println();
    }
    
    // Demonstrate Comparators
    private static void demonstrateComparators() {
        System.out.println("--- Comparators ---");
        
        // Natural ordering (Comparable)
        List<String> names = Arrays.asList("Charlie", "Alice", "Bob", "David");
        System.out.println("Original names: " + names);
        
        Collections.sort(names);
        System.out.println("Naturally sorted: " + names);
        
        // Custom comparator
        List<String> namesReversed = new ArrayList<>(names);
        Collections.sort(namesReversed, Collections.reverseOrder());
        System.out.println("Reverse sorted: " + namesReversed);
        
        // Custom comparator by length
        List<String> namesByLength = new ArrayList<>(names);
        namesByLength.sort((a, b) -> Integer.compare(a.length(), b.length()));
        System.out.println("Sorted by length: " + namesByLength);
        
        // Custom objects with Comparable
        List<Person> people = Arrays.asList(
            new Person("Alice", 25),
            new Person("Bob", 30),
            new Person("Charlie", 20)
        );
        
        System.out.println("\nPeople (unsorted): " + people);
        Collections.sort(people); // Uses Comparable
        System.out.println("People (sorted by age): " + people);
        
        // Custom comparator for Person
        people.sort((a, b) -> a.getName().compareTo(b.getName()));
        System.out.println("People (sorted by name): " + people);
        
        // Multiple criteria comparator
        Comparator<Person> multiComparator = Comparator
            .comparing(Person::getAge)
            .thenComparing(Person::getName);
        
        people.sort(multiComparator);
        System.out.println("People (sorted by age, then name): " + people);
        
        System.out.println();
    }
    
    // Demonstrate collection conversions
    private static void demonstrateCollectionConversions() {
        System.out.println("--- Collection Conversions ---");
        
        // Array to List
        String[] array = {"A", "B", "C", "D"};
        List<String> listFromArray = Arrays.asList(array);
        System.out.println("Array to List: " + listFromArray);
        
        // List to Array
        List<String> list = new ArrayList<>(Arrays.asList("X", "Y", "Z"));
        String[] arrayFromList = list.toArray(new String[0]);
        System.out.println("List to Array: " + Arrays.toString(arrayFromList));
        
        // Set to List
        Set<Integer> set = new HashSet<>(Arrays.asList(1, 2, 3, 4, 5));
        List<Integer> listFromSet = new ArrayList<>(set);
        System.out.println("Set to List: " + listFromSet);
        
        // List to Set
        List<Integer> listWithDuplicates = Arrays.asList(1, 2, 2, 3, 3, 3, 4);
        Set<Integer> setFromList = new HashSet<>(listWithDuplicates);
        System.out.println("List with duplicates: " + listWithDuplicates);
        System.out.println("List to Set (duplicates removed): " + setFromList);
        
        // Map to List of keys/values
        Map<String, Integer> map = new HashMap<>();
        map.put("One", 1);
        map.put("Two", 2);
        map.put("Three", 3);
        
        List<String> keys = new ArrayList<>(map.keySet());
        List<Integer> values = new ArrayList<>(map.values());
        
        System.out.println("\nMap keys to List: " + keys);
        System.out.println("Map values to List: " + values);
        
        // Stream conversions
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        
        List<Integer> evenNumbers = numbers.stream()
            .filter(n -> n % 2 == 0)
            .collect(Collectors.toList());
        
        Set<Integer> squaredNumbers = numbers.stream()
            .map(n -> n * n)
            .collect(Collectors.toSet());
        
        System.out.println("\nOriginal numbers: " + numbers);
        System.out.println("Even numbers (stream): " + evenNumbers);
        System.out.println("Squared numbers (stream to set): " + squaredNumbers);
        
        System.out.println();
    }
}

// Person class implementing Comparable
class Person implements Comparable<Person> {
    private String name;
    private int age;
    
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    public String getName() { return name; }
    public int getAge() { return age; }
    
    @Override
    public int compareTo(Person other) {
        return Integer.compare(this.age, other.age);
    }
    
    @Override
    public String toString() {
        return String.format("%s (%d)", name, age);
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Person person = (Person) obj;
        return age == person.age && Objects.equals(name, person.name);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(name, age);
    }
}
