# Functional Interfaces Interview Questions

## Basic Questions

### 1. What is a functional interface?
A functional interface is an interface that contains exactly one abstract method. It can have multiple default methods, static methods, or abstract methods from Object class.

```java
@FunctionalInterface
interface MyFunctionalInterface {
    void doSomething();
}
```

### 2. What is the @FunctionalInterface annotation?
The `@FunctionalInterface` annotation is used to indicate that an interface is intended to be a functional interface. It's optional but provides compile-time checking.

```java
@FunctionalInterface
interface Predicate<T> {
    boolean test(T t);
}
```

### 3. What are the built-in functional interfaces in Java 8+?
**Core interfaces**:
- `Predicate<T>`: boolean test(T t)
- `Function<T, R>`: R apply(T t)
- `Consumer<T>`: void accept(T t)
- `Supplier<T>`: T get()

**Binary interfaces**:
- `BiPredicate<T, U>`: boolean test(T t, U u)
- `BiFunction<T, U, R>`: R apply(T t, U u)
- `BiConsumer<T, U>`: void accept(T t, U u)

**Operator interfaces**:
- `UnaryOperator<T>`: T apply(T t)
- `BinaryOperator<T>`: T apply(T t, T t)

**Primitive specializations**:
- `IntPredicate`, `LongPredicate`, `DoublePredicate`
- `IntFunction<R>`, `LongFunction<R>`, `DoubleFunction<R>`
- `ToIntFunction<T>`, `ToLongFunction<T>`, `ToDoubleFunction<T>`

### 4. What is the difference between Function and Consumer?
**Function**:
- Takes input and returns output
- Used for transformations
- `R apply(T t)`

**Consumer**:
- Takes input but returns nothing
- Used for side effects
- `void accept(T t)`

### 5. What is the difference between Predicate and Function?
**Predicate**:
- Takes input and returns boolean
- Used for filtering/testing
- `boolean test(T t)`

**Function**:
- Takes input and returns any type
- Used for transformations
- `R apply(T t)`

## Intermediate Questions

### 6. What is method reference?
Method reference is a shorthand notation for a lambda expression that executes a single method.

**Types of method references**:
```java
// Static method reference
Function<String, Integer> parser = Integer::parseInt;

// Instance method reference
String str = "hello";
Function<Integer, String> substring = str::substring;

// Constructor reference
Supplier<List<String>> listSupplier = ArrayList::new;

// Array method reference
Function<String, Integer> length = String::length;
```

### 7. What is variable capture in lambda expressions?
Lambda expressions can capture variables from the enclosing scope, but they must be effectively final.

```java
String prefix = "Hello";
Consumer<String> printer = s -> System.out.println(prefix + " " + s);
// prefix is captured (must be effectively final)
```

### 8. What is the difference between andThen and compose in Function?
**andThen**:
- `f.andThen(g)` applies f first, then g
- `f.andThen(g).apply(x)` = g(f(x))

**compose**:
- `f.compose(g)` applies g first, then f
- `f.compose(g).apply(x)` = f(g(x))

### 9. What is the difference between anyMatch, allMatch, and noneMatch?
**anyMatch()**: Returns true if any element matches predicate
**allMatch()**: Returns true if all elements match predicate
**noneMatch()**: Returns true if no elements match predicate

### 10. What is the difference between Optional and null?
**Optional**:
- Container that may or may not contain value
- Type-safe alternative to null
- Methods: `isPresent()`, `orElse()`, `orElseGet()`

**null**:
- Traditional absence of value
- Can cause NullPointerException
- Requires explicit null checks

## Advanced Questions

### 11. What is a higher-order function?
A higher-order function is a function that either:
- Takes one or more functions as parameters
- Returns a function as its result

```java
// Function that returns a function
Function<Integer, Function<Integer, Integer>> createMultiplier = 
    multiplier -> operand -> operand * multiplier;

// Function that takes a function
Function<Function<Integer, Integer>, Integer> applyTwice = 
    func -> func.apply(func.apply(10));
```

### 12. What is function composition?
Function composition is combining multiple functions to create a new function.

```java
Function<String, Integer> length = String::length;
Function<Integer, String> intToString = Object::toString;
Function<String, String> composed = length.andThen(intToString);
```

### 13. What is currying?
Currying is transforming a function with multiple arguments into a sequence of functions, each taking a single argument.

```java
// Original function
BiFunction<Integer, Integer, Integer> add = (a, b) -> a + b;

// Curried version
Function<Integer, Function<Integer, Integer>> curriedAdd = 
    a -> b -> a + b;

// Partial application
Function<Integer, Integer> add5 = curriedAdd.apply(5);
int result = add5.apply(3); // 8
```

### 14. What is memoization?
Memoization is an optimization technique that stores results of expensive function calls and returns cached results when the same inputs occur again.

```java
Function<Integer, Integer> memoizedFibonacci = memoize(n -> {
    if (n <= 1) return n;
    return memoizedFibonacci.apply(n - 1) + memoizedFibonacci.apply(n - 2);
});
```

### 15. What is the difference between sequential and parallel streams?
**Sequential streams**:
- Single-threaded processing
- Predictable order
- Better for small datasets

**Parallel streams**:
- Multi-threaded processing
- Non-deterministic order
- Better for large, CPU-intensive datasets

## Practical Questions

### 16. How do you create a custom functional interface?
```java
@FunctionalInterface
interface TriFunction<T, U, V, R> {
    R apply(T t, U u, V v);
}

// Usage
TriFunction<String, String, String, String> formatter = 
    (format, start, end) -> start + " " + end + " " + format;
```

### 17. How do you handle exceptions in functional interfaces?
```java
// Using wrapper methods
Function<String, Integer> safeParse = s -> {
    try {
        return Integer.parseInt(s);
    } catch (NumberFormatException e) {
        return 0; // Default value
    }
};

// Using custom functional interface
@FunctionalInterface
interface ExceptionalFunction<T, R> {
    R apply(T t) throws Exception;
}

ExceptionalFunction<String, Integer> parse = Integer::parseInt;
```

### 18. How do you use functional interfaces with collections?
```java
List<String> words = Arrays.asList("apple", "banana", "cherry");

// Filtering with Predicate
List<String> longWords = words.stream()
    .filter(s -> s.length() > 5)
    .collect(Collectors.toList());

// Mapping with Function
List<Integer> lengths = words.stream()
    .map(String::length)
    .collect(Collectors.toList());

// Reducing with BinaryOperator
Optional<String> longest = words.stream()
    .reduce((s1, s2) -> s1.length() > s2.length() ? s1 : s2);
```

### 19. How do you create lazy evaluation with functional interfaces?
```java
class Lazy<T> {
    private final Supplier<T> supplier;
    private volatile T value;
    private volatile boolean computed;
    
    public Lazy(Supplier<T> supplier) {
        this.supplier = supplier;
    }
    
    public T get() {
        if (!computed) {
            synchronized (this) {
                if (!computed) {
                    value = supplier.get();
                    computed = true;
                }
            }
        }
        return value;
    }
}
```

### 20. How do you implement the Strategy pattern with functional interfaces?
```java
interface Strategy<T> {
    T apply(List<T> input);
}

class Calculator {
    public int calculate(List<Integer> numbers, Strategy<Integer> strategy) {
        return strategy.apply(numbers);
    }
}

// Usage
Calculator calc = new Calculator();
int sum = calc.calculate(numbers, list -> list.stream().mapToInt(Integer::intValue).sum());
int product = calc.calculate(numbers, list -> list.stream().reduce(1, (a, b) -> a * b));
```

## Java 8+ Specific Questions

### 21. What is the difference between Optional.ifPresent() and Optional.orElse()?
**ifPresent()**: Executes consumer if value is present
```java
Optional<String> opt = Optional.of("Hello");
opt.ifPresent(System.out::println); // Prints "Hello"
```

**orElse()**: Returns value if present, otherwise returns default
```java
String result = opt.orElse("Default"); // Returns "Hello"
String result = Optional.empty().orElse("Default"); // Returns "Default"
```

### 22. What are primitive specializations of functional interfaces?
Java provides primitive specializations to avoid boxing/unboxing:
- `IntPredicate`, `LongPredicate`, `DoublePredicate`
- `IntFunction<R>`, `LongFunction<R>`, `DoubleFunction<R>`
- `ToIntFunction<T>`, `ToLongFunction<T>`, `ToDoubleFunction<T>`
- `IntConsumer`, `LongConsumer`, `DoubleConsumer`
- `IntSupplier`, `LongSupplier`, `DoubleSupplier`

### 23. What is the difference between Stream.forEach() and Stream.forEachOrdered()?
**forEach()**: Processes elements in any order (parallel streams)
**forEachOrdered()**: Processes elements in encounter order

### 24. What is the difference between Comparator.comparing() and Comparator.thenComparing()?
**comparing()**: Creates comparator based on key extractor
**thenComparing()**: Chains comparators for secondary sorting

```java
List<Person> sorted = people.stream()
    .sorted(Comparator.comparing(Person::getAge)
        .thenComparing(Person::getName))
    .collect(Collectors.toList());
```

### 25. What are the default methods in functional interfaces?
Functional interfaces can have default methods:
```java
@FunctionalInterface
interface ExtendedPredicate<T> extends Predicate<T> {
    default ExtendedPredicate<T> and(Predicate<? super T> other) {
        return t -> test(t) && other.test(t);
    }
    
    default ExtendedPredicate<T> negate() {
        return t -> !test(t);
    }
}
```

## Performance Questions

### 26. What is the performance impact of lambda expressions?
- **Compilation overhead**: First use has compilation cost
- **Memory allocation**: Lambda objects are allocated
- **JIT optimization**: Hot lambda methods get optimized
- **Method references**: Generally faster than equivalent lambdas

### 27. When should you use primitive streams?
Use primitive streams when:
- Working with primitive data (int, long, double)
- Performance is critical
- Large datasets
- Avoiding boxing/unboxing overhead

### 28. What is the difference between sequential and parallel stream performance?
**Sequential**: Lower overhead, single-threaded
**Parallel**: Higher overhead, multi-threaded
- Parallel beneficial for: Large datasets, CPU-intensive operations
- Sequential better for: Small datasets, I/O-bound operations

### 29. How do you optimize functional interface usage?
- Use method references when possible
- Keep lambda expressions short
- Use primitive streams for numeric operations
- Avoid capturing large objects
- Use memoization for expensive operations

### 30. What is the impact of variable capture on performance?
- Captured variables prevent some optimizations
- Effectively final variables may cause object allocation
- Minimize captured variables for better performance

## Design Pattern Questions

### 31. How do you implement the Command pattern with functional interfaces?
```java
interface Command<T> {
    void execute(T input);
}

class TextEditor {
    public void executeCommand(String text, Command<String> command) {
        command.execute(text);
    }
}

// Usage
editor.executeCommand("Hello World", System.out::println);
editor.executeCommand("Hello World", s -> System.out.println(s.toUpperCase()));
```

### 32. How do you implement the Strategy pattern with functional interfaces?
```java
@FunctionalInterface
interface SortingStrategy<T> {
    List<T> sort(List<T> items);
}

class DataProcessor {
    public List<String> processData(List<String> data, SortingStrategy<String> strategy) {
        return strategy.sort(data);
    }
}

// Usage
processor.process(data, Collections::sort);
processor.process(data, list -> list.stream().sorted().collect(Collectors.toList()));
```

### 33. How do you implement the Template Method pattern with functional interfaces?
```java
abstract class DataProcessor<T> {
    public final void process(List<T> data) {
        List<T> filtered = filter(data);
        List<T> transformed = transform(filtered);
        T result = reduce(transformed);
        postProcess(result);
    }
    
    protected abstract List<T> filter(List<T> data);
    protected abstract List<T> transform(List<T> data);
    protected abstract T reduce(List<T> data);
    protected void postProcess(T result) { /* default implementation */ }
}

// Functional implementation
class FunctionalProcessor<T> extends DataProcessor<T> {
    private final Predicate<T> filter;
    private final Function<T, T> transformer;
    private final BinaryOperator<T> reducer;
    
    public FunctionalProcessor(Predicate<T> filter, 
                           Function<T, T> transformer,
                           BinaryOperator<T> reducer) {
        this.filter = filter;
        this.transformer = transformer;
        this.reducer = reducer;
    }
    
    @Override
    protected List<T> filter(List<T> data) {
        return data.stream().filter(filter).collect(Collectors.toList());
    }
    
    @Override
    protected List<T> transform(List<T> data) {
        return data.stream().map(transformer).collect(Collectors.toList());
    }
    
    @Override
    protected T reduce(List<T> data) {
        return data.stream().reduce(reducer).orElse(null);
    }
}
```

### 34. How do you implement the Observer pattern with functional interfaces?
```java
class EventEmitter<T> {
    private final List<Consumer<T>> listeners = new ArrayList<>();
    
    public void subscribe(Consumer<T> listener) {
        listeners.add(listener);
    }
    
    public void emit(T event) {
        listeners.forEach(listener -> listener.accept(event));
    }
}

// Usage
EventEmitter<String> emitter = new EventEmitter<>();
emitter.subscribe(message -> System.out.println("Listener 1: " + message));
emitter.subscribe(message -> System.out.println("Listener 2: " + message));
emitter.emit("Hello World");
```

### 35. How do you implement the Builder pattern with functional interfaces?
```java
class PersonBuilder {
    private String name;
    private int age;
    private String department;
    
    public static PersonBuilder builder() {
        return new PersonBuilder();
    }
    
    public PersonBuilder with(Consumer<PersonBuilder> builder) {
        builder.accept(this);
        return this;
    }
    
    public PersonBuilder name(String name) {
        this.name = name;
        return this;
    }
    
    public PersonBuilder age(int age) {
        this.age = age;
        return this;
    }
    
    public Person build() {
        return new Person(name, age, department);
    }
}

// Usage
Person person = PersonBuilder.builder()
    .with(builder -> builder.name("John").age(30))
    .build();
```

## Real-World Scenarios

### 36. How would you implement a data validation pipeline?
```java
class ValidationPipeline<T> {
    private final List<Validator<T>> validators;
    
    public ValidationPipeline(List<Validator<T>> validators) {
        this.validators = validators;
    }
    
    public ValidationResult validate(T item) {
        List<String> errors = validators.stream()
            .filter(validator -> !validator.test(item))
            .map(Validator::getErrorMessage)
            .collect(Collectors.toList());
        
        return errors.isEmpty() ? 
            ValidationResult.success(item) : 
            ValidationResult.failure(errors);
    }
}
```

### 37. How would you implement a data transformation pipeline?
```java
class TransformationPipeline<I, O> {
    private final List<Function<I, O>> transformations;
    
    public TransformationPipeline(List<Function<I, O>> transformations) {
        this.transformations = transformations;
    }
    
    public List<O> process(List<I> input) {
        return input.stream()
            .flatMap(item -> transformations.stream()
                .reduce(Optional.of(item), 
                    (opt, transformer) -> opt.map(transformer),
                    (opt1, opt2) -> opt2))
            .filter(Optional::isPresent)
            .map(Optional::get)
            .collect(Collectors.toList());
    }
}
```

### 38. How would you implement a reactive event system?
```java
class ReactiveEventSystem<T> {
    private final List<Consumer<T>> subscribers = new CopyOnWriteArrayList<>();
    
    public void subscribe(Consumer<T> subscriber) {
        subscribers.add(subscriber);
    }
    
    public void publish(T event) {
        subscribers.parallelStream().forEach(subscriber -> subscriber.accept(event));
    }
    
    public void unsubscribe(Consumer<T> subscriber) {
        subscribers.remove(subscriber);
    }
}
```

### 39. How would you implement a memoization cache?
```java
class Memoizer<T, R> {
    private final Map<T, R> cache = new ConcurrentHashMap<>();
    private final Function<T, R> function;
    
    public Memoizer(Function<T, R> function) {
        this.function = function;
    }
    
    public R get(T key) {
        return cache.computeIfAbsent(key, function);
    }
    
    public void clear() {
        cache.clear();
    }
    
    public int size() {
        return cache.size();
    }
}
```

### 40. How would you implement a functional retry mechanism?
```java
class Retryer {
    public static <T> TryResult<T> retry(Supplier<T> operation, int maxAttempts) {
        Exception lastException = null;
        
        for (int attempt = 1; attempt <= maxAttempts; attempt++) {
            try {
                T result = operation.get();
                return TryResult.success(result);
            } catch (Exception e) {
                lastException = e;
                if (attempt < maxAttempts) {
                    try {
                        Thread.sleep(100 * attempt); // Exponential backoff
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                        break;
                    }
                }
            }
        }
        
        return TryResult.failure("Failed after " + maxAttempts + " attempts: " + 
                              lastException.getMessage());
    }
}
```

## Summary

Functional interfaces are fundamental to modern Java programming and understanding them thoroughly is essential for:
- Writing clean, functional code
- Leveraging Stream API effectively
- Implementing design patterns functionally
- Building reactive and event-driven systems
- Creating maintainable and testable code

Key areas to master:
- Built-in functional interfaces and their usage
- Lambda expressions and method references
- Function composition and higher-order functions
- Performance considerations and optimizations
- Integration with streams and collections
- Error handling in functional contexts
- Design patterns with functional interfaces

Mastering functional interfaces enables developers to write more concise, expressive, and maintainable Java code while leveraging the full power of functional programming paradigms.
