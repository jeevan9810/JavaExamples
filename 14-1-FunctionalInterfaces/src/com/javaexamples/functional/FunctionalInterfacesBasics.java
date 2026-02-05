/**
 * FunctionalInterfacesBasics - Comprehensive demonstration of Functional Interfaces in Java
 * 
 * This program demonstrates:
 * - Built-in functional interfaces (Predicate, Function, Consumer, Supplier, etc.)
 * - Custom functional interfaces
 * - Method references and lambda expressions
 * - Functional interface composition
 * - Higher-order functions
 * - Functional programming patterns
 * - Practical use cases and examples
 */

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class FunctionalInterfacesBasics {
    
    public static void main(String[] args) {
        System.out.println("=== Functional Interfaces ===\n");
        
        // Demonstrate built-in functional interfaces
        demonstrateBuiltinInterfaces();
        
        // Demonstrate custom functional interfaces
        demonstrateCustomInterfaces();
        
        // Demonstrate functional interface composition
        demonstrateComposition();
        
        // Demonstrate higher-order functions
        demonstrateHigherOrderFunctions();
        
        // Demonstrate functional programming patterns
        demonstrateFunctionalPatterns();
        
        // Demonstrate practical use cases
        demonstratePracticalUseCases();
        
        System.out.println("Functional interfaces demonstration completed!");
    }
    
    // Demonstrate built-in functional interfaces
    private static void demonstrateBuiltinInterfaces() {
        System.out.println("--- Built-in Functional Interfaces ---");
        
        // Predicate
        Predicate<String> startsWithA = s -> s.startsWith("A");
        Predicate<Integer> isEven = n -> n % 2 == 0;
        System.out.println("Starts with A 'Apple': " + startsWithA.test("Apple"));
        System.out.println("Is 4 even: " + isEven.test(4));
        
        // Function
        Function<String, Integer> stringLength = String::length;
        Function<Integer, String> intToString = Object::toString;
        System.out.println("Length of 'Hello': " + stringLength.apply("Hello"));
        System.out.println("String representation of 42: " + intToString.apply(42));
        
        // Consumer
        Consumer<String> printer = System.out::println;
        Consumer<Integer> squarePrinter = n -> System.out.println("Square: " + (n * n));
        printer.accept("Hello Consumer!");
        squarePrinter.accept(5);
        
        // Supplier
        Supplier<Double> randomSupplier = Math::random;
        Supplier<String> stringSupplier = () -> "Hello from Supplier";
        System.out.println("Random number: " + randomSupplier.get());
        System.out.println("From supplier: " + stringSupplier.get());
        
        // BiFunction
        BiFunction<String, String, String> concat = String::concat;
        BiFunction<Integer, Integer, Integer> add = Integer::sum;
        System.out.println("Concatenated: " + concat.apply("Hello", " World"));
        System.out.println("Sum: " + add.apply(5, 3));
        
        // BiConsumer
        BiConsumer<String, Integer> printWithIndex = (s, i) -> 
            System.out.println(i + ": " + s);
        printWithIndex.accept("First", 1);
        printWithIndex.accept("Second", 2);
        
        // BinaryOperator
        BinaryOperator<String> stringConcat = String::concat;
        BinaryOperator<Integer> max = Integer::max;
        System.out.println("String concat: " + stringConcat.apply("A", "B"));
        System.out.println("Max of 5 and 3: " + max.apply(5, 3));
        
        // UnaryOperator
        UnaryOperator<String> toUpper = String::toUpperCase;
        UnaryOperator<Integer> square = n -> n * n;
        System.out.println("Uppercase: " + toUpper.apply("hello"));
        System.out.println("Square of 5: " + square.apply(5));
        
        // BiPredicate
        BiPredicate<String, String> equalsIgnoreCase = String::equalsIgnoreCase;
        BiPredicate<Integer, Integer> isDivisible = (a, b) -> a % b == 0;
        System.out.println("Equals ignore case: " + equalsIgnoreCase.test("hello", "HELLO"));
        System.out.println("10 divisible by 5: " + isDivisible.test(10, 5));
        
        System.out.println();
    }
    
    // Demonstrate custom functional interfaces
    private static void demonstrateCustomInterfaces() {
        System.out.println("--- Custom Functional Interfaces ---");
        
        // TriFunction
        TriFunction<String, String, String, String> format = 
            (format, start, end) -> start + " " + end + " " + format;
        String result = format.apply("World", "Hello", "Java");
        System.out.println("Formatted: " + result);
        
        // Predicate with three parameters
        ThreePredicate<String, String, String> containsAll = 
            (text, word1, word2) -> text.contains(word1) && text.contains(word2);
        System.out.println("Contains both: " + containsAll.test("Hello World Java", "Hello", "Java"));
        
        // Function with exception handling
        ExceptionalFunction<String, Integer> safeParse = s -> {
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
            System.out.println("Error: " + e.getMessage());
        }
        
        // Consumer with index
        IndexedConsumer<String> indexedPrinter = (item, index) -> 
            System.out.println("Item " + index + ": " + item);
        
        List<String> items = Arrays.asList("Apple", "Banana", "Cherry");
        for (int i = 0; i < items.size(); i++) {
            indexedPrinter.accept(items.get(i), i);
        }
        
        System.out.println();
    }
    
    // Demonstrate functional interface composition
    private static void demonstrateComposition() {
        System.out.println("--- Functional Interface Composition ---");
        
        // Predicate composition
        Predicate<String> startsWithA = s -> s.startsWith("A");
        Predicate<String> longerThan5 = s -> s.length() > 5;
        Predicate<String> startsWithAAndLongerThan5 = startsWithA.and(longerThan5);
        Predicate<String> notStartsWithA = Predicate.not(startsWithA);
        
        System.out.println("Starts with A and longer than 5: " + 
                         startsWithAAndLongerThan5.test("Apple"));
        System.out.println("Doesn't start with A: " + notStartsWithA.test("Banana"));
        
        // Function composition
        Function<String, Integer> length = String::length;
        Function<Integer, String> intToString = Object::toString;
        Function<String, String> lengthThenToString = length.andThen(intToString);
        Function<Integer, Integer> squareThenDouble = 
            ((Function<Integer, Integer>) n -> n * n).andThen(n -> n * 2);
        
        System.out.println("Length then string: " + lengthThenToString.apply("Hello"));
        System.out.println("Square then double: " + squareThenDouble.apply(5));
        
        // Consumer composition
        Consumer<String> printer = System.out::println;
        Consumer<String> logger = s -> System.out.println("LOG: " + s);
        Consumer<String> printAndLog = printer.andThen(logger);
        printAndLog.accept("Hello World");
        
        // Function chaining
        Function<String, String> pipeline = 
            ((Function<String, String>) String::trim)
            .andThen(String::toLowerCase)
            .andThen(s -> s.replace(" ", "_"));
        
        System.out.println("Pipeline result: " + pipeline.apply("  Hello World  "));
        
        System.out.println();
    }
    
    // Demonstrate higher-order functions
    private static void demonstrateHigherOrderFunctions() {
        System.out.println("--- Higher-Order Functions ---");
        
        // Function that returns a function
        Function<Integer, Function<Integer, Integer>> createMultiplier() {
            return multiplier -> operand -> operand * multiplier;
        }
        
        Function<Integer, Function<Integer, Integer>> multiplier = createMultiplier().apply(3);
        Function<Integer, Function<Integer, Integer>> doubler = createMultiplier().apply(2);
        
        System.out.println("Multiply 5 by 3: " + multiplier.apply(5));
        System.out.println("Multiply 5 by 2: " + doubler.apply(5));
        
        // Function that accepts a function
        Function<Function<Integer, Integer>, Integer> applyTwice = func -> 
            func.apply(func.apply(10));
        
        Function<Integer, Integer> square = x -> x * x;
        System.out.println("Square twice: " + applyTwice.apply(square));
        
        // Predicate factory
        Function<String, Predicate<String>> startsWith = prefix -> 
            s -> s.startsWith(prefix);
        
        Predicate<String> startsWithHello = startsWith.apply("Hello");
        Predicate<String> startsWithJava = startsWith.apply("Java");
        
        System.out.println("Starts with Hello: " + startsWithHello.test("Hello World"));
        System.out.println("Starts with Java: " + startsWithJava.test("Java Programming"));
        
        // Consumer factory
        Function<String, Consumer<String>> prefixLogger = prefix -> 
            message -> System.out.println(prefix + ": " + message);
        
        Consumer<String> infoLogger = prefixLogger.apply("INFO");
        Consumer<String> errorLogger = prefixLogger.apply("ERROR");
        
        infoLogger.accept("Processing started");
        errorLogger.accept("Something went wrong");
        
        System.out.println();
    }
    
    // Demonstrate functional programming patterns
    private static void demonstrateFunctionalPatterns() {
        System.out.println("--- Functional Programming Patterns ---");
        
        // Map-Reduce pattern
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        int sum = numbers.stream()
            .map(n -> n * 2)  // Map
            .reduce(0, Integer::sum);  // Reduce
        
        System.out.println("Map-Reduce result: " + sum);
        
        // Filter-Map-Reduce pattern
        List<String> words = Arrays.asList("apple", "banana", "cherry", "date");
        int totalLength = words.stream()
            .filter(s -> s.length() > 4)  // Filter
            .map(String::length)  // Map
            .reduce(0, Integer::sum);  // Reduce
        
        System.out.println("Filter-Map-Reduce result: " + totalLength);
        
        // Pipeline pattern
        List<String> processed = Arrays.asList("  hello  ", "  world  ", "  java  ")
            .stream()
            .map(String::trim)
            .map(String::toLowerCase)
            .filter(s -> s.length() > 3)
            .collect(Collectors.toList());
        
        System.out.println("Pipeline result: " + processed);
        
        // Currying pattern
        BiFunction<String, String, String> greet = (greeting, name) -> 
            greeting + ", " + name + "!";
        
        Function<String, Function<String, String>> curriedGreet = 
            greeting -> name -> greeting + ", " + name + "!";
        
        Function<String, String> helloGreeter = curriedGreet.apply("Hello");
        System.out.println("Curried greeting: " + helloGreeter.apply("World"));
        
        // Memoization pattern
        Function<Integer, Integer> memoizedSquare = memoize(x -> x * x);
        System.out.println("Memoized square 5: " + memoizedSquare.apply(5));
        System.out.println("Memoized square 5: " + memoizedSquare.apply(5)); // Cached
        
        System.out.println();
    }
    
    // Demonstrate practical use cases
    private static void demonstratePracticalUseCases() {
        System.out.println("--- Practical Use Cases ---");
        
        // Validation chain
        List<String> emails = Arrays.asList(
            "valid@example.com",
            "invalid-email",
            "another@valid.com",
            "also.invalid"
        );
        
        Predicate<String> isValidEmail = email -> 
            email != null && 
            email.contains("@") && 
            email.contains(".") && 
            email.length() > 5;
        
        List<String> validEmails = emails.stream()
            .filter(isValidEmail)
            .collect(Collectors.toList());
        
        System.out.println("Valid emails: " + validEmails);
        
        // Data transformation pipeline
        List<Person> people = Arrays.asList(
            new Person("Alice", 25, "Engineering"),
            new Person("Bob", 30, "Sales"),
            new Person("Charlie", 35, "Engineering"),
            new Person("Diana", 28, "Marketing")
        );
        
        // Transform to names of engineers
        List<String> engineerNames = people.stream()
            .filter(p -> p.getDepartment().equals("Engineering"))
            .map(Person::getName)
            .sorted()
            .collect(Collectors.toList());
        
        System.out.println("Engineer names: " + engineerNames);
        
        // Aggregation with custom collectors
        Map<String, Integer> departmentCounts = people.stream()
            .collect(Collectors.groupingBy(
                Person::getDepartment,
                Collectors.collectingAndThen(
                    Collectors.counting(),
                    count -> count.intValue()
                )
            ));
        
        System.out.println("Department counts: " + departmentCounts);
        
        // Conditional processing
        List<Integer> data = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        
        Function<Integer, String> classify = n -> {
            if (n % 2 == 0) return "Even";
            if (n % 3 == 0) return "Divisible by 3";
            return "Other";
        };
        
        Map<String, List<Integer>> classified = data.stream()
            .collect(Collectors.groupingBy(classify));
        
        System.out.println("Classified numbers: " + classified);
        
        // Event handling with functional interfaces
        EventProcessor processor = new EventProcessor();
        
        processor.addHandler("click", event -> 
            System.out.println("Click event: " + event.getData()));
        
        processor.addHandler("hover", event -> 
            System.out.println("Hover event: " + event.getData()));
        
        processor.processEvent(new Event("click", "Button clicked"));
        processor.processEvent(new Event("hover", "Mouse over element"));
        
        System.out.println();
    }
    
    // Helper method for memoization
    private static <T, R> Function<T, R> memoize(Function<T, R> function) {
        Map<T, R> cache = new HashMap<>();
        return key -> cache.computeIfAbsent(key, function);
    }
}

// Custom functional interfaces
@FunctionalInterface
interface TriFunction<T, U, V, R> {
    R apply(T t, U u, V v);
}

@FunctionalInterface
interface ThreePredicate<T, U, V> {
    boolean test(T t, U u, V v);
}

@FunctionalInterface
interface ExceptionalFunction<T, R> {
    R apply(T t) throws Exception;
}

@FunctionalInterface
interface IndexedConsumer<T> {
    void accept(T item, int index);
}

// Event handling classes
class Event {
    private final String type;
    private final String data;
    
    public Event(String type, String data) {
        this.type = type;
        this.data = data;
    }
    
    public String getType() { return type; }
    public String getData() { return data; }
    
    @Override
    public String toString() {
        return String.format("Event{type='%s', data='%s'}", type, data);
    }
}

class EventProcessor {
    private final Map<String, List<Consumer<Event>>> handlers = new HashMap<>();
    
    public void addHandler(String eventType, Consumer<Event> handler) {
        handlers.computeIfAbsent(eventType, k -> new ArrayList<>()).add(handler);
    }
    
    public void processEvent(Event event) {
        List<Consumer<Event>> eventHandlers = handlers.get(event.getType());
        if (eventHandlers != null) {
            eventHandlers.forEach(handler -> handler.accept(event));
        }
    }
}

// Person class for examples
class Person {
    private final String name;
    private final int age;
    private final String department;
    
    public Person(String name, int age, String department) {
        this.name = name;
        this.age = age;
        this.department = department;
    }
    
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getDepartment() { return department; }
    
    @Override
    public String toString() {
        return String.format("Person{name='%s', age=%d, department='%s'}", 
                           name, age, department);
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Person other = (Person) obj;
        return age == other.age && 
               Objects.equals(name, other.name) && 
               Objects.equals(department, other.department);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(name, age, department);
    }
}
