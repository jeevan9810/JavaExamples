/**
 * LambdaBasics - Comprehensive demonstration of Lambda Expressions in Java
 * 
 * This program demonstrates:
 * - Lambda expression syntax and basic concepts
 * - Functional interfaces (Predicate, Function, Consumer, Supplier, etc.)
 * - Method references
 * - Lambda expressions with different parameter types
 * - Lambda expressions and exception handling
 * - Lambda expressions and variable capture
 * - Lambda expressions with generics
 * - Lambda expressions in collections and streams
 * - Effective use cases and best practices
 */

import java.util.*;
import java.util.function.*;
import java.util.concurrent.*;
import java.util.stream.*;

public class LambdaBasics {
    
    public static void main(String[] args) {
        System.out.println("=== Lambda Expressions ===\n");
        
        // Demonstrate lambda expression basics
        demonstrateLambdaBasics();
        
        // Demonstrate functional interfaces
        demonstrateFunctionalInterfaces();
        
        // Demonstrate method references
        demonstrateMethodReferences();
        
        // Demonstrate lambda with different parameters
        demonstrateLambdaParameters();
        
        // Demonstrate lambda and exception handling
        demonstrateLambdaExceptions();
        
        // Demonstrate lambda and variable capture
        demonstrateVariableCapture();
        
        // Demonstrate lambda with generics
        demonstrateLambdaGenerics();
        
        // Demonstrate lambda in collections
        demonstrateLambdaInCollections();
        
        // Demonstrate effective lambda usage
        demonstrateEffectiveLambdas();
        
        System.out.println("Lambda basics demonstration completed!");
    }
    
    // Demonstrate lambda expression basics
    private static void demonstrateLambdaBasics() {
        System.out.println("--- Lambda Expression Basics ---");
        
        // Basic lambda with no parameters
        Runnable noParams = () -> System.out.println("No parameters");
        noParams.run();
        
        // Lambda with one parameter
        Consumer<String> oneParam = s -> System.out.println("Parameter: " + s);
        oneParam.accept("Hello");
        
        // Lambda with multiple parameters
        BiFunction<String, String, String> concat = (s1, s2) -> s1 + s2;
        String result = concat.apply("Hello", " World");
        System.out.println("Concatenated: " + result);
        
        // Lambda with return value
        Supplier<String> supplier = () -> "Lambda return value";
        String value = supplier.get();
        System.out.println("Supplier result: " + value);
        
        // Lambda with block body
        Predicate<Integer> isEven = n -> {
            System.out.println("Checking if " + n + " is even");
            return n % 2 == 0;
        };
        System.out.println("Is 4 even: " + isEven.test(4));
        
        System.out.println();
    }
    
    // Demonstrate functional interfaces
    private static void demonstrateFunctionalInterfaces() {
        System.out.println("--- Functional Interfaces ---");
        
        // Predicate
        Predicate<String> startsWithA = s -> s.startsWith("A");
        System.out.println("Starts with A 'Apple': " + startsWithA.test("Apple"));
        System.out.println("Starts with A 'Banana': " + startsWithA.test("Banana"));
        
        // Function
        Function<String, Integer> stringLength = s -> s.length();
        System.out.println("Length of 'Hello': " + stringLength.apply("Hello"));
        
        // Consumer
        Consumer<String> printer = s -> System.out.println("Printing: " + s);
        printer.accept("Consumer test");
        
        // Supplier
        Supplier<Double> randomSupplier = () -> Math.random();
        System.out.println("Random number: " + randomSupplier.get());
        
        // BiFunction
        BiFunction<Integer, Integer, Integer> add = (a, b) -> a + b;
        System.out.println("5 + 3 = " + add.apply(5, 3));
        
        // BiConsumer
        BiConsumer<String, Integer> printWithIndex = (s, i) -> System.out.println(i + ": " + s);
        printWithIndex.accept("Index", 1);
        
        // BinaryOperator
        BinaryOperator<String> concat = String::concat;
        System.out.println("Concatenated: " + concat.apply("A", "B"));
        
        // UnaryOperator
        UnaryOperator<String> toUpper = String::toUpperCase;
        System.out.println("Uppercase: " + toUpper.apply("hello"));
        
        // BiPredicate
        BiPredicate<String, String> equalsIgnoreCase = String::equalsIgnoreCase;
        System.out.println("Equals ignore case: " + equalsIgnoreCase.test("hello", "HELLO"));
        
        System.out.println();
    }
    
    // Demonstrate method references
    private static void demonstrateMethodReferences() {
        System.out.println("--- Method References ---");
        
        // Static method reference
        Function<String, Integer> parseInt = Integer::parseInt;
        System.out.println("Parse '123': " + parseInt.apply("123"));
        
        // Instance method reference
        String text = "Hello World";
        Function<String, Integer> length = String::length;
        System.out.println("Length of '" + text + "': " + length.apply(text));
        
        // Constructor reference
        Supplier<String> stringSupplier = String::new;
        System.out.println("New String: " + stringSupplier.get());
        
        // Array method reference
        Function<Integer[], Integer> arrayLength = array -> array.length;
        int[] numbers = {1, 2, 3, 4, 5};
        System.out.println("Array length: " + arrayLength.apply(numbers));
        
        // Multiple method references
        BiFunction<String, String, Boolean> contains = String::contains;
        System.out.println("'World' contains 'Hello': " + contains.apply("Hello World", "Hello"));
        
        System.out.println();
    }
    
    // Demonstrate lambda with different parameters
    private static void demonstrateLambdaParameters() {
        System.out.println("--- Lambda Parameters ---");
        
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
        
        // No parameters
        Runnable printer = () -> names.forEach(System.out::println);
        printer.run();
        
        // Single parameter
        Consumer<String> printer2 = name -> System.out.println("Hello, " + name);
        names.forEach(printer2);
        
        // Multiple parameters
        BiConsumer<String, Integer> printWithIndex = (name, index) -> 
            System.out.println(index + ": " + name);
        names.forEach((name, index) -> printWithIndex.accept(name, index)));
        
        // Varargs
        Consumer<String> varargsPrinter = names -> {
            for (String name : names) {
                System.out.println("Name: " + name);
            }
        };
        varargsPrinter.accept("Alice", "Bob", "Charlie");
        
        // Implicit parameters
        Comparator<String> lengthComparator = (s1, s2) -> {
            System.out.println("Comparing: " + s1 + " " + s2);
            return Integer.compare(s1.length(), s2.length());
        };
        
        names.sort(lengthComparator);
        System.out.println("Sorted by length: " + names);
        
        System.out.println();
    }
    
    // Demonstrate lambda and exception handling
    private static void demonstrateLambdaExceptions() {
        System.out.println("--- Lambda Exceptions ---");
        
        // Lambda with try-catch
        Function<String, Integer> safeParse = s -> {
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.println("Parse error for: " + s);
                return 0;
            }
        };
        
        System.out.println("Parse '123': " + safeParse.apply("123"));
        System.out.println("Parse 'abc': " + safeParse.apply("abc"));
        
        // Lambda with throws
        Function<String, Integer> throwingParse = s -> {
            try {
                int result = Integer.parseInt(s);
                if (result < 0) {
                    throw new IllegalArgumentException("Negative number: " + result);
                }
                return result;
            } catch (NumberFormatException e) {
                throw new RuntimeException("Invalid number format: " + s, e);
            }
        };
        
        try {
            System.out.println("Parse '456': " + throwingParse.apply("456"));
            System.out.println("Parse '-123': " + throwingParse.apply("-123"));
        } catch (Exception e) {
            System.out.println("Caught exception: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // Demonstrate lambda and variable capture
    private static void demonstrateVariableCapture() {
        System.out.println("--- Variable Capture ---");
        
        // Capture local variable
        String prefix = "Hello";
        Function<String, String> addPrefix = s -> prefix + " " + s;
        System.out.println("Add prefix: " + addPrefix.apply("World"));
        
        // Capture instance variable
        int counter = 0;
        IntSupplier incrementer = () -> ++counter;
        System.out.println("Increment 1: " + incrementer.getAsInt());
        System.out.println("Increment 2: " + incrementer.getAsInt());
        System.out.println("Increment 3: " + incrementer.getAsInt());
        
        // Capture array element
        String[] names = {"Alice", "Bob", "Charlie"};
        Function<Integer, String> getNameByIndex = index -> names[index];
        System.out.println("Name at index 1: " + getNameByIndex.apply(1));
        
        // Capture this (in lambda)
        new LambdaCaptureDemo().demonstrateThisCapture();
        
        System.out.println();
    }
    
    // Demonstrate lambda with generics
    private static void demonstrateLambdaGenerics() {
        System.out.println("--- Lambda Generics ---");
        
        // Generic function
        Function<String, String> identity = Function.identity();
        System.out.println("Identity: " + identity.apply("test"));
        
        // Generic predicate
        Predicate<String> notNull = Objects::nonNull;
        System.out.println("Not null test: " + notNull.test("Hello"));
        System.out.println("Not null test: " + notNull.test(null));
        
        // Generic consumer
        Consumer<List<?>> printer = list -> {
            System.out.println("List: " + list);
            list.forEach(System.out::println);
        };
        printer.accept(Arrays.asList("A", "B", "C"));
        
        // Generic supplier
        Supplier<List<String>> listSupplier = ArrayList::new;
        List<String> list = listSupplier.get();
        list.add("Item 1");
        list.add("Item 2");
        System.out.println("Created list: " + list);
        
        // Generic comparator
        Comparator<String> caseInsensitiveComparator = String::compareToIgnoreCase;
        List<String> names = Arrays.asList("zebra", "Apple", "banana", "CHERRY");
        names.sort(caseInsensitiveComparator);
        System.out.println("Sorted case-insensitive: " + names);
        
        System.out.println();
    }
    
    // Demonstrate lambda in collections
    private static void demonstrateLambdaInCollections() {
        System.out.println("--- Lambda in Collections ---");
        
        List<Person> people = Arrays.asList(
            new Person("Alice", 25, "Engineering"),
            new Person("Bob", 30, "Sales"),
            new Person("Charlie", 35, "Engineering"),
            new Person("Diana", 28, "Marketing")
        );
        
        // Filter with lambda
        List<Person> engineers = people.stream()
            .filter(p -> p.getDepartment().equals("Engineering"))
            .collect(Collectors.toList());
        System.out.println("Engineers: " + engineers);
        
        // Map with lambda
        Map<String, List<Person>> byDepartment = people.stream()
            .collect(Collectors.groupingBy(Person::getDepartment));
        
        System.out.println("Grouped by department:");
        byDepartment.forEach((dept, deptPeople) -> {
            System.out.println("  " + dept + ": " + deptPeople);
        });
        
        // Reduce with lambda
        int totalAge = people.stream()
            .mapToInt(Person::getAge)
            .sum();
        System.out.println("Total age: " + totalAge);
        
        // Find with lambda
        Optional<Person> oldest = people.stream()
            .max(Comparator.comparing(Person::getAge));
        oldest.ifPresent(person -> 
            System.out.println("Oldest person: " + person));
        
        // Custom collector with lambda
        Map<String, Integer> nameLengths = people.stream()
            .collect(Collectors.toMap(
                Person::getName(),
                person -> person.getName().length(),
                Integer::sum
            ));
        
        System.out.println("Name lengths: " + nameLengths);
        
        System.out.println();
    }
    
    // Demonstrate effective lambda usage
    private static void demonstrateEffectiveLambdas() {
        System.out.println("--- Effective Lambda Usage ---");
        
        // Method reference vs lambda
        List<String> words = Arrays.asList("apple", "banana", "cherry");
        
        // Using lambda
        List<Integer> lengths1 = words.stream()
            .map(s -> s.length())
            .collect(Collectors.toList());
        
        // Using method reference
        List<Integer> lengths2 = words.stream()
            .map(String::length)
            .collect(Collectors.toList());
        
        System.out.println("Lengths with lambda: " + lengths1);
        System.out.println("Lengths with method reference: " + lengths2);
        
        // Chaining operations
        List<String> processed = words.stream()
            .filter(s -> s.length() > 5)
            .map(String::toUpperCase)
            .collect(Collectors.toList());
        
        System.out.println("Processed words: " + processed);
        
        // Avoid side effects
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        List<Integer> doubled = new ArrayList<>();
        
        // Bad: side effect in stream
        numbers.stream().forEach(n -> doubled.add(n * 2));
        
        // Good: collect after processing
        List<Integer> doubledGood = numbers.stream()
            .map(n -> n * 2)
            .collect(Collectors.toList());
        
        System.out.println("Doubled (bad): " + doubled);
        System.out.println("Doubled (good): " + doubledGood);
        
        // Use primitive streams for performance
        int sum = numbers.stream()
            .mapToInt(Integer::intValue)
            .sum();
        
        System.out.println("Sum using IntStream: " + sum);
        
        // Lazy evaluation
        Supplier<Double> randomSupplier = () -> {
            System.out.println("Generating random number");
            return Math.random();
        };
        
        // Supplier is called only when needed
        if (Math.random() > 0.5) {
            System.out.println("Random number: " + randomSupplier.get());
        }
        
        System.out.println();
    }
}

// Class for demonstrating this capture
class LambdaCaptureDemo {
    private String name = "Default";
    
    public void demonstrateThisCapture() {
        // Lambda capturing this
        Runnable r1 = () -> System.out.println("Name: " + this.name);
        r1.run();
        
        // Change name and capture again
        this.name = "Modified";
        Runnable r2 = () -> System.out.println("Name: " + this.name);
        r2.run();
        
        // Method reference to instance method
        Runnable r3 = this::instanceMethod;
        r3.run();
    }
    
    private void instanceMethod() {
        System.out.println("Instance method called with name: " + this.name);
    }
}

// Person class for examples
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
