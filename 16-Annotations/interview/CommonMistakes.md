# Common Mistakes with Java Annotations

## 1. Not Specifying Retention Policy

### Mistake
```java
public @interface MyAnnotation {
    String value() default "default";
}
// No @Retention specified - defaults to CLASS
```

### Problem
Without `@Retention`, annotation defaults to `CLASS` policy and isn't available at runtime.

### Solution
```java
@Retention(RetentionPolicy.RUNTIME)
public @interface MyAnnotation {
    String value() default "default";
}
```

### Best Practice
Always specify retention policy, usually `RUNTIME` for runtime processing.

## 2. Not Specifying Target

### Mistake
```java
@Retention(RetentionPolicy.RUNTIME)
public @interface MyAnnotation {
    String value() default "default";
}
// No @Target specified - can be applied anywhere
```

### Problem
Without `@Target`, annotation can be applied to inappropriate elements.

### Solution
```java
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.METHOD, ElementType.FIELD})
public @interface MyAnnotation {
    String value() default "default";
}
```

### Best Practice
Always specify valid targets to prevent misuse.

## 3. Using Wrong Retention Policy

### Mistake
```java
@Retention(RetentionPolicy.SOURCE)  // Wrong for runtime access
@Target(ElementType.METHOD)
public @interface MyAnnotation {
    String value() default "default";
}

// Trying to access at runtime
MyAnnotation annotation = method.getAnnotation(MyAnnotation.class); // Always null
```

### Problem
`SOURCE` annotations are discarded during compilation and unavailable at runtime.

### Solution
```java
@Retention(RetentionPolicy.RUNTIME)  // Correct for runtime access
@Target(ElementType.METHOD)
public @interface MyAnnotation {
    String value() default "default";
}
```

### Best Practice
Choose appropriate retention policy based on when annotation is needed.

## 4. Not Handling Annotation Inheritance

### Mistake
```java
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface MyAnnotation {
    String value() default "default";
}

@MyAnnotation("Parent")
class Parent {}

class Child extends Parent {} // Assumes annotation is inherited
```

### Problem
Annotations are not inherited by default unless marked with `@Inherited`.

### Solution
```java
@Inherited  // Add this for inheritance
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface MyAnnotation {
    String value() default "default";
}
```

### Best Practice
Use `@Inherited` only for class-level annotations that should be inherited.

## 5. Incorrect Annotation Attribute Types

### Mistake
```java
public @interface MyAnnotation {
    List<String> values(); // Invalid - no generic arrays
    Map<String, Object> config(); // Invalid - no generic types
}
```

### Problem
Annotation attributes only support limited types: primitives, String, Class, enums, annotations, and arrays of these.

### Solution
```java
public @interface MyAnnotation {
    String[] values(); // Valid - array of strings
    String config(); // Valid - simple string
}
```

### Best Practice
Use only supported attribute types in annotations.

## 6. Not Providing Default Values

### Mistake
```java
public @interface MyAnnotation {
    String value(); // No default value
    int count(); // No default value
}

@MyAnnotation("test")  // Must specify all attributes
class MyClass {}
```

### Problem
All annotation attributes without defaults must be specified when using the annotation.

### Solution
```java
public @interface MyAnnotation {
    String value() default "default";
    int count() default 0;
}

@MyAnnotation("test")  // Only need to specify non-default values
class MyClass {}
```

### Best Practice
Provide sensible default values for optional attributes.

## 7. Using Annotations on Wrong Targets

### Mistake
```java
@Target(ElementType.METHOD)
public @interface MyAnnotation {
    String value() default "default";
}

@MyAnnotation("field")  // Wrong target
private String myField;
```

### Problem
Annotation applied to element type not specified in `@Target`.

### Solution
```java
@Target({ElementType.METHOD, ElementType.FIELD})  // Include both targets
public @interface MyAnnotation {
    String value() default "default";
}

@MyAnnotation("field")  // Now valid
private String myField;
```

### Best Practice
Ensure all intended targets are included in `@Target`.

## 8. Not Handling Null Annotations

### Mistake
```java
MyAnnotation annotation = clazz.getAnnotation(MyAnnotation.class);
String value = annotation.value(); // NullPointerException if annotation is null
```

### Problem
`getAnnotation()` returns null if annotation is not present.

### Solution
```java
MyAnnotation annotation = clazz.getAnnotation(MyAnnotation.class);
if (annotation != null) {
    String value = annotation.value();
}
```

### Best Practice
Always check for null when getting optional annotations.

## 9. Confusing getAnnotations() vs getDeclaredAnnotations()

### Mistake
```java
// Gets all annotations including inherited
Annotation[] annotations = clazz.getAnnotations();

// Expects only declared annotations
for (Annotation annotation : annotations) {
    if (annotation instanceof MyAnnotation) {
        // May not find declared-only annotations
    }
}
```

### Problem
`getAnnotations()` includes inherited annotations, `getDeclaredAnnotations()` doesn't.

### Solution
```java
// For only declared annotations
Annotation[] annotations = clazz.getDeclaredAnnotations();

// For all annotations including inherited
Annotation[] allAnnotations = clazz.getAnnotations();
```

### Best Practice
Use appropriate method based on whether inherited annotations should be included.

## 10. Not Using Repeatable Annotations Correctly

### Mistake
```java
public @interface MyAnnotation {
    String value();
}

// Trying to use multiple times
@MyAnnotation("first")
@MyAnnotation("second")  // Compilation error
class MyClass {}
```

### Problem
Same annotation cannot be applied multiple times without `@Repeatable`.

### Solution
```java
@Repeatable(MyAnnotations.class)
public @interface MyAnnotation {
    String value();
}

public @interface MyAnnotations {
    MyAnnotation[] value();
}

@MyAnnotation("first")
@MyAnnotation("second")  // Now valid
class MyClass {}
```

### Best Practice
Use `@Repeatable` for annotations that need to be applied multiple times.

## 11. Not Understanding Type Annotations

### Mistake
```java
// Incorrect syntax for type annotations
List<@NonNull String> list = new ArrayList<>(); // Syntax error
```

### Problem
Type annotations require proper syntax and compiler support.

### Solution
```java
// Correct syntax for type annotations
List<@NonNull String> list = new ArrayList<>();
// Or with proper imports
import java.lang.annotation.Target;
import java.lang.annotation.ElementType;

@Target(ElementType.TYPE_USE)
@Retention(RetentionPolicy.RUNTIME)
@interface NonNull {}
```

### Best Practice
Understand type annotation syntax and limitations.

## 12. Using Annotations with Enum Values

### Mistake
```java
public @interface MyAnnotation {
    Status status(); // Enum without default
}

enum Status { ACTIVE, INACTIVE }

@MyAnnotation  // Compilation error - missing required attribute
class MyClass {}
```

### Problem
Enum attributes without defaults must be specified.

### Solution
```java
public @interface MyAnnotation {
    Status status() default Status.ACTIVE;
}

@MyAnnotation  // Now valid - uses default
class MyClass {}
```

### Best Practice
Provide default values for enum attributes or require specification.

## 13. Not Handling Annotation Arrays

### Mistake
```java
public @interface MyAnnotation {
    String[] values();
}

@MyAnnotation({"A", "B", "C"})
class MyClass {}

// Processing incorrectly
String[] values = annotation.values(); // May be null
```

### Problem
Array attributes require null checking and proper handling.

### Solution
```java
public @interface MyAnnotation {
    String[] values() default {};
}

@MyAnnotation({"A", "B", "C"})
class MyClass {}

// Safe processing
String[] values = annotation.values();
if (values != null) {
    // Process array
}
```

### Best Practice
Always handle array attributes safely, provide default empty arrays.

## 14. Performance Issues with Annotation Processing

### Mistake
```java
// Expensive: Looking up annotations in loops
for (Object item : collection) {
    MyAnnotation annotation = item.getClass().getAnnotation(MyAnnotation.class);
    if (annotation != null) {
        // Process annotation
    }
}
```

### Problem
Repeated annotation lookups are expensive operations.

### Solution
```java
// Cache annotation lookups
Map<Class<?>, MyAnnotation> annotationCache = new HashMap<>();

MyAnnotation getAnnotation(Class<?> clazz) {
    return annotationCache.computeIfAbsent(clazz, 
        k -> k.getAnnotation(MyAnnotation.class));
}
```

### Best Practice
Cache annotation lookups for frequently accessed annotations.

## 15. Not Considering Annotation Processing Order

### Mistake
```java
// Assuming annotation processing order
@Annotation1
@Annotation2
class MyClass {
    // Assumes Annotation1 is processed before Annotation2
}
```

### Problem
Annotation processing order is not guaranteed by the Java specification.

### Solution
```java
// Use explicit ordering if needed
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface Order {
    int value() default 0;
}

@Order(1)
@Annotation1
@Order(2)
@Annotation2
class MyClass {}
```

### Best Practice
Don't rely on annotation order; use explicit ordering if needed.

## 16. Not Using Proper Naming Conventions

### Mistake
```java
public @interface myannotation {  // Wrong naming
    String value();
}

@myannotation("test")  // Inconsistent naming
class MyClass {}
```

### Problem
Inconsistent naming conventions make code harder to read.

### Solution
```java
public @interface MyAnnotation {  // Proper naming
    String value();
}

@MyAnnotation("test")  // Consistent naming
class MyClass {}
```

### Best Practice
Follow standard naming conventions: PascalCase for annotation types.

## 17. Not Documenting Annotations

### Mistake
```java
public @interface MyAnnotation {
    String value(); // No documentation
    int count(); // No documentation
}
```

### Problem
Undocumented annotations are difficult to understand and use correctly.

### Solution
```java
/**
 * Annotation for marking methods that require special processing.
 * 
 * @param value The description of the processing required
 * @param count The maximum number of times to process
 */
public @interface MyAnnotation {
    /**
     * Description of the processing required.
     */
    String value();
    
    /**
     * Maximum number of times to process.
     */
    int count() default 1;
}
```

### Best Practice
Always document annotations with clear Javadoc comments.

## 18. Not Handling Annotation Processor Errors

### Mistake
```java
@SupportedAnnotationTypes("com.example.MyAnnotation")
public class MyProcessor extends AbstractProcessor {
    @Override
    public boolean process(Set<? extends TypeElement> annotations, 
                        RoundEnvironment roundEnv) {
        // No error handling
        return true;
    }
}
```

### Problem
Annotation processors should handle errors gracefully and provide useful messages.

### Solution
```java
@SupportedAnnotationTypes("com.example.MyAnnotation")
public class MyProcessor extends AbstractProcessor {
    @Override
    public boolean process(Set<? extends TypeElement> annotations, 
                        RoundEnvironment roundEnv) {
        try {
            // Processing logic
            return true;
        } catch (Exception e) {
            processingEnv.getMessager().printMessage(
                Diagnostic.Kind.ERROR, 
                "Error processing annotations: " + e.getMessage()
            );
            return false;
        }
    }
}
```

### Best Practice
Handle errors gracefully and provide clear diagnostic messages.

## 19. Not Using Appropriate Annotation Types

### Mistake
```java
// Using runtime annotation for compile-time only processing
@Retention(RetentionPolicy.RUNTIME)
public @interface CompileTimeCheck {}

// Using source annotation for runtime processing
@Retention(RetentionPolicy.SOURCE)
public @interface RuntimeConfig {}
```

### Problem
Wrong retention policy leads to annotations being unavailable when needed.

### Solution
```java
// Source retention for compile-time processing
@Retention(RetentionPolicy.SOURCE)
public @interface CompileTimeCheck {}

// Runtime retention for runtime processing
@Retention(RetentionPolicy.RUNTIME)
public @interface RuntimeConfig {}
```

### Best Practice
Choose retention policy based on when annotation is actually needed.

## 20. Not Testing Annotations Properly

### Mistake
```java
// Not testing annotation presence
public void process(Object obj) {
    MyAnnotation annotation = obj.getClass().getAnnotation(MyAnnotation.class);
    // Assumes annotation is present
    String value = annotation.value();
}
```

### Problem
Code fails when annotation is not present.

### Solution
```java
// Test annotation presence
public void process(Object obj) {
    MyAnnotation annotation = obj.getClass().getAnnotation(MyAnnotation.class);
    if (annotation != null) {
        String value = annotation.value();
        // Process with annotation
    } else {
        // Handle missing annotation
    }
}
```

### Best Practice
Always test for annotation presence before use.

## Prevention Strategies

### Code Review Checklist
- [ ] Retention policy specified
- [ ] Target specified
- [ ] Default values provided for optional attributes
- [ ] Null checks for optional annotations
- [ ] Appropriate annotation types used
- [ ] Proper naming conventions followed
- [ ] Documentation provided
- [ ] Inheritance considered if needed
- [ ] Repeatable annotations used correctly
- [ ] Type annotations used properly
- [ ] Performance considerations addressed
- [ ] Error handling implemented
- [ ] Testing coverage adequate

### Testing Strategies
1. **Unit Testing**: Test annotation processing logic
2. **Integration Testing**: Test annotation with frameworks
3. **Runtime Testing**: Verify annotation availability
4. **Compile-time Testing**: Test annotation processors
5. **Performance Testing**: Measure annotation processing overhead

### Development Best Practices
1. **Documentation**: Document all annotations thoroughly
2. **Validation**: Validate annotation usage
3. **Caching**: Cache annotation lookups for performance
4. **Error Handling**: Handle missing/invalid annotations
5. **Testing**: Test all annotation scenarios

### Refactoring Guidelines
1. **Extract Common Patterns**: Create reusable annotation types
2. **Simplify Attributes**: Keep annotations simple
3. **Use Defaults**: Provide sensible default values
4. **Consistent Naming**: Follow naming conventions
5. **Proper Retention**: Choose appropriate retention policies

By avoiding these common mistakes and following best practices, you can create effective and maintainable Java annotations that enhance code clarity and functionality.
