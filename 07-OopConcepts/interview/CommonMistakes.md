# Common Mistakes with OOP Concepts

## 1. Violating Encapsulation

### Mistake
```java
public class Student {
    public String name; // Public field
    public int age;    // Public field
}

// Direct field access
Student student = new Student();
student.name = "John";
student.age = -5; // Invalid age
```

### Problem
Direct access to fields breaks encapsulation and allows invalid data.

### Solution
```java
public class Student {
    private String name;
    private int age;
    
    public void setAge(int age) {
        if (age >= 0) {
            this.age = age;
        } else {
            throw new IllegalArgumentException("Age cannot be negative");
        }
    }
    
    public int getAge() {
        return age;
    }
}
```

### Best Practice
Keep fields private and provide controlled access through getter/setter methods with validation.

## 2. Incorrect Inheritance Design

### Mistake
```java
class Rectangle {
    private double width, height;
    
    public void setWidth(double width) { this.width = width; }
    public void setHeight(double height) { this.height = height; }
    public double getArea() { return width * height; }
}

// Square IS-A Rectangle? No!
class Square extends Rectangle {
    @Override
    public void setWidth(double width) {
        super.setWidth(width);
        super.setHeight(width); // Breaks LSP
    }
}
```

### Problem
Square cannot be substituted for Rectangle (violates Liskov Substitution Principle).

### Solution
```java
abstract class Shape {
    public abstract double getArea();
}

class Rectangle extends Shape {
    private double width, height;
    // Constructor, getters, setters
    @Override
    public double getArea() { return width * height; }
}

class Square extends Shape {
    private double side;
    // Constructor, getters, setters
    @Override
    public double getArea() { return side * side; }
}
```

### Best Practice
Use inheritance only when IS-A relationship truly exists and LSP is not violated.

## 3. Overusing Inheritance Instead of Composition

### Mistake
```java
class Car extends Engine, Wheel, Transmission { // Multiple inheritance not allowed
    // Trying to inherit everything
}
```

### Problem
Java doesn't support multiple inheritance, and this design is conceptually wrong.

### Solution
```java
class Car {
    private Engine engine;
    private List<Wheel> wheels;
    private Transmission transmission;
    
    public Car(Engine engine, List<Wheel> wheels, Transmission transmission) {
        this.engine = engine;
        this.wheels = wheels;
        this.transmission = transmission;
    }
}
```

### Best Practice
Favor composition over inheritance for "HAS-A" relationships.

## 4. Not Following SOLID Principles

### Mistake
```java
class UserManager {
    public void addUser(User user) { /* database logic */ }
    public void sendEmail(User user) { /* email logic */ }
    public void validateUser(User user) { /* validation logic */ }
    public void generateReport() { /* reporting logic */ }
}
```

### Problem
Single class has multiple responsibilities (violates SRP).

### Solution
```java
class UserRepository {
    public void addUser(User user) { /* database logic */ }
}

class EmailService {
    public void sendEmail(User user) { /* email logic */ }
}

class UserValidator {
    public boolean validateUser(User user) { /* validation logic */ }
}

class ReportGenerator {
    public void generateReport() { /* reporting logic */ }
}
```

### Best Practice
Each class should have only one reason to change.

## 5. Incorrect Method Overriding

### Mistake
```java
class Parent {
    public void display(String name) { System.out.println("Parent: " + name); }
}

class Child extends Parent {
    public void display(int age) { /* Overloading, not overriding */ }
    public void display(String name) { System.out.println("Child: " + name); }
}

// Usage
Parent obj = new Child();
obj.display("John"); // Calls Parent's method if not overridden properly
```

### Problem
Confusion between overloading and overriding.

### Solution
```java
class Child extends Parent {
    @Override
    public void display(String name) { 
        System.out.println("Child: " + name); 
    }
    
    public void display(int age) { /* This is overloading */ }
}
```

### Best Practice
Always use @Override annotation when overriding methods.

## 6. Not Implementing equals() and hashCode() Together

### Mistake
```java
class Person {
    private String name;
    private int age;
    
    @Override
    public boolean equals(Object obj) {
        // Implementation without hashCode()
    }
    // Forgot to override hashCode()
}
```

### Problem
Violates contract: equal objects must have equal hash codes.

### Solution
```java
class Person {
    private String name;
    private int age;
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Person person = (Person) obj;
        return age == person.age && Objects.equals(name, person.name);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(name, age);
    }
}
```

### Best Practice
Always override both equals() and hashCode() together.

## 7. Creating Unnecessary Objects

### Mistake
```java
String result = "";
for (int i = 0; i < 1000; i++) {
    result += i; // Creates new String object each iteration
}
```

### Problem
Inefficient object creation leading to poor performance.

### Solution
```java
StringBuilder result = new StringBuilder();
for (int i = 0; i < 1000; i++) {
    result.append(i);
}
String finalResult = result.toString();
```

### Best Practice
Use StringBuilder for string concatenation in loops.

## 8. Not Handling Null in equals() Method

### Mistake
```java
@Override
public boolean equals(Object obj) {
    Person person = (Person) obj; // ClassCastException if obj is null
    return this.name.equals(person.name);
}
```

### Problem
NullPointerException or ClassCastException.

### Solution
```java
@Override
public boolean equals(Object obj) {
    if (this == obj) return true;
    if (obj == null || getClass() != obj.getClass()) return false;
    Person person = (Person) obj;
    return Objects.equals(name, person.name);
}
```

### Best Practice
Always check for null and class type in equals().

## 9. Using Static When Instance is Appropriate

### Mistake
```java
class Calculator {
    private static result; // Static for instance data
    
    public void calculate() {
        result = /* some calculation */;
    }
}
```

### Problem
Static variables are shared across all instances.

### Solution
```java
class Calculator {
    private double result; // Instance variable
    
    public void calculate() {
        result = /* some calculation */;
    }
}
```

### Best Practice
Use static only for class-level data and behavior.

## 10. Not Using Interfaces for Abstraction

### Mistake
```java
class DatabaseService {
    public void saveToMySQL() { /* MySQL implementation */ }
}

class Application {
    private DatabaseService dbService = new DatabaseService();
    // Tightly coupled to MySQL
}
```

### Problem
Tight coupling makes code inflexible.

### Solution
```java
interface DatabaseService {
    void save(Object data);
}

class MySQLService implements DatabaseService {
    public void save(Object data) { /* MySQL implementation */ }
}

class Application {
    private DatabaseService dbService;
    
    public Application(DatabaseService dbService) {
        this.dbService = dbService; // Dependency injection
    }
}
```

### Best Practice
Program to interfaces, not implementations.

## 11. Incorrect Exception Handling in Constructors

### Mistake
```java
class Person {
    private String name;
    
    public Person(String name) {
        this.name = name;
        if (name == null) {
            return; // Object created in invalid state
        }
    }
}
```

### Problem
Object created in invalid state.

### Solution
```java
class Person {
    private String name;
    
    public Person(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
        this.name = name;
    }
}
```

### Best Practice
Fail fast in constructors - throw exceptions for invalid state.

## 12. Not Making Classes Final When Appropriate

### Mistake
```java
class Utility {
    public static void helperMethod() { /* utility logic */ }
}

// Can be extended and misused
class ExtendedUtility extends Utility {
    @Override
    public static void helperMethod() { /* Different behavior */ }
}
```

### Problem
Utility classes shouldn't be extendable.

### Solution
```java
final class Utility {
    private Utility() {} // Prevent instantiation
    
    public static void helperMethod() { /* utility logic */ }
}
```

### Best Practice
Make utility classes final and use private constructors.

## 13. Deep Inheritance Hierarchies

### Mistake
```java
class Animal { }
class Mammal extends Animal { }
class Dog extends Mammal { }
class GoldenRetriever extends Dog { }
class ServiceGoldenRetriever extends GoldenRetriever { }
```

### Problem
Too deep hierarchies are hard to maintain and understand.

### Solution
```java
abstract class Animal { }
interface ServiceAnimal { }
class Dog extends Animal implements ServiceAnimal { }
```

### Best Practice
Keep inheritance hierarchies shallow (3-4 levels max).

## 14. Not Using Proper Access Modifiers

### Mistake
```java
class BankAccount {
    double balance; // Package-private
    void withdraw() { /* no access modifier */ }
}
```

### Problem
Inappropriate access levels break encapsulation.

### Solution
```java
class BankAccount {
    private double balance;
    public void withdraw() { /* public method */ }
    private boolean validateWithdrawal() { /* private helper */ }
}
```

### Best Practice
Use the most restrictive access level that makes sense.

## 15. Mutable Objects in Immutable Classes

### Mistake
```java
public final class ImmutablePerson {
    private final List<String> hobbies; // Mutable!
    
    public ImmutablePerson(List<String> hobbies) {
        this.hobbies = hobbies; // Direct reference
    }
    
    public List<String> getHobbies() {
        return hobbies; // Returns mutable reference
    }
}
```

### Problem
Class appears immutable but isn't due to mutable fields.

### Solution
```java
public final class ImmutablePerson {
    private final List<String> hobbies;
    
    public ImmutablePerson(List<String> hobbies) {
        this.hobbies = new ArrayList<>(hobbies); // Defensive copy
    }
    
    public List<String> getHobbies() {
        return new ArrayList<>(hobbies); // Defensive copy
    }
}
```

### Best Practice
Make defensive copies of mutable fields in immutable classes.

## 16. Not Implementing toString() Properly

### Mistake
```java
class Person {
    private String name;
    private int age;
    // No toString() implementation
}
```

### Problem
Default toString() provides unhelpful output.

### Solution
```java
class Person {
    private String name;
    private int age;
    
    @Override
    public String toString() {
        return "Person{name='" + name + "', age=" + age + "}";
    }
}
```

### Best Practice
Override toString() for meaningful object representation.

## 17. Circular Dependencies

### Mistake
```java
class A {
    private B b;
    public A() { b = new B(this); } // A creates B, B needs A
}

class B {
    private A a;
    public B(A a) { this.a = a; }
}
```

### Problem
Circular dependency creates initialization issues.

### Solution
```java
class A {
    private B b;
    public void setB(B b) { this.b = b; } // Setter injection
}

class B {
    private A a;
    public B(A a) { this.a = a; }
}
```

### Best Practice
Avoid circular dependencies through dependency injection.

## 18. Not Using Design Patterns Appropriately

### Mistake
```java
// Not using Singleton when needed
class Logger {
    public void log(String message) { /* logging logic */ }
}

// Creating multiple loggers unnecessarily
Logger logger1 = new Logger();
Logger logger2 = new Logger();
```

### Problem
Multiple instances when only one should exist.

### Solution
```java
class Logger {
    private static Logger instance;
    
    private Logger() {}
    
    public static Logger getInstance() {
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }
}
```

### Best Practice
Use appropriate design patterns for common problems.

## 19. Ignoring Object Lifecycle

### Mistake
```java
class ResourceManager {
    private Connection connection;
    
    public ResourceManager() {
        connection = DriverManager.getConnection(/* url */);
    }
    // No cleanup in finalize or close method
}
```

### Problem
Resource leaks due to improper cleanup.

### Solution
```java
class ResourceManager implements AutoCloseable {
    private Connection connection;
    
    public ResourceManager() {
        connection = DriverManager.getConnection(/* url */);
    }
    
    @Override
    public void close() {
        if (connection != null) {
            connection.close();
        }
    }
}
```

### Best Practice
Implement AutoCloseable for proper resource management.

## 20. Not Considering Thread Safety

### Mistake
```java
class Counter {
    private int count = 0;
    
    public void increment() {
        count++; // Not thread-safe
    }
    
    public int getCount() {
        return count;
    }
}
```

### Problem
Race conditions in multi-threaded environments.

### Solution
```java
class Counter {
    private int count = 0;
    
    public synchronized void increment() {
        count++;
    }
    
    public synchronized int getCount() {
        return count;
    }
}
```

### Best Practice
Consider thread safety for shared mutable state.

## Prevention Strategies

### Code Review Checklist
- [ ] Fields are private with controlled access
- [ ] Inheritance follows IS-A relationship
- [ ] Composition used for HAS-A relationships
- [ ] SOLID principles followed
- [ ] equals() and hashCode() implemented together
- [ ] Proper access modifiers used
- [ ] toString() implemented for meaningful output
- [ ] Resources properly managed
- [ ] Thread safety considered
- [ ] Design patterns used appropriately

### Testing Strategies
1. **Unit Testing**: Test each class independently
2. **Integration Testing**: Test interactions between classes
3. **Polymorphism Testing**: Test with different implementations
4. **Encapsulation Testing**: Verify data protection
5. **Inheritance Testing**: Test overridden behavior

### Development Best Practices
1. **Static Analysis**: Use tools to detect OOP violations
2. **Code Reviews**: Focus on OOP principles
3. **Design Patterns**: Learn and apply appropriate patterns
4. **Refactoring**: Continuously improve OOP design
5. **Documentation**: Document design decisions and relationships

### Refactoring Guidelines
1. **Extract Class**: Break large classes into smaller ones
2. **Extract Interface**: Extract common behaviors
3. **Replace Inheritance with Composition**: When appropriate
4. **Introduce Polymorphism**: Replace conditionals with polymorphism
5. **Encapsulate Collection**: Return defensive copies

By avoiding these common mistakes and following best practices, you can write more robust, maintainable, and object-oriented Java code.
