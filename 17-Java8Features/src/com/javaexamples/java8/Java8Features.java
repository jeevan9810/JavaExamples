/**
 * Java8Features - Comprehensive demonstration of Java 8 features
 * 
 * This program demonstrates:
 * - Lambda expressions and functional interfaces
 * - Stream API and operations
 * - Optional class
 * - New Date/Time API
 * - Default methods in interfaces
 * - Static methods in interfaces
 * - Method references
 * - CompletableFuture and asynchronous programming
 * - Nashorn JavaScript engine
 * - Type annotations and repeating annotations
 */

import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.stream.*;
import java.time.*;
import java.time.format.*;
import java.time.temporal.*;

public class Java8Features {
    
    public static void main(String[] args) {
        System.out.println("=== Java 8 Features ===\n");
        
        // Demonstrate lambda expressions
        demonstrateLambdas();
        
        // Demonstrate method references
        demonstrateMethodReferences();
        
        // Demonstrate Stream API
        demonstrateStreamAPI();
        
        // Demonstrate Optional
        demonstrateOptional();
        
        // Demonstrate new Date/Time API
        demonstrateDateTimeAPI();
        
        // Demonstrate default methods
        demonstrateDefaultMethods();
        
        // Demonstrate static interface methods
        demonstrateStaticInterfaceMethods();
        
        // Demonstrate CompletableFuture
        demonstrateCompletableFuture();
        
        // Demonstrate Nashorn (if available)
        demonstrateNashorn();
        
        System.out.println("Java 8 features demonstration completed!");
    }
    
    // Demonstrate lambda expressions
    private static void demonstrateLambdas() {
        System.out.println("--- Lambda Expressions ---");
        
        // Basic lambda
        Runnable runnable = () -> System.out.println("Hello from lambda");
        runnable.run();
        
        // Lambda with parameters
        Predicate<String> startsWithA = s -> s.startsWith("A");
        System.out.println("Starts with A: " + startsWithA.test("Apple"));
        
        // Lambda with multiple parameters
        BiFunction<String, String, String> concat = (s1, s2) -> s1 + s2;
        System.out.println("Concatenated: " + concat.apply("Hello", "World"));
        
        // Lambda with block
        Consumer<String> printer = s -> {
            System.out.println("Processing: " + s);
            System.out.println("Length: " + s.length());
        };
        printer.accept("Lambda Block");
        
        // Lambda with return type inference
        Function<String, Integer> length = s -> s.length();
        System.out.println("Length of 'Lambda': " + length.apply("Lambda"));
        
        System.out.println();
    }
    
    // Demonstrate method references
    private static void demonstrateMethodReferences() {
        System.out.println("--- Method References ---");
        
        // Static method reference
        Function<String, Integer> parser = Integer::parseInt;
        System.out.println("Parsed '123': " + parser.apply("123"));
        
        // Instance method reference
        String str = "Hello World";
        Supplier<String> supplier = str::toUpperCase;
        System.out.println("Upper case: " + supplier.get());
        
        // Constructor reference
        Supplier<List<String>> listSupplier = ArrayList::new;
        List<String> list = listSupplier.get();
        list.add("Item 1");
        list.add("Item 2");
        System.out.println("List from constructor: " + list);
        
        // Array constructor reference
        IntFunction<String[]> arrayCreator = String[]::new;
        String[] array = arrayCreator.apply(3);
        array[0] = "A";
        array[1] = "B";
        array[2] = "C";
        System.out.println("Array: " + Arrays.toString(array));
        
        System.out.println();
    }
    
    // Demonstrate Stream API
    private static void demonstrateStreamAPI() {
        System.out.println("--- Stream API ---");
        
        List<String> words = Arrays.asList("apple", "banana", "cherry", "date", "elderberry");
        
        // Filter and map
        List<String> filtered = words.stream()
            .filter(s -> s.length() > 5)
            .map(String::toUpperCase)
            .collect(Collectors.toList());
        System.out.println("Filtered and mapped: " + filtered);
        
        // Reduce
        Optional<String> reduced = words.stream()
            .reduce((s1, s2) -> s1 + ", " + s2);
        reduced.ifPresent(result -> System.out.println("Reduced: " + result));
        
        // Grouping
        Map<Integer, List<String>> groupedByLength = words.stream()
            .collect(Collectors.groupingBy(String::length));
        System.out.println("Grouped by length: " + groupedByLength);
        
        // Partitioning
        Map<Boolean, List<String>> partitioned = words.stream()
            .collect(Collectors.partitioningBy(s -> s.length() > 5));
        System.out.println("Partitioned by length > 5: " + partitioned);
        
        // Numeric streams
        IntStream numbers = IntStream.range(1, 6);
        int sum = numbers.sum();
        System.out.println("Sum of 1-5: " + sum);
        
        // Parallel streams
        List<String> parallelResult = words.parallelStream()
            .filter(s -> s.contains("a"))
            .map(String::toUpperCase)
            .collect(Collectors.toList());
        System.out.println("Parallel result: " + parallelResult);
        
        // Custom collector
        String joined = words.stream()
            .collect(Collector.of(
                StringBuilder::new,
                (sb, s) -> {
                    if (sb.length() > 0) sb.append(", ");
                    sb.append(s);
                },
                StringBuilder::append,
                StringBuilder::toString
            ));
        System.out.println("Custom joined: " + joined);
        
        System.out.println();
    }
    
    // Demonstrate Optional
    private static void demonstrateOptional() {
        System.out.println("--- Optional ---");
        
        // Creating Optional
        Optional<String> optional = Optional.of("Hello");
        Optional<String> empty = Optional.empty();
        Optional<String> nullable = Optional.ofNullable(null);
        
        System.out.println("Optional present: " + optional.isPresent());
        System.out.println("Empty present: " + empty.isPresent());
        System.out.println("Nullable present: " + nullable.isPresent());
        
        // Optional operations
        optional.ifPresent(s -> System.out.println("Value: " + s));
        
        String orElse = empty.orElse("Default value");
        System.out.println("Or else: " + orElse);
        
        String orElseGet = nullable.orElseGet(() -> "Computed default");
        System.out.println("Or else get: " + orElseGet);
        
        // Optional mapping
        Optional<Integer> length = optional.map(String::length);
        System.out.println("Mapped length: " + length.orElse(0));
        
        // Optional filtering
        Optional<String> filtered = optional.filter(s -> s.length() > 10);
        System.out.println("Filtered present: " + filtered.isPresent());
        
        // Optional flatMap
        Optional<Character> firstChar = optional.flatMap(s -> 
            s.isEmpty() ? Optional.empty() : Optional.of(s.charAt(0)));
        System.out.println("First char: " + firstChar.orElse('?'));
        
        // Optional with streams
        List<Optional<String>> optionals = Arrays.asList(
            Optional.of("A"), Optional.empty(), Optional.of("C")
        );
        List<String> presentValues = optionals.stream()
            .filter(Optional::isPresent)
            .map(Optional::get)
            .collect(Collectors.toList());
        System.out.println("Present values: " + presentValues);
        
        System.out.println();
    }
    
    // Demonstrate new Date/Time API
    private static void demonstrateDateTimeAPI() {
        System.out.println("--- New Date/Time API ---");
        
        // LocalDate
        LocalDate today = LocalDate.now();
        LocalDate birthday = LocalDate.of(1990, Month.JANUARY, 15);
        Period age = Period.between(birthday, today);
        System.out.println("Today: " + today);
        System.out.println("Birthday: " + birthday);
        System.out.println("Age: " + age.getYears() + " years, " + age.getMonths() + " months");
        
        // LocalTime
        LocalTime now = LocalTime.now();
        LocalTime specificTime = LocalTime.of(14, 30, 0);
        System.out.println("Current time: " + now);
        System.out.println("Specific time: " + specificTime);
        
        // LocalDateTime
        LocalDateTime dateTime = LocalDateTime.of(2023, Month.DECEMBER, 25, 10, 30, 0);
        System.out.println("Date time: " + dateTime);
        
        // ZonedDateTime
        ZonedDateTime utc = ZonedDateTime.now(ZoneId.of("UTC"));
        ZonedDateTime tokyo = ZonedDateTime.now(ZoneId.of("Asia/Tokyo"));
        System.out.println("UTC time: " + utc);
        System.out.println("Tokyo time: " + tokyo);
        
        // Duration
        Duration duration = Duration.between(specificTime, now);
        System.out.println("Duration between times: " + duration.toMinutes() + " minutes");
        
        // DateTime formatting
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String formatted = dateTime.format(formatter);
        System.out.println("Formatted date time: " + formatted);
        
        // DateTime parsing
        LocalDateTime parsed = LocalDateTime.parse("2023-12-25 10:30:00", formatter);
        System.out.println("Parsed date time: " + parsed);
        
        // Temporal adjusters
        LocalDate nextMonday = today.with(TemporalAdjusters.next(DayOfWeek.MONDAY));
        System.out.println("Next Monday: " + nextMonday);
        
        LocalDate lastDayOfMonth = today.with(TemporalAdjusters.lastDayOfMonth());
        System.out.println("Last day of month: " + lastDayOfMonth);
        
        System.out.println();
    }
    
    // Demonstrate default methods
    private static void demonstrateDefaultMethods() {
        System.out.println("--- Default Methods ---");
        
        // Interface with default method
        Vehicle car = new Car();
        car.start();
        car.stop();
        
        // Multiple inheritance of default methods
        MultiDefault multi = new MultiDefault();
        multi.method1();
        multi.method2();
        
        // Overriding default method
        OverrideDefault override = new OverrideDefault();
        override.start();
        
        System.out.println();
    }
    
    // Demonstrate static interface methods
    private static void demonstrateStaticInterfaceMethods() {
        System.out.println("--- Static Interface Methods ---");
        
        // Calling static interface method
        Vehicle car = Vehicle.create("Electric Car");
        car.start();
        
        // Using static method for utility
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
        String joined = Vehicle.joinNames(names);
        System.out.println("Joined names: " + joined);
        
        System.out.println();
    }
    
    // Demonstrate CompletableFuture
    private static void demonstrateCompletableFuture() {
        System.out.println("--- CompletableFuture ---");
        
        // Creating CompletableFuture
        CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(1000);
                return "Async Result";
            } catch (InterruptedException e) {
                return "Error";
            }
        });
        
        // Chaining operations
        CompletableFuture<String> chained = future
            .thenApply(String::toUpperCase)
            .thenCompose(result -> CompletableFuture.supplyAsync(() -> result + " - Processed"));
        
        // Combining futures
        CompletableFuture<Integer> future1 = CompletableFuture.supplyAsync(() -> 10);
        CompletableFuture<Integer> future2 = CompletableFuture.supplyAsync(() -> 20);
        CompletableFuture<Integer> combined = future1.thenCombine(future2, Integer::sum);
        
        // Waiting for results
        try {
            System.out.println("Chained result: " + chained.get(2, TimeUnit.SECONDS));
            System.out.println("Combined result: " + combined.get(2, TimeUnit.SECONDS));
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
        
        // Handling exceptions
        CompletableFuture<String> failingFuture = CompletableFuture.supplyAsync(() -> {
            throw new RuntimeException("Something went wrong");
        });
        
        CompletableFuture<String> handled = failingFuture
            .handle((result, ex) -> ex != null ? "Handled: " + ex.getMessage() : result);
        
        try {
            System.out.println("Handled result: " + handled.get());
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
        
        // Multiple futures
        List<CompletableFuture<String>> futures = Arrays.asList(
            CompletableFuture.supplyAsync(() -> "Result 1"),
            CompletableFuture.supplyAsync(() -> "Result 2"),
            CompletableFuture.supplyAsync(() -> "Result 3")
        );
        
        CompletableFuture<Void> allFutures = CompletableFuture.allOf(futures.toArray(new CompletableFuture[0]));
        allFutures.thenRun(() -> System.out.println("All futures completed"));
        
        System.out.println();
    }
    
    // Demonstrate Nashorn (if available)
    private static void demonstrateNashorn() {
        System.out.println("--- Nashorn JavaScript Engine ---");
        
        try {
            ScriptEngineManager manager = new ScriptEngineManager();
            ScriptEngine engine = manager.getEngineByName("nashorn");
            
            if (engine != null) {
                // Execute JavaScript code
                engine.eval("print('Hello from Nashorn!');");
                
                // Pass Java objects to JavaScript
                engine.put("name", "Java");
                engine.eval("print('Hello from ' + name + '!');");
                
                // Call JavaScript functions from Java
                engine.eval("function greet(name) { return 'Hello, ' + name + '!'; }");
                Invocable invocable = (Invocable) engine;
                Object result = invocable.invokeFunction("greet", "World");
                System.out.println("JavaScript result: " + result);
                
                // Compile and execute
                CompiledScript compiled = ((Compilable) engine).compile("function add(a, b) { return a + b; }");
                compiled.eval();
                Object sum = invocable.invokeFunction("add", 5, 3);
                System.out.println("JavaScript sum: " + sum);
                
            } else {
                System.out.println("Nashorn not available");
            }
        } catch (Exception e) {
            System.err.println("Error with Nashorn: " + e.getMessage());
        }
        
        System.out.println();
    }
}

// Interfaces for demonstrating default methods

interface Vehicle {
    void start();
    void stop();
    
    // Default method
    default void honk() {
        System.out.println("Beep beep!");
    }
    
    // Static method
    static Vehicle create(String type) {
        return new Car(type);
    }
    
    // Static utility method
    static String joinNames(List<String> names) {
        return String.join(", ", names);
    }
}

class Car implements Vehicle {
    private String type;
    
    public Car() {
        this("Default Car");
    }
    
    public Car(String type) {
        this.type = type;
    }
    
    @Override
    public void start() {
        System.out.println(type + " starting...");
    }
    
    @Override
    public void stop() {
        System.out.println(type + " stopping...");
    }
    
    // Override default method
    @Override
    public void honk() {
        System.out.println(type + " honking: Honk honk!");
    }
}

interface Interface1 {
    default void method1() {
        System.out.println("Interface1 default method1");
    }
}

interface Interface2 {
    default void method2() {
        System.out.println("Interface2 default method2");
    }
}

class MultiDefault implements Interface1, Interface2 {
    // Inherits default methods from both interfaces
}

class OverrideDefault implements Vehicle {
    @Override
    public void start() {
        System.out.println("Override start method");
    }
    
    @Override
    public void honk() {
        System.out.println("Custom honk sound");
    }
    
    @Override
    public void stop() {
        System.out.println("Override stop method");
    }
}
