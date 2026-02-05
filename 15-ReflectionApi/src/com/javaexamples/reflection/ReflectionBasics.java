/**
 * ReflectionBasics - Comprehensive demonstration of Java Reflection API
 * 
 * This program demonstrates:
 * - Getting Class objects
 * - Inspecting class information
 * - Accessing fields, methods, and constructors
 * - Creating instances dynamically
 * - Invoking methods dynamically
 * - Working with annotations
 * - Security considerations
 * - Performance implications
 */

import java.lang.reflect.*;
import java.util.*;

public class ReflectionBasics {
    
    public static void main(String[] args) {
        System.out.println("=== Java Reflection API ===\n");
        
        // Demonstrate getting Class objects
        demonstrateGettingClassObjects();
        
        // Demonstrate class inspection
        demonstrateClassInspection();
        
        // Demonstrate field access
        demonstrateFieldAccess();
        
        // Demonstrate method access
        demonstrateMethodAccess();
        
        // Demonstrate constructor access
        demonstrateConstructorAccess();
        
        // Demonstrate dynamic instance creation
        demonstrateInstanceCreation();
        
        // Demonstrate method invocation
        demonstrateMethodInvocation();
        
        // Demonstrate array reflection
        demonstrateArrayReflection();
        
        // Demonstrate annotation reflection
        demonstrateAnnotationReflection();
        
        // Demonstrate security and performance
        demonstrateSecurityAndPerformance();
        
        System.out.println("Reflection API demonstration completed!");
    }
    
    // Demonstrate getting Class objects
    private static void demonstrateGettingClassObjects() {
        System.out.println("--- Getting Class Objects ---");
        
        try {
            // Method 1: Using .class syntax
            Class<?> stringClass = String.class;
            System.out.println("String.class: " + stringClass.getName());
            
            // Method 2: Using getClass() method
            String str = "Hello";
            Class<?> strClass = str.getClass();
            System.out.println("str.getClass(): " + strClass.getName());
            
            // Method 3: Using Class.forName()
            Class<?> forNameClass = Class.forName("java.util.ArrayList");
            System.out.println("Class.forName(): " + forNameClass.getName());
            
            // Method 4: Using wrapper TYPE field
            Class<?> intClass = Integer.TYPE;
            System.out.println("Integer.TYPE: " + intClass.getName());
            
            // Method 5: For arrays
            int[] intArray = new int[5];
            Class<?> arrayClass = intArray.getClass();
            System.out.println("Array class: " + arrayClass.getName());
            System.out.println("Array component type: " + arrayClass.getComponentType().getName());
            
        } catch (ClassNotFoundException e) {
            System.err.println("Class not found: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // Demonstrate class inspection
    private static void demonstrateClassInspection() {
        System.out.println("--- Class Inspection ---");
        
        Class<?> stringClass = String.class;
        
        // Basic class information
        System.out.println("Class name: " + stringClass.getName());
        System.out.println("Simple name: " + stringClass.getSimpleName());
        System.out.println("Canonical name: " + stringClass.getCanonicalName());
        System.out.println("Package: " + stringClass.getPackage().getName());
        System.out.println("Modifiers: " + Modifier.toString(stringClass.getModifiers()));
        System.out.println("Is interface: " + stringClass.isInterface());
        System.out.println("Is array: " + stringClass.isArray());
        System.out.println("Is primitive: " + stringClass.isPrimitive());
        System.out.println("Is enum: " + stringClass.isEnum());
        
        // Superclass and interfaces
        Class<?> superClass = stringClass.getSuperclass();
        System.out.println("Superclass: " + (superClass != null ? superClass.getName() : "None"));
        
        Class<?>[] interfaces = stringClass.getInterfaces();
        System.out.println("Implemented interfaces:");
        for (Class<?> iface : interfaces) {
            System.out.println("  " + iface.getName());
        }
        
        // Generic information
        Type genericSuperclass = stringClass.getGenericSuperclass();
        System.out.println("Generic superclass: " + genericSuperclass.getTypeName());
        
        Type[] genericInterfaces = stringClass.getGenericInterfaces();
        System.out.println("Generic interfaces:");
        for (Type type : genericInterfaces) {
            System.out.println("  " + type.getTypeName());
        }
        
        System.out.println();
    }
    
    // Demonstrate field access
    private static void demonstrateFieldAccess() {
        System.out.println("--- Field Access ---");
        
        Class<?> personClass = Person.class;
        
        // Get all fields (including private)
        Field[] allFields = personClass.getDeclaredFields();
        System.out.println("All declared fields:");
        for (Field field : allFields) {
            System.out.println("  " + Modifier.toString(field.getModifiers()) + " " + 
                             field.getType().getSimpleName() + " " + field.getName());
        }
        
        // Get public fields only
        Field[] publicFields = personClass.getFields();
        System.out.println("Public fields:");
        for (Field field : publicFields) {
            System.out.println("  " + field.getType().getSimpleName() + " " + field.getName());
        }
        
        // Access field values
        try {
            Person person = new Person("John", 30, "Engineering");
            
            // Access public field
            Field publicField = personClass.getField("publicField");
            Object publicValue = publicField.get(person);
            System.out.println("Public field value: " + publicValue);
            
            // Access private field
            Field privateField = personClass.getDeclaredField("name");
            privateField.setAccessible(true); // Override access control
            Object privateValue = privateField.get(person);
            System.out.println("Private field value: " + privateValue);
            
            // Modify field value
            privateField.set(person, "Jane");
            System.out.println("Modified private field: " + person.getName());
            
            // Access static field
            Field staticField = personClass.getDeclaredField("staticField");
            staticField.setAccessible(true);
            Object staticValue = staticField.get(null); // null for static fields
            System.out.println("Static field value: " + staticValue);
            
        } catch (Exception e) {
            System.err.println("Error accessing fields: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // Demonstrate method access
    private static void demonstrateMethodAccess() {
        System.out.println("--- Method Access ---");
        
        Class<?> personClass = Person.class;
        
        // Get all declared methods
        Method[] allMethods = personClass.getDeclaredMethods();
        System.out.println("All declared methods:");
        for (Method method : allMethods) {
            System.out.println("  " + Modifier.toString(method.getModifiers()) + " " + 
                             method.getReturnType().getSimpleName() + " " + method.getName() + 
                             getParameterTypes(method));
        }
        
        // Get public methods (including inherited)
        Method[] publicMethods = personClass.getMethods();
        System.out.println("Public methods (including inherited):");
        for (Method method : publicMethods) {
            System.out.println("  " + method.getReturnType().getSimpleName() + " " + 
                             method.getName() + getParameterTypes(method));
        }
        
        // Get specific method
        try {
            Method getNameMethod = personClass.getMethod("getName");
            System.out.println("Found getName method: " + getNameMethod);
            
            Method setNameMethod = personClass.getMethod("setName", String.class);
            System.out.println("Found setName method: " + setNameMethod);
            
            // Get method with multiple parameters
            Method setInfoMethod = personClass.getMethod("setInfo", String.class, int.class);
            System.out.println("Found setInfo method: " + setInfoMethod);
            
        } catch (NoSuchMethodException e) {
            System.err.println("Method not found: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // Demonstrate constructor access
    private static void demonstrateConstructorAccess() {
        System.out.println("--- Constructor Access ---");
        
        Class<?> personClass = Person.class;
        
        // Get all constructors
        Constructor<?>[] constructors = personClass.getDeclaredConstructors();
        System.out.println("All constructors:");
        for (Constructor<?> constructor : constructors) {
            System.out.println("  " + Modifier.toString(constructor.getModifiers()) + " " + 
                             constructor.getName() + getParameterTypes(constructor));
        }
        
        // Get specific constructor
        try {
            // Get no-arg constructor
            Constructor<?> defaultConstructor = personClass.getConstructor();
            System.out.println("Default constructor: " + defaultConstructor);
            
            // Get parameterized constructor
            Constructor<?> parameterizedConstructor = 
                personClass.getConstructor(String.class, int.class, String.class);
            System.out.println("Parameterized constructor: " + parameterizedConstructor);
            
            // Get private constructor
            Constructor<?> privateConstructor = 
                personClass.getDeclaredConstructor(String.class);
            System.out.println("Private constructor: " + privateConstructor);
            
        } catch (NoSuchMethodException e) {
            System.err.println("Constructor not found: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // Demonstrate dynamic instance creation
    private static void demonstrateInstanceCreation() {
        System.out.println("--- Dynamic Instance Creation ---");
        
        try {
            Class<?> personClass = Person.class;
            
            // Create instance using default constructor
            Constructor<?> defaultConstructor = personClass.getConstructor();
            Object person1 = defaultConstructor.newInstance();
            System.out.println("Created with default constructor: " + person1);
            
            // Create instance using parameterized constructor
            Constructor<?> parameterizedConstructor = 
                personClass.getConstructor(String.class, int.class, String.class);
            Object person2 = parameterizedConstructor.newInstance("Alice", 25, "IT");
            System.out.println("Created with parameterized constructor: " + person2);
            
            // Create instance using private constructor
            Constructor<?> privateConstructor = 
                personClass.getDeclaredConstructor(String.class);
            privateConstructor.setAccessible(true);
            Object person3 = privateConstructor.newInstance("Bob");
            System.out.println("Created with private constructor: " + person3);
            
            // Create instance using Class.newInstance() (deprecated)
            @SuppressWarnings("deprecation")
            Object person4 = personClass.newInstance();
            System.out.println("Created with Class.newInstance(): " + person4);
            
        } catch (Exception e) {
            System.err.println("Error creating instance: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // Demonstrate method invocation
    private static void demonstrateMethodInvocation() {
        System.out.println("--- Method Invocation ---");
        
        try {
            Person person = new Person("John", 30, "Engineering");
            Class<?> personClass = Person.class;
            
            // Invoke public method
            Method getNameMethod = personClass.getMethod("getName");
            Object name = getNameMethod.invoke(person);
            System.out.println("Invoked getName(): " + name);
            
            // Invoke method with parameters
            Method setNameMethod = personClass.getMethod("setName", String.class);
            setNameMethod.invoke(person, "Jane");
            System.out.println("After setName(): " + person.getName());
            
            // Invoke method with multiple parameters
            Method setInfoMethod = personClass.getMethod("setInfo", String.class, int.class);
            setInfoMethod.invoke(person, "Mike", 35);
            System.out.println("After setInfo(): " + person);
            
            // Invoke private method
            Method privateMethod = personClass.getDeclaredMethod("privateMethod");
            privateMethod.setAccessible(true);
            Object privateResult = privateMethod.invoke(person);
            System.out.println("Invoked private method: " + privateResult);
            
            // Invoke static method
            Method staticMethod = personClass.getMethod("staticMethod");
            Object staticResult = staticMethod.invoke(null); // null for static methods
            System.out.println("Invoked static method: " + staticResult);
            
            // Invoke method with varargs
            Method varargsMethod = personClass.getMethod("varargsMethod", String[].class);
            Object varargsResult = varargsMethod.invoke(person, (Object) new String[]{"A", "B", "C"});
            System.out.println("Invoked varargs method: " + varargsResult);
            
        } catch (Exception e) {
            System.err.println("Error invoking method: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // Demonstrate array reflection
    private static void demonstrateArrayReflection() {
        System.out.println("--- Array Reflection ---");
        
        // Create arrays dynamically
        int[] intArray = (int[]) Array.newInstance(int.class, 5);
        System.out.println("Created int array: " + Arrays.toString(intArray));
        
        String[] stringArray = (String[]) Array.newInstance(String.class, 3);
        System.out.println("Created String array: " + Arrays.toString(stringArray));
        
        // Set array elements
        for (int i = 0; i < 5; i++) {
            Array.set(intArray, i, i * 2);
        }
        System.out.println("Set int array: " + Arrays.toString(intArray));
        
        // Get array elements
        for (int i = 0; i < 3; i++) {
            Array.set(stringArray, i, "Item" + i);
        }
        System.out.println("Set String array: " + Arrays.toString(stringArray));
        
        // Get array length
        int intLength = Array.getLength(intArray);
        int stringLength = Array.getLength(stringArray);
        System.out.println("Int array length: " + intLength);
        System.out.println("String array length: " + stringLength);
        
        // Multi-dimensional arrays
        int[][] multiArray = (int[][]) Array.newInstance(int.class, 2, 3);
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                Array.set(Array.get(multiArray, i), j, i * 3 + j);
            }
        }
        System.out.println("Multi-dimensional array: " + Arrays.deepToString(multiArray));
        
        System.out.println();
    }
    
    // Demonstrate annotation reflection
    private static void demonstrateAnnotationReflection() {
        System.out.println("--- Annotation Reflection ---");
        
        Class<?> annotatedClass = AnnotatedClass.class;
        
        // Get class annotations
        Annotation[] classAnnotations = annotatedClass.getAnnotations();
        System.out.println("Class annotations:");
        for (Annotation annotation : classAnnotations) {
            System.out.println("  " + annotation);
        }
        
        // Get specific annotation
        if (annotatedClass.isAnnotationPresent(MyAnnotation.class)) {
            MyAnnotation classAnnotation = annotatedClass.getAnnotation(MyAnnotation.class);
            System.out.println("MyAnnotation value: " + classAnnotation.value());
            System.out.println("MyAnnotation number: " + classAnnotation.number());
        }
        
        // Get method annotations
        try {
            Method annotatedMethod = annotatedClass.getMethod("annotatedMethod");
            Annotation[] methodAnnotations = annotatedMethod.getAnnotations();
            System.out.println("Method annotations:");
            for (Annotation annotation : methodAnnotations) {
                System.out.println("  " + annotation);
            }
            
            if (annotatedMethod.isAnnotationPresent(MyAnnotation.class)) {
                MyAnnotation methodAnnotation = annotatedMethod.getAnnotation(MyAnnotation.class);
                System.out.println("Method annotation value: " + methodAnnotation.value());
            }
            
        } catch (NoSuchMethodException e) {
            System.err.println("Method not found: " + e.getMessage());
        }
        
        // Get field annotations
        try {
            Field annotatedField = annotatedClass.getDeclaredField("annotatedField");
            Annotation[] fieldAnnotations = annotatedField.getAnnotations();
            System.out.println("Field annotations:");
            for (Annotation annotation : fieldAnnotations) {
                System.out.println("  " + annotation);
            }
            
        } catch (NoSuchFieldException e) {
            System.err.println("Field not found: " + e.getMessage());
        }
        
        // Get parameter annotations
        try {
            Method methodWithParams = annotatedClass.getMethod("methodWithParams", String.class, int.class);
            Annotation[][] paramAnnotations = methodWithParams.getParameterAnnotations();
            System.out.println("Parameter annotations:");
            for (int i = 0; i < paramAnnotations.length; i++) {
                System.out.println("  Parameter " + i + ":");
                for (Annotation annotation : paramAnnotations[i]) {
                    System.out.println("    " + annotation);
                }
            }
            
        } catch (NoSuchMethodException e) {
            System.err.println("Method not found: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // Demonstrate security and performance
    private static void demonstrateSecurityAndPerformance() {
        System.out.println("--- Security and Performance ---");
        
        // Security manager
        System.out.println("Current security manager: " + System.getSecurityManager());
        
        // Performance comparison
        Person person = new Person("John", 30, "Engineering");
        
        // Direct access
        long startTime = System.nanoTime();
        for (int i = 0; i < 100000; i++) {
            String name = person.getName();
        }
        long directTime = System.nanoTime() - startTime;
        
        // Reflection access
        try {
            Method getNameMethod = Person.class.getMethod("getName");
            startTime = System.nanoTime();
            for (int i = 0; i < 100000; i++) {
                String name = (String) getNameMethod.invoke(person);
            }
            long reflectionTime = System.nanoTime() - startTime;
            
            System.out.println("Direct access time: " + directTime + " ns");
            System.out.println("Reflection access time: " + reflectionTime + " ns");
            System.out.println("Reflection overhead: " + (double) reflectionTime / directTime + "x");
            
        } catch (Exception e) {
            System.err.println("Error in performance test: " + e.getMessage());
        }
        
        // Access control
        try {
            Field privateField = Person.class.getDeclaredField("name");
            System.out.println("Private field accessible before: " + privateField.isAccessible());
            
            privateField.setAccessible(true);
            System.out.println("Private field accessible after: " + privateField.isAccessible());
            
            // Reset accessibility
            privateField.setAccessible(false);
            System.out.println("Private field accessible after reset: " + privateField.isAccessible());
            
        } catch (NoSuchFieldException e) {
            System.err.println("Field not found: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // Helper method to get parameter types
    private static String getParameterTypes(Executable executable) {
        Class<?>[] paramTypes = executable.getParameterTypes();
        StringBuilder sb = new StringBuilder("(");
        for (int i = 0; i < paramTypes.length; i++) {
            if (i > 0) sb.append(", ");
            sb.append(paramTypes[i].getSimpleName());
        }
        sb.append(")");
        return sb.toString();
    }
}

// Test classes for reflection
class Person {
    public String publicField = "public";
    private String name;
    private int age;
    private String department;
    private static String staticField = "static";
    
    public Person() {
        this("Unknown", 0, "Unknown");
    }
    
    public Person(String name, int age, String department) {
        this.name = name;
        this.age = age;
        this.department = department;
    }
    
    private Person(String name) {
        this.name = name;
        this.age = 0;
        this.department = "Unknown";
    }
    
    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    
    public void setInfo(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    private String privateMethod() {
        return "Private method result";
    }
    
    public static String staticMethod() {
        return "Static method result";
    }
    
    public String varargsMethod(String... args) {
        return Arrays.toString(args);
    }
    
    @Override
    public String toString() {
        return String.format("Person{name='%s', age=%d, department='%s'}", 
                           name, age, department);
    }
}

// Custom annotation
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE, ElementType.METHOD, ElementType.FIELD})
@interface MyAnnotation {
    String value() default "default";
    int number() default 0;
}

// Annotated class for testing
@MyAnnotation(value = "class annotation", number = 100)
class AnnotatedClass {
    @MyAnnotation(value = "field annotation", number = 200)
    private String annotatedField;
    
    @MyAnnotation(value = "method annotation", number = 300)
    public void annotatedMethod() {
        // Method implementation
    }
    
    public void methodWithParams(
        @MyAnnotation(value = "param 1", number = 400) String param1,
        @MyAnnotation(value = "param 2", number = 500) int param2) {
        // Method implementation
    }
}
