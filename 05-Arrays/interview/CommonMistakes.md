# Common Mistakes with Arrays

## 1. ArrayIndexOutOfBoundsException

### Mistake
```java
int[] array = {1, 2, 3};
for (int i = 0; i <= array.length; i++) { // Should be i < array.length
    System.out.println(array[i]); // Exception when i = 3
}
```

### Problem
Using `<=` instead of `<` in loop condition causes access to invalid index.

### Solution
```java
for (int i = 0; i < array.length; i++) {
    System.out.println(array[i]);
}

// Or use enhanced for loop
for (int element : array) {
    System.out.println(element);
}
```

### Best Practice
Always use `<` for array bounds and prefer enhanced for loop when index is not needed.

## 2. Confusing Array Length with Index

### Mistake
```java
int[] array = new int[5];
System.out.println(array[5]); // Index 5 doesn't exist (valid: 0-4)
```

### Problem
Confusing array length (number of elements) with maximum valid index (length - 1).

### Solution
```java
int[] array = new int[5];
System.out.println("Length: " + array.length); // 5
System.out.println("Last element: " + array[array.length - 1]); // array[4]
```

### Best Practice
Remember that valid indices are 0 to length-1.

## 3. Not Initializing Array Elements

### Mistake
```java
int[] array = new int[5];
System.out.println(array[0]); // Prints 0 (default value)
```

### Problem
Forgetting to initialize array elements leads to default values (0 for numbers, null for objects).

### Solution
```java
int[] array = new int[5];
Arrays.fill(array, 1); // Fill with default value
// Or initialize during declaration
int[] array = {1, 2, 3, 4, 5};
```

### Best Practice
Always initialize arrays or use Arrays.fill() to set default values.

## 4. Incorrect Array Copying

### Mistake
```java
int[] source = {1, 2, 3};
int[] dest = new int[3];
dest = source; // Copies reference, not contents
```

### Problem
Assignment copies reference, not array contents. Both arrays point to same object.

### Solution
```java
// Method 1: Arrays.copyOf()
int[] dest = Arrays.copyOf(source, source.length);

// Method 2: System.arraycopy()
int[] dest = new int[source.length];
System.arraycopy(source, 0, dest, 0, source.length);

// Method 3: clone()
int[] dest = source.clone();

// Method 4: Manual copy
int[] dest = new int[source.length];
for (int i = 0; i < source.length; i++) {
    dest[i] = source[i];
}
```

### Best Practice
Use Arrays.copyOf() or System.arraycopy() for efficient copying.

## 5. Modifying Array While Iterating

### Mistake
```java
int[] array = {1, 2, 3, 4, 5};
for (int i = 0; i < array.length; i++) {
    if (array[i] == 3) {
        array[i] = 99; // Modifying while iterating
    }
}
```

### Problem
Modifying array while iterating can lead to unexpected behavior, especially with removal.

### Solution
```java
// Store indices to modify
List<Integer> indicesToModify = new ArrayList<>();
for (int i = 0; i < array.length; i++) {
    if (array[i] == 3) {
        indicesToModify.add(i);
    }
}

for (int index : indicesToModify) {
    array[index] = 99;
}

// Or create new array
int[] newArray = new int[array.length];
for (int i = 0; i < array.length; i++) {
    newArray[i] = (array[i] == 3) ? 99 : array[i];
}
array = newArray;
```

### Best Practice
Avoid modifying arrays while iterating. Create new array or store modifications for later.

## 6. Incorrect Multi-dimensional Array Access

### Mistake
```java
int[][] matrix = new int[3][4];
matrix[3][0] = 5; // Row 3 doesn't exist (valid: 0-2)
```

### Problem
Forgetting that multi-dimensional arrays are arrays of arrays.

### Solution
```java
int[][] matrix = new int[3][4];
// Check each dimension
for (int i = 0; i < matrix.length; i++) {
    for (int j = 0; j < matrix[i].length; j++) {
        matrix[i][j] = i * j;
    }
}
```

### Best Practice
Always check bounds for each dimension separately.

## 7. Jagged Array Confusion

### Mistake
```java
int[][] jagged = new int[3][]; // Inner arrays not initialized
jagged[0][0] = 1; // NullPointerException
```

### Problem
Forgetting to initialize inner arrays in jagged arrays.

### Solution
```java
int[][] jagged = new int[3][];
jagged[0] = new int[2];
jagged[1] = new int[3];
jagged[2] = new int[4];

// Or initialize during declaration
int[][] jagged = {
    {1, 2},
    {3, 4, 5},
    {6, 7, 8, 9}
};
```

### Best Practice
Always initialize all dimensions of jagged arrays before accessing.

## 8. Array vs ArrayList Confusion

### Mistake
```java
List<Integer> list = Arrays.asList(1, 2, 3);
list.add(4); // UnsupportedOperationException
```

### Problem
Arrays.asList() returns fixed-size list backed by array.

### Solution
```java
// Create new ArrayList
List<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 3));
list.add(4); // Works

// Or use addAll
List<Integer> list = new ArrayList<>();
list.addAll(Arrays.asList(1, 2, 3));
```

### Best Practice
Use new ArrayList<>(Arrays.asList()) for modifiable lists.

## 9. Incorrect Sorting Approach

### Mistake
```java
int[] array = {3, 1, 4, 1, 5, 9, 2, 6};
Arrays.sort(array); // Sorts ascending only
// Need descending order
```

### Problem
Not knowing how to sort in different orders or with custom criteria.

### Solution
```java
// Descending order
Integer[] boxed = Arrays.stream(array).boxed().toArray(Integer[]::new);
Arrays.sort(boxed, Collections.reverseOrder());
// Unbox back
for (int i = 0; i < boxed.length; i++) {
    array[i] = boxed[i];
}

// Custom comparator
Arrays.sort(array, (a, b) -> Integer.compare(b, a));
```

### Best Practice
Learn Arrays.sort() overloads and comparator usage.

## 10. Memory Inefficiency

### Mistake
```java
// Creating many small arrays
for (int i = 0; i < 1000; i++) {
    int[] temp = new int[1]; // Inefficient
    temp[0] = i;
    process(temp);
}
```

### Problem
Creating many small arrays causes memory overhead and garbage collection.

### Solution
```java
// Reuse array or use primitive
int[] temp = new int[1];
for (int i = 0; i < 1000; i++) {
    temp[0] = i;
    process(temp);
}

// Or process directly
for (int i = 0; i < 1000; i++) {
    process(i);
}
```

### Best Practice
Reuse arrays when possible and avoid unnecessary object creation.

## 11. Null Array Handling

### Mistake
```java
int[] array = null;
int length = array.length; // NullPointerException
```

### Problem
Not checking for null before accessing array properties or methods.

### Solution
```java
int[] array = null;
if (array != null) {
    int length = array.length;
    // Process array
}
```

### Best Practice
Always validate array parameters for null.

## 12. Type Conversion Issues

### Mistake
```java
Object[] objects = {1, 2, 3};
int[] ints = (int[]) objects; // ClassCastException at runtime
```

### Problem
Incorrect casting between object and primitive arrays.

### Solution
```java
Object[] objects = {1, 2, 3};
int[] ints = new int[objects.length];
for (int i = 0; i < objects.length; i++) {
    ints[i] = (Integer) objects[i]; // Safe cast
}

// Or use streams
int[] ints = Arrays.stream(objects)
                    .map(o -> (Integer) o)
                    .mapToInt(Integer::intValue)
                    .toArray();
```

### Best Practice
Be careful with type conversions between primitive and object arrays.

## 13. Inefficient Search

### Mistake
```java
// Linear search on sorted array
int[] sorted = {1, 2, 3, 4, 5};
int target = 4;
for (int i = 0; i < sorted.length; i++) { // O(n)
    if (sorted[i] == target) {
        return i;
    }
}
```

### Problem
Using linear search on sorted array instead of binary search.

### Solution
```java
// Binary search on sorted array
int index = Arrays.binarySearch(sorted, target); // O(log n)
```

### Best Practice
Use binary search for sorted arrays, linear search for unsorted.

## 14. Array Size Confusion

### Mistake
```java
int[] array = new int[Integer.MAX_VALUE]; // OutOfMemoryError
```

### Problem
Attempting to create arrays too large for available memory.

### Solution
```java
// Check available memory
Runtime runtime = Runtime.getRuntime();
long maxMemory = runtime.maxMemory() - runtime.totalMemory() + runtime.freeMemory();
int maxSize = (int) (maxMemory / 4); // Rough estimate

if (maxSize > 0) {
    int[] array = new int[Math.min(maxSize, 1000000)];
}
```

### Best Practice
Consider memory constraints when creating large arrays.

## 15. Enhanced For Loop Limitations

### Mistake
```java
int[] array = {1, 2, 3, 4, 5};
for (int element : array) {
    element = element * 2; // Doesn't modify original array
}
```

### Problem
Enhanced for loop doesn't allow modification of array elements.

### Solution
```java
// Use traditional for loop for modification
for (int i = 0; i < array.length; i++) {
    array[i] = array[i] * 2;
}

// Or create new array
int[] newArray = new int[array.length];
for (int i = 0; i < array.length; i++) {
    newArray[i] = array[i] * 2;
}
```

### Best Practice
Use traditional for loop when you need to modify array elements.

## 16. Incorrect Array Comparison

### Mistake
```java
int[] array1 = {1, 2, 3};
int[] array2 = {1, 2, 3};
if (array1 == array2) { // Compares references, not contents
    System.out.println("Arrays are equal");
}
```

### Problem
Using `==` to compare array contents instead of `Arrays.equals()`.

### Solution
```java
if (Arrays.equals(array1, array2)) {
    System.out.println("Arrays are equal");
}

// For deep comparison of multi-dimensional arrays
if (Arrays.deepEquals(array1, array2)) {
    System.out.println("Arrays are equal");
}
```

### Best Practice
Always use Arrays.equals() or Arrays.deepEquals() for array comparison.

## 17. String Array Issues

### Mistake
```java
String[] names = {"Alice", "Bob", "Charlie"};
if (names[0] == "Alice") { // May not work due to string pooling
    System.out.println("Found Alice");
}
```

### Problem
Using `==` for string comparison instead of `equals()`.

### Solution
```java
if (names[0].equals("Alice")) {
    System.out.println("Found Alice");
}

// Or use equalsIgnoreCase()
if (names[0].equalsIgnoreCase("alice")) {
    System.out.println("Found Alice");
}
```

### Best Practice
Always use equals() for string comparison, consider case-insensitive comparison.

## 18. Array Resizing Issues

### Mistake
```java
int[] array = {1, 2, 3};
array = new int[5]; // Loses original data
```

### Problem
Creating new array without copying existing elements.

### Solution
```java
int[] array = {1, 2, 3};
int[] newArray = new int[5];
System.arraycopy(array, 0, newArray, 0, array.length);
// Or
int[] newArray = Arrays.copyOf(array, 5);
```

### Best Practice
Always copy existing elements when resizing arrays.

## 19. Performance Anti-patterns

### Mistake
```java
// Repeated array.length in loop condition
for (int i = 0; i < array.length; i++) {
    for (int j = 0; j < array.length; j++) { // array.length called repeatedly
        // Process
    }
}
```

### Problem
Calling array.length repeatedly in nested loops.

### Solution
```java
int length = array.length; // Cache the length
for (int i = 0; i < length; i++) {
    for (int j = 0; j < length; j++) {
        // Process
    }
}
```

### Best Practice
Cache array.length in local variable for performance-critical code.

## 20. Concurrent Modification Issues

### Mistake
```java
int[] sharedArray = {1, 2, 3};
// Thread 1
for (int i = 0; i < sharedArray.length; i++) {
    sharedArray[i] = sharedArray[i] * 2;
}
// Thread 2
for (int i = 0; i < sharedArray.length; i++) {
    System.out.println(sharedArray[i]); // May see inconsistent state
}
```

### Problem
Multiple threads modifying array without synchronization.

### Solution
```java
// Use thread-safe collections or synchronization
List<Integer> synchronizedList = Collections.synchronizedList(
    new ArrayList<>(Arrays.asList(1, 2, 3))
);

// Or create copies for each thread
int[] threadLocalCopy = sharedArray.clone();
```

### Best Practice
Use thread-safe data structures for concurrent access.

## Prevention Strategies

### Code Review Checklist
- [ ] Array bounds checked (0 to length-1)
- [ ] Null checks before array access
- [ ] Proper array copying methods used
- [ ] Enhanced for loop used when appropriate
- [ ] Array comparison uses Arrays.equals()
- [ ] String comparison uses equals()
- [ ] Memory constraints considered
- [ ] Performance optimizations applied
- [ ] Thread safety considered

### Testing Strategies
1. **Boundary Testing**: Test with empty, single, and maximum size arrays
2. **Null Testing**: Test behavior with null arrays
3. **Edge Case Testing**: Test first/last element access
4. **Performance Testing**: Measure with large datasets
5. **Concurrent Testing**: Test thread safety if applicable

### Development Best Practices
1. **Use Utility Methods**: Prefer Arrays utility methods
2. **Defensive Programming**: Validate array parameters
3. **Documentation**: Document array behavior and constraints
4. **Error Handling**: Handle ArrayIndexOutOfBoundsException
5. **Memory Awareness**: Consider memory usage patterns

### Refactoring Guidelines
1. **Extract Array Operations**: Move complex array logic to methods
2. **Use Appropriate Data Structures**: Choose arrays vs collections wisely
3. **Immutable Arrays**: Consider immutable array wrappers
4. **Stream Processing**: Use Java 8+ streams for complex operations
5. **Performance Profiling**: Profile array operations in critical paths

### Debugging Techniques
1. **Array Visualization**: Use Arrays.toString() for debugging
2. **Bounds Assertions**: Add assertions for index validation
3. **Step-by-Step Execution**: Use debugger for array operations
4. **Memory Analysis**: Monitor memory usage with large arrays
5. **Logging**: Log array operations for troubleshooting

By avoiding these common mistakes and following best practices, you can write more robust, efficient, and error-free array code in Java.
