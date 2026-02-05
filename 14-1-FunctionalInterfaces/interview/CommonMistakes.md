# Common Mistakes with Functional Interfaces

## 1. Not Understanding Variable Capture

### Mistake
```java
// Trying to modify local variables
int counter = 0;
list.forEach(item -> {
    counter++; // Error: Variable must be effectively final
});
```

### Problem
Lambda expressions can only capture effectively final variables from enclosing scope.

### Solution
```java
// Use atomic types for mutable state
AtomicInteger counter = new AtomicInteger(0);
list.forEach(item -> {
    counter.incrementAndGet();
});

// Or use streams for counting
long count = list.stream().count();
```

### Best Practice
Use atomic types or redesign to avoid mutable state in lambdas.

## 2. Side Effects in Streams

### Mistake
```java
List<Integer> results = new ArrayList<>();
numbers.stream()
    .map(n -> {
        results.add(n * 2); // Side effect in stream
        return n;
    })
    .collect(Collectors.toList());
```

### Problem
Side effects in streams can cause unpredictable behavior and make code hard to test.

### Solution
```java
// Use collect instead of side effects
List<Integer> results = numbers.stream()
    .map(n -> n * 2)
    .collect(Collectors.toList());
```

### Best Practice
Avoid side effects in stream operations; use collect() for accumulation.

## 3. Not Using Method References

### Mistake
```java
list.stream()
    .map(s -> s.toUpperCase())
    .collect(Collectors.toList());

list.stream()
    .filter(s -> s.length() > 5)
    .collect(Collectors.toList());
```

### Problem
Missing opportunity to use more concise method references.

### Solution
```java
list.stream()
    .map(String::toUpperCase)
    .collect(Collectors.toList());

list.stream()
    .filter(s -> s.length() > 5)
    .collect(Collectors.toList());
```

### Best Practice
Use method references when lambda expressions are simple method calls.

## 4. Exception Handling in Streams

### Mistake
```java
// Not handling checked exceptions
List<Integer> numbers = Arrays.asList("1", "2", "three", "4");
List<Integer> parsed = numbers.stream()
    .map(Integer::parseInt) // Can throw NumberFormatException
    .collect(Collectors.toList());
```

### Problem
Checked exceptions must be handled in lambda expressions.

### Solution
```java
// Handle exceptions properly
List<Integer> parsed = numbers.stream()
    .map(s -> {
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {
            return 0; // Default value
        }
    })
    .collect(Collectors.toList());

// Or use helper method
List<Integer> parsed = numbers.stream()
    .map(FunctionalMistakes::safeParseInt)
    .collect(Collectors.toList());
```

### Best Practice
Always handle checked exceptions in lambda expressions appropriately.

## 5. Using Wrong Functional Interface

### Mistake
```java
// Using Function when Predicate is needed
list.stream()
    .filter(s -> s.length() > 5) // Should use Predicate
    .collect(Collectors.toList());

// Using Consumer when Function is needed
list.stream()
    .map(s -> {
        System.out.println(s); // Should use Function
        return s.toUpperCase();
    })
    .collect(Collectors.toList());
```

### Problem
Using wrong functional interface leads to incorrect behavior.

### Solution
```java
// Use appropriate functional interfaces
list.stream()
    .filter(s -> s.length() > 5) // Predicate is correct
    .collect(Collectors.toList());

list.stream()
    .map(String::toUpperCase) // Function is correct
    .collect(Collectors.toList());
```

### Best Practice
Choose the right functional interface for the operation.

## 6. Infinite Recursion

### Mistake
```java
// Recursive lambda without base case
Supplier<Integer> factorial = () -> {
    if (n <= 1) return 1;
    return n * factorial.get(); // StackOverflowError
};
```

### Problem
Recursive lambdas can cause stack overflow without proper base cases.

### Solution
```java
// Use helper method for recursion
public static int factorial(int n) {
    if (n <= 1) return 1;
    return n * factorial(n - 1);
}

// Or use iterative approach
IntFunction<Integer> factorial = n -> {
    int result = 1;
    for (int i = 2; i <= n; i++) {
        result *= i;
    }
    return result;
};
```

### Best Practice
Use helper methods or iterative approaches for recursive operations.

## 7. Not Understanding Stream Laziness

### Mistake
```java
// Assuming eager evaluation
Stream<Integer> stream = list.stream()
    .filter(n -> {
        System.out.println("Filtering: " + n);
        return n > 5;
    });
// No terminal operation - no filtering happens
```

### Problem
Streams are lazy; operations only execute when terminal operation is called.

### Solution
```java
// Add terminal operation
List<Integer> result = list.stream()
    .filter(n -> {
        System.out.println("Filtering: " + n);
        return n > 5;
    })
    .collect(Collectors.toList()); // Terminal operation triggers filtering
```

### Best Practice
Remember that streams are lazy; add terminal operations to trigger processing.

## 8. Modifying Collection While Streaming

### Mistake
```java
// Modifying collection during iteration
list.stream()
    .filter(s -> s.startsWith("A"))
    .forEach(s -> {
        if (s.equals("Bad")) {
            list.remove(s); // ConcurrentModificationException
        }
    });
```

### Problem
Modifying collection while streaming causes ConcurrentModificationException.

### Solution
```java
// Create new collection or use removeIf
List<String> result = list.stream()
    .filter(s -> !s.equals("Bad"))
    .collect(Collectors.toList());

// Or use removeIf
list.removeIf(s -> s.equals("Bad"));
```

### Best Practice
Don't modify source collection while streaming; create new collections.

## 9. Not Using Primitive Streams

### Mistake
```java
// Using object streams for primitive operations
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
int sum = numbers.stream()
    .mapToInt(Integer::intValue)
    .sum(); // Boxing overhead
```

### Problem
Object streams have boxing/unboxing overhead for primitive operations.

### Solution
```java
// Use primitive streams
int sum = IntStream.range(1, 6).sum();

// Or create primitive stream directly
IntStream intStream = numbers.stream().mapToInt(Integer::intValue);
```

### Best Practice
Use primitive streams (IntStream, LongStream, DoubleStream) for numeric operations.

## 10. Complex Lambda Expressions

### Mistake
```java
// Too complex lambda expression
list.stream()
    .filter(s -> {
        if (s == null) return false;
        if (s.length() < 3) return false;
        if (!s.matches("[a-zA-Z]+")) return false;
        if (s.contains("bad")) return false;
        return true;
    })
    .collect(Collectors.toList());
```

### Problem
Complex lambdas are hard to read and maintain.

### Solution
```java
// Extract to helper methods
list.stream()
    .filter(Objects::nonNull)
    .filter(s -> s.length() >= 3)
    .filter(s -> s.matches("[a-zA-Z]+"))
    .filter(s -> !s.contains("bad"))
    .collect(Collectors.toList());

// Or create composite predicate
Predicate<String> isValid = Objects::nonNull
    .and(s -> s.length() >= 3)
    .and(s -> s.matches("[a-zA-Z]+"))
    .and(s -> !s.contains("bad"));

list.stream().filter(isValid).collect(Collectors.toList());
```

### Best Practice
Keep lambda expressions short and focused; extract complex logic to helper methods.

## 11. Not Understanding Optional

### Mistake
```java
// Using Optional incorrectly
Optional<String> optional = Optional.of("Hello");
if (optional.isPresent()) {
    System.out.println(optional.get()); // Redundant
}

// Using get() without checking
String value = optional.get(); // May throw NoSuchElementException
```

### Problem
Optional is often used incorrectly, leading to verbose or unsafe code.

### Solution
```java
// Use Optional methods properly
Optional<String> optional = Optional.of("Hello");
optional.ifPresent(System.out::println);

// Use orElse for default values
String value = optional.orElse("Default");

// Use orElseGet for lazy evaluation
String value = optional.orElseGet(() -> computeDefaultValue());
```

### Best Practice
Use Optional methods (ifPresent, orElse, orElseGet, map, filter) instead of get().

## 12. Parallel Stream Misuse

### Mistake
```java
// Using parallel streams inappropriately
List<String> smallList = Arrays.asList("a", "b", "c");
List<String> result = smallList.parallelStream()
    .map(String::toUpperCase)
    .collect(Collectors.toList()); // Overhead outweighs benefits
```

### Problem
Parallel streams have overhead; not beneficial for small datasets.

### Solution
```java
// Use sequential streams for small datasets
List<String> result = smallList.stream()
    .map(String::toUpperCase)
    .collect(Collectors.toList());

// Use parallel streams only for large datasets
if (list.size() > 10000) {
    result = list.parallelStream()
        .map(String::toUpperCase)
        .collect(Collectors.toList());
}
```

### Best Practice
Use parallel streams only for large datasets and CPU-intensive operations.

## 13. Not Closing Resources

### Mistake
```java
// Not closing stream resources
try (Stream<String> lines = Files.lines(path)) {
    lines.forEach(System.out::println);
} // Stream not closed if exception occurs before try-with-resources
```

### Problem
Stream resources may not be properly closed.

### Solution
```java
// Use try-with-resources properly
try (Stream<String> lines = Files.lines(path)) {
    lines.forEach(System.out::println);
} // Automatically closed

// Or collect to avoid keeping stream open
List<String> lines = Files.lines(path)
    .collect(Collectors.toList());
```

### Best Practice
Always close stream resources, especially for file operations.

## 14. Using This in Static Context

### Mistake
```java
public class Example {
    private String name = "Default";
    
    public static void staticMethod() {
        Runnable r = () -> {
            System.out.println(this.name); // Error: Cannot use this in static context
        };
    }
}
```

### Problem
Cannot use 'this' reference in static contexts.

### Solution
```java
public class Example {
    private static String staticName = "Default";
    
    public static void staticMethod() {
        Runnable r = () -> {
            System.out.println(staticName); // Use static variable
        };
    }
    
    public void instanceMethod() {
        Runnable r = () -> {
            System.out.println(this.name); // OK in instance method
        };
    }
}
```

### Best Practice
Be aware of context when using 'this' in lambda expressions.

## 15. Not Understanding Functional Interface Inference

### Mistake
```java
// Ambiguous functional interface
Comparator<String> comparator = (s1, s2) -> s1.compareTo(s2));
BiFunction<String, String, Integer> comparator2 = (s1, s2) -> s1.compareTo(s2);
```

### Problem
Type inference can be ambiguous with similar functional interfaces.

### Solution
```java
// Be explicit about functional interface
Comparator<String> comparator = (s1, s2) -> s1.compareTo(s2);
BiFunction<String, String, Integer> comparator2 = (s1, s2) -> s1.compareTo(s2);

// Or use method references
Comparator<String> comparator = String::compareTo;
```

### Best Practice
Be explicit about functional interface types when ambiguity exists.

## 16. Infinite Streams Without Limit

### Mistake
```java
// Creating infinite stream without limit
Stream<Integer> infinite = Stream.generate(() -> 1);
infinite.forEach(System.out::println); // Never terminates
```

### Problem
Infinite streams without limits cause infinite loops.

### Solution
```java
// Always limit infinite streams
Stream<Integer> limited = Stream.generate(() -> 1).limit(100);
limited.forEach(System.out::println);

// Or use short-circuiting operations
Optional<Integer> first = Stream.generate(() -> 1)
    .filter(n -> n > 100)
    .findFirst();
```

### Best Practice
Always limit infinite streams or use short-circuiting operations.

## 17. Not Understanding Stream Characteristics

### Mistake
```java
// Assuming order is preserved in parallel streams
List<Integer> result = list.parallelStream()
    .map(n -> n * 2)
    .collect(Collectors.toList()); // Order not guaranteed
```

### Problem
Parallel streams don't preserve encounter order by default.

### Solution
```java
// Use forEachOrdered if order matters
List<Integer> result = list.parallelStream()
    .map(n -> n * 2)
    .collect(Collectors.toList()); // Order preserved with toList

// Or use forEachOrdered for terminal operations
list.parallelStream()
    .map(n -> n * 2)
    .forEachOrdered(System.out::println);
```

### Best Practice
Be aware of stream characteristics, especially with parallel streams.

## 18. Memory Leaks with Variable Capture

### Mistake
```java
// Capturing large objects unnecessarily
public class Processor {
    private List<LargeObject> cache = new ArrayList<>();
    
    public void process() {
        data.stream()
            .map(item -> {
                // Captures entire cache object
                return cache.contains(item) ? item : new LargeObject(item);
            })
            .collect(Collectors.toList());
    }
}
```

### Problem
Capturing large objects can prevent garbage collection.

### Solution
```java
// Capture only what's needed
public class Processor {
    private List<LargeObject> cache = new ArrayList<>();
    
    public void process() {
        Set<LargeObject> cacheSet = new HashSet<>(cache);
        data.stream()
            .map(item -> {
                // Capture only the set
                return cacheSet.contains(item) ? item : new LargeObject(item);
            })
            .collect(Collectors.toList());
    }
}
```

### Best Practice
Capture only necessary variables to avoid memory leaks.

## 19. Not Using Optional Properly

### Mistake
```java
// Using Optional as replacement for null checks
Optional<String> optional = Optional.ofNullable(getString());
if (optional.isPresent()) {
    return optional.get();
} else {
    return "Default";
}
```

### Problem
Verbose Optional usage defeats its purpose.

### Solution
```java
// Use Optional methods effectively
Optional<String> optional = Optional.ofNullable(getString());
return optional.orElse("Default");

// Or use map for transformation
return optional.map(String::toUpperCase)
               .orElse("DEFAULT");
```

### Best Practice
Use Optional methods (orElse, orElseGet, map, filter) effectively.

## 20. Not Understanding Lambda Serialization

### Mistake
```java
// Trying to serialize lambda expressions
try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("lambda.ser"))) {
    Runnable r = () -> System.out.println("Hello");
    oos.writeObject(r); // May fail if lambda captures non-serializable state
}
```

### Problem
Lambda expressions can only be serialized if they don't capture non-serializable state.

### Solution
```java
// Ensure captured state is serializable
public class SerializableRunnable implements Runnable, Serializable {
    @Override
    public void run() {
        System.out.println("Hello");
    }
}

// Or use method references to serializable methods
Runnable r = this::serializableMethod;
```

### Best Practice
Be aware of serialization requirements for lambda expressions.

## Prevention Strategies

### Code Review Checklist
- [ ] Variables captured are effectively final
- [ ] No side effects in stream operations
- [ ] Method references used when appropriate
- [ ] Exceptions handled properly in lambdas
- [ ] Correct functional interface used
- [ ] Primitive streams used for numeric operations
- [ ] Lambda expressions are short and focused
- [ ] Optional used correctly
- [ ] Parallel streams used appropriately
- [ ] Resources properly closed
- [ ] Infinite streams limited or short-circuited
- [ ] Stream characteristics understood
- [ ] Memory leaks avoided with variable capture

### Testing Strategies
1. **Unit Testing**: Test lambda expressions with various inputs
2. **Performance Testing**: Compare different approaches
3. **Exception Testing**: Test error handling in lambdas
4. **Concurrency Testing**: Test parallel stream behavior
5. **Memory Testing**: Check for memory leaks with variable capture

### Development Best Practices
1. **Static Analysis**: Use tools to detect lambda issues
2. **Code Reviews**: Focus on lambda correctness and performance
3. **Documentation**: Document complex lambda expressions
4. **Refactoring**: Extract complex lambdas to helper methods
5. **Performance Monitoring**: Monitor lambda performance in production

### Refactoring Guidelines
1. **Extract Complex Lambdas**: Move complex logic to helper methods
2. **Use Method References**: Replace simple method calls with references
3. **Choose Right Functional Interface**: Use appropriate functional interfaces
4. **Handle Exceptions**: Properly handle checked exceptions
5. **Optimize Performance**: Use primitive streams and appropriate stream types

By avoiding these common mistakes and following best practices, you can write efficient, maintainable, and correct functional interface usage in Java.
