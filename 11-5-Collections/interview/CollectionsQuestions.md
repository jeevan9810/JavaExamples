# Collections Framework Interview Questions

## Basic Questions

### 1. What is the Java Collections Framework?
The Java Collections Framework is a unified architecture for representing and manipulating collections. Key components:
- **Interfaces**: Abstract data types (List, Set, Map, Queue)
- **Implementations**: Concrete classes (ArrayList, HashSet, HashMap, etc.)
- **Algorithms**: Utility methods (sorting, searching, shuffling)
- **Benefits**: Reusability, interoperability, performance, reduced effort

### 2. What are the main interfaces in the Collections Framework?
**Collection Interface**: Root interface for most collection types
- **List Interface**: Ordered collections with duplicates
- **Set Interface**: Unordered collections without duplicates
- **Queue Interface**: FIFO collections
- **Map Interface**: Key-value pairs (extends from different hierarchy)

### 3. What is the difference between List and Set?
**List**:
- Ordered collection
- Allows duplicate elements
- Index-based access
- Examples: ArrayList, LinkedList, Vector

**Set**:
- Unordered collection (except LinkedHashSet)
- No duplicate elements
- No index-based access
- Examples: HashSet, TreeSet, LinkedHashSet

### 4. What is the difference between ArrayList and LinkedList?
**ArrayList**:
- Dynamic array implementation
- Fast random access (O(1))
- Slow insertion/deletion in middle (O(n))
- Better memory locality
- Default capacity 10

**LinkedList**:
- Doubly-linked list implementation
- Slow random access (O(n))
- Fast insertion/deletion (O(1))
- More memory overhead
- Implements Queue interface

### 5. What is the difference between HashMap and Hashtable?
**HashMap**:
- Non-synchronized
- Allows null key and null values
- Iterator is fail-fast
- Better performance
- Introduced in Java 1.2

**Hashtable**:
- Synchronized
- Doesn't allow null key or values
- Enumerator is not fail-fast
- Legacy class
- Introduced in Java 1.0

## Intermediate Questions

### 6. What is the difference between HashMap and TreeMap?
**HashMap**:
- Hash table implementation
- Unordered (no guaranteed order)
- O(1) average time complexity
- Allows null key and values
- Better performance

**TreeMap**:
- Red-black tree implementation
- Sorted by natural order or comparator
- O(log n) time complexity
- Doesn't allow null key (but allows null values)
- Maintains sorted order

### 7. What is the difference between HashSet and TreeSet?
**HashSet**:
- Hash table implementation
- Unordered
- O(1) average time complexity
- Allows null element
- Better performance

**TreeSet**:
- Red-black tree implementation
- Sorted by natural order or comparator
- O(log n) time complexity
- Doesn't allow null element
- Maintains sorted order

### 8. What is the difference between Iterator and ListIterator?
**Iterator**:
- Unidirectional traversal
- Can only remove elements
- Works with all Collection types
- Basic operations: hasNext(), next(), remove()

**ListIterator**:
- Bidirectional traversal
- Can add, remove, and modify elements
- Works only with List types
- Additional operations: hasPrevious(), previous(), add(), set()

### 9. What is a fail-fast iterator?
A fail-fast iterator immediately throws ConcurrentModificationException if the collection is modified structurally after the iterator is created (except through the iterator's own remove method). This provides immediate feedback rather than unpredictable behavior.

### 10. What is the difference between Comparable and Comparator?
**Comparable**:
- Natural ordering interface
- Implemented by the class itself
- Single sorting sequence
- Method: compareTo(T obj)
- Used with Collections.sort(list)

**Comparator**:
- Custom ordering interface
- Separate implementation
- Multiple sorting sequences
- Method: compare(T obj1, T obj2)
- Used with Collections.sort(list, comparator)

## Advanced Questions

### 11. What is the difference between synchronized and concurrent collections?
**Synchronized Collections**:
- Thread-safe via synchronization
- Lock entire collection for operations
- Poor performance under high contention
- Created via Collections.synchronizedXxx()
- Iterator must be manually synchronized

**Concurrent Collections**:
- Thread-safe via fine-grained locking
- Lock only portions of collection
- Better performance under high contention
- Separate classes (ConcurrentHashMap, etc.)
- Iterator doesn't require synchronization

### 12. What is the difference between HashMap and ConcurrentHashMap?
**HashMap**:
- Not thread-safe
- No synchronization overhead
- Better performance in single-threaded
- Iterator is fail-fast
- Allows null key and values

**ConcurrentHashMap**:
- Thread-safe
- Fine-grained locking (segment-based)
- Better performance in multi-threaded
- Iterator is weakly consistent
- Doesn't allow null key or values

### 13. What is the difference between ArrayDeque and LinkedList?
**ArrayDeque**:
- Array-based deque implementation
- Better performance for stack/queue operations
- No capacity constraints
- Not thread-safe
- More memory efficient

**LinkedList**:
- Doubly-linked list implementation
- Implements both List and Deque interfaces
- Better for frequent insertions/deletions
- More memory overhead
- Not thread-safe

### 14. What is the difference between CopyOnWriteArrayList and ArrayList?
**ArrayList**:
- Not thread-safe
- Fast modifications
- Iterator is fail-fast
- Better performance for single-threaded
- Standard array operations

**CopyOnWriteArrayList**:
- Thread-safe
- Creates new array on modifications
- Iterator is snapshot-based
- Better for read-heavy workloads
- Higher memory usage

### 15. What is the difference between IdentityHashMap and HashMap?
**HashMap**:
- Uses equals() and hashCode() for comparison
- Standard Map implementation
- Better for most use cases
- Follows Map contract

**IdentityHashMap**:
- Uses == (reference equality) for comparison
- Special use cases (object graph traversal)
- Better for maintaining object identity
- Doesn't follow standard Map contract

## Practical Questions

### 16. How do you sort a List?
```java
// Natural ordering
List<String> list = Arrays.asList("B", "A", "C");
Collections.sort(list);

// Reverse ordering
Collections.sort(list, Collections.reverseOrder());

// Custom comparator
Collections.sort(list, new Comparator<String>() {
    @Override
    public int compare(String s1, String s2) {
        return s1.compareToIgnoreCase(s2);
    }
});

// Using lambda (Java 8+)
list.sort(Comparator.comparing(String::length));

// Using streams
List<String> sorted = list.stream()
    .sorted()
    .collect(Collectors.toList());
```

### 17. How do you remove duplicates from a List?
```java
// Using Set
List<String> listWithDuplicates = Arrays.asList("A", "B", "A", "C", "B");
Set<String> uniqueSet = new HashSet<>(listWithDuplicates);
List<String> uniqueList = new ArrayList<>(uniqueSet);

// Using LinkedHashSet to maintain order
Set<String> orderedUniqueSet = new LinkedHashSet<>(listWithDuplicates);
List<String> orderedUniqueList = new ArrayList<>(orderedUniqueSet);

// Using streams
List<String> streamUnique = listWithDuplicates.stream()
    .distinct()
    .collect(Collectors.toList());

// Manual removal
Iterator<String> iterator = listWithDuplicates.iterator();
Set<String> seen = new HashSet<>();
while (iterator.hasNext()) {
    String item = iterator.next();
    if (!seen.add(item)) {
        iterator.remove();
    }
}
```

### 18. How do you convert between different collection types?
```java
// Array to List
String[] array = {"A", "B", "C"};
List<String> list = Arrays.asList(array); // Fixed-size
List<String> mutableList = new ArrayList<>(Arrays.asList(array)); // Mutable

// List to Array
String[] arrayFromList = list.toArray(new String[0]);

// List to Set
Set<String> set = new HashSet<>(list);

// Set to List
List<String> listFromSet = new ArrayList<>(set);

// Map keys to List
Map<String, Integer> map = new HashMap<>();
List<String> keyList = new ArrayList<>(map.keySet());

// Map values to List
List<Integer> valueList = new ArrayList<>(map.values());
```

### 19. How do you iterate over a Map?
```java
Map<String, Integer> map = new HashMap<>();
map.put("A", 1);
map.put("B", 2);
map.put("C", 3);

// Using keySet
for (String key : map.keySet()) {
    Integer value = map.get(key);
    System.out.println(key + " = " + value);
}

// Using entrySet (more efficient)
for (Map.Entry<String, Integer> entry : map.entrySet()) {
    String key = entry.getKey();
    Integer value = entry.getValue();
    System.out.println(key + " = " + value);
}

// Using forEach (Java 8+)
map.forEach((key, value) -> System.out.println(key + " = " + value));

// Using streams
map.entrySet().stream()
    .forEach(entry -> System.out.println(entry.getKey() + " = " + entry.getValue()));
```

### 20. How do you create a thread-safe collection?
```java
// Synchronized wrapper
List<String> synchronizedList = Collections.synchronizedList(new ArrayList<>());

// Must synchronize when iterating
synchronized (synchronizedList) {
    for (String item : synchronizedList) {
        // Process item
    }
}

// Concurrent collections
List<String> concurrentList = new CopyOnWriteArrayList<>();
Set<String> concurrentSet = new ConcurrentSkipListSet<>();
Map<String, Integer> concurrentMap = new ConcurrentHashMap<>();
Queue<String> concurrentQueue = new ConcurrentLinkedQueue<>();
BlockingQueue<String> blockingQueue = new ArrayBlockingQueue<>(10);

// Immutable collections
List<String> immutableList = Collections.unmodifiableList(new ArrayList<>());
Set<String> immutableSet = Collections.unmodifiableSet(new HashSet<>());
Map<String, Integer> immutableMap = Collections.unmodifiableMap(new HashMap<>());
```

### 21. How do you use custom sorting with Collections?
```java
class Person {
    String name;
    int age;
    
    // Constructor and getters
}

// Sort by age
List<Person> people = Arrays.asList(
    new Person("Alice", 25),
    new Person("Bob", 30),
    new Person("Charlie", 20)
);

// Using Comparator
people.sort(new Comparator<Person>() {
    @Override
    public int compare(Person p1, Person p2) {
        return Integer.compare(p1.getAge(), p2.getAge());
    }
});

// Using lambda
people.sort(Comparator.comparing(Person::getAge));

// Multiple criteria
people.sort(Comparator
    .comparing(Person::getAge)
    .thenComparing(Person::getName));

// Reverse order
people.sort(Comparator.comparing(Person::getAge).reversed());
```

### 22. How do you use the Stream API with collections?
```java
List<String> words = Arrays.asList("apple", "banana", "cherry", "date");

// Filter and map
List<String> filtered = words.stream()
    .filter(word -> word.length() > 5)
    .map(String::toUpperCase)
    .collect(Collectors.toList());

// Reduce operation
Optional<String> longest = words.stream()
    .reduce((w1, w2) -> w1.length() > w2.length() ? w1 : w2);

// Grouping
Map<Integer, List<String>> byLength = words.stream()
    .collect(Collectors.groupingBy(String::length));

// Partitioning
Map<Boolean, List<String>> partitioned = words.stream()
    .collect(Collectors.partitioningBy(word -> word.startsWith("a")));

// Custom collector
String joined = words.stream()
    .collect(Collectors.joining(", ", "[", "]"));
```

### 23. How do you implement a custom collection?
```java
public class MyList<E> implements List<E> {
    private Object[] elements;
    private int size;
    
    public MyList() {
        this(10);
    }
    
    public MyList(int capacity) {
        elements = new Object[capacity];
        size = 0;
    }
    
    @Override
    public boolean add(E element) {
        ensureCapacity();
        elements[size++] = element;
        return true;
    }
    
    @Override
    public E get(int index) {
        if (index >= size) {
            throw new IndexOutOfBoundsException();
        }
        return (E) elements[index];
    }
    
    @Override
    public int size() {
        return size;
    }
    
    private void ensureCapacity() {
        if (size >= elements.length) {
            elements = Arrays.copyOf(elements, elements.length * 2);
        }
    }
    
    // Implement other required methods...
}
```

### 24. How do you handle null values in collections?
```java
// Filter nulls
List<String> listWithNulls = Arrays.asList("A", null, "B", null, "C");
List<String> withoutNulls = listWithNulls.stream()
    .filter(Objects::nonNull)
    .collect(Collectors.toList());

// Handle nulls in comparators
Comparator<String> nullSafeComparator = Comparator.nullsFirst(String::compareTo);
listWithNulls.sort(nullSafeComparator);

// Null-safe operations
Optional<String> firstNonNull = listWithNulls.stream()
    .filter(Objects::nonNull)
    .findFirst();

// Default values
String value = Optional.ofNullable(map.get("key"))
    .orElse("default");
```

### 25. How do you optimize collection performance?
```java
// Pre-size collections
List<String> list = new ArrayList<>(1000); // Avoids resizing

// Choose appropriate collection type
// ArrayList for random access
// LinkedList for frequent insertions/deletions
// HashSet for fast lookups
// TreeMap for sorted data

// Use primitive collections (third-party libraries)
// Trove, HPPC, fastutil for primitive collections

// Batch operations
List<String> largeList = new ArrayList<>();
largeList.addAll(otherList); // Better than individual adds

// Use streams for parallel processing
List<String> result = largeList.parallelStream()
    .filter(s -> s.length() > 5)
    .collect(Collectors.toList());

// Avoid unnecessary boxing
IntStream.of(1, 2, 3, 4, 5) // Better than List<Integer>
    .filter(i -> i % 2 == 0)
    .toArray();
```

## Performance Questions

### 26. What is the time complexity of common collection operations?
**ArrayList**:
- Add (end): O(1) amortized
- Add (index): O(n)
- Get (index): O(1)
- Remove (index): O(n)
- Contains: O(n)

**LinkedList**:
- Add (end): O(1)
- Add (index): O(n)
- Get (index): O(n)
- Remove (index): O(n)
- Contains: O(n)

**HashSet**:
- Add: O(1) average
- Remove: O(1) average
- Contains: O(1) average

**HashMap**:
- Put: O(1) average
- Get: O(1) average
- Remove: O(1) average

**TreeSet/TreeMap**:
- Add/Put: O(log n)
- Get: O(log n)
- Remove: O(log n)

### 27. How do you choose the right collection type?
**Use ArrayList when**:
- Random access is frequent
- Collection size is known or predictable
- Insertions/deletions are rare

**Use LinkedList when**:
- Frequent insertions/deletions
- Implementing queue/stack
- Memory overhead is acceptable

**Use HashSet when**:
- Fast lookups are needed
- Order doesn't matter
- No duplicates required

**Use TreeSet when**:
- Sorted order is needed
- Range queries are needed
- No duplicates required

**Use HashMap when**:
- Key-value mapping is needed
- Fast lookups are required
- Order doesn't matter

**Use TreeMap when**:
- Sorted keys are needed
- Range queries are needed
- Key-value mapping required

### 28. What are the best practices for using collections?
**Initialize with proper capacity**: Avoid frequent resizing
**Choose appropriate type**: Based on usage patterns
**Use interfaces**: Program to interfaces, not implementations
**Handle nulls**: Be explicit about null handling
**Use generics**: Ensure type safety
**Consider thread safety**: Use appropriate concurrent collections
**Use streams**: For complex data processing
**Avoid premature optimization**: Profile first

### 29. What is the difference between fail-fast and fail-safe iterators?
**Fail-fast iterators**:
- Throw ConcurrentModificationException immediately
- Detect structural modifications
- Default behavior for most collections
- Better performance but less robust

**Fail-safe iterators**:
- Work on snapshot of collection
- Don't throw exceptions on modifications
- Used by concurrent collections
- More robust but potentially stale data

### 30. How do you implement equals() and hashCode() for collection classes?
```java
public class Person {
    private String name;
    private int age;
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        Person person = (Person) obj;
        return age == person.age && 
               Objects.equals(name, person.name);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(name, age);
    }
}

// Important for collections that use these methods
Set<Person> people = new HashSet<>();
// equals() and hashCode() must be consistent
```

## Real-World Scenarios

### 31. How would you implement a cache using collections?
```java
public class SimpleCache<K, V> {
    private final Map<K, V> cache;
    private final int maxSize;
    
    public SimpleCache(int maxSize) {
        this.maxSize = maxSize;
        this.cache = new LinkedHashMap<K, V>(maxSize, 0.75f, true) {
            @Override
            protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
                return size() > maxSize;
            }
        };
    }
    
    public void put(K key, V value) {
        cache.put(key, value);
    }
    
    public V get(K key) {
        return cache.get(key);
    }
    
    public void remove(K key) {
        cache.remove(key);
    }
    
    public int size() {
        return cache.size();
    }
}
```

### 32. How would you implement a priority queue?
```java
public class TaskPriorityQueue {
    private final PriorityQueue<Task> queue;
    
    public TaskPriorityQueue() {
        this.queue = new PriorityQueue<>(Comparator
            .comparing(Task::getPriority)
            .thenComparing(Task::getTimestamp));
    }
    
    public void addTask(Task task) {
        queue.offer(task);
    }
    
    public Task getNextTask() {
        return queue.poll();
    }
    
    public boolean isEmpty() {
        return queue.isEmpty();
    }
    
    public int size() {
        return queue.size();
    }
}

class Task {
    private String description;
    private int priority; // Lower number = higher priority
    private long timestamp;
    
    // Getters and constructor
}
```

### 33. How would you implement a multimap?
```java
public class MultiMap<K, V> {
    private final Map<K, List<V>> map = new HashMap<>();
    
    public void put(K key, V value) {
        map.computeIfAbsent(key, k -> new ArrayList<>()).add(value);
    }
    
    public List<V> get(K key) {
        return map.getOrDefault(key, Collections.emptyList());
    }
    
    public void remove(K key, V value) {
        List<V> values = map.get(key);
        if (values != null) {
            values.remove(value);
            if (values.isEmpty()) {
                map.remove(key);
            }
        }
    }
    
    public boolean containsKey(K key) {
        return map.containsKey(key);
    }
    
    public Set<K> keySet() {
        return map.keySet();
    }
}
```

### 34. How would you implement a circular buffer?
```java
public class CircularBuffer<T> {
    private final T[] buffer;
    private int head = 0;
    private int tail = 0;
    private int size = 0;
    
    @SuppressWarnings("unchecked")
    public CircularBuffer(int capacity) {
        this.buffer = (T[]) new Object[capacity];
    }
    
    public boolean add(T item) {
        if (isFull()) {
            return false;
        }
        
        buffer[tail] = item;
        tail = (tail + 1) % buffer.length;
        size++;
        return true;
    }
    
    public T remove() {
        if (isEmpty()) {
            return null;
        }
        
        T item = buffer[head];
        buffer[head] = null;
        head = (head + 1) % buffer.length;
        size--;
        return item;
    }
    
    public boolean isFull() {
        return size == buffer.length;
    }
    
    public boolean isEmpty() {
        return size == 0;
    }
    
    public int size() {
        return size;
    }
}
```

### 35. How would you implement a frequency counter?
```java
public class FrequencyCounter {
    public static Map<String, Integer> countFrequency(List<String> items) {
        Map<String, Integer> frequencyMap = new HashMap<>();
        
        for (String item : items) {
            frequencyMap.merge(item, 1, Integer::sum);
        }
        
        return frequencyMap;
    }
    
    public static Map<String, Integer> countFrequencySorted(List<String> items) {
        Map<String, Integer> frequencyMap = countFrequency(items);
        
        return frequencyMap.entrySet().stream()
            .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
            .collect(Collectors.toMap(
                Map.Entry::getKey,
                Map.Entry::getValue,
                (e1, e2) -> e1,
                LinkedHashMap::new
            ));
    }
    
    public static List<String> getTopN(List<String> items, int n) {
        return countFrequencySorted(items).entrySet().stream()
            .limit(n)
            .map(Map.Entry::getKey)
            .collect(Collectors.toList());
    }
}
```

## Summary

The Java Collections Framework is essential for effective Java programming. Key areas to master:
- **Collection Types**: List, Set, Map, Queue interfaces and implementations
- **Performance**: Time complexity of operations
- **Thread Safety**: Synchronized vs concurrent collections
- **Generics**: Type safety and wildcards
- **Iterators**: Different iterator types and behaviors
- **Algorithms**: Sorting, searching, and utility methods
- **Stream API**: Modern collection processing
- **Custom Implementations**: Creating specialized collections

Understanding collections is crucial for:
- Data structure selection
- Performance optimization
- Memory management
- Thread safety
- Code maintainability
- Algorithm implementation

Mastering the Collections Framework enables writing efficient, maintainable, and robust Java applications.
