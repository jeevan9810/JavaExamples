# Collections Framework Interview Questions

## Basic Questions

### 1. What is Java Collections Framework?
Java Collections Framework is a unified architecture for representing and manipulating collections. It provides:
- Interfaces (Collection, List, Set, Map, Queue)
- Implementations (ArrayList, HashSet, HashMap, etc.)
- Algorithms (sorting, searching, shuffling)

**Key benefits**:
- Reduces programming effort
- Increases program speed and quality
- Allows interoperability between unrelated APIs
- Promotes software reuse

### 2. What is difference between Collection and Collections?
**Collection**:
- Interface representing group of objects
- Root interface of collection hierarchy
- Represents data structure

**Collections**:
- Utility class with static methods
- Provides algorithms for collections
- Helper methods (sort, binarySearch, etc.)

### 3. What is difference between List and Set?
**List**:
- Ordered collection
- Allows duplicate elements
- Index-based access
- Examples: ArrayList, LinkedList, Vector

**Set**:
- Unordered collection (except LinkedHashSet)
- No duplicate elements
- No index access
- Examples: HashSet, TreeSet, LinkedHashSet

### 4. What is difference between ArrayList and LinkedList?
**ArrayList**:
- Dynamic array implementation
- Fast random access (O(1))
- Slow insertion/deletion (O(n))
- Better for iteration and random access

**LinkedList**:
- Doubly-linked list implementation
- Slow random access (O(n))
- Fast insertion/deletion (O(1))
- Better for frequent insertions/deletions

### 5. What is difference between HashMap and TreeMap?
**HashMap**:
- Hash table implementation
- Unordered
- O(1) average case for operations
- Allows null key and value
- Better for fast lookups

**TreeMap**:
- Red-black tree implementation
- Sorted by natural order or comparator
- O(log n) for operations
- No null key
- Better for sorted data

## Intermediate Questions

### 6. What is difference between HashMap and Hashtable?
**HashMap**:
- Not synchronized
- Allows null key and value
- Iterator is fail-fast
- Faster performance
- Part of Collections Framework

**Hashtable**:
- Synchronized (thread-safe)
- No null key or value
- Enumeration is not fail-fast
- Slower performance
- Legacy class

### 7. What is difference between Iterator and ListIterator?
**Iterator**:
- Unidirectional (forward only)
- Cannot modify during iteration
- Basic iteration methods

**ListIterator**:
- Bidirectional (forward and backward)
- Can modify during iteration
- Additional methods (hasPrevious, previous, set, add)
- Only for List implementations

### 8. What is fail-fast property?
Fail-fast iterators immediately throw ConcurrentModificationException if collection is modified after iterator creation, except through iterator's own methods.

**Purpose**:
- Detect concurrent modifications
- Prevent unpredictable behavior
- Early failure detection

### 9. What is difference between Comparable and Comparator?
**Comparable**:
- Natural ordering interface
- Implemented by class being compared
- Single sorting criteria
- compareTo() method

**Comparator**:
- External comparison interface
- Separate class for comparison
- Multiple sorting criteria
- compare() method

### 10. What is difference between equals() and hashCode() contract?
**Contract requirements**:
1. If a.equals(b) then a.hashCode() == b.hashCode()
2. If a.equals(b) is false, hashCode() can be different
3. Multiple invocations should return same hash code

**Importance**:
- Required for HashMap and HashSet
- Ensures proper object storage and retrieval

## Advanced Questions

### 11. What is difference between synchronized and concurrent collections?
**Synchronized Collections**:
- Wrapper around regular collections
- Single lock for entire collection
- Poor concurrency
- Created using Collections.synchronizedXxx()

**Concurrent Collections**:
- Designed for concurrent access
- Fine-grained locking
- Better performance
- Part of java.util.concurrent

### 12. What is difference between WeakHashMap and HashMap?
**HashMap**:
- Strong references to keys
- Objects remain in memory
- Standard behavior

**WeakHashMap**:
- Weak references to keys
- Keys garbage collected when no strong references
- Useful for caching
- Entries removed when key is GC'd

### 13. What is difference between ArrayList and Vector?
**ArrayList**:
- Not synchronized
- Faster performance
- Iterator fail-fast
- Preferred in single-threaded environments

**Vector**:
- Synchronized
- Slower performance
- Enumeration not fail-fast
- Legacy class

### 14. What is difference between HashSet and TreeSet?
**HashSet**:
- Hash table implementation
- Unordered
- O(1) operations
- Allows null element
- Better for fast lookups

**TreeSet**:
- Red-black tree implementation
- Sorted order
- O(log n) operations
- No null element
- Better for sorted data

### 15. What is difference between Queue and Deque?
**Queue**:
- FIFO ordering
- Insert at rear, remove from front
- Basic queue operations

**Deque**:
- Double-ended queue
- Insert/remove from both ends
- Extends Queue
- More operations

## Practical Questions

### 16. How do you sort a List?
```java
// Natural ordering
Collections.sort(list);

// Custom comparator
Collections.sort(list, (a, b) -> a.getName().compareTo(b.getName()));

// Java 8+ with Comparator
list.sort(Comparator.comparing(Person::getName));
```

### 17. How do you remove duplicates from List?
```java
// Using Set
List<String> unique = new ArrayList<>(new HashSet<>(listWithDuplicates));

// Using streams (Java 8+)
List<String> unique = listWithDuplicates.stream()
    .distinct()
    .collect(Collectors.toList());

// Using Java 8+ with Set
Set<String> uniqueSet = new LinkedHashSet<>(listWithDuplicates);
```

### 18. How do you convert List to Map?
```java
// Basic conversion
Map<String, Integer> map = new HashMap<>();
for (Person person : personList) {
    map.put(person.getName(), person.getAge());
}

// Using streams (Java 8+)
Map<String, Integer> map = personList.stream()
    .collect(Collectors.toMap(Person::getName, Person::getAge));

// Handling duplicates
Map<String, List<Person>> multiMap = personList.stream()
    .collect(Collectors.groupingBy(Person::getName));
```

### 19. How do you iterate over Map?
```java
// Using entrySet
for (Map.Entry<String, Integer> entry : map.entrySet()) {
    System.out.println(entry.getKey() + " = " + entry.getValue());
}

// Using forEach (Java 8+)
map.forEach((key, value) -> 
    System.out.println(key + " = " + value));

// Using keySet
for (String key : map.keySet()) {
    System.out.println(key + " = " + map.get(key));
}
```

### 20. How do you create immutable collection?
```java
// Using Collections utility
List<String> immutable = Collections.unmodifiableList(new ArrayList<>(mutableList));

// Using Java 9+ factory methods
List<String> immutable = List.of("A", "B", "C");
Set<String> immutableSet = Set.of("A", "B", "C");
Map<String, Integer> immutableMap = Map.of("A", 1, "B", 2);
```

## Java 8+ Questions

### 21. What are default methods in Collection interfaces?
Default methods allow adding new functionality to interfaces without breaking existing implementations:
- Collection.removeIf()
- List.replaceAll()
- List.sort()
- Map.compute(), merge(), etc.

### 22. How do you use streams with collections?
```java
// Filtering
List<String> filtered = list.stream()
    .filter(s -> s.startsWith("A"))
    .collect(Collectors.toList());

// Mapping
List<Integer> lengths = list.stream()
    .map(String::length)
    .collect(Collectors.toList());

// Reducing
Optional<Integer> sum = list.stream()
    .map(Integer::parseInt)
    .reduce(Integer::sum);
```

### 23. What is difference between Collection.stream() and Collection.parallelStream()?
**stream()**:
- Sequential processing
- Single thread
- Predictable order
- Better for small collections

**parallelStream()**:
- Parallel processing
- Multiple threads
- Unpredictable order
- Better for large collections, CPU-intensive operations

### 24. What are Collectors?
Collectors are utility class for accumulating elements into collections:
- Collectors.toList()
- Collectors.toSet()
- Collectors.toMap()
- Collectors.groupingBy()
- Collectors.partitioningBy()

### 25. What is difference between Collections.emptyList() and new ArrayList<>()?
**Collections.emptyList()**:
- Returns shared empty instance
- No memory allocation
- Immutable
- Preferred for empty collections

**new ArrayList<>()**:
- Creates new instance
- Memory allocation
- Mutable
- Not needed for empty collections

## Performance Questions

### 26. When to use ArrayList vs LinkedList?
**Use ArrayList when**:
- Frequent random access
- Frequent iteration
- Few insertions/deletions
- Memory is concern (less overhead)

**Use LinkedList when**:
- Frequent insertions/deletions
- Implementing queues/deques
- Memory not critical
- No random access needed

### 27. What is initial capacity and why is it important?
Initial capacity is the starting size of collection's internal storage.

**Importance**:
- Reduces resizing operations
- Improves performance
- Saves memory allocations
- Predicts final size

### 28. What is difference between fail-fast and fail-safe iterators?
**Fail-fast**:
- Throw ConcurrentModificationException
- Detect modifications during iteration
- Most standard iterators
- Better for debugging

**Fail-safe**:
- Work on snapshot of collection
- Don't throw exceptions
- Concurrent collection iterators
- May not reflect latest changes

### 29. What is time complexity of collection operations?
**ArrayList**:
- get(index): O(1)
- add(element): O(1) amortized
- add(index, element): O(n)
- remove(index): O(n)
- contains(element): O(n)

**LinkedList**:
- get(index): O(n)
- add(element): O(1)
- add(index, element): O(n)
- remove(index): O(n)
- contains(element): O(n)

**HashMap**:
- get(key): O(1) average
- put(key, value): O(1) average
- remove(key): O(1) average
- containsKey(key): O(1) average

### 30. How do you choose the right collection?
**Consider**:
- Need for ordering
- Need for duplicates
- Access patterns (random vs sequential)
- Thread safety requirements
- Performance requirements
- Memory constraints

## Design Pattern Questions

### 31. What is Iterator pattern?
Pattern that provides uniform access to collection elements without exposing internal structure.

### 32. What is Composite pattern in collections?
Pattern that treats individual objects and compositions uniformly (used in GUI frameworks).

### 33. What is Strategy pattern in sorting?
Different sorting strategies implemented via Comparator interface.

### 34. What is Adapter pattern in collections?
Adapting one collection interface to another (e.g., Enumeration to Iterator).

### 35. What is Decorator pattern in collections?
Adding functionality to collections (e.g., synchronized collections).

## Testing Questions

### 36. How do you test collection implementations?
- Test size() methods
- Test add/remove operations
- Test iteration behavior
- Test edge cases (empty, single element)
- Test thread safety if applicable

### 37. What are common collection bugs?
- ConcurrentModificationException
- NullPointerException with null keys
- Infinite loops with circular references
- Memory leaks with strong references
- Performance issues with wrong collection type

## Real-World Scenarios

### 38. How would you implement a cache?
```java
class Cache<K, V> {
    private final Map<K, V> cache = new HashMap<>();
    private final int maxSize;
    
    public Cache(int maxSize) {
        this.maxSize = maxSize;
    }
    
    public V get(K key) {
        return cache.get(key);
    }
    
    public void put(K key, V value) {
        if (cache.size() >= maxSize) {
            cache.clear(); // Simple eviction
        }
        cache.put(key, value);
    }
}
```

### 39. How would you implement a multi-valued map?
```java
class MultiMap<K, V> {
    private final Map<K, List<V>> map = new HashMap<>();
    
    public void put(K key, V value) {
        map.computeIfAbsent(key, k -> new ArrayList<>()).add(value);
    }
    
    public List<V> get(K key) {
        return map.getOrDefault(key, Collections.emptyList());
    }
}
```

### 40. How would you sort custom objects?
```java
// Implement Comparable
class Person implements Comparable<Person> {
    public int compareTo(Person other) {
        return this.name.compareTo(other.name);
    }
}

// Use Comparator
Comparator<Person> byAge = Comparator.comparing(Person::getAge);
Collections.sort(people, byAge);
```

## Summary

Collections Framework is fundamental to Java programming and understanding it thoroughly is essential for:
- Writing efficient and maintainable code
- Choosing appropriate data structures
- Implementing algorithms correctly
- Optimizing performance
- Building robust applications

Mastering collections involves understanding:
- Collection hierarchy and interfaces
- Implementation characteristics
- Performance trade-offs
- Thread safety considerations
- Java 8+ stream API
- Common patterns and best practices
