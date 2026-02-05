package com.javaexamples.generics.examples;

import java.util.*;
import java.util.function.*;

/**
 * GenericUtilities - Comprehensive generic utility examples
 * 
 * This class demonstrates:
 * - Advanced generic patterns
 * - Generic algorithms
 * - Type-safe utilities
 * - Generic builders
 * - Generic factories
 * - Generic validation
 * - Generic serialization utilities
 * - Generic caching mechanisms
 */

public class GenericUtilities {
    
    public static void main(String[] args) {
        System.out.println("=== Generic Utilities Demo ===");
        
        demonstrateGenericAlgorithms();
        demonstrateGenericBuilders();
        demonstrateGenericFactories();
        demonstrateGenericValidation();
        demonstrateGenericCaching();
        demonstrateGenericSerialization();
        demonstrateGenericComparators();
        demonstrateGenericFilters();
        
        System.out.println("=== Generic Utilities Demo Completed ===");
    }
    
    /**
     * Demonstrates generic algorithms
     */
    public static void demonstrateGenericAlgorithms() {
        System.out.println("\n--- Generic Algorithms ---");
        
        // Generic bubble sort
        List<Integer> numbers = Arrays.asList(5, 2, 8, 1, 9, 3);
        List<Integer> sortedNumbers = GenericAlgorithms.bubbleSort(new ArrayList<>(numbers));
        System.out.println("Bubble sorted: " + sortedNumbers);
        
        // Generic binary search
        List<Integer> sortedList = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);
        int index = GenericAlgorithms.binarySearch(sortedList, 5);
        System.out.println("Binary search for 5: index " + index);
        
        // Generic merge sort
        List<String> names = Arrays.asList("Charlie", "Alice", "Bob", "David");
        List<String> sortedNames = GenericAlgorithms.mergeSort(new ArrayList<>(names));
        System.out.println("Merge sorted: " + sortedNames);
        
        // Generic quick sort
        List<Double> doubles = Arrays.asList(3.14, 2.71, 1.41, 1.73);
        List<Double> sortedDoubles = GenericAlgorithms.quickSort(new ArrayList<>(doubles));
        System.out.println("Quick sorted: " + sortedDoubles);
        
        // Generic find algorithm
        Optional<String> found = GenericAlgorithms.find(names, "Bob");
        System.out.println("Found 'Bob': " + found.orElse("Not found"));
        
        // Generic count algorithm
        long count = GenericAlgorithms.count(names, name -> name.startsWith("A"));
        System.out.println("Names starting with 'A': " + count);
    }
    
    /**
     * Demonstrates generic builders
     */
    public static void demonstrateGenericBuilders() {
        System.out.println("\n--- Generic Builders ---");
        
        // Generic object builder
        Person person = GenericBuilder.of(Person::new)
            .with(Person::setName, "John Doe")
            .with(Person::setAge, 30)
            .with(Person::setEmail, "john@example.com")
            .build();
        
        System.out.println("Built person: " + person);
        
        // Generic collection builder
        List<String> stringList = CollectionBuilder.<String>create()
            .add("First")
            .add("Second")
            .add("Third")
            .build();
        
        System.out.println("Built list: " + stringList);
        
        // Generic map builder
        Map<String, Integer> map = MapBuilder.<String, Integer>create()
            .put("One", 1)
            .put("Two", 2)
            .put("Three", 3)
            .build();
        
        System.out.println("Built map: " + map);
        
        // Generic configuration builder
        Configuration config = ConfigurationBuilder.create()
            .set("database.url", "jdbc:mysql://localhost:3306/mydb")
            .set("database.user", "admin")
            .set("database.password", "secret")
            .set("cache.size", 100)
            .build();
        
        System.out.println("Built configuration: " + config);
    }
    
    /**
     * Demonstrates generic factories
     */
    public static void demonstrateGenericFactories() {
        System.out.println("\n--- Generic Factories ---");
        
        // Generic object factory
        Factory<String> stringFactory = GenericFactory.create(String.class);
        String str = stringFactory.create();
        System.out.println("Created string: '" + str + "'");
        
        Factory<Person> personFactory = GenericFactory.create(Person.class);
        Person person = personFactory.create();
        System.out.println("Created person: " + person);
        
        // Generic collection factory
        ListFactory<Integer> listFactory = new ListFactory<>();
        List<Integer> intList = listFactory.create(5, i -> i * 2);
        System.out.println("Created list: " + intList);
        
        // Generic map factory
        MapFactory<String, Integer> mapFactory = new MapFactory<>();
        Map<String, Integer> intMap = mapFactory.create(3, i -> "Key" + i, i -> i * 10);
        System.out.println("Created map: " + intMap);
        
        // Generic singleton factory
        SingletonFactory<Logger> loggerFactory = new SingletonFactory<>(Logger::new);
        Logger logger1 = loggerFactory.getInstance();
        Logger logger2 = loggerFactory.getInstance();
        System.out.println("Same logger instance: " + (logger1 == logger2));
    }
    
    /**
     * Demonstrates generic validation
     */
    public static void demonstrateGenericValidation() {
        System.out.println("\n--- Generic Validation ---");
        
        // Generic validator
        Validator<String> stringValidator = new Validator<String>()
            .addRule(s -> s != null && !s.isEmpty(), "String cannot be null or empty")
            .addRule(s -> s.length() <= 50, "String length must be <= 50");
        
        ValidationResult validResult = stringValidator.validate("Hello World");
        System.out.println("Valid string: " + validResult.isValid());
        
        ValidationResult invalidResult = stringValidator.validate("");
        System.out.println("Invalid string: " + invalidResult.isValid());
        invalidResult.getErrors().forEach(System.out::println);
        
        // Generic person validator
        Validator<Person> personValidator = new Validator<Person>()
            .addRule(p -> p.getName() != null && !p.getName().isEmpty(), "Name is required")
            .addRule(p -> p.getAge() >= 0 && p.getAge() <= 150, "Age must be between 0 and 150")
            .addRule(p -> p.getEmail() != null && p.getEmail().contains("@"), "Valid email required");
        
        Person validPerson = new Person("Alice", 25, "alice@example.com");
        ValidationResult personValidResult = personValidator.validate(validPerson);
        System.out.println("Valid person: " + personValidResult.isValid());
        
        Person invalidPerson = new Person("", -5, "invalid-email");
        ValidationResult personInvalidResult = personValidator.validate(invalidPerson);
        System.out.println("Invalid person: " + personInvalidResult.isValid());
        personInvalidResult.getErrors().forEach(System.out::println);
        
        // Generic cross-field validation
        Validator<Product> productValidator = new Validator<Product>()
            .addRule(p -> p.getPrice() > 0, "Price must be positive")
            .addRule(p -> p.getDiscount() >= 0 && p.getDiscount() <= p.getPrice(), 
                     "Discount must be between 0 and price");
        
        Product validProduct = new Product("Laptop", 999.99, 100.0);
        ValidationResult productValidResult = productValidator.validate(validProduct);
        System.out.println("Valid product: " + productValidResult.isValid());
    }
    
    /**
     * Demonstrates generic caching
     */
    public static void demonstrateGenericCaching() {
        System.out.println("\n--- Generic Caching ---");
        
        // Generic cache with LRU eviction
        Cache<String, String> stringCache = new LRUCache<>(3);
        stringCache.put("key1", "value1");
        stringCache.put("key2", "value2");
        stringCache.put("key3", "value3");
        System.out.println("Cache after 3 puts: " + stringCache);
        
        stringCache.put("key4", "value4"); // Should evict key1
        System.out.println("Cache after 4th put: " + stringCache);
        
        // Generic function cache
        FunctionCache<Integer, Double> sqrtCache = new FunctionCache<>(Math::sqrt, 10);
        double result1 = sqrtCache.get(16); // Computed
        double result2 = sqrtCache.get(16); // From cache
        double result3 = sqrtCache.get(25); // Computed
        
        System.out.println("sqrt(16) first call: " + result1);
        System.out.println("sqrt(16) second call: " + result2);
        System.out.println("sqrt(25): " + result3);
        System.out.println("Cache size: " + sqrtCache.size());
        
        // Generic memoization
        Function<Integer, Integer> fibonacci = Memoizer.memoize(n -> {
            if (n <= 1) return n;
            return fibonacci.apply(n - 1) + fibonacci.apply(n - 2);
        });
        
        long startTime = System.nanoTime();
        int fib10 = fibonacci.apply(10);
        long firstCallTime = System.nanoTime() - startTime;
        
        startTime = System.nanoTime();
        int fib10Again = fibonacci.apply(10);
        long secondCallTime = System.nanoTime() - startTime;
        
        System.out.println("Fibonacci(10): " + fib10);
        System.out.println("First call time: " + firstCallTime + " ns");
        System.out.println("Second call time: " + secondCallTime + " ns");
    }
    
    /**
     * Demonstrates generic serialization
     */
    public static void demonstrateGenericSerialization() {
        System.out.println("\n--- Generic Serialization ---");
        
        // Generic serializer
        JsonSerializer<Person> personSerializer = new JsonSerializer<>();
        Person person = new Person("John", 30, "john@example.com");
        
        String json = personSerializer.serialize(person);
        System.out.println("Serialized person: " + json);
        
        Person deserializedPerson = personSerializer.deserialize(json, Person.class);
        System.out.println("Deserialized person: " + deserializedPerson);
        
        // Generic CSV serializer
        CsvSerializer<Product> csvSerializer = new CsvSerializer<>();
        List<Product> products = Arrays.asList(
            new Product("Laptop", 999.99, 50.0),
            new Product("Phone", 699.99, 30.0),
            new Product("Tablet", 399.99, 20.0)
        );
        
        String csv = csvSerializer.serialize(products);
        System.out.println("CSV products:");
        System.out.println(csv);
        
        List<Product> deserializedProducts = csvSerializer.deserialize(csv, Product.class);
        System.out.println("Deserialized products: " + deserializedProducts);
        
        // Generic XML serializer
        XmlSerializer<Order> xmlSerializer = new XmlSerializer<>();
        Order order = new Order(1, "John Doe", Arrays.asList(
            new Product("Laptop", 999.99, 50.0),
            new Product("Mouse", 29.99, 5.0)
        ));
        
        String xml = xmlSerializer.serialize(order);
        System.out.println("XML order:");
        System.out.println(xml);
    }
    
    /**
     * Demonstrates generic comparators
     */
    public static void demonstrateGenericComparators() {
        System.out.println("\n--- Generic Comparators ---");
        
        // Generic multi-field comparator
        Comparator<Person> personComparator = new MultiFieldComparator<Person>()
            .add(Person::getName, String::compareTo)
            .add(Person::getAge, Integer::compareTo)
            .add(Person::getEmail, String::compareTo);
        
        List<Person> people = Arrays.asList(
            new Person("Bob", 25, "bob@example.com"),
            new Person("Alice", 30, "alice@example.com"),
            new Person("Bob", 20, "bob2@example.com"),
            new Person("Alice", 25, "alice2@example.com")
        );
        
        List<Person> sortedPeople = new ArrayList<>(people);
        sortedPeople.sort(personComparator);
        System.out.println("People sorted by name, age, email:");
        sortedPeople.forEach(System.out::println);
        
        // Generic null-safe comparator
        Comparator<String> nullSafeComparator = new NullSafeComparator<>(
            Comparator.naturalOrder(),
            true // nulls first
        );
        
        List<String> stringsWithNulls = Arrays.asList("B", null, "A", null, "C");
        stringsWithNulls.sort(nullSafeComparator);
        System.out.println("Strings with nulls sorted: " + stringsWithNulls);
        
        // Generic chained comparator
        Comparator<Product> productComparator = new ChainedComparator<Product>()
            .thenComparing(Product::getPrice, Comparator.reverseOrder())
            .thenComparing(Product::getName);
        
        List<Product> products = Arrays.asList(
            new Product("Laptop", 999.99, 50.0),
            new Product("Phone", 999.99, 30.0),
            new Product("Tablet", 399.99, 20.0)
        );
        
        products.sort(productComparator);
        System.out.println("Products sorted by price desc, then name:");
        products.forEach(System.out::println);
    }
    
    /**
     * Demonstrates generic filters
     */
    public static void demonstrateGenericFilters() {
        System.out.println("\n--- Generic Filters ---");
        
        // Generic predicate filter
        Filter<String> stringFilter = new Filter<String>()
            .add(s -> s != null && !s.isEmpty())
            .add(s -> s.length() > 3)
            .add(s -> s.startsWith("A"));
        
        List<String> strings = Arrays.asList("Apple", "Banana", "Avocado", "A", null, "");
        List<String> filteredStrings = stringFilter.filter(strings);
        System.out.println("Filtered strings: " + filteredStrings);
        
        // Generic composite filter
        Filter<Person> personFilter = new Filter<Person>()
            .add(p -> p.getAge() >= 18)
            .add(p -> p.getName() != null)
            .add(p -> p.getEmail() != null && p.getEmail().contains("@"));
        
        List<Person> people = Arrays.asList(
            new Person("Alice", 25, "alice@example.com"),
            new Person("Bob", 15, "bob@example.com"),
            new Person("Charlie", 30, "charlie@example.com"),
            new Person(null, 25, "null@example.com")
        );
        
        List<Person> filteredPeople = personFilter.filter(people);
        System.out.println("Filtered people: " + filteredPeople);
        
        // Generic stream filter
        StreamFilter<Integer> numberFilter = new StreamFilter<Integer>()
            .add(n -> n % 2 == 0)
            .add(n -> n > 10)
            .add(n -> n < 100);
        
        List<Integer> numbers = Arrays.asList(5, 12, 15, 20, 25, 30, 8, 105);
        List<Integer> filteredNumbers = numberFilter.filter(numbers.stream());
        System.out.println("Filtered numbers: " + filteredNumbers);
    }
    
    // Supporting classes
    
    static class Person {
        private String name;
        private int age;
        private String email;
        
        public Person() {}
        
        public Person(String name, int age, String email) {
            this.name = name;
            this.age = age;
            this.email = email;
        }
        
        // Getters and setters
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public int getAge() { return age; }
        public void setAge(int age) { this.age = age; }
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        
        @Override
        public String toString() {
            return String.format("Person{name='%s', age=%d, email='%s'}", name, age, email);
        }
    }
    
    static class Product {
        private String name;
        private double price;
        private double discount;
        
        public Product() {}
        
        public Product(String name, double price, double discount) {
            this.name = name;
            this.price = price;
            this.discount = discount;
        }
        
        // Getters and setters
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public double getPrice() { return price; }
        public void setPrice(double price) { this.price = price; }
        public double getDiscount() { return discount; }
        public void setDiscount(double discount) { this.discount = discount; }
        
        @Override
        public String toString() {
            return String.format("Product{name='%s', price=%.2f, discount=%.2f}", name, price, discount);
        }
    }
    
    static class Order {
        private int id;
        private String customer;
        private List<Product> products;
        
        public Order() {}
        
        public Order(int id, String customer, List<Product> products) {
            this.id = id;
            this.customer = customer;
            this.products = products;
        }
        
        // Getters and setters
        public int getId() { return id; }
        public void setId(int id) { this.id = id; }
        public String getCustomer() { return customer; }
        public void setCustomer(String customer) { this.customer = customer; }
        public List<Product> getProducts() { return products; }
        public void setProducts(List<Product> products) { this.products = products; }
        
        @Override
        public String toString() {
            return String.format("Order{id=%d, customer='%s', products=%s}", id, customer, products);
        }
    }
    
    static class Logger {
        private static int counter = 0;
        private final int id;
        
        public Logger() {
            this.id = ++counter;
        }
        
        @Override
        public String toString() {
            return "Logger{id=" + id + "}";
        }
    }
    
    static class Configuration {
        private Map<String, Object> properties = new HashMap<>();
        
        public void set(String key, Object value) {
            properties.put(key, value);
        }
        
        public Object get(String key) {
            return properties.get(key);
        }
        
        @Override
        public String toString() {
            return "Configuration" + properties;
        }
    }
}
