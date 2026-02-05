/**
 * AdvancedCollections - Advanced Java Collections Framework concepts
 * 
 * This program demonstrates:
 * - Concurrent collections (ConcurrentHashMap, CopyOnWriteArrayList)
 * - WeakHashMap and identity-based collections
 * - Custom collections and implementations
 * - Performance considerations
 * - Collection algorithms and patterns
 * - NavigableSet and NavigableMap
 * - Multi-valued maps
 * - Primitive collections (optional)
 */

import java.util.*;
import java.util.concurrent.*;
import java.util.stream.*;

public class AdvancedCollections {
    
    public static void main(String[] args) {
        System.out.println("=== Advanced Collections Framework ===\n");
        
        // Demonstrate concurrent collections
        demonstrateConcurrentCollections();
        
        // Demonstrate weak references
        demonstrateWeakReferences();
        
        // Demonstrate navigable collections
        demonstrateNavigableCollections();
        
        // Demonstrate multi-valued maps
        demonstrateMultiValuedMaps();
        
        // Demonstrate collection algorithms
        demonstrateCollectionAlgorithms();
        
        // Demonstrate performance considerations
        demonstratePerformanceConsiderations();
        
        // Demonstrate custom collections
        demonstrateCustomCollections();
        
        // Demonstrate collection patterns
        demonstrateCollectionPatterns();
        
        System.out.println("Advanced collections demonstration completed!");
    }
    
    // Demonstrate concurrent collections
    private static void demonstrateConcurrentCollections() {
        System.out.println("--- Concurrent Collections ---");
        
        // ConcurrentHashMap
        ConcurrentHashMap<String, Integer> concurrentMap = new ConcurrentHashMap<>();
        concurrentMap.put("Key1", 100);
        concurrentMap.put("Key2", 200);
        concurrentMap.put("Key3", 300);
        
        // Atomic operations
        concurrentMap.putIfAbsent("Key4", 400);
        concurrentMap.replace("Key2", 200, 250);
        concurrentMap.remove("Key3", 300);
        
        System.out.println("ConcurrentHashMap: " + concurrentMap);
        System.out.println("Get Key2: " + concurrentMap.get("Key2"));
        
        // Compute operations
        concurrentMap.compute("Key5", (key, value) -> value == null ? 500 : value + 100);
        concurrentMap.computeIfPresent("Key1", (key, value) -> value + 50);
        
        System.out.println("After compute operations: " + concurrentMap);
        
        // Merge operation
        concurrentMap.merge("Key2", 100, (oldValue, newValue) -> oldValue + newValue);
        System.out.println("After merge: " + concurrentMap);
        
        // CopyOnWriteArrayList
        CopyOnWriteArrayList<String> copyOnWriteList = new CopyOnWriteArrayList<>();
        copyOnWriteList.add("Item1");
        copyOnWriteList.add("Item2");
        copyOnWriteList.add("Item3");
        
        System.out.println("\nCopyOnWriteArrayList: " + copyOnWriteList);
        
        // Safe iteration during modification
        Thread modifierThread = new Thread(() -> {
            try {
                Thread.sleep(100);
                copyOnWriteList.add("Item4");
                copyOnWriteList.add("Item5");
                System.out.println("Modified list: " + copyOnWriteList);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        
        Thread iteratorThread = new Thread(() -> {
            try {
                Thread.sleep(50);
                System.out.println("Iterating list:");
                for (String item : copyOnWriteList) {
                    System.out.println("  " + item);
                    Thread.sleep(50);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        
        iteratorThread.start();
        modifierThread.start();
        
        try {
            iteratorThread.join();
            modifierThread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        // ConcurrentLinkedQueue
        ConcurrentLinkedQueue<String> concurrentQueue = new ConcurrentLinkedQueue<>();
        concurrentQueue.offer("Queue1");
        concurrentQueue.offer("Queue2");
        concurrentQueue.offer("Queue3");
        
        System.out.println("\nConcurrentLinkedQueue: " + concurrentQueue);
        System.out.println("Poll: " + concurrentQueue.poll());
        System.out.println("After poll: " + concurrentQueue);
        
        System.out.println();
    }
    
    // Demonstrate weak references
    private static void demonstrateWeakReferences() {
        System.out.println("--- Weak References ---");
        
        // WeakHashMap
        WeakHashMap<String, String> weakMap = new WeakHashMap<>();
        
        // Strong references
        String key1 = new String("Strong Key");
        String key2 = new String("Weak Key");
        
        weakMap.put(key1, "Strong Value");
        weakMap.put(key2, "Weak Value");
        
        System.out.println("WeakHashMap before GC: " + weakMap);
        System.out.println("Size: " + weakMap.size());
        
        // Remove strong reference to key2
        key2 = null;
        
        // Suggest garbage collection
        System.gc();
        System.runFinalization();
        
        try {
            Thread.sleep(100); // Give GC time to work
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        System.out.println("WeakHashMap after GC: " + weakMap);
        System.out.println("Size: " + weakMap.size());
        System.out.println("Weak key was garbage collected");
        
        // IdentityHashMap
        IdentityHashMap<String, String> identityMap = new IdentityHashMap<>();
        String keyA = new String("Key");
        String keyB = new String("Key");
        
        identityMap.put(keyA, "Value A");
        identityMap.put(keyB, "Value B");
        
        System.out.println("\nIdentityHashMap: " + identityMap);
        System.out.println("keyA == keyB: " + (keyA == keyB));
        System.out.println("keyA.equals(keyB): " + keyA.equals(keyB));
        System.out.println("Both keys stored separately due to identity comparison");
        
        System.out.println();
    }
    
    // Demonstrate navigable collections
    private static void demonstrateNavigableCollections() {
        System.out.println("--- Navigable Collections ---");
        
        // NavigableSet (TreeSet)
        NavigableSet<Integer> navigableSet = new TreeSet<>();
        navigableSet.addAll(Arrays.asList(10, 20, 30, 40, 50));
        
        System.out.println("NavigableSet: " + navigableSet);
        System.out.println("Lower than 30: " + navigableSet.lower(30));
        System.out.println("Floor of 30: " + navigableSet.floor(30));
        System.out.println("Ceiling of 30: " + navigableSet.ceiling(30));
        System.out.println("Higher than 30: " + navigableSet.higher(30));
        
        System.out.println("Head set (< 30): " + navigableSet.headSet(30));
        System.out.println("Tail set (>= 30): " + navigableSet.tailSet(30));
        System.out.println("Sub set (20-40): " + navigableSet.subSet(20, true, 40, true));
        
        // NavigableMap (TreeMap)
        NavigableMap<String, Integer> navigableMap = new TreeMap<>();
        navigableMap.put("Apple", 10);
        navigableMap.put("Banana", 20);
        navigableMap.put("Cherry", 30);
        navigableMap.put("Date", 40);
        navigableMap.put("Elderberry", 50);
        
        System.out.println("\nNavigableMap: " + navigableMap);
        System.out.println("Lower key than 'Cherry': " + navigableMap.lowerKey("Cherry"));
        System.out.println("Floor key of 'Cherry': " + navigableMap.floorKey("Cherry"));
        System.out.println("Ceiling key of 'Cherry': " + navigableMap.ceilingKey("Cherry"));
        System.out.println("Higher key than 'Cherry': " + navigableMap.higherKey("Cherry"));
        
        System.out.println("Head map (< 'Cherry'): " + navigableMap.headMap("Cherry"));
        System.out.println("Tail map (>= 'Cherry'): " + navigableMap.tailMap("Cherry"));
        
        // Descending views
        System.out.println("Descending set: " + navigableSet.descendingSet());
        System.out.println("Descending map: " + navigableMap.descendingMap());
        
        System.out.println();
    }
    
    // Demonstrate multi-valued maps
    private static void demonstrateMultiValuedMaps() {
        System.out.println("--- Multi-Valued Maps ---");
        
        // Using Map<List<V>> approach
        Map<String, List<String>> multiMap = new HashMap<>();
        
        // Add values
        multiMap.computeIfAbsent("Fruits", k -> new ArrayList<>()).add("Apple");
        multiMap.computeIfAbsent("Fruits", k -> new ArrayList<>()).add("Banana");
        multiMap.computeIfAbsent("Fruits", k -> new ArrayList<>()).add("Orange");
        
        multiMap.computeIfAbsent("Colors", k -> new ArrayList<>()).add("Red");
        multiMap.computeIfAbsent("Colors", k -> new ArrayList<>()).add("Blue");
        multiMap.computeIfAbsent("Colors", k -> new ArrayList<>()).add("Green");
        
        System.out.println("Multi-valued map: " + multiMap);
        
        // Get all values for a key
        List<String> fruits = multiMap.getOrDefault("Fruits", Collections.emptyList());
        System.out.println("Fruits: " + fruits);
        
        // Remove specific value
        multiMap.getOrDefault("Fruits", new ArrayList<>()).remove("Banana");
        System.out.println("After removing Banana: " + multiMap.get("Fruits"));
        
        // Custom multi-map implementation
        MultiValuedMap<String, Integer> customMultiMap = new MultiValuedMap<>();
        customMultiMap.put("Scores", 100);
        customMultiMap.put("Scores", 95);
        customMultiMap.put("Scores", 88);
        customMultiMap.put("Scores", 92);
        
        System.out.println("\nCustom multi-map: " + customMultiMap);
        System.out.println("All scores: " + customMultiMap.get("Scores"));
        System.out.println("Score count: " + customMultiMap.valueCount("Scores"));
        
        System.out.println();
    }
    
    // Demonstrate collection algorithms
    private static void demonstrateCollectionAlgorithms() {
        System.out.println("--- Collection Algorithms ---");
        
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        
        // Partition
        Map<Boolean, List<Integer>> partitioned = numbers.stream()
            .collect(Collectors.partitioningBy(n -> n % 2 == 0));
        
        System.out.println("Original numbers: " + numbers);
        System.out.println("Partitioned by even/odd: " + partitioned);
        System.out.println("Even numbers: " + partitioned.get(true));
        System.out.println("Odd numbers: " + partitioned.get(false));
        
        // Grouping
        List<String> words = Arrays.asList("apple", "banana", "cherry", "apricot", "blueberry", "avocado");
        Map<Character, List<String>> groupedByFirstLetter = words.stream()
            .collect(Collectors.groupingBy(s -> s.charAt(0)));
        
        System.out.println("\nWords: " + words);
        System.out.println("Grouped by first letter: " + groupedByFirstLetter);
        
        // Finding elements
        Optional<Integer> firstEven = numbers.stream()
            .filter(n -> n % 2 == 0)
            .findFirst();
        
        Optional<Integer> anyMultipleOf3 = numbers.stream()
            .filter(n -> n % 3 == 0)
            .findAny();
        
        System.out.println("\nFirst even number: " + firstEven.orElse(-1));
        System.out.println("Any multiple of 3: " + anyMultipleOf3.orElse(-1));
        
        // Reducing
        int sum = numbers.stream().reduce(0, Integer::sum);
        int product = numbers.stream().reduce(1, (a, b) -> a * b);
        Optional<Integer> max = numbers.stream().reduce(Integer::max);
        
        System.out.println("\nSum: " + sum);
        System.out.println("Product: " + product);
        System.out.println("Maximum: " + max.orElse(-1));
        
        // Custom collector
        String concatenated = words.stream()
            .collect(CustomCollectors.joining(", "));
        System.out.println("\nConcatenated with custom collector: " + concatenated);
        
        System.out.println();
    }
    
    // Demonstrate performance considerations
    private static void demonstratePerformanceConsiderations() {
        System.out.println("--- Performance Considerations ---");
        
        int size = 100000;
        
        // ArrayList vs LinkedList performance
        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();
        
        // Fill lists
        for (int i = 0; i < size; i++) {
            arrayList.add(i);
            linkedList.add(i);
        }
        
        // Random access performance
        long startTime = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            int randomIndex = (int) (Math.random() * size);
            arrayList.get(randomIndex);
        }
        long arrayListTime = System.nanoTime() - startTime;
        
        startTime = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            int randomIndex = (int) (Math.random() * size);
            linkedList.get(randomIndex);
        }
        long linkedListTime = System.nanoTime() - startTime;
        
        System.out.println("Random access (1000 operations):");
        System.out.printf("ArrayList: %d ns%n", arrayListTime);
        System.out.printf("LinkedList: %d ns%n", linkedListTime);
        System.out.printf("ArrayList is %.1fx faster for random access%n", 
                         (double) linkedListTime / arrayListTime);
        
        // Iteration performance
        startTime = System.nanoTime();
        int sum1 = 0;
        for (Integer value : arrayList) {
            sum1 += value;
        }
        long arrayIterationTime = System.nanoTime() - startTime;
        
        startTime = System.nanoTime();
        int sum2 = 0;
        for (Integer value : linkedList) {
            sum2 += value;
        }
        long linkedIterationTime = System.nanoTime() - startTime;
        
        System.out.println("\nIteration performance:");
        System.out.printf("ArrayList: %d ns%n", arrayIterationTime);
        System.out.printf("LinkedList: %d ns%n", linkedIterationTime);
        
        // HashSet vs TreeSet performance
        Set<Integer> hashSet = new HashSet<>();
        Set<Integer> treeSet = new TreeSet<>();
        
        for (int i = 0; i < size; i++) {
            hashSet.add(i);
            treeSet.add(i);
        }
        
        // Lookup performance
        startTime = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            hashSet.contains((int) (Math.random() * size));
        }
        long hashLookupTime = System.nanoTime() - startTime;
        
        startTime = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            treeSet.contains((int) (Math.random() * size));
        }
        long treeLookupTime = System.nanoTime() - startTime;
        
        System.out.println("\nLookup performance (1000 operations):");
        System.out.printf("HashSet: %d ns%n", hashLookupTime);
        System.out.printf("TreeSet: %d ns%n", treeLookupTime);
        
        System.out.println();
    }
    
    // Demonstrate custom collections
    private static void demonstrateCustomCollections() {
        System.out.println("--- Custom Collections ---");
        
        // Custom list implementation
        CustomList<String> customList = new CustomList<>();
        customList.add("First");
        customList.add("Second");
        customList.add("Third");
        
        System.out.println("Custom list: " + customList);
        System.out.println("Size: " + customList.size());
        System.out.println("Get at index 1: " + customList.get(1));
        
        // Custom set implementation
        CustomSet<Integer> customSet = new CustomSet<>();
        customSet.add(10);
        customSet.add(20);
        customSet.add(10); // Duplicate
        customSet.add(30);
        
        System.out.println("\nCustom set: " + customSet);
        System.out.println("Size: " + customSet.size());
        System.out.println("Contains 20: " + customSet.contains(20));
        
        System.out.println();
    }
    
    // Demonstrate collection patterns
    private static void demonstrateCollectionPatterns() {
        System.out.println("--- Collection Patterns ---");
        
        // Builder pattern for collections
        List<String> builtList = CollectionBuilder.<String>newBuilder()
            .add("Item1")
            .add("Item2")
            .add("Item3")
            .filter(s -> s.contains("Item"))
            .sort(String::compareTo)
            .build();
        
        System.out.println("Built list: " + builtList);
        
        // Immutable collection pattern
        ImmutableCollection<String> immutable = new ImmutableCollection.Builder<String>()
            .add("Immutable1")
            .add("Immutable2")
            .add("Immutable3")
            .build();
        
        System.out.println("Immutable collection: " + immutable);
        
        // Try to modify (should fail)
        try {
            immutable.add("Should fail");
        } catch (UnsupportedOperationException e) {
            System.out.println("Correctly prevented modification: " + e.getMessage());
        }
        
        // Lazy collection pattern
        LazyCollection<Integer> lazyCollection = new LazyCollection<>();
        lazyCollection.addSupplier(() -> Arrays.asList(1, 2, 3, 4, 5));
        lazyCollection.addSupplier(() -> Arrays.asList(6, 7, 8, 9, 10));
        
        System.out.println("\nLazy collection size: " + lazyCollection.size());
        System.out.println("Lazy collection: " + lazyCollection.getAll());
        
        // Memoization pattern
        MemoizedCollection<String> memoized = new MemoizedCollection<>();
        System.out.println("\nMemoization demo:");
        System.out.println("First call to expensive operation: " + 
                         memoized.computeIfAbsent("key", () -> expensiveOperation("key")));
        System.out.println("Second call (cached): " + 
                         memoized.computeIfAbsent("key", () -> expensiveOperation("key")));
        
        System.out.println();
    }
    
    // Helper method for expensive operation
    private static String expensiveOperation(String key) {
        System.out.println("  Performing expensive operation for: " + key);
        try {
            Thread.sleep(100); // Simulate expensive operation
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return "Result for " + key;
    }
}

// Custom multi-valued map implementation
class MultiValuedMap<K, V> {
    private final Map<K, List<V>> map = new HashMap<>();
    
    public void put(K key, V value) {
        map.computeIfAbsent(key, k -> new ArrayList<>()).add(value);
    }
    
    public List<V> get(K key) {
        return map.getOrDefault(key, Collections.emptyList());
    }
    
    public int valueCount(K key) {
        return map.getOrDefault(key, Collections.emptyList()).size();
    }
    
    @Override
    public String toString() {
        return map.toString();
    }
}

// Custom list implementation
class CustomList<E> implements List<E> {
    private final List<E> delegate = new ArrayList<>();
    
    @Override
    public boolean add(E e) {
        System.out.println("  CustomList.add: " + e);
        return delegate.add(e);
    }
    
    @Override
    public E get(int index) {
        return delegate.get(index);
    }
    
    @Override
    public int size() {
        return delegate.size();
    }
    
    @Override
    public boolean contains(Object o) {
        return delegate.contains(o);
    }
    
    // Delegate other methods...
    @Override
    public Iterator<E> iterator() {
        return delegate.iterator();
    }
    
    @Override
    public String toString() {
        return delegate.toString();
    }
    
    // Implement other List methods as needed...
    @Override
    public boolean isEmpty() { return delegate.isEmpty(); }
    
    @Override
    public Object[] toArray() { return delegate.toArray(); }
    
    @Override
    public <T> T[] toArray(T[] a) { return delegate.toArray(a); }
    
    @Override
    public boolean remove(Object o) { return delegate.remove(o); }
    
    @Override
    public boolean containsAll(Collection<?> c) { return delegate.containsAll(c); }
    
    @Override
    public boolean addAll(Collection<? extends E> c) { return delegate.addAll(c); }
    
    @Override
    public boolean addAll(int index, Collection<? extends E> c) { return delegate.addAll(index, c); }
    
    @Override
    public boolean removeAll(Collection<?> c) { return delegate.removeAll(c); }
    
    @Override
    public boolean retainAll(Collection<?> c) { return delegate.retainAll(c); }
    
    @Override
    public void clear() { delegate.clear(); }
    
    @Override
    public E set(int index, E element) { return delegate.set(index, element); }
    
    @Override
    public void add(int index, E element) { delegate.add(index, element); }
    
    @Override
    public E remove(int index) { return delegate.remove(index); }
    
    @Override
    public int indexOf(Object o) { return delegate.indexOf(o); }
    
    @Override
    public int lastIndexOf(Object o) { return delegate.lastIndexOf(o); }
    
    @Override
    public ListIterator<E> listIterator() { return delegate.listIterator(); }
    
    @Override
    public ListIterator<E> listIterator(int index) { return delegate.listIterator(index); }
    
    @Override
    public List<E> subList(int fromIndex, int toIndex) { return delegate.subList(fromIndex, toIndex); }
}

// Custom set implementation
class CustomSet<E> implements Set<E> {
    private final Set<E> delegate = new HashSet<>();
    
    @Override
    public boolean add(E e) {
        System.out.println("  CustomSet.add: " + e);
        return delegate.add(e);
    }
    
    @Override
    public boolean contains(Object o) {
        return delegate.contains(o);
    }
    
    @Override
    public int size() {
        return delegate.size();
    }
    
    @Override
    public String toString() {
        return delegate.toString();
    }
    
    // Implement other Set methods...
    @Override
    public Iterator<E> iterator() { return delegate.iterator(); }
    
    @Override
    public Object[] toArray() { return delegate.toArray(); }
    
    @Override
    public <T> T[] toArray(T[] a) { return delegate.toArray(a); }
    
    @Override
    public boolean remove(Object o) { return delegate.remove(o); }
    
    @Override
    public boolean containsAll(Collection<?> c) { return delegate.containsAll(c); }
    
    @Override
    public boolean addAll(Collection<? extends E> c) { return delegate.addAll(c); }
    
    @Override
    public boolean retainAll(Collection<?> c) { return delegate.retainAll(c); }
    
    @Override
    public boolean removeAll(Collection<?> c) { return delegate.removeAll(c); }
    
    @Override
    public void clear() { delegate.clear(); }
    
    @Override
    public boolean isEmpty() { return delegate.isEmpty(); }
}

// Immutable collection
class ImmutableCollection<E> {
    private final List<E> elements;
    
    private ImmutableCollection(List<E> elements) {
        this.elements = Collections.unmodifiableList(new ArrayList<>(elements));
    }
    
    public void add(E element) {
        throw new UnsupportedOperationException("Immutable collection cannot be modified");
    }
    
    public List<E> getElements() {
        return elements;
    }
    
    @Override
    public String toString() {
        return elements.toString();
    }
    
    public static class Builder<E> {
        private final List<E> elements = new ArrayList<>();
        
        public Builder<E> add(E element) {
            elements.add(element);
            return this;
        }
        
        public ImmutableCollection<E> build() {
            return new ImmutableCollection<>(elements);
        }
    }
}

// Lazy collection
class LazyCollection<E> {
    private final List<Supplier<List<E>>> suppliers = new ArrayList<>();
    private List<E> computedElements = null;
    
    public void addSupplier(Supplier<List<E>> supplier) {
        suppliers.add(supplier);
    }
    
    public int size() {
        if (computedElements == null) {
            computeAll();
        }
        return computedElements.size();
    }
    
    public List<E> getAll() {
        if (computedElements == null) {
            computeAll();
        }
        return computedElements;
    }
    
    private void computeAll() {
        computedElements = new ArrayList<>();
        for (Supplier<List<E>> supplier : suppliers) {
            computedElements.addAll(supplier.get());
        }
    }
    
    @Override
    public String toString() {
        return getAll().toString();
    }
}

// Memoized collection
class MemoizedCollection<K, V> {
    private final Map<K, V> cache = new HashMap<>();
    
    public V computeIfAbsent(K key, Function<K, V> mappingFunction) {
        return cache.computeIfAbsent(key, mappingFunction);
    }
}

// Collection builder
class CollectionBuilder<T> {
    private final List<T> elements = new ArrayList<>();
    
    public static <T> CollectionBuilder<T> newBuilder() {
        return new CollectionBuilder<>();
    }
    
    public CollectionBuilder<T> add(T element) {
        elements.add(element);
        return this;
    }
    
    public CollectionBuilder<T> filter(Predicate<T> predicate) {
        elements.removeIf(predicate.negate());
        return this;
    }
    
    public CollectionBuilder<T> sort(Comparator<T> comparator) {
        elements.sort(comparator);
        return this;
    }
    
    public List<T> build() {
        return new ArrayList<>(elements);
    }
}

// Custom collectors
class CustomCollectors {
    public static Collector<String, ?, String> joining(String delimiter) {
        return Collector.of(
            StringBuilder::new,
            (sb, s) -> {
                if (sb.length() > 0) sb.append(delimiter);
                sb.append(s);
            },
            StringBuilder::append,
            StringBuilder::toString
        );
    }
}
