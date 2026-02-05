# Common Mistakes with Generics

## 1. Using Raw Types Instead of Generics

### Mistake
```java
// Using raw type
List list = new ArrayList(); // Raw type
list.add("Hello");
list.add(123); // No type safety
String item = (String) list.get(0); // Unsafe casting
```

### Problem
Loses compile-time type safety, requires casting, runtime errors possible.

### Solution
```java
// Using generic type
List<String> list = new ArrayList<>(); // Generic type
list.add("Hello");
// list.add(123); // Compile error
String item = list.get(0); // No casting needed
```

### Best Practice
Always use generic types instead of raw types.

## 2. Incorrect Generic Array Creation

### Mistake
```java
public class GenericClass<T> {
    public T[] createArray(int size) {
        return new T[size]; // Compile error
    }
}
```

### Problem
Cannot create generic arrays directly due to type erasure.

### Solution
```java
public class GenericClass<T> {
    @SuppressWarnings("unchecked")
    public T[] createArray(int size) {
        return (T[]) new Object[size]; // Cast required
    }
    
    // Better: use Class<T>
    public T[] createArray(Class<T> clazz, int size) {
        return (T[]) java.lang.reflect.Array.newInstance(clazz.getComponentType(), size);
    }
}
```

### Best Practice
Use Class<T> parameter or avoid generic arrays when possible.

## 3. Using instanceof with Generic Types

### Mistake
```java
public <T> boolean checkType(Object obj) {
    if (obj instanceof T) { // Compile error
        return true;
    }
    return false;
}
```

### Problem
Cannot use instanceof with generic type parameters due to type erasure.

### Solution
```java
public <T> boolean checkType(Object obj, Class<T> clazz) {
    return clazz.isInstance(obj); // Use Class.isInstance()
}

// Or use bounded wildcard
public <T> boolean checkType(Object obj) {
    return obj != null && obj.getClass().equals(T.class);
}
```

### Best Practice
Use Class<T>.isInstance() instead of instanceof with generics.

## 4. Incorrect Wildcard Usage

### Mistake
```java
public void process(List<?> list) {
    list.add("item"); // Compile error
    // Cannot add to wildcard list except null
}
```

### Problem
Cannot add elements to collections with wildcard types.

### Solution
```java
// Use generic method
public <T> void process(List<T> list, T item) {
    list.add(item); // OK
}

// Or use helper method with capture
public void process(List<?> list) {
    processHelper(list); // Delegate to generic method
}

private <T> void processHelper(List<T> list) {
    // Can work with list here
}
```

### Best Practice
Understand wildcard limitations and use appropriate patterns.

## 5. Confusing extends and super Wildcards

### Mistake
```java
// Wrong: using super for producer
public void copy(List<? super String> source, List<String> destination) {
    for (String item : source) {
        destination.add(item); // Type safety issue
    }
}
```

### Problem
Using wrong wildcard direction leads to type safety issues.

### Solution
```java
// Correct: PECS principle
public void copy(List<? extends String> source, List<? super String> destination) {
    for (String item : source) {
        destination.add(item); // Type safe
    }
}
```

### Best Practice
Remember PECS: Producer Extends, Consumer Super.

## 6. Generic Static Context Issues

### Mistake
```java
public class GenericClass<T> {
    private static T staticField; // Compile error
    private static T staticMethod() { // Compile error
        return null;
    }
}
```

### Problem
Cannot use type parameters in static contexts.

### Solution
```java
public class GenericClass<T> {
    private static Object staticField; // Use Object or specific type
    private static <U> U staticMethod() { // Separate type parameter
        return null;
    }
}
```

### Best Practice
Use separate type parameters for static methods or specific types.

## 7. Overloading Generic Methods Incorrectly

### Mistake
```java
public <T> void process(List<T> list) {
    process(list); // Calls itself recursively
}

public void process(List<String> list) {
    // Specific implementation
}
```

### Problem
Generic method overloading can cause ambiguity and unexpected behavior.

### Solution
```java
public <T> void processList(List<T> list) {
    // Generic implementation
}

public void processList(List<String> list) {
    // Specific implementation for strings
}

// Use different method names if needed
public <T> void processGeneric(List<T> list) { ... }
public void processStrings(List<String> list) { ... }
```

### Best Practice
Be careful with generic method overloading, use distinct names when needed.

## 8. Type Erasure Misunderstanding

### Mistake
```java
public class GenericClass<T> {
    public void process() {
        if (T instanceof String) { // Wrong assumption
            // T is not available at runtime
        }
    }
}
```

### Problem
Assuming generic type information is available at runtime.

### Solution
```java
public class GenericClass<T> {
    private final Class<T> typeParameter;
    
    public GenericClass(Class<T> typeParameter) {
        this.typeParameter = typeParameter;
    }
    
    public void process(Object obj) {
        if (typeParameter.isInstance(obj)) {
            // Correct type checking
        }
    }
}
```

### Best Practice
Understand type erasure and use Class<T> when runtime type info needed.

## 9. Incorrect Bounded Type Parameters

### Mistake
```java
// Wrong: using extends instead of super for consumer
public <T> void addToList(List<? extends T> list, T item) {
    list.add(item); // Type safety issue
}
```

### Problem
Using wrong bound direction leads to compilation errors or type issues.

### Solution
```java
// Correct: using super for consumer
public <T> void addToList(List<? super T> list, T item) {
    list.add(item); // Type safe
}
```

### Best Practice
Carefully consider extends vs super based on usage pattern.

## 10. Generic Exception Issues

### Mistake
```java
try {
    // Some code
} catch (GenericException<T> e) { // T cannot be resolved
    // Cannot access T here
}
```

### Problem
Cannot use generic type parameters in catch blocks.

### Solution
```java
try {
    // Some code
} catch (GenericException<?> e) { // Use wildcard
    // Handle exception
}

// Or use specific type
catch (GenericException<String> e) {
    String message = e.getMessage();
}
```

### Best Practice
Use wildcard or specific types in exception handling.

## 11. Diamond Operator Misuse

### Mistake
```java
// Before Java 7 style
Map<String, List<Integer>> map = new HashMap<String, List<Integer>>();

// Still using explicit types with diamond
Map<String, List<Integer>> map = new HashMap<>(); // Good
List<String> list = new ArrayList<>(); // Good
```

### Problem
Not taking advantage of type inference when possible.

### Solution
```java
// Use diamond operator when types are clear
Map<String, List<Integer>> map = new HashMap<>();
List<String> list = new ArrayList<>();

// Use var for local variables (Java 10+)
var map = new HashMap<String, List<Integer>>();
var list = new ArrayList<String>();
```

### Best Practice
Use type inference features to reduce verbosity.

## 12. Multiple Bound Issues

### Mistake
```java
// Wrong order of bounds
class MyClass<T extends Comparable<T> & Number> { // Compile error
    // Number doesn't extend Comparable<T>
}
```

### Problem
Incorrect bound order or incompatible bounds.

### Solution
```java
// Correct: check bound compatibility
class MyClass<T extends Number & Comparable<T>> { // OK if bounds compatible
    // Implementation
}
```

### Best Practice
Ensure bounds are compatible and in correct order.

## 13. Generic Method Return Type Issues

### Mistake
```java
public <T> T createList() {
    return new ArrayList<T>(); // Compile error
}
```

### Problem
Cannot instantiate generic types directly.

### Solution
```java
public <T> List<T> createList() {
    return new ArrayList<T>(); // OK for List<T>
}

// Or use factory method
public <T> T createInstance(Class<T> clazz) {
    try {
        return clazz.newInstance();
    } catch (Exception e) {
        throw new RuntimeException(e);
    }
}
```

### Best Practice
Return appropriate generic types or use factory patterns.

## 14. Ignoring Warnings Improperly

### Mistake
```java
@SuppressWarnings("unchecked")
public <T> T[] createArray(int size) {
    return (T[]) new Object[size]; // Suppressing without understanding
}
```

### Problem
Suppressing warnings without proper justification.

### Solution
```java
@SuppressWarnings("unchecked")
public <T> T[] createArray(Class<T> clazz, int size) {
    // Document why suppression is needed
    return (T[]) java.lang.reflect.Array.newInstance(clazz.getComponentType(), size);
}
```

### Best Practice
Only suppress warnings when necessary and document the reason.

## 15. Generic Collection Initialization Issues

### Mistake
```java
// Cannot create array of generic collections
List<String>[] arrayOfLists = new List<String>[10]; // Compile error
```

### Problem
Cannot create arrays of generic types.

### Solution
```java
// Use List of Lists or cast
@SuppressWarnings("unchecked")
List<String>[] arrayOfLists = (List<String>[]) new List<?>[10];

// Better: use List<List<String>>
List<List<String>> listOfLists = new ArrayList<>();
```

### Best Practice
Use collections of collections instead of arrays when possible.

## 16. Type Parameter Naming Confusion

### Mistake
```java
public class MyMap<K, V> {
    public void put(K key, V value) { ... }
    public V get(K key) { ... }
    
    public void process(Map<K, V> map) {
        map.put(key, value); // Confusing parameter names
    }
}
```

### Problem
Using same parameter names for different purposes.

### Solution
```java
public class MyMap<K, V> {
    public void put(K key, V value) { ... }
    public V get(K key) { ... }
    
    public void process(Map<K, V> otherMap) {
        otherMap.put(key, value); // Clear distinction
    }
}
```

### Best Practice
Use clear, descriptive names for type parameters.

## 17. Generic Interface Implementation Issues

### Mistake
```java
class MyClass implements GenericInterface<T> { // Compile error
    // Cannot implement generic interface without specifying type
}
```

### Problem
Cannot implement generic interface without type parameter.

### Solution
```java
class MyClass<T> implements GenericInterface<T> { // Specify type parameter
    // Implementation
}

// Or implement with specific type
class MyClass implements GenericInterface<String> { // Specific type
    // Implementation
}
```

### Best Practice
Specify type parameters when implementing generic interfaces.

## 18. Covariance and Contravariance Confusion

### Mistake
```java
List<String> strings = new ArrayList<>();
List<Object> objects = strings; // Compile error
// Arrays is invariant
```

### Problem
Assuming arrays are covariant like generics.

### Solution
```java
// Use wildcards for covariance
List<? extends Object> objects = strings; // OK
List<? super String> strings = objects; // For contravariance

// Understand arrays are covariant (with runtime check)
String[] stringArray = {"A", "B"};
Object[] objectArray = stringArray; // OK but ArrayStoreException possible
```

### Best Practice
Understand variance rules and use appropriate wildcards.

## 19. Generic Method Type Inference Issues

### Mistake
```java
// Type inference failure
Map<String, List<Integer>> map = GenericUtils.createMap();
// Compiler cannot infer types
```

### Problem
Type inference failing due to complex generic signatures.

### Solution
```java
// Provide explicit types
Map<String, List<Integer>> map = GenericUtils.<String, List<Integer>>createMap();

// Or improve method signature
public static <K, V> Map<K, List<V>> createMap() {
    return new HashMap<>();
}
```

### Best Practice
Help type inference with explicit types when needed.

## 20. Reflection with Generics Issues

### Mistake
```java
public <T> T createGeneric() {
    try {
        return T.class.newInstance(); // Compile error
    } catch (Exception e) {
        // ...
    }
}
```

### Problem
Cannot access type parameter class directly.

### Solution
```java
public <T> T createGeneric(Class<T> clazz) {
    try {
        return clazz.newInstance();
    } catch (Exception e) {
        throw new RuntimeException(e);
    }
}

// Or use type tokens
public <T> T createGeneric(TypeToken<T> token) {
    // Use reflection with type information
}
```

### Best Practice
Pass Class<T> or use type tokens for reflection with generics.

## Prevention Strategies

### Code Review Checklist
- [ ] No raw types used
- [ ] Proper wildcard usage
- [ ] Correct bounds (extends/super)
- [ ] No generic array creation
- [ ] Type parameters not used in static contexts
- [ ] Proper exception handling
- [ ] Type inference used appropriately
- [ ] Warnings suppressed with justification
- [ ] Clear type parameter naming

### Testing Strategies
1. **Type Safety Testing**: Verify compile-time type checking
2. **Runtime Testing**: Test with different types
3. **Boundary Testing**: Test with null values, empty collections
4. **Inheritance Testing**: Test generic behavior with inheritance
5. **Reflection Testing**: Verify type-safe reflection usage

### Development Best Practices
1. **Static Analysis**: Use tools to detect generic issues
2. **Code Reviews**: Focus on generic type usage
3. **Documentation**: Document generic type constraints
4. **Testing**: Comprehensive type testing
5. **Refactoring**: Improve generic designs iteratively

### Refactoring Guidelines
1. **Eliminate Raw Types**: Replace with generic types
2. **Improve Type Safety**: Add proper bounds and wildcards
3. **Simplify Complex Generics**: Break down complex generic structures
4. **Add Type Tokens**: Use tokens for runtime type information
5. **Use Type Inference**: Leverage compiler type inference

By avoiding these common mistakes and following best practices, you can write type-safe, maintainable, and correct generic Java code.
