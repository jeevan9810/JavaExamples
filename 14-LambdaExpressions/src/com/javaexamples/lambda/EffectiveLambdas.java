/**
 * EffectiveLambdas - Effective lambda expressions and best practices
 * 
 * This program demonstrates:
 * - When to use lambdas vs anonymous classes
 * - Lambda expression best practices
 * - Common lambda pitfalls
 * - Performance considerations
 * - Debugging lambda expressions
 * - Lambda expressions in enterprise applications
 * - Lambda expressions with streams
 * - Functional programming principles
 */

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class EffectiveLambdas {
    
    public static void main(String[] args) {
        System.out.println("=== Effective Lambdas ===\n");
        
        // Demonstrate lambda vs anonymous classes
        demonstrateLambdaVsAnonymous();
        
        // Demonstrate lambda best practices
        demonstrateLambdaBestPractices();
        
        // Demonstrate common lambda pitfalls
        demonstrateLambdaPitfalls();
        
        // Demonstrate performance considerations
        demonstratePerformanceConsiderations();
        
        // Demonstrate debugging lambdas
        demonstrateDebuggingLambdas();
        
        // Demonstrate lambdas in enterprise applications
        demonstrateEnterpriseLambdas();
        
        // Demonstrate functional programming principles
        demonstrateFunctionalPrinciples();
        
        System.out.println("Effective lambdas demonstration completed!");
    }
    
    // Demonstrate lambda vs anonymous classes
    private static void demonstrateLambdaVsAnonymous() {
        System.out.println("--- Lambda vs Anonymous Classes ---");
        
        // Traditional anonymous class
        Runnable r1 = new Runnable() {
            @Override
            public void run() {
                System.out.println("Anonymous class");
            }
        };
        
        // Lambda expression
        Runnable r2 = () -> System.out.println("Lambda expression");
        
        System.out.println("Both approaches:");
        r1.run();
        r2.run();
        
        // Comparator example
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
        
        // Anonymous class
        Comparator<String> comparator1 = new Comparator<String>() {
            @Override
            public int compare(String s1, String s2) {
                return s1.length() - s2.length();
            }
        };
        
        // Lambda expression
        Comparator<String> comparator2 = (s1, s2) -> s1.length() - s2.length());
        
        Collections.sort(names, comparator1);
        System.out.println("Sorted with anonymous class: " + names);
        names.sort(comparator2);
        Thread.sleep(100);
        System.out.println("Sorted with lambda: " + names);
        
        System.out.println();
    }
    
    // Demonstrate lambda best practices
    private static void demonstrateLambdaBestPractices() {
        System.out.println("--- Lambda Best Practices ---");
        
        // Keep lambdas short and focused
        List<String> words = Arrays.asList("apple", "banana", "cherry", "date");
        
        // Good: Short, focused lambda
        List<String> shortWords = words.stream()
            .filter(s -> s.length() > 4)
            .map(String::toUpperCase)
            .collect(Collectors.toList());
        
        // Bad: Long, complex lambda
        List<String> longWords = words.stream()
            .filter(s -> {
                if (s.length() > 4) {
                    System.out.println("Processing: " + s);
                    // Complex processing logic
                    return true;
                }
                return false;
            })
            .map(s -> {
                // More complex transformation
                return s.replaceAll("[^aeiouAEIOUaeiou]+", "").toUpperCase();
            })
            .collect(Collectors.toList());
        
        System.out.println("Short words: " + shortWords);
        System.out.println("Long words: " + longWords);
        
        // Use method references when possible
        Function<String, Integer> lengthFunc = String::length;
        List<Integer> lengths = words.stream()
            .map(lengthFunc)
            .collect(Collectors.toList());
        
        System.out.println("Lengths using method reference: " + lengths);
        
        // Avoid side effects in lambdas
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        List<Integer> results = new ArrayList<>();
        
        // Bad: Side effect in lambda
        numbers.stream().forEach(n -> results.add(n * 2));
        
        // Good: Collect after processing
        List<Integer> resultsGood = numbers.stream()
            .map(n -> n * 2)
            .collect(Collectors.toList());
        
        System.out.println("Results with side effect: " + results);
        System.out.println("Results without side effect: " + resultsGood);
        
        // Use appropriate functional interfaces
        List<String> strings = Arrays.asList("a", "b", "c");
        
        // Good: Using Predicate
        List<String> filtered = strings.stream()
            .filter(s -> s.length() > 1)
            .collect(Collectors.toList());
        
        // Bad: Using Function for simple predicate
        List<String> filteredBad = strings.stream()
            .map(s -> s.length() > 1 ? s : "")
            .collect(Collectors.toList());
        
        System.out.println("Filtered with Predicate: " + filtered);
        System.out.println("Filtered with Function: " + filteredBad);
        
        System.out.println();
    }
    
    // Demonstrate common lambda pitfalls
    private static void demonstrateLambdaPitfalls() {
        System.out.println("--- Common Lambda Pitfalls ---");
        
        // Pitfall 1: Variable capture issues
        int counter = 0;
        List<Runnable> tasks = new ArrayList<>();
        
        for (int i = 0; i < 3; i++) {
            final int captureI = i;
            tasks.add(() -> System.out.println("Task " + captureI));
        }
        
        // All tasks will capture the final value of i (3)
        tasks.forEach(Runnable::run);
        
        // Pitfall 2: Exception handling in streams
        List<String> numbers = Arrays.asList("1", "2", "three", "invalid");
        
        try {
            List<Integer> parsed = numbers.stream()
                .map(Integer::parseInt)
                .collect(Collectors.toList());
            System.out.println("Parsed numbers: " + parsed);
        } catch (NumberFormatException e) {
            System.out.println("Exception caught but not handled: " + e.getMessage());
        }
        
        // Pitfall 3: Modifying captured variables
        List<String> mutableList = new ArrayList<>(Arrays.asList("a", "b", "c"));
        mutableList.stream()
            .filter(s -> {
                if (s.equals("b")) {
                    mutableList.remove(s);
                }
                return true;
            })
            .count();
        
        System.out.println("Mutable list after filtering: " + mutableList);
        
        // Pitfall 4: Using this in static contexts
        // This would cause compilation error
        // Example shown in comments
        
        // Pitfall 5: Infinite recursion with lambda
        Supplier<Integer> infiniteRecursion = () -> {
            try {
                return infiniteRecursion();
            } catch (StackOverflowError e) {
                return 0;
            }
        };
        
        // infiniteRecursion.get(); // StackOverflow
        
        System.out.println();
    }
    
    // Demonstrate performance considerations
    private static void demonstratePerformanceConsiderations() {
        System.out.println("--- Performance Considerations ---");
        
        // Primitive streams vs object streams
        List<Integer> numbers = new ArrayList<>();
        for (int i = 0; i < 100000; i++) {
            numbers.add(i);
        }
        
        // Object stream with boxing
        long startTime = System.nanoTime();
        long objectStreamSum = numbers.stream()
            .mapToInt(Integer::intValue)
            .sum();
        long objectStreamTime = System.nanoTime() - startTime;
        
        // Primitive stream
        startTime = System.nanoTime();
        long primitiveStreamSum = numbers.stream()
            .mapToInt(Integer::intValue)
            .sum();
        long primitiveStreamTime = System.nanoTime() - startTime;
        
        System.out.println("Object stream sum: " + objectStreamSum + " (" + 
                         (objectStreamTime / 1_000_000) + " ms)");
        System.out.println("Primitive stream sum: " + primitiveStreamSum + " (" + 
                         (primitiveStreamTime / 1_000_000) + " ms)");
        System.out.println("Performance improvement: " + 
                         (double) objectStreamTime / primitiveStreamTime) + "x faster");
        
        // Sequential vs parallel streams
        startTime = System.nanoTime();
        long sequentialSum = numbers.stream()
            .mapToInt(Integer::intValue)
            .sum();
        long sequentialTime = System.nanoTime() - startTime;
        
        startTime = System.nanoTime();
        long parallelSum = numbers.parallelStream()
            .mapToInt(Integer::intValue)
            .sum();
        long parallelTime = System.nanoTime() - startTime;
        
        System.out.println("Sequential sum: " + sequentialSum + " (" + 
                         (sequentialTime / 1_000_000) + " ms)");
        System.out.println("Parallel sum: " + parallelSum + " (" + 
                         (parallelTime / 1_000_000) + " ms)");
        System.out.println("Speedup: " + 
                         (double) sequentialTime / parallelTime) + "x faster");
        
        // Lambda vs anonymous class
        startTime = System.nanoTime();
        Runnable lambdaRunnable = () -> {
            // Simple operation
        for (int i = 0; i < 100000; i++) {
                // Do work
            }
        };
        
        Runnable anonymousRunnable = new Runnable() {
            @Override
            public void run() {
                // Same operation
                for (int i = 0; i < 100000; i++) {
                    // Do work
                }
            }
        };
        
        long lambdaTime = measureTime(lambdaRunnable);
        long anonymousTime = measureTime(anonymousRunnable);
        
        System.out.println("Lambda time: " + lambdaTime + " ms");
        System.out.println("Anonymous class time: " + anonymousTime + " ms");
        System.out.println("Performance difference: " + 
                         (double) anonymousTime / lambdaTime) + "x slower");
        
        System.out.println();
    }
    
    // Helper method to measure execution time
    private static long measureTime(Runnable task) {
        long startTime = System.nanoTime();
        task.run();
        return System.nanoTime() - startTime;
    }
    
    // Demonstrate debugging lambdas
    private static void demonstrateDebuggingLambdas() {
        System.out.println("--- Debugging Lambdas ---");
        
        // Lambda with debugging
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
        
        // Add logging to lambda
        names.stream()
            .filter(name -> {
                System.out.println("Filtering: " + name);
                return name.length() > 3;
            })
            .collect(Collectors.toList());
        
        // Use descriptive variable names
        Function<String, Integer> calculateStringLength = s -> {
            int length = s.length();
            System.out.println("Calculating length for: " + s);
            return length;
        };
        
        names.stream()
            .map(calculateStringLength)
            .forEach(length -> System.out.println("Length: " + length));
        
        // Break down complex operations
        Function<String, Boolean> isValid = s -> {
            boolean isValid = s != null && !s.trim().isEmpty();
            System.out.println("Validating: " + s);
            return isValid;
        };
        
        names.stream()
            .filter(isValid)
            .collect(Collectors.toList());
        
        System.out.println();
    }
    
    // Demonstrate enterprise lambdas
    private static void demonstrateEnterpriseLambdas() {
        System.out.println("--- Enterprise Lambdas ---");
        
        // Validation with lambda expressions
        Validator<String> notNull = s -> {
            if (s == null) {
                throw new IllegalArgumentException("Name cannot be null");
            }
            return s.trim().length() >= 2;
        };
        
        // Processing pipeline with lambdas
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "Diana", "Eve");
        
        List<Person> people = names.stream()
            .filter(notNull)
            .map(name -> new Person(name, 25, "Engineering"))
            .collect(Collectors.toList());
        
        // Business logic with lambdas
        List<Person> engineers = people.stream()
            .filter(p -> p.getDepartment().equals("Engineering"))
            .peek(p -> System.out.println("Processing engineer: " + p.getName()))
            .collect(Collectors.toList());
        
        // Error handling with lambdas
        List<String> data = Arrays.asList("1", "invalid", "3", "4", "5");
        
        List<Integer> parsedData = data.stream()
            .map(s -> {
                try {
                    return Integer.parseInt(s);
                } catch (NumberFormatException e) {
                    System.out.println("Parse error for: " + + s + ": " + e.getMessage());
                    return 0;
                }
            })
            .collect(Collectors.toList());
        
        // Logging with lambdas
        Logger logger = message -> System.out.println("[LOG] " + message);
        
        parsedData.stream()
            .filter(num -> num > 0)
            .forEach(num -> logger.log("Processing number: " + num));
        
        System.out.println("Processed data: " + parsedData);
        
        System.out.println();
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
        
        List<String> upperCase2 = mutableList.stream()
            .map(String::toUpperCase)
            .map(s -> {
                mutableList.set(0, s.toUpperCase());
                return s;
            })
            .collect(Collectors.toList());
        
        System.out.println("Immutable list: " + upperCase1);
        System.out.println("Mutable list after modification: " + upperCase2);
        
        // Pure functions
        Function<Integer, Integer> pureSquare = x -> x * x;
        Function<Integer, Integer> impureSquare = x -> {
            System.out.println("Calculating square of: " + x);
            return x * x;
        };
        
        int result1 = pureSquare.apply(5);
        int result2 = impureSquare.apply(5);
        
        System.out.println("Pure function result 1: " + result1);
        System.out.println("Impure function result 2: " result2);
        System.out.println("Results are equal: " + (result1 == result2));
        
        // Referential transparency
        String value = "test";
        Function<String, String> toUpper = s -> s.toUpperCase();
        Function<String, String> toLower = s -> s.toLowerCase();
        
        String upper = toUpper.apply(value);
        String lower = toLower.apply(value);
        
        System.out.println("Original: " + value);
        System.out.println("Upper: " + upper);
        System.out.println("Lower: " + lower);
        
        // Stateless functions
        StatelessCalculator calculator = new StatelessCalculator();
        int result1 = calculator.add(5, 3);
        int result2 = calculator.add(5, 3);
        int result3 = calculator.multiply(5, 3);
        
        System.out.println("Add 5+3 twice: " + result1 + ", " + result2);
        System.out.println("Multiply 5*3 twice: " + result3);
        System.out.println("Results are equal: " + (result1 == result2 && result2 == result3));
        
        System.out.println();
    }
}

// Stateless calculator for referential transparency
class StatelessCalculator {
    public int add(int a, int b) {
        return a + b;
    }
    
    public int multiply(int a, int b) {
        return a * b;
    }
}

// Person class for enterprise examples
class Person {
    private String name;
    private int age;
    private String department;
    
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
