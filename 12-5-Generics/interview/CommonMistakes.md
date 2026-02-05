# Common Mistakes with Generics

## 1. Using Raw Types Instead of Generic Types

### Mistake
```java
// Using raw types - loses type safety
List list = new ArrayList();
list.add("Hello");
list.add(123);
list.add(new Object());

// Requires casting and can cause ClassCastException
String str = (String) list.get(0); // OK
Integer num = (Integer) list.get(1); // OK
Object obj = list.get(2); // OK
String invalid = (String) list.get(2); // ClassCastException at runtime!
```

### Problem
Raw types lose compile-time type safety and can cause runtime ClassCastException.

### Solution
```java
// Use generic types for type safety
List<String> stringList = new ArrayList<>();
stringList.add("Hello");
// stringList.add(123); // Compile-time error!

List<Integer> integerList = new ArrayList<>();
integerList.add(123);
// integerList.add("Hello"); // Compile-time error!

// No casting needed
String str = stringList.get(0); // Safe
Integer num = integerList.get(0); // Safe
```

### Best Practice
Always use generic types instead of raw types to maintain type safety.

## 2. Not Understanding Type Erasure

### Mistake
```java
public class GenericBox<T> {
    private T item;
    
    // Trying to use T in static context
    private static T staticItem; // Compile error!
    
    // Trying to create generic array
    public T[] createArray(int size) {
        return new T[size]; // Compile error!
    }
    
    // Trying to use instanceof with generics
    public boolean isStringBox(GenericBox<String> box) {
        return box instanceof GenericBox<String>; // Compile error!
    }
}
```

### Problem
Not understanding type erasure limitations leads to compilation errors.

### Solution
```java
public class GenericBox<T> {
    private T item;
    
    // Use Class object for type-specific operations
    private final Class<T> type;
    
    public GenericBox(Class<T> type) {
        this.type = type;
    }
    
    // Create array using reflection
    @SuppressWarnings("unchecked")
    public T[] createArray(int size) {
        return (T[]) java.lang.reflect.Array.newInstance(type, size);
    }
    
    // Use wildcard for instanceof
    public boolean isBox(Object obj) {
        return obj instanceof GenericBox<?>;
    }
}
```

### Best Practice
Understand type erasure limitations and use appropriate workarounds.

## 3. Misusing Wildcards

### Mistake
```java
// Using wrong wildcard type
public void processList(List<? extends Number> list) {
    list.add(123); // Compile error! Can't add to extends wildcard
    Number num = list.get(0); // OK - can read
}

public void addToList(List<? super Integer> list) {
    list.add(123); // OK - can add
    Number num = list.get(0); // Compile error! Can't read specific type
}

// Using unbounded wildcard incorrectly
public void process(List<?> list) {
    list.add("Hello"); // Compile error! Can't add anything except null
    Object obj = list.get(0); // OK - can only read as Object
}
```

### Problem
Not understanding PECS (Producer Extends, Consumer Super) principle.

### Solution
```java
// Producer - use extends for reading
public double sumList(List<? extends Number> list) {
    double sum = 0;
    for (Number num : list) {
        sum += num.doubleValue(); // Can read as Number
    }
    return sum;
}

// Consumer - use super for writing
public void addNumbers(List<? super Integer> list) {
    list.add(1); // Can add Integer
    list.add(2); // Can add Integer
    // Can't read specific type, only Object
}

// For both reading and writing, use specific type parameter
public <T> void processList(List<T> list, T item) {
    list.add(item); // Can add
    T retrieved = list.get(0); // Can read specific type
}
```

### Best Practice
Follow PECS principle: Producer Extends, Consumer Super.

## 4. Creating Generic Arrays Incorrectly

### Mistake
```java
// Trying to create generic array directly
public class GenericArray<T> {
    private T[] array;
    
    public GenericArray(int size) {
        array = new T[size]; // Compile error!
    }
    
    // Another incorrect attempt
    public T[] createArray() {
        return new T[10]; // Compile error!
    }
}
```

### Problem
Generic arrays cannot be created directly due to type erasure.

### Solution
```java
public class GenericArray<T> {
    private T[] array;
    private final Class<T> type;
    
    @SuppressWarnings("unchecked")
    public GenericArray(Class<T> type, int size) {
        this.type = type;
        this.array = (T[]) java.lang.reflect.Array.newInstance(type, size);
    }
    
    public T get(int index) {
        return array[index];
    }
    
    public void set(int index, T item) {
        array[index] = item;
    }
    
    public int size() {
        return array.length;
    }
}

// Or use Object array with casting
public class GenericArrayAlternative<T> {
    private Object[] array;
    
    @SuppressWarnings("unchecked")
    public GenericArrayAlternative(int size) {
        this.array = new Object[size];
    }
    
    @SuppressWarnings("unchecked")
    public T get(int index) {
        return (T) array[index];
    }
    
    public void set(int index, T item) {
        array[index] = item;
    }
}
```

### Best Practice
Use Class objects with reflection or Object arrays with casting for generic arrays.

## 5. Not Using Bounded Type Parameters

### Mistake
```java
// Not bounding type parameter when needed
public class Calculator<T> {
    public T add(T a, T b) {
        // Can't perform operations on T
        return a + b; // Compile error!
    }
    
    public T max(T a, T b) {
        // Can't compare T
        if (a > b) return a; // Compile error!
        return b;
    }
}
```

### Problem
Not bounding type parameters when operations require specific capabilities.

### Solution
```java
// Use bounded type parameters
public class Calculator<T extends Number> {
    public T add(T a, T b) {
        if (a instanceof Integer) {
            return (T) Integer.valueOf(a.intValue() + b.intValue());
        } else if (a instanceof Double) {
            return (T) Double.valueOf(a.doubleValue() + b.doubleValue());
        }
        throw new UnsupportedOperationException("Unsupported number type");
    }
    
    public T max(T a, T b) {
        return a.doubleValue() > b.doubleValue() ? a : b;
    }
}

// For comparable types
public class ComparableUtils<T extends Comparable<T>> {
    public T max(List<T> list) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException("Empty list");
        }
        
        T max = list.get(0);
        for (T item : list) {
            if (item.compareTo(max) > 0) {
                max = item;
            }
        }
        return max;
    }
}
```

### Best Practice
Use bounded type parameters when you need specific operations on type parameters.

## 6. Over-Generification

### Mistake
```java
// Making everything generic unnecessarily
public class GenericUtils<T, U, V, W, X> {
    public T process(T input, U param1, V param2, W param3, X param4) {
        // Complex generic signature for simple operation
        return input; // Not really using other parameters
    }
    
    public Map<T, Map<U, List<V>>> createNestedStructure() {
        // Overly complex generic structure
        return new HashMap<>();
    }
}
```

### Problem
Making code overly complex with unnecessary generic parameters.

### Solution
```java
// Use specific, meaningful generic parameters
public class DataProcessor<T> {
    public List<T> filter(List<T> data, Predicate<T> predicate) {
        return data.stream()
            .filter(predicate)
            .collect(Collectors.toList());
    }
    
    public Map<String, T> indexById(List<T> data, Function<T, String> idExtractor) {
        return data.stream()
            .collect(Collectors.toMap(idExtractor, Function.identity()));
    }
}

// Keep it simple unless complexity is needed
public class SimpleUtils {
    public static <T> List<T> filter(List<T> list, Predicate<T> predicate) {
        return list.stream()
            .filter(predicate)
            .collect(Collectors.toList());
    }
}
```

### Best Practice
Use generics judiciously - only when they provide real benefit.

## 7. Ignoring Generic Method Type Inference

### Mistake
```java
// Not leveraging type inference
public class Utils {
    public static <T> T max(T a, T b) {
        return a.compareTo(b) > 0 ? a : b;
    }
}

// Usage with explicit type parameters
String max1 = Utils.<String>max("Hello", "World");
Integer max2 = Utils.<Integer>max(1, 2);

// Or worse, not using generics at all
public static Object max(Object a, Object b) {
    // Requires casting and can cause ClassCastException
    return ((Comparable)a).compareTo(b) > 0 ? a : b;
}
```

### Problem
Not leveraging type inference makes code verbose and error-prone.

### Solution
```java
public class Utils {
    public static <T extends Comparable<T>> T max(T a, T b) {
        return a.compareTo(b) > 0 ? a : b;
    }
    
    public static <T> List<T> filter(List<T> list, Predicate<T> predicate) {
        return list.stream()
            .filter(predicate)
            .collect(Collectors.toList());
    }
}

// Let compiler infer types
String max1 = Utils.max("Hello", "World"); // T inferred as String
Integer max2 = Utils.max(1, 2); // T inferred as Integer

List<String> filtered = Utils.filter(
    Arrays.asList("Apple", "Banana", "Cherry"),
    s -> s.startsWith("A")
); // T inferred as String
```

### Best Practice
Let the compiler infer type parameters when possible.

## 8. Mixing Generic and Non-Generic Code

### Mistake
```java
// Mixing generic and raw types
List<String> genericList = new ArrayList<>();
List rawList = new ArrayList();

genericList.add("Hello");
rawList.add("World");

// Mixing them can cause issues
rawList = genericList; // Warning: unchecked conversion
rawList.add(123); // No compile-time error!

// Now genericList contains an Integer
String item = genericList.get(1); // ClassCastException at runtime!
```

### Problem
Mixing generic and raw types breaks type safety.

### Solution
```java
// Keep everything generic
List<String> stringList = new ArrayList<>();
List<Integer> integerList = new ArrayList<>();

stringList.add("Hello");
integerList.add(123);

// If you must interact with legacy code, be careful
@SuppressWarnings("unchecked")
List<String> legacyList = (List<String>) getLegacyList();

// Validate contents if necessary
for (Object item : legacyList) {
    if (!(item instanceof String)) {
        throw new ClassCastException("Expected String, got " + item.getClass());
    }
}
```

### Best Practice
Avoid mixing generic and raw types. If necessary, validate contents.

## 9. Not Handling Generic Exceptions Properly

### Mistake
```java
// Trying to create generic exception class
public class GenericException<T> extends Exception { // Compile error!
    private T data;
    
    public GenericException(T data) {
        this.data = data;
    }
}

// Or trying to catch generic exception
try {
    // some code
} catch (GenericException<String> e) { // Compile error!
    // handle exception
}
```

### Problem
Generic exceptions are not allowed due to type erasure.

### Solution
```java
// Use specific exception types
public class DataException extends Exception {
    private final Object data;
    
    public DataException(Object data) {
        this.data = data;
    }
    
    @SuppressWarnings("unchecked")
    public <T> T getData() {
        return (T) data;
    }
}

// Or use wrapper pattern
public class ExceptionWrapper<T> {
    private final T data;
    private final Exception exception;
    
    public ExceptionWrapper(T data, Exception exception) {
        this.data = data;
        this.exception = exception;
    }
    
    public T getData() { return data; }
    public Exception getException() { return exception; }
}

// Usage
try {
    // some operation
} catch (Exception e) {
    throw new DataException(someData);
}
```

### Best Practice
Don't use generic exceptions. Use specific exception types or wrapper patterns.

## 10. Not Understanding Generic Method Return Types

### Mistake
```java
// Confusing return type inference
public class GenericMethods {
    public static <T> T create() {
        // What to return? Can't instantiate T
        return new T(); // Compile error!
    }
    
    public static <T> List<T> createList() {
        return new ArrayList<T>(); // This is OK
    }
    
    public static <T> T getInstance(Class<T> clazz) {
        try {
            return clazz.newInstance(); // Deprecated, but works
        } catch (Exception e) {
            return null;
        }
    }
}
```

### Problem
Not understanding limitations of generic method return types.

### Solution
```java
public class GenericMethods {
    // Use Class object for creation
    public static <T> T create(Class<T> clazz) {
        try {
            return clazz.getDeclaredConstructor().newInstance();
        } catch (Exception e) {
            throw new RuntimeException("Failed to create instance of " + clazz, e);
        }
    }
    
    // Use supplier for creation
    public static <T> T create(Supplier<T> supplier) {
        return supplier.get();
    }
    
    // Return generic collection is fine
    public static <T> List<T> createList() {
        return new ArrayList<>();
    }
    
    // Return generic array with reflection
    @SuppressWarnings("unchecked")
    public static <T> T[] createArray(Class<T> clazz, int size) {
        return (T[]) java.lang.reflect.Array.newInstance(clazz, size);
    }
}
```

### Best Practice
Use Class objects or suppliers for creating generic instances.

## 11. Not Using Diamond Operator Properly

### Mistake
```java
// Not using diamond operator (before Java 7 style)
Map<String, List<Integer>> map = new HashMap<String, List<Integer>>();

// Using diamond incorrectly
List<String> list = new ArrayList<>(); // Good
List<String> list2 = new ArrayList<String>(); // Unnecessary

// Using diamond in wrong context
class GenericClass<T> {
    List<T> items = new ArrayList<>(); // Can't use diamond here
}
```

### Problem
Not using diamond operator or using it incorrectly.

### Solution
```java
// Use diamond operator for variable declaration
Map<String, List<Integer>> map = new HashMap<>();
List<String> list = new ArrayList<>();

// Can use diamond in some contexts with type inference
public class GenericClass<T> {
    private final List<T> items;
    
    public GenericClass() {
        this.items = new ArrayList<>(); // OK - type inferred from field
    }
    
    public GenericClass(Supplier<List<T>> supplier) {
        this.items = supplier.get(); // Use supplier for flexibility
    }
}

// Method return types with diamond
public static <T> List<T> createList() {
    return new ArrayList<>(); // OK - return type provides context
}
```

### Best Practice
Use diamond operator when type can be inferred from context.

## 12. Not Considering Generic Type Compatibility

### Mistake
```java
// Assuming generic types are compatible when they're not
List<String> stringList = new ArrayList<>();
List<Object> objectList = stringList; // Compile error!

// Trying to cast generic types
@SuppressWarnings("unchecked")
List<Integer> intList = (List<Integer>) (List<?>) stringList; // Unsafe!

// Not understanding covariance
public void processNumbers(List<Number> numbers) {
    numbers.add(3.14); // OK
}

List<Integer> ints = Arrays.asList(1, 2, 3);
processNumbers(ints); // Compile error! List<Integer> is not List<Number>
```

### Problem
Not understanding generic type invariance and compatibility.

### Solution
```java
// Use wildcards for flexibility
public void processNumbers(List<? extends Number> numbers) {
    double sum = 0;
    for (Number num : numbers) {
        sum += num.doubleValue();
    }
    System.out.println("Sum: " + sum);
}

// For writing, use super wildcard
public void addIntegers(List<? super Integer> list) {
    list.add(1);
    list.add(2);
    list.add(3);
}

// Use generic methods for type safety
public <T extends Number> void processTyped(List<T> numbers) {
    for (T num : numbers) {
        System.out.println(num.doubleValue());
    }
}

// Safe casting with runtime checks
@SuppressWarnings("unchecked")
public static <T> List<T> safeCast(List<?> list, Class<T> clazz) {
    for (Object item : list) {
        if (!clazz.isInstance(item)) {
            throw new ClassCastException("List contains non-" + clazz.getSimpleName() + " items");
        }
    }
    return (List<T>) list;
}
```

### Best Practice
Understand generic invariance and use wildcards for flexibility.

## 13. Not Documenting Generic Type Constraints

### Mistake
```java
// Not documenting generic type requirements
public class DataProcessor<T> {
    public T process(T data) {
        // What are the requirements for T?
        return data;
    }
}

// Not documenting method generic constraints
public static <T, U> U convert(T input) {
    // What can T and U be? What are the constraints?
    return null;
}
```

### Problem
Not documenting generic type constraints makes code hard to use.

### Solution
```java
/**
 * Processes data of type T.
 * 
 * @param <T> the type of data to process, must be Serializable and Comparable
 */
public class DataProcessor<T extends Serializable & Comparable<T>> {
    /**
     * Processes the given data.
     * 
     * @param data the data to process, must not be null
     * @return the processed data
     * @throws IllegalArgumentException if data is null
     */
    public T process(T data) {
        if (data == null) {
            throw new IllegalArgumentException("Data cannot be null");
        }
        return data;
    }
}

/**
 * Converts input of type T to output of type U.
 * 
 * @param <T> input type, must not be null
 * @param <U> output type, must have a no-arg constructor
 * @param input the input to convert
 * @param converter the conversion function
 * @return converted output
 * @throws NullPointerException if input or converter is null
 */
public static <T, U> U convert(T input, Function<T, U> converter) {
    Objects.requireNonNull(input, "Input cannot be null");
    Objects.requireNonNull(converter, "Converter cannot be null");
    return converter.apply(input);
}
```

### Best Practice
Always document generic type constraints and requirements.

## 14. Not Using Generic Interfaces Properly

### Mistake
```java
// Not using generic interfaces effectively
public interface Processor {
    Object process(Object input);
}

public class StringProcessor implements Processor {
    @Override
    public Object process(Object input) {
        // Requires casting and can cause ClassCastException
        return ((String) input).toUpperCase();
    }
}

// Not leveraging generic interface flexibility
public interface Repository {
    void save(Object entity);
    Object findById(Long id);
}
```

### Problem
Not using generic interfaces loses type safety and flexibility.

### Solution
```java
// Use generic interfaces for type safety
public interface Processor<T> {
    T process(T input);
}

public class StringProcessor implements Processor<String> {
    @Override
    public String process(String input) {
        return input.toUpperCase(); // No casting needed
    }
}

// Generic repository interface
public interface Repository<T, ID> {
    T save(T entity);
    Optional<T> findById(ID id);
    List<T> findAll();
    void deleteById(ID id);
}

// Specific implementations
public interface PersonRepository extends Repository<Person, Long> {
    List<Person> findByName(String name);
}

public class JpaPersonRepository implements PersonRepository {
    // Implementation using JPA
}
```

### Best Practice
Use generic interfaces to maintain type safety and flexibility.

## 15. Not Understanding Generic Type Inheritance

### Mistake
```java
// Assuming generic types inherit like regular types
class Parent<T> {}
class Child<T> extends Parent<T> {}

// Thinking Child<String> is a subtype of Parent<String>
Parent<String> parent = new Child<String>(); // OK

// But thinking Parent<String> is a subtype of Parent<Object>
Parent<String> stringParent = new Parent<String>();
Parent<Object> objectParent = stringParent; // Compile error!

// Not understanding generic method inheritance
class Parent {
    public void process(List<String> list) {}
}

class Child extends Parent {
    @Override
    public void process(List<String> list) {} // OK
    
    // But trying to override with different generic type
    // public void process(List<Object> list) {} // Compile error! Not override
}
```

### Problem
Not understanding that generic types are invariant, not covariant.

### Solution
```java
// Use wildcards for inheritance relationships
class Parent<T> {}
class Child<T> extends Parent<T> {}

// Child<String> is a subtype of Parent<String>
Parent<String> parent = new Child<String>(); // OK

// Use wildcards for flexibility
public void processParent(Parent<?> parent) {
    // Can accept Parent<String>, Parent<Integer>, etc.
}

// For method overriding with generics
class Parent {
    public void process(List<String> list) {}
}

class Child extends Parent {
    @Override
    public void process(List<String> list) {} // OK
    
    // Overload with different generic type
    public void process(List<Object> list) {} // Different method
}

// Or use generic methods
class ParentGeneric {
    public <T> void process(List<T> list) {}
}

class ChildGeneric extends ParentGeneric {
    @Override
    public <T> void process(List<T> list) {} // OK
}
```

### Best Practice
Understand generic type invariance and use wildcards for flexibility.

## Prevention Strategies

### Code Review Checklist
- [ ] Generic types used instead of raw types
- [ ] Type erasure limitations understood
- [ ] Wildcards used correctly (PECS principle)
- [ ] Generic arrays handled properly
- [ ] Bounded type parameters used when needed
- [ ] Over-generification avoided
- [ ] Type inference leveraged
- [ ] Generic and non-generic code not mixed
- [ ] Generic exceptions avoided
- [ ] Diamond operator used appropriately
- [ ] Generic type compatibility understood
- [ ] Generic type constraints documented
- [ ] Generic interfaces used properly
- [ ] Generic type inheritance understood

### Development Best Practices
1. **Use Generic Types**: Always prefer generic types over raw types
2. **Understand Type Erasure**: Know what happens at compile time vs runtime
3. **Follow PECS**: Producer Extends, Consumer Super
4. **Document Constraints**: Clearly document generic type requirements
5. **Leverage Type Inference**: Let compiler infer types when possible
6. **Avoid Over-Generification**: Keep generics simple and meaningful
7. **Use Wildcards**: Use wildcards for API flexibility
8. **Handle Arrays Carefully**: Use reflection or Object arrays for generic arrays

### Testing Strategies
1. **Type Safety Testing**: Test with various type combinations
2. **Wildcard Testing**: Test extends and super wildcards
3. **Type Erasure Testing**: Verify behavior at runtime
4. **Inheritance Testing**: Test generic type inheritance
5. **Compatibility Testing**: Test generic type compatibility

### Refactoring Guidelines
1. **Replace Raw Types**: Add generic type parameters
2. **Add Type Bounds**: Add bounds when operations require them
3. **Use Wildcards**: Replace specific types with appropriate wildcards
4. **Simplify Generics**: Remove unnecessary generic parameters
5. **Add Documentation**: Document generic type constraints

By avoiding these common mistakes and following best practices, you can create type-safe, maintainable, and robust generic code in Java.
