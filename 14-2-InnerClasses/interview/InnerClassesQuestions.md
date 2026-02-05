# Inner Classes Interview Questions

## Basic Questions

### 1. What are inner classes in Java?
Inner classes are classes defined inside another class. They provide several benefits:
- **Access to Outer Class Members**: Can access private members of outer class
- **Encapsulation**: Helper classes are hidden from outside
- **Logical Grouping**: Related classes are grouped together
- **Code Organization**: Better code organization and readability

### 2. What are the different types of inner classes?
Java supports four types of inner classes:
- **Static Nested Classes**: Declared with static keyword
- **Non-Static Inner Classes**: Regular inner classes
- **Local Classes**: Defined inside methods
- **Anonymous Classes**: Unnamed local classes

### 3. What is the difference between static and non-static inner classes?
**Static Inner Classes**:
- Don't have access to outer class instance members
- Can be instantiated without outer class instance
- Can have static members
- Accessed as `Outer.Inner`

**Non-Static Inner Classes**:
- Have access to all outer class members
- Require outer class instance to be created
- Cannot have static members
- Accessed as `outer.new Inner()`

### 4. What are anonymous inner classes?
Anonymous inner classes are local classes without names:
- **One-Time Use**: Used when you need a class only once
- **Implement Interfaces**: Can implement interfaces
- **Extend Classes**: Can extend other classes
- **Concise Syntax**: Reduce boilerplate code
- **Access Outer Members**: Can access final local variables

### 5. What are local inner classes?
Local inner classes are defined inside methods:
- **Method Scope**: Only visible within the method
- **Access Local Variables**: Can access final local variables
- **Access Outer Members**: Can access outer class members
- **No Access Modifiers**: Cannot have access modifiers
- **Cannot be Static**: Cannot be declared static

## Intermediate Questions

### 6. How do inner classes access outer class members?
Inner classes can access outer class members through:
- **Direct Access**: Non-static inner classes can directly access outer members
- **Outer.this**: Explicit reference to outer instance
- **OuterClassName.this**: For nested inner classes
- **Static Members**: Can access static outer members directly

```java
class Outer {
    private int value = 10;
    
    class Inner {
        void display() {
            System.out.println(value); // Direct access
            System.out.println(Outer.this.value); // Explicit access
        }
    }
}
```

### 7. What are the restrictions on local inner classes?
Local inner classes have several restrictions:
- **No Static Members**: Cannot declare static members
- **No Access Modifiers**: Cannot use public, private, protected
- **Final Local Variables**: Can only access final local variables
- **Method Scope**: Only accessible within the method
- **Cannot Extend**: Cannot extend other local classes

### 8. How do you create instances of inner classes?
Different inner classes have different instantiation patterns:

```java
// Static nested class
Outer.StaticNested staticNested = new Outer.StaticNested();

// Non-static inner class
Outer outer = new Outer();
Outer.Inner inner = outer.new Inner();

// Local class (inside method)
class Local { }
Local local = new Local();

// Anonymous class
Runnable runnable = new Runnable() {
    public void run() { /* implementation */ }
};
```

### 9. What is the relationship between inner classes and outer class?
Key aspects of the relationship:
- **Composition**: Inner class is part of outer class
- **Access**: Inner class has privileged access to outer class
- **Reference**: Non-static inner holds reference to outer instance
- **Lifetime**: Inner instance depends on outer instance
- **Namespace**: Inner classes are in outer class namespace

### 10. Can inner classes have static members?
**Static Inner Classes**: Can have static members
**Non-Static Inner Classes**: Cannot have static members
**Local Classes**: Cannot have static members
**Anonymous Classes**: Cannot have static members

```java
class Outer {
    static class StaticInner {
        static int staticField = 10; // OK
    }
    
    class NonStaticInner {
        static int staticField = 10; // Compile error!
    }
}
```

## Advanced Questions

### 11. What is type erasure in context of inner classes?
Type erasure affects inner classes:
- **Generic Inner Classes**: Type parameters are erased at runtime
- **Bridge Methods**: Compiler generates bridge methods
- **Synthetic Methods**: Access methods for private members
- **Name Mangling**: Inner classes get mangled names in bytecode
- **Access Control**: Synthetic methods bypass access control

### 12. How do inner classes affect serialization?
Serialization considerations for inner classes:
- **Outer Class**: Outer class must be Serializable
- **Synthetic Fields**: Compiler adds synthetic fields
- **No-Arg Constructor**: Inner classes need no-arg constructor
- **Transient Reference**: Outer reference is transient
- **Custom Serialization**: May need custom serialization

### 13. What are the memory implications of inner classes?
Inner classes have specific memory characteristics:
- **Outer Reference**: Non-static inner holds outer reference
- **Additional Overhead**: Extra memory for reference
- **GC Impact**: Outer prevents inner from being GC'd
- **Static Optimization**: Static inner classes save memory
- **Anonymous Classes**: May create multiple instances

### 14. How do inner classes work with inheritance?
Inheritance with inner classes:
- **Can Extend**: Inner classes can extend other classes
- **Can Implement**: Can implement interfaces
- **Outer Access**: Still has access to outer members
- **Method Overriding**: Can override outer class methods
- **Super Reference**: Can use `Outer.super.method()`

### 15. What are the differences between inner classes and lambda expressions?
Key differences between inner classes and lambdas:
- **Syntax**: Lambdas are more concise
- **This Reference**: Different meaning of `this`
- **Serialization**: Lambdas are serializable with care
- **Performance**: Lambdas may have better performance
- **State**: Lambdas can only capture final variables
- **Methods**: Lambdas can only have one abstract method

## Practical Questions

### 16. How do you implement the Iterator pattern with inner classes?
```java
public class CustomList<T> implements Iterable<T> {
    private T[] items;
    private int size;
    
    @Override
    public Iterator<T> iterator() {
        return new CustomIterator();
    }
    
    private class CustomIterator implements Iterator<T> {
        private int current = 0;
        
        @Override
        public boolean hasNext() {
            return current < size;
        }
        
        @Override
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            return items[current++];
        }
    }
}
```

### 17. How do you implement the Builder pattern with inner classes?
```java
public class Person {
    private final String name;
    private final int age;
    
    private Person(Builder builder) {
        this.name = builder.name;
        this.age = builder.age;
    }
    
    public static class Builder {
        private String name;
        private int age;
        
        public Builder name(String name) {
            this.name = name;
            return this;
        }
        
        public Builder age(int age) {
            this.age = age;
            return this;
        }
        
        public Person build() {
            return new Person(this);
        }
    }
}

// Usage
Person person = new Person.Builder()
    .name("John")
    .age(30)
    .build();
```

### 18. How do you handle events with anonymous inner classes?
```java
button.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        System.out.println("Button clicked: " + e.getSource());
    }
});

// Modern equivalent with lambda
button.addActionListener(e -> 
    System.out.println("Button clicked: " + e.getSource()));
```

### 19. How do you create a data structure with inner node classes?
```java
public class BinaryTree<T extends Comparable<T>> {
    private Node<T> root;
    
    private static class Node<T> {
        T data;
        Node<T> left;
        Node<T> right;
        
        Node(T data) {
            this.data = data;
        }
    }
    
    public void insert(T data) {
        root = insert(root, data);
    }
    
    private Node<T> insert(Node<T> node, T data) {
        if (node == null) {
            return new Node<>(data);
        }
        
        if (data.compareTo(node.data) < 0) {
            node.left = insert(node.left, data);
        } else {
            node.right = insert(node.right, data);
        }
        
        return node;
    }
}
```

### 20. How do you implement the Observer pattern with inner classes?
```java
public class WeatherStation {
    private List<WeatherObserver> observers = new ArrayList<>();
    
    public void addObserver(WeatherObserver observer) {
        observers.add(observer);
    }
    
    public void notifyObservers(WeatherData data) {
        for (WeatherObserver observer : observers) {
            observer.update(data);
        }
    }
    
    interface WeatherObserver {
        void update(WeatherData data);
    }
}

// Usage
weatherStation.addObserver(new WeatherObserver() {
    @Override
    public void update(WeatherData data) {
        System.out.println("Weather updated: " + data);
    }
});
```

### 21. How do you access outer class members from nested inner classes?
```java
class Outer {
    private int value = 10;
    
    class Inner {
        private int innerValue = 20;
        
        class DeepInner {
            void display() {
                System.out.println(Outer.this.value); // Access outer-most
                System.out.println(Inner.this.innerValue); // Access immediate outer
            }
        }
    }
}
```

### 22. How do you handle generics with inner classes?
```java
public class Outer<T> {
    private T outerData;
    
    public class Inner<U> {
        private U innerData;
        
        public void display() {
            System.out.println("Outer: " + outerData);
            System.out.println("Inner: " + innerData);
        }
    }
    
    public Inner<String> createInner() {
        return new Inner<>();
    }
}
```

### 23. How do you implement the Strategy pattern with inner classes?
```java
public class SortContext {
    private SortStrategy strategy;
    
    public void setSortStrategy(SortStrategy strategy) {
        this.strategy = strategy;
    }
    
    public void sort(int[] array) {
        strategy.sort(array);
    }
    
    interface SortStrategy {
        void sort(int[] array);
    }
    
    public static class BubbleSortStrategy implements SortStrategy {
        @Override
        public void sort(int[] array) {
            // Bubble sort implementation
        }
    }
}
```

### 24. How do you create thread-safe inner classes?
```java
public class ThreadSafeOuter {
    private final Object lock = new Object();
    private int counter = 0;
    
    public class ThreadSafeInner {
        public void increment() {
            synchronized (lock) {
                counter++;
            }
        }
        
        public int getCounter() {
            synchronized (lock) {
                return counter;
            }
        }
    }
}
```

### 25. How do you implement the Command pattern with inner classes?
```java
public class TextEditor {
    private StringBuilder text = new StringBuilder();
    private Stack<Command> history = new Stack<>();
    
    public interface Command {
        void execute();
        void undo();
    }
    
    public class InsertCommand implements Command {
        private final String textToInsert;
        private final int position;
        
        public InsertCommand(String text, int position) {
            this.textToInsert = text;
            this.position = position;
        }
        
        @Override
        public void execute() {
            text.insert(position, textToInsert);
        }
        
        @Override
        public void undo() {
            text.delete(position, position + textToInsert.length());
        }
    }
    
    public void insert(String text, int position) {
        Command command = new InsertCommand(text, position);
        command.execute();
        history.push(command);
    }
}
```

## Performance Questions

### 26. What are the performance implications of inner classes?
**Memory Usage**:
- Non-static inner classes hold reference to outer instance
- Additional memory overhead for the reference
- Potential memory leaks if not managed properly

**Performance**:
- Access to outer members through generated methods
- Slightly slower access compared to direct access
- Static inner classes have better performance

**Optimization**:
- Use static inner classes when possible
- Avoid creating many anonymous instances
- Consider lambda expressions for single-method interfaces

### 27. How do inner classes affect garbage collection?
**GC Impact**:
- Non-static inner prevents outer from being GC'd
- Strong reference from inner to outer instance
- Potential memory leaks with long-lived inner instances

**Best Practices**:
- Use static inner classes when outer access not needed
- Clear references when no longer needed
- Use weak references for cache-like scenarios

### 28. What are the best practices for using inner classes?
**When to Use**:
- Helper classes only used by outer class
- Event handlers and callbacks
- Implementation of interfaces
- Data structures with node classes

**Best Practices**:
- Prefer static inner classes when possible
- Keep inner classes small and focused
- Use meaningful names for inner classes
- Consider lambda expressions for simple cases

### 29. How do inner classes compare to separate classes?
**Inner Classes**:
- Better encapsulation
- Access to outer members
- Logical grouping
- Tighter coupling

**Separate Classes**:
- Better reusability
- Looser coupling
- Easier testing
- Clearer responsibilities

### 30. What are the limitations of inner classes?
**Limitations**:
- Cannot have static members (except static nested)
- Cannot extend other inner classes
- Limited access to local variables
- Serialization complexity
- Cannot be instantiated from outside (non-static)

**Workarounds**:
- Use static nested classes when possible
- Pass data through constructor
- Use lambda expressions
- Create separate classes for complex logic

## Real-World Scenarios

### 31. How would you implement a custom collection with inner iterator?
```java
public class CustomStack<T> implements Iterable<T> {
    private Node<T> top;
    private int size;
    
    private static class Node<T> {
        T data;
        Node<T> next;
        
        Node(T data) {
            this.data = data;
        }
    }
    
    @Override
    public Iterator<T> iterator() {
        return new StackIterator();
    }
    
    private class StackIterator implements Iterator<T> {
        private Node<T> current = top;
        
        @Override
        public boolean hasNext() {
            return current != null;
        }
        
        @Override
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            T data = current.data;
            current = current.next;
            return data;
        }
    }
}
```

### 32. How would you implement a GUI event system with inner classes?
```java
public class Button {
    private List<ActionListener> listeners = new ArrayList<>();
    
    public void addActionListener(ActionListener listener) {
        listeners.add(listener);
    }
    
    public void click() {
        ActionEvent event = new ActionEvent(this);
        for (ActionListener listener : listeners) {
            listener.actionPerformed(event);
        }
    }
    
    public interface ActionListener {
        void actionPerformed(ActionEvent e);
    }
    
    public static class ActionEvent {
        private final Object source;
        
        public ActionEvent(Object source) {
            this.source = source;
        }
        
        public Object getSource() {
            return source;
        }
    }
}
```

### 33. How would you implement a data transfer object with inner classes?
```java
public class DataTransfer {
    private final Map<String, Object> data = new HashMap<>();
    
    public class Field<T> {
        private final String name;
        
        public Field(String name) {
            this.name = name;
        }
        
        public void set(T value) {
            data.put(name, value);
        }
        
        @SuppressWarnings("unchecked")
        public T get() {
            return (T) data.get(name);
        }
    }
    
    public Field<String> stringField(String name) {
        return new Field<>(name);
    }
    
    public Field<Integer> intField(String name) {
        return new Field<>(name);
    }
}
```

### 34. How would you implement a fluent API with inner classes?
```java
public class QueryBuilder {
    private final StringBuilder query = new StringBuilder();
    
    public class SelectBuilder {
        public SelectBuilder(String... columns) {
            query.append("SELECT ");
            query.append(String.join(", ", columns));
        }
        
        public FromBuilder from(String table) {
            query.append(" FROM ").append(table);
            return new FromBuilder();
        }
    }
    
    public class FromBuilder {
        public WhereBuilder where(String condition) {
            query.append(" WHERE ").append(condition);
            return new WhereBuilder();
        }
    }
    
    public class WhereBuilder {
        public OrderByBuilder orderBy(String column) {
            query.append(" ORDER BY ").append(column);
            return new OrderByBuilder();
        }
        
        public String build() {
            return query.toString();
        }
    }
    
    public class OrderByBuilder {
        public String build() {
            return query.toString();
        }
    }
    
    public SelectBuilder select(String... columns) {
        return new SelectBuilder(columns);
    }
}
```

### 35. How would you implement a type-safe builder with inner classes?
```java
public class TypeSafeBuilder {
    private String name;
    private int age;
    private String email;
    
    public interface NameSetter<T> {
        T name(String name);
    }
    
    public interface AgeSetter<T> {
        T age(int age);
    }
    
    public interface EmailSetter<T> {
        T email(String email);
    }
    
    public interface BuildStep {
        Person build();
    }
    
    public static class Builder implements 
            NameSetter<AgeSetter<EmailSetter<BuildStep>>>,
            AgeSetter<EmailSetter<BuildStep>>,
            EmailSetter<BuildStep>,
            BuildStep {
        
        @Override
        public AgeSetter<EmailSetter<BuildStep>> name(String name) {
            this.name = name;
            return this;
        }
        
        @Override
        public EmailSetter<BuildStep> age(int age) {
            this.age = age;
            return this;
        }
        
        @Override
        public BuildStep email(String email) {
            this.email = email;
            return this;
        }
        
        @Override
        public Person build() {
            return new Person(name, age, email);
        }
    }
}
```

## Summary

Inner classes are a powerful feature in Java that provide:
- **Encapsulation**: Helper classes are hidden from outside
- **Access Control**: Privileged access to outer class members
- **Code Organization**: Logical grouping of related classes
- **Flexibility**: Various types for different use cases
- **Pattern Implementation**: Essential for many design patterns

Key areas to master:
- **Types of Inner Classes**: Static, non-static, local, anonymous
- **Access Rules**: How inner classes access outer members
- **Instantiation**: Different patterns for different types
- **Best Practices**: When and how to use inner classes effectively
- **Performance**: Understanding memory and performance implications
- **Design Patterns**: Using inner classes in common patterns

Understanding inner classes is essential for:
- GUI programming
- Event handling
- Design pattern implementation
- Data structure creation
- Code organization
- API design

Mastering inner classes enables writing clean, organized, and maintainable Java code.
