/**
 * DataProcessingPipeline - Comprehensive data processing using functional interfaces
 * 
 * This program demonstrates:
 * - Building data processing pipelines with functional interfaces
 * - Stream processing with custom functions
 * - Data transformation and validation
 * - Error handling with functional approaches
 * - Parallel processing with functional interfaces
 * - Real-world data processing scenarios
 * - Performance optimization techniques
 */

import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.stream.*;

public class DataProcessingPipeline {
    
    public static void main(String[] args) {
        System.out.println("=== Data Processing Pipeline ===\n");
        
        // Demonstrate basic pipeline
        demonstrateBasicPipeline();
        
        // Demonstrate data validation pipeline
        demonstrateValidationPipeline();
        
        // Demonstrate transformation pipeline
        demonstrateTransformationPipeline();
        
        // Demonstrate aggregation pipeline
        demonstrateAggregationPipeline();
        
        // Demonstrate parallel processing pipeline
        demonstrateParallelPipeline();
        
        // Demonstrate error handling pipeline
        demonstrateErrorHandlingPipeline();
        
        // Demonstrate real-world scenario
        demonstrateRealWorldScenario();
        
        System.out.println("Data processing pipeline demonstration completed!");
    }
    
    // Demonstrate basic pipeline
    private static void demonstrateBasicPipeline() {
        System.out.println("--- Basic Data Processing Pipeline ---");
        
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        
        // Build pipeline using functional interfaces
        Pipeline<Integer> pipeline = Pipeline.<Integer>create()
            .filter(n -> n % 2 == 0)  // Filter even numbers
            .map(n -> n * 2)           // Double the numbers
            .filter(n -> n > 10)        // Filter numbers > 10
            .sorted();                    // Sort the results
        
        List<Integer> result = pipeline.execute(numbers);
        System.out.println("Basic pipeline result: " + result);
        
        // Pipeline with different operations
        Pipeline<String> stringPipeline = Pipeline.<String>create()
            .filter(s -> s != null && !s.trim().isEmpty())
            .map(String::trim)
            .map(String::toLowerCase)
            .distinct()
            .sorted();
        
        List<String> words = Arrays.asList("  Hello  ", "World", "  JAVA  ", "hello", "Programming");
        List<String> processedWords = stringPipeline.execute(words);
        System.out.println("String pipeline result: " + processedWords);
        
        System.out.println();
    }
    
    // Demonstrate validation pipeline
    private static void demonstrateValidationPipeline() {
        System.out.println("--- Validation Pipeline ---");
        
        List<Person> people = Arrays.asList(
            new Person("Alice", 25, "Engineering"),
            new Person("", 30, "Sales"),  // Invalid: empty name
            new Person("Charlie", -5, "Engineering"),  // Invalid: negative age
            new Person("Diana", 28, ""),  // Invalid: empty department
            new Person("Eve", 22, "HR"),
            new Person("Frank", 150, "IT")  // Invalid: unrealistic age
        );
        
        // Validation pipeline
        ValidationPipeline<Person> validationPipeline = ValidationPipeline.<Person>create()
            .addValidator(p -> p.getName() != null && !p.getName().trim().isEmpty(), 
                           "Name cannot be empty")
            .addValidator(p -> p.getAge() > 0 && p.getAge() < 120, 
                           "Age must be between 0 and 120")
            .addValidator(p -> p.getDepartment() != null && !p.getDepartment().trim().isEmpty(), 
                           "Department cannot be empty");
        
        ValidationResult<Person> validationResult = validationPipeline.validate(people);
        
        System.out.println("Valid people: " + validationResult.getValidItems());
        System.out.println("Invalid people: " + validationResult.getInvalidItems());
        System.out.println("Validation errors: " + validationResult.getErrors());
        
        System.out.println();
    }
    
    // Demonstrate transformation pipeline
    private static void demonstrateTransformationPipeline() {
        System.out.println("--- Transformation Pipeline ---");
        
        List<String> rawData = Arrays.asList(
            "  alice,25,engineering  ",
            "bob,30,sales",
            "  charlie,35,marketing  ",
            "diana,28,engineering",
            "eve,22,hr"
        );
        
        // Transformation pipeline
        TransformationPipeline<String, Person> transformPipeline = 
            TransformationPipeline.<String, Person>create()
                .map(String::trim)
                .filter(line -> !line.isEmpty())
                .map(line -> line.split(","))
                .filter(parts -> parts.length == 3)
                .map(parts -> new Person(
                    parts[0].trim(),
                    Integer.parseInt(parts[1].trim()),
                    parts[2].trim()
                ))
                .filter(person -> person.getAge() > 0);
        
        List<Person> transformedPeople = transformPipeline.execute(rawData);
        System.out.println("Transformed people: " + transformedPeople);
        
        // Complex transformation with error handling
        TryTransformationPipeline<String, Person> safeTransformPipeline = 
            TryTransformationPipeline.<String, Person>create()
                .mapTry(line -> {
                    if (line.trim().isEmpty()) {
                        throw new IllegalArgumentException("Empty line");
                    }
                    return line.trim();
                })
                .mapTry(line -> line.split(","))
                .filterTry(parts -> parts.length == 3, "Invalid CSV format")
                .mapTry(parts -> new Person(
                    parts[0].trim(),
                    Integer.parseInt(parts[1].trim()),
                    parts[2].trim()
                ));
        
        TryResult<List<Person>> safeResult = safeTransformPipeline.execute(rawData);
        if (safeResult.isSuccess()) {
            System.out.println("Safe transformed people: " + safeResult.getValue());
        } else {
            System.out.println("Transformation errors: " + safeResult.getErrors());
        }
        
        System.out.println();
    }
    
    // Demonstrate aggregation pipeline
    private static void demonstrateAggregationPipeline() {
        System.out.println("--- Aggregation Pipeline ---");
        
        List<Sale> sales = Arrays.asList(
            new Sale("Laptop", 1200.0, "Electronics", "Q1"),
            new Sale("Phone", 800.0, "Electronics", "Q1"),
            new Sale("Book", 25.0, "Books", "Q2"),
            new Sale("Tablet", 600.0, "Electronics", "Q2"),
            new Sale("Pen", 2.0, "Office", "Q3"),
            new Sale("Monitor", 300.0, "Electronics", "Q3")
        );
        
        // Aggregation pipeline
        AggregationPipeline<Sale> aggregationPipeline = AggregationPipeline.<Sale>create()
            .groupBy(Sale::getCategory)
            .sumByGroup(Sale::getAmount)
            .averageByGroup(Sale::getAmount)
            .countByGroup()
            .maxByGroup(Comparator.comparing(Sale::getAmount))
            .totalSum(Sale::getAmount)
            .totalCount();
        
        AggregationResult<Sale> aggregationResult = aggregationPipeline.execute(sales);
        
        System.out.println("Sales by category:");
        aggregationResult.getGroupByResults().forEach((category, stats) -> {
            System.out.println("  " + category + ":");
            System.out.println("    Count: " + stats.getCount());
            System.out.println("    Sum: $" + stats.getSum());
            System.out.println("    Average: $" + stats.getAverage());
            System.out.println("    Max: $" + stats.getMax());
        });
        
        System.out.println("Total sales: $" + aggregationResult.getTotalSum());
        System.out.println("Total count: " + aggregationResult.getTotalCount());
        
        System.out.println();
    }
    
    // Demonstrate parallel processing pipeline
    private static void demonstrateParallelPipeline() {
        System.out.println("--- Parallel Processing Pipeline ---");
        
        // Generate large dataset
        List<Integer> largeDataset = new ArrayList<>();
        for (int i = 1; i <= 100000; i++) {
            largeDataset.add(i);
        }
        
        // Sequential pipeline
        long startTime = System.currentTimeMillis();
        Pipeline<Integer> sequentialPipeline = Pipeline.<Integer>create()
            .filter(n -> n % 2 == 0)
            .map(n -> n * n)
            .filter(n -> n > 1000);
        
        List<Integer> sequentialResult = sequentialPipeline.execute(largeDataset);
        long sequentialTime = System.currentTimeMillis() - startTime;
        
        // Parallel pipeline
        startTime = System.currentTimeMillis();
        ParallelPipeline<Integer> parallelPipeline = ParallelPipeline.<Integer>create()
            .parallelFilter(n -> n % 2 == 0)
            .parallelMap(n -> n * n)
            .parallelFilter(n -> n > 1000);
        
        List<Integer> parallelResult = parallelPipeline.execute(largeDataset);
        long parallelTime = System.currentTimeMillis() - startTime;
        
        System.out.println("Sequential processing:");
        System.out.println("  Result count: " + sequentialResult.size());
        System.out.println("  Time: " + sequentialTime + " ms");
        
        System.out.println("Parallel processing:");
        System.out.println("  Result count: " + parallelResult.size());
        System.out.println("  Time: " + parallelTime + " ms");
        System.out.println("  Speedup: " + (double) sequentialTime / parallelTime + "x");
        
        System.out.println();
    }
    
    // Demonstrate error handling pipeline
    private static void demonstrateErrorHandlingPipeline() {
        System.out.println("--- Error Handling Pipeline ---");
        
        List<String> problematicData = Arrays.asList(
            "123",
            "456",
            "invalid",
            "789",
            "another_invalid",
            "101112"
        );
        
        // Error handling pipeline
        ErrorHandlingPipeline<String, Integer> errorPipeline = 
            ErrorHandlingPipeline.<String, Integer>create()
                .mapTry(Integer::parseInt)
                .filterTry(n -> n > 100, "Number too small")
                .mapTry(n -> {
                    if (n > 100000) {
                        throw new IllegalArgumentException("Number too large");
                    }
                    return n;
                })
                .onError((error, item) -> 
                    System.out.println("Error processing '" + item + "': " + error))
                .collectErrors();
        
        ErrorHandlingResult<Integer> result = errorPipeline.execute(problematicData);
        
        System.out.println("Successful results: " + result.getSuccessfulResults());
        System.out.println("Failed items: " + result.getFailedItems());
        System.out.println("All errors: " + result.getAllErrors());
        
        System.out.println();
    }
    
    // Demonstrate real-world scenario
    private static void demonstrateRealWorldScenario() {
        System.out.println("--- Real-World Scenario: E-commerce Order Processing ---");
        
        List<Order> orders = Arrays.asList(
            new Order("ORD001", "alice@example.com", Arrays.asList(
                new OrderItem("Laptop", 1200.0, 1),
                new OrderItem("Mouse", 25.0, 2)
            ), "PENDING"),
            new Order("ORD002", "bob@example.com", Arrays.asList(
                new OrderItem("Book", 25.0, 3),
                new OrderItem("Pen", 2.0, 5)
            ), "PROCESSING"),
            new Order("ORD003", "invalid-email", Arrays.asList(
                new OrderItem("Phone", 800.0, 1)
            ), "PENDING"),
            new Order("ORD004", "charlie@example.com", Arrays.asList(
                new OrderItem("Tablet", 600.0, 2)
            ), "SHIPPED"),
            new Order("ORD005", "diana@example.com", Arrays.asList(
                new OrderItem("Monitor", 300.0, 1),
                new OrderItem("Keyboard", 50.0, 1)
            ), "CANCELLED")
        );
        
        // Order processing pipeline
        OrderProcessingPipeline orderPipeline = OrderProcessingPipeline.create()
            // Validation stage
            .validateOrder(order -> 
                order.getEmail() != null && order.getEmail().contains("@"),
                "Invalid email address")
            .validateOrder(order -> 
                !order.getItems().isEmpty(),
                "Order must have at least one item")
            .validateOrder(order -> 
                order.getItems().stream().allMatch(item -> item.getPrice() > 0),
                "All items must have positive price")
            
            // Transformation stage
            .transformOrder(order -> {
                double total = order.getItems().stream()
                    .mapToDouble(item -> item.getPrice() * item.getQuantity())
                    .sum();
                return order.withTotal(total);
            })
            .transformOrder(order -> {
                if (order.getTotal() > 1000) {
                    return order.withDiscount(order.getTotal() * 0.1); // 10% discount
                }
                return order;
            })
            
            // Filtering stage
            .filterOrder(order -> !"CANCELLED".equals(order.getStatus()))
            .filterOrder(order -> order.getTotal() > 0)
            
            // Processing stage
            .processOrder(order -> {
                if ("PENDING".equals(order.getStatus())) {
                    return order.withStatus("PROCESSING");
                }
                return order;
            })
            
            // Enrichment stage
            .enrichOrder(order -> {
                String priority = order.getTotal() > 500 ? "HIGH" : "NORMAL";
                return order.withPriority(priority);
            });
        
        OrderProcessingResult result = orderPipeline.process(orders);
        
        System.out.println("Processed orders:");
        result.getProcessedOrders().forEach(order -> {
            System.out.println("  Order ID: " + order.getOrderId());
            System.out.println("    Email: " + order.getEmail());
            System.out.println("    Status: " + order.getStatus());
            System.out.println("    Total: $" + order.getTotal());
            System.out.println("    Discount: $" + order.getDiscount());
            System.out.println("    Final Total: $" + (order.getTotal() - order.getDiscount()));
            System.out.println("    Priority: " + order.getPriority());
            System.out.println();
        });
        
        System.out.println("Failed orders:");
        result.getFailedOrders().forEach(failure -> {
            System.out.println("  Order ID: " + failure.getOrder().getOrderId());
            System.out.println("    Errors: " + failure.getErrors());
            System.out.println();
        });
        
        System.out.println("Processing summary:");
        System.out.println("  Total orders: " + orders.size());
        System.out.println("  Processed: " + result.getProcessedOrders().size());
        System.out.println("  Failed: " + result.getFailedOrders().size());
        System.out.println("  Success rate: " + 
                         (result.getProcessedOrders().size() * 100.0 / orders.size()) + "%");
        
        System.out.println();
    }
}

// Pipeline implementation classes
class Pipeline<T> {
    private final List<Function<Stream<T>, Stream<T>>> operations;
    
    private Pipeline(List<Function<Stream<T>, Stream<T>>> operations) {
        this.operations = operations;
    }
    
    public static <T> Pipeline<T> create() {
        return new Pipeline<>(new ArrayList<>());
    }
    
    public Pipeline<T> filter(Predicate<T> predicate) {
        List<Function<Stream<T>, Stream<T>>> newOps = new ArrayList<>(operations);
        newOps.add(stream -> stream.filter(predicate));
        return new Pipeline<>(newOps);
    }
    
    public Pipeline<T> map(Function<T, T> mapper) {
        List<Function<Stream<T>, Stream<T>>> newOps = new ArrayList<>(operations);
        newOps.add(stream -> stream.map(mapper));
        return new Pipeline<>(newOps);
    }
    
    public Pipeline<T> sorted() {
        List<Function<Stream<T>, Stream<T>>> newOps = new ArrayList<>(operations);
        newOps.add(Stream::sorted);
        return new Pipeline<>(newOps);
    }
    
    public Pipeline<T> distinct() {
        List<Function<Stream<T>, Stream<T>>> newOps = new ArrayList<>(operations);
        newOps.add(Stream::distinct);
        return new Pipeline<>(newOps);
    }
    
    public List<T> execute(List<T> input) {
        Stream<T> stream = input.stream();
        for (Function<Stream<T>, Stream<T>> operation : operations) {
            stream = operation.apply(stream);
        }
        return stream.collect(Collectors.toList());
    }
}

class ValidationPipeline<T> {
    private final List<Validator<T>> validators;
    
    private ValidationPipeline(List<Validator<T>> validators) {
        this.validators = validators;
    }
    
    public static <T> ValidationPipeline<T> create() {
        return new ValidationPipeline<>(new ArrayList<>());
    }
    
    public ValidationPipeline<T> addValidator(Predicate<T> predicate, String errorMessage) {
        List<Validator<T>> newValidators = new ArrayList<>(validators);
        newValidators.add(new Validator<>(predicate, errorMessage));
        return new ValidationPipeline<>(newValidators);
    }
    
    public ValidationResult<T> validate(List<T> items) {
        List<T> validItems = new ArrayList<>();
        List<InvalidItem<T>> invalidItems = new ArrayList<>();
        
        for (T item : items) {
            List<String> errors = new ArrayList<>();
            for (Validator<T> validator : validators) {
                if (!validator.getPredicate().test(item)) {
                    errors.add(validator.getErrorMessage());
                }
            }
            
            if (errors.isEmpty()) {
                validItems.add(item);
            } else {
                invalidItems.add(new InvalidItem<>(item, errors));
            }
        }
        
        return new ValidationResult<>(validItems, invalidItems);
    }
}

class TransformationPipeline<I, O> {
    private final List<Function<I, O>> transformations;
    
    private TransformationPipeline(List<Function<I, O>> transformations) {
        this.transformations = transformations;
    }
    
    public static <I, O> TransformationPipeline<I, O> create() {
        return new TransformationPipeline<>(new ArrayList<>());
    }
    
    public TransformationPipeline<I, O> map(Function<I, O> mapper) {
        List<Function<I, O>> newTransformations = new ArrayList<>(transformations);
        newTransformations.add(mapper);
        return new TransformationPipeline<>(newTransformations);
    }
    
    public TransformationPipeline<I, O> filter(Predicate<O> predicate) {
        return map(item -> predicate.test(item) ? item : null);
    }
    
    public List<O> execute(List<I> input) {
        List<O> result = new ArrayList<>();
        for (I item : input) {
            O current = null;
            for (Function<I, O> transformation : transformations) {
                if (current == null) {
                    current = transformation.apply(item);
                } else {
                    current = transformation.apply(current);
                }
                if (current == null) break;
            }
            if (current != null) {
                result.add(current);
            }
        }
        return result;
    }
}

// Supporting classes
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
}

class Sale {
    private final String product;
    private final double amount;
    private final String category;
    private final String quarter;
    
    public Sale(String product, double amount, String category, String quarter) {
        this.product = product;
        this.amount = amount;
        this.category = category;
        this.quarter = quarter;
    }
    
    public String getProduct() { return product; }
    public double getAmount() { return amount; }
    public String getCategory() { return category; }
    public String getQuarter() { return quarter; }
    
    @Override
    public String toString() {
        return String.format("Sale{product='%s', amount=%.2f, category='%s', quarter='%s'}", 
                           product, amount, category, quarter);
    }
}

class Order {
    private final String orderId;
    private final String email;
    private final List<OrderItem> items;
    private final String status;
    private double total;
    private double discount;
    private String priority;
    
    public Order(String orderId, String email, List<OrderItem> items, String status) {
        this.orderId = orderId;
        this.email = email;
        this.items = items;
        this.status = status;
        this.total = 0;
        this.discount = 0;
        this.priority = "NORMAL";
    }
    
    public Order withTotal(double total) {
        Order newOrder = new Order(orderId, email, items, status);
        newOrder.total = total;
        newOrder.discount = this.discount;
        newOrder.priority = this.priority;
        return newOrder;
    }
    
    public Order withDiscount(double discount) {
        Order newOrder = new Order(orderId, email, items, status);
        newOrder.total = this.total;
        newOrder.discount = discount;
        newOrder.priority = this.priority;
        return newOrder;
    }
    
    public Order withStatus(String status) {
        Order newOrder = new Order(orderId, email, items, status);
        newOrder.total = this.total;
        newOrder.discount = this.discount;
        newOrder.priority = this.priority;
        return newOrder;
    }
    
    public Order withPriority(String priority) {
        Order newOrder = new Order(orderId, email, items, status);
        newOrder.total = this.total;
        newOrder.discount = this.discount;
        newOrder.priority = priority;
        return newOrder;
    }
    
    // Getters
    public String getOrderId() { return orderId; }
    public String getEmail() { return email; }
    public List<OrderItem> getItems() { return items; }
    public String getStatus() { return status; }
    public double getTotal() { return total; }
    public double getDiscount() { return discount; }
    public String getPriority() { return priority; }
    
    @Override
    public String toString() {
        return String.format("Order{id='%s', email='%s', status='%s', total=%.2f}", 
                           orderId, email, status, total);
    }
}

class OrderItem {
    private final String product;
    private final double price;
    private final int quantity;
    
    public OrderItem(String product, double price, int quantity) {
        this.product = product;
        this.price = price;
        this.quantity = quantity;
    }
    
    public String getProduct() { return product; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }
}

// Result classes
class ValidationResult<T> {
    private final List<T> validItems;
    private final List<InvalidItem<T>> invalidItems;
    
    public ValidationResult(List<T> validItems, List<InvalidItem<T>> invalidItems) {
        this.validItems = validItems;
        this.invalidItems = invalidItems;
    }
    
    public List<T> getValidItems() { return validItems; }
    public List<InvalidItem<T>> getInvalidItems() { return invalidItems; }
    public List<String> getErrors() {
        return invalidItems.stream()
            .flatMap(item -> item.getErrors().stream())
            .collect(Collectors.toList());
    }
}

class Validator<T> {
    private final Predicate<T> predicate;
    private final String errorMessage;
    
    public Validator(Predicate<T> predicate, String errorMessage) {
        this.predicate = predicate;
        this.errorMessage = errorMessage;
    }
    
    public Predicate<T> getPredicate() { return predicate; }
    public String getErrorMessage() { return errorMessage; }
}

class InvalidItem<T> {
    private final T item;
    private final List<String> errors;
    
    public InvalidItem(T item, List<String> errors) {
        this.item = item;
        this.errors = errors;
    }
    
    public T getItem() { return item; }
    public List<String> getErrors() { return errors; }
}
