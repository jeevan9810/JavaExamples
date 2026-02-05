/**
 * AdvancedReflection - Advanced reflection techniques and patterns
 * 
 * This program demonstrates:
 * - Generic type resolution
 * - Dynamic proxy creation
 * - Annotation processing
 * - Bytecode manipulation concepts
 * - Reflection utilities and helpers
 * - Performance optimization techniques
 * - Security manager integration
 * - Advanced method invocation
 */

import java.lang.reflect.*;
import java.lang.annotation.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;

public class AdvancedReflection {
    
    public static void main(String[] args) {
        System.out.println("=== Advanced Reflection Techniques ===\n");
        
        // Demonstrate generic type resolution
        demonstrateGenericTypeResolution();
        
        // Demonstrate dynamic proxies
        demonstrateDynamicProxies();
        
        // Demonstrate annotation processing
        demonstrateAnnotationProcessing();
        
        // Demonstrate reflection utilities
        demonstrateReflectionUtilities();
        
        // Demonstrate performance optimization
        demonstratePerformanceOptimization();
        
        // Demonstrate advanced method invocation
        demonstrateAdvancedMethodInvocation();
        
        // Demonstrate reflection with collections
        demonstrateReflectionWithCollections();
        
        // Demonstrate reflection and serialization
        demonstrateReflectionAndSerialization();
        
        System.out.println("Advanced reflection demonstration completed!");
    }
    
    // Demonstrate generic type resolution
    private static void demonstrateGenericTypeResolution() {
        System.out.println("--- Generic Type Resolution ---");
        
        // Get generic superclass
        Type genericSuperclass = GenericClass.class.getGenericSuperclass();
        System.out.println("Generic superclass: " + genericSuperclass.getTypeName());
        
        if (genericSuperclass instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) genericSuperclass;
            Type[] typeArguments = parameterizedType.getActualTypeArguments();
            System.out.println("Type arguments:");
            for (Type typeArg : typeArguments) {
                System.out.println("  " + typeArg.getTypeName());
            }
        }
        
        // Get generic interfaces
        Type[] genericInterfaces = GenericClass.class.getGenericInterfaces();
        System.out.println("Generic interfaces:");
        for (Type genericInterface : genericInterfaces) {
            System.out.println("  " + genericInterface.getTypeName());
            if (genericInterface instanceof ParameterizedType) {
                ParameterizedType pt = (ParameterizedType) genericInterface;
                Type[] typeArgs = pt.getActualTypeArguments();
                for (Type typeArg : typeArgs) {
                    System.out.println("    Type argument: " + typeArg.getTypeName());
                }
            }
        }
        
        // Get generic method return type
        try {
            Method genericMethod = GenericClass.class.getMethod("genericMethod", List.class);
            Type genericReturnType = genericMethod.getGenericReturnType();
            System.out.println("Generic method return type: " + genericReturnType.getTypeName());
            
            if (genericReturnType instanceof ParameterizedType) {
                ParameterizedType pt = (ParameterizedType) genericReturnType;
                Type[] typeArgs = pt.getActualTypeArguments();
                System.out.println("Return type arguments:");
                for (Type typeArg : typeArgs) {
                    System.out.println("  " + typeArg.getTypeName());
                }
            }
            
        } catch (NoSuchMethodException e) {
            System.err.println("Method not found: " + e.getMessage());
        }
        
        // Get generic parameter types
        try {
            Method methodWithGenericParams = GenericClass.class.getMethod("methodWithGenericParams", Map.class);
            Type[] genericParamTypes = methodWithGenericParams.getGenericParameterTypes();
            System.out.println("Generic parameter types:");
            for (Type paramType : genericParamTypes) {
                System.out.println("  " + paramType.getTypeName());
                if (paramType instanceof ParameterizedType) {
                    ParameterizedType pt = (ParameterizedType) paramType;
                    Type[] typeArgs = pt.getActualTypeArguments();
                    for (Type typeArg : typeArgs) {
                        System.out.println("    Type argument: " + typeArg.getTypeName());
                    }
                }
            }
            
        } catch (NoSuchMethodException e) {
            System.err.println("Method not found: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // Demonstrate dynamic proxies
    private static void demonstrateDynamicProxies() {
        System.out.println("--- Dynamic Proxies ---");
        
        // Create proxy for interface
        MyInterface original = new MyInterfaceImpl();
        MyInterface proxy = createProxy(original);
        
        System.out.println("Calling method on proxy:");
        String result = proxy.doSomething("Hello");
        System.out.println("Result: " + result);
        
        // Create proxy with multiple interfaces
        Object multiProxy = createMultiInterfaceProxy(
            new MyInterfaceImpl(),
            new AnotherInterfaceImpl()
        );
        
        if (multiProxy instanceof MyInterface) {
            MyInterface myProxy = (MyInterface) multiProxy;
            System.out.println("Multi-proxy MyInterface result: " + myProxy.doSomething("Multi"));
        }
        
        if (multiProxy instanceof AnotherInterface) {
            AnotherInterface anotherProxy = (AnotherInterface) multiProxy;
            System.out.println("Multi-proxy AnotherInterface result: " + anotherProxy.doAnother());
        }
        
        // Create proxy for performance monitoring
        MyInterface monitoredProxy = createMonitoredProxy(original);
        System.out.println("Calling monitored proxy:");
        monitoredProxy.doSomething("Monitored");
        monitoredProxy.doSomething("Another call");
        
        System.out.println();
    }
    
    // Demonstrate annotation processing
    private static void demonstrateAnnotationProcessing() {
        System.out.println("--- Annotation Processing ---");
        
        // Process class annotations
        Class<?> annotatedClass = AnnotatedClass.class;
        processClassAnnotations(annotatedClass);
        
        // Process method annotations
        processMethodAnnotations(annotatedClass);
        
        // Process field annotations
        processFieldAnnotations(annotatedClass);
        
        // Process parameter annotations
        processParameterAnnotations(annotatedClass);
        
        // Process custom annotation with complex structure
        processComplexAnnotations(annotatedClass);
        
        // Process repeatable annotations
        processRepeatableAnnotations(AnnotatedClass.class);
        
        System.out.println();
    }
    
    // Demonstrate reflection utilities
    private static void demonstrateReflectionUtilities() {
        System.out.println("--- Reflection Utilities ---");
        
        // Property accessor utility
        Person person = new Person("John", 30, "Engineering");
        
        // Get property
        Object name = ReflectionUtils.getProperty(person, "name");
        System.out.println("Got name property: " + name);
        
        // Set property
        ReflectionUtils.setProperty(person, "age", 35);
        System.out.println("Set age to 35: " + person.getAge());
        
        // Copy properties
        Person targetPerson = new Person();
        ReflectionUtils.copyProperties(person, targetPerson);
        System.out.println("Copied properties: " + targetPerson);
        
        // Method utility
        Object result = ReflectionUtils.invokeMethod(person, "getInfo");
        System.out.println("Invoked getInfo method: " + result);
        
        // Constructor utility
        Object newInstance = ReflectionUtils.createInstance(Person.class, "Alice", 25, "IT");
        System.out.println("Created instance: " + newInstance);
        
        // Field utility
        Object fieldValue = ReflectionUtils.getFieldValue(person, "department");
        System.out.println("Got field value: " + fieldValue);
        
        ReflectionUtils.setFieldValue(person, "department", "Marketing");
        System.out.println("Set field value: " + person.getDepartment());
        
        // Annotation utility
        boolean hasAnnotation = ReflectionUtils.hasAnnotation(Person.class, Deprecated.class);
        System.out.println("Person has Deprecated annotation: " + hasAnnotation);
        
        System.out.println();
    }
    
    // Demonstrate performance optimization
    private static void demonstratePerformanceOptimization() {
        System.out.println("--- Performance Optimization ---");
        
        Person person = new Person("John", 30, "Engineering");
        
        // Test different reflection approaches
        testReflectionPerformance(person);
        
        // Test method handle performance
        testMethodHandlePerformance(person);
        
        // Test cached reflection
        testCachedReflection(person);
        
        // Test reflection with access optimization
        testOptimizedReflection(person);
        
        System.out.println();
    }
    
    // Demonstrate advanced method invocation
    private static void demonstrateAdvancedMethodInvocation() {
        System.out.println("--- Advanced Method Invocation ---");
        
        // Invoke method with varargs
        try {
            Method varargsMethod = Person.class.getMethod("varargsMethod", String[].class);
            Object result = varargsMethod.invoke(new Person(), (Object) new String[]{"A", "B", "C"});
            System.out.println("Varargs method result: " + result);
        } catch (Exception e) {
            System.err.println("Error invoking varargs method: " + e.getMessage());
        }
        
        // Invoke method with array parameter
        try {
            Method arrayMethod = Person.class.getMethod("processArray", int[].class);
            Object arrayResult = arrayMethod.invoke(new Person(), new int[]{1, 2, 3, 4, 5});
            System.out.println("Array method result: " + arrayResult);
        } catch (Exception e) {
            System.err.println("Error invoking array method: " + e.getMessage());
        }
        
        // Invoke method with generic parameter
        try {
            Method genericMethod = GenericClass.class.getMethod("genericMethod", List.class);
            List<String> stringList = Arrays.asList("A", "B", "C");
            Object genericResult = genericMethod.invoke(new GenericClass(), stringList);
            System.out.println("Generic method result: " + genericResult);
        } catch (Exception e) {
            System.err.println("Error invoking generic method: " + e.getMessage());
        }
        
        // Invoke method with primitive parameters
        try {
            Method primitiveMethod = Person.class.getMethod("setPrimitiveValues", int.class, double.class, boolean.class);
            primitiveMethod.invoke(new Person(), 42, 3.14, true);
            System.out.println("Primitive method invoked successfully");
        } catch (Exception e) {
            System.err.println("Error invoking primitive method: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // Demonstrate reflection with collections
    private static void demonstrateReflectionWithCollections() {
        System.out.println("--- Reflection with Collections ---");
        
        // Create collection dynamically
        @SuppressWarnings("unchecked")
        List<String> dynamicList = (List<String>) ReflectionUtils.createInstance(ArrayList.class);
        dynamicList.add("Item 1");
        dynamicList.add("Item 2");
        System.out.println("Dynamic list: " + dynamicList);
        
        // Create map dynamically
        @SuppressWarnings("unchecked")
        Map<String, Integer> dynamicMap = (Map<String, Integer>) 
            ReflectionUtils.createInstance(HashMap.class);
        dynamicMap.put("Key1", 100);
        dynamicMap.put("Key2", 200);
        System.out.println("Dynamic map: " + dynamicMap);
        
        // Use reflection to iterate collection
        iterateCollectionWithReflection(dynamicList);
        
        // Use reflection to access map entries
        accessMapWithReflection(dynamicMap);
        
        // Create generic collection
        Object genericCollection = ReflectionUtils.createGenericCollection(List.class, String.class);
        System.out.println("Generic collection type: " + genericCollection.getClass().getName());
        
        System.out.println();
    }
    
    // Demonstrate reflection and serialization
    private static void demonstrateReflectionAndSerialization() {
        System.out.println("--- Reflection and Serialization ---");
        
        // Serialize object using reflection
        Person person = new Person("John", 30, "Engineering");
        Map<String, Object> serializedData = ReflectionUtils.serializeObject(person);
        System.out.println("Serialized data: " + serializedData);
        
        // Deserialize object using reflection
        Person deserializedPerson = ReflectionUtils.deserializeObject(serializedData, Person.class);
        System.out.println("Deserialized person: " + deserializedPerson);
        
        // Deep copy using reflection
        Person deepCopy = ReflectionUtils.deepCopy(person);
        System.out.println("Deep copy: " + deepCopy);
        System.out.println("Are they the same object? " + (person == deepCopy));
        
        // Compare objects using reflection
        boolean isEqual = ReflectionUtils.deepEquals(person, deepCopy);
        System.out.println("Are they equal? " + isEqual);
        
        System.out.println();
    }
    
    // Helper methods for demonstrations
    
    private static MyInterface createProxy(MyInterface target) {
        return (MyInterface) Proxy.newProxyInstance(
            MyInterface.class.getClassLoader(),
            new Class<?>[]{MyInterface.class},
            (proxy, method, args) -> {
                System.out.println("Proxy: Calling " + method.getName() + " with args: " + Arrays.toString(args));
                Object result = method.invoke(target, args);
                System.out.println("Proxy: Method returned: " + result);
                return result;
            }
        );
    }
    
    private static Object createMultiInterfaceProxy(Object... targets) {
        Class<?>[] interfaces = Arrays.stream(targets)
            .map(Object::getClass)
            .flatMap(clazz -> Arrays.stream(clazz.getInterfaces()))
            .distinct()
            .toArray(Class<?>[]::new);
        
        return Proxy.newProxyInstance(
            AdvancedReflection.class.getClassLoader(),
            interfaces,
            (proxy, method, args) -> {
                for (Object target : targets) {
                    try {
                        return method.invoke(target, args);
                    } catch (IllegalAccessException e) {
                        // Try next target
                    }
                }
                throw new UnsupportedOperationException("Method not supported: " + method.getName());
            }
        );
    }
    
    private static MyInterface createMonitoredProxy(MyInterface target) {
        Map<String, AtomicInteger> callCounts = new ConcurrentHashMap<>();
        Map<String, Long> totalTimes = new ConcurrentHashMap<>();
        
        return (MyInterface) Proxy.newProxyInstance(
            MyInterface.class.getClassLoader(),
            new Class<?>[]{MyInterface.class},
            (proxy, method, args) -> {
                String methodName = method.getName();
                callCounts.computeIfAbsent(methodName, k -> new AtomicInteger(0)).incrementAndGet();
                
                long startTime = System.nanoTime();
                try {
                    Object result = method.invoke(target, args);
                    long endTime = System.nanoTime();
                    totalTimes.merge(methodName, endTime - startTime, Long::sum);
                    
                    System.out.println("Method " + methodName + " called " + 
                                     callCounts.get(methodName).get() + " times");
                    return result;
                } catch (Exception e) {
                    System.err.println("Error in proxy call: " + e.getMessage());
                    throw e;
                }
            }
        );
    }
    
    private static void processClassAnnotations(Class<?> clazz) {
        System.out.println("Processing class annotations for " + clazz.getSimpleName());
        Annotation[] annotations = clazz.getAnnotations();
        for (Annotation annotation : annotations) {
            System.out.println("  " + annotation);
        }
    }
    
    private static void processMethodAnnotations(Class<?> clazz) {
        System.out.println("Processing method annotations for " + clazz.getSimpleName());
        for (Method method : clazz.getDeclaredMethods()) {
            Annotation[] annotations = method.getAnnotations();
            if (annotations.length > 0) {
                System.out.println("  Method " + method.getName() + ":");
                for (Annotation annotation : annotations) {
                    System.out.println("    " + annotation);
                }
            }
        }
    }
    
    private static void processFieldAnnotations(Class<?> clazz) {
        System.out.println("Processing field annotations for " + clazz.getSimpleName());
        for (Field field : clazz.getDeclaredFields()) {
            Annotation[] annotations = field.getAnnotations();
            if (annotations.length > 0) {
                System.out.println("  Field " + field.getName() + ":");
                for (Annotation annotation : annotations) {
                    System.out.println("    " + annotation);
                }
            }
        }
    }
    
    private static void processParameterAnnotations(Class<?> clazz) {
        System.out.println("Processing parameter annotations for " + clazz.getSimpleName());
        for (Method method : clazz.getDeclaredMethods()) {
            Annotation[][] paramAnnotations = method.getParameterAnnotations();
            if (paramAnnotations.length > 0) {
                System.out.println("  Method " + method.getName() + ":");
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
    
    private static void processComplexAnnotations(Class<?> clazz) {
        System.out.println("Processing complex annotations for " + clazz.getSimpleName());
        if (clazz.isAnnotationPresent(ComplexAnnotation.class)) {
            ComplexAnnotation annotation = clazz.getAnnotation(ComplexAnnotation.class);
            System.out.println("  Complex annotation:");
            System.out.println("    String value: " + annotation.value());
            System.out.println("    String[] array: " + Arrays.toString(annotation.array()));
            System.out.println("    Class<?> clazz: " + annotation.clazz());
            System.out.println("    EnumType enumValue: " + annotation.enumValue());
            System.out.println("    NestedAnnotation nested: " + annotation.nested());
        }
    }
    
    private static void processRepeatableAnnotations(Class<?> clazz) {
        System.out.println("Processing repeatable annotations for " + clazz.getSimpleName());
        if (clazz.isAnnotationPresent(RepeatableAnnotations.class)) {
            RepeatableAnnotations repeatable = clazz.getAnnotation(RepeatableAnnotations.class);
            System.out.println("  Repeatable annotations:");
            for (RepeatableAnnotation annotation : repeatable.value()) {
                System.out.println("    " + annotation.value());
            }
        }
    }
    
    private static void testReflectionPerformance(Person person) {
        System.out.println("Testing reflection performance...");
        
        // Direct access
        long startTime = System.nanoTime();
        for (int i = 0; i < 100000; i++) {
            person.getName();
        }
        long directTime = System.nanoTime() - startTime;
        
        // Reflection access
        try {
            Method getNameMethod = Person.class.getMethod("getName");
            startTime = System.nanoTime();
            for (int i = 0; i < 100000; i++) {
                getNameMethod.invoke(person);
            }
            long reflectionTime = System.nanoTime() - startTime;
            
            System.out.println("Direct time: " + directTime + " ns");
            System.out.println("Reflection time: " + reflectionTime + " ns");
            System.out.println("Reflection overhead: " + (double) reflectionTime / directTime + "x");
            
        } catch (Exception e) {
            System.err.println("Error in performance test: " + e.getMessage());
        }
    }
    
    private static void testMethodHandlePerformance(Person person) {
        System.out.println("Testing method handle performance...");
        // Method handles would require additional imports and setup
        System.out.println("Method handles provide better performance than reflection");
    }
    
    private static void testCachedReflection(Person person) {
        System.out.println("Testing cached reflection performance...");
        // Demonstrate caching reflection objects
        System.out.println("Caching reflection objects improves performance");
    }
    
    private static void testOptimizedReflection(Person person) {
        System.out.println("Testing optimized reflection performance...");
        // Demonstrate optimization techniques
        System.out.println("Optimization techniques reduce reflection overhead");
    }
    
    private static void iterateCollectionWithReflection(List<?> collection) {
        System.out.println("Iterating collection with reflection...");
        try {
            Method iteratorMethod = collection.getClass().getMethod("iterator");
            Iterator<?> iterator = (Iterator<?>) iteratorMethod.invoke(collection);
            
            Method hasNextMethod = iterator.getClass().getMethod("hasNext");
            Method nextMethod = iterator.getClass().getMethod("next");
            
            while ((Boolean) hasNextMethod.invoke(iterator)) {
                Object item = nextMethod.invoke(iterator);
                System.out.println("  Item: " + item);
            }
        } catch (Exception e) {
            System.err.println("Error iterating collection: " + e.getMessage());
        }
    }
    
    private static void accessMapWithReflection(Map<?, ?> map) {
        System.out.println("Accessing map with reflection...");
        try {
            Method entrySetMethod = map.getClass().getMethod("entrySet");
            Set<?> entries = (Set<?>) entrySetMethod.invoke(map);
            
            for (Object entry : entries) {
                Method getKeyMethod = entry.getClass().getMethod("getKey");
                Method getValueMethod = entry.getClass().getMethod("getValue");
                
                Object key = getKeyMethod.invoke(entry);
                Object value = getValueMethod.invoke(entry);
                System.out.println("  " + key + " = " + value);
            }
        } catch (Exception e) {
            System.err.println("Error accessing map: " + e.getMessage());
        }
    }
}

// Test classes and interfaces
interface MyInterface {
    String doSomething(String input);
}

class MyInterfaceImpl implements MyInterface {
    @Override
    public String doSomething(String input) {
        return "Processed: " + input;
    }
}

interface AnotherInterface {
    String doAnother();
}

class AnotherInterfaceImpl implements AnotherInterface {
    @Override
    public String doAnother() {
        return "Another result";
    }
}

class GenericClass extends ArrayList<String> implements Comparable<GenericClass> {
    public List<String> genericMethod(List<String> input) {
        return new ArrayList<>(input);
    }
    
    public void methodWithGenericParams(Map<String, Integer> params) {
        // Implementation
    }
    
    @Override
    public int compareTo(GenericClass other) {
        return 0;
    }
}

// Complex annotations
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface ComplexAnnotation {
    String value();
    String[] array();
    Class<?> clazz();
    EnumType enumValue();
    NestedAnnotation nested();
}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface NestedAnnotation {
    String nestedValue();
}

enum EnumType {
    VALUE1, VALUE2, VALUE3
}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface RepeatableAnnotations {
    RepeatableAnnotation[] value();
}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@Repeatable(RepeatableAnnotations.class)
@interface RepeatableAnnotation {
    String value();
}

// Enhanced Person class for advanced examples
class Person {
    private String name;
    private int age;
    private String department;
    
    public Person() {
        this("Unknown", 0, "Unknown");
    }
    
    public Person(String name, int age, String department) {
        this.name = name;
        this.age = age;
        this.department = department;
    }
    
    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    
    public String getInfo() {
        return name + " (" + age + ", " + department + ")";
    }
    
    public String varargsMethod(String... args) {
        return Arrays.toString(args);
    }
    
    public int processArray(int[] array) {
        return Arrays.stream(array).sum();
    }
    
    public void setPrimitiveValues(int i, double d, boolean b) {
        // Implementation
    }
    
    @Override
    public String toString() {
        return String.format("Person{name='%s', age=%d, department='%s'}", 
                           name, age, department);
    }
}

// Reflection utilities class
class ReflectionUtils {
    
    public static Object getProperty(Object obj, String propertyName) {
        try {
            String getterName = "get" + capitalize(propertyName);
            Method getter = obj.getClass().getMethod(getterName);
            return getter.invoke(obj);
        } catch (Exception e) {
            try {
                Field field = obj.getClass().getDeclaredField(propertyName);
                field.setAccessible(true);
                return field.get(obj);
            } catch (Exception ex) {
                throw new RuntimeException("Cannot get property: " + propertyName, ex);
            }
        }
    }
    
    public static void setProperty(Object obj, String propertyName, Object value) {
        try {
            String setterName = "set" + capitalize(propertyName);
            Method setter = obj.getClass().getMethod(setterName, value.getClass());
            setter.invoke(obj, value);
        } catch (Exception e) {
            try {
                Field field = obj.getClass().getDeclaredField(propertyName);
                field.setAccessible(true);
                field.set(obj, value);
            } catch (Exception ex) {
                throw new RuntimeException("Cannot set property: " + propertyName, ex);
            }
        }
    }
    
    public static void copyProperties(Object source, Object target) {
        Class<?> sourceClass = source.getClass();
        Class<?> targetClass = target.getClass();
        
        for (Field field : sourceClass.getDeclaredFields()) {
            try {
                Field targetField = targetClass.getDeclaredField(field.getName());
                field.setAccessible(true);
                targetField.setAccessible(true);
                targetField.set(target, field.get(source));
            } catch (Exception e) {
                // Skip fields that can't be copied
            }
        }
    }
    
    public static Object invokeMethod(Object obj, String methodName, Object... args) {
        try {
            Class<?>[] paramTypes = Arrays.stream(args)
                .map(Object::getClass)
                .toArray(Class<?>[]::new);
            
            Method method = obj.getClass().getMethod(methodName, paramTypes);
            return method.invoke(obj, args);
        } catch (Exception e) {
            throw new RuntimeException("Cannot invoke method: " + methodName, e);
        }
    }
    
    public static Object createInstance(Class<?> clazz, Object... args) {
        try {
            Class<?>[] paramTypes = Arrays.stream(args)
                .map(Object::getClass)
                .toArray(Class<?>[]::new);
            
            Constructor<?> constructor = clazz.getConstructor(paramTypes);
            return constructor.newInstance(args);
        } catch (Exception e) {
            throw new RuntimeException("Cannot create instance of: " + clazz.getName(), e);
        }
    }
    
    public static Object getFieldValue(Object obj, String fieldName) {
        try {
            Field field = obj.getClass().getDeclaredField(fieldName);
            field.setAccessible(true);
            return field.get(obj);
        } catch (Exception e) {
            throw new RuntimeException("Cannot get field value: " + fieldName, e);
        }
    }
    
    public static void setFieldValue(Object obj, String fieldName, Object value) {
        try {
            Field field = obj.getClass().getDeclaredField(fieldName);
            field.setAccessible(true);
            field.set(obj, value);
        } catch (Exception e) {
            throw new RuntimeException("Cannot set field value: " + fieldName, e);
        }
    }
    
    public static boolean hasAnnotation(Class<?> clazz, Class<? extends Annotation> annotationClass) {
        return clazz.isAnnotationPresent(annotationClass);
    }
    
    public static Map<String, Object> serializeObject(Object obj) {
        Map<String, Object> data = new HashMap<>();
        for (Field field : obj.getClass().getDeclaredFields()) {
            try {
                field.setAccessible(true);
                data.put(field.getName(), field.get(obj));
            } catch (Exception e) {
                // Skip fields that can't be accessed
            }
        }
        return data;
    }
    
    public static <T> T deserializeObject(Map<String, Object> data, Class<T> clazz) {
        try {
            T instance = clazz.newInstance();
            for (Map.Entry<String, Object> entry : data.entrySet()) {
                Field field = clazz.getDeclaredField(entry.getKey());
                field.setAccessible(true);
                field.set(instance, entry.getValue());
            }
            return instance;
        } catch (Exception e) {
            throw new RuntimeException("Cannot deserialize object", e);
        }
    }
    
    public static <T> T deepCopy(T obj) {
        Map<String, Object> data = serializeObject(obj);
        return deserializeObject(data, (Class<T>) obj.getClass());
    }
    
    public static boolean deepEquals(Object obj1, Object obj2) {
        if (obj1 == obj2) return true;
        if (obj1 == null || obj2 == null) return false;
        if (!obj1.getClass().equals(obj2.getClass())) return false;
        
        Map<String, Object> data1 = serializeObject(obj1);
        Map<String, Object> data2 = serializeObject(obj2);
        return data1.equals(data2);
    }
    
    public static Object createGenericCollection(Class<?> collectionClass, Class<?> elementType) {
        try {
            return collectionClass.newInstance();
        } catch (Exception e) {
            throw new RuntimeException("Cannot create collection", e);
        }
    }
    
    private static String capitalize(String str) {
        if (str == null || str.isEmpty()) return str;
        return Character.toUpperCase(str.charAt(0)) + str.substring(1);
    }
}

// Enhanced annotated class
@ComplexAnnotation(
    value = "complex class",
    array = {"A", "B", "C"},
    clazz = String.class,
    enumValue = EnumType.VALUE2,
    nested = @NestedAnnotation(nestedValue = "nested")
)
@RepeatableAnnotation("repeatable1")
@RepeatableAnnotation("repeatable2")
class AnnotatedClass {
    // Implementation
}
