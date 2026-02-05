/**
 * FunctionalInterfaces - Comprehensive demonstration of functional interfaces in Java
 * 
 * This program demonstrates:
 * - Built-in functional interfaces (Predicate, Function, Consumer, Supplier, etc.)
 * - Custom functional interfaces
 * - Higher-order functions
 * - Function composition
 * - Currying and partial application
 * - Monadic operations
 * - Predicate composition
 * - Functional programming patterns
 */

import java.util.*;
import java.util.function.*;
import java.util.concurrent.*;
import java.util.stream.*;

public class FunctionalInterfaces {
    
    public static void main(String[] args) {
        System.out.println("=== Functional Interfaces ===\n");
        
        // Demonstrate built-in functional interfaces
        demonstrateBuiltinInterfaces();
        
        // Demonstrate custom functional interfaces
        demonstrateCustomInterfaces();
        
        // Demonstrate higher-order functions
        demonstrateHigherOrderFunctions();
        
        // Demonstrate function composition
        demonstrateFunctionComposition();
        
        // Demonstrate currying
        demonstrateCurrying();
        
        // Demonstrate monadic operations
        demonstrateMonadicOperations();
        
        // Demonstrate predicate composition
        demonstratePredicateComposition();
        
        // Demonstrate functional programming patterns
        demonstrateFunctionalPatterns();
        
        System.out.println("Functional interfaces demonstration completed!");
    }
    
    // Demonstrate built-in functional interfaces
    private static void demonstrateBuiltinInterfaces() {
        System.out.println("--- Built-in Functional Interfaces ---");
        
        // Predicate examples
        Predicate<String> startsWithA = s -> s.startsWith("A");
        Predicate<String> longerThan5 = s -> s.length() > 5;
        Predicate<String> containsA = s -> s.contains("A");
        
        // Combine predicates
        Predicate<String> startsWithAAndLongerThan5 = startsWithA.and(longerThan5);
        System.out.println("Starts with A and longer than 5: " + startsWithAAndLongerThan5.test("Apple"));
        System.out.println("Starts with A and longer than 5: " + startsWithAAndLongThan5.test("A"));
        
        // Negate predicate
        Predicate<String> notStartsWithA = Predicate.not(startsWithA);
        System.out.println("Doesn't start with A: " + notStartsWithA.test("Banana"));
        
        // Function examples
        Function<String, Integer> stringLength = String::length;
        Function<Integer, String> intToString = Object::toString;
        Function<String, String> toUpper = String::toUpperCase;
        
        // Function composition
        Function<String, String> upperThenLength = toUpper.andThen(stringLength);
        System.out.println("Length of 'hello': " + upperThenLength.apply("hello"));
        
        // Consumer examples
        Consumer<String> printer = System.out::println;
        Consumer<String> logger = s -> System.out.println("LOG: " + s);
        
        // Supplier examples
        Supplier<Double> randomSupplier = Math::random;
        Supplier<Date> dateSupplier = Date::new;
        
        // Operator examples
        UnaryOperator<Integer> increment = n -> n + 1;
        BinaryOperator<Integer> add = Integer::sum;
        
        System.out.println("Random: " + randomSupplier.get());
        System.out.println("Current date: " + dateSupplier.get());
        System.out.println("Increment 5: " + increment.apply(5));
        System.out.println("Add 3 + 7: " + add.apply(3, 7));
        
        // BiFunction examples
        BiFunction<String, Integer, String> format = (format, count) -> format.replace("{}", count);
        System.out.println("Formatted: " + format.apply("Hello {} times", 3));
        
        // BiPredicate examples
        BiPredicate<String, String> equalsIgnoreCase = String::equalsIgnoreCase;
        System.out.println("Equals ignore case: " + equalsIgnoreCase.test("hello", "HELLO"));
        
        // BiConsumer examples
        BiConsumer<String, Integer> printWithIndex = (s, i) -> 
            System.out.println(i + ": " + s);
        
        System.out.println();
    }
    
    // Demonstrate custom functional interfaces
    private static void demonstrateCustomInterfaces() {
        System.out.println("--- Custom Functional Interfaces ---");
        
        // TriFunction
        TriFunction<String, String, String, String> format = (format, start, end) -> 
            start + " " + end + " " + format;
        
        String result = format.apply("Hello {}, {}", "World", "Java");
        System.out.println("Formatted: " + result);
        
        // Custom predicate
        ThreePredicate<String> containsAll = (s1, s2, s3) -> 
            s1.contains(s2) && s1.contains(s3);
        
        System.out.println("Contains all 'Java' in 'Java Programming': " + 
                         containsAll.test("Java", "Programming", "Java"));
        
        // Custom function with exception
        Function<String, Integer> safeParse = s -> {
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                throw new RuntimeException("Invalid number: " + s, e);
            }
        };
        
        try {
            System.out.println("Parse '123': " + safeParse.apply("123"));
            System.out.println("Parse 'abc': " + safeParse.apply("abc"));
        } catch (RuntimeException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        
        // Custom supplier with lazy initialization
        Lazy<String> lazyString = new Lazy<>(() -> {
            System.out.println("Computing expensive value...");
            return "Computed Value";
        });
        
        System.out.println("First call: " + lazyString.get());
        System.out.println("Second call: " + lazyString.get());
        
        System.out.println();
    }
    
    // Demonstrate higher-order functions
    private static void demonstrateHigherOrderFunctions() {
        System.out.println("--- Higher-Order Functions ---");
        
        // Function that returns a function
        Function<Integer, Function<Integer, Integer>> createMultiplier() {
            return multiplier -> operand -> operand * multiplier;
        }
        
        Function<Integer, Function<Integer, Integer>> doubler = createMultiplier().apply(2);
        Function<Integer, Function<Integer, Integer>> tripler = createMultiplier().apply(3);
        
        System.out.println("Doubler: " + doubler.apply(5)); // 10
        System.out.println("Tripler: " + tripler.apply(5)); // 15
        
        // Function that accepts a function
        Function<Function<Integer, Integer>, Integer> applyTwice = func -> func.apply(func.apply(10));
        
        Function<Integer, Integer> square = x -> x * x;
        Function<Integer, Integer> squareTwice = applyTwice.apply(square);
        
        System.out.println("Square twice: " + squareTwice.apply(5)); // 25
        
        // Function that returns a predicate
        Function<Predicate<String>, Predicate<String>> negate = predicate -> 
            predicate.negate();
        
        Predicate<String> startsWithA = s -> s.startsWith("A");
        Predicate<String> notStartsWithA = negate.apply(startsWithA);
        
        System.out.println("Starts with A: " + startsWithA.test("Apple"));
        System.out.println("Doesn't start with A: " + notStartsWithA.test("Banana"));
        
        System.out.println();
    }
    
    // Demonstrate function composition
    private static void demonstrateFunctionComposition() {
        System.out.println("--- Function Composition ---");
        
        // Using andThen
        Function<String, String> addWorld = s -> s + " World";
        Function<String, String> toUpper = String::toUpperCase;
        Function<String, String> upperThenLength = addWorld.andThen(toUpper);
        
        System.out.println("Upper then length: " + upperThenLength.apply("hello"));
        
        // Using compose
        Function<String, Integer> lengthThenDouble = String::length.andThen(len -> len * 2.0);
        System.out.println("Length then double: " + lengthThenDouble.apply("hello"));
        
        // Using identity function
        Function<String, String> identityThenUpper = Function.identity().andThen(toUpper);
        System.out.println("Identity then upper: " + identityThenUpper.apply("hello"));
        
        // Complex composition
        Function<String, Integer> complexOp = s -> {
            if (s.length() > 5) {
                return s.length() * 2;
            } else {
                return s.length();
            }
        }.andThen(len -> len + 10);
        
        System.out.println("Complex operation on 'short': " + complexOp.apply("short"));
        System.out.println("Complex operation on 'verylong': " + complexOp.apply("verylong"));
        
        System.out.println();
    }
    
    // Demonstrate currying
    private static void demonstrateCurrying() {
        System.out.println("--- Currying ---");
        
        // Binary function curried to unary functions
        BiFunction<Integer, Integer, Integer> add = Integer::sum;
        Function<Integer, Function<Integer, Integer>> curriedAdd = 
            curryBinary(add);
        
        Function<Integer, Function<Integer, Integer>> add5 = curriedAdd.apply(5);
        System.out.println("Add 5 to 10: " + add5.apply(10));
        System.out.println("Add 5 to 3: " + curriedAdd.apply(3));
        
        // Ternary function curried
        TriFunction<Boolean, Boolean, String, String> ifElse = (condition, trueValue, falseValue) -> 
            condition ? trueValue : falseValue;
        
        TriFunction<Boolean, Boolean, String, String> logIfTrue = 
            ifElse.apply(true, "TRUE", "FALSE");
        
        System.out.println("Log if true: " + logIfTrue.apply("Yes", "No", "Maybe"));
        System.out.println("Log if false: " + logIfTrue.apply("No", "No", "Never"));
        
        System.out.println();
    }
    
    // Helper method for currying binary functions
    private static <T, U, R> Function<T, Function<U, R>> curryBinary(BiFunction<T, U, R> bifunc) {
        return t -> u -> bifunc.apply(t, u);
    }
    
    // Demonstrate monadic operations
    private static void demonstrateMonadicOperations() {
        System.out.println("--- Monadic Operations ---");
        
        // Unit function
        Function<Integer, Integer> square = x -> x * x;
        Function<Integer, Integer> cube = x -> x * x * x;
        
        // Function composition for monads
        Function<Integer, Integer> squareThenCube = square.andThen(cube);
        System.out.println("Square then cube of 3: " + squareThenCube.apply(3));
        
        // Repeating operations
        Function<Integer, Integer> repeat = n -> n * n;
        Function<Integer, Integer> repeat3 = repeat.andThen(repeat);
        System.out.println("Repeat 3 twice: " + repeat3.apply(2));
        
        // Function composition for monads
        Function<Integer, Integer> composeSquareAndCube = compose(square, cube);
        System.out.println("Square then cube of 2: " + composeSquareAndCube.apply(2));
        
        // Custom monad implementation
        Maybe<Integer> maybe = Maybe.of(5);
        Maybe<Integer> maybeEmpty = Maybe.empty();
        
        System.out.println("Maybe value: " + maybe.getOrElse(0));
        System.out.println("Maybe empty: " + maybeEmpty.getOrElse(0));
        
        System.out.println();
    }
    
    // Demonstrate predicate composition
    private static void demonstratePredicateComposition() {
        System.out.println("--- Predicate Composition ---");
        
        List<String> words = Arrays.asList("apple", "banana", "cherry", "date");
        
        // Multiple predicates
        Predicate<String> startsWithA = s -> s.startsWith("a");
        Predicate<String> containsE = s -> s.contains("e");
        Predicate<String> longerThan5 = s -> s.length() > 5;
        
        // Compose predicates
        Predicate<String> startsWithAAndContainsE = startsWithA.and(containsE);
        Predicate<String> startsWithAAndLongerThan5 = startsWithA.and(longerThan5);
        
        System.out.println("Words starting with 'a' and containing 'e':");
        words.stream()
            .filter(startsWithAAndContainsE)
            .forEach(System.out::println);
        
        System.out.println("Words starting with 'a' and longer than 5:");
        words.stream()
            .filter(startsWithAAndLongerThan5)
            .forEach(System.out::println);
        
        // Negate predicate
        Predicate<String> notStartsWithA = Predicate.not(startsWithA);
        
        System.out.println("Words not starting with 'a':");
        words.stream()
            .filter(notStartsWithA)
            .forEach(System.out::println);
        
        // Complex predicate composition
        Predicate<String> complexPredicate = startsWithA.and(containsE).and(longerThan5);
        
        System.out.println("Complex predicate results:");
        words.stream()
            .filter(complexPredicate)
            .forEach(System.out::println);
        
        System.out.println();
    }
    
    // Demonstrate functional programming patterns
    private static void demonstrateFunctionalPatterns() {
        System.out.println("--- Functional Programming Patterns ---");
        
        // Map-Reduce pattern
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        int sum = numbers.stream()
            .reduce(0, Integer::sum);
        System.out.println("Sum using reduce: " + sum);
        
        // Filter-Map-Reduce pattern
        int evenSum = numbers.stream()
            .filter(n -> n % 2 == 0)
            .mapToInt(Integer::intValue)
            .sum();
        System.out.println("Even sum using filter-map-reduce: " + evenSum);
        
        // Collector pattern
        Map<Integer, List<String>> groupedByLength = numbers.stream()
            .collect(Collectors.groupingBy(String::valueOf));
        
        System.out.println("Grouped by length: " + groupedByLength);
        
        // Pipeline pattern
        List<String> processed = Arrays.asList("a", "b", "c", "d", "e")
            .stream()
            .filter(s -> !s.isEmpty())
            .map(String::toUpperCase)
            .collect(Collectors.toList());
        
        System.out.println("Processed pipeline: " + processed);
        
        // Lazy evaluation
        Lazy<Integer> lazyValue = new Lazy<>(() -> {
            System.out.println("Computing value...");
            return 42;
        });
        
        System.out.println("Lazy value: " + lazyValue.get());
        System.out.println("Lazy value again: " + lazyValue.get());
        
        // Memoization
        Function<Integer, Integer> memoizedSquare = memoize(FunctionalInterfaces::square);
        System.out.println("Memoized square of 5: " + memoizedSquare.apply(5));
        System.out.println("Memoized square of 5: " + memoizedSquare.apply(5));
        System.out.println("Memoized square of 5 again: " + memoizedSquare.apply(5));
        
        System.out.println();
    }
    
    // Helper methods
    private static Function<Integer, Integer> square(FunctionalInterfaces fi) {
        return fi;
    }
    
    // Memoization helper
    private static <T, R> Function<T, R> memoize(Function<T, R> function) {
        Map<T, R> cache = new ConcurrentHashMap<>();
        
        return t -> cache.computeIfAbsent(t, k -> {
            try {
                return function.apply(t);
            } catch (Exception e) {
                throw new RuntimeException("Error in function", e);
            }
        });
    }
}

// Custom functional interfaces
@FunctionalInterface
interface TriFunction<T, U, R> {
    R apply(T t, U u, R r);
}

@FunctionalInterface
interface ThreePredicate<T, U, V> {
    boolean test(T t, U u, V v);
}

// Maybe monad implementation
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
    
    public static <T> empty() {
        return new Maybe<>(null, false);
    }
    
    public T get() {
        return value;
    }
    
    public T getOrElse(T defaultValue) {
        return isPresent ? value : defaultValue;
    }
    
    @Override
    public String toString() {
        return isPresent ? "Maybe(" + value + ")" : "Maybe.empty";
    }
}

// Functional interfaces for demonstration
interface FunctionalInterfaces {
    void process();
}

class StringProcessor implements FunctionalInterfaces {
    @Override
    public void process() {
        System.out.println("Processing strings with functional interfaces");
    }
}

class NumberProcessor implements FunctionalInterfaces {
    @Override
    public void process() {
        System.out.println("Processing numbers with functional interfaces");
    }
}

class DataProcessor implements FunctionalInterfaces {
    @Override
    public void process() {
        System.out.println("Processing data with functional interfaces");
    }
}
