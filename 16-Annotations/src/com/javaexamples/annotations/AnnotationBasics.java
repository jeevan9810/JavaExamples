/**
 * AnnotationBasics - Comprehensive demonstration of Java Annotations
 * 
 * This program demonstrates:
 * - Built-in annotations
 * - Custom annotation creation
 * - Annotation retention policies
 * - Annotation targets
 * - Default values
 * - Annotation inheritance
 * - Runtime annotation processing
 * - Compile-time annotation processing concepts
 */

import java.lang.annotation.*;
import java.lang.reflect.*;

public class AnnotationBasics {
    
    public static void main(String[] args) {
        System.out.println("=== Java Annotations ===\n");
        
        // Demonstrate built-in annotations
        demonstrateBuiltInAnnotations();
        
        // Demonstrate custom annotations
        demonstrateCustomAnnotations();
        
        // Demonstrate annotation processing
        demonstrateAnnotationProcessing();
        
        // Demonstrate annotation inheritance
        demonstrateAnnotationInheritance();
        
        // Demonstrate repeatable annotations
        demonstrateRepeatableAnnotations();
        
        // Demonstrate type annotations
        demonstrateTypeAnnotations();
        
        // Demonstrate annotation utilities
        demonstrateAnnotationUtilities();
        
        System.out.println("Annotation basics demonstration completed!");
    }
    
    // Demonstrate built-in annotations
    private static void demonstrateBuiltInAnnotations() {
        System.out.println("--- Built-in Annotations ---");
        
        // @Override
        OverriddenExample overridden = new OverriddenExample();
        overridden.display();
        
        // @Deprecated
        DeprecatedExample deprecated = new DeprecatedExample();
        deprecated.oldMethod();
        
        // @SuppressWarnings
        SuppressWarningsExample suppress = new SuppressWarningsExample();
        suppress.methodWithWarning();
        
        // @FunctionalInterface
        FunctionalInterfaceExample functional = new FunctionalInterfaceExample();
        functional.display();
        
        // @SafeVarargs
        SafeVarargsExample safeVarargs = new SafeVarargsExample();
        safe.varargsMethod("A", "B", "C");
        
        System.out.println();
    }
    
    // Demonstrate custom annotations
    private static void demonstrateCustomAnnotations() {
        System.out.println("--- Custom Annotations ---");
        
        // Create instances with custom annotations
        CustomAnnotatedClass custom = new CustomAnnotatedClass();
        
        // Process class-level annotations
        processClassAnnotations(custom.getClass());
        
        // Process method-level annotations
        processMethodAnnotations(custom.getClass());
        
        // Process field-level annotations
        processFieldAnnotations(custom.getClass());
        
        // Process parameter annotations
        processParameterAnnotations(custom.getClass());
        
        System.out.println();
    }
    
    // Demonstrate annotation processing
    private static void demonstrateAnnotationProcessing() {
        System.out.println("--- Annotation Processing ---");
        
        // Get all annotations
        Class<?> clazz = AnnotatedClass.class;
        Annotation[] annotations = clazz.getAnnotations();
        
        System.out.println("All annotations on " + clazz.getSimpleName() + ":");
        for (Annotation annotation : annotations) {
            System.out.println("  " + annotation);
        }
        
        // Get specific annotation
        if (clazz.isAnnotationPresent(MyAnnotation.class)) {
            MyAnnotation myAnnotation = clazz.getAnnotation(MyAnnotation.class);
            System.out.println("MyAnnotation values:");
            System.out.println("  value: " + myAnnotation.value());
            System.out.println("  number: " + myAnnotation.number());
            System.out.println("  array: " + java.util.Arrays.toString(myAnnotation.array()));
        }
        
        // Get declared annotations
        Annotation[] declaredAnnotations = clazz.getDeclaredAnnotations();
        System.out.println("Declared annotations count: " + declaredAnnotations.length);
        
        System.out.println();
    }
    
    // Demonstrate annotation inheritance
    private static void demonstrateAnnotationInheritance() {
        System.out.println("--- Annotation Inheritance ---");
        
        // Test inherited annotations
        ChildClass child = new ChildClass();
        
        // Check for inherited annotations
        boolean hasInherited = child.getClass().isAnnotationPresent(InheritedAnnotation.class);
        System.out.println("Child has InheritedAnnotation: " + hasInherited);
        
        boolean hasNonInherited = child.getClass().isAnnotationPresent(NonInheritedAnnotation.class);
        System.out.println("Child has NonInheritedAnnotation: " + hasNonInherited);
        
        // Get annotations from parent
        Class<?> parentClass = ParentClass.class;
        if (parentClass.isAnnotationPresent(InheritedAnnotation.class)) {
            InheritedAnnotation inherited = parentClass.getAnnotation(InheritedAnnotation.class);
            System.out.println("Parent InheritedAnnotation value: " + inherited.value());
        }
        
        System.out.println();
    }
    
    // Demonstrate repeatable annotations
    private static void demonstrateRepeatableAnnotations() {
        System.out.println("--- Repeatable Annotations ---");
        
        // Process repeatable annotations
        Class<?> clazz = RepeatableAnnotatedClass.class;
        
        // Get container annotation
        if (clazz.isAnnotationPresent(RepeatableAnnotations.class)) {
            RepeatableAnnotations container = clazz.getAnnotation(RepeatableAnnotations.class);
            System.out.println("Container annotation:");
            for (RepeatableAnnotation annotation : container.value()) {
                System.out.println("  " + annotation.value());
            }
        }
        
        // Get individual annotations
        RepeatableAnnotation[] annotations = clazz.getAnnotationsByType(RepeatableAnnotation.class);
        System.out.println("Individual annotations:");
        for (RepeatableAnnotation annotation : annotations) {
            System.out.println("  " + annotation.value());
        }
        
        System.out.println();
    }
    
    // Demonstrate type annotations
    private static void demonstrateTypeAnnotations() {
        System.out.println("--- Type Annotations ---");
        
        // Process type annotations
        TypeAnnotatedClass typeAnnotated = new TypeAnnotatedClass();
        
        // Get annotated types
        try {
            // Get method with type annotations
            Method method = TypeAnnotatedClass.class.getMethod("processList");
            AnnotatedType returnType = method.getAnnotatedReturnType();
            System.out.println("Return type annotations:");
            for (Annotation annotation : returnType.getAnnotations()) {
                System.out.println("  " + annotation);
            }
            
            // Get parameter types with annotations
            AnnotatedType[] parameterTypes = method.getAnnotatedParameterTypes();
            System.out.println("Parameter type annotations:");
            for (AnnotatedType paramType : parameterTypes) {
                for (Annotation annotation : paramType.getAnnotations()) {
                    System.out.println("  " + annotation);
                }
            }
            
        } catch (NoSuchMethodException e) {
            System.err.println("Method not found: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // Demonstrate annotation utilities
    private static void demonstrateAnnotationUtilities() {
        System.out.println("--- Annotation Utilities ---");
        
        // Utility methods for annotation processing
        Class<?> clazz = UtilityAnnotatedClass.class;
        
        // Check for multiple annotations
        boolean hasMyAnnotation = hasAnnotation(clazz, MyAnnotation.class);
        boolean hasOtherAnnotation = hasAnnotation(clazz, OtherAnnotation.class);
        
        System.out.println("Has MyAnnotation: " + hasMyAnnotation);
        System.out.println("Has OtherAnnotation: " + hasOtherAnnotation);
        
        // Get annotation values safely
        String myValue = getAnnotationValue(clazz, MyAnnotation.class, "value", "default");
        int myNumber = getAnnotationValue(clazz, MyAnnotation.class, "number", 0);
        
        System.out.println("MyAnnotation value: " + myValue);
        System.out.println("MyAnnotation number: " + myNumber);
        
        // Get all annotations of specific type
        java.util.List<MyAnnotation> myAnnotations = getAnnotations(clazz, MyAnnotation.class);
        System.out.println("All MyAnnotation instances: " + myAnnotations.size());
        
        System.out.println();
    }
    
    // Helper methods for annotation processing
    
    private static void processClassAnnotations(Class<?> clazz) {
        System.out.println("Class annotations for " + clazz.getSimpleName() + ":");
        Annotation[] annotations = clazz.getAnnotations();
        for (Annotation annotation : annotations) {
            System.out.println("  " + annotation);
        }
    }
    
    private static void processMethodAnnotations(Class<?> clazz) {
        System.out.println("Method annotations for " + clazz.getSimpleName() + ":");
        for (Method method : clazz.getDeclaredMethods()) {
            Annotation[] annotations = method.getAnnotations();
            if (annotations.length > 0) {
                System.out.println("  " + method.getName() + ":");
                for (Annotation annotation : annotations) {
                    System.out.println("    " + annotation);
                }
            }
        }
    }
    
    private static void processFieldAnnotations(Class<?> clazz) {
        System.out.println("Field annotations for " + clazz.getSimpleName() + ":");
        for (Field field : clazz.getDeclaredFields()) {
            Annotation[] annotations = field.getAnnotations();
            if (annotations.length > 0) {
                System.out.println("  " + field.getName() + ":");
                for (Annotation annotation : annotations) {
                    System.out.println("    " + annotation);
                }
            }
        }
    }
    
    private static void processParameterAnnotations(Class<?> clazz) {
        System.out.println("Parameter annotations for " + clazz.getSimpleName() + ":");
        for (Method method : clazz.getDeclaredMethods()) {
            Annotation[][] paramAnnotations = method.getParameterAnnotations();
            if (paramAnnotations.length > 0) {
                System.out.println("  " + method.getName() + ":");
                for (int i = 0; i < paramAnnotations.length; i++) {
                    if (paramAnnotations[i].length > 0) {
                        System.out.println("    Parameter " + i + ":");
                        for (Annotation annotation : paramAnnotations[i]) {
                            System.out.println("      " + annotation);
                        }
                    }
                }
            }
        }
    }
    
    // Utility methods for annotations
    
    public static boolean hasAnnotation(Class<?> clazz, Class<? extends Annotation> annotationClass) {
        return clazz.isAnnotationPresent(annotationClass);
    }
    
    @SuppressWarnings("unchecked")
    public static <T> T getAnnotationValue(Class<?> clazz, Class<? extends Annotation> annotationClass, 
                                        String fieldName, T defaultValue) {
        try {
            Annotation annotation = clazz.getAnnotation(annotationClass);
            if (annotation != null) {
                Method method = annotationClass.getMethod(fieldName);
                return (T) method.invoke(annotation);
            }
        } catch (Exception e) {
            // Return default value on error
        }
        return defaultValue;
    }
    
    public static <T extends Annotation> java.util.List<T> getAnnotations(Class<?> clazz, Class<T> annotationClass) {
        java.util.List<T> annotations = new java.util.ArrayList<>();
        T[] annotationArray = clazz.getAnnotationsByType(annotationClass);
        if (annotationArray != null) {
            for (T annotation : annotationArray) {
                annotations.add(annotation);
            }
        }
        return annotations;
    }
}

// Example classes for demonstrating annotations

// Built-in annotation examples
class OverriddenExample {
    @Override
    public String toString() {
        return "OverriddenExample";
    }
}

class DeprecatedExample {
    @Deprecated
    public void oldMethod() {
        System.out.println("This method is deprecated");
    }
}

class SuppressWarningsExample {
    @SuppressWarnings("unchecked")
    public void methodWithWarning() {
        java.util.List list = new java.util.ArrayList();
        // This would generate unchecked warning
    }
}

@FunctionalInterface
interface FunctionalInterfaceExample {
    void display();
}

class SafeVarargsExample {
    @SafeVarargs
    public void varargsMethod(String... args) {
        System.out.println("Arguments: " + java.util.Arrays.toString(args));
    }
}

// Custom annotations
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface MyAnnotation {
    String value() default "default value";
    int number() default 0;
    String[] array() default {};
}

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE, ElementType.METHOD, ElementType.FIELD})
@interface OtherAnnotation {
    String description() default "";
    int priority() default 0;
}

@MyAnnotation(value = "Custom annotated class", number = 42, array = {"A", "B", "C"})
@OtherAnnotation(description = "Class level annotation", priority = 1)
class CustomAnnotatedClass {
    
    @MyAnnotation(value = "Annotated field", number = 100)
    private String annotatedField;
    
    @OtherAnnotation(description = "Method annotation", priority = 2)
    @MyAnnotation(value = "Method level annotation")
    public void annotatedMethod(
        @MyAnnotation(value = "Parameter annotation") String param1,
        @OtherAnnotation(description = "Another parameter") int param2) {
        
        System.out.println("Method called with: " + param1 + ", " + param2);
    }
    
    public void normalMethod() {
        System.out.println("Normal method without annotations");
    }
}

// Annotation inheritance examples
@Inherited
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface InheritedAnnotation {
    String value() default "inherited";
}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface NonInheritedAnnotation {
    String value() default "non-inherited";
}

@InheritedAnnotation(value = "Parent annotation")
@NonInheritedAnnotation(value = "Parent non-inherited")
class ParentClass {
    // Parent implementation
}

class ChildClass extends ParentClass {
    // Child implementation
}

// Repeatable annotations
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@Repeatable(RepeatableAnnotations.class)
@interface RepeatableAnnotation {
    String value();
}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface RepeatableAnnotations {
    RepeatableAnnotation[] value();
}

@RepeatableAnnotation("First")
@RepeatableAnnotation("Second")
@RepeatableAnnotation("Third")
class RepeatableAnnotatedClass {
    // Implementation
}

// Type annotations
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE_USE, ElementType.TYPE_PARAMETER})
@interface TypeAnnotation {
    String value() default "";
}

class TypeAnnotatedClass {
    public List<@TypeAnnotation("String type") String> processList() {
        return java.util.Arrays.asList("A", "B", "C");
    }
    
    public void processArray(@TypeAnnotation("Array parameter") String[] array) {
        System.out.println("Processing array: " + java.util.Arrays.toString(array));
    }
}

// Utility annotated class
@MyAnnotation(value = "Utility class", number = 999)
@OtherAnnotation(description = "Utility annotation", priority = 10)
class UtilityAnnotatedClass {
    // Utility methods
}

// General annotated class for testing
@MyAnnotation(value = "Test class", number = 100, array = {"X", "Y", "Z"})
@OtherAnnotation(description = "Test description", priority = 5)
class AnnotatedClass {
    
    @MyAnnotation(value = "Test field", number = 200)
    private String testField;
    
    @OtherAnnotation(description = "Test method", priority = 3)
    public void testMethod() {
        System.out.println("Test method executed");
    }
}
