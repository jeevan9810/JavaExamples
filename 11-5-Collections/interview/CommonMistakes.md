# Common Mistakes with Collections Framework

## 1. Using Wrong Collection Type

### Mistake
```java
// Using LinkedList for random access
List<Integer> numbers = new LinkedList<>();
for (int i = 0; i < 10000; i++) {
    numbers.add(i);
}

// Inefficient random access
for (int i = 0; i < 1000; i++) {
    int value = numbers.get(5000); // O(n) operation!
}
```

### Problem
Using LinkedList for frequent random access operations results in poor performance due to O(n) access time.

### Solution
```java
// Use ArrayList for random access
List<Integer> numbers = new ArrayList<>();
for (int i = 0; i < 10000; i++) {
    numbers.add(i);
}

// Efficient random access
for (int i = 0; i < 1000; i++) {
    int value = numbers.get(5000); // O(1) operation
}

// Use LinkedList only for frequent insertions/deletions
List<Integer> insertionList = new LinkedList<>();
```

### Best Practice
Choose ArrayList for random access and LinkedList for frequent insertions/deletions.

## 2. Not Initializing Collections with Proper Capacity

### Mistake
```java
// Using default capacity
List<String> list = new ArrayList<>();
for (int i = 0; i < 100000; i++) {
    list.add("Item " + i); // Multiple resizes!
}
```

### Problem
Not initializing with proper capacity causes multiple resizes, affecting performance.

### Solution
```java
// Initialize with expected capacity
List<String> list = new ArrayList<>(100000);
for (int i = 0; i < 100000; i++) {
    list.add("Item " + i); // No resizes needed
}

// For Maps
Map<String, Integer> map = new HashMap<>(1000);
```

### Best Practice
Always initialize collections with expected capacity when size is known.

## 3. Using Raw Types Instead of Generics

### Mistake
```java
// Raw type - loses type safety
List list = new ArrayList();
list.add("String");
list.add(123); // Mixing types
list.add(new Object());

// Requires casting and can cause ClassCastException
String item = (String) list.get(0); // OK
Integer number = (Integer) list.get(1); // OK
String invalid = (String) list.get(2); // ClassCastException!
```

### Problem
Raw types lose compile-time type safety and can cause runtime exceptions.

### Solution
```java
// Generic type - type safe
List<String> list = new ArrayList<>();
list.add("String");
// list.add(123); // Compile-time error!
// list.add(new Object()); // Compile-time error!

// No casting needed
String item = list.get(0); // Safe
```

### Best Practice
Always use generic types for collections to ensure type safety.

## 4. Modifying Collection While Iterating

### Mistake
```java
List<String> list = new ArrayList<>(Arrays.asList("A", "B", "C", "D"));

// ConcurrentModificationException
for (String item : list) {
    if (item.equals("B")) {
        list.remove(item); // Throws exception!
    }
}
```

### Problem
Modifying collection while using enhanced for loop causes ConcurrentModificationException.

### Solution
```java
// Use Iterator
Iterator<String> iterator = list.iterator();
while (iterator.hasNext()) {
    String item = iterator.next();
    if (item.equals("B")) {
        iterator.remove(); // Safe removal
    }
}

// Or use removeIf (Java 8+)
list.removeIf(item -> item.equals("B"));

// Or create new list
List<String> filtered = list.stream()
    .filter(item -> !item.equals("B"))
    .collect(Collectors.toList());
```

### Best Practice
Use Iterator.remove() or removeIf() to safely remove elements during iteration.

## 5. Not Synchronizing Access to Synchronized Collections

### Mistake
```java
List<String> synchronizedList = Collections.synchronizedList(new ArrayList<>());

// Not synchronized iteration - can cause ConcurrentModificationException
for (String item : synchronizedList) {
    System.out.println(item); // Not thread-safe!
}
```

### Problem
Even synchronized collections require manual synchronization for iteration.

### Solution
```java
List<String> synchronizedList = Collections.synchronizedList(new ArrayList<>());

// Synchronized iteration
synchronized (synchronizedList) {
    for (String item : synchronizedList) {
        System.out.println(item); // Thread-safe
    }
}

// Or use concurrent collections
List<String> concurrentList = new CopyOnWriteArrayList<>();
for (String item : concurrentList) {
    System.out.println(item); // Thread-safe without synchronization
}
```

### Best Practice
Always synchronize on synchronized collections when iterating, or use concurrent collections.

## 6. Using Wrong Map Implementation

### Mistake
```java
// Using HashMap when sorted order is needed
Map<String, Integer> scores = new HashMap<>();
scores.put("Alice", 95);
scores.put("Bob", 87);
scores.put("Charlie", 92);

// Expecting sorted order
for (Map.Entry<String, Integer> entry : scores.entrySet()) {
    System.out.println(entry.getKey() + ": " + entry.getValue());
}
// Output order is unpredictable!
```

### Problem
HashMap doesn't maintain any order, leading to unpredictable iteration order.

### Solution
```java
// Use TreeMap for sorted order
Map<String, Integer> sortedScores = new TreeMap<>();
sortedScores.put("Alice", 95);
sortedScores.put("Bob", 87);
sortedScores.put("Charlie", 92);

// Always sorted by key
for (Map.Entry<String, Integer> entry : sortedScores.entrySet()) {
    System.out.println(entry.getKey() + ": " + entry.getValue());
}

// Or use LinkedHashMap for insertion order
Map<String, Integer> insertionOrderScores = new LinkedHashMap<>();
```

### Best Practice
Choose TreeMap for sorted order, LinkedHashMap for insertion order, HashMap for unordered.

## 7. Not Handling Null Values Properly

### Mistake
```java
Map<String, Integer> map = new HashMap<>();
map.put("Alice", 95);
map.put("Bob", null);
map.put(null, 87);

// NullPointerException
int aliceScore = map.get("Alice") + 5; // OK
int bobScore = map.get("Bob") + 5; // NullPointerException!
```

### Problem
Not handling null values can cause NullPointerException.

### Solution
```java
// Use Optional or null checks
Optional<Integer> bobScoreOpt = Optional.ofNullable(map.get("Bob"));
int bobScore = bobScoreOpt.orElse(0) + 5;

// Or use getOrDefault
int bobScore = map.getOrDefault("Bob", 0) + 5;

// Or use computeIfAbsent
int bobScore = map.computeIfAbsent("Bob", k -> 0) + 5;

// For TreeMap, null keys are not allowed
Map<String, Integer> treeMap = new TreeMap<>();
// treeMap.put(null, 87); // NullPointerException!
```

### Best Practice
Always handle null values explicitly using Optional, getOrDefault, or null checks.

## 8. Inefficient Collection Conversions

### Mistake
```java
// Inefficient conversion
Set<String> set = new HashSet<>();
List<String> list = new ArrayList<>();
for (String item : set) {
    list.add(item); // Unnecessary iteration
}
```

### Problem
Manual iteration for collection conversion is inefficient and verbose.

### Solution
```java
// Efficient conversion
Set<String> set = new HashSet<>();
List<String> list = new ArrayList<>(set); // Direct conversion

// Or using streams
List<String> streamList = set.stream()
    .collect(Collectors.toList());

// For Map to List conversion
Map<String, Integer> map = new HashMap<>();
List<String> keyList = new ArrayList<>(map.keySet());
List<Integer> valueList = new ArrayList<>(map.values());
```

### Best Practice
Use constructor-based conversion or streams for efficient collection transformations.

## 9. Not Using Appropriate Collection Methods

### Mistake
```java
// Manual check and add
Set<String> set = new HashSet<>();
if (!set.contains("item")) {
    set.add("item");
}

// Manual null check
String value = map.get("key");
if (value == null) {
    value = "default";
    map.put("key", value);
}
```

### Problem
Not using built-in collection methods leads to verbose and less efficient code.

### Solution
```java
// Use add method (Set already handles duplicates)
Set<String> set = new HashSet<>();
set.add("item"); // Automatically handles duplicates

// Use getOrDefault
String value = map.getOrDefault("key", "default");

// Use putIfAbsent
map.putIfAbsent("key", "default");

// Use computeIfAbsent
value = map.computeIfAbsent("key", k -> "default");

// Use merge
map.merge("key", 1, Integer::sum);
```

### Best Practice
Use appropriate collection methods like putIfAbsent, getOrDefault, and merge.

## 10. Creating Unnecessary Intermediate Collections

### Mistake
```java
// Unnecessary intermediate collection
List<String> filtered = new ArrayList<>();
for (String item : originalList) {
    if (item.length() > 5) {
        filtered.add(item);
    }
}

List<String> upperCase = new ArrayList<>();
for (String item : filtered) {
    upperCase.add(item.toUpperCase());
}
```

### Problem
Creating intermediate collections is inefficient and uses extra memory.

### Solution
```java
// Use streams for efficient processing
List<String> result = originalList.stream()
    .filter(item -> item.length() > 5)
    .map(String::toUpperCase)
    .collect(Collectors.toList());

// Or process in-place
originalList.removeIf(item -> item.length() <= 5);
originalList.replaceAll(String::toUpperCase);
```

### Best Practice
Use streams or in-place operations to avoid unnecessary intermediate collections.

## 11. Not Considering Memory Usage

### Mistake
```java
// Storing too many objects in memory
List<String> allLines = new ArrayList<>();
try (BufferedReader reader = new BufferedReader(new FileReader("large.txt"))) {
    String line;
    while ((line = reader.readLine()) != null) {
        allLines.add(line); // Can cause OutOfMemoryError!
    }
}
```

### Problem
Loading large datasets entirely into memory can cause OutOfMemoryError.

### Solution
```java
// Process line by line
try (BufferedReader reader = new BufferedReader(new FileReader("large.txt"))) {
    String line;
    while ((line = reader.readLine()) != null) {
        processLine(line); // Process immediately
    }
}

// Or use streams with lazy processing
Files.lines(Paths.get("large.txt"))
    .filter(line -> line.contains("keyword"))
    .forEach(this::processLine);
```

### Best Practice
Process large datasets incrementally rather than loading everything into memory.

## 12. Using Wrong Queue Implementation

### Mistake
```java
// Using ArrayList as a queue
List<String> queue = new ArrayList<>();
queue.add("First");
queue.add("Second");
queue.add("Third");

// Inefficient queue operations
String first = queue.get(0);
queue.remove(0); // O(n) operation!
```

### Problem
Using ArrayList as a queue results in O(n) removal operations.

### Solution
```java
// Use proper Queue implementation
Queue<String> queue = new LinkedList<>();
queue.offer("First");
queue.offer("Second");
queue.offer("Third");

// Efficient queue operations
String first = queue.poll(); // O(1) operation

// Or use ArrayDeque for better performance
Queue<String> arrayDeque = new ArrayDeque<>();
arrayDeque.offer("First");
String firstItem = arrayDeque.poll(); // O(1) operation
```

### Best Practice
Use LinkedList or ArrayDeque for queue operations, not ArrayList.

## 13. Not Understanding equals() and hashCode() Contract

### Mistake
```java
class Person {
    String name;
    int age;
    
    // Only equals() implemented
    @Override
    public boolean equals(Object obj) {
        // Implementation...
    }
    
    // hashCode() not implemented!
}

// Problem with HashSet
Set<Person> people = new HashSet<>();
Person person1 = new Person("Alice", 25);
Person person2 = new Person("Alice", 25);

people.add(person1);
boolean contains = people.contains(person2); // Might return false!
```

### Problem
Not implementing hashCode() when equals() is overridden breaks the contract.

### Solution
```java
class Person {
    String name;
    int age;
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        Person person = (Person) obj;
        return age == person.age && Objects.equals(name, person.name);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(name, age); // Must be consistent with equals()
    }
}
```

### Best Practice
Always implement both equals() and hashCode() consistently when using objects in collections.

## 14. Using Collections.synchronized() Unnecessarily

### Mistake
```java
// Unnecessary synchronization in single-threaded context
List<String> list = Collections.synchronizedList(new ArrayList<>());
list.add("item1");
list.add("item2");

// Synchronization overhead for no benefit
String item = list.get(0);
```

### Problem
Using synchronized collections in single-threaded context adds unnecessary overhead.

### Solution
```java
// Use regular collections in single-threaded context
List<String> list = new ArrayList<>();
list.add("item1");
list.add("item2");

String item = list.get(0); // No synchronization overhead

// Use concurrent collections only for multi-threading
List<String> concurrentList = new CopyOnWriteArrayList<>();
```

### Best Practice
Use regular collections for single-threaded code, synchronized/concurrent only for multi-threading.

## 15. Not Considering Autoboxing Overhead

### Mistake
```java
// Excessive autoboxing
List<Integer> numbers = new ArrayList<>();
for (int i = 0; i < 1000000; i++) {
    numbers.add(i); // Each int is boxed to Integer
}

int sum = 0;
for (Integer num : numbers) {
    sum += num; // Each Integer is unboxed to int
}
```

### Problem
Excessive autoboxing/unboxing creates performance overhead and memory pressure.

### Solution
```java
// Use primitive collections (third-party libraries)
// Or minimize autoboxing
int[] primitiveArray = new int[1000000];
for (int i = 0; i < primitiveArray.length; i++) {
    primitiveArray[i] = i;
}

// Or use streams with primitive types
int sum = IntStream.range(0, 1000000).sum();

// If you must use collections, be aware of the cost
List<Integer> numbers = new ArrayList<>();
for (int i = 0; i < 1000; i++) { // Smaller dataset
    numbers.add(i);
}
```

### Best Practice
Use primitive arrays or streams for large numeric datasets to avoid autoboxing overhead.

## Prevention Strategies

### Code Review Checklist
- [ ] Appropriate collection type chosen
- [ ] Collections initialized with proper capacity
- [ ] Generic types used instead of raw types
- [ ] Safe iteration practices used
- [ ] Thread safety considered
- [ ] Null values handled properly
- [ ] Efficient conversion methods used
- [ ] Built-in collection methods utilized
- [ ] Memory usage considered
- [ ] Proper queue implementations used
- [ ] equals() and hashCode() implemented correctly
- [ ] Synchronization used only when needed
- [ ] Autoboxing overhead considered

### Development Best Practices
1. **Choose Right Collection**: Based on access patterns and requirements
2. **Initialize Properly**: Set initial capacity when size is known
3. **Use Generics**: Ensure type safety
4. **Handle Nulls**: Explicit null handling
5. **Thread Safety**: Use appropriate concurrent collections
6. **Memory Awareness**: Consider memory usage for large datasets
7. **Performance**: Profile before optimizing
8. **API Usage**: Use appropriate collection methods

### Testing Strategies
1. **Performance Testing**: Test with realistic data sizes
2. **Thread Safety Testing**: Test concurrent access
3. **Memory Testing**: Test with large datasets
4. **Edge Cases**: Test with null values and empty collections
5. **Correctness Testing**: Verify collection behavior

### Refactoring Guidelines
1. **Replace Raw Types**: Add generic type parameters
2. **Optimize Capacity**: Add proper initialization
3. **Fix Iteration**: Use safe iteration practices
4. **Improve Performance**: Use appropriate collection types
5. **Add Null Handling**: Explicit null value management

By avoiding these common mistakes and following best practices, you can create efficient, maintainable, and robust collection-based code in Java.
