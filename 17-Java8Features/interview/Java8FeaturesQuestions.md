# Java 8 Features Interview Questions

## Basic Questions

### 1. What are the major features introduced in Java 8?
**Key features**:
- Lambda expressions and functional interfaces
- Stream API for data processing
- Optional class for null safety
- New Date/Time API (java.time)
- Default methods in interfaces
- Static methods in interfaces
- Method references
- CompletableFuture for asynchronous programming
- Nashorn JavaScript engine
- Type annotations and repeating annotations

### 2. What is a lambda expression?
A lambda expression is an anonymous function that enables functional programming in Java:
```java
// Syntax: (parameters) -> { body }
Runnable runnable = () -> System.out.println("Hello");
Predicate<String> isEmpty = s -> s.isEmpty();
BinaryOperator<Integer> add = (a, b) -> a + b;
```

### 3. What are functional interfaces?
Functional interfaces have exactly one abstract method:
```java
@FunctionalInterface
interface MyFunctionalInterface {
    void doSomething(String input);
}

// Usage
MyFunctionalInterface lambda = s -> System.out.println(s);
```

### 4. What is the difference between Predicate and Function?
**Predicate**: Takes input, returns boolean
```java
Predicate<String> isEmpty = s -> s.isEmpty();
boolean result = isEmpty.test("hello");
```

**Function**: Takes input, returns output
```java
Function<String, Integer> length = s -> s.length();
int result = length.apply("hello");
```

### 5. What is method reference?
Method reference is shorthand for lambda expressions:
```java
// Static method reference
Function<String, Integer> parser = Integer::parseInt;

// Instance method reference
String str = "hello";
Supplier<Integer> length = str::length;

// Constructor reference
Supplier<List<String>> listSupplier = ArrayList::new;
```

## Intermediate Questions

### 6. What is the Stream API?
Stream API provides a functional approach to processing collections:
```java
List<String> words = Arrays.asList("apple", "banana", "cherry");
long count = words.stream()
    .filter(s -> s.startsWith("a"))
    .count();
```

### 7. What are intermediate and terminal operations?
**Intermediate operations**: Transform stream, return new stream
- `filter()`, `map()`, `flatMap()`, `sorted()`, `distinct()`

**Terminal operations**: Consume stream, produce result
- `collect()`, `forEach()`, `reduce()`, `count()`, `min()`, `max()`

### 8. What is Optional and why is it useful?
Optional is a container that may or may not contain a non-null value:
```java
Optional<String> optional = Optional.of("hello");
optional.ifPresent(s -> System.out.println(s));
String result = optional.orElse("default");
```

### 9. What are default methods in interfaces?
Default methods allow interfaces to have method implementations:
```java
interface MyInterface {
    default void defaultMethod() {
        System.out.println("Default implementation");
    }
}
```

### 10. What are static methods in interfaces?
Static methods in interfaces provide utility functions:
```java
interface MyInterface {
    static MyInterface create() {
        return new MyInterface() {};
    }
}
```

## Advanced Questions

### 11. How do you handle exceptions in lambda expressions?
```java
// Using wrapper methods
Function<String, Integer> safeParse = s -> {
    try {
        return Integer.parseInt(s);
    } catch (NumberFormatException e) {
        return 0; // default value
    }
};

// Using custom functional interface
@FunctionalInterface
interface ExceptionalFunction<T, R> {
    R apply(T t) throws Exception;
}

ExceptionalFunction<String, Integer> parser = Integer::parseInt;
```

### 12. What is the difference between map() and flatMap()?
**map()**: One-to-one transformation
```java
Stream<String> words = Stream.of("hello", "world");
Stream<Integer> lengths = words.map(String::length); // [5, 5]
```

**flatMap()**: One-to-many transformation
```java
Stream<List<String>> lists = Stream.of(Arrays.asList("a", "b"), Arrays.asList("c", "d"));
Stream<String> flattened = lists.flatMap(List::stream); // ["a", "b", "c", "d"]
```

### 13. What are primitive streams?
Specialized streams for primitive types to avoid boxing:
```java
IntStream intStream = IntStream.range(1, 5);
LongStream longStream = LongStream.of(1L, 2L, 3L);
DoubleStream doubleStream = DoubleStream.generate(Math::random);
```

### 14. How does CompletableFuture work?
CompletableFuture enables asynchronous programming:
```java
CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> {
    // Long-running task
    return "Result";
});

CompletableFuture<String> chained = future
    .thenApply(String::toUpperCase)
    .thenCompose(result -> CompletableFuture.supplyAsync(() -> result + " processed"));
```

### 15. What are the new Date/Time API classes?
**Key classes**:
- `LocalDate` - Date without time
- `LocalTime` - Time without date
- `LocalDateTime` - Date and time
- `ZonedDateTime` - Date and time with timezone
- `Period` - Date-based amount
- `Duration` - Time-based amount

## Practical Questions

### 16. How would you filter and transform a list using streams?
```java
List<String> words = Arrays.asList("apple", "banana", "cherry", "date");
List<String> result = words.stream()
    .filter(s -> s.length() > 5)
    .map(String::toUpperCase)
    .sorted()
    .collect(Collectors.toList());
```

### 17. How would you group and aggregate data using collectors?
```java
List<Transaction> transactions = getTransactions();
Map<String, Double> totalByCategory = transactions.stream()
    .collect(Collectors.groupingBy(
        Transaction::getCategory,
        Collectors.summingDouble(Transaction::getAmount)
    ));
```

### 18. How would you handle null values using Optional?
```java
public String getUserName(User user) {
    return Optional.ofNullable(user)
        .map(User::getName)
        .map(String::toUpperCase)
        .orElse("UNKNOWN");
}
```

### 19. How would you create parallel streams?
```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
long sum = numbers.parallelStream()
    .mapToLong(n -> n * n)
    .sum();
```

### 20. How would you use the new Date/Time API?
```java
// Create date and time
LocalDateTime now = LocalDateTime.now();
LocalDate birthday = LocalDate.of(1990, Month.JANUARY, 15);

// Calculate period
Period age = Period.between(birthday, now);
System.out.println("Age: " + age.getYears() + " years");

// Format date
DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
String formatted = now.format(formatter);
```

## Stream API Specific Questions

### 21. What is the difference between findFirst() and findAny()?
**findFirst()**: Returns first element in encounter order
**findAny()**: Returns any element (undefined order, useful with parallel streams)

### 22. What are custom collectors?
Collectors allow custom reduction operations:
```java
Collector<String, ?, String> joining = Collector.of(
    StringBuilder::new,
    (sb, s) -> {
        if (sb.length() > 0) sb.append(", ");
        sb.append(s);
    },
    StringBuilder::append,
    StringBuilder::toString
);
```

### 23. What is the difference between groupingBy() and partitioningBy()?
**groupingBy()**: Groups by classifier function
```java
Map<Integer, List<String>> byLength = words.stream()
    .collect(Collectors.groupingBy(String::length));
```

**partitioningBy()**: Groups by predicate (two groups)
```java
Map<Boolean, List<String>> partitioned = words.stream()
    .collect(Collectors.partitioningBy(s -> s.length() > 5));
```

### 24. How do you handle infinite streams?
```java
// Generate infinite stream with limit
Stream<Integer> limited = Stream.generate(() -> (int) (Math.random() * 100))
    .limit(10);

// Iterate with condition
Stream<Integer> evenNumbers = Stream.iterate(0, n -> n + 2)
    .limit(10);
```

### 25. What are short-circuiting operations?
Operations that don't need to process entire stream:
- `findFirst()`, `findAny()`
- `limit()`, `skip()`
- `anyMatch()`, `allMatch()`, `noneMatch()`

## Optional Specific Questions

### 26. How do you create Optional instances?
```java
Optional<String> nonNull = Optional.of("value");
Optional<String> nullable = Optional.ofNullable("value");
Optional<String> empty = Optional.empty();
```

### 27. What are the Optional methods?
**Transformation**: `map()`, `flatMap()`, `filter()`
**Terminal**: `ifPresent()`, `orElse()`, `orElseGet()`, `orElseThrow()`
**Utility**: `isPresent()`, `isEmpty()`, `or()`

### 28. How do you chain Optional operations?
```java
Optional<String> result = Optional.of("hello")
    .filter(s -> s.length() > 3)
    .map(String::toUpperCase)
    .map(s -> s + " WORLD");
```

### 29. What is the difference between orElse() and orElseGet()?
**orElse()**: Always evaluates default value
**orElseGet()**: Evaluates supplier only if Optional is empty

### 30. How do you convert between Optional and Stream?
```java
// Optional to Stream
Optional<String> optional = Optional.of("hello");
Stream<String> stream = optional.stream();

// Stream to Optional
Stream<String> stream = Stream.of("a", "b", "c");
Optional<String> first = stream.findFirst();
```

## Date/Time API Questions

### 31. What are the advantages of the new Date/Time API?
- **Immutable**: Thread-safe by design
- **Fluent API**: Method chaining
- **Clear separation**: Date, time, datetime, timezone
- **Better parsing**: Improved date parsing and formatting
- **Type safety**: Specific types for different use cases

### 32. How do you work with timezones?
```java
ZonedDateTime utc = ZonedDateTime.now(ZoneId.of("UTC"));
ZonedDateTime tokyo = ZonedDateTime.now(ZoneId.of("Asia/Tokyo"));

// Convert between timezones
ZonedDateTime converted = utc.withZoneSameInstant(ZoneId.of("Asia/Tokyo"));
```

### 33. What is the difference between Period and Duration?
**Period**: Date-based amount (years, months, days)
**Duration**: Time-based amount (hours, minutes, seconds)

### 34. How do you format and parse dates?
```java
DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
String formatted = LocalDateTime.now().format(formatter);
LocalDateTime parsed = LocalDateTime.parse("2023-12-25 10:30:00", formatter);
```

### 35. What are temporal adjusters?
Utilities for common date calculations:
```java
LocalDate nextMonday = LocalDate.now()
    .with(TemporalAdjusters.next(DayOfWeek.MONDAY));
LocalDate lastDayOfMonth = LocalDate.now()
    .with(TemporalAdjusters.lastDayOfMonth());
```

## Functional Programming Questions

### 36. What are the key functional interfaces in Java 8?
- **Predicate**: `boolean test(T t)`
- **Function**: `R apply(T t)`
- **Consumer**: `void accept(T t)`
- **Supplier**: `T get()`
- **BinaryOperator**: `T apply(T t1, T t2)`
- **BiPredicate**: `boolean test(T t, U u)`
- **BiFunction**: `R apply(T t, U u)`

### 37. How do you create higher-order functions?
```java
// Function that returns a function
Function<Integer, Function<Integer, Integer>> createMultiplier() {
    return multiplier -> operand -> operand * multiplier;
}

Function<Integer, Integer> doubler = createMultiplier().apply(2);
int result = doubler.apply(5); // 10
```

### 38. What is function composition?
```java
Function<String, Integer> length = String::length;
Function<Integer, String> toString = Object::toString;

// Compose functions
Function<String, String> composed = length.andThen(toString);
String result = composed.apply("hello"); // "5"
```

### 39. How do you implement currying?
```java
// Transform function with multiple parameters
BiFunction<String, String, String> concat = (a, b) -> a + b;
Function<String, Function<String, String>> curried = 
    a -> b -> concat.apply(a, b);

Function<String, String> addHello = curried.apply("Hello ");
String result = addHello.apply("World"); // "Hello World"
```

### 40. What are the best practices for using lambda expressions?
- Keep lambda expressions short and focused
- Use method references when possible
- Avoid side effects in lambda expressions
- Use effectively final variables from enclosing scope
- Use appropriate functional interfaces
- Consider readability and maintainability

## Performance Questions

### 41. What are the performance considerations for streams?
- **Overhead**: Streams have some overhead compared to loops
- **Parallel streams**: Only beneficial for large datasets
- **Boxing**: Use primitive streams for numeric operations
- **Short-circuiting**: Use operations that don't process entire stream
- **Lazy evaluation**: Operations are only executed when needed

### 42. When should you use parallel streams?
- Large datasets (typically > 10,000 elements)
- CPU-intensive operations
- Independent operations (no shared state)
- Order doesn't matter or can be preserved

### 43. How do you optimize stream performance?
```java
// Use primitive streams
IntStream intStream = list.stream().mapToInt(Integer::intValue);

// Use method references
list.stream().map(String::length);

// Avoid boxing
list.stream().mapToInt(String::length);

// Use appropriate collectors
list.stream().collect(Collectors.toList()); // Better than toCollection()
```

### 44. What is the cost of lambda expressions?
- **Memory allocation**: Lambda objects are allocated
- **Captured variables**: May prevent some optimizations
- **Invocation**: Similar to method call overhead
- **JIT optimization**: Hot lambda methods get optimized over time

### 45. How do you profile stream operations?
```java
// Measure execution time
long startTime = System.nanoTime();
List<String> result = list.stream()
    .filter(s -> s.length() > 5)
    .map(String::toUpperCase)
    .collect(Collectors.toList());
long endTime = System.nanoTime();
System.out.println("Time: " + (endTime - startTime) + " ns");
```

## Real-World Scenarios

### 46. How would you implement data processing pipeline?
```java
List<Order> orders = getOrders();
Map<String, Double> revenueByProduct = orders.stream()
    .filter(order -> order.getStatus() == OrderStatus.COMPLETED)
    .flatMap(order -> order.getItems().stream())
    .collect(Collectors.groupingBy(
        Item::getProduct,
        Collectors.summingDouble(item -> item.getPrice() * item.getQuantity())
    ));
```

### 47. How would you implement a search functionality?
```java
List<Product> products = getProducts();
String searchTerm = "laptop";

List<Product> results = products.stream()
    .filter(product -> product.getName().toLowerCase().contains(searchTerm.toLowerCase()))
    .sorted(Comparator.comparingDouble(Product::getPrice))
    .collect(Collectors.toList());
```

### 48. How would you implement data validation?
```java
public ValidationResult validate(User user) {
    return Optional.ofNullable(user)
        .filter(u -> u.getName() != null && !u.getName().trim().isEmpty())
        .filter(u -> u.getEmail() != null && u.getEmail().contains("@"))
        .filter(u -> u.getAge() >= 18)
        .map(u -> new ValidationResult(true, Collections.emptyList()))
        .orElse(new ValidationResult(false, Arrays.asList("Invalid user data")));
}
```

### 49. How would you implement batch processing?
```java
List<File> files = getFiles();
files.parallelStream()
    .map(this::processFile)
    .filter(Objects::nonNull)
    .collect(Collectors.toList());
```

### 50. How would you implement reactive programming patterns?
```java
Publisher<String> publisher = new EventPublisher<>();
publisher.subscribe(data -> System.out.println("Received: " + data));
publisher.subscribe(data -> System.out.println("Also received: " + data));

CompletableFuture<Void> future = CompletableFuture.supplyAsync(() -> {
    publisher.publish("Hello World");
    return null;
});
```

## Summary

Java 8 introduced revolutionary features that enable:
- **Functional programming**: Lambda expressions and streams
- **Null safety**: Optional class and better null handling
- **Modern date/time**: Comprehensive date/time API
- **Interface evolution**: Default and static methods
- **Asynchronous programming**: CompletableFuture
- **JavaScript integration**: Nashorn engine

Key areas to master:
- Lambda expressions and method references
- Stream API operations and collectors
- Optional usage patterns
- New Date/Time API classes
- Functional interface design
- Performance considerations
- Real-world application patterns

Understanding Java 8 features is essential for:
- Modern Java development
- Functional programming paradigms
- Data processing and analysis
- Asynchronous programming
- Clean, maintainable code

Java 8 represents the most significant evolution of the Java language, enabling more expressive, concise, and functional programming approaches.
