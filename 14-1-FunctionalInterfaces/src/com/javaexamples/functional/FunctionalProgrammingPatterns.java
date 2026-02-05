/**
 * FunctionalProgrammingPatterns - Functional programming patterns and best practices
 * 
 * This program demonstrates:
 * - Functional programming principles
 * - Immutable data structures
 * - Pure functions
 * - Function composition and chaining
 * - Higher-order functions
 * - Currying and partial application
 * - Memoization and caching
 * - Lazy evaluation
 * - Functional error handling
 */

import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.stream.*;

public class FunctionalProgrammingPatterns {
    
    public static void main(String[] args) {
        System.out.println("=== Functional Programming Patterns ===\n");
        
        // Demonstrate functional programming principles
        demonstrateFunctionalPrinciples();
        
        // Demonstrate immutable data structures
        demonstrateImmutableStructures();
        
        // Demonstrate pure functions
        demonstratePureFunctions();
        
        // Demonstrate function composition
        demonstrateFunctionComposition();
        
        // Demonstrate currying
        demonstrateCurrying();
        
        // Demonstrate memoization
        demonstrateMemoization();
        
        // Demonstrate lazy evaluation
        demonstrateLazyEvaluation();
        
        // Demonstrate functional error handling
        demonstrateFunctionalErrorHandling();
        
        System.out.println("Functional programming patterns demonstration completed!");
    }
    
    // Demonstrate functional programming principles
    private static void demonstrateFunctionalPrinciples() {
        System.out.println("--- Functional Programming Principles ---");
        
        // Immutability
        List<String> immutableList = Arrays.asList("a", "b", "c");
        List<String> mutableList = new ArrayList<>(immutableList);
        
        // Immutable operations
        List<String> upperCase1 = immutableList.stream()
            .map(String::toUpperCase)
            .collect(Collectors.toList());
        
        // Mutable operations (avoid in FP)
        List<String> upperCase2 = mutableList.stream()
            .map(String::toUpperCase)
            .collect(Collectors.toList());
        
        System.out.println("Immutable list: " + upperCase1);
        System.out.println("Mutable list: " + upperCase2);
        
        // Pure functions
        Function<Integer, Integer> pureSquare = x -> x * x;
        Function<Integer, Integer> impureSquare = x -> {
            System.out.println("Calculating square of: " + x);
            return x * x;
        };
        
        int result1 = pureSquare.apply(5);
        int result2 = impureSquare.apply(5);
        
        System.out.println("Pure function result: " + result1);
        System.out.println("Impure function result: " + result2);
        System.out.println("Results are equal: " + (result1 == result2));
        
        // First-class functions
        List<Function<Integer, Integer>> functions = Arrays.asList(
            x -> x + 1,
            x -> x * 2,
            x -> x - 1
        );
        
        List<Integer> results = functions.stream()
            .map(func -> func.apply(10))
            .collect(Collectors.toList());
        
        System.out.println("Function results: " + results);
        
        System.out.println();
    }
    
    // Demonstrate immutable data structures
    private static void demonstrateImmutableStructures() {
        System.out.println("--- Immutable Data Structures ---");
        
        // Immutable list operations
        ImmutableList<String> list = ImmutableList.of("a", "b", "c");
        ImmutableList<String> newList = list.add("d");
        
        System.out.println("Original list: " + list);
        System.out.println("New list: " + newList);
        System.out.println("Original unchanged: " + (list.size() == 3));
        
        // Immutable map operations
        ImmutableMap<String, Integer> map = ImmutableMap.of("a", 1, "b", 2);
        ImmutableMap<String, Integer> newMap = map.put("c", 3);
        
        System.out.println("Original map: " + map);
        System.out.println("New map: " + newMap);
        System.out.println("Original unchanged: " + (map.size() == 2));
        
        // Immutable set operations
        ImmutableSet<Integer> set = ImmutableSet.of(1, 2, 3);
        ImmutableSet<Integer> newSet = set.add(4);
        
        System.out.println("Original set: " + set);
        System.out.println("New set: " + newSet);
        System.out.println("Original unchanged: " + (set.size() == 3));
        
        System.out.println();
    }
    
    // Demonstrate pure functions
    private static void demonstratePureFunctions() {
        System.out.println("--- Pure Functions ---");
        
        // Pure function examples
        Function<Integer, Integer> square = x -> x * x;
        Function<Integer, Integer> cube = x -> x * x * x;
        BiFunction<Integer, Integer, Integer> add = (a, b) -> a + b;
        
        // Composable pure functions
        Function<Integer, Integer> squareThenCube = square.andThen(cube);
        Function<Integer, Integer> addThenSquare = a -> square.apply(add.apply(a, 5));
        
        System.out.println("Square then cube of 2: " + squareThenCube.apply(2));
        System.out.println("Add 5 then square of 3: " + addThenSquare.apply(3));
        
        // Pure function with no side effects
        Function<String, Integer> stringLength = s -> {
            // No side effects, deterministic
            return s.length();
        };
        
        // Impure function with side effects
        AtomicInteger counter = new AtomicInteger(0);
        Function<String, Integer> stringLengthWithSideEffect = s -> {
            counter.incrementAndGet(); // Side effect
            return s.length();
        };
        
        System.out.println("Pure length: " + stringLength.apply("Hello"));
        System.out.println("Impure length: " + stringLengthWithSideEffect.apply("Hello"));
        System.out.println("Side effect counter: " + counter.get());
        
        // Referential transparency
        String value = "test";
        Function<String, String> toUpper = String::toUpperCase;
        Function<String, String> toLower = String::toLowerCase;
        
        String upper = toUpper.apply(value);
        String lower = toLower.apply(value);
        
        System.out.println("Original: " + value);
        System.out.println("Upper: " + upper);
        System.out.println("Lower: " + lower);
        
        System.out.println();
    }
    
    // Demonstrate function composition
    private static void demonstrateFunctionComposition() {
        System.out.println("--- Function Composition ---");
        
        // Basic composition
        Function<Integer, Integer> doubleFunc = x -> x * 2;
        Function<Integer, Integer> squareFunc = x -> x * x;
        Function<Integer, Integer> doubleThenSquare = doubleFunc.andThen(squareFunc);
        Function<Integer, Integer> squareThenDouble = squareFunc.andThen(doubleFunc);
        
        System.out.println("Double then square of 3: " + doubleThenSquare.apply(3));
        System.out.println("Square then double of 3: " + squareThenDouble.apply(3));
        
        // Compose with different types
        Function<String, Integer> lengthFunc = String::length;
        Function<Integer, String> intToString = Object::toString;
        Function<String, String> lengthThenToString = lengthFunc.andThen(intToString);
        
        System.out.println("Length then string of 'Hello': " + lengthThenToString.apply("Hello"));
        
        // Complex composition
        Function<String, Integer> complexPipeline = 
            ((Function<String, String>) String::trim)
            .andThen(String::toLowerCase)
            .andThen(s -> s.replace(" ", "_"))
            .andThen(String::length);
        
        System.out.println("Complex pipeline: " + complexPipeline.apply("  Hello World  "));
        
        // Predicate composition
        Predicate<String> startsWithA = s -> s.startsWith("A");
        Predicate<String> longerThan5 = s -> s.length() > 5;
        Predicate<String> startsWithAAndLongerThan5 = startsWithA.and(longerThan5);
        Predicate<String> notStartsWithA = Predicate.not(startsWithA);
        
        System.out.println("Starts with A and longer than 5: " + 
                         startsWithAAndLongerThan5.test("Apple"));
        System.out.println("Doesn't start with A: " + notStartsWithA.test("Banana"));
        
        System.out.println();
    }
    
    // Demonstrate currying
    private static void demonstrateCurrying() {
        System.out.println("--- Currying ---");
        
        // Binary function curried
        BiFunction<Integer, Integer, Integer> add = (a, b) -> a + b;
        Function<Integer, Function<Integer, Integer>> curriedAdd = 
            a -> b -> a + b;
        
        Function<Integer, Integer> add5 = curriedAdd.apply(5);
        System.out.println("Add 5 to 10: " + add5.apply(10));
        
        // Ternary function curried
        TriFunction<String, String, String, String> format = 
            (greeting, name, punctuation) -> greeting + ", " + name + punctuation;
        
        Function<String, Function<String, Function<String, String>>> curriedFormat = 
            greeting -> name -> punctuation -> greeting + ", " + name + punctuation;
        
        Function<String, Function<String, String>> helloGreeter = curriedFormat.apply("Hello");
        Function<String, String> worldGreeter = helloGreeter.apply("World");
        String result = worldGreeter.apply("!");
        
        System.out.println("Curried format: " + result);
        
        // Partial application
        BiFunction<Integer, Integer, Integer> multiply = (a, b) -> a * b;
        Function<Integer, Integer> multiplyBy2 = b -> multiply.apply(2, b);
        Function<Integer, Integer> multiplyBy5 = b -> multiply.apply(5, b);
        
        System.out.println("Multiply 2 * 10: " + multiplyBy2.apply(10));
        System.out.println("Multiply 5 * 10: " + multiplyBy5.apply(10));
        
        // Practical currying example
        TriFunction<Double, Double, Integer, Double> calculatePrice = 
            (basePrice, taxRate, quantity) -> (basePrice * quantity) * (1 + taxRate);
        
        Function<Double, Function<Double, Function<Integer, Double>>> curriedPrice = 
            base -> tax -> qty -> (base * qty) * (1 + tax);
        
        Function<Double, Function<Integer, Double>> bookPrice = curriedPrice.apply(29.99);
        Function<Integer, Double> bookPriceWithTax = bookPrice.apply(0.08);
        double totalPrice = bookPriceWithTax.apply(3);
        
        System.out.println("Total price for 3 books: $" + totalPrice);
        
        System.out.println();
    }
    
    // Demonstrate memoization
    private static void demonstrateMemoization() {
        System.out.println("--- Memoization ---");
        
        // Expensive function
        Function<Integer, Integer> expensiveFibonacci = n -> {
            System.out.println("Computing fibonacci(" + n + ")");
            if (n <= 1) return n;
            return expensiveFibonacci.apply(n - 1) + expensiveFibonacci.apply(n - 2);
        };
        
        // Memoized version
        Function<Integer, Integer> memoizedFibonacci = memoize(expensiveFibonacci);
        
        System.out.println("First call fibonacci(5): " + memoizedFibonacci.apply(5));
        System.out.println("Second call fibonacci(5): " + memoizedFibonacci.apply(5)); // Cached
        
        // Memoization with expiration
        Function<Integer, Integer> timedMemoized = memoizeWithExpiration(
            x -> {
                System.out.println("Computing expensive operation for " + x);
                try {
                    Thread.sleep(100); // Simulate expensive operation
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                return x * x;
            },
            2000 // 2 seconds
        );
        
        System.out.println("First call: " + timedMemoized.apply(5));
        System.out.println("Second call (cached): " + timedMemoized.apply(5));
        
        try {
            Thread.sleep(2100); // Wait for cache to expire
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        System.out.println("Third call (cache expired): " + timedMemoized.apply(5));
        
        System.out.println();
    }
    
    // Demonstrate lazy evaluation
    private static void demonstrateLazyEvaluation() {
        System.out.println("--- Lazy Evaluation ---");
        
        // Lazy supplier
        Lazy<String> lazyString = new Lazy<>(() -> {
            System.out.println("Computing expensive string...");
            try {
                Thread.sleep(1000); // Simulate expensive computation
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return "Computed Value";
        });
        
        System.out.println("Lazy supplier created");
        System.out.println("Getting value: " + lazyString.get());
        System.out.println("Getting value again: " + lazyString.get()); // Already computed
        
        // Lazy list
        LazyList<Integer> lazyList = LazyList.generate(() -> {
            System.out.println("Generating next number...");
            return (int) (Math.random() * 100);
        });
        
        System.out.println("Lazy list created");
        System.out.println("First element: " + lazyList.get(0));
        System.out.println("Second element: " + lazyList.get(1));
        
        // Lazy computation with condition
        Supplier<Double> randomSupplier = () -> {
            System.out.println("Generating random number...");
            return Math.random();
        };
        
        boolean condition = Math.random() > 0.5;
        if (condition) {
            System.out.println("Random number: " + randomSupplier.get());
        } else {
            System.out.println("Condition false, random number not generated");
        }
        
        System.out.println();
    }
    
    // Demonstrate functional error handling
    private static void demonstrateFunctionalErrorHandling() {
        System.out.println("--- Functional Error Handling ---");
        
        // Either monad for error handling
        Either<String, Integer> parseSuccess = Either.right("123");
        Either<String, Integer> parseError = Either.left("Invalid number format");
        
        System.out.println("Parse success: " + parseSuccess.getOrElse(-1));
        System.out.println("Parse error: " + parseError.getOrElse(-1));
        
        // Chaining operations with error handling
        Either<String, Integer> processed = parseSuccess
            .map(n -> n * 2)
            .filter(n -> n > 100, "Value too small")
            .map(n -> n + 10);
        
        System.out.println("Processed result: " + processed.getOrElse(-1));
        
        // Try monad
        Try<Integer> trySuccess = Try.of(() -> {
            System.out.println("Computing value...");
            return 42;
        });
        
        Try<Integer> tryFailure = Try.of(() -> {
            System.out.println("Computing value that will fail...");
            throw new RuntimeException("Something went wrong");
        });
        
        System.out.println("Try success: " + trySuccess.getOrElse(-1));
        System.out.println("Try failure: " + tryFailure.getOrElse(-1));
        System.out.println("Try failure error: " + tryFailure.getError().getMessage());
        
        // Validation
        Validation<String, Integer> validNumber = Validation.valid(42);
        Validation<String, Integer> invalidNumber = Validation.invalid("Number must be positive");
        
        System.out.println("Valid number: " + validNumber.getOrElse(-1));
        System.out.println("Invalid number: " + invalidNumber.getOrElse(-1));
        System.out.println("Invalid number errors: " + invalidNumber.getErrors());
        
        System.out.println();
    }
    
    // Helper methods
    private static <T, R> Function<T, R> memoize(Function<T, R> function) {
        Map<T, R> cache = new ConcurrentHashMap<>();
        return key -> cache.computeIfAbsent(key, function);
    }
    
    private static <T, R> Function<T, R> memoizeWithExpiration(
            Function<T, R> function, long expirationMillis) {
        
        Map<T, CacheEntry<R>> cache = new ConcurrentHashMap<>();
        
        return key -> {
            CacheEntry<R> entry = cache.get(key);
            long currentTime = System.currentTimeMillis();
            
            if (entry != null && (currentTime - entry.timestamp) < expirationMillis) {
                return entry.value;
            }
            
            R result = function.apply(key);
            cache.put(key, new CacheEntry<>(result, currentTime));
            return result;
        };
    }
    
    // Cache entry for timed memoization
    private static class CacheEntry<T> {
        final T value;
        final long timestamp;
        
        CacheEntry(T value, long timestamp) {
            this.value = value;
            this.timestamp = timestamp;
        }
    }
    
    // Custom functional interfaces
    @FunctionalInterface
    interface TriFunction<T, U, V, R> {
        R apply(T t, U u, V v);
    }
}

// Immutable collections
class ImmutableList<T> {
    private final List<T> list;
    
    private ImmutableList(List<T> list) {
        this.list = Collections.unmodifiableList(new ArrayList<>(list));
    }
    
    @SafeVarargs
    public static <T> ImmutableList<T> of(T... items) {
        return new ImmutableList<>(Arrays.asList(items));
    }
    
    public ImmutableList<T> add(T item) {
        List<T> newList = new ArrayList<>(list);
        newList.add(item);
        return new ImmutableList<>(newList);
    }
    
    public int size() {
        return list.size();
    }
    
    @Override
    public String toString() {
        return list.toString();
    }
}

class ImmutableMap<K, V> {
    private final Map<K, V> map;
    
    private ImmutableMap(Map<K, V> map) {
        this.map = Collections.unmodifiableMap(new HashMap<>(map));
    }
    
    @SafeVarargs
    public static <K, V> ImmutableMap<K, V> of(Map.Entry<K, V>... entries) {
        Map<K, V> newMap = new HashMap<>();
        for (Map.Entry<K, V> entry : entries) {
            newMap.put(entry.getKey(), entry.getValue());
        }
        return new ImmutableMap<>(newMap);
    }
    
    public ImmutableMap<K, V> put(K key, V value) {
        Map<K, V> newMap = new HashMap<>(map);
        newMap.put(key, value);
        return new ImmutableMap<>(newMap);
    }
    
    public int size() {
        return map.size();
    }
    
    @Override
    public String toString() {
        return map.toString();
    }
}

class ImmutableSet<T> {
    private final Set<T> set;
    
    private ImmutableSet(Set<T> set) {
        this.set = Collections.unmodifiableSet(new HashSet<>(set));
    }
    
    @SafeVarargs
    public static <T> ImmutableSet<T> of(T... items) {
        return new ImmutableSet<>(new HashSet<>(Arrays.asList(items)));
    }
    
    public ImmutableSet<T> add(T item) {
        Set<T> newSet = new HashSet<>(set);
        newSet.add(item);
        return new ImmutableSet<>(newSet);
    }
    
    public int size() {
        return set.size();
    }
    
    @Override
    public String toString() {
        return set.toString();
    }
}

// Lazy evaluation classes
class Lazy<T> {
    private volatile T value;
    private volatile boolean computed = false;
    private final Supplier<T> supplier;
    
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

class LazyList<T> {
    private final List<T> list;
    private final Supplier<T> generator;
    
    public LazyList(Supplier<T> generator) {
        this.list = new ArrayList<>();
        this.generator = generator;
    }
    
    public T get(int index) {
        while (list.size() <= index) {
            list.add(generator.get());
        }
        return list.get(index);
    }
}

// Functional error handling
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

class Try<T> {
    private final T value;
    private final Exception error;
    private final boolean isSuccess;
    
    private Try(T value, Exception error, boolean isSuccess) {
        this.value = value;
        this.error = error;
        this.isSuccess = isSuccess;
    }
    
    public static <T> Try<T> of(Supplier<T> supplier) {
        try {
            return new Try<>(supplier.get(), null, true);
        } catch (Exception e) {
            return new Try<>(null, e, false);
        }
    }
    
    public T getOrElse(T defaultValue) {
        return isSuccess ? value : defaultValue;
    }
    
    public Exception getError() {
        return error;
    }
    
    @Override
    public String toString() {
        return isSuccess ? "Success(" + value + ")" : "Failure(" + error.getMessage() + ")";
    }
}

class Validation<E, T> {
    private final T value;
    private final List<E> errors;
    private final boolean isValid;
    
    private Validation(T value, List<E> errors, boolean isValid) {
        this.value = value;
        this.errors = errors;
        this.isValid = isValid;
    }
    
    public static <E, T> Validation<E, T> valid(T value) {
        return new Validation<>(value, Collections.emptyList(), true);
    }
    
    public static <E, T> Validation<E, T> invalid(E error) {
        return new Validation<>(null, Collections.singletonList(error), false);
    }
    
    public static <E, T> Validation<E, T> invalid(List<E> errors) {
        return new Validation<>(null, errors, false);
    }
    
    public T getOrElse(T defaultValue) {
        return isValid ? value : defaultValue;
    }
    
    public List<E> getErrors() {
        return errors;
    }
    
    @Override
    public String toString() {
        return isValid ? "Valid(" + value + ")" : "Invalid(" + errors + ")";
    }
}
