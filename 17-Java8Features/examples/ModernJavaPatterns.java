/**
 * ModernJavaPatterns - Modern Java design patterns and practices
 * 
 * This program demonstrates:
 * - Builder pattern with lambda
 * - Factory pattern with method references
 * - Strategy pattern with functional interfaces
 * - Observer pattern with lambda
 * - Command pattern with lambda
 * - Decorator pattern with lambda
 * - Template method pattern with lambda
 * - Chain of responsibility with lambda
 * - Visitor pattern with lambda
 */

import java.util.*;
import java.util.function.*;
import java.util.concurrent.*;

public class ModernJavaPatterns {
    
    public static void main(String[] args) {
        System.out.println("=== Modern Java Patterns ===\n");
        
        // Demonstrate builder pattern with lambda
        demonstrateBuilderPattern();
        
        // Demonstrate factory pattern with method references
        demonstrateFactoryPattern();
        
        // Demonstrate strategy pattern with functional interfaces
        demonstrateStrategyPattern();
        
        // Demonstrate observer pattern with lambda
        demonstrateObserverPattern();
        
        // Demonstrate command pattern with lambda
        demonstrateCommandPattern();
        
        // Demonstrate decorator pattern with lambda
        demonstrateDecoratorPattern();
        
        // Demonstrate template method pattern with lambda
        demonstrateTemplateMethodPattern();
        
        // Demonstrate chain of responsibility with lambda
        demonstrateChainOfResponsibility();
        
        // Demonstrate visitor pattern with lambda
        demonstrateVisitorPattern();
        
        System.out.println("Modern Java patterns demonstration completed!");
    }
    
    // Demonstrate builder pattern with lambda
    private static void demonstrateBuilderPattern() {
        System.out.println("--- Builder Pattern with Lambda ---");
        
        // Traditional builder
        User user1 = new User.UserBuilder("John")
            .age(30)
            .email("john@example.com")
            .build();
        System.out.println("Traditional builder: " + user1);
        
        // Functional builder with lambda
        User user2 = User.functionalBuilder()
            .with(User::setName, "Jane")
            .with(User::setAge, 25)
            .with(User::setEmail, "jane@example.com")
            .build();
        System.out.println("Functional builder: " + user2);
        
        // Stream-based builder
        User user3 = User.streamBuilder()
            .add(User::setName, "Bob")
            .add(User::setAge, 35)
            .add(User::setEmail, "bob@example.com")
            .build();
        System.out.println("Stream builder: " + user3);
        
        System.out.println();
    }
    
    // Demonstrate factory pattern with method references
    private static void demonstrateFactoryPattern() {
        System.out.println("--- Factory Pattern with Method References ---");
        
        // Traditional factory
        Vehicle car1 = VehicleFactory.createVehicle("car");
        Vehicle bike1 = VehicleFactory.createVehicle("bike");
        System.out.println("Traditional factory: " + car1.getClass().getSimpleName());
        System.out.println("Traditional factory: " + bike1.getClass().getSimpleName());
        
        // Functional factory with method references
        Vehicle car2 = FunctionalVehicleFactory.create(Car::new);
        Vehicle bike2 = FunctionalVehicleFactory.create(Bike::new);
        System.out.println("Functional factory: " + car2.getClass().getSimpleName());
        System.out.println("Functional factory: " + bike2.getClass().getSimpleName());
        
        // Factory with supplier map
        Vehicle car3 = SupplierFactory.create("car");
        Vehicle bike3 = SupplierFactory.create("bike");
        System.out.println("Supplier factory: " + car3.getClass().getSimpleName());
        System.out.println("Supplier factory: " + bike3.getClass().getSimpleName());
        
        System.out.println();
    }
    
    // Demonstrate strategy pattern with functional interfaces
    private static void demonstrateStrategyPattern() {
        System.out.println("--- Strategy Pattern with Functional Interfaces ---");
        
        // Traditional strategy
        SortContext context = new SortContext(new BubbleSortStrategy());
        List<Integer> numbers1 = Arrays.asList(5, 2, 8, 1, 9);
        context.sort(numbers1);
        System.out.println("Bubble sort: " + numbers1);
        
        // Functional strategy with lambda
        SortContext lambdaContext = new SortContext((a, b) -> a.compareTo(b));
        List<Integer> numbers2 = Arrays.asList(5, 2, 8, 1, 9);
        lambdaContext.sort(numbers2);
        System.out.println("Lambda sort: " + numbers2);
        
        // Strategy with method reference
        SortContext methodRefContext = new SortContext(Integer::compareTo);
        List<Integer> numbers3 = Arrays.asList(5, 2, 8, 1, 9);
        methodRefContext.sort(numbers3);
        System.out.println("Method reference sort: " + numbers3);
        
        // Composite strategy
        SortStrategy composite = SortStrategy.compose(
            (a, b) -> a.compareTo(b),
            (a, b) -> Integer.compare(a.hashCode(), b.hashCode())
        );
        SortContext compositeContext = new SortContext(composite);
        List<Integer> numbers4 = Arrays.asList(5, 2, 8, 1, 9);
        compositeContext.sort(numbers4);
        System.out.println("Composite sort: " + numbers4);
        
        System.out.println();
    }
    
    // Demonstrate observer pattern with lambda
    private static void demonstrateObserverPattern() {
        System.out.println("--- Observer Pattern with Lambda ---");
        
        // Functional event system
        EventSystem<String> eventSystem = new EventSystem<>();
        
        // Register observers with lambda
        eventSystem.subscribe("user.created", user -> 
            System.out.println("User created: " + user));
        
        eventSystem.subscribe("user.updated", user -> 
            System.out.println("User updated: " + user));
        
        // Register multiple observers
        eventSystem.subscribe("user.*", Arrays.asList(
            user -> System.out.println("User event: " + user),
            user -> System.out.println("Logging: " + user)
        ));
        
        // Publish events
        eventSystem.publish("user.created", "Alice");
        eventSystem.publish("user.updated", "Bob");
        eventSystem.publish("user.deleted", "Charlie");
        
        // Filtered observer
        eventSystem.subscribeFiltered("user.*", 
            event -> event.contains("created"),
            user -> System.out.println("Created user: " + user));
        
        eventSystem.publish("user.created", "David");
        eventSystem.publish("user.updated", "Eve");
        
        System.out.println();
    }
    
    // Demonstrate command pattern with lambda
    private static void demonstrateCommandPattern() {
        System.out.println("--- Command Pattern with Lambda ---");
        
        // Functional command system
        CommandSystem commandSystem = new CommandSystem();
        
        // Register commands with lambda
        commandSystem.register("print", message -> 
            System.out.println("Print: " + message));
        
        commandSystem.register("uppercase", message -> 
            System.out.println("Uppercase: " + message.toUpperCase()));
        
        commandSystem.register("reverse", message -> 
            System.out.println("Reversed: " + new StringBuilder(message).reverse()));
        
        // Execute commands
        commandSystem.execute("print", "Hello World");
        commandSystem.execute("uppercase", "Hello World");
        commandSystem.execute("reverse", "Hello World");
        
        // Command chaining
        CommandChain chain = new CommandChain();
        chain.add(message -> System.out.println("Step 1: " + message))
             .add(message -> System.out.println("Step 2: " + message.toUpperCase()))
             .add(message -> System.out.println("Step 3: Length: " + message.length()));
        
        chain.execute("Hello Chain");
        
        // Undoable command
        UndoableCommand undoCommand = new UndoableCommand(message -> {
            System.out.println("Executing: " + message);
            return "Executed: " + message;
        });
        
        String result1 = undoCommand.execute("Test Message");
        System.out.println("Result: " + result1);
        
        undoCommand.undo();
        String result2 = undoCommand.execute("Another Message");
        System.out.println("Result after undo: " + result2);
        
        System.out.println();
    }
    
    // Demonstrate decorator pattern with lambda
    private static void demonstrateDecoratorPattern() {
        System.out.println("--- Decorator Pattern with Lambda ---");
        
        // Functional decoration
        Function<String, String> addPrefix = s -> "[PREFIX] " + s;
        Function<String, String> addSuffix = s -> s + " [SUFFIX]";
        Function<String, String> addTimestamp = s -> s + " [" + new Date() + "]";
        
        // Compose decorators
        Function<String, String> decorated = addPrefix.andThen(addSuffix).andThen(addTimestamp);
        
        String original = "Hello World";
        String result = decorated.apply(original);
        System.out.println("Original: " + original);
        System.out.println("Decorated: " + result);
        
        // Dynamic decoration
        Decorator<String> stringDecorator = new Decorator<>();
        stringDecorator.add("prefix", addPrefix);
        stringDecorator.add("suffix", addSuffix);
        stringDecorator.add("timestamp", addTimestamp);
        
        String decoratedResult = stringDecorator.decorate("Dynamic Decoration");
        System.out.println("Dynamically decorated: " + decoratedResult);
        
        // Conditional decoration
        Function<String, String> conditionalDecorator = s -> {
            if (s.length() > 10) {
                return addPrefix.apply(s);
            }
            return s;
        };
        
        String conditionalResult = conditionalDecorator.apply("Short");
        String conditionalResult2 = conditionalDecorator.apply("This is a long message");
        System.out.println("Conditional short: " + conditionalResult);
        System.out.println("Conditional long: " + conditionalResult2);
        
        System.out.println();
    }
    
    // Demonstrate template method pattern with lambda
    private static void demonstrateTemplateMethodPattern() {
        System.out.println("--- Template Method Pattern with Lambda ---");
        
        // Functional template method
        DataProcessor<String> processor = new DataProcessor<>(
            data -> data.toUpperCase(),
            data -> data.split("\\s+"),
            data -> String.join(" ", data)
        );
        
        String result1 = processor.process("hello world java 8");
        System.out.println("Template result 1: " + result1);
        
        // Configurable template
        ConfigurableProcessor<String> configurable = new ConfigurableProcessor<>();
        configurable.setTransformer(String::toLowerCase);
        configurable.setValidator(s -> s.length() > 5);
        configurable.setFormatter(data -> "Processed: " + data);
        
        String result2 = configurable.process("HELLO WORLD");
        System.out.println("Configurable result: " + result2);
        
        // Pipeline template
        Pipeline<String> pipeline = new Pipeline<>();
        pipeline.addStage(String::trim)
               .addStage(String::toLowerCase)
               .addStage(s -> s.replaceAll("\\s+", "_"))
               .addStage(s -> "[" + s + "]");
        
        String pipelineResult = pipeline.execute("  Hello World Java 8  ");
        System.out.println("Pipeline result: " + pipelineResult);
        
        System.out.println();
    }
    
    // Demonstrate chain of responsibility with lambda
    private static void demonstrateChainOfResponsibility() {
        System.out.println("--- Chain of Responsibility with Lambda ---");
        
        // Functional chain
        Predicate<String> isNotEmpty = s -> !s.trim().isEmpty();
        Predicate<String> hasValidLength = s -> s.length() >= 3 && s.length() <= 50;
        Predicate<String> containsNoNumbers = s -> !s.matches(".*\\d.*");
        
        // Build chain
        Predicate<String> validationChain = isNotEmpty
            .and(hasValidLength)
            .and(containsNoNumbers);
        
        // Test chain
        System.out.println("Valid 'hello': " + validationChain.test("hello"));
        System.out.println("Valid '': " + validationChain.test(""));
        System.out.println("Valid 'ab': " + validationChain.test("ab"));
        System.out.println("Valid 'test123': " + validationChain.test("test123"));
        
        // Dynamic chain builder
        ChainBuilder<String> chainBuilder = new ChainBuilder<>();
        chainBuilder.addFilter(isNotEmpty)
                   .addFilter(hasValidLength)
                   .addFilter(containsNoNumbers);
        
        Predicate<String> dynamicChain = chainBuilder.build();
        System.out.println("Dynamic chain valid 'valid': " + dynamicChain.test("valid"));
        
        // Processing chain
        Function<String, String> processor1 = s -> s.trim();
        Function<String, String> processor2 = s -> s.toLowerCase();
        Function<String, String> processor3 = s -> s.replaceAll("\\s+", "_");
        
        Function<String, String> processingChain = processor1.andThen(processor2).andThen(processor3);
        String processed = processingChain.apply("  Hello World  ");
        System.out.println("Processed: " + processed);
        
        System.out.println();
    }
    
    // Demonstrate visitor pattern with lambda
    private static void demonstrateVisitorPattern() {
        System.out.println("--- Visitor Pattern with Lambda ---");
        
        // Functional visitor
        Visitor<String> visitor = new Visitor<>();
        
        // Register visitors
        visitor.register(String.class, s -> "String: " + s);
        visitor.register(Integer.class, i -> "Integer: " + i);
        visitor.register(Double.class, d -> "Double: " + d);
        visitor.register(Boolean.class, b -> "Boolean: " + b);
        
        // Visit different types
        visitor.visit("Hello");
        visitor.visit(42);
        visitor.visit(3.14);
        visitor.visit(true);
        
        // Generic visitor with lambda
        GenericVisitor genericVisitor = new GenericVisitor();
        
        // Register type-specific visitors
        genericVisitor.register(String.class, obj -> "Visited String: " + obj);
        genericVisitor.register(Number.class, obj -> "Visited Number: " + obj);
        
        genericVisitor.visit("Generic String");
        genericVisitor.visit(123);
        genericVisitor.visit(45.67);
        
        // Visitor with return value
        FunctionVisitor<String, Integer> lengthVisitor = new FunctionVisitor<>();
        lengthVisitor.register(String.class, String::length);
        lengthVisitor.register(Number.class, obj -> obj.toString().length());
        
        int stringLength = lengthVisitor.visit("Hello World");
        int numberLength = lengthVisitor.visit(123);
        System.out.println("String length: " + stringLength);
        System.out.println("Number length: " + numberLength);
        
        System.out.println();
    }
}

// Supporting classes for pattern demonstrations

// User class with multiple builder patterns
class User {
    private String name;
    private int age;
    private String email;
    
    private User() {}
    
    // Traditional builder
    public static class UserBuilder {
        private final User user = new User();
        
        public UserBuilder(String name) {
            user.name = name;
        }
        
        public UserBuilder age(int age) {
            user.age = age;
            return this;
        }
        
        public UserBuilder email(String email) {
            user.email = email;
            return this;
        }
        
        public User build() {
            return user;
        }
    }
    
    // Functional builder
    public static FunctionalBuilder functionalBuilder() {
        return new FunctionalBuilder();
    }
    
    public static class FunctionalBuilder {
        private final User user = new User();
        private final List<Consumer<User>> operations = new ArrayList<>();
        
        public <T> FunctionalBuilder with(BiConsumer<User, T> setter, T value) {
            operations.add(u -> setter.accept(u, value));
            return this;
        }
        
        public User build() {
            operations.forEach(op -> op.accept(user));
            return user;
        }
    }
    
    // Stream builder
    public static StreamBuilder streamBuilder() {
        return new StreamBuilder();
    }
    
    public static class StreamBuilder {
        private final User user = new User();
        private final List<BiConsumer<User, Object>> operations = new ArrayList<>();
        
        public <T> StreamBuilder add(BiConsumer<User, T> setter, T value) {
            operations.add(u -> setter.accept(u, value));
            return this;
        }
        
        public User build() {
            operations.forEach(op -> op.accept(user));
            return user;
        }
    }
    
    @Override
    public String toString() {
        return String.format("User{name='%s', age=%d, email='%s'}", name, age, email);
    }
}

// Factory patterns
class Vehicle {
    public void start() {
        System.out.println(getClass().getSimpleName() + " starting...");
    }
}

class Car extends Vehicle {}
class Bike extends Vehicle {}

class VehicleFactory {
    public static Vehicle createVehicle(String type) {
        switch (type.toLowerCase()) {
            case "car": return new Car();
            case "bike": return new Bike();
            default: throw new IllegalArgumentException("Unknown vehicle type: " + type);
        }
    }
}

class FunctionalVehicleFactory {
    public static Vehicle create(Supplier<Vehicle> supplier) {
        return supplier.get();
    }
}

class SupplierFactory {
    private static final Map<String, Supplier<Vehicle>> suppliers = new HashMap<>();
    
    static {
        suppliers.put("car", Car::new);
        suppliers.put("bike", Bike::new);
    }
    
    public static Vehicle create(String type) {
        Supplier<Vehicle> supplier = suppliers.get(type.toLowerCase());
        return supplier != null ? supplier.get() : 
            suppliers.get("car"); // default
    }
}

// Strategy pattern
interface SortStrategy {
    void sort(List<Integer> list);
    
    static SortStrategy compose(Comparator<Integer> primary, Comparator<Integer> secondary) {
        return list -> {
            list.sort(primary);
            // Secondary logic would go here
        };
    }
}

class BubbleSortStrategy implements SortStrategy {
    @Override
    public void sort(List<Integer> list) {
        for (int i = 0; i < list.size() - 1; i++) {
            for (int j = 0; j < list.size() - i - 1; j++) {
                if (list.get(j) > list.get(j + 1)) {
                    Collections.swap(list, j, j + 1);
                }
            }
        }
    }
}

class SortContext {
    private final SortStrategy strategy;
    
    public SortContext(SortStrategy strategy) {
        this.strategy = strategy;
    }
    
    public void sort(List<Integer> list) {
        strategy.sort(list);
    }
}

// Observer pattern
class EventSystem<T> {
    private final Map<String, List<Consumer<T>>> observers = new HashMap<>();
    private final Map<String, List<Predicate<T>>> filteredObservers = new HashMap<>();
    
    public void subscribe(String eventType, Consumer<T> observer) {
        observers.computeIfAbsent(eventType, k -> new ArrayList<>()).add(observer);
    }
    
    public void subscribe(String eventType, List<Consumer<T>> observerList) {
        observerList.forEach(observer -> subscribe(eventType, observer));
    }
    
    public void subscribeFiltered(String eventType, Predicate<T> filter, Consumer<T> observer) {
        filteredObservers.computeIfAbsent(eventType, k -> new ArrayList<>())
            .add(new FilteredObserver<>(filter, observer));
    }
    
    public void publish(String eventType, T event) {
        // Notify regular observers
        observers.getOrDefault(eventType, Collections.emptyList())
            .forEach(observer -> observer.accept(event));
        
        // Notify filtered observers
        filteredObservers.getOrDefault(eventType, Collections.emptyList())
            .forEach(filteredObserver -> {
                if (filteredObserver.filter.test(event)) {
                    filteredObserver.observer.accept(event);
                }
            });
    }
    
    private static class FilteredObserver<T> {
        final Predicate<T> filter;
        final Consumer<T> observer;
        
        FilteredObserver(Predicate<T> filter, Consumer<T> observer) {
            this.filter = filter;
            this.observer = observer;
        }
    }
}

// Command pattern
class CommandSystem {
    private final Map<String, Consumer<String>> commands = new HashMap<>();
    
    public void register(String commandName, Consumer<String> command) {
        commands.put(commandName, command);
    }
    
    public void execute(String commandName, String argument) {
        Consumer<String> command = commands.get(commandName);
        if (command != null) {
            command.accept(argument);
        } else {
            System.out.println("Unknown command: " + commandName);
        }
    }
    
    public void execute(String commandName) {
        execute(commandName, "");
    }
}

class CommandChain {
    private final List<Consumer<String>> commands = new ArrayList<>();
    
    public CommandChain add(Consumer<String> command) {
        commands.add(command);
        return this;
    }
    
    public void execute(String argument) {
        commands.forEach(command -> command.accept(argument));
    }
}

class UndoableCommand {
    private final Function<String, String> command;
    private String lastResult;
    
    public UndoableCommand(Function<String, String> command) {
        this.command = command;
    }
    
    public String execute(String argument) {
        lastResult = command.apply(argument);
        return lastResult;
    }
    
    public void undo() {
        System.out.println("Undoing last command");
        lastResult = null;
    }
}

// Decorator pattern
class Decorator<T> {
    private final Map<String, Function<T, T>> decorators = new HashMap<>();
    
    public void add(String name, Function<T, T> decorator) {
        decorators.put(name, decorator);
    }
    
    public T decorate(T object) {
        T result = object;
        for (Function<T, T> decorator : decorators.values()) {
            result = decorator.apply(result);
        }
        return result;
    }
}

// Template method pattern
class DataProcessor<T> {
    private final Function<T, T> transformer;
    private final Function<T, T[]> splitter;
    private final Function<T[], T> formatter;
    
    public DataProcessor(Function<T, T> transformer,
                      Function<T, T[]> splitter,
                      Function<T[], T> formatter) {
        this.transformer = transformer;
        this.splitter = splitter;
        this.formatter = formatter;
    }
    
    public T process(T data) {
        T transformed = transformer.apply(data);
        T[] split = splitter.apply(transformed);
        return formatter.apply(split);
    }
}

class ConfigurableProcessor<T> {
    private Function<T, T> transformer = Function.identity();
    private Predicate<T> validator = t -> true;
    private Function<T, T> formatter = Function.identity();
    
    public void setTransformer(Function<T, T> transformer) {
        this.transformer = transformer;
    }
    
    public void setValidator(Predicate<T> validator) {
        this.validator = validator;
    }
    
    public void setFormatter(Function<T, T> formatter) {
        this.formatter = formatter;
    }
    
    public T process(T data) {
        if (!validator.test(data)) {
            throw new IllegalArgumentException("Invalid data");
        }
        T transformed = transformer.apply(data);
        return formatter.apply(transformed);
    }
}

class Pipeline<T> {
    private final List<Function<T, T>> stages = new ArrayList<>();
    
    public Pipeline<T> addStage(Function<T, T> stage) {
        stages.add(stage);
        return this;
    }
    
    public T execute(T data) {
        T result = data;
        for (Function<T, T> stage : stages) {
            result = stage.apply(result);
        }
        return result;
    }
}

// Chain builder
class ChainBuilder<T> {
    private final List<Predicate<T>> filters = new ArrayList<>();
    
    public ChainBuilder<T> addFilter(Predicate<T> filter) {
        filters.add(filter);
        return this;
    }
    
    public Predicate<T> build() {
        return filters.stream().reduce(Predicate::and).orElse(t -> true);
    }
}

// Visitor patterns
class Visitor<T> {
    private final Map<Class<?>, Function<T, String>> visitors = new HashMap<>();
    
    public void register(Class<?> type, Function<T, String> visitor) {
        visitors.put(type, visitor);
    }
    
    public void visit(T object) {
        Function<T, String> visitor = visitors.get(object.getClass());
        if (visitor != null) {
            String result = visitor.apply(object);
            System.out.println(result);
        } else {
            System.out.println("No visitor for type: " + object.getClass().getSimpleName());
        }
    }
}

class GenericVisitor {
    private final Map<Class<?>, Consumer<Object>> visitors = new HashMap<>();
    
    public <T> void register(Class<T> type, Consumer<T> visitor) {
        visitors.put(type, (Consumer<Object>) visitor);
    }
    
    @SuppressWarnings("unchecked")
    public <T> void visit(T object) {
        Consumer<Object> visitor = visitors.get(object.getClass());
        if (visitor != null) {
            visitor.accept(object);
        }
    }
}

class FunctionVisitor<T, R> {
    private final Map<Class<?>, Function<T, R>> visitors = new HashMap<>();
    
    public <U extends T> void register(Class<U> type, Function<U, R> visitor) {
        visitors.put(type, (Function<T, R>) visitor);
    }
    
    @SuppressWarnings("unchecked")
    public <U extends T> R visit(U object) {
        Function<T, R> visitor = visitors.get(object.getClass());
        return visitor != null ? visitor.apply((T) object) : null;
    }
}
