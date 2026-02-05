# Java Annotations Interview Questions

## Basic Questions

### 1. What are annotations in Java?
Annotations are metadata that provide data about a program but are not part of the program itself. They can be applied to:
- Classes
- Methods
- Fields
- Parameters
- Packages
- Local variables

### 2. What is the syntax for creating custom annotations?
```java
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface MyAnnotation {
    String value() default "default";
    int number() default 0;
}
```

### 3. What are the built-in annotations in Java?
**Common built-in annotations**:
- `@Override` - Indicates method override
- `@Deprecated` - Marks deprecated elements
- `@SuppressWarnings` - Suppresses compiler warnings
- `@SafeVarargs` - Indicates safe varargs usage
- `@FunctionalInterface` - Marks functional interfaces
- `@Native` - Indicates native method
- `@Repeatable` - Allows repeatable annotations

### 4. What is the difference between @Override and @Deprecated?
**@Override**: Ensures method is actually overriding a superclass method
**@Deprecated**: Marks element as deprecated, generates compiler warnings

### 5. What are retention policies?
Retention policies determine how long annotations are retained:
- `SOURCE` - Retained only in source code, discarded by compiler
- `CLASS` - Retained in class file, not available at runtime
- `RUNTIME` - Retained in class file and available at runtime

## Intermediate Questions

### 6. What are annotation targets?
Targets specify where annotations can be applied:
```java
@Target({
    ElementType.TYPE,        // Classes, interfaces, enums
    ElementType.FIELD,       // Fields
    ElementType.METHOD,      // Methods
    ElementType.PARAMETER,   // Method parameters
    ElementType.CONSTRUCTOR,  // Constructors
    ElementType.LOCAL_VARIABLE, // Local variables
    ElementType.ANNOTATION_TYPE, // Annotation types
    ElementType.PACKAGE,     // Packages
    ElementType.TYPE_USE,    // Type uses
    ElementType.TYPE_PARAMETER // Type parameters
})
```

### 7. How do you access annotations at runtime?
```java
// Get all annotations
Annotation[] annotations = clazz.getAnnotations();

// Get specific annotation
MyAnnotation annotation = clazz.getAnnotation(MyAnnotation.class);

// Check if annotation is present
boolean hasAnnotation = clazz.isAnnotationPresent(MyAnnotation.class);

// Get annotations by type
MyAnnotation[] annotations = clazz.getAnnotationsByType(MyAnnotation.class);
```

### 8. What are default values in annotations?
Default values provide fallback when annotation attribute is not specified:
```java
public @interface MyAnnotation {
    String value() default "default value";
    int count() default 0;
    String[] tags() default {};
}
```

### 9. What are repeatable annotations?
Repeatable annotations allow multiple instances of the same annotation:
```java
@Repeatable(MyAnnotations.class)
public @interface MyAnnotation {
    String value();
}

public @interface MyAnnotations {
    MyAnnotation[] value();
}

// Usage
@MyAnnotation("First")
@MyAnnotation("Second")
class MyClass {}
```

### 10. What are type annotations?
Type annotations apply to types rather than declarations:
```java
List<@NonNull String> strings;
Map<@Key String, @Value Integer> map;
public void process(@NotNull String param) {}
```

## Advanced Questions

### 11. What are meta-annotations?
Meta-annotations are annotations that apply to other annotations:
- `@Retention` - Specifies retention policy
- `@Target` - Specifies valid targets
- `@Inherited` - Indicates annotation inheritance
- `@Documented` - Indicates inclusion in Javadoc
- `@Repeatable` - Allows repeatable annotations

### 12. How does annotation inheritance work?
Only annotations marked with `@Inherited` are inherited by subclasses:
```java
@Inherited
@Retention(RetentionPolicy.RUNTIME)
public @interface MyAnnotation {}

@MyAnnotation
class Parent {}

class Child extends Parent {} // Inherits MyAnnotation
```

### 13. What are annotation processors?
Annotation processors process annotations at compile time:
```java
@SupportedAnnotationTypes("com.example.MyAnnotation")
@SupportedSourceVersion(SourceVersion.RELEASE_8)
public class MyAnnotationProcessor extends AbstractProcessor {
    @Override
    public boolean process(Set<? extends TypeElement> annotations, 
                        RoundEnvironment roundEnv) {
        // Processing logic
        return true;
    }
}
```

### 14. How do you create compile-time annotations?
Compile-time annotations have `SOURCE` retention:
```java
@Retention(RetentionPolicy.SOURCE)
@Target(ElementType.METHOD)
public @interface CompileTimeCheck {}

// Used by annotation processor to generate compile-time checks
```

### 15. What is the difference between getAnnotations() and getDeclaredAnnotations()?
**getAnnotations()**: Returns all annotations including inherited ones
**getDeclaredAnnotations()**: Returns only annotations directly declared on the element

## Practical Questions

### 16. How would you implement dependency injection using annotations?
```java
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface Inject {}

public class Injector {
    public static void inject(Object target) {
        for (Field field : target.getClass().getDeclaredFields()) {
            if (field.isAnnotationPresent(Inject.class)) {
                field.setAccessible(true);
                Object dependency = createInstance(field.getType());
                field.set(target, dependency);
            }
        }
    }
}
```

### 17. How would you implement validation using annotations?
```java
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface NotNull {}

public class Validator {
    public static List<String> validate(Object obj) {
        List<String> errors = new ArrayList<>();
        for (Field field : obj.getClass().getDeclaredFields()) {
            if (field.isAnnotationPresent(NotNull.class)) {
                field.setAccessible(true);
                try {
                    if (field.get(obj) == null) {
                        errors.add(field.getName() + " cannot be null");
                    }
                } catch (Exception e) {
                    errors.add("Cannot access field: " + field.getName());
                }
            }
        }
        return errors;
    }
}
```

### 18. How would you implement AOP using annotations?
```java
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface Transactional {}

public class TransactionalProxy implements InvocationHandler {
    public Object createProxy(Object target) {
        return Proxy.newProxyInstance(
            target.getClass().getClassLoader(),
            target.getClass().getInterfaces(),
            this
        );
    }
    
    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        if (method.isAnnotationPresent(Transactional.class)) {
            // Begin transaction
            Object result = method.invoke(target, args);
            // Commit transaction
            return result;
        }
        return method.invoke(target, args);
    }
}
```

### 19. How would you implement configuration using annotations?
```java
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface Configuration {
    String name() default "";
    String version() default "1.0";
    boolean enabled() default true;
}

@Configuration(name = "MyApp", version = "2.0", enabled = true)
public class MyApp {
    // Application code
}

public class ConfigLoader {
    public static void load(Class<?> clazz) {
        Configuration config = clazz.getAnnotation(Configuration.class);
        if (config != null) {
            System.out.println("App: " + config.name());
            System.out.println("Version: " + config.version());
            System.out.println("Enabled: " + config.enabled());
        }
    }
}
```

### 20. How would you implement code generation using annotations?
```java
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.SOURCE)
public @interface GenerateGetter {}

@SupportedAnnotationTypes("GenerateGetter")
public class GetterGenerator extends AbstractProcessor {
    @Override
    public boolean process(Set<? extends TypeElement> annotations, 
                        RoundEnvironment roundEnv) {
        for (Element element : roundEnv.getElementsAnnotatedWith(GenerateGetter.class)) {
            generateGetterMethod((VariableElement) element);
        }
        return true;
    }
}
```

## Java 8+ Specific Questions

### 21. What are type annotations in Java 8?
Type annotations can be applied to any type use:
```java
List<@NonNull String> strings;
Map<@Key String, @Value Integer> map;
public void process(@NotNull String param) {}
```

### 22. What are repeatable annotations in Java 8?
Java 8 introduced `@Repeatable` meta-annotation:
```java
@Repeatable(Schedules.class)
public @interface Schedule {
    String day();
}

public @interface Schedules {
    Schedule[] value();
}

@Schedule(day = "Monday")
@Schedule(day = "Wednesday")
class Meeting {}
```

### 23. How do you use annotations with lambdas?
```java
@MyAnnotation
Runnable runnable = () -> System.out.println("Hello");

// Annotation applies to the field, not the lambda
@MyAnnotation
Supplier<String> supplier = () -> "Hello";
```

### 24. What are the new annotation types in Java 8?
New `ElementType` values:
- `TYPE_USE` - Annotations on type uses
- `TYPE_PARAMETER` - Annotations on type parameters

### 25. How do you handle annotations with generic types?
```java
public class MyClass<T> {
    @MyAnnotation
    private T field; // Annotation on field
    
    public void process(@MyAnnotation T param) {} // Annotation on parameter
}
```

## Design Pattern Questions

### 26. How would you implement the Builder pattern with annotations?
```java
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface BuilderPattern {}

@BuilderPattern
public class User {
    private String name;
    private int age;
    
    // Generated builder methods
    public static Builder builder() { return new Builder(); }
    
    public static class Builder {
        // Builder implementation
    }
}
```

### 27. How would you implement the Factory pattern with annotations?
```java
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface Factory {
    String value() default "";
}

@Factory("userFactory")
public class UserFactory {
    public static User create(String type) {
        // Factory logic
    }
}

public class FactoryRegistry {
    public static Object create(String factoryName) {
        // Scan for @Factory annotations
        // Instantiate appropriate factory
    }
}
```

### 28. How would you implement the Observer pattern with annotations?
```java
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface Observer {
    String event() default "";
}

public class EventManager {
    public static void notify(Object event, String eventType) {
        // Find methods with @Observer(eventType)
        // Invoke them
    }
}
```

### 29. How would you implement the Strategy pattern with annotations?
```java
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface Strategy {
    String name() default "";
}

@Strategy(name = "quickSort")
public class QuickSortStrategy implements SortStrategy {
    // Implementation
}

public class StrategyRegistry {
    public static SortStrategy getStrategy(String name) {
        // Scan for @Strategy annotations
        // Return appropriate strategy
    }
}
```

### 30. How would you implement the Template Method pattern with annotations?
```java
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface TemplateStep {
    int order() default 0;
}

public abstract class Template {
    public final void execute() {
        // Find methods with @TemplateStep
        // Execute in order
    }
}
```

## Performance and Best Practices

### 31. What is the performance impact of annotations?
- **Runtime annotations**: Minimal overhead when accessed
- **Compile-time annotations**: No runtime overhead
- **Reflection cost**: Annotation access requires reflection
- **Caching**: Cache annotation lookups for better performance

### 32. When should you use SOURCE retention?
Use `SOURCE` retention for:
- Compile-time checks
- Code generation
- Documentation generation
- Build-time processing

### 33. When should you use CLASS retention?
Use `CLASS` retention for:
- Bytecode manipulation
- Framework processing
- Tools that analyze class files
- When runtime access isn't needed

### 34. When should you use RUNTIME retention?
Use `RUNTIME` retention for:
- Runtime configuration
- Dependency injection
- AOP frameworks
- Validation frameworks

### 35. What are best practices for custom annotations?
- Use meaningful names
- Provide default values
- Document attributes clearly
- Choose appropriate retention policy
- Specify valid targets
- Consider inheritance requirements
- Keep annotations simple

## Real-World Scenarios

### 36. How would you implement a testing framework with annotations?
```java
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface Test {
    String expected() default "";
    int timeout() default 30;
}

public class TestRunner {
    public static void runTests(Class<?> testClass) {
        Object testInstance = testClass.newInstance();
        for (Method method : testClass.getDeclaredMethods()) {
            if (method.isAnnotationPresent(Test.class)) {
                runTest(testInstance, method);
            }
        }
    }
}
```

### 37. How would you implement a REST framework with annotations?
```java
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface GET {
    String value() default "";
}

@Target(ElementType.PARAMETER)
@Retention(RetentionPolicy.RUNTIME)
public @interface PathParam {
    String value() default "";
}

public class RestController {
    @GET("/users/{id}")
    public User getUser(@PathParam("id") String id) {
        // Implementation
    }
}
```

### 38. How would you implement a serialization framework with annotations?
```java
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface Serialize {
    String name() default "";
    boolean required() default true;
}

public class JsonSerializer {
    public static String toJson(Object obj) {
        // Process @Serialize annotations
        // Generate JSON
    }
}
```

### 39. How would you implement a logging framework with annotations?
```java
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface Log {
    LogLevel level() default LogLevel.INFO;
    String message() default "";
}

public class LoggingAspect {
    public Object logMethod(ProceedingJoinPoint joinPoint) throws Throwable {
        Method method = ((MethodSignature) joinPoint.getSignature()).getMethod();
        Log log = method.getAnnotation(Log.class);
        if (log != null) {
            // Log before/after method execution
        }
        return joinPoint.proceed();
    }
}
```

### 40. How would you implement a security framework with annotations?
```java
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface Secure {
    String[] roles() default {};
    boolean authenticate() default true;
}

public class SecurityInterceptor {
    public Object secureMethod(ProceedingJoinPoint joinPoint) throws Throwable {
        Method method = ((MethodSignature) joinPoint.getSignature()).getMethod();
        Secure secure = method.getAnnotation(Secure.class);
        if (secure != null) {
            // Check roles and authentication
            // Proceed if authorized
        }
        return joinPoint.proceed();
    }
}
```

## Summary

Java annotations provide powerful metadata capabilities for:
- **Code documentation**: Adding semantic information
- **Compile-time processing**: Code generation and validation
- **Runtime behavior**: Dependency injection, AOP, configuration
- **Framework development**: Building extensible systems

Key areas to master:
- Annotation syntax and creation
- Retention policies and targets
- Runtime annotation processing
- Compile-time annotation processing
- Meta-annotations and inheritance
- Integration with design patterns

Understanding annotations is essential for:
- Modern Java development
- Framework design and usage
- Code generation tools
- Configuration management
- AOP and dependency injection

Annotations enable cleaner, more maintainable code by separating concerns and providing declarative programming capabilities.
