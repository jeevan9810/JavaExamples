# Lambda Expressions Interview Questions

## Basic Questions

### 1. What is a lambda expression?
A lambda expression is an anonymous function that can be treated as a functional interface instance. It provides a concise way to implement functional interfaces.

**Syntax**:
```java
(parameters) -> expression body
```

**Example**:
```java
Runnable r = () -> System.out.println("Hello Lambda");
Comparator<String> lengthComparator = (s1, s2) -> s1.length() - s2.length());
```

### 2. What is the difference between lambda expression and anonymous class?
**Lambda Expression**:
- Concise syntax
- No explicit class definition
- Can access effectively final variables from enclosing scope
- Automatically implements functional interface
- No boilerplate code

**Anonymous Class**:
- Full class definition
- More verbose for simple operations
- Can have additional methods and fields
- Can implement additional interfaces

### 3. What are functional interfaces in Java?
Built-in functional interfaces:
- **Predicate**: boolean test(T t)
- **Function**: R apply(T t)
- **Consumer**: void accept(T t)
- **Supplier**: T get()
- **BiFunction**: R apply(T t, U u)
- **BiConsumer**: void accept(T t, U u)
- **BiPredicate**: boolean test(T t, U u)
- **BiFunction**: R apply(T t, U u)
- **UnaryOperator**: T apply(T t)
- **BinaryOperator**: T apply(T t, T)
- **Comparator**: int compare(T t, T)
- **BiConsumer**: void accept(T t, U u)
- **BinaryOperator**: T apply(T t, T)
- **Function**: R apply(T t)
- **ToIntFunction**: int applyAsInt(T t)
- **ToLongFunction**: long applyAsLong(T t)
- **DoubleBinaryOperator**: double apply(T t, U u)
- **ToIntFunction**: int applyAsInt(T t)
- **ObjIntConsumer**: int accept(T obj, int value)
- **ObjIntConsumer**: int accept(T obj, int value)
- **ObjIntFunction**: int apply(T obj)
- **ObjLongConsumer**: void accept(T obj, long value)
- **ObjDoubleConsumer**: void accept(T obj, double value)

### 4. What is the difference between -> and ::?
**-> (double colon)**: Method reference
**::** (double colon)**: Method reference
**::** (double colon)**: Reference to static method
**::** (double colon)**: Reference to instance method

**Examples**:
```java
// Method reference to static method
Function<String, Integer> parseInt = Integer::parseInt;

// Method reference to instance method
String str = "123";
Function<String, Integer> parser = str::parseInt;
```

### 5. What is the diamond operator?
Diamond operator (<>) for type inference:
```java
// Before Java 7
Map<String, List<Integer>> map = new HashMap<>();
Map<String, List<Integer>> map2 = new HashMap<>();
```

// Java 7+
Map<String, List<Integer>> map2 = new HashMap<>();
```

## Intermediate Questions

### 6. What is method reference?
Method reference is a shorthand for lambda expressions that refers to a method:
```java
// Static method reference
Function<String, Integer> parser = Integer::parseInt;

// Instance method reference
String str = "123";
Function<String, Integer> parser = str::parseInt;
```

### 7. What is the difference between Predicate and Function?
**Predicate**: boolean test(T t)
**Function**: R apply(T t)
- Used for filtering operations

**Function**: Used for transformation operations
- Returns a value

### 8. What is the difference between Consumer and Supplier?
**Consumer**: void accept(T t)
- Used for side effects
- No return value

**Supplier**: T get()
- Used for lazy evaluation

### 9. What is the difference between BiFunction and BinaryOperator?
**BiFunction**: R apply(T t, U)
- Takes two parameters
- Returns one value

**BinaryOperator**: T apply(T t, U)
- Takes two parameters of same type
- Returns value of same type

### 10. What is the difference between UnaryOperator and BinaryOperator?
**UnaryOperator**: T apply(T t)
- Takes one parameter
- Returns same type

**BinaryOperator**: T apply(T t, U)
- Takes two parameters
- Returns value of same type

## Advanced Questions

### 11. What is the difference between Runnable and Callable?
**Runnable**:
- void run()
- Cannot return value
- Used for threading
- Can be executed by Thread

**Callable**:
- V call() throws Exception
- Returns a value
- Can return result
- Can be executed by ExecutorService

### 12. What is closure in lambda expressions?
Closure is the ability of lambda expressions to capture variables from enclosing scope:
```java
String prefix = "Hello ";
        Consumer<String> printer = s -> System.out.println(prefix + s);
        printer.accept("World"); // Captures prefix
```

### 13. What is variable capture in lambdas?
Lambda can capture:
- Local variables
- Instance variables (effectively final)
- Static variables
- Array elements
- Method parameters
- This capture enables lambdas to maintain state

### 14. What is the difference between andThen and compose?
**andThen**: Composes functions sequentially
- `f.andThen(g)` returns a function that first applies f, then g
- `f.compose(g)` returns a function that applies both functions

**compose**: Composes functions in reverse order
- `f.compose(g)` returns a function that first applies g, then f

### 15. What is the difference between Optional and null?
**Optional**: Container that may or may not contain a value
- Null-safe alternative to null references
- Methods: isPresent(), orElse(), orElseGet()
- Encourages null checks

### 16. What are the limitations of lambda expressions?
- Cannot access non-final variables from enclosing scope
- Cannot have named recursive lambda expressions
- Cannot throw checked exceptions without handles
- Cannot use this reference in static contexts
- Cannot have explicit type parameters

### 17. What are the different types of method references?
**Static method reference**: ClassName::methodName
**Instance method reference**: object::methodName
**Constructor reference: ClassName::new
**Array reference: arrayName::length
**Instance method reference**: object::methodName

### 18. What is the difference between Function and Consumer?
**Function**: R apply(T t)
**Consumer**: void accept(T t)
- Function returns value, Consumer performs action

### 19. What is the difference between Supplier and Callable?
**Supplier**: T get()
- Lazy evaluation
- No parameters, returns value when called
- Can be used for expensive operations
- Thread-safe if stateless

**Callable**: V call()
- Takes parameters, may throw exceptions
- Returns value after execution

### 20. What is the difference between IntFunction and ToIntFunction?
**IntFunction**: int applyAsInt(T t)
- Primitive specialization for int operations
- Avoids boxing/unboxing overhead

**ToIntFunction**: int applyAsInt(T t)
- May return primitive int

**Function**: R apply(T t)
- Returns object, may require boxing

## Practical Questions

### 21. How do you sort a list of objects using lambda?
```java
List<Person> people = Arrays.asList(
    new Person("Alice", 25, "Engineering"),
    new Person("Bob", 30, "Sales"),
    new Person("Charlie", 35, "Marketing")
);

// Sort by name
people.sort((p1, p2) -> p1.getName().compareTo(p2.getName()));

// Sort by age
people.sort(Comparator.comparing(Person::getAge));

// Sort by multiple criteria
people.sort(Comparator
    .thenComparing(Person::getName)
    .thenComparing(Person::getAge));
```

### 22. How do you group elements by multiple criteria?
```java
Map<String, List<Person>> byDept = people.stream()
    .collect(Collectors.groupingBy(Person::getDepartment));
        
Map<String, List<Person>> byAgeGroup = people.stream()
    .collect(Collectors.groupingBy(person -> 
        person -> person.getAge() < 30 ? "Young" : "Senior"));
```

### 23. How do you convert a List to Map?
```java
Map<String, Integer> wordCount = words.stream()
    .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
```

### 24. How do you find the first element matching a condition?
```java
Optional<String> first = list.stream()
    .filter(s -> s.startsWith("A"))
    .findFirst();
```

### 25. How do you remove duplicates from a list?
```java
List<String> unique = list.stream()
    .distinct()
    .collect(Collectors.toList());
```

## Java 8+ Stream Questions

### 26. What is the difference between map and flatMap?
**map()**: One-to-one transformation
- Preserves stream size
- Each input produces exactly one output

**flatMap()**: One-to-many transformation
- Can change stream size
- Each input can produce multiple outputs

### 27. What is the difference between anyMatch() and allMatch()?
**anyMatch()**: Returns true if any element matches predicate
- Short-circuits evaluation

**allMatch()**: Returns true only if ALL elements match predicate
- Short-circuits evaluation

### 28. What is the difference between findFirst() and findAny()?
**findFirst()**: Returns first matching element in encounter order
**findAny()**: Returns any matching element

### 29. What is the difference between reduce() and collect()?
**reduce()**: Reduces stream to single value
- Used for aggregation operations
- May not be suitable for collecting results

**collect()**: Accumulates into collections
- Better for most use cases

### 30. How do you create a custom collector?
```java
public class CustomCollector<T, A> implements Collector<T, A> {
    private Supplier<A> supplier;
    
    public CustomCollector(Supplier<A> supplier) {
        this.supplier = supplier;
    }
    
    @Override
    public Supplier<A> supplier() {
        return supplier.get();
    }
    
    @Override
    public BiConsumer<A, A> accumulator() {
        return (accumulator).accept(supplier.get());
    }
    
    @Override
    public A getResult() {
        return accumulator.get();
    }
    
    @Override
    public Collector<T, A> characteristics() {
        return Collector.Characteristics.IDENTITY;
    }
    
    @Override
    public Set<Characteristics> characteristics() {
        return Set.of(
            Collector.Characteristics.IDENTITY,
            Collector.Characteristics.CONCURRENT,
            Collector.Characteristics.UNORDERED,
            Collector.Characteristics.CONCURRENT,
            Collector.Characteristics.UNORDERED,
            Collector.Characteristics.CONCURRENT,
            Collector.Characteristics.UNORDERED,
            Collector.Characteristics.UNORDERED,
            Collector.Characteristics.UNORDERED
        );
    }
    
    @Override
    public A finish() {
        return accumulator.get();
    }
}
```

## Performance Questions

### 31. How do lambda expressions affect performance?
- **Minimal overhead** for simple operations
- **Compilation overhead** for first use
- **JIT compilation** after warm-up
- **Memory allocation** for object creation

### 32. When should you use primitive streams?
- **For primitive data**: IntStream, LongStream, DoubleStream
- **For performance-critical operations**: Use primitive streams
- **For large datasets**: Consider parallel streams

### 33. What is the impact of lambda expressions on garbage collection?
- Lambda expressions capture references to enclosing scope
- May prevent garbage collection of enclosing objects
- Can cause memory leaks if not properly managed

### 34. How do you optimize lambda performance?
- Keep lambdas short and focused
- Avoid unnecessary object creation
- Use method references when possible
- Use primitive streams for numeric operations
- Consider parallel streams for large datasets

### 35. What is the difference between sequential and parallel streams?
**Sequential**: Single-threaded, predictable order
**Parallel**: Multi-threaded, non-deterministic order
- **When to use**: Large datasets, CPU-intensive operations

### 36. How do you debug lambda expressions?
- Use descriptive variable names
- Add logging to lambdas
- Use breakpoints in IDE
- Use System.out.println() for debugging
- Create test cases for edge cases

### 37. What are the best practices for lambda expressions?
- Keep lambdas short and readable
- Use descriptive variable names
- Avoid side effects in lambdas
- Use functional interfaces appropriately
- Consider using method references when possible
- Document complex lambdas if needed

### 38. How do you handle exceptions in streams?
- Use specific exceptions in filters
- Use exception handling methods (optional, ifPresent, orElse)
- Use try-catch blocks for specific exceptions
- Handle checked exceptions appropriately

### 39. What is the difference between Optional and null?
**Optional**: Container for potentially null values
**null**: Traditional null reference
**Optional**: Type-safe null alternative

### 40. What are the common lambda pitfalls?
- Variable capture issues
- Exception handling in streams
- Side effects in pipelines
- Infinite recursion
- Performance misconceptions
- Thread safety issues

## Real-World Scenarios

### 41. How would you implement a data processing pipeline?
```java
Stream<Data> pipeline = dataSource.stream()
    .filter(this::isValid)
    .map(this::transform)
    .collect(Collectors.toList());
```

### 42. How would you implement a real-time event processor?
```java
EventProcessor processor = new EventProcessor();
eventSource.stream()
    .filter(event -> event.isValid())
    .forEach(processor::process);
```

### 43. How would you implement a file watcher service?
```java
WatchService watchService = FileSystems.getDefault().newWatchService();
Path dir = Paths.get(".");
watchService.register(dir, 
    StandardWatchEventKinds.ENTRY_CREATE,
    StandardWatchEventKinds.ENTRY_DELETE,
            StandardWatchEventKinds.ENTRY_MODIFY);
        
WatchKey key = watchService.poll(1, TimeUnit.SECONDS);
while (key != null) {
    WatchKey[] events = key.poll();
    for (WatchEvent<?> event : events) {
        System.out.println("Event: " + event.kind() + " - " + event.context());
    }
}
```

### 44. How would you implement a log analyzer?
```java
try (Stream<String> lines = Files.lines(Paths.get("app.log")) {
    Map<String, Long> errorCounts = lines.stream()
        .filter(line -> line.contains("ERROR"))
        .collect(Collectors.groupingBy(
            line -> line.split("\\s+")[0])
            .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
        );
    
    // Analyze error patterns
    errorCounts.entrySet().stream()
        .sorted(Map.Entry<String, Long> :: comparingByValue())
        .forEach(entry -> 
            System.out.println("Error " + entry.getKey() + ": " + entry.getValue() + " occurrences");
        );
}
```

## Summary

Lambda expressions are fundamental to modern Java programming and understanding them thoroughly is essential for:
- Writing clean, functional code
- Leveraging the Stream API effectively
- Implementing functional programming principles
- Building maintainable and testable code
- Creating efficient, performant applications

Mastering lambda expressions involves understanding:
- Syntax and semantics
- Functional interfaces and method references
- Variable capture and scope
- Performance considerations
- Error handling patterns
- Integration with streams and collections
- Real-world application patterns

Key areas to focus on:
- Lambda syntax and best practices
- Stream API mastery
- Performance optimization techniques
- Common pitfalls to avoid
- Integration with enterprise frameworks
