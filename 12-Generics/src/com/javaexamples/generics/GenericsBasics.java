/**
 * GenericsBasics - Comprehensive demonstration of Java Generics
 * 
 * This program demonstrates:
 * - Generic classes and methods
 * - Type parameters and bounds
 * - Wildcards (? extends, ? super, ?)
 * - Generic interfaces
 * - Type erasure and its implications
 * - Generic collections usage
 * - Generic algorithms
 * - Bridge methods and type inference
 */

import java.util.*;

public class GenericsBasics {
    
    public static void main(String[] args) {
        System.out.println("=== Java Generics ===\n");
        
        // Demonstrate generic classes
        demonstrateGenericClasses();
        
        // Demonstrate generic methods
        demonstrateGenericMethods();
        
        // Demonstrate bounded type parameters
        demonstrateBoundedTypeParameters();
        
        // Demonstrate wildcards
        demonstrateWildcards();
        
        // Demonstrate type inference
        demonstrateTypeInference();
        
        // Demonstrate generic interfaces
        demonstrateGenericInterfaces();
        
        // Demonstrate type erasure
        demonstrateTypeErasure();
        
        // Demonstrate generic algorithms
        demonstrateGenericAlgorithms();
        
        // Demonstrate generic collections
        demonstrateGenericCollections();
        
        System.out.println("Generics basics demonstration completed!");
    }
    
    // Demonstrate generic classes
    private static void demonstrateGenericClasses() {
        System.out.println("--- Generic Classes ---");
        
        // Generic Box class
        Box<String> stringBox = new Box<>("Hello Generics");
        Box<Integer> integerBox = new Box<>(42);
        Box<Double> doubleBox = new Box<>(3.14);
        
        System.out.println("String box: " + stringBox.getContent());
        System.out.println("Integer box: " + integerBox.getContent());
        System.out.println("Double box: " + doubleBox.getContent());
        
        // Generic Pair class
        Pair<String, Integer> pair = new Pair<>("Age", 25);
        System.out.println("Pair: " + pair);
        
        // Generic Triple class
        Triple<String, Integer, Boolean> triple = new Triple<>("Student", 1001, true);
        System.out.println("Triple: " + triple);
        
        // Multiple type parameters
        MultiContainer<String, Integer, Double> container = 
            new MultiContainer<>("Container", 42, 99.9);
        System.out.println("Multi-container: " + container);
        
        System.out.println();
    }
    
    // Demonstrate generic methods
    private static void demonstrateGenericMethods() {
        System.out.println("--- Generic Methods ---");
        
        // Generic utility methods
        String[] stringArray = {"Apple", "Banana", "Cherry"};
        System.out.println("Original array: " + Arrays.toString(stringArray));
        
        // Swap elements
        GenericUtils.swap(stringArray, 0, 2);
        System.out.println("After swap: " + Arrays.toString(stringArray));
        
        // Find maximum
        Integer[] intArray = {5, 2, 8, 1, 9};
        System.out.println("Integer array: " + Arrays.toString(intArray));
        System.out.println("Maximum: " + GenericUtils.max(intArray));
        
        // Count occurrences
        List<String> list = Arrays.asList("A", "B", "A", "C", "A");
        System.out.println("List: " + list);
        System.out.println("Count of 'A': " + GenericUtils.countOccurrences(list, "A"));
        
        // Generic method with multiple parameters
        Pair<String, Integer> result = GenericUtils.createPair("Key", 100);
        System.out.println("Created pair: " + result);
        
        // Generic varargs method
        Set<String> set = GenericUtils.createSet("X", "Y", "Z", "X");
        System.out.println("Created set: " + set);
        
        System.out.println();
    }
    
    // Demonstrate bounded type parameters
    private static void demonstrateBoundedTypeParameters() {
        System.out.println("--- Bounded Type Parameters ---");
        
        // Upper bounded
        BoundedGeneric<Number> numberContainer = new BoundedGeneric<>();
        numberContainer.add(10);
        numberContainer.add(3.14);
        // numberContainer.add("Hello"); // Compile error - not a Number
        
        System.out.println("Number container: " + numberContainer);
        
        // Multiple bounds
        BoundedMultiple<String> stringContainer = new BoundedMultiple<>();
        stringContainer.add("Hello");
        stringContainer.add("World");
        // stringContainer.add(123); // Compile error - not String
        
        System.out.println("String container: " + stringContainer);
        
        // Using bounded methods
        Number max = numberContainer.getMax();
        System.out.println("Maximum number: " + max);
        
        String longest = stringContainer.getLongest();
        System.out.println("Longest string: " + longest);
        
        System.out.println();
    }
    
    // Demonstrate wildcards
    private static void demonstrateWildcards() {
        System.out.println("--- Wildcards ---");
        
        List<Integer> intList = Arrays.asList(1, 2, 3);
        List<Double> doubleList = Arrays.asList(1.1, 2.2, 3.3);
        List<String> stringList = Arrays.asList("A", "B", "C");
        
        // Unbounded wildcard
        System.out.println("Unbounded wildcard:");
        WildcardUtils.printList(intList);
        WildcardUtils.printList(doubleList);
        WildcardUtils.printList(stringList);
        
        // Upper bounded wildcard
        System.out.println("\nUpper bounded wildcard (Number):");
        double sum = WildcardUtils.sumOfNumbers(intList);
        System.out.println("Sum of integers: " + sum);
        sum = WildcardUtils.sumOfNumbers(doubleList);
        System.out.println("Sum of doubles: " + sum);
        
        // Lower bounded wildcard
        System.out.println("\nLower bounded wildcard (Integer):");
        List<Number> numbers = new ArrayList<>();
        WildcardUtils.addNumbers(numbers, intList);
        WildcardUtils.addNumbers(numbers, doubleList);
        System.out.println("Combined numbers: " + numbers);
        
        // Wildcard capture
        System.out.println("\nWildcard capture:");
        List<?> wildcardList = Arrays.asList("Hello", 42, 3.14);
        WildcardUtils.processWildcardList(wildcardList);
        
        System.out.println();
    }
    
    // Demonstrate type inference
    private static void demonstrateTypeInference() {
        System.out.println("--- Type Inference ---");
        
        // Diamond operator (Java 7+)
        Map<String, List<Integer>> map = new HashMap<>();
        map.put("A", Arrays.asList(1, 2, 3));
        map.put("B", Arrays.asList(4, 5, 6));
        
        System.out.println("Map with diamond operator: " + map);
        
        // Type inference with methods
        var inferredList = Arrays.asList("A", "B", "C"); // Java 10+
        System.out.println("Inferred list: " + inferredList);
        
        var inferredMap = Map.of("X", 1, "Y", 2); // Java 9+
        System.out.println("Inferred map: " + inferredMap);
        
        // Generic method inference
        Pair<String, Integer> pair1 = GenericUtils.createPair("Key", 100);
        Pair<String, Integer> pair2 = GenericUtils.createPair("Key", 200);
        
        // Compiler infers same type
        boolean equal = GenericUtils.areEqual(pair1, pair2);
        System.out.println("Pairs equal: " + equal);
        
        System.out.println();
    }
    
    // Demonstrate generic interfaces
    private static void demonstrateGenericInterfaces() {
        System.out.println("--- Generic Interfaces ---");
        
        // Generic comparable
        GenericComparable<String> comparable1 = new GenericComparable<>("Apple");
        GenericComparable<String> comparable2 = new GenericComparable<>("Banana");
        GenericComparable<String> comparable3 = new GenericComparable<>("Cherry");
        
        List<GenericComparable<String>> comparables = Arrays.asList(comparable1, comparable2, comparable3);
        Collections.sort(comparables);
        
        System.out.println("Sorted comparables:");
        comparables.forEach(comp -> System.out.println("  " + comp));
        
        // Generic processor
        StringProcessor stringProcessor = new StringProcessor();
        IntegerProcessor integerProcessor = new IntegerProcessor();
        
        stringProcessor.process(Arrays.asList("A", "B", "C"));
        integerProcessor.process(Arrays.asList(1, 2, 3));
        
        // Generic functional interface
        Transformer<String, Integer> transformer = s -> s.length();
        int length = transformer.transform("Hello World");
        System.out.println("Transformed length: " + length);
        
        System.out.println();
    }
    
    // Demonstrate type erasure
    private static void demonstrateTypeErasure() {
        System.out.println("--- Type Erasure ---");
        
        // Type erasure at runtime
        GenericClass<String> stringGeneric = new GenericClass<>("String");
        GenericClass<Integer> integerGeneric = new GenericClass<>(100);
        
        // Both appear as GenericClass at runtime
        System.out.println("String generic class: " + stringGeneric.getClass().getSimpleName());
        System.out.println("Integer generic class: " + integerGeneric.getClass().getSimpleName());
        System.out.println("Are same type at runtime: " + 
                         (stringGeneric.getClass() == integerGeneric.getClass()));
        
        // Cannot use instanceof with type parameters
        if (stringGeneric instanceof GenericClass) {
            System.out.println("Is instance of GenericClass: true");
            // Cannot check GenericClass<String> at runtime
        }
        
        // Workaround for type checking
        if (stringGeneric.getValue() instanceof String) {
            System.out.println("Value is String: " + stringGeneric.getValue());
        }
        
        // Bridge methods
        BridgedClass bridged = new BridgedClass();
        System.out.println("Bridge method result: " + bridged.process("Hello"));
        
        System.out.println();
    }
    
    // Demonstrate generic algorithms
    private static void demonstrateGenericAlgorithms() {
        System.out.println("--- Generic Algorithms ---");
        
        List<Integer> numbers = Arrays.asList(5, 2, 8, 1, 9, 3, 7);
        List<String> strings = Arrays.asList("Apple", "Banana", "Cherry", "Date");
        
        // Generic sorting
        GenericAlgorithms.sort(numbers);
        GenericAlgorithms.sort(strings);
        
        System.out.println("Sorted numbers: " + numbers);
        System.out.println("Sorted strings: " + strings);
        
        // Generic filtering
        List<Integer> evenNumbers = GenericAlgorithms.filter(numbers, n -> n % 2 == 0);
        List<String> shortStrings = GenericAlgorithms.filter(strings, s -> s.length() <= 5);
        
        System.out.println("Even numbers: " + evenNumbers);
        System.out.println("Short strings: " + shortStrings);
        
        // Generic mapping
        List<Integer> lengths = GenericAlgorithms.map(strings, String::length);
        List<String> upperStrings = GenericAlgorithms.map(strings, String::toUpperCase);
        
        System.out.println("String lengths: " + lengths);
        System.out.println("Upper case strings: " + upperStrings);
        
        // Generic reduction
        Optional<Integer> sum = GenericAlgorithms.reduce(numbers, 0, Integer::sum);
        Optional<String> concatenated = GenericAlgorithms.reduce(strings, "", String::concat);
        
        System.out.println("Sum of numbers: " + sum.orElse(0));
        System.out.println("Concatenated strings: " + concatenated.orElse(""));
        
        System.out.println();
    }
    
    // Demonstrate generic collections
    private static void demonstrateGenericCollections() {
        System.out.println("--- Generic Collections ---");
        
        // Generic wrapper for collections
        GenericCollection<String> genericCollection = new GenericCollection<>();
        genericCollection.add("Item1");
        genericCollection.add("Item2");
        genericCollection.add("Item3");
        
        System.out.println("Generic collection: " + genericCollection);
        System.out.println("Size: " + genericCollection.size());
        System.out.println("Contains 'Item2': " + genericCollection.contains("Item2"));
        
        // Type-safe collection operations
        List<Number> mixedNumbers = new ArrayList<>();
        mixedNumbers.add(10);
        mixedNumbers.add(3.14);
        mixedNumbers.add(42L);
        
        System.out.println("\nMixed numbers: " + mixedNumbers);
        
        // Generic collection with bounds
        BoundedCollection<Number> boundedCollection = new BoundedCollection<>();
        boundedCollection.add(100);
        boundedCollection.add(3.14);
        boundedCollection.add(42L);
        
        System.out.println("Bounded collection: " + boundedCollection);
        System.out.println("Maximum: " + boundedCollection.getMax());
        
        System.out.println();
    }
}

// Generic Box class
class Box<T> {
    private T content;
    
    public Box(T content) {
        this.content = content;
    }
    
    public T getContent() {
        return content;
    }
    
    public void setContent(T content) {
        this.content = content;
    }
    
    @Override
    public String toString() {
        return "Box[" + content + "]";
    }
}

// Generic Pair class
class Pair<K, V> {
    private final K key;
    private final V value;
    
    public Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }
    
    public K getKey() { return key; }
    public V getValue() { return value; }
    
    @Override
    public String toString() {
        return "Pair[" + key + "=" + value + "]";
    }
}

// Generic Triple class
class Triple<T, U, V> {
    private final T first;
    private final U second;
    private final V third;
    
    public Triple(T first, U second, V third) {
        this.first = first;
        this.second = second;
        this.third = third;
    }
    
    public T getFirst() { return first; }
    public U getSecond() { return second; }
    public V getThird() { return third; }
    
    @Override
    public String toString() {
        return "Triple[" + first + ", " + second + ", " + third + "]";
    }
}

// Generic container with multiple type parameters
class MultiContainer<T, U, V> {
    private final T item1;
    private final U item2;
    private final V item3;
    
    public MultiContainer(T item1, U item2, V item3) {
        this.item1 = item1;
        this.item2 = item2;
        this.item3 = item3;
    }
    
    public T getItem1() { return item1; }
    public U getItem2() { return item2; }
    public V getItem3() { return item3; }
    
    @Override
    public String toString() {
        return "MultiContainer[" + item1 + ", " + item2 + ", " + item3 + "]";
    }
}

// Upper bounded generic class
class BoundedGeneric<T extends Number> {
    private final List<T> items = new ArrayList<>();
    
    public void add(T item) {
        items.add(item);
    }
    
    public T getMax() {
        return items.stream()
            .max(Comparator.comparingDouble(Number::doubleValue))
            .orElse(null);
    }
    
    @Override
    public String toString() {
        return "BoundedGeneric" + items;
    }
}

// Multiple bounds
class BoundedMultiple<T extends String & Comparable<T>> {
    private final List<T> items = new ArrayList<>();
    
    public void add(T item) {
        items.add(item);
    }
    
    public T getLongest() {
        return items.stream()
            .max(Comparator.naturalOrder())
            .orElse(null);
    }
    
    @Override
    public String toString() {
        return "BoundedMultiple" + items;
    }
}

// Generic utility class
class GenericUtils {
    
    // Generic swap method
    public static <T> void swap(T[] array, int i, int j) {
        T temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }
    
    // Generic max method
    public static <T extends Comparable<T>> T max(T[] array) {
        if (array == null || array.length == 0) {
            return null;
        }
        
        T max = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i].compareTo(max) > 0) {
                max = array[i];
            }
        }
        return max;
    }
    
    // Generic count method
    public static <T> int countOccurrences(List<T> list, T item) {
        int count = 0;
        for (T element : list) {
            if (element.equals(item)) {
                count++;
            }
        }
        return count;
    }
    
    // Generic create pair method
    public static <K, V> Pair<K, V> createPair(K key, V value) {
        return new Pair<>(key, value);
    }
    
    // Generic varargs method
    @SafeVarargs
    public static <T> Set<T> createSet(T... items) {
        return new HashSet<>(Arrays.asList(items));
    }
    
    // Generic equality check
    public static <T> boolean areEqual(Pair<T, ?> pair1, Pair<T, ?> pair2) {
        return pair1.getKey().equals(pair2.getKey());
    }
}

// Wildcard utility class
class WildcardUtils {
    
    // Unbounded wildcard
    public static void printList(List<?> list) {
        System.out.println("List: " + list);
    }
    
    // Upper bounded wildcard
    public static double sumOfNumbers(List<? extends Number> list) {
        double sum = 0.0;
        for (Number number : list) {
            sum += number.doubleValue();
        }
        return sum;
    }
    
    // Lower bounded wildcard
    public static void addNumbers(List<? super Integer> destination, List<? extends Integer> source) {
        destination.addAll(source);
    }
    
    // Wildcard capture
    public static void processWildcardList(List<?> list) {
        for (Object item : list) {
            System.out.println("Processing: " + item + " (" + item.getClass().getSimpleName() + ")");
        }
    }
}

// Generic comparable implementation
class GenericComparable<T extends Comparable<T>> implements Comparable<GenericComparable<T>> {
    private final T value;
    
    public GenericComparable(T value) {
        this.value = value;
    }
    
    public T getValue() {
        return value;
    }
    
    @Override
    public int compareTo(GenericComparable<T> other) {
        return this.value.compareTo(other.value);
    }
    
    @Override
    public String toString() {
        return "GenericComparable[" + value + "]";
    }
}

// Generic processor interface
interface Processor<T> {
    void process(List<T> items);
}

// String processor implementation
class StringProcessor implements Processor<String> {
    @Override
    public void process(List<String> items) {
        System.out.println("Processing strings:");
        for (String item : items) {
            System.out.println("  " + item.toUpperCase());
        }
    }
}

// Integer processor implementation
class IntegerProcessor implements Processor<Integer> {
    @Override
    public void process(List<Integer> items) {
        System.out.println("Processing integers:");
        int sum = 0;
        for (Integer item : items) {
            sum += item;
        }
        System.out.println("  Sum: " + sum);
    }
}

// Generic functional interface
@FunctionalInterface
interface Transformer<T, R> {
    R transform(T input);
}

// Generic class demonstrating type erasure
class GenericClass<T> {
    private final T value;
    
    public GenericClass(T value) {
        this.value = value;
    }
    
    public T getValue() {
        return value;
    }
    
    // This method creates a bridge method at compile time
    public void process(T item) {
        System.out.println("Processing: " + item);
    }
}

// Class demonstrating bridge method
class BridgedClass {
    // Generic method
    public <T> T process(T item) {
        System.out.println("Generic process: " + item);
        return item;
    }
    
    // Overloaded method for String (creates bridge method)
    public String process(String item) {
        System.out.println("String process: " + item.toUpperCase());
        return item.toUpperCase();
    }
}

// Generic collection wrapper
class GenericCollection<T> {
    private final List<T> items = new ArrayList<>();
    
    public void add(T item) {
        items.add(item);
    }
    
    public boolean contains(T item) {
        return items.contains(item);
    }
    
    public int size() {
        return items.size();
    }
    
    @Override
    public String toString() {
        return "GenericCollection" + items;
    }
}

// Bounded collection
class BoundedCollection<T extends Number> {
    private final List<T> items = new ArrayList<>();
    
    public void add(T item) {
        items.add(item);
    }
    
    public T getMax() {
        return items.stream()
            .max(Comparator.comparingDouble(Number::doubleValue))
            .orElse(null);
    }
    
    @Override
    public String toString() {
        return "BoundedCollection" + items;
    }
}

// Generic algorithms class
class GenericAlgorithms {
    
    public static <T extends Comparable<T>> void sort(List<T> list) {
        Collections.sort(list);
    }
    
    public static <T> List<T> filter(List<T> list, Predicate<T> predicate) {
        return list.stream()
            .filter(predicate)
            .collect(Collectors.toList());
    }
    
    public static <T, R> List<R> map(List<T> list, Function<T, R> mapper) {
        return list.stream()
            .map(mapper)
            .collect(Collectors.toList());
    }
    
    public static <T> Optional<T> reduce(List<T> list, T identity, BinaryOperator<T> accumulator) {
        return list.stream()
            .reduce(identity, accumulator);
    }
}
