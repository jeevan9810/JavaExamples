/**
 * AdvancedAnnotations - Advanced annotation concepts and patterns
 * 
 * This program demonstrates:
 * - Annotation processors
 * - Compile-time annotation processing
 * - Runtime annotation processing
 * - Custom annotation creation patterns
 * - Annotation inheritance and composition
 * - Meta-annotations
 * - Annotation-based dependency injection
 * - Annotation-based validation
 * - Annotation-based AOP
 */

import java.lang.annotation.*;
import java.lang.reflect.*;
import java.util.*;

public class AdvancedAnnotations {
    
    public static void main(String[] args) {
        System.out.println("=== Advanced Annotations ===\n");
        
        // Demonstrate annotation processors
        demonstrateAnnotationProcessors();
        
        // Demonstrate meta-annotations
        demonstrateMetaAnnotations();
        
        // Demonstrate annotation composition
        demonstrateAnnotationComposition();
        
        // Demonstrate annotation-based DI
        demonstrateDependencyInjection();
        
        // Demonstrate annotation-based validation
        demonstrateValidation();
        
        // Demonstrate annotation-based AOP
        demonstrateAspectOrientedProgramming();
        
        // Demonstrate annotation utilities
        demonstrateAdvancedUtilities();
        
        // Demonstrate annotation patterns
        demonstrateAnnotationPatterns();
        
        System.out.println("Advanced annotations demonstration completed!");
    }
    
    // Demonstrate annotation processors
    private static void demonstrateAnnotationProcessors() {
        System.out.println("--- Annotation Processors ---");
        
        // Runtime annotation processor
        AnnotationProcessor processor = new AnnotationProcessor();
        
        // Process annotated class
        ProcessedClass processed = new ProcessedClass();
        processor.process(processed.getClass());
        
        // Process methods
        processor.processMethods(processed.getClass());
        
        // Process fields
        processor.processFields(processed.getClass());
        
        // Custom processing logic
        Map<String, Object> metadata = processor.extractMetadata(processed.getClass());
        System.out.println("Extracted metadata: " + metadata);
        
        System.out.println();
    }
    
    // Demonstrate meta-annotations
    private static void demonstrateMetaAnnotations() {
        System.out.println("--- Meta-Annotations ---");
        
        // Get meta-annotations
        Class<?> clazz = MetaAnnotatedClass.class;
        
        // Get annotations on custom annotation
        MyAnnotation annotation = clazz.getAnnotation(MyAnnotation.class);
        if (annotation != null) {
            // Get meta-annotations on MyAnnotation
            Annotation[] metaAnnotations = MyAnnotation.class.getAnnotations();
            System.out.println("Meta-annotations on MyAnnotation:");
            for (Annotation metaAnnotation : metaAnnotations) {
                System.out.println("  " + metaAnnotation);
            }
        }
        
        // Get retention policy
        Retention retention = MyAnnotation.class.getAnnotation(Retention.class);
        if (retention != null) {
            System.out.println("Retention policy: " + retention.value());
        }
        
        // Get target types
        Target target = MyAnnotation.class.getAnnotation(Target.class);
        if (target != null) {
            System.out.println("Target types: " + Arrays.toString(target.value()));
        }
        
        // Get inherited annotation
        Inherited inherited = MyAnnotation.class.getAnnotation(Inherited.class);
        System.out.println("Is inherited: " + (inherited != null));
        
        System.out.println();
    }
    
    // Demonstrate annotation composition
    private static void demonstrateAnnotationComposition() {
        System.out.println("--- Annotation Composition ---");
        
        // Create composed annotation
        Class<?> clazz = ComposedAnnotatedClass.class;
        
        // Get composed annotation
        ComposedAnnotation composed = clazz.getAnnotation(ComposedAnnotation.class);
        if (composed != null) {
            System.out.println("Composed annotation:");
            System.out.println("  value: " + composed.value());
            System.out.println("  config: " + composed.config());
            System.out.println("  metadata: " + Arrays.toString(composed.metadata()));
        }
        
        // Get individual annotations from composition
        MyAnnotation myAnnotation = clazz.getAnnotation(MyAnnotation.class);
        OtherAnnotation otherAnnotation = clazz.getAnnotation(OtherAnnotation.class);
        
        System.out.println("Individual annotations from composition:");
        if (myAnnotation != null) {
            System.out.println("  MyAnnotation: " + myAnnotation.value());
        }
        if (otherAnnotation != null) {
            System.out.println("  OtherAnnotation: " + otherAnnotation.description());
        }
        
        System.out.println();
    }
    
    // Demonstrate annotation-based dependency injection
    private static void demonstrateDependencyInjection() {
        System.out.println("--- Dependency Injection ---");
        
        // Create injector
        AnnotationInjector injector = new AnnotationInjector();
        
        // Create service instance
        Service service = new Service();
        
        // Inject dependencies
        injector.inject(service);
        
        // Use injected service
        service.performOperation();
        
        // Verify injection
        System.out.println("Service has dependency: " + (service.getDependency() != null));
        System.out.println("Service has config: " + (service.getConfig() != null));
        
        System.out.println();
    }
    
    // Demonstrate annotation-based validation
    private static void demonstrateValidation() {
        System.out.println("--- Validation ---");
        
        // Create validator
        AnnotationValidator validator = new AnnotationValidator();
        
        // Create test objects
        ValidUser validUser = new ValidUser("John", "john@example.com", 25);
        InvalidUser invalidUser = new InvalidUser("", "invalid-email", 15);
        
        // Validate objects
        ValidationResult validResult = validator.validate(validUser);
        ValidationResult invalidResult = validator.validate(invalidUser);
        
        System.out.println("Valid user validation:");
        System.out.println("  Valid: " + validResult.isValid());
        System.out.println("  Errors: " + validResult.getErrors());
        
        System.out.println("Invalid user validation:");
        System.out.println("  Valid: " + invalidResult.isValid());
        System.out.println("  Errors: " + invalidResult.getErrors());
        
        System.out.println();
    }
    
    // Demonstrate annotation-based AOP
    private static void demonstrateAspectOrientedProgramming() {
        System.out.println("--- Aspect-Oriented Programming ---");
        
        // Create AOP processor
        AOPProcessor aopProcessor = new AOPProcessor();
        
        // Create target object
        TargetObject target = new TargetObject();
        
        // Create proxy
        TargetObject proxy = aopProcessor.createProxy(target);
        
        // Execute methods through proxy
        proxy.businessMethod();
        proxy.anotherBusinessMethod();
        
        System.out.println();
    }
    
    // Demonstrate advanced utilities
    private static void demonstrateAdvancedUtilities() {
        System.out.println("--- Advanced Utilities ---");
        
        // Annotation scanner
        AnnotationScanner scanner = new AnnotationScanner();
        
        // Scan package for annotations
        Set<Class<?>> annotatedClasses = scanner.scan("com.javaexamples.annotations", MyAnnotation.class);
        System.out.println("Classes with MyAnnotation: " + annotatedClasses.size());
        
        // Annotation hierarchy
        Map<Class<?>, Set<Class<?>>> annotationHierarchy = scanner.buildAnnotationHierarchy();
        System.out.println("Annotation hierarchy: " + annotationHierarchy);
        
        // Annotation registry
        AnnotationRegistry registry = new AnnotationRegistry();
        registry.register(MyAnnotation.class, new MyAnnotationProcessor());
        registry.register(OtherAnnotation.class, new OtherAnnotationProcessor());
        
        // Process with registry
        registry.process(AnnotatedClass.class);
        
        System.out.println();
    }
    
    // Demonstrate annotation patterns
    private static void demonstrateAnnotationPatterns() {
        System.out.println("--- Annotation Patterns ---");
        
        // Builder pattern with annotations
        AnnotatedBuilder builder = new AnnotatedBuilder();
        AnnotatedObject obj = builder
            .withValue("test")
            .withCount(42)
            .withEnabled(true)
            .build();
        
        System.out.println("Built object: " + obj);
        
        // Factory pattern with annotations
        AnnotatedFactory factory = new AnnotatedFactory();
        Object factoryObj = factory.create("Configurable");
        System.out.println("Factory object: " + factoryObj.getClass().getSimpleName());
        
        // Strategy pattern with annotations
        AnnotatedStrategy strategy = new AnnotatedStrategy();
        strategy.execute("Strategy1");
        
        // Observer pattern with annotations
        AnnotatedObserver observer = new AnnotatedObserver();
        observer.notify("Event occurred");
        
        System.out.println();
    }
}

// Advanced annotation classes

// Annotation processor
class AnnotationProcessor {
    
    public void process(Class<?> clazz) {
        System.out.println("Processing class: " + clazz.getSimpleName());
        
        // Process class-level annotations
        Annotation[] annotations = clazz.getAnnotations();
        for (Annotation annotation : annotations) {
            processAnnotation(annotation, clazz);
        }
    }
    
    public void processMethods(Class<?> clazz) {
        System.out.println("Processing methods of: " + clazz.getSimpleName());
        
        for (Method method : clazz.getDeclaredMethods()) {
            Annotation[] annotations = method.getAnnotations();
            if (annotations.length > 0) {
                System.out.println("  Method: " + method.getName());
                for (Annotation annotation : annotations) {
                    processAnnotation(annotation, method);
                }
            }
        }
    }
    
    public void processFields(Class<?> clazz) {
        System.out.println("Processing fields of: " + clazz.getSimpleName());
        
        for (Field field : clazz.getDeclaredFields()) {
            Annotation[] annotations = field.getAnnotations();
            if (annotations.length > 0) {
                System.out.println("  Field: " + field.getName());
                for (Annotation annotation : annotations) {
                    processAnnotation(annotation, field);
                }
            }
        }
    }
    
    public Map<String, Object> extractMetadata(Class<?> clazz) {
        Map<String, Object> metadata = new HashMap<>();
        
        // Extract from class annotations
        MyAnnotation classAnnotation = clazz.getAnnotation(MyAnnotation.class);
        if (classAnnotation != null) {
            metadata.put("classValue", classAnnotation.value());
            metadata.put("classNumber", classAnnotation.number());
        }
        
        // Extract from method annotations
        for (Method method : clazz.getDeclaredMethods()) {
            MyAnnotation methodAnnotation = method.getAnnotation(MyAnnotation.class);
            if (methodAnnotation != null) {
                metadata.put("method_" + method.getName(), methodAnnotation.value());
            }
        }
        
        return metadata;
    }
    
    private void processAnnotation(Annotation annotation, AnnotatedElement element) {
        System.out.println("    Processing: " + annotation);
        // Custom processing logic based on annotation type
    }
}

// Dependency injection container
class AnnotationInjector {
    
    public void inject(Object target) {
        Class<?> clazz = target.getClass();
        
        // Inject fields
        for (Field field : clazz.getDeclaredFields()) {
            if (field.isAnnotationPresent(Inject.class)) {
                injectField(target, field);
            }
        }
        
        // Inject methods
        for (Method method : clazz.getDeclaredMethods()) {
            if (method.isAnnotationPresent(Inject.class)) {
                injectMethod(target, method);
            }
        }
    }
    
    private void injectField(Object target, Field field) {
        try {
            field.setAccessible(true);
            Class<?> type = field.getType();
            Object dependency = createDependency(type);
            field.set(target, dependency);
            System.out.println("Injected field: " + field.getName() + " with " + type.getSimpleName());
        } catch (Exception e) {
            System.err.println("Failed to inject field: " + field.getName());
        }
    }
    
    private void injectMethod(Object target, Method method) {
        try {
            Class<?>[] paramTypes = method.getParameterTypes();
            if (paramTypes.length == 1) {
                Object dependency = createDependency(paramTypes[0]);
                method.invoke(target, dependency);
                System.out.println("Injected method: " + method.getName() + " with " + paramTypes[0].getSimpleName());
            }
        } catch (Exception e) {
            System.err.println("Failed to inject method: " + method.getName());
        }
    }
    
    private Object createDependency(Class<?> type) {
        // Simple dependency creation - in real world, use DI container
        if (type == Dependency.class) {
            return new Dependency();
        } else if (type == Config.class) {
            return new Config("default-config");
        }
        return null;
    }
}

// Validation framework
class AnnotationValidator {
    
    public ValidationResult validate(Object target) {
        List<String> errors = new ArrayList<>();
        Class<?> clazz = target.getClass();
        
        // Validate fields
        for (Field field : clazz.getDeclaredFields()) {
            try {
                field.setAccessible(true);
                Object value = field.get(target);
                validateField(field, value, errors);
            } catch (Exception e) {
                errors.add("Cannot access field: " + field.getName());
            }
        }
        
        return new ValidationResult(errors.isEmpty(), errors);
    }
    
    private void validateField(Field field, Object value, List<String> errors) {
        // NotNull validation
        if (field.isAnnotationPresent(NotNull.class) && value == null) {
            errors.add(field.getName() + " cannot be null");
        }
        
        // Min validation
        if (field.isAnnotationPresent(Min.class) && value instanceof Number) {
            Min min = field.getAnnotation(Min.class);
            double numValue = ((Number) value).doubleValue();
            if (numValue < min.value()) {
                errors.add(field.getName() + " must be at least " + min.value());
            }
        }
        
        // Max validation
        if (field.isAnnotationPresent(Max.class) && value instanceof Number) {
            Max max = field.getAnnotation(Max.class);
            double numValue = ((Number) value).doubleValue();
            if (numValue > max.value()) {
                errors.add(field.getName() + " must be at most " + max.value());
            }
        }
        
        // Size validation
        if (field.isAnnotationPresent(Size.class) && value instanceof String) {
            Size size = field.getAnnotation(Size.class);
            int strLength = ((String) value).length();
            if (strLength < size.min() || strLength > size.max()) {
                errors.add(field.getName() + " length must be between " + 
                         size.min() + " and " + size.max());
            }
        }
    }
}

// AOP processor
class AOPProcessor implements InvocationHandler {
    
    private Object target;
    
    public <T> T createProxy(T target) {
        this.target = target;
        @SuppressWarnings("unchecked")
        T proxy = (T) Proxy.newProxyInstance(
            target.getClass().getClassLoader(),
            target.getClass().getInterfaces(),
            this
        );
        return proxy;
    }
    
    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        // Before advice
        if (method.isAnnotationPresent(Before.class)) {
            Before before = method.getAnnotation(Before.class);
            System.out.println("Before: " + before.value());
        }
        
        // Around advice
        if (method.isAnnotationPresent(Around.class)) {
            Around around = method.getAnnotation(Around.class);
            System.out.println("Around: " + around.value());
        }
        
        // Execute method
        long startTime = System.currentTimeMillis();
        Object result = method.invoke(target, args);
        long endTime = System.currentTimeMillis();
        
        // After advice
        if (method.isAnnotationPresent(After.class)) {
            After after = method.getAnnotation(After.class);
            System.out.println("After: " + after.value());
        }
        
        // Performance monitoring
        if (method.isAnnotationPresent(Monitor.class)) {
            System.out.println("Method " + method.getName() + " took " + 
                             (endTime - startTime) + "ms");
        }
        
        return result;
    }
}

// Annotation scanner
class AnnotationScanner {
    
    public Set<Class<?>> scan(String packageName, Class<? extends Annotation> annotationClass) {
        Set<Class<?>> annotatedClasses = new HashSet<>();
        
        // In real implementation, use reflection to scan package
        // For demo, return known classes
        try {
            Class<?> clazz = Class.forName(packageName + ".AnnotatedClass");
            if (clazz.isAnnotationPresent(annotationClass)) {
                annotatedClasses.add(clazz);
            }
        } catch (ClassNotFoundException e) {
            // Handle exception
        }
        
        return annotatedClasses;
    }
    
    public Map<Class<?>, Set<Class<?>>> buildAnnotationHierarchy() {
        Map<Class<?>, Set<Class<?>>> hierarchy = new HashMap<>();
        
        // Build hierarchy of annotation relationships
        // Simplified for demo
        hierarchy.put(MyAnnotation.class, new HashSet<>());
        hierarchy.put(OtherAnnotation.class, new HashSet<>());
        
        return hierarchy;
    }
}

// Annotation registry
class AnnotationRegistry {
    private Map<Class<? extends Annotation>, AnnotationProcessor> processors = new HashMap<>();
    
    public void register(Class<? extends Annotation> annotationClass, AnnotationProcessor processor) {
        processors.put(annotationClass, processor);
    }
    
    public void process(Class<?> clazz) {
        for (Map.Entry<Class<? extends Annotation>, AnnotationProcessor> entry : processors.entrySet()) {
            if (clazz.isAnnotationPresent(entry.getKey())) {
                entry.getValue().process(clazz);
            }
        }
    }
}

// Validation result
class ValidationResult {
    private final boolean valid;
    private final List<String> errors;
    
    public ValidationResult(boolean valid, List<String> errors) {
        this.valid = valid;
        this.errors = errors;
    }
    
    public boolean isValid() { return valid; }
    public List<String> getErrors() { return errors; }
}

// Advanced annotations

// Composed annotation
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface ComposedAnnotation {
    String value() default "";
    String config() default "";
    String[] metadata() default {};
}

// Dependency injection annotations
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.FIELD, ElementType.METHOD})
@interface Inject {
    String value() default "";
}

// Validation annotations
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface NotNull {}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface Min {
    double value();
}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface Max {
    double value();
}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface Size {
    int min() default 0;
    int max() default Integer.MAX_VALUE;
}

// AOP annotations
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface Before {
    String value() default "";
}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface After {
    String value() default "";
}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface Around {
    String value() default "";
}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface Monitor {
    String value() default "";
}

// Test classes for advanced annotations

@MyAnnotation(value = "Processed class")
class ProcessedClass {
    
    @MyAnnotation(value = "Processed method")
    public void processedMethod() {
        System.out.println("Processed method executed");
    }
    
    @MyAnnotation(value = "Processed field")
    private String processedField;
}

@ComposedAnnotation(value = "Composed", config = "test", metadata = {"meta1", "meta2"})
class ComposedAnnotatedClass {
    // Implementation
}

// Dependency injection test classes
class Service {
    @Inject
    private Dependency dependency;
    
    @Inject
    private Config config;
    
    public void performOperation() {
        System.out.println("Service operation with dependency: " + dependency);
        System.out.println("Service operation with config: " + config);
    }
    
    public Dependency getDependency() { return dependency; }
    public Config getConfig() { return config; }
}

class Dependency {
    @Override
    public String toString() {
        return "Dependency instance";
    }
}

class Config {
    private String name;
    
    public Config(String name) {
        this.name = name;
    }
    
    @Override
    public String toString() {
        return "Config: " + name;
    }
}

// Validation test classes
class ValidUser {
    @NotNull
    @Size(min = 2, max = 50)
    private String name;
    
    @NotNull
    @Size(min = 5, max = 100)
    private String email;
    
    @Min(18)
    @Max(120)
    private int age;
    
    public ValidUser(String name, String email, int age) {
        this.name = name;
        this.email = email;
        this.age = age;
    }
}

class InvalidUser {
    @NotNull
    @Size(min = 2, max = 50)
    private String name;
    
    @NotNull
    @Size(min = 5, max = 100)
    private String email;
    
    @Min(18)
    @Max(120)
    private int age;
    
    public InvalidUser(String name, String email, int age) {
        this.name = name;
        this.email = email;
        this.age = age;
    }
}

// AOP test classes
class TargetObject {
    
    @Before("Before business method")
    @After("After business method")
    @Monitor("Performance monitoring")
    public void businessMethod() {
        System.out.println("Business method executed");
    }
    
    @Around("Around another method")
    public void anotherBusinessMethod() {
        System.out.println("Another business method executed");
    }
}

// Pattern test classes
class AnnotatedBuilder {
    
    @MyAnnotation(value = "Builder field")
    private String value;
    
    @MyAnnotation(value = "Builder count")
    private int count;
    
    @MyAnnotation(value = "Builder enabled")
    private boolean enabled;
    
    public AnnotatedBuilder withValue(String value) {
        this.value = value;
        return this;
    }
    
    public AnnotatedBuilder withCount(int count) {
        this.count = count;
        return this;
    }
    
    public AnnotatedBuilder withEnabled(boolean enabled) {
        this.enabled = enabled;
        return this;
    }
    
    public AnnotatedObject build() {
        return new AnnotatedObject(value, count, enabled);
    }
}

class AnnotatedObject {
    private final String value;
    private final int count;
    private final boolean enabled;
    
    public AnnotatedObject(String value, int count, boolean enabled) {
        this.value = value;
        this.count = count;
        this.enabled = enabled;
    }
    
    @Override
    public String toString() {
        return String.format("AnnotatedObject{value='%s', count=%d, enabled=%s}", 
                           value, count, enabled);
    }
}

class AnnotatedFactory {
    
    @MyAnnotation(value = "Factory method")
    public Object create(@MyAnnotation("Factory param") String type) {
        switch (type) {
            case "Configurable":
                return new ConfigurableObject();
            default:
                return new DefaultObject();
        }
    }
}

class ConfigurableObject {}
class DefaultObject {}

class AnnotatedStrategy {
    
    @MyAnnotation(value = "Strategy method")
    public void execute(@MyAnnotation("Strategy param") String strategy) {
        System.out.println("Executing strategy: " + strategy);
    }
}

class AnnotatedObserver {
    
    @MyAnnotation(value = "Observer method")
    public void notify(@MyAnnotation("Event param") String event) {
        System.out.println("Observer notified: " + event);
    }
}

// Meta-annotated class
@MyAnnotation(value = "Meta annotated class")
class MetaAnnotatedClass {
    // Implementation
}
