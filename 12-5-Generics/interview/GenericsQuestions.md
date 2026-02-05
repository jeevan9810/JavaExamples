# Generics Interview Questions

## Basic Questions

### 1. What are Generics in Java?
Generics provide a way to create classes, interfaces, and methods that can work with different data types while maintaining type safety. Key benefits:
- **Type Safety**: Compile-time type checking
- **Code Reusability**: Write once, use with multiple types
- **Elimination of Casting**: No need for explicit type casting
- **Better Readability**: Clearer code with type parameters

### 2. What is the syntax for declaring a generic class?
```java
// Generic class with type parameter T
public class Box<T> {
    private T content;
    
    public Box(T content) {
        this.content = content;
    }
    
    public T getContent() {
        return content;
    }
    
    public void setContent(T content) {
        this.content = content;
    }
}

// Multiple type parameters
public class Pair<K, V> {
    private K key;
    private V value;
    
    public Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }
}
```

### 3. What is the difference between generic and raw types?
**Generic Types**:
- Provide compile-time type safety
- No need for casting
- Clearer code intent
- Example: `List<String> list = new ArrayList<>();`

**Raw Types**:
- No type safety
- Require casting
- Legacy compatibility
- Example: `List list = new ArrayList();`

### 4. What are type parameters?
Type parameters are placeholders for actual types:
- **Single Letter Convention**: T (Type), E (Element), K (Key), V (Value)
- **Descriptive Names**: More descriptive names can be used
- **Bounds**: Can be bounded with extends or super
- **Multiple Parameters**: Multiple type parameters can be used

### 5. What is the diamond operator?
The diamond operator (`<>`) allows type inference:
```java
// Before Java 7
List<String> list = new ArrayList<String>();

// Java 7+ with diamond operator
List<String> list = new ArrayList<>();
```

## Intermediate Questions

### 6. What are bounded type parameters?
Bounded type parameters restrict the types that can be used:
```java
// Upper bounded
public class NumberBox<T extends Number> {
    private T number;
    
    public T getNumber() {
        return number;
    }
}

// Multiple bounds
public class ComparableBox<T extends Comparable<T> & Serializable> {
    private T item;
}

// Lower bounded (in methods)
public static void addNumbers(List<? super Integer> list) {
    list.add(1);
    list.add(2);
}
```

### 7. What are wildcards and when should they be used?
Wildcards provide flexibility in generic code:
- **Unbounded Wildcard (`?`)**: Unknown type
- **Upper Bounded Wildcard (`? extends Type`)**: Type or its subtypes
- **Lower Bounded Wildcard (`? super Type`)**: Type or its supertypes

### 8. What is the PECS principle?
PECS stands for "Producer Extends, Consumer Super":
- **Producer**: Use `? extends T` when you only read from the structure
- **Consumer**: Use `? super T` when you only write to the structure
- **Both**: Use `T` when you both read and write

### 9. What is type erasure?
Type erasure is the process where the compiler removes type information at compile time:
- **Generic types are erased to their bounds or Object**
- **Type parameters are replaced with their bounds**
- **Generics exist only at compile time**
- **Bridge methods are generated for compatibility**

### 10. What are generic methods?
Generic methods have their own type parameters:
```java
public static <T> T swap(T[] array, int i, int j) {
    T temp = array[i];
    array[i] = array[j];
    array[j] = temp;
    return temp;
}

public static <T extends Comparable<T>> T max(T[] array) {
    T max = array[0];
    for (T item : array) {
        if (item.compareTo(max) > 0) {
            max = item;
        }
    }
    return max;
}
```

## Advanced Questions

### 11. What are the limitations of generics in Java?
**No Primitive Types**: Can't use primitive types as type parameters
```java
// Not allowed
List<int> list = new ArrayList<>(); // Compile error

// Must use wrapper types
List<Integer> list = new ArrayList<>();
```

**No Generic Arrays**: Can't create generic arrays
```java
// Not allowed
Box<String>[] boxes = new Box<String>[10]; // Compile error

// Workaround
@SuppressWarnings("unchecked")
Box<String>[] boxes = (Box<String>[]) new Box<?>[10];
```

**No Static Fields**: Type parameters can't be used in static contexts
```java
public class Box<T> {
    private static T content; // Compile error
}
```

**No instanceof with Generics**: Can't use instanceof with generic types
```java
// Not allowed
if (box instanceof Box<String>) { } // Compile error

// Allowed
if (box instanceof Box<?>) { }
```

### 12. What is the difference between `List<?>` and `List<Object>`?
**`List<?>`**:
- Unknown type
- Can't add elements (except null)
- Can read elements as Object
- More flexible

**`List<Object>`**:
- Known type (Object)
- Can add any Object
- Can read elements as Object
- Less flexible

### 13. What are generic interfaces?
Generic interfaces allow type parameters at interface level:
```java
public interface Repository<T> {
    void save(T entity);
    T findById(Long id);
    List<T> findAll();
}

public interface Comparator<T> {
    int compare(T o1, T o2);
}

public interface Function<T, R> {
    R apply(T t);
}
```

### 14. What is the difference between `extends` and `super` in generics?
**`extends` (Upper Bound)**:
- Restricts to type and its subtypes
- Used for producers (reading)
- Covariant relationship

**`super` (Lower Bound)**:
- Restricts to type and its supertypes
- Used for consumers (writing)
- Contravariant relationship

### 15. What are reifiable types?
Reifiable types are types where type information is available at runtime:
- **Primitive types**: int, double, etc.
- **Raw types**: List, Map (without type parameters)
- **Unbounded wildcard types**: `List<?>`
- **Arrays of reifiable types**: `String[]`, `List<?>[]`

Non-reifiable types lose type information due to type erasure.

## Practical Questions

### 16. How do you create a generic class?
```java
public class Container<T> {
    private T item;
    
    public Container() {}
    
    public Container(T item) {
        this.item = item;
    }
    
    public T getItem() {
        return item;
    }
    
    public void setItem(T item) {
        this.item = item;
    }
    
    public boolean isEmpty() {
        return item == null;
    }
    
    @Override
    public String toString() {
        return "Container{item=" + item + "}";
    }
}

// Usage
Container<String> stringContainer = new Container<>("Hello");
Container<Integer> intContainer = new Container<>(42);
```

### 17. How do you create a generic method?
```java
public class Utils {
    // Generic method to find maximum
    public static <T extends Comparable<T>> T max(T[] array) {
        if (array == null || array.length == 0) {
            throw new IllegalArgumentException("Array cannot be null or empty");
        }
        
        T max = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i].compareTo(max) > 0) {
                max = array[i];
            }
        }
        return max;
    }
    
    // Generic method to swap elements
    public static <T> void swap(T[] array, int i, int j) {
        T temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }
    
    // Generic method with multiple type parameters
    public static <K, V> boolean containsKey(Map<K, V> map, K key) {
        return map.containsKey(key);
    }
}

// Usage
String[] strings = {"apple", "banana", "cherry"};
String maxString = Utils.max(strings);

Integer[] numbers = {5, 2, 8, 1, 9};
Integer maxNumber = Utils.max(numbers);
```

### 18. How do you use wildcards effectively?
```java
public class WildcardExamples {
    
    // Unbounded wildcard - for unknown types
    public static void printList(List<?> list) {
        for (Object elem : list) {
            System.out.print(elem + " ");
        }
        System.out.println();
    }
    
    // Upper bounded wildcard - for reading
    public static double sumOfList(List<? extends Number> list) {
        double sum = 0.0;
        for (Number n : list) {
            sum += n.doubleValue();
        }
        return sum;
    }
    
    // Lower bounded wildcard - for writing
    public static void addNumbers(List<? super Integer> list) {
        for (int i = 1; i <= 5; i++) {
            list.add(i);
        }
    }
    
    // PECS principle example
    public static <T> void copy(List<? extends T> src, List<? super T> dest) {
        for (T item : src) {
            dest.add(item);
        }
    }
}
```

### 19. How do you handle type erasure issues?
```java
public class TypeErasureExamples {
    
    // Can't create generic arrays directly
    @SuppressWarnings("unchecked")
    public static <T> T[] createArray(int size) {
        return (T[]) new Object[size]; // Unsafe cast
    }
    
    // Use Class object to create arrays
    @SuppressWarnings("unchecked")
    public static <T> T[] createArray(Class<T> clazz, int size) {
        return (T[]) java.lang.reflect.Array.newInstance(clazz, size);
    }
    
    // Can't use instanceof with generics
    public static boolean isBox(Object obj) {
        return obj instanceof Box<?>; // Use wildcard
    }
    
    // Bridge methods are generated automatically
    public static class GenericBox<T> {
        private T item;
        
        public void setItem(T item) {
            this.item = item;
        }
        
        // Bridge method generated by compiler
        // public void setItem(Object item) {
        //     setItem((T) item);
        // }
    }
}
```

### 20. How do you implement a generic interface?
```java
// Generic interface
public interface Repository<T> {
    void save(T entity);
    T findById(Long id);
    List<T> findAll();
    void delete(Long id);
}

// Implementation
public class InMemoryRepository<T> implements Repository<T> {
    private Map<Long, T> storage = new HashMap<>();
    private Long nextId = 1L;
    
    @Override
    public void save(T entity) {
        storage.put(nextId++, entity);
    }
    
    @Override
    public T findById(Long id) {
        return storage.get(id);
    }
    
    @Override
    public List<T> findAll() {
        return new ArrayList<>(storage.values());
    }
    
    @Override
    public void delete(Long id) {
        storage.remove(id);
    }
}

// Usage
Repository<String> stringRepo = new InMemoryRepository<>();
stringRepo.save("Hello");
stringRepo.save("World");

Repository<Integer> intRepo = new InMemoryRepository<>();
intRepo.save(100);
intRepo.save(200);
```

### 21. How do you create a generic collection utility?
```java
public class CollectionUtils {
    
    // Generic method to filter collection
    public static <T> List<T> filter(Collection<T> collection, Predicate<T> predicate) {
        List<T> result = new ArrayList<>();
        for (T item : collection) {
            if (predicate.test(item)) {
                result.add(item);
            }
        }
        return result;
    }
    
    // Generic method to map collection
    public static <T, R> List<R> map(Collection<T> collection, Function<T, R> mapper) {
        List<R> result = new ArrayList<>();
        for (T item : collection) {
            result.add(mapper.apply(item));
        }
        return result;
    }
    
    // Generic method to reduce collection
    public static <T> T reduce(Collection<T> collection, BinaryOperator<T> accumulator) {
        Iterator<T> iterator = collection.iterator();
        if (!iterator.hasNext()) {
            throw new IllegalArgumentException("Empty collection");
        }
        
        T result = iterator.next();
        while (iterator.hasNext()) {
            result = accumulator.apply(result, iterator.next());
        }
        return result;
    }
    
    // Generic method to find first matching element
    public static <T> Optional<T> findFirst(Collection<T> collection, Predicate<T> predicate) {
        for (T item : collection) {
            if (predicate.test(item)) {
                return Optional.of(item);
            }
        }
        return Optional.empty();
    }
}
```

### 22. How do you implement a generic builder pattern?
```java
public class GenericBuilder<T> {
    private final T instance;
    private final Class<T> clazz;
    
    private GenericBuilder(Class<T> clazz) {
        this.clazz = clazz;
        try {
            this.instance = clazz.newInstance();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    
    public static <T> GenericBuilder<T> of(Class<T> clazz) {
        return new GenericBuilder<>(clazz);
    }
    
    public <U> GenericBuilder<T> with(BiConsumer<T, U> setter, U value) {
        setter.accept(instance, value);
        return this;
    }
    
    public T build() {
        return instance;
    }
}

// Usage
class Person {
    private String name;
    private int age;
    private String email;
    
    // Setters
    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setEmail(String email) { this.email = email; }
    
    // Getters and toString
}

Person person = GenericBuilder.of(Person.class)
    .with(Person::setName, "John Doe")
    .with(Person::setAge, 30)
    .with(Person::setEmail, "john@example.com")
    .build();
```

### 23. How do you handle multiple bounds?
```java
// Multiple bounds with extends
public class MultiBound<T extends Comparable<T> & Serializable> {
    private T item;
    
    public MultiBound(T item) {
        this.item = item;
    }
    
    public T getItem() {
        return item;
    }
    
    public int compare(T other) {
        return item.compareTo(other);
    }
}

// Generic method with multiple bounds
public static <T extends Number & Comparable<T>> T maxNumber(List<T> numbers) {
    T max = numbers.get(0);
    for (T num : numbers) {
        if (num.compareTo(max) > 0) {
            max = num;
        }
    }
    return max;
}
```

### 24. How do you create a generic cache?
```java
public class GenericCache<K, V> {
    private final Map<K, V> cache = new HashMap<>();
    private final Function<K, V> loader;
    private final int maxSize;
    
    public GenericCache(Function<K, V> loader, int maxSize) {
        this.loader = loader;
        this.maxSize = maxSize;
    }
    
    public V get(K key) {
        V value = cache.get(key);
        if (value == null) {
            value = loader.apply(key);
            if (cache.size() >= maxSize) {
                // Remove oldest entry (simplified)
                K firstKey = cache.keySet().iterator().next();
                cache.remove(firstKey);
            }
            cache.put(key, value);
        }
        return value;
    }
    
    public void clear() {
        cache.clear();
    }
    
    public int size() {
        return cache.size();
    }
}

// Usage
GenericCache<String, String> fileCache = new GenericCache<>(
    filename -> readFile(filename), 
    100
);

String content = fileCache.get("config.txt");
```

### 25. How do you implement generic serialization?
```java
public class GenericSerializer<T> {
    private final Gson gson = new Gson();
    
    public String serialize(T object) {
        return gson.toJson(object);
    }
    
    public T deserialize(String json, Class<T> clazz) {
        return gson.fromJson(json, clazz);
    }
    
    // For generic types like List<T>
    public String serializeList(List<T> list) {
        return gson.toJson(list);
    }
    
    public List<T> deserializeList(String json, Class<T> elementClass) {
        Type listType = TypeToken.getParameterized(List.class, elementClass).getType();
        return gson.fromJson(json, listType);
    }
}

// Usage
GenericSerializer<Person> serializer = new GenericSerializer<>();
Person person = new Person("John", 30);
String json = serializer.serialize(person);
Person deserialized = serializer.deserialize(json, Person.class);
```

## Performance Questions

### 26. What is the performance impact of generics?
**Compile-Time Only**: Generics have no runtime performance impact
- **Type Erasure**: Generic types are erased at compile time
- **No Overhead**: No additional runtime cost
- **Same Bytecode**: Generic and non-generic code compile to similar bytecode
- **Optimizations**: JVM can optimize generic code effectively

### 27. How do generics affect memory usage?
**No Additional Memory**: Generics don't use extra memory at runtime
- **Type Information Lost**: Type parameters are erased
- **Same Objects**: Objects are the same size regardless of generics
- **Compile-Time Only**: Type checking happens at compile time

### 28. What are the best practices for using generics?
**Use Generic Types**: Prefer generic types over raw types
**Be Specific**: Use specific type parameters when possible
**Follow Conventions**: Use standard type parameter names (T, E, K, V)
**Use Wildcards**: Use wildcards for flexibility
**Avoid Over-Generification**: Don't make everything generic
**Document Constraints**: Document type parameter bounds

### 29. How do you debug generic code?
**Type Erasure Challenges**: Debugging is harder due to type erasure
- **Compile-Time Errors**: Most issues caught at compile time
- **Runtime Errors**: May appear as ClassCastException
- **IDE Support**: Modern IDEs provide good generic support
- **Logging**: Add logging to understand type flow

### 30. How do generics interact with reflection?
**Limited Reflection**: Generic information is mostly lost at runtime
```java
public class ReflectionExample {
    public static void inspectGenericType(Object obj) {
        Class<?> clazz = obj.getClass();
        
        // Can't get generic type information directly
        Type genericSuperclass = clazz.getGenericSuperclass();
        if (genericSuperclass instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) genericSuperclass;
            Type[] typeArguments = parameterizedType.getActualTypeArguments();
            System.out.println("Type arguments: " + Arrays.toString(typeArguments));
        }
    }
}
```

## Real-World Scenarios

### 31. How would you implement a generic repository pattern?
```java
public interface GenericRepository<T, ID> {
    T save(T entity);
    Optional<T> findById(ID id);
    List<T> findAll();
    void deleteById(ID id);
    List<T> findAll(Specification<T> specification);
}

public abstract class AbstractGenericRepository<T, ID> implements GenericRepository<T, ID> {
    protected final Map<ID, T> storage = new ConcurrentHashMap<>();
    
    @Override
    public T save(T entity) {
        ID id = extractId(entity);
        storage.put(id, entity);
        return entity;
    }
    
    @Override
    public Optional<T> findById(ID id) {
        return Optional.ofNullable(storage.get(id));
    }
    
    @Override
    public List<T> findAll() {
        return new ArrayList<>(storage.values());
    }
    
    @Override
    public void deleteById(ID id) {
        storage.remove(id);
    }
    
    protected abstract ID extractId(T entity);
}
```

### 32. How would you implement a generic event system?
```java
public class EventBus {
    private final Map<Class<?>, List<Consumer<?>>> subscribers = new ConcurrentHashMap<>();
    
    @SuppressWarnings("unchecked")
    public <T> void subscribe(Class<T> eventType, Consumer<T> handler) {
        subscribers.computeIfAbsent(eventType, k -> new ArrayList<>()).add(handler);
    }
    
    @SuppressWarnings("unchecked")
    public <T> void publish(T event) {
        Class<?> eventType = event.getClass();
        List<Consumer<?>> handlers = subscribers.get(eventType);
        
        if (handlers != null) {
            for (Consumer<?> handler : handlers) {
                ((Consumer<T>) handler).accept(event);
            }
        }
    }
}

// Usage
EventBus eventBus = new EventBus();
eventBus.subscribe(String.class, message -> System.out.println("String event: " + message));
eventBus.subscribe(Integer.class, number -> System.out.println("Integer event: " + number));

eventBus.publish("Hello World");
eventBus.publish(42);
```

### 33. How would you implement a generic tree structure?
```java
public class GenericTreeNode<T> {
    private T data;
    private GenericTreeNode<T> parent;
    private List<GenericTreeNode<T>> children = new ArrayList<>();
    
    public GenericTreeNode(T data) {
        this.data = data;
    }
    
    public void addChild(GenericTreeNode<T> child) {
        child.parent = this;
        children.add(child);
    }
    
    public void removeChild(GenericTreeNode<T> child) {
        children.remove(child);
        if (child.parent == this) {
            child.parent = null;
        }
    }
    
    public boolean isLeaf() {
        return children.isEmpty();
    }
    
    public boolean isRoot() {
        return parent == null;
    }
    
    public int getDepth() {
        int depth = 0;
        GenericTreeNode<T> current = this;
        while (current.parent != null) {
            depth++;
            current = current.parent;
        }
        return depth;
    }
    
    // Getters and setters
    public T getData() { return data; }
    public void setData(T data) { this.data = data; }
    public GenericTreeNode<T> getParent() { return parent; }
    public List<GenericTreeNode<T>> getChildren() { return children; }
}
```

### 34. How would you implement a generic comparator factory?
```java
public class ComparatorFactory {
    
    public static <T extends Comparable<T>> Comparator<T> naturalOrder() {
        return Comparator.naturalOrder();
    }
    
    public static <T> Comparator<T> reverseOrder() {
        return Comparator.reverseOrder();
    }
    
    public static <T, R extends Comparable<R>> Comparator<T> comparing(
            Function<T, R> keyExtractor) {
        return Comparator.comparing(keyExtractor);
    }
    
    public static <T> Comparator<T> nullsFirst(Comparator<T> comparator) {
        return Comparator.nullsFirst(comparator);
    }
    
    public static <T> Comparator<T> nullsLast(Comparator<T> comparator) {
        return Comparator.nullsLast(comparator);
    }
    
    public static <T> Comparator<T> multiField(Comparator<T>... comparators) {
        Comparator<T> result = comparators[0];
        for (int i = 1; i < comparators.length; i++) {
            result = result.thenComparing(comparators[i]);
        }
        return result;
    }
}
```

### 35. How would you implement a generic validation framework?
```java
public class Validator<T> {
    private final List<Constraint<T>> constraints = new ArrayList<>();
    
    public Validator<T> add(Constraint<T> constraint) {
        constraints.add(constraint);
        return this;
    }
    
    public ValidationResult validate(T object) {
        List<String> errors = new ArrayList<>();
        for (Constraint<T> constraint : constraints) {
            String error = constraint.validate(object);
            if (error != null) {
                errors.add(error);
            }
        }
        return new ValidationResult(errors.isEmpty(), errors);
    }
    
    @FunctionalInterface
    public interface Constraint<T> {
        String validate(T object);
    }
    
    public static class ValidationResult {
        private final boolean valid;
        private final List<String> errors;
        
        public ValidationResult(boolean valid, List<String> errors) {
            this.valid = valid;
            this.errors = errors;
        }
        
        public boolean isValid() { return valid; }
        public List<String> getErrors() { return errors; }
    }
}

// Usage
Validator<Person> personValidator = new Validator<Person>()
    .add(p -> p.getName() != null ? null : "Name is required")
    .add(p -> p.getAge() >= 0 ? null : "Age must be non-negative")
    .add(p -> p.getEmail() != null && p.getEmail().contains("@") ? null : "Valid email required");
```

## Summary

Java Generics is a powerful feature that enables type-safe programming. Key areas to master:
- **Generic Classes and Methods**: Creating reusable type-safe code
- **Wildcards**: Using extends and super for flexibility
- **Type Erasure**: Understanding compile-time vs runtime behavior
- **Bounded Type Parameters**: Constraining type parameters
- **Generic Interfaces**: Creating flexible contracts
- **PECS Principle**: Producer Extends, Consumer Super
- **Type Safety**: Compile-time type checking
- **Limitations**: Understanding what generics can't do

Understanding generics is essential for:
- Type-safe programming
- Reusable code design
- Framework development
- API design
- Collection usage
- Modern Java features

Mastering generics enables writing robust, maintainable, and type-safe Java applications.
