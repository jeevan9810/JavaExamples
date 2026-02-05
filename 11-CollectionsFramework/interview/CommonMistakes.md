# Common Mistakes with Collections Framework

## 1. Using Wrong Collection Type

### Mistake
```java
// Using ArrayList when frequent insertions/deletions at beginning
List<String> list = new ArrayList<>();
list.add(0, "new item"); // O(n) operation
```

### Problem
ArrayList has O(n) complexity for insertions at beginning.

### Solution
```java
// Use LinkedList for frequent insertions/deletions
List<String> list = new LinkedList<>();
list.add(0, "new item"); // O(1) operation
```

### Best Practice
Choose collection based on access patterns and performance requirements.

## 2. Not Sizing Collections Initially

### Mistake
```java
List<String> list = new ArrayList<>(); // Default capacity 10
for (int i = 0; i < 10000; i++) {
    list.add("item " + i); // Multiple resizes
}
```

### Problem
Multiple resizes cause performance overhead.

### Solution
```java
List<String> list = new ArrayList<>(10000); // Initial capacity
for (int i = 0; i < 10000; i++) {
    list.add("item " + i); // No resizes
}
```

### Best Practice
Initialize collections with expected size when known.

## 3. Modifying Collection During Iteration

### Mistake
```java
List<String> list = new ArrayList<>(Arrays.asList("A", "B", "C"));
for (String item : list) {
    if (item.equals("B")) {
        list.remove(item); // ConcurrentModificationException
    }
}
```

### Problem
Modifying collection during iteration causes ConcurrentModificationException.

### Solution
```java
// Use Iterator
Iterator<String> iterator = list.iterator();
while (iterator.hasNext()) {
    String item = iterator.next();
    if (item.equals("B")) {
        iterator.remove(); // Safe
    }
}

// Or use removeIf (Java 8+)
list.removeIf(item -> item.equals("B"));
```

### Best Practice
Use Iterator.remove() or removeIf() for safe removal during iteration.

## 4. Using == Instead of equals() for Objects

### Mistake
```java
List<String> list = Arrays.asList("hello", "world");
String search = new String("hello");
boolean found = list.contains(search); // Uses equals() correctly
boolean direct = list.get(0) == search; // Wrong comparison
```

### Problem
Using == compares object references, not content.

### Solution
```java
// Always use equals() for object comparison
boolean found = list.contains(search); // Correct
boolean direct = list.get(0).equals(search); // Correct
```

### Best Practice
Use equals() for object content comparison, == for reference comparison.

## 5. Not Implementing hashCode() with equals()

### Mistake
```java
class Person {
    private String name;
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Person person = (Person) obj;
        return Objects.equals(name, person.name);
    }
    // Missing hashCode() implementation
}
```

### Problem
Violates equals-hashCode contract, breaks HashMap/HashSet.

### Solution
```java
class Person {
    private String name;
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Person person = (Person) obj;
        return Objects.equals(name, person.name);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}
```

### Best Practice
Always implement both equals() and hashCode() together.

## 6. Using Raw Types Instead of Generics

### Mistake
```java
List list = new ArrayList(); // Raw type
list.add("string");
list.add(123); // Mix of types
String item = (String) list.get(0); // Unsafe casting
```

### Problem
Loses type safety, requires casting, runtime errors possible.

### Solution
```java
List<String> list = new ArrayList<>(); // Generic type
list.add("string");
// list.add(123); // Compile error
String item = list.get(0); // No casting needed
```

### Best Practice
Always use generics for type safety.

## 7. Not Understanding ConcurrentModificationException

### Mistake
```java
List<String> list = new ArrayList<>(Arrays.asList("A", "B", "C"));
for (int i = 0; i < list.size(); i++) {
    if (list.get(i).equals("B")) {
        list.remove(i); // ConcurrentModificationException
    }
}
```

### Problem
Index-based removal during iteration causes issues.

### Solution
```java
// Iterate backwards
for (int i = list.size() - 1; i >= 0; i--) {
    if (list.get(i).equals("B")) {
        list.remove(i); // Safe
    }
}
```

### Best Practice
Be careful with index-based removal during iteration.

## 8. Using Wrong Map for Key Requirements

### Mistake
```java
// Need sorted keys but using HashMap
Map<String, Integer> map = new HashMap<>();
map.put("Zebra", 1);
map.put("Apple", 2);
// Keys not sorted
```

### Problem
HashMap doesn't maintain key order.

### Solution
```java
// Use TreeMap for sorted keys
Map<String, Integer> map = new TreeMap<>();
map.put("Zebra", 1);
map.put("Apple", 2);
// Keys automatically sorted
```

### Best Practice
Choose Map implementation based on key requirements.

## 9. Not Considering Null Handling

### Mistake
```java
Map<String, Integer> map = new HashMap<>();
map.put(null, 100); // HashMap allows null key
map.put("key", null); // HashMap allows null value

// TreeMap doesn't allow null key
Map<String, Integer> treeMap = new TreeMap<>();
treeMap.put(null, 100); // NullPointerException
```

### Problem
Different collections have different null policies.

### Solution
```java
// Always check null handling requirements
Map<String, Integer> map = new HashMap<>();
if (key != null) {
    map.put(key, value);
}
```

### Best Practice
Understand null handling policies of different collections.

## 10. Using Collections.synchronized() Incorrectly

### Mistake
```java
List<String> list = Collections.synchronizedList(new ArrayList<>());
// Still not thread-safe for compound operations
if (!list.contains("item")) {
    list.add("item"); // Race condition possible
}
```

### Problem
Synchronized wrapper only protects individual operations.

### Solution
```java
// Use synchronized block for compound operations
synchronized (list) {
    if (!list.contains("item")) {
        list.add("item");
    }
}

// Or use concurrent collections
ConcurrentHashMap<String, Boolean> map = new ConcurrentHashMap<>();
map.putIfAbsent("item", true);
```

### Best Practice
Use concurrent collections or proper synchronization for compound operations.

## 11. Not Understanding Performance Characteristics

### Mistake
```java
// Using LinkedList for random access
LinkedList<Integer> list = new LinkedList<>();
for (int i = 0; i < 10000; i++) {
    list.add(i);
}
// Random access is O(n)
int sum = 0;
for (int i = 0; i < list.size(); i++) {
    sum += list.get(i); // Very slow
}
```

### Problem
LinkedList has O(n) random access.

### Solution
```java
// Use ArrayList for random access
List<Integer> list = new ArrayList<>();
for (int i = 0; i < 10000; i++) {
    list.add(i);
}
// Random access is O(1)
int sum = 0;
for (int i = 0; i < list.size(); i++) {
    sum += list.get(i); // Fast
}
```

### Best Practice
Understand performance characteristics of collection implementations.

## 12. Memory Leaks with Static Collections

### Mistake
```java
public class Cache {
    private static final Map<String, Object> cache = new HashMap<>();
    
    public static void put(String key, Object value) {
        cache.put(key, value); // Never removed
    }
    // Memory leak as cache grows indefinitely
}
```

### Problem
Static collections grow without cleanup.

### Solution
```java
public class Cache {
    private static final Map<String, Object> cache = new HashMap<>();
    private static final int MAX_SIZE = 1000;
    
    public static void put(String key, Object value) {
        if (cache.size() >= MAX_SIZE) {
            cache.clear(); // Simple eviction
        }
        cache.put(key, value);
    }
}
```

### Best Practice
Implement size limits and eviction policies for caches.

## 13. Using Wrong Collection for Thread Safety

### Mistake
```java
// Using ArrayList in multi-threaded environment
List<String> sharedList = new ArrayList<>();
// Thread 1
sharedList.add("item1");
// Thread 2
sharedList.add("item2"); // Not thread-safe
```

### Problem
ArrayList is not thread-safe.

### Solution
```java
// Use thread-safe collections
List<String> sharedList = new CopyOnWriteArrayList<>();
// Or
List<String> sharedList = Collections.synchronizedList(new ArrayList<>());
```

### Best Practice
Use appropriate thread-safe collections for concurrent access.

## 14. Not Understanding Immutable Collections

### Mistake
```java
List<String> immutable = Collections.unmodifiableList(new ArrayList<>());
immutable.add("new item"); // UnsupportedOperationException
```

### Problem
Trying to modify immutable collection.

### Solution
```java
// Create mutable copy for modification
List<String> mutable = new ArrayList<>(immutable);
mutable.add("new item");
// Create new immutable collection
List<String> newImmutable = Collections.unmodifiableList(mutable);
```

### Best Practice
Understand that unmodifiable collections cannot be changed.

## 15. Inefficient Collection Conversions

### Mistake
```java
// Inefficient conversion
Set<String> set = new HashSet<>();
for (String item : list) {
    set.add(item);
}
```

### Problem
Manual conversion is verbose and potentially inefficient.

### Solution
```java
// Efficient conversion
Set<String> set = new HashSet<>(list);
// Or using streams (Java 8+)
Set<String> set = new HashSet<>(list);
```

### Best Practice
Use collection constructors for efficient conversions.

## 16. Not Using Collection Utility Methods

### Mistake
```java
// Manual max finding
List<Integer> numbers = Arrays.asList(1, 5, 3, 9, 2);
int max = numbers.get(0);
for (int i = 1; i < numbers.size(); i++) {
    if (numbers.get(i) > max) {
        max = numbers.get(i);
    }
}
```

### Problem
Reimplementing existing utility methods.

### Solution
```java
// Use Collections utility
int max = Collections.max(numbers);
// Or using streams (Java 8+)
Optional<Integer> max = numbers.stream().max(Integer::compareTo);
```

### Best Practice
Use built-in utility methods for common operations.

## 17. Wrong Comparator Implementation

### Mistake
```java
// Inconsistent comparator
Comparator<String> comparator = (a, b) -> {
    if (a.length() < b.length()) return -1;
    if (a.length() > b.length()) return 1;
    return 0; // Doesn't handle equal lengths properly
};
```

### Problem
Comparator doesn't handle all cases consistently.

### Solution
```java
// Proper comparator implementation
Comparator<String> comparator = Comparator
    .comparingInt(String::length)
    .thenComparing(Comparator.naturalOrder());
```

### Best Practice
Use Comparator.comparing() for consistent implementations.

## 18. Not Understanding Collection Capacity Impact

### Mistake
```java
// Creating large collection without capacity planning
List<String> list = new ArrayList<>(); // Default capacity 10
for (int i = 0; i < 100000; i++) {
    list.add("item " + i); // Multiple resizes
}
```

### Problem
Multiple resizes impact performance and memory.

### Solution
```java
// Plan capacity based on expected size
List<String> list = new ArrayList<>(100000);
for (int i = 0; i < 100000; i++) {
    list.add("item " + i); // No resizes
}
```

### Best Practice
Plan collection capacity based on expected usage.

## 19. Using Wrong Collection for Ordering Requirements

### Mistake
```java
// Need insertion order but using HashSet
Set<String> set = new HashSet<>();
set.add("first");
set.add("second");
set.add("third");
// Order not preserved
```

### Problem
HashSet doesn't preserve insertion order.

### Solution
```java
// Use LinkedHashSet for insertion order
Set<String> set = new LinkedHashSet<>();
set.add("first");
set.add("second");
set.add("third");
// Order preserved
```

### Best Practice
Choose collection based on ordering requirements.

## 20. Not Understanding Stream vs Collection

### Mistake
```java
// Converting to stream unnecessarily
List<String> filtered = list.stream()
    .filter(s -> s.startsWith("A"))
    .collect(Collectors.toList());
// Then immediately using as collection again
for (String item : filtered) {
    // Process items
}
```

### Problem
Unnecessary stream creation and collection conversion.

### Solution
```java
// Use collection directly when possible
for (String item : list) {
    if (item.startsWith("A")) {
        // Process items
    }
}
// Or use stream for terminal operations only
long count = list.stream()
    .filter(s -> s.startsWith("A"))
    .count();
```

### Best Practice
Use streams for complex operations, collections for simple ones.

## Prevention Strategies

### Code Review Checklist
- [ ] Right collection type chosen for use case
- [ ] Initial capacity set when size known
- [ ] Proper iteration patterns used
- [ ] equals() and hashCode() implemented together
- [ ] Generics used for type safety
- [ ] Thread safety considered
- [ ] Performance characteristics understood
- [ ] Null handling requirements checked
- [ ] Utility methods used when available
- [ ] Immutable collections used appropriately

### Testing Strategies
1. **Performance Testing**: Measure operation times
2. **Memory Testing**: Check for memory leaks
3. **Concurrency Testing**: Test thread safety
4. **Edge Case Testing**: Empty, single element, large collections
5. **Type Safety Testing**: Verify generic usage

### Development Best Practices
1. **Static Analysis**: Use tools to detect collection issues
2. **Code Reviews**: Focus on collection usage patterns
3. **Documentation**: Document collection choices and constraints
4. **Profiling**: Measure collection performance
5. **Unit Testing**: Test collection operations thoroughly

### Refactoring Guidelines
1. **Replace Inefficient Collections**: Switch to better implementations
2. **Add Capacity Planning**: Initialize with proper capacity
3. **Improve Iteration**: Use proper iteration patterns
4. **Add Type Safety**: Introduce generics
5. **Optimize Algorithms**: Use built-in utility methods

By avoiding these common mistakes and following best practices, you can write efficient, maintainable, and correct collection-based Java code.
