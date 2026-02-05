# Common Mistakes with Reflection API

## 1. Not Handling Security Exceptions

### Mistake
```java
Field privateField = obj.getClass().getDeclaredField("privateField");
Object value = privateField.get(obj); // IllegalAccessException
```

### Problem
Private fields are not accessible by default due to security restrictions.

### Solution
```java
Field privateField = obj.getClass().getDeclaredField("privateField");
privateField.setAccessible(true); // Override access control
Object value = privateField.get(obj);
```

### Best Practice
Always call `setAccessible(true)` for private members and handle security exceptions.

## 2. Not Caching Reflection Objects

### Mistake
```java
// Expensive: Looking up method every time
for (int i = 0; i < 10000; i++) {
    Method method = obj.getClass().getMethod("getName");
    String name = (String) method.invoke(obj);
}
```

### Problem
Method and Field lookup is expensive and should be cached.

### Solution
```java
// Cache the method
Method getNameMethod = obj.getClass().getMethod("getName");
for (int i = 0; i < 10000; i++) {
    String name = (String) getNameMethod.invoke(obj);
}
```

### Best Practice
Cache Method, Field, and Constructor objects for repeated use.

## 3. Using Deprecated Class.newInstance()

### Mistake
```java
Object instance = clazz.newInstance(); // Deprecated in Java 9+
```

### Problem
`Class.newInstance()` is deprecated and less safe than Constructor.newInstance().

### Solution
```java
Constructor<?> constructor = clazz.getConstructor();
Object instance = constructor.newInstance();
```

### Best Practice
Use `Constructor.newInstance()` instead of `Class.newInstance()`.

## 4. Not Handling InvocationTargetException

### Mistake
```java
try {
    method.invoke(obj, args);
} catch (Exception e) {
    // Loses the actual exception
}
```

### Problem
`InvocationTargetException` wraps the actual exception thrown by the method.

### Solution
```java
try {
    method.invoke(obj, args);
} catch (InvocationTargetException e) {
    Throwable actualException = e.getTargetException();
    // Handle the actual exception
}
```

### Best Practice
Always unwrap `InvocationTargetException` to get the real exception.

## 5. Confusing getFields() vs getDeclaredFields()

### Mistake
```java
// Won't find private fields
Field[] fields = obj.getClass().getFields();
for (Field field : fields) {
    // Only public fields, including inherited
}
```

### Problem
`getFields()` only returns public fields, not private ones.

### Solution
```java
// Gets all fields including private
Field[] fields = obj.getClass().getDeclaredFields();
for (Field field : fields) {
    field.setAccessible(true); // Required for private fields
}
```

### Best Practice
Use `getDeclaredFields()` for all fields, `getFields()` for public only.

## 6. Not Handling Array Types Correctly

### Mistake
```java
// Incorrect for primitive arrays
Class<?> arrayClass = array.getClass();
Object element = arrayClass.getComponentType().newInstance();
```

### Problem
Array component types require special handling, especially for primitives.

### Solution
```java
Class<?> arrayClass = array.getClass();
Class<?> componentType = arrayClass.getComponentType();
Object newArray = Array.newInstance(componentType, length);
```

### Best Practice
Use `Array.newInstance()` for creating arrays dynamically.

## 7. Not Handling Generic Types Properly

### Mistake
```java
// Loses generic type information
Class<?> listClass = ArrayList.class;
// Can't determine String from ArrayList<String>
```

### Problem
Generic type information is erased at runtime.

### Solution
```java
// Use getGenericSuperclass() or getGenericInterfaces()
Type genericSuperclass = clazz.getGenericSuperclass();
if (genericSuperclass instanceof ParameterizedType) {
    ParameterizedType pt = (ParameterizedType) genericSuperclass;
    Type[] typeArgs = pt.getActualTypeArguments();
}
```

### Best Practice
Use generic type reflection to preserve type information when possible.

## 8. Modifying Final Fields

### Mistake
```java
Field finalField = obj.getClass().getDeclaredField("FINAL_FIELD");
finalField.setAccessible(true);
finalField.set(obj, newValue); // May not work
```

### Problem
Final fields cannot be modified reliably across all JVM implementations.

### Solution
```java
// Avoid modifying final fields
// Use reflection only for reading final fields
Field finalField = obj.getClass().getDeclaredField("FINAL_FIELD");
finalField.setAccessible(true);
Object value = finalField.get(obj); // Read-only access
```

### Best Practice
Don't attempt to modify final fields using reflection.

## 9. Not Handling Varargs Correctly

### Mistake
```java
// Incorrect for varargs methods
Method varargsMethod = clazz.getMethod("varargsMethod", String[].class);
varargsMethod.invoke(obj, new String[]{"A", "B", "C"});
```

### Problem
Varargs require special handling when invoking via reflection.

### Solution
```java
Method varargsMethod = clazz.getMethod("varargsMethod", String[].class);
varargsMethod.invoke(obj, (Object) new String[]{"A", "B", "C"});
```

### Best Practice
Cast varargs array to Object when invoking varargs methods.

## 10. Not Checking Method Existence

### Mistake
```java
// Throws NoSuchMethodException
Method method = obj.getClass().getMethod("nonExistentMethod");
```

### Problem
Assuming methods exist without checking can cause runtime exceptions.

### Solution
```java
Method method = null;
try {
    method = obj.getClass().getMethod("methodName", paramTypes);
} catch (NoSuchMethodException e) {
    // Handle method not found
    return null;
}
```

### Best Practice
Always check for method existence and handle exceptions gracefully.

## 11. Not Handling Primitive Types

### Mistake
```java
// Incorrect for primitive parameters
Method method = clazz.getMethod("setPrimitive", Integer.class);
```

### Problem
Primitive types require special handling with wrapper TYPE fields.

### Solution
```java
Method method = clazz.getMethod("setPrimitive", int.class);
// or use wrapper TYPE field
Method method = clazz.getMethod("setPrimitive", Integer.TYPE);
```

### Best Practice
Use primitive class types (int.class) or TYPE fields for primitives.

## 12. Not Respecting Access Modifiers

### Mistake
```java
// Ignores access control
Field privateField = clazz.getDeclaredField("privateField");
Object value = privateField.get(obj); // IllegalAccessException
```

### Problem
Access control is enforced by default for security reasons.

### Solution
```java
Field privateField = clazz.getDeclaredField("privateField");
privateField.setAccessible(true); // Explicitly override
Object value = privateField.get(obj);
```

### Best Practice
Respect access control and only override when necessary.

## 13. Not Cleaning Up Accessible Flag

### Mistake
```java
Field field = clazz.getDeclaredField("privateField");
field.setAccessible(true); // Never reset
```

### Problem
Leaving fields accessible can cause security issues.

### Solution
```java
Field field = clazz.getDeclaredField("privateField");
boolean wasAccessible = field.isAccessible();
try {
    field.setAccessible(true);
    Object value = field.get(obj);
} finally {
    field.setAccessible(wasAccessible); // Reset original state
}
```

### Best Practice
Reset accessibility to original state after use.

## 14. Using Reflection for Simple Operations

### Mistake
```java
// Overkill for simple getter call
Method method = obj.getClass().getMethod("getName");
String name = (String) method.invoke(obj);
```

### Problem
Using reflection for operations that could be done directly.

### Solution
```java
// Direct call is much better
String name = obj.getName();
```

### Best Practice
Use reflection only when dynamic behavior is truly needed.

## 15. Not Handling Static Members Correctly

### Mistake
```java
// Incorrect for static fields
Field staticField = obj.getClass().getDeclaredField("staticField");
Object value = staticField.get(obj); // obj should be null
```

### Problem
Static fields don't belong to instances.

### Solution
```java
Field staticField = clazz.getDeclaredField("staticField");
staticField.setAccessible(true);
Object value = staticField.get(null); // null for static fields
```

### Best Practice
Use null as the object parameter for static members.

## 16. Not Considering Performance Impact

### Mistake
```java
// Using reflection in tight loops
for (Object item : collection) {
    Method method = item.getClass().getMethod("getValue");
    Object value = method.invoke(item);
}
```

### Problem
Reflection has significant performance overhead.

### Solution
```java
// Cache method or use interfaces
Method valueMethod = null;
for (Object item : collection) {
    if (valueMethod == null) {
        valueMethod = item.getClass().getMethod("getValue");
    }
    Object value = valueMethod.invoke(item);
}
```

### Best Practice
Minimize reflection use in performance-critical code.

## 17. Not Handling Annotation Inheritance

### Mistake
```java
// Won't find inherited annotations
Annotation[] annotations = clazz.getDeclaredAnnotations();
```

### Problem
`getDeclaredAnnotations()` doesn't include inherited annotations.

### Solution
```java
// Gets all annotations including inherited
Annotation[] annotations = clazz.getAnnotations();
```

### Best Practice
Use appropriate method for annotation discovery needs.

## 18. Not Handling Inner Classes

### Mistake
```java
// Won't work for inner classes
Class<?> innerClass = Class.forName("com.example.Outer$Inner");
```

### Problem
Inner classes have special naming and access requirements.

### Solution
```java
// Use proper inner class syntax
Class<?> innerClass = Class.forName("com.example.Outer$Inner");
// Or get from outer class
Class<?> innerClass = Outer.class.getDeclaredClass("Inner");
```

### Best Practice
Understand inner class naming and access patterns.

## 19. Not Handling Enum Types

### Mistake
```java
// Incorrect for enum fields
Field enumField = enumClass.getDeclaredField("enumField");
Object value = enumField.get(enumInstance);
```

### Problem
Enum fields require special handling.

### Solution
```java
// Use enum-specific methods
if (enumClass.isEnum()) {
    Object[] enumConstants = enumClass.getEnumConstants();
    // Work with enum constants
}
```

### Best Practice
Use enum-specific reflection methods for enum types.

## 20. Not Considering Module System (Java 9+)

### Mistake
```java
// May fail in Java 9+ with modules
Class<?> clazz = Class.forName("com.example.internal.Class");
```

### Problem
Module system restricts access to internal classes.

### Solution
```java
// Check module accessibility
Module module = clazz.getModule();
if (module.isExported(clazz.getPackage().getName())) {
    // Safe to access
} else {
    // Use addOpens or alternative approach
}
```

### Best Practice
Consider module restrictions in Java 9+ applications.

## Prevention Strategies

### Code Review Checklist
- [ ] Security exceptions handled properly
- [ ] Reflection objects cached when reused
- [ ] Modern APIs used instead of deprecated ones
- [ ] InvocationTargetException unwrapped correctly
- [ ] Appropriate methods used (getFields vs getDeclaredFields)
- [ ] Array types handled correctly
- [ ] Generic types considered appropriately
- [ ] Final fields not modified
- [ ] Varargs handled correctly
- [ ] Method existence checked before use
- [ ] Primitive types handled properly
- [ ] Access modifiers respected
- [ ] Accessibility flags reset properly
- [ ] Performance impact considered
- [ ] Static members handled correctly
- [ ] Annotation inheritance understood
- [ ] Inner classes handled properly
- [ ] Enum types handled correctly
- [ ] Module system considered (Java 9+)

### Testing Strategies
1. **Security Testing**: Test with SecurityManager enabled
2. **Performance Testing**: Measure reflection overhead
3. **Exception Testing**: Test all exception scenarios
4. **Compatibility Testing**: Test across Java versions
5. **Module Testing**: Test with Java 9+ modules

### Development Best Practices
1. **Caching**: Implement reflection object caching
2. **Security**: Implement proper security checks
3. **Performance**: Profile reflection usage
4. **Documentation**: Document reflection usage
5. **Alternatives**: Consider non-reflection alternatives

### Refactoring Guidelines
1. **Extract Reflection**: Move reflection code to utility classes
2. **Cache Objects**: Implement proper caching strategies
3. **Handle Exceptions**: Implement comprehensive error handling
4. **Use Modern APIs**: Replace deprecated methods
5. **Consider Alternatives**: Evaluate if reflection is necessary

By avoiding these common mistakes and following best practices, you can use reflection API effectively and safely in Java applications.
