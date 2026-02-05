# OOP Concepts Interview Questions

## Basic Questions

### 1. What is Object-Oriented Programming (OOP)?
OOP is a programming paradigm based on the concept of "objects" which contain data and code. Key principles include:
- **Encapsulation**: Bundling data and methods together
- **Inheritance**: Creating new classes from existing ones
- **Polymorphism**: Objects taking many forms
- **Abstraction**: Hiding implementation details

### 2. What is the difference between a class and an object?
**Class**:
- Blueprint or template
- Defines properties and behaviors
- Cannot be directly used
- No memory allocation

**Object**:
- Instance of a class
- Has actual data and state
- Can be used and manipulated
- Occupies memory

### 3. What are the four main pillars of OOP?
1. **Encapsulation**: Data hiding and bundling
2. **Inheritance**: Code reuse and hierarchy
3. **Polymorphism**: Multiple forms of methods
4. **Abstraction**: Hiding complexity

### 4. What is encapsulation and why is it important?
Encapsulation is the bundling of data (variables) and methods that operate on the data into a single unit (class).

**Importance**:
- Data protection and security
- Controlled access through methods
- Implementation hiding
- Improved maintainability
- Flexibility to change implementation

### 5. What is inheritance?
Inheritance is a mechanism where a new class (subclass/child) derives properties and behaviors from an existing class (superclass/parent).

**Benefits**:
- Code reuse
- Method overriding
- IS-A relationship
- Hierarchical classification

## Intermediate Questions

### 6. What is polymorphism and what are its types?
Polymorphism allows objects of different types to be treated as objects of a common superclass.

**Types**:
- **Compile-time (Static)**: Method overloading
- **Runtime (Dynamic)**: Method overriding

### 7. What is the difference between method overloading and overriding?
**Method Overloading**:
- Same class, same method name
- Different parameters (type, number, or order)
- Compile-time polymorphism
- Return type can be different

**Method Overriding**:
- Parent-child classes, same method signature
- Same parameters and return type (covariant allowed)
- Runtime polymorphism
- @Override annotation recommended

### 8. What is abstraction?
Abstraction is hiding implementation details and showing only essential features to the user.

**Ways to achieve abstraction**:
- Abstract classes (0-100% abstraction)
- Interfaces (100% abstraction)

### 9. What is the difference between abstract class and interface?
**Abstract Class**:
- Can have both abstract and concrete methods
- Can have instance variables
- Can have constructors
- Single inheritance
- Can have any access modifier

**Interface**:
- Only abstract methods (before Java 8)
- Only constants (public static final)
- No constructors
- Multiple inheritance
- Methods are public by default

### 10. What is the 'this' keyword in Java?
'this' refers to the current instance of the class:
- Differentiate instance and local variables
- Call one constructor from another
- Pass current object as parameter
- Return current object

## Advanced Questions

### 11. What is method overriding with covariant return types?
When overriding a method, the return type can be a subtype of the original return type.

```java
class Parent {
    Parent getObject() { return this; }
}

class Child extends Parent {
    @Override
    Child getObject() { return this; } // Covariant return type
}
```

### 12. What is dynamic method dispatch?
The process by which a call to an overridden method is resolved at runtime rather than compile-time.

```java
Animal animal = new Dog(); // Reference of parent, object of child
animal.makeSound(); // Calls Dog's makeSound() at runtime
```

### 13. What is the difference between IS-A and HAS-A relationships?
**IS-A (Inheritance)**:
- "Car IS-A Vehicle"
- Extends or implements
- Inheritance relationship

**HAS-A (Composition/Aggregation)**:
- "Car HAS-A Engine"
- Instance variable
- Association relationship

### 14. What are the access modifiers in Java?
- **private**: Only within the same class
- **default (package-private)**: Within the same package
- **protected**: Within same package and subclasses
- **public**: From anywhere

### 15. What is the difference between composition and aggregation?
**Composition**:
- Strong relationship
- Child cannot exist without parent
- Parent manages child lifecycle
- "part-of" relationship

**Aggregation**:
- Weak relationship
- Child can exist independently
- Independent lifecycle
- "has-a" relationship

## Practical Questions

### 16. How would you implement a singleton class?
```java
public class Singleton {
    private static Singleton instance;
    
    private Singleton() {} // Private constructor
    
    public static Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }
}
```

### 17. How would you implement immutable class?
```java
public final class ImmutablePerson {
    private final String name;
    private final int age;
    
    public ImmutablePerson(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    // Only getters, no setters
    public String getName() { return name; }
    public int getAge() { return age; }
}
```

### 18. How would you implement multiple inheritance in Java?
Through interfaces:
```java
interface Flyable { void fly(); }
interface Swimmable { void swim(); }

class Duck implements Flyable, Swimmable {
    public void fly() { /* implementation */ }
    public void swim() { /* implementation */ }
}
```

### 19. What is the difference between final, finally, and finalize?
**final**:
- Variable: constant
- Method: cannot be overridden
- Class: cannot be inherited

**finally**:
- Block in try-catch
- Always executes
- Used for cleanup

**finalize()**:
- Method in Object class
- Called by garbage collector
- Deprecated since Java 9

### 20. What is the Liskov Substitution Principle?
Subtypes must be substitutable for their base types without altering the correctness of the program.

```java
// Good: Rectangle can be substituted for Shape
Shape shape = new Rectangle(); // Works correctly

// Bad: Square extending Rectangle breaks LSP
// Square cannot be substituted for Rectangle
```

## Design Patterns Questions

### 21. What is the Factory Pattern?
Creational pattern that provides an interface for creating objects without specifying their exact classes.

```java
interface Vehicle { void drive(); }
class Car implements Vehicle { public void drive() { /* car logic */ } }
class Bike implements Vehicle { public void drive() { /* bike logic */ } }

class VehicleFactory {
    public static Vehicle createVehicle(String type) {
        if ("car".equals(type)) return new Car();
        if ("bike".equals(type)) return new Bike();
        throw new IllegalArgumentException("Unknown vehicle type");
    }
}
```

### 22. What is the Observer Pattern?
Behavioral pattern where objects maintain a list of dependents and notify them of state changes.

### 23. What is the Strategy Pattern?
Behavioral pattern that enables selecting an algorithm at runtime.

## Java-Specific Questions

### 24. What is the difference between == and equals()?
**==**:
- Compares object references
- Checks if both references point to same object

**equals()**:
- Compares object content
- Should be overridden for meaningful comparison

### 25. What is the difference between abstract class and concrete class?
**Abstract Class**:
- Cannot be instantiated
- May have abstract methods
- Can have constructors
- Designed for inheritance

**Concrete Class**:
- Can be instantiated
- All methods implemented
- May extend abstract class
- Directly usable

## Edge Cases and Scenarios

### 26. Can constructors be overridden?
No, constructors cannot be overridden, but they can be overloaded.

### 27. Can we override static methods?
No, static methods belong to the class, not instances. Method hiding occurs instead.

### 28. What happens if we don't override equals() and hashCode()?
Object's default implementation uses memory address comparison, which may not work correctly for logical equality.

### 29. Can an interface have a constructor?
No, interfaces cannot have constructors as they cannot be instantiated.

### 30. What is multiple inheritance of state?
Java doesn't support multiple inheritance of state (instance variables) to avoid the "diamond problem."

## Performance Questions

### 31. What is the performance impact of polymorphism?
Polymorphism has a small performance overhead due to:
- Dynamic method dispatch
- Virtual method table lookup
- Runtime type checking

### 32. When should you use composition over inheritance?
- When you need flexibility
- To avoid deep inheritance hierarchies
- When IS-A relationship doesn't apply
- For better encapsulation

## Best Practices Questions

### 33. What are the best practices for OOP design?
- Favor composition over inheritance
- Program to interfaces, not implementations
- Follow SOLID principles
- Keep classes small and focused
- Use meaningful names

### 34. What is the Single Responsibility Principle?
A class should have only one reason to change - one responsibility.

### 35. What is the Open/Closed Principle?
Software entities should be open for extension but closed for modification.

## Testing Questions

### 36. How do you test polymorphic behavior?
- Test with different implementations
- Use dependency injection
- Mock objects for testing
- Test interface contracts

### 37. How do you test encapsulation?
- Test private methods through public interface
- Verify data validation in setters
- Test invariants
- Check access control

## Real-World Scenarios

### 38. Design a banking system using OOP principles.
- Account class (encapsulation)
- SavingsAccount, CurrentAccount (inheritance)
- Transaction interface (abstraction)
- AccountFactory (factory pattern)

### 39. Design a payment processing system.
- Payment interface (abstraction)
- CreditCardPayment, PayPalPayment (polymorphism)
- PaymentProcessor (composition)
- PaymentGateway (dependency injection)

### 40. How would you model a university system?
- Person abstract class
- Student, Professor (inheritance)
- Course, Department (composition)
- University (aggregation)

## Summary

OOP concepts are fundamental to Java programming and understanding them thoroughly is essential for:
- Designing maintainable and scalable systems
- Implementing design patterns effectively
- Writing clean and organized code
- Solving complex real-world problems
- Working with frameworks and libraries

Mastering OOP involves understanding:
- Core principles and their applications
- When to use inheritance vs composition
- Proper encapsulation techniques
- Polymorphism for flexible designs
- Abstraction for managing complexity
- Design patterns and best practices
