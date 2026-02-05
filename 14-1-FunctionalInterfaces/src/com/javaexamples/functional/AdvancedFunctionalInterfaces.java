/**
 * AdvancedFunctionalInterfaces - Advanced functional interface concepts and patterns
 * 
 * This program demonstrates:
 * - Custom functional interfaces with generics
 * - Functional interface inheritance and composition
 * - Monadic operations with functional interfaces
 * - Recursive functional interfaces
 * - Functional interfaces for concurrent programming
 * - Functional design patterns
 * - Type-safe functional programming
 * - Performance considerations
 */

import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.stream.*;

public class AdvancedFunctionalInterfaces {
    
    public static void main(String[] args) {
        System.out.println("=== Advanced Functional Interfaces ===\n");
        
        // Demonstrate generic functional interfaces
        demonstrateGenericInterfaces();
        
        // Demonstrate functional interface inheritance
        demonstrateInterfaceInheritance();
        
        // Demonstrate monadic operations
        demonstrateMonadicOperations();
        
        // Demonstrate recursive functional interfaces
        demonstrateRecursiveInterfaces();
        
        // Demonstrate concurrent functional interfaces
        demonstrateConcurrentInterfaces();
        
        // Demonstrate functional design patterns
        demonstrateFunctionalPatterns();
        
        // Demonstrate type safety
        demonstrateTypeSafety();
        
        // Demonstrate performance considerations
        demonstratePerformanceConsiderations();
        
        System.out.println("Advanced functional interfaces demonstration completed!");
    }
    
    // Demonstrate generic functional interfaces
    private static void demonstrateGenericInterfaces() {
        System.out.println("--- Generic Functional Interfaces ---");
        
        // Generic predicate with multiple type parameters
        TriPredicate<String, Integer, Boolean> stringLengthAndBoolean = 
            (str, length, flag) -> str.length() == length && flag;
        
        System.out.println("String length and boolean test: " + 
                         stringLengthAndBoolean.test("Hello", 5, true));
        
        // Generic function with variance
        Function<? super String, ? extends Number> stringToNumber = 
            s -> s.length(); // String to Integer
        
        Number result = stringToNumber.apply("Hello");
        System.out.println("String to number: " + result);
        
        // Generic consumer with wildcard
        Consumer<? super List<String>> listConsumer = 
            list -> System.out.println("List size: " + list.size());
        
        listConsumer.accept(Arrays.asList("A", "B", "C"));
        
        // Custom generic functional interface
        GenericFunction<String, Integer, Double> genericFunc = 
            (s, i) -> s.length() * i * 1.5;
        
        System.out.println("Generic function result: " + genericFunc.apply("Hello", 2));
        
        System.out.println();
    }
    
    // Demonstrate functional interface inheritance
    private static void demonstrateInterfaceInheritance() {
        System.out.println("--- Functional Interface Inheritance ---");
        
        // Extended functional interface
        ExtendedPredicate<String> extendedPredicate = s -> {
            System.out.println("Testing: " + s);
            return s.length() > 3;
        };
        
        System.out.println("Extended predicate result: " + extendedPredicate.test("Hello"));
        System.out.println("Extended predicate negate: " + extendedPredicate.negate().test("Hi"));
        
        // Functional interface with default methods
        EnhancedFunction<String, Integer> enhancedFunction = s -> {
            System.out.println("Processing: " + s);
            return s.length();
        };
        
        System.out.println("Enhanced function: " + enhancedFunction.apply("Hello"));
        System.out.println("Enhanced function with default: " + enhancedFunction.applyWithDefault("Hello", 10));
        
        // Composable functional interface
        ComposableFunction<String, Integer> composableFunction = s -> s.length();
        ComposableFunction<Integer, String> intToString = i -> "Number: " + i;
        
        ComposableFunction<String, String> composed = composableFunction.andThen(intToString);
        System.out.println("Composed function: " + composed.apply("Hello"));
        
        System.out.println();
    }
    
    // Demonstrate monadic operations
    private static void demonstrateMonadicOperations() {
        System.out.println("--- Monadic Operations ---");
        
        // Maybe monad implementation
        Maybe<String> maybeValue = Maybe.of("Hello");
        Maybe<String> maybeEmpty = Maybe.empty();
        
        System.out.println("Maybe value: " + maybeValue.getOrElse("Default"));
        System.out.println("Maybe empty: " + maybeEmpty.getOrElse("Default"));
        
        // Monad operations
        Maybe<Integer> length = maybeValue.map(String::length);
        Maybe<String> upper = maybeValue.map(String::toUpperCase);
        
        System.out.println("Mapped length: " + length.getOrElse(0));
        System.out.println("Mapped uppercase: " + upper.getOrElse("Default"));
        
        // Monad chaining
        Maybe<String> result = maybeValue
            .map(String::toUpperCase)
            .filter(s -> s.length() > 3)
            .map(s -> s + " World");
        
        System.out.println("Chained operations: " + result.getOrElse("No result"));
        
        // Either monad for error handling
        Either<String, Integer> parseSuccess = Either.right("123");
        Either<String, Integer> parseError = Either.left("Invalid number");
        
        System.out.println("Parse success: " + parseSuccess.getOrElse(-1));
        System.out.println("Parse error: " + parseError.getOrElse(-1));
        
        // Either monad chaining
        Either<String, Integer> processed = parseSuccess
            .map(n -> n * 2)
            .filter(n -> n > 100, "Too small")
            .map(n -> n + 10);
        
        System.out.println("Either processed: " + processed.getOrElse(-1));
        
        System.out.println();
    }
    
    // Demonstrate recursive functional interfaces
    private static void demonstrateRecursiveInterfaces() {
        System.out.println("--- Recursive Functional Interfaces ---");
        
        // Recursive function
        RecursiveFunction<Integer, Integer> factorial = n -> {
            if (n <= 1) return 1;
            return n * factorial.apply(n - 1);
        };
        
        System.out.println("Factorial of 5: " + factorial.apply(5));
        
        // Recursive function with memoization
        RecursiveFunction<Integer, Integer> memoizedFibonacci = memoizeRecursive(n -> {
            if (n <= 1) return n;
            return memoizedFibonacci.apply(n - 1) + memoizedFibonacci.apply(n - 2);
        });
        
        System.out.println("Fibonacci of 10: " + memoizedFibonacci.apply(10));
        
        // Tail recursive function
        RecursiveFunction<Integer, Integer> tailRecursiveSum = 
            createTailRecursiveSum(0);
        
        System.out.println("Tail recursive sum 1..5: " + tailRecursiveSum.apply(5));
        
        System.out.println();
    }
    
    // Demonstrate concurrent functional interfaces
    private static void demonstrateConcurrentInterfaces() {
        System.out.println("--- Concurrent Functional Interfaces ---");
        
        // Thread-safe functional interface
        ThreadSafeFunction<Integer, Integer> threadSafeSquare = 
            ThreadSafeFunction.of(n -> n * n);
        
        // Test with multiple threads
        ExecutorService executor = Executors.newFixedThreadPool(4);
        List<Future<Integer>> futures = new ArrayList<>();
        
        for (int i = 0; i < 10; i++) {
            final int num = i;
            Future<Integer> future = executor.submit(() -> threadSafeSquare.apply(num));
            futures.add(future);
        }
        
        // Collect results
        List<Integer> results = futures.stream()
            .map(future -> {
                try {
                    return future.get();
                } catch (Exception e) {
                    return -1;
                }
            })
            .collect(Collectors.toList());
        
        System.out.println("Concurrent results: " + results);
        
        // Async functional interface
        AsyncFunction<String, Integer> asyncLength = 
            AsyncFunction.of(s -> {
                try {
                    Thread.sleep(100); // Simulate async work
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                return s.length();
            });
        
        CompletableFuture<Integer> futureResult = asyncLength.apply("Hello");
        futureResult.thenAccept(length -> 
            System.out.println("Async length result: " + length));
        
        // Wait for async result
        try {
            futureResult.get();
        } catch (Exception e) {
            System.err.println("Error waiting for async result: " + e.getMessage());
        }
        
        executor.shutdown();
        
        System.out.println();
    }
    
    // Demonstrate functional design patterns
    private static void demonstrateFunctionalPatterns() {
        System.out.println("--- Functional Design Patterns ---");
        
        // Strategy pattern with functional interfaces
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        
        Strategy<Integer> sumStrategy = Strategy.of(nums -> 
            nums.stream().reduce(0, Integer::sum));
        Strategy<Integer> productStrategy = Strategy.of(nums -> 
            nums.stream().reduce(1, (a, b) -> a * b));
        
        System.out.println("Sum strategy: " + sumStrategy.apply(numbers));
        System.out.println("Product strategy: " + productStrategy.apply(numbers));
        
        // Command pattern with functional interfaces
        Command<String> printCommand = Command.of(System.out::println);
        Command<String> upperPrintCommand = Command.of(s -> 
            System.out.println(s.toUpperCase()));
        
        printCommand.execute("Hello");
        upperPrintCommand.execute("Hello");
        
        // Visitor pattern with functional interfaces
        Visitor<String> stringVisitor = Visitor.of(
            s -> "String: " + s,
            n -> "Number: " + n,
            b -> "Boolean: " + b
        );
        
        System.out.println("Visit string: " + stringVisitor.visit("Hello"));
        System.out.println("Visit number: " + stringVisitor.visit(42));
        System.out.println("Visit boolean: " + stringVisitor.visit(true));
        
        // Builder pattern with functional interfaces
        PersonBuilder builder = PersonBuilder.builder()
            .withName("John Doe")
            .withAge(30)
            .withDepartment("Engineering");
        
        Person person = builder.build();
        System.out.println("Built person: " + person);
        
        System.out.println();
    }
    
    // Demonstrate type safety
    private static void demonstrateTypeSafety() {
        System.out.println("--- Type Safety ---");
        
        // Type-safe functional interface
        TypeSafeFunction<String, Integer> safeLengthFunction = 
            TypeSafeFunction.of(String::length);
        
        // This would cause compilation error if types don't match
        // TypeSafeFunction<String, Integer> unsafeFunction = 
        //     TypeSafeFunction.of(s -> s.length() + "invalid");
        
        System.out.println("Type-safe function result: " + safeLengthFunction.apply("Hello"));
        
        // Generic type constraints
        NumberFunction<Integer> intFunction = NumberFunction.of(n -> n * 2);
        NumberFunction<Double> doubleFunction = NumberFunction.of(d -> d * 2.5);
        
        System.out.println("Int function: " + intFunction.apply(5));
        System.out.println("Double function: " + doubleFunction.apply(2.5));
        
        // Covariant and contravariant usage
        Function<? super String, ? extends Number> superFunction = 
            s -> s.length(); // String to Integer
        
        Number numberResult = superFunction.apply("Hello");
        System.out.println("Super function result: " + numberResult);
        
        System.out.println();
    }
    
    // Demonstrate performance considerations
    private static void demonstratePerformanceConsiderations() {
        System.out.println("--- Performance Considerations ---");
        
        // Lambda vs method reference
        List<String> strings = Arrays.asList("a", "bb", "ccc", "dddd");
        
        long startTime = System.nanoTime();
        long lambdaTime = measureTime(() -> {
            strings.stream()
                .map(s -> s.length())
                .collect(Collectors.toList());
        });
        
        long methodRefTime = measureTime(() -> {
            strings.stream()
                .map(String::length)
                .collect(Collectors.toList());
        });
        
        System.out.println("Lambda time: " + lambdaTime + " ns");
        System.out.println("Method reference time: " + methodRefTime + " ns");
        System.out.println("Method reference speedup: " + 
                         (double) lambdaTime / methodRefTime + "x");
        
        // Memoization performance
        Function<Integer, Integer> expensiveFunction = n -> {
            try {
                Thread.sleep(10); // Simulate expensive operation
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return n * n;
        };
        
        Function<Integer, Integer> memoizedFunction = memoize(expensiveFunction);
        
        long firstCall = measureTime(() -> memoizedFunction.apply(5));
        long secondCall = measureTime(() -> memoizedFunction.apply(5)); // Cached
        
        System.out.println("First call time: " + firstCall + " ns");
        System.out.println("Second call time: " + secondCall + " ns");
        System.out.println("Memoization speedup: " + 
                         (double) firstCall / secondCall + "x");
        
        System.out.println();
    }
    
    // Helper methods
    private static <T, R> Function<T, R> memoize(Function<T, R> function) {
        Map<T, R> cache = new ConcurrentHashMap<>();
        return key -> cache.computeIfAbsent(key, function);
    }
    
    private static <T, R> RecursiveFunction<T, R> memoizeRecursive(
            RecursiveFunction<T, R> function) {
        Map<T, R> cache = new ConcurrentHashMap<>();
        return key -> cache.computeIfAbsent(key, k -> function.apply(k));
    }
    
    private static RecursiveFunction<Integer, Integer> createTailRecursiveSum(int accumulator) {
        return n -> {
            if (n <= 0) return accumulator;
            return createTailRecursiveSum(accumulator + n).apply(n - 1);
        };
    }
    
    private static long measureTime(Runnable task) {
        long startTime = System.nanoTime();
        task.run();
        return System.nanoTime() - startTime;
    }
}

// Generic functional interfaces
@FunctionalInterface
interface TriPredicate<T, U, V> {
    boolean test(T t, U u, V v);
}

@FunctionalInterface
interface GenericFunction<T, U, R> {
    R apply(T t, U u);
}

@FunctionalInterface
interface ExtendedPredicate<T> extends Predicate<T> {
    @Override
    boolean test(T t);
    
    default ExtendedPredicate<T> negate() {
        return t -> !test(t);
    }
}

@FunctionalInterface
interface EnhancedFunction<T, R> extends Function<T, R> {
    @Override
    R apply(T t);
    
    default R applyWithDefault(T t, R defaultValue) {
        try {
            return apply(t);
        } catch (Exception e) {
            return defaultValue;
        }
    }
}

@FunctionalInterface
interface ComposableFunction<T, R> extends Function<T, R> {
    @Override
    R apply(T t);
    
    default <V> ComposableFunction<T, V> andThen(Function<? super R, ? extends V> after) {
        return t -> after.apply(apply(t));
    }
}

// Monad implementations
class Maybe<T> {
    private final T value;
    private final boolean isPresent;
    
    private Maybe(T value, boolean isPresent) {
        this.value = value;
        this.isPresent = isPresent;
    }
    
    public static <T> Maybe<T> of(T value) {
        return new Maybe<>(value, true);
    }
    
    public static <T> Maybe<T> empty() {
        return new Maybe<>(null, false);
    }
    
    public <R> Maybe<R> map(Function<? super T, ? extends R> mapper) {
        if (!isPresent) return empty();
        try {
            return Maybe.of(mapper.apply(value));
        } catch (Exception e) {
            return empty();
        }
    }
    
    public Maybe<T> filter(Predicate<? super T> predicate) {
        if (!isPresent) return empty();
        return predicate.test(value) ? this : empty();
    }
    
    public T getOrElse(T defaultValue) {
        return isPresent ? value : defaultValue;
    }
    
    @Override
    public String toString() {
        return isPresent ? "Maybe(" + value + ")" : "Maybe.empty";
    }
}

class Either<L, R> {
    private final L left;
    private final R right;
    private final boolean isRight;
    
    private Either(L left, R right, boolean isRight) {
        this.left = left;
        this.right = right;
        this.isRight = isRight;
    }
    
    public static <L, R> Either<L, R> left(L value) {
        return new Either<>(value, null, false);
    }
    
    public static <L, R> Either<L, R> right(R value) {
        return new Either<>(null, value, true);
    }
    
    public <T> Either<L, T> map(Function<? super R, ? extends T> mapper) {
        if (!isRight) return left(left);
        try {
            return right(mapper.apply(right));
        } catch (Exception e) {
            return left((L) e.getMessage());
        }
    }
    
    public Either<L, R> filter(Predicate<? super R> predicate, L defaultValue) {
        if (!isRight) return left(left);
        return predicate.test(right) ? this : left(defaultValue);
    }
    
    public R getOrElse(R defaultValue) {
        return isRight ? right : defaultValue;
    }
    
    @Override
    public String toString() {
        return isRight ? "Right(" + right + ")" : "Left(" + left + ")";
    }
}

// Recursive functional interface
@FunctionalInterface
interface RecursiveFunction<T, R> {
    R apply(T t);
}

// Concurrent functional interfaces
@FunctionalInterface
interface ThreadSafeFunction<T, R> {
    R apply(T t);
    
    static <T, R> ThreadSafeFunction<T, R> of(Function<T, R> function) {
        return function::apply; // Functions are thread-safe if they don't share state
    }
}

@FunctionalInterface
interface AsyncFunction<T, R> {
    CompletableFuture<R> apply(T t);
    
    static <T, R> AsyncFunction<T, R> of(Function<T, R> function) {
        return t -> CompletableFuture.supplyAsync(() -> function.apply(t));
    }
}

// Strategy pattern
@FunctionalInterface
interface Strategy<T> {
    T apply(List<T> input);
    
    static <T> Strategy<T> of(Function<List<T>, T> function) {
        return function::apply;
    }
}

// Command pattern
@FunctionalInterface
interface Command<T> {
    void execute(T input);
    
    static <T> Command<T> of(Consumer<T> consumer) {
        return consumer::accept;
    }
}

// Visitor pattern
@FunctionalInterface
interface Visitor<T> {
    String visit(Object value);
    
    static Visitor<String> of(
            Function<String, String> stringVisitor,
            Function<Integer, String> intVisitor,
            Function<Boolean, String> boolVisitor) {
        return value -> {
            if (value instanceof String) {
                return stringVisitor.apply((String) value);
            } else if (value instanceof Integer) {
                return intVisitor.apply((Integer) value);
            } else if (value instanceof Boolean) {
                return boolVisitor.apply((Boolean) value);
            }
            return "Unknown type";
        };
    }
}

// Type-safe functional interfaces
@FunctionalInterface
interface TypeSafeFunction<T, R> {
    R apply(T t);
    
    static <T, R> TypeSafeFunction<T, R> of(Function<T, R> function) {
        return function::apply;
    }
}

@FunctionalInterface
interface NumberFunction<T extends Number> {
    T apply(T t);
    
    static <T extends Number> NumberFunction<T> of(Function<T, T> function) {
        return function::apply;
    }
}

// Person builder for pattern demonstration
class PersonBuilder {
    private String name;
    private int age;
    private String department;
    
    private PersonBuilder() {}
    
    public static PersonBuilder builder() {
        return new PersonBuilder();
    }
    
    public PersonBuilder withName(String name) {
        this.name = name;
        return this;
    }
    
    public PersonBuilder withAge(int age) {
        this.age = age;
        return this;
    }
    
    public PersonBuilder withDepartment(String department) {
        this.department = department;
        return this;
    }
    
    public Person build() {
        return new Person(name, age, department);
    }
}
