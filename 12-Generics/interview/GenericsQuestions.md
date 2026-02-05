# Generics Interview Questions

## Basic Questions

### 1. What are generics in Java?
Generics provide a way to parameterize types, allowing classes and methods to operate on objects of various types while providing compile-time type safety.

**Key benefits**:
- Type safety at compile time
- Elimination of casting
- Code reusability
- Better error detection

### 2. What is type erasure?
Type erasure is the process where the Java compiler removes generic type information at compile time, ensuring backward compatibility with older Java code.

**What happens**:
- Type parameters are replaced with their bounds or Object
- Generic type information is not available at runtime
- Bridge methods may be generated

### 3. What is the difference between <T> and <?>?
**<T> (Type Parameter)**:
- Named type parameter
- Used to declare generic types
- Can be used throughout the class/method
- Must be declared before use

**<?> (Wildcard)**:
- Unknown type
- Used when exact type doesn't matter
- Cannot be used to declare new instances
- Limited in usage

### 4. What are bounded type parameters?
Bounded type parameters restrict the types that can be used with generics.

**Upper bounds**:
```java
<T extends Number> // T must be Number or subclass
```

**Lower bounds**:
```java
<T super Integer> // T must be Integer or superclass
```

**Multiple bounds**:
```java
<T extends Number & Comparable<T>> // T must extend both
```

### 5. What is the diamond operator?
Diamond operator (<>) allows type inference when creating generic instances:
```java
// Before Java 7
Map<String, List<Integer>> map = new HashMap<String, List<Integer>>();

// Java 7+
Map<String, List<Integer>> map = new HashMap<>();
```

## Intermediate Questions

### 6. What is the difference between List<String> and List<Object>?
**List<String>**:
- Can only contain String objects
- Type safe for String operations
- Cannot add other types

**List<Object>**:
- Can contain any object type
- More flexible but less type safe
- Requires casting for specific operations

### 7. What is PECS (Producer Extends, Consumer Super)?
PECS is a mnemonic for using wildcards correctly:
- **Producer Extends**: Use <? extends T> when getting values from a structure
- **Consumer Super**: Use <? super T> when putting values into a structure

```java
// Producer - reading from collection
void copy(List<? extends T> source, List<? super T> destination)

// Consumer - writing to collection
void addAll(List<? super T> destination, List<? extends T> source)
```

### 8. What is a type token?
Type token is a way to retain generic type information at runtime despite type erasure:
```java
class TypeToken<T> {
    private final Type type;
    
    @SuppressWarnings("unchecked")
    protected TypeToken() {
        Type superClass = getClass().getGenericSuperclass();
        this.type = ((ParameterizedType) superClass).getActualTypeArguments()[0];
    }
}
```

### 9. What is the difference between Comparable<T> and Comparator<T>?
**Comparable<T>**:
- Natural ordering interface
- Implemented by the class being compared
- Single sorting criterion
- compareTo() method

**Comparator<T>**:
- External comparison interface
- Separate class for comparison
- Multiple sorting criteria
- compare() method

### 10. What are generic methods?
Methods that declare their own type parameters:
```java
public static <T> T max(List<T> list) {
    return Collections.max(list);
}
```

**Benefits**:
- Type inference
- Reusability with different types
- No need to make entire class generic

## Advanced Questions

### 11. What is covariance and contravariance?
**Covariance**:
- Allows more specific types in output positions
- Producer extends: <? extends T>
- Read-only operations

**Contravariance**:
- Allows more general types in input positions
- Consumer super: <? super T>
- Write operations

### 12. What is a recursive type bound?
Type parameter that appears in its own bounds:
```java
class Node<T extends Comparable<T>> {
    // T must be comparable to itself
}
```

### 13. What is the difference between List<?> and List<Object>?
**List<?>**:
- Unknown type but type-safe
- Can read but not write (except null)
- More flexible

**List<Object>**:
- Known type (Object)
- Can read and write any object
- Less flexible but more permissive

### 14. What is a generic singleton pattern?
Singleton pattern that maintains type safety:
```java
class GenericSingleton<T> {
    private static final Map<Class<?>, GenericSingleton<?>> instances = 
        new HashMap<>();
    
    @SuppressWarnings("unchecked")
    public static <T> GenericSingleton<T> getInstance() {
        // Type-safe singleton implementation
    }
}
```

### 15. What is reified generics?
Reified generics are generics where type information is available at runtime. Java doesn't have true reified generics due to type erasure.

**Workarounds**:
- Type tokens
- Class<T> parameters
- Reflection with type information

## Practical Questions

### 16. How do you create a generic class?
```java
public class Box<T> {
    private T content;
    
    public Box(T content) {
        this.content = content;
    }
    
    public T getContent() {
        return content;
    }
}
```

### 17. How do you create a generic method?
```java
public static <T> T swap(T[] array, int i, int j) {
    T temp = array[i];
    array[i] = array[j];
    array[j] = temp;
    return array[i];
}
```

### 18. How do you use bounded generics?
```java
public static <T extends Number> double sum(List<T> numbers) {
    double total = 0.0;
    for (Number num : numbers) {
        total += num.doubleValue();
    }
    return total;
}
```

### 19. How do you use wildcards?
```java
public static void printList(List<?> list) {
    for (Object item : list) {
        System.out.println(item);
    }
}

public static double sumNumbers(List<? extends Number> numbers) {
    double sum = 0.0;
    for (Number num : numbers) {
        sum += num.doubleValue();
    }
    return sum;
}
```

### 20. How do you overcome type erasure limitations?
```java
// Using Class<T> parameter
public static <T> T createInstance(Class<T> clazz) {
    try {
        return clazz.newInstance();
    } catch (Exception e) {
        throw new RuntimeException(e);
    }
}

// Using type tokens
public static <T> Type getType(TypeToken<T> token) {
    return token.getType();
}
```

## Java 8+ Generics Questions

### 21. How do generics work with lambda expressions?
Lambda expressions can infer generic types:
```java
Function<String, Integer> lengthFunction = s -> s.length();
Predicate<Integer> isEven = n -> n % 2 == 0;
BinaryOperator<String> concat = (a, b) -> a + b;
```

### 22. What is the difference between Optional<T> and T?
**Optional<T>**:
- Container that may or may not contain value
- Null-safe operations
- Functional programming support

**T**:
- Direct reference
- Can be null
- Traditional null checking

### 23. How do generics work with streams?
Streams preserve generic type information:
```java
List<String> strings = list.stream()
    .filter(s -> s.startsWith("A"))
    .map(String::toUpperCase)
    .collect(Collectors.toList());
```

### 24. What is the var keyword in relation to generics?
Local variable type inference (Java 10+):
```java
var list = new ArrayList<String>(); // Type inferred as ArrayList<String>
var map = Map.of("key", "value"); // Type inferred as Map<String, String>
```

### 25. How do you create generic functional interfaces?
```java
@FunctionalInterface
interface Transformer<T, R> {
    R transform(T input);
}

// Usage
Transformer<String, Integer> lengthTransformer = s -> s.length();
```

## Design Pattern Questions

### 26. What is the Generic Factory pattern?
Factory pattern that creates type-safe instances:
```java
interface GenericFactory<T> {
    T create();
}

class StringFactory implements GenericFactory<String> {
    public String create() {
        return new String();
    }
}
```

### 27. What is the Builder pattern with generics?
Type-safe builder pattern:
```java
class GenericBuilder<T> {
    public GenericBuilder<T> withValue(T value) { ... }
    public GenericBuilder<T> withValidator(Predicate<T> validator) { ... }
    public T build() { ... }
}
```

### 28. What is the Visitor pattern with generics?
Visitor pattern that maintains type safety:
```java
interface Visitor<T> {
    void visit(Element<T> element);
}
```

### 29. What is the Strategy pattern with generics?
Strategy pattern with generic type parameters:
```java
interface SortingStrategy<T extends Comparable<T>> {
    void sort(List<T> list);
}
```

### 30. What is the Template Method pattern with generics?
Template method with generic operations:
```java
abstract class GenericProcessor<T> {
    public final void process(List<T> items) {
        validate(items);
        doProcess(items);
        postProcess(items);
    }
    
    protected abstract void doProcess(List<T> items);
}
```

## Performance Questions

### 31. Do generics affect performance?
**Minimal impact**:
- No runtime overhead for type checking
- Type erasure means similar to non-generic code
- Slight increase in class loading time
- Bytecode similar to non-generic versions

### 32. What is the cost of boxing with generics?
When using primitive types with generics:
```java
List<Integer> list = new ArrayList<>(); // Boxing occurs
IntStream intStream = list.stream().mapToInt(Integer::intValue); // Unboxing
```

### 33. How do you optimize generic code?
- Use primitive specializations (IntStream, etc.)
- Avoid unnecessary boxing/unboxing
- Use appropriate collection types
- Consider type inference for readability

### 34. What is the difference between generic arrays and regular arrays?
Generic arrays have restrictions:
```java
// Cannot create generic arrays
T[] array = new T[10]; // Compile error

// Must use Object array and cast
@SuppressWarnings("unchecked")
T[] array = (T[]) new Object[10];
```

### 35. How do generics affect serialization?
Generic classes need special handling:
```java
class GenericClass<T> implements Serializable {
    private static final long serialVersionUID = 1L;
    // Type information not serialized
}
```

## Edge Cases and Scenarios

### 36. Can you create generic arrays?
No, generic arrays cannot be created directly due to type erasure:
```java
// This doesn't compile
T[] array = new T[10];

// Workaround
@SuppressWarnings("unchecked")
T[] array = (T[]) new Object[10];
```

### 37. Can you use generics with exceptions?
Yes, but with limitations:
```java
class GenericException<T> extends Exception {
    private final T errorCode;
    
    public T getErrorCode() { return errorCode; }
}
```

### 38. Can you use generics with enums?
Yes, enums can be generic:
```java
enum GenericEnum<T> {
    VALUE1, VALUE2;
    
    public T process(T input) { ... }
}
```

### 39. Can you use generics with annotations?
Yes, annotations can be generic:
```java
@interface GenericAnnotation<T> {
    Class<T> value();
}
```

### 40. What are the limitations of generics?
- Cannot create generic arrays directly
- Cannot instantiate type parameters
- Cannot use type parameters in static contexts
- Cannot use instanceof with generic types
- Type erasure removes type information at runtime

## Real-World Scenarios

### 41. How would you implement a generic cache?
```java
class Cache<K, V> {
    private final Map<K, V> cache = new HashMap<>();
    
    public V get(K key) { return cache.get(key); }
    public void put(K key, V value) { cache.put(key, value); }
}
```

### 42. How would you implement a generic repository?
```java
interface Repository<T, ID> {
    T findById(ID id);
    List<T> findAll();
    T save(T entity);
    void delete(ID id);
}
```

### 43. How would you implement a generic tree?
```java
class TreeNode<T extends Comparable<T>> {
    private T value;
    private List<TreeNode<T>> children;
    
    public void add(T value) { /* implementation */ }
    public List<T> traverse() { /* implementation */ }
}
```

### 44. How would you implement a generic event system?
```java
interface EventHandler<T> {
    void handle(T event);
}

class EventBus {
    public <T> void subscribe(Class<T> eventType, EventHandler<T> handler) { ... }
    public <T> void publish(T event) { ... }
}
```

### 45. How would you implement a generic parser?
```java
interface Parser<T> {
    T parse(String input) throws ParseException;
}

class JsonParser implements Parser<JsonObject> {
    public JsonObject parse(String input) { /* implementation */ }
}
```

## Summary

Generics are fundamental to modern Java programming and understanding them thoroughly is essential for:
- Writing type-safe code
- Creating reusable components
- Understanding Java type system
- Working with collections effectively
- Implementing design patterns correctly

Mastering generics involves understanding:
- Type parameters and bounds
- Wildcards and variance
- Type erasure implications
- Generic methods and classes
- PECS principle
- Type tokens and reflection
- Integration with Java 8+ features
