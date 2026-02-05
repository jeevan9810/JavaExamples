# Arrays Interview Questions

## Basic Questions

### 1. What is an array in Java?
An array is a container object that holds a fixed number of values of a single type. The length of an array is established when the array is created and cannot be changed.

### 2. How do you declare and initialize an array?
```java
// Declaration only
int[] numbers;

// Declaration and initialization
int[] scores = new int[10];
int[] values = {1, 2, 3, 4, 5};

// Anonymous array
int[] array = new int[]{1, 2, 3};
```

### 3. What is the default value of array elements?
- Numeric types: 0 (or 0.0 for floating-point)
- boolean: false
- char: '\u0000'
- Object references: null

### 4. How do you get the length of an array?
Using the `length` property:
```java
int[] array = {1, 2, 3};
int length = array.length; // 3
```

### 5. What is ArrayIndexOutOfBoundsException?
Thrown when trying to access an array element with an illegal index (negative or >= array.length).

## Intermediate Questions

### 6. What is the difference between array and ArrayList?
**Array**:
- Fixed size
- Better performance for primitive types
- Memory efficient
- Can hold primitives

**ArrayList**:
- Dynamic size
- Can grow/shrink
- Only holds objects (requires wrapper classes for primitives)
- More methods available

### 7. How do you copy an array?
```java
// Method 1: Arrays.copyOf()
int[] copy = Arrays.copyOf(original, original.length);

// Method 2: System.arraycopy()
int[] copy = new int[original.length];
System.arraycopy(original, 0, copy, 0, original.length);

// Method 3: clone()
int[] copy = original.clone();

// Method 4: Manual copy
int[] copy = new int[original.length];
for (int i = 0; i < original.length; i++) {
    copy[i] = original[i];
}
```

### 8. What is a jagged array?
A jagged array is an array of arrays where each inner array can have different lengths:
```java
int[][] jagged = {
    {1, 2},
    {3, 4, 5},
    {6, 7, 8, 9}
};
```

### 9. How do you sort an array?
```java
// Using Arrays.sort()
Arrays.sort(array);

// Custom sorting
Arrays.sort(array, Collections.reverseOrder());

// Parallel sorting (Java 8+)
Arrays.parallelSort(array);
```

### 10. What is the time complexity of array operations?
- Access: O(1)
- Search (unsorted): O(n)
- Search (sorted): O(log n) with binary search
- Insertion: O(n)
- Deletion: O(n)
- Sorting: O(n log n) for efficient algorithms

## Advanced Questions

### 11. How do you search in an array?
```java
// Linear search
int index = -1;
for (int i = 0; i < array.length; i++) {
    if (array[i] == target) {
        index = i;
        break;
    }
}

// Binary search (requires sorted array)
int index = Arrays.binarySearch(sortedArray, target);
```

### 12. What is the difference between deep copy and shallow copy?
**Shallow copy**: Copies references, not the actual objects
**Deep copy**: Creates new copies of all objects

```java
// Shallow copy
int[] shallow = original.clone();

// Deep copy for object arrays
Object[] deep = new Object[original.length];
for (int i = 0; i < original.length; i++) {
    deep[i] = cloneObject(original[i]);
}
```

### 13. How do you remove duplicates from an array?
```java
// Using Set
Set<Integer> set = new LinkedHashSet<>(Arrays.asList(array));
int[] unique = set.stream().mapToInt(Integer::intValue).toArray();

// Manual approach
int[] unique = new int[array.length];
int count = 0;
for (int i = 0; i < array.length; i++) {
    boolean found = false;
    for (int j = 0; j < count; j++) {
        if (array[i] == unique[j]) {
            found = true;
            break;
        }
    }
    if (!found) {
        unique[count++] = array[i];
    }
}
```

### 14. What are varargs and how do they relate to arrays?
Varargs (variable arguments) allow methods to accept variable number of arguments:
```java
public void method(int... numbers) {
    // numbers is treated as array
    for (int num : numbers) {
        System.out.println(num);
    }
}

// Usage
method(1, 2, 3);
method(new int[]{1, 2, 3});
```

### 15. How do you convert between arrays and collections?
```java
// Array to List
List<Integer> list = Arrays.asList(array);

// Array to Set
Set<Integer> set = new HashSet<>(Arrays.asList(array));

// List to array
Integer[] array = list.toArray(new Integer[0]);

// Collection to array
String[] array = list.toArray(new String[0]);
```

## Algorithm Questions

### 16. Implement bubble sort for arrays
```java
public static void bubbleSort(int[] array) {
    int n = array.length;
    for (int i = 0; i < n - 1; i++) {
        boolean swapped = false;
        for (int j = 0; j < n - i - 1; j++) {
            if (array[j] > array[j + 1]) {
                int temp = array[j];
                array[j] = array[j + 1];
                array[j + 1] = temp;
                swapped = true;
            }
        }
        if (!swapped) break;
    }
}
```

### 17. Find the maximum element in an array
```java
public static int findMax(int[] array) {
    if (array.length == 0) {
        throw new IllegalArgumentException("Array is empty");
    }
    
    int max = array[0];
    for (int i = 1; i < array.length; i++) {
        if (array[i] > max) {
            max = array[i];
        }
    }
    return max;
}
```

### 18. Reverse an array in place
```java
public static void reverse(int[] array) {
    int left = 0;
    int right = array.length - 1;
    
    while (left < right) {
        int temp = array[left];
        array[left] = array[right];
        array[right] = temp;
        left++;
        right--;
    }
}
```

### 19. Rotate an array by k positions
```java
public static void rotate(int[] array, int k) {
    int n = array.length;
    k = k % n;
    reverse(array, 0, n - 1);
    reverse(array, 0, k - 1);
    reverse(array, k, n - 1);
}

private static void reverse(int[] array, int start, int end) {
    while (start < end) {
        int temp = array[start];
        array[start] = array[end];
        array[end] = temp;
        start++;
        end--;
    }
}
```

### 20. Find the second largest element
```java
public static int findSecondLargest(int[] array) {
    if (array.length < 2) {
        throw new IllegalArgumentException("Array must have at least 2 elements");
    }
    
    int first = Integer.MIN_VALUE;
    int second = Integer.MIN_VALUE;
    
    for (int num : array) {
        if (num > first) {
            second = first;
            first = num;
        } else if (num > second && num != first) {
            second = num;
        }
    }
    
    return second;
}
```

## Multi-dimensional Array Questions

### 21. How do you declare a 2D array?
```java
// Declaration
int[][] matrix;

// Initialization
int[][] matrix = new int[3][4];
int[][] matrix = {
    {1, 2, 3, 4},
    {5, 6, 7, 8},
    {9, 10, 11, 12}
};
```

### 22. How do you iterate over a 2D array?
```java
// Traditional for loop
for (int i = 0; i < matrix.length; i++) {
    for (int j = 0; j < matrix[i].length; j++) {
        System.out.println(matrix[i][j]);
    }
}

// Enhanced for loop
for (int[] row : matrix) {
    for (int element : row) {
        System.out.println(element);
    }
}
```

### 23. Transpose a matrix
```java
public static int[][] transpose(int[][] matrix) {
    int rows = matrix.length;
    int cols = matrix[0].length;
    int[][] result = new int[cols][rows];
    
    for (int i = 0; i < rows; i++) {
        for (int j = 0; j < cols; j++) {
            result[j][i] = matrix[i][j];
        }
    }
    
    return result;
}
```

### 24. Multiply two matrices
```java
public static int[][] multiply(int[][] a, int[][] b) {
    int rowsA = a.length;
    int colsA = a[0].length;
    int colsB = b[0].length;
    
    int[][] result = new int[rowsA][colsB];
    
    for (int i = 0; i < rowsA; i++) {
        for (int j = 0; j < colsB; j++) {
            for (int k = 0; k < colsA; k++) {
                result[i][j] += a[i][k] * b[k][j];
            }
        }
    }
    
    return result;
}
```

### 25. Find diagonal sum of square matrix
```java
public static int diagonalSum(int[][] matrix) {
    int n = matrix.length;
    int sum = 0;
    
    for (int i = 0; i < n; i++) {
        sum += matrix[i][i]; // Main diagonal
        sum += matrix[i][n - 1 - i]; // Anti-diagonal
    }
    
    // If n is odd, center element was counted twice
    if (n % 2 == 1) {
        sum -= matrix[n/2][n/2];
    }
    
    return sum;
}
```

## Java 8+ Questions

### 26. How do you use streams with arrays?
```java
// Create stream from array
IntStream stream = Arrays.stream(array);

// Filter and map
int[] evens = Arrays.stream(array)
                        .filter(n -> n % 2 == 0)
                        .map(n -> n * 2)
                        .toArray();

// Reduce operation
int sum = Arrays.stream(array).reduce(0, Integer::sum);

// Find average
double average = Arrays.stream(array).average().orElse(0);

// Find min/max
int min = Arrays.stream(array).min().orElse(0);
int max = Arrays.stream(array).max().orElse(0);
```

### 27. What are the advantages of parallel array operations?
```java
// Parallel sort
Arrays.parallelSort(array);

// Parallel stream operations
int sum = Arrays.stream(array).parallel().sum();
```

### 28. How do you convert between primitive and object arrays?
```java
// Primitive to object
int[] primitives = {1, 2, 3};
Integer[] objects = Arrays.stream(primitives).boxed().toArray();

// Object to primitive
Integer[] objects = {1, 2, 3};
int[] primitives = Arrays.stream(objects).mapToInt(Integer::intValue).toArray();
```

## Performance Questions

### 29. Which is faster: array access or ArrayList access?
Array access is generally faster because:
- Direct memory access
- No method call overhead
- Better cache locality
- No bounds checking overhead in some cases

### 30. How do you optimize array operations?
- Use enhanced for loop when index not needed
- Cache array.length in local variable
- Use System.arraycopy() for copying
- Consider parallel operations for large arrays
- Use appropriate data structures for the use case

### 31. What is the memory overhead of arrays?
- Primitive arrays: minimal overhead
- Object arrays: reference overhead per element
- Multi-dimensional arrays: additional reference overhead
- Jagged arrays: more flexible but less memory efficient

## Edge Case Questions

### 32. How do you handle null arrays?
```java
public static int sum(int[] array) {
    if (array == null) {
        return 0;
    }
    
    int sum = 0;
    for (int value : array) {
        sum += value;
    }
    return sum;
}
```

### 33. How do you handle empty arrays?
```java
int[] empty = new int[0];
int[] empty = {};

// Check if empty
if (array.length == 0) {
    // Handle empty array
}
```

### 34. What happens when you access array[0] on empty array?
Throws ArrayIndexOutOfBoundsException because there are no valid indices.

### 35. How do you resize an array?
```java
// Create new array and copy elements
int[] newArray = new int[newSize];
System.arraycopy(oldArray, 0, newArray, 0, Math.min(oldArray.length, newSize));

// Or use Arrays.copyOf()
int[] newArray = Arrays.copyOf(oldArray, newSize);
```

## Real-world Scenario Questions

### 36. How would you implement a dynamic array?
```java
public class DynamicArray {
    private int[] array;
    private int size;
    
    public DynamicArray() {
        array = new int[10];
        size = 0;
    }
    
    public void add(int element) {
        if (size == array.length) {
            resize();
        }
        array[size++] = element;
    }
    
    private void resize() {
        int[] newArray = new int[array.length * 2];
        System.arraycopy(array, 0, newArray, 0, size);
        array = newArray;
    }
}
```

### 37. How would you find duplicates in an array?
```java
public static List<Integer> findDuplicates(int[] array) {
    Map<Integer, Integer> frequency = new HashMap<>();
    List<Integer> duplicates = new ArrayList<>();
    
    for (int num : array) {
        frequency.put(num, frequency.getOrDefault(num, 0) + 1);
    }
    
    for (Map.Entry<Integer, Integer> entry : frequency.entrySet()) {
        if (entry.getValue() > 1) {
            duplicates.add(entry.getKey());
        }
    }
    
    return duplicates;
}
```

### 38. How would you implement a circular buffer?
```java
public class CircularBuffer {
    private int[] buffer;
    private int head;
    private int tail;
    private int size;
    private int capacity;
    
    public CircularBuffer(int capacity) {
        this.capacity = capacity;
        buffer = new int[capacity];
        head = 0;
        tail = 0;
        size = 0;
    }
    
    public void add(int element) {
        buffer[tail] = element;
        tail = (tail + 1) % capacity;
        if (size < capacity) {
            size++;
        } else {
            head = (head + 1) % capacity;
        }
    }
}
```

### 39. How would you implement a sparse array?
```java
public class SparseArray {
    private Map<Integer, Integer> data;
    private int defaultValue;
    
    public SparseArray(int size, int defaultValue) {
        this.defaultValue = defaultValue;
        data = new HashMap<>();
    }
    
    public int get(int index) {
        return data.getOrDefault(index, defaultValue);
    }
    
    public void set(int index, int value) {
        if (value == defaultValue) {
            data.remove(index);
        } else {
            data.put(index, value);
        }
    }
}
```

### 40. How would you implement a sliding window maximum?
```java
public static int[] slidingWindowMaximum(int[] array, int k) {
    if (k <= 0 || k > array.length) {
        throw new IllegalArgumentException("Invalid window size");
    }
    
    int[] result = new int[array.length - k + 1];
    Deque<Integer> deque = new ArrayDeque<>();
    
    for (int i = 0; i < array.length; i++) {
        // Remove elements outside window
        while (!deque.isEmpty() && deque.peekFirst() <= i - k) {
            deque.pollFirst();
        }
        
        // Remove elements smaller than current
        while (!deque.isEmpty() && deque.peekLast() <= array[i]) {
            deque.pollLast();
        }
        
        deque.offerLast(i);
        
        if (i >= k - 1) {
            result[i - k + 1] = array[deque.peekFirst()];
        }
    }
    
    return result;
}
```

## Best Practices Questions

### 41. What are the best practices for array programming?
- Use enhanced for loop when index not needed
- Validate array parameters (null check, bounds check)
- Use Arrays utility methods when available
- Consider memory usage for large arrays
- Use appropriate data structures for the use case
- Document array behavior in comments
- Handle edge cases (empty, null, single element)

### 42. When should you use arrays vs other data structures?
**Use arrays when**:
- Size is fixed and known
- Performance is critical
- Working with primitive types
- Need random access

**Use other structures when**:
- Size changes frequently
- Need frequent insertions/deletions
- Need advanced operations (sorting, searching)
- Working with objects

### 43. How do you ensure array immutability?
```java
public final class ImmutableArray {
    private final int[] array;
    
    public ImmutableArray(int[] array) {
        this.array = array.clone(); // Defensive copy
    }
    
    public int get(int index) {
        return array[index];
    }
    
    public int[] toArray() {
        return array.clone(); // Defensive copy
    }
}
```

### 44. What are common array pitfalls?
- Off-by-one errors in loops
- ArrayIndexOutOfBoundsException
- Confusing reference and value equality
- Memory leaks with large arrays
- Performance issues with nested loops
- Incorrect array copying
- Mishandling multi-dimensional arrays

### 45. How do you debug array issues?
- Use Arrays.toString() for visualization
- Use debuggers to inspect array contents
- Add assertions for bounds checking
- Log array operations
- Use unit tests for edge cases
- Profile performance for large arrays

## Summary

Arrays are fundamental to Java programming and understanding them is crucial for:
- Efficient data storage and manipulation
- Algorithm implementation
- Performance optimization
- Memory management
- Problem-solving skills

Master arrays before moving to more complex collections and data structures.
