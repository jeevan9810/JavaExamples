/**
 * AdvancedGenerics - Advanced Java Generics concepts and patterns
 * 
 * This program demonstrates:
 * - Recursive type bounds
 * - Generic method signatures with complex bounds
 * - Type tokens and reified generics
 * - Generic singleton patterns
 * - Generic factories and builders
 * - Covariance and contravariance
 * - Generic exceptions
 * - Generic enum patterns
 * - Mixin patterns with generics
 */

import java.lang.reflect.*;
import java.util.*;
import java.util.function.*;

public class AdvancedGenerics {
    
    public static void main(String[] args) {
        System.out.println("=== Advanced Java Generics ===\n");
        
        // Demonstrate recursive type bounds
        demonstrateRecursiveBounds();
        
        // Demonstrate complex generic methods
        demonstrateComplexGenericMethods();
        
        // Demonstrate type tokens
        demonstrateTypeTokens();
        
        // Demonstrate generic singletons
        demonstrateGenericSingletons();
        
        // Demonstrate generic factories
        demonstrateGenericFactories();
        
        // Demonstrate covariance and contravariance
        demonstrateVariance();
        
        // Demonstrate generic exceptions
        demonstrateGenericExceptions();
        
        // Demonstrate generic enums
        demonstrateGenericEnums();
        
        // Demonstrate mixin patterns
        demonstrateMixinPatterns();
        
        // Demonstrate reflection with generics
        demonstrateReflectionWithGenerics();
        
        System.out.println("Advanced generics demonstration completed!");
    }
    
    // Demonstrate recursive type bounds
    private static void demonstrateRecursiveBounds() {
        System.out.println("--- Recursive Type Bounds ---");
        
        // Recursive bound: T extends Comparable<T>
        RecursiveComparable<String> str1 = new RecursiveComparable<>("Apple");
        RecursiveComparable<String> str2 = new RecursiveComparable<>("Banana");
        RecursiveComparable<String> str3 = new RecursiveComparable<>("Cherry");
        
        List<RecursiveComparable<String>> strings = Arrays.asList(str1, str2, str3);
        Collections.sort(strings);
        
        System.out.println("Sorted recursive comparables:");
        strings.forEach(comp -> System.out.println("  " + comp));
        
        // Self-referential generic type
        SelfReferential<Node> node1 = new SelfReferential<>("Root");
        SelfReferential<Node> node2 = new SelfReferential<>("Child");
        SelfReferential<Node> node3 = new SelfReferential<>("Leaf");
        
        node1.addChild(node2);
        node2.addChild(node3);
        
        System.out.println("\nSelf-referential structure:");
        System.out.println(node1.getTreeString());
        
        // Complex recursive bound
        RecursiveContainer<List<String>, String> container = 
            new RecursiveContainer<>(Arrays.asList("A", "B", "C"));
        
        System.out.println("\nRecursive container: " + container);
        System.out.println("Processed: " + container.process(item -> String.join("-", item)));
        
        System.out.println();
    }
    
    // Demonstrate complex generic methods
    private static void demonstrateComplexGenericMethods() {
        System.out.println("--- Complex Generic Methods ---");
        
        // Method with multiple bounds
        List<Number> numbers = Arrays.asList(1, 2.5, 3, 4.7);
        Number max = ComplexGenericMethods.max(numbers);
        System.out.println("Max of numbers: " + max);
        
        // Generic method with wildcard capture
        List<String> strings = Arrays.asList("A", "B", "C");
        List<Integer> integers = Arrays.asList(1, 2, 3);
        
        boolean equal = ComplexGenericMethods.areEqual(strings, integers);
        System.out.println("Lists equal in structure: " + equal);
        
        // Generic method with type inference
        Pair<String, Integer> pair = ComplexGenericMethods.createPair("Key", 42);
        System.out.println("Created pair: " + pair);
        
        // Generic varargs with complex bounds
        Set<Comparable<?>> set = ComplexGenericMethods.createComparableSet(
            "Hello", 42, 3.14);
        
        System.out.println("Comparable set: " + set);
        
        // Generic method returning generic type
        List<String> copied = ComplexGenericMethods.copyList(strings);
        System.out.println("Copied list: " + copied);
        
        System.out.println();
    }
    
    // Demonstrate type tokens
    private static void demonstrateTypeTokens() {
        System.out.println("--- Type Tokens ---");
        
        // Using type tokens to overcome type erasure
        TypeToken<List<String>> listToken = new TypeToken<List<String>>() {};
        TypeToken<Map<String, Integer>> mapToken = new TypeToken<Map<String, Integer>>() {};
        
        // Create instances using type tokens
        List<String> stringList = TypeSafeFactory.createList(listToken);
        Map<String, Integer> stringIntMap = TypeSafeFactory.createMap(mapToken);
        
        stringList.add("Hello");
        stringList.add("World");
        stringIntMap.put("One", 1);
        stringIntMap.put("Two", 2);
        
        System.out.println("Created list: " + stringList);
        System.out.println("Created map: " + stringIntMap);
        
        // Generic type checking
        boolean isStringList = TypeToken.checkType(stringList, listToken);
        boolean isStringMap = TypeToken.checkType(stringIntMap, mapToken);
        
        System.out.println("Is string list: " + isStringList);
        System.out.println("Is string map: " + isStringMap);
        
        System.out.println();
    }
    
    // Demonstrate generic singletons
    private static void demonstrateGenericSingletons() {
        System.out.println("--- Generic Singletons ---");
        
        // Generic singleton with type safety
        GenericSingleton<String> stringSingleton = GenericSingleton.getInstance();
        GenericSingleton<Integer> intSingleton = GenericSingleton.getInstance();
        
        stringSingleton.setValue("Singleton Value");
        intSingleton.setValue(42);
        
        System.out.println("String singleton: " + stringSingleton.getValue());
        System.out.println("Integer singleton: " + intSingleton.getValue());
        
        // Verify they're the same instance
        GenericSingleton<String> anotherStringSingleton = GenericSingleton.getInstance();
        System.out.println("Same string singleton instance: " + 
                         (stringSingleton == anotherStringSingleton));
        
        // Typed singleton pattern
        TypedSingleton<String> typedStringSingleton = TypedSingleton.getInstance();
        TypedSingleton<Integer> typedIntSingleton = TypedSingleton.getInstance();
        
        typedStringSingleton.setValue("Typed Singleton");
        typedIntSingleton.setValue(100);
        
        System.out.println("Typed string singleton: " + typedStringSingleton.getValue());
        System.out.println("Typed int singleton: " + typedIntSingleton.getValue());
        
        System.out.println();
    }
    
    // Demonstrate generic factories
    private static void demonstrateGenericFactories() {
        System.out.println("--- Generic Factories ---");
        
        // Generic factory interface
        GenericFactory<String> stringFactory = new StringFactory();
        GenericFactory<Integer> intFactory = new IntegerFactory();
        
        String str1 = stringFactory.create("Created");
        String str2 = stringFactory.create("Factory");
        
        Integer int1 = intFactory.create(10);
        Integer int2 = intFactory.create(20);
        
        System.out.println("String factory products: " + str1 + ", " + str2);
        System.out.println("Integer factory products: " + int1 + ", " + int2);
        
        // Builder pattern with generics
        GenericBuilder<String> builder = new GenericBuilder<>();
        String result = builder
            .withValue("Hello")
            .withProcessor(String::toUpperCase)
            .withValidator(s -> s != null && s.length() > 0)
            .build();
        
        System.out.println("Builder result: " + result);
        
        // Abstract factory with generics
        AbstractFactory<String> stringAbstractFactory = FactoryProvider.getFactory(String.class);
        Product<String> stringProduct = stringAbstractFactory.create("Abstract Product");
        
        System.out.println("Abstract factory product: " + stringProduct);
        
        System.out.println();
    }
    
    // Demonstrate covariance and contravariance
    private static void demonstrateVariance() {
        System.out.println("--- Covariance and Contravariance ---");
        
        // Covariance - Producer extends
        Producer<Number> numberProducer = new NumberProducer();
        Producer<Integer> intProducer = new IntegerProducer();
        
        // You can assign IntegerProducer to Producer<Number>
        Producer<Number> producer = intProducer;
        
        Number number = producer.produce();
        System.out.println("Produced number: " + number);
        
        // Contravariance - Consumer super
        Consumer<Integer> intConsumer = new IntegerConsumer();
        Consumer<Number> numberConsumer = intConsumer;
        
        // You can assign Consumer<Number> to Consumer<Integer>
        Consumer<Integer> consumer = numberConsumer;
        
        consumer.consume(42);
        System.out.println("Consumed integer via number consumer");
        
        // PECS (Producer Extends, Consumer Super)
        List<Integer> intList = Arrays.asList(1, 2, 3);
        List<Number> numList = new ArrayList<>();
        
        // Producer extends (reading from collection)
        copyElements(intList, numList);
        System.out.println("Copied using extends: " + numList);
        
        // Consumer super (writing to collection)
        List<Object> objList = new ArrayList<>();
        copyElements(numList, objList);
        System.out.println("Copied using super: " + objList);
        
        System.out.println();
    }
    
    // Demonstrate generic exceptions
    private static void demonstrateGenericExceptions() {
        System.out.println("--- Generic Exceptions ---");
        
        try {
            throw new GenericException<>("Generic error occurred");
        } catch (GenericException<String> e) {
            System.out.println("Caught generic exception: " + e.getMessage());
            System.out.println("Error code: " + e.getErrorCode());
        }
        
        try {
            throw new GenericException<>("Another error", 500);
        } catch (GenericException<String> e) {
            System.out.println("Caught generic exception with code: " + e.getMessage());
        }
        
        // Generic exception handling
        GenericExceptionHandler<String> handler = new GenericExceptionHandler<>();
        handler.handle(new GenericException<>("Handled error"));
        
        System.out.println();
    }
    
    // Demonstrate generic enums
    private static void demonstrateGenericEnums() {
        System.out.println("--- Generic Enums ---");
        
        // Generic enum with behavior
        GenericOperation<String> stringOp = GenericOperation.CONCATENATE;
        GenericOperation<Integer> intOp = GenericOperation.SUM;
        
        String result1 = stringOp.apply("Hello", "World");
        Integer result2 = intOp.apply(10, 20);
        
        System.out.println("String operation result: " + result1);
        System.out.println("Integer operation result: " + result2);
        
        // Generic enum with type parameter
        TypedEnum<String> stringEnum = TypedEnum.VALUE1;
        TypedEnum<Integer> intEnum = TypedEnum.VALUE2;
        
        System.out.println("String enum value: " + stringEnum.getValue());
        System.out.println("Integer enum value: " + intEnum.getValue());
        
        System.out.println();
    }
    
    // Demonstrate mixin patterns
    private static void demonstrateMixinPatterns() {
        System.out.println("--- Mixin Patterns ---");
        
        // Generic mixin interface
        Timestamped<String> timestampedString = new TimestampedMixin<>("Hello");
        Validated<String> validatedString = new ValidatedMixin<>("Test");
        
        timestampedString.setTimestamp(System.currentTimeMillis());
        validatedString.setValid(true);
        
        System.out.println("Timestamped string: " + timestampedString);
        System.out.println("Validated string: " + validatedString);
        
        // Multiple mixins
        EnhancedString enhanced = new EnhancedString("Enhanced");
        enhanced.setTimestamp(System.currentTimeMillis());
        enhanced.setValid(true);
        enhanced.setVersion("1.0");
        
        System.out.println("Enhanced string: " + enhanced);
        
        System.out.println();
    }
    
    // Demonstrate reflection with generics
    private static void demonstrateReflectionWithGenerics() {
        System.out.println("--- Reflection with Generics ---");
        
        // Getting generic type information
        Type genericType = GenericReflection.getGenericType(GenericContainer.class);
        System.out.println("Generic type: " + genericType.getTypeName());
        
        // Creating instances with reflection
        GenericContainer<String> container = GenericReflection.createInstance(
            GenericContainer.class, String.class);
        
        container.setValue("Reflection created");
        System.out.println("Created container: " + container);
        
        // Generic method invocation
        Object result = GenericReflection.invokeGenericMethod(
            new GenericContainer<>(), "setValue", "Invoked value");
        
        System.out.println("Method invocation result: " + result);
        
        // Type token reflection
        TypeToken<List<String>> token = new TypeToken<List<String>>() {};
        Type type = token.getType();
        System.out.println("Token type: " + type.getTypeName());
        
        System.out.println();
    }
    
    // Helper methods for variance demonstration
    private static <T> void copyElements(List<? extends T> source, List<? super T> destination) {
        for (T element : source) {
            destination.add(element);
        }
    }
}

// Recursive comparable
class RecursiveComparable<T extends Comparable<T>> implements Comparable<RecursiveComparable<T>> {
    private final T value;
    
    public RecursiveComparable(T value) {
        this.value = value;
    }
    
    public T getValue() {
        return value;
    }
    
    @Override
    public int compareTo(RecursiveComparable<T> other) {
        return this.value.compareTo(other.value);
    }
    
    @Override
    public String toString() {
        return "Recursive[" + value + "]";
    }
}

// Self-referential type
class SelfReferential<T extends SelfReferential<T>> {
    private final T value;
    private final List<SelfReferential<T>> children = new ArrayList<>();
    
    public SelfReferential(T value) {
        this.value = value;
    }
    
    public T getValue() {
        return value;
    }
    
    public void addChild(SelfReferential<T> child) {
        children.add(child);
    }
    
    public String getTreeString() {
        return toString(0);
    }
    
    private String toString(int indent) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < indent; i++) {
            sb.append("  ");
        }
        sb.append(value.toString()).append("\n");
        for (SelfReferential<T> child : children) {
            sb.append(child.toString(indent + 1));
        }
        return sb.toString();
    }
    
    @Override
    public String toString() {
        return getTreeString();
    }
}

// Recursive container
class RecursiveContainer<T extends Iterable<E>, E> {
    private final T container;
    
    public RecursiveContainer(T container) {
        this.container = container;
    }
    
    public String process(Function<E, String> processor) {
        List<String> results = new ArrayList<>();
        for (E element : container) {
            results.add(processor.apply(element));
        }
        return String.join(", ", results);
    }
    
    @Override
    public String toString() {
        return "RecursiveContainer[" + container + "]";
    }
}

// Complex generic methods
class ComplexGenericMethods {
    
    public static <T extends Comparable<T>> T max(List<T> list) {
        return Collections.max(list);
    }
    
    public static <T, U> boolean areEqual(List<T> list1, List<U> list2) {
        if (list1.size() != list2.size()) {
            return false;
        }
        for (int i = 0; i < list1.size(); i++) {
            if (!list1.get(i).equals(list2.get(i))) {
                return false;
            }
        }
        return true;
    }
    
    public static <K, V> Pair<K, V> createPair(K key, V value) {
        return new Pair<>(key, value);
    }
    
    @SafeVarargs
    public static <T extends Comparable<?>> Set<T> createComparableSet(T... items) {
        return new HashSet<>(Arrays.asList(items));
    }
    
    public static <T> List<T> copyList(List<T> list) {
        return new ArrayList<>(list);
    }
}

// Type token class
abstract class TypeToken<T> {
    private final Type type;
    
    @SuppressWarnings("unchecked")
    protected TypeToken() {
        Type superClass = getClass().getGenericSuperclass();
        this.type = ((ParameterizedType) superClass).getActualTypeArguments()[0];
    }
    
    public Type getType() {
        return type;
    }
    
    public static <T> boolean checkType(Object obj, TypeToken<T> token) {
        return token.getType().isInstance(obj);
    }
}

// Type-safe factory
class TypeSafeFactory {
    
    @SuppressWarnings("unchecked")
    public static <T> T createInstance(Class<T> clazz) {
        try {
            return clazz.newInstance();
        } catch (InstantiationException | IllegalAccessException e) {
            throw new RuntimeException("Cannot create instance", e);
        }
    }
    
    @SuppressWarnings("unchecked")
    public static <T> List<T> createList(TypeToken<List<T>> token) {
        return new ArrayList<>();
    }
    
    @SuppressWarnings("unchecked")
    public static <K, V> Map<K, V> createMap(TypeToken<Map<K, V>> token) {
        return new HashMap<>();
    }
}

// Generic singleton
class GenericSingleton<T> {
    private static final Map<Class<?>, GenericSingleton<?>> instances = new HashMap<>();
    
    @SuppressWarnings("unchecked")
    public static <T> GenericSingleton<T> getInstance() {
        Class<?> key = GenericSingleton.class;
        GenericSingleton<T> instance = (GenericSingleton<T>) instances.get(key);
        if (instance == null) {
            instance = new GenericSingleton<>();
            instances.put(key, instance);
        }
        return instance;
    }
    
    private T value;
    
    private GenericSingleton() {}
    
    public T getValue() {
        return value;
    }
    
    public void setValue(T value) {
        this.value = value;
    }
}

// Typed singleton
class TypedSingleton<T> {
    private static final Map<Class<?>, TypedSingleton<?>> instances = new HashMap<>();
    
    @SuppressWarnings("unchecked")
    public static <T> TypedSingleton<T> getInstance() {
        Class<?> key = TypedSingleton.class;
        TypedSingleton<T> instance = (TypedSingleton<T>) instances.get(key);
        if (instance == null) {
            instance = new TypedSingleton<>();
            instances.put(key, instance);
        }
        return instance;
    }
    
    private T value;
    
    private TypedSingleton() {}
    
    public T getValue() {
        return value;
    }
    
    public void setValue(T value) {
        this.value = value;
    }
}

// Generic factory interface
interface GenericFactory<T> {
    T create(T input);
}

// String factory implementation
class StringFactory implements GenericFactory<String> {
    @Override
    public String create(String input) {
        return input + " Created";
    }
}

// Integer factory implementation
class IntegerFactory implements GenericFactory<Integer> {
    @Override
    public Integer create(Integer input) {
        return input * 2;
    }
}

// Generic builder
class GenericBuilder<T> {
    private T value;
    private Function<T, T> processor;
    private Predicate<T> validator;
    
    public GenericBuilder<T> withValue(T value) {
        this.value = value;
        return this;
    }
    
    public GenericBuilder<T> withProcessor(Function<T, T> processor) {
        this.processor = processor;
        return this;
    }
    
    public GenericBuilder<T> withValidator(Predicate<T> validator) {
        this.validator = validator;
        return this;
    }
    
    public T build() {
        if (value == null || (validator != null && !validator.test(value))) {
            throw new IllegalArgumentException("Invalid value");
        }
        return processor != null ? processor.apply(value) : value;
    }
}

// Abstract factory
interface AbstractFactory<T> {
    Product<T> create(T type);
}

// Product interface
interface Product<T> {
    T getType();
    String getDescription();
}

// Factory provider
class FactoryProvider {
    @SuppressWarnings("unchecked")
    public static <T> AbstractFactory<T> getFactory(Class<T> type) {
        if (type == String.class) {
            return (AbstractFactory<T>) new StringProductFactory();
        }
        throw new IllegalArgumentException("Unsupported type: " + type);
    }
}

// String product factory
class StringProductFactory implements AbstractFactory<String> {
    @Override
    public Product<String> create(String type) {
        return new StringProduct(type);
    }
}

// String product
class StringProduct implements Product<String> {
    private final String type;
    
    public StringProduct(String type) {
        this.type = type;
    }
    
    @Override
    public String getType() {
        return type;
    }
    
    @Override
    public String getDescription() {
        return "String product: " + type;
    }
}

// Producer interface
interface Producer<T> {
    T produce();
}

// Number producer
class NumberProducer implements Producer<Number> {
    @Override
    public Number produce() {
        return 42;
    }
}

// Integer producer
class IntegerProducer implements Producer<Integer> {
    @Override
    public Integer produce() {
        return 100;
    }
}

// Consumer interface
interface Consumer<T> {
    void consume(T item);
}

// Integer consumer
class IntegerConsumer implements Consumer<Integer> {
    @Override
    public void consume(Integer item) {
        System.out.println("Consumed: " + item);
    }
}

// Generic exception
class GenericException<T> extends Exception {
    private final T errorCode;
    
    public GenericException(T message) {
        super(message.toString());
        this.errorCode = message;
    }
    
    public GenericException(T message, int code) {
        super(message.toString() + " (Code: " + code + ")");
        this.errorCode = message;
    }
    
    public T getErrorCode() {
        return errorCode;
    }
}

// Generic exception handler
class GenericExceptionHandler<T> {
    public void handle(GenericException<T> exception) {
        System.out.println("Handling exception: " + exception.getMessage());
    }
}

// Generic operation enum
enum GenericOperation<T> {
    CONCATENATE((a, b) -> a + b),
    SUM((a, b) -> a + b),
    MULTIPLY((a, b) -> a * b);
    
    private final BinaryOperator<T> operation;
    
    GenericOperation(BinaryOperator<T> operation) {
        this.operation = operation;
    }
    
    @SuppressWarnings("unchecked")
    public T apply(T a, T b) {
        if (a instanceof String && b instanceof String) {
            return (T) operation.apply((BinaryOperator<String>) operation);
        }
        if (a instanceof Integer && b instanceof Integer) {
            return (T) operation.apply((BinaryOperator<Integer>) operation);
        }
        throw new IllegalArgumentException("Unsupported type");
    }
}

// Typed enum
enum TypedEnum<T> {
    VALUE1("Value 1"),
    VALUE2("Value 2");
    
    private final T value;
    
    @SuppressWarnings("unchecked")
    TypedEnum(String value) {
        this.value = (T) value;
    }
    
    public T getValue() {
        return value;
    }
}

// Mixin interfaces
interface Timestamped<T> {
    void setTimestamp(long timestamp);
    long getTimestamp();
}

interface Validated<T> {
    void setValid(boolean valid);
    boolean isValid();
}

// Timestamp mixin
class TimestampedMixin<T> implements Timestamped<T> {
    private long timestamp;
    private final T value;
    
    public TimestampedMixin(T value) {
        this.value = value;
    }
    
    @Override
    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }
    
    @Override
    public long getTimestamp() {
        return timestamp;
    }
    
    public T getValue() {
        return value;
    }
    
    @Override
    public String toString() {
        return value + " (timestamped: " + new Date(timestamp) + ")";
    }
}

// Validated mixin
class ValidatedMixin<T> implements Validated<T> {
    private boolean valid;
    private final T value;
    
    public ValidatedMixin(T value) {
        this.value = value;
    }
    
    @Override
    public void setValid(boolean valid) {
        this.valid = valid;
    }
    
    @Override
    public boolean isValid() {
        return valid;
    }
    
    public T getValue() {
        return value;
    }
    
    @Override
    public String toString() {
        return value + " (valid: " + valid + ")";
    }
}

// Enhanced class with multiple mixins
class EnhancedString extends TimestampedMixin<String> implements Validated<String> {
    private String version;
    
    public EnhancedString(String value) {
        super(value);
    }
    
    public void setVersion(String version) {
        this.version = version;
    }
    
    public String getVersion() {
        return version;
    }
    
    @Override
    public String toString() {
        return getValue() + " (valid: " + isValid() + 
                         ", version: " + version + 
                         ", timestamped: " + new Date(getTimestamp()) + ")";
    }
}

// Generic container for reflection
class GenericContainer<T> {
    private T value;
    
    public void setValue(T value) {
        this.value = value;
    }
    
    public T getValue() {
        return value;
    }
    
    @Override
    public String toString() {
        return "Container[" + value + "]";
    }
}

// Generic reflection utilities
class GenericReflection {
    
    @SuppressWarnings("unchecked")
    public static <T> T createInstance(Class<T> clazz, Class<?> parameterType) {
        try {
            Constructor<T> constructor = clazz.getConstructor(parameterType);
            return constructor.newInstance((Object) null);
        } catch (Exception e) {
            throw new RuntimeException("Cannot create instance", e);
        }
    }
    
    public static Object invokeGenericMethod(Object target, String methodName, Object... args) {
        try {
            Method method = target.getClass().getMethod(methodName, 
                Arrays.stream(args).map(Object::getClass).toArray(Class[]::new));
            return method.invoke(target, args);
        } catch (Exception e) {
            throw new RuntimeException("Cannot invoke method", e);
        }
    }
    
    public static Type getGenericType(Class<?> clazz) {
        Type genericSuperclass = clazz.getGenericSuperclass();
        if (genericSuperclass instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) genericSuperclass;
            return parameterizedType.getActualTypeArguments()[0];
        }
        return null;
    }
}

// Type interface for better type information
interface Type {
    String getTypeName();
}
