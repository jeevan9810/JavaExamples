# Reflection API Interview Questions

## Basic Questions

### 1. What is Java Reflection API?
Java Reflection API is a feature that allows examining or modifying the runtime behavior of applications running in the Java Virtual Machine. It enables:
- Dynamic class loading
- Runtime object inspection
- Method invocation at runtime
- Field access and modification
- Constructor invocation

### 2. How do you get a Class object?
There are several ways to get a Class object:
```java
// Using .class syntax
Class<?> stringClass = String.class;

// Using getClass() method
String str = "Hello";
Class<?> strClass = str.getClass();

// Using Class.forName()
Class<?> forNameClass = Class.forName("java.util.ArrayList");

// Using wrapper TYPE field
Class<?> intClass = Integer.TYPE;
```

### 3. What is the difference between getDeclaredFields() and getFields()?
**getDeclaredFields()**: Returns all fields declared in the class, including private ones
**getFields()**: Returns only public fields, including inherited ones

### 4. What is the difference between getDeclaredMethods() and getMethods()?
**getDeclaredMethods()**: Returns all methods declared in the class, including private ones
**getMethods()**: Returns all public methods, including inherited ones

### 5. How do you access private fields using reflection?
```java
Field privateField = obj.getClass().getDeclaredField("privateField");
privateField.setAccessible(true); // Override access control
Object value = privateField.get(obj);
```

## Intermediate Questions

### 6. What is a SecurityManager in reflection?
SecurityManager controls access to sensitive operations including reflection. It can prevent:
- Access to private members
- Class loading restrictions
- Method invocation restrictions

### 7. How do you create an instance using reflection?
```java
// Using default constructor
Object instance = clazz.newInstance(); // Deprecated in Java 9+

// Using getConstructor()
Constructor<?> constructor = clazz.getConstructor();
Object instance = constructor.newInstance();

// Using parameterized constructor
Constructor<?> constructor = clazz.getConstructor(String.class, int.class);
Object instance = constructor.newInstance("value", 42);
```

### 8. How do you invoke methods dynamically?
```java
Method method = obj.getClass().getMethod("methodName", paramTypes);
Object result = method.invoke(obj, args);
```

### 9. What is Method.invoke() and its parameters?
```java
Object invoke(Object obj, Object... args)
```
- **obj**: The object to invoke method on (null for static methods)
- **args**: Method arguments

### 10. How do you work with arrays using reflection?
```java
// Create array
int[] array = (int[]) Array.newInstance(int.class, 5);

// Set element
Array.set(array, 0, 10);

// Get element
int value = (int) Array.get(array, 0);

// Get length
int length = Array.getLength(array);
```

## Advanced Questions

### 11. What is dynamic proxy creation?
Dynamic proxies allow creating proxy classes at runtime:
```java
Object proxy = Proxy.newProxyInstance(
    classLoader,
    interfaces,
    invocationHandler
);
```

### 12. How do you handle generic types with reflection?
```java
// Get generic superclass
Type genericSuperclass = clazz.getGenericSuperclass();

// Get type arguments
if (genericSuperclass instanceof ParameterizedType) {
    ParameterizedType pt = (ParameterizedType) genericSuperclass;
    Type[] typeArgs = pt.getActualTypeArguments();
}
```

### 13. What is the difference between Class.newInstance() and Constructor.newInstance()?
**Class.newInstance()**: 
- Only works with no-arg constructor
- Throws undeclared exceptions
- Deprecated in Java 9+

**Constructor.newInstance()**:
- Works with any constructor
- Wraps exceptions in InvocationTargetException
- Recommended approach

### 14. How do you access annotations using reflection?
```java
// Get class annotations
Annotation[] annotations = clazz.getAnnotations();

// Get specific annotation
MyAnnotation annotation = clazz.getAnnotation(MyAnnotation.class);

// Check if annotation is present
boolean hasAnnotation = clazz.isAnnotationPresent(MyAnnotation.class);
```

### 15. What is the performance impact of reflection?
Reflection has significant performance overhead:
- Method invocation: 10-100x slower than direct calls
- Field access: 10-50x slower than direct access
- Object creation: 2-10x slower than direct creation

## Practical Questions

### 16. How do you implement a generic property setter using reflection?
```java
public static void setProperty(Object obj, String propertyName, Object value) {
    try {
        String setterName = "set" + capitalize(propertyName);
        Method setter = obj.getClass().getMethod(setterName, value.getClass());
        setter.invoke(obj, value);
    } catch (Exception e) {
        throw new RuntimeException("Cannot set property", e);
    }
}
```

### 17. How do you create a deep copy using reflection?
```java
public static <T> T deepCopy(T obj) {
    try {
        Class<?> clazz = obj.getClass();
        T copy = (T) clazz.newInstance();
        
        for (Field field : clazz.getDeclaredFields()) {
            field.setAccessible(true);
            Object value = field.get(obj);
            field.set(copy, value);
        }
        return copy;
    } catch (Exception e) {
        throw new RuntimeException("Cannot create deep copy", e);
    }
}
```

### 18. How do you implement object serialization using reflection?
```java
public static Map<String, Object> serialize(Object obj) {
    Map<String, Object> data = new HashMap<>();
    for (Field field : obj.getClass().getDeclaredFields()) {
        field.setAccessible(true);
        try {
            data.put(field.getName(), field.get(obj));
        } catch (Exception e) {
            // Handle access exceptions
        }
    }
    return data;
}
```

### 19. How do you implement dependency injection using reflection?
```java
public static void injectDependencies(Object target) {
    for (Field field : target.getClass().getDeclaredFields()) {
        if (field.isAnnotationPresent(Inject.class)) {
            field.setAccessible(true);
            Object dependency = createInstance(field.getType());
            field.set(target, dependency);
        }
    }
}
```

### 20. How do you create a plugin system using reflection?
```java
public interface Plugin {
    void execute();
}

public class PluginManager {
    public static List<Plugin> loadPlugins(String packageName) {
        List<Plugin> plugins = new ArrayList<>();
        Reflections reflections = new Reflections(packageName);
        Set<Class<? extends Plugin>> pluginClasses = reflections.getSubTypesOf(Plugin.class);
        
        for (Class<? extends Plugin> pluginClass : pluginClasses) {
            try {
                plugins.add(pluginClass.newInstance());
            } catch (Exception e) {
                // Handle instantiation errors
            }
        }
        return plugins;
    }
}
```

## Java 8+ Specific Questions

### 21. How does Java 8+ affect reflection?
- Introduction of default methods in interfaces
- Type annotations support
- Method parameter names availability
- Improved type resolution

### 22. What are Method Handles?
Method Handles provide a more efficient alternative to reflection:
```java
MethodHandles.Lookup lookup = MethodHandles.lookup();
MethodHandle handle = lookup.findVirtual(clazz, "methodName", methodType);
Object result = handle.invoke(obj, args);
```

### 23. How do you get method parameter names using reflection?
```java
Parameter[] parameters = method.getParameters();
for (Parameter parameter : parameters) {
    String name = parameter.getName();
    Class<?> type = parameter.getType();
}
```

### 24. What are Type Annotations?
Type annotations allow annotations on type uses:
```java
List<@NonNull String> strings;
Map<@Key String, @Value Integer> map;
```

### 25. How do you work with modules in Java 9+ reflection?
```java
// Get module
Module module = clazz.getModule();

// Check if module exports package
boolean exports = module.isExported(packageName);

// Access private methods in other modules
MethodHandles.Lookup lookup = MethodHandles.privateLookupIn(clazz, module);
```

## Security Questions

### 26. What security considerations apply to reflection?
- Access control bypass
- Private field access
- Method invocation restrictions
- Class loading security

### 27. How do you implement secure reflection?
```java
public class SecureReflection {
    private static final Set<String> ALLOWED_PACKAGES = Set.of("com.example");
    
    public static boolean isAllowed(Class<?> clazz) {
        return ALLOWED_PACKAGES.contains(clazz.getPackage().getName());
    }
    
    public static Object safeInvoke(Object obj, String methodName, Object... args) {
        if (!isAllowed(obj.getClass())) {
            throw new SecurityException("Reflection not allowed for this class");
        }
        // Proceed with invocation
    }
}
```

### 28. What is the impact of SecurityManager on reflection?
SecurityManager can:
- Deny access to private members
- Restrict class loading
- Control method invocation
- Prevent package access

### 29. How do you handle reflection exceptions?
```java
try {
    Method method = clazz.getMethod(methodName, paramTypes);
    return method.invoke(obj, args);
} catch (NoSuchMethodException e) {
    // Handle method not found
} catch (IllegalAccessException e) {
    // Handle access denied
} catch (InvocationTargetException e) {
    // Handle method execution exception
    throw e.getTargetException();
}
```

### 30. What are best practices for secure reflection?
- Validate input parameters
- Use SecurityManager
- Limit accessible packages
- Audit reflection usage
- Prefer alternatives when possible

## Performance Questions

### 31. How do you optimize reflection performance?
- Cache Method and Field objects
- Use Method Handles
- Minimize reflection calls
- Use setAccessible() once
- Consider code generation

### 32. What is the cost of reflection operations?
- Method lookup: Expensive
- Method invocation: Moderate
- Field access: Moderate
- Object creation: Low to moderate

### 33. How do you implement reflection caching?
```java
public class ReflectionCache {
    private final Map<String, Method> methodCache = new ConcurrentHashMap<>();
    
    public Method getMethod(Class<?> clazz, String methodName, Class<?>... paramTypes) {
        String key = clazz.getName() + "." + methodName + Arrays.toString(paramTypes);
        return methodCache.computeIfAbsent(key, k -> {
            try {
                return clazz.getMethod(methodName, paramTypes);
            } catch (NoSuchMethodException e) {
                throw new RuntimeException(e);
            }
        });
    }
}
```

### 34. When should you avoid reflection?
- Performance-critical code
- Simple object creation
- Static method calls
- Field access in loops
- Production code where alternatives exist

### 35. What are alternatives to reflection?
- Method Handles (Java 7+)
- Code generation (ASM, Byte Buddy)
- Interface-based design
- Configuration objects
- Service Provider Interface (SPI)

## Real-World Scenarios

### 36. How would you implement an ORM using reflection?
```java
public class SimpleORM {
    public static <T> List<T> query(Class<T> entityClass, String whereClause) {
        // Use reflection to map class to table
        // Use reflection to map fields to columns
        // Use reflection to construct objects from ResultSet
        return results;
    }
}
```

### 37. How would you implement JSON serialization using reflection?
```java
public class JsonSerializer {
    public static String toJson(Object obj) {
        Map<String, Object> map = new HashMap<>();
        for (Field field : obj.getClass().getDeclaredFields()) {
            field.setAccessible(true);
            try {
                map.put(field.getName(), field.get(obj));
            } catch (Exception e) {
                // Handle errors
            }
        }
        return convertMapToJson(map);
    }
}
```

### 38. How would you implement a testing framework using reflection?
```java
public class TestRunner {
    public static void runTests(Class<?> testClass) {
        Object testInstance = testClass.newInstance();
        
        for (Method method : testClass.getDeclaredMethods()) {
            if (method.isAnnotationPresent(Test.class)) {
                try {
                    method.invoke(testInstance);
                    System.out.println("PASSED: " + method.getName());
                } catch (Exception e) {
                    System.out.println("FAILED: " + method.getName());
                }
            }
        }
    }
}
```

### 39. How would you implement AOP using reflection?
```java
public class AOPProxy {
    public static <T> T createProxy(T target, Class<T> interfaceClass) {
        return (T) Proxy.newProxyInstance(
            interfaceClass.getClassLoader(),
            new Class<?>[]{interfaceClass},
            (proxy, method, args) -> {
                // Before advice
                Object result = method.invoke(target, args);
                // After advice
                return result;
            }
        );
    }
}
```

### 40. How would you implement a validation framework using reflection?
```java
public class Validator {
    public static List<String> validate(Object obj) {
        List<String> errors = new ArrayList<>();
        
        for (Field field : obj.getClass().getDeclaredFields()) {
            field.setAccessible(true);
            Object value = field.get(obj);
            
            if (field.isAnnotationPresent(NotNull.class) && value == null) {
                errors.add(field.getName() + " cannot be null");
            }
            
            if (field.isAnnotationPresent(Min.class)) {
                Min min = field.getAnnotation(Min.class);
                if (value instanceof Number && ((Number) value).doubleValue() < min.value()) {
                    errors.add(field.getName() + " must be at least " + min.value());
                }
            }
        }
        
        return errors;
    }
}
```

## Summary

Reflection API is a powerful but complex feature of Java that enables:
- Dynamic programming capabilities
- Framework and library development
- Runtime type inspection
- Flexible object manipulation

Key areas to master:
- Class object manipulation
- Field and method access
- Constructor invocation
- Annotation processing
- Performance optimization
- Security considerations
- Error handling

Understanding reflection is essential for:
- Framework development
- Testing frameworks
- ORM implementations
- Dependency injection
- AOP implementations
- Serialization frameworks

While powerful, reflection should be used judiciously due to performance and security implications.
