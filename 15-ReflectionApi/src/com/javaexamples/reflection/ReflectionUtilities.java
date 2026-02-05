/**
 * ReflectionUtilities - Practical utilities and tools using reflection
 * 
 * This program demonstrates:
 * - Bean property manipulation
 * - Dynamic method invocation
 * - Object serialization/deserialization
 * - Annotation processing utilities
 * - Collection and map manipulation
 * - Performance-optimized reflection
 * - Security-aware reflection
 * - Type-safe reflection operations
 */

import java.lang.reflect.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.stream.*;

public class ReflectionUtilities {
    
    public static void main(String[] args) {
        System.out.println("=== Reflection Utilities ===\n");
        
        // Demonstrate bean utilities
        demonstrateBeanUtilities();
        
        // Demonstrate method utilities
        demonstrateMethodUtilities();
        
        // Demonstrate serialization utilities
        demonstrateSerializationUtilities();
        
        // Demonstrate annotation utilities
        demonstrateAnnotationUtilities();
        
        // Demonstrate collection utilities
        demonstrateCollectionUtilities();
        
        // Demonstrate performance utilities
        demonstratePerformanceUtilities();
        
        // Demonstrate type-safe utilities
        demonstrateTypeSafeUtilities();
        
        // Demonstrate security utilities
        demonstrateSecurityUtilities();
        
        System.out.println("Reflection utilities demonstration completed!");
    }
    
    // Demonstrate bean utilities
    private static void demonstrateBeanUtilities() {
        System.out.println("--- Bean Utilities ---");
        
        // Create test bean
        TestBean bean = new TestBean("John", 30, "Engineering", true);
        
        // Get all properties
        Map<String, Object> properties = BeanUtils.getProperties(bean);
        System.out.println("Bean properties: " + properties);
        
        // Set property
        BeanUtils.setProperty(bean, "name", "Jane");
        System.out.println("After setting name: " + bean);
        
        // Copy properties
        TestBean targetBean = new TestBean();
        BeanUtils.copyProperties(bean, targetBean);
        System.out.println("Copied bean: " + targetBean);
        
        // Clone bean
        TestBean clonedBean = BeanUtils.cloneBean(bean);
        System.out.println("Cloned bean: " + clonedBean);
        System.out.println("Are they the same object? " + (bean == clonedBean));
        
        // Get property descriptors
        Map<String, PropertyDescriptor> descriptors = BeanUtils.getPropertyDescriptors(TestBean.class);
        System.out.println("Property descriptors:");
        descriptors.forEach((name, descriptor) -> {
            System.out.println("  " + name + ": " + descriptor);
        });
        
        // Validate bean
        List<String> validationErrors = BeanUtils.validateBean(bean);
        System.out.println("Validation errors: " + validationErrors);
        
        System.out.println();
    }
    
    // Demonstrate method utilities
    private static void demonstrateMethodUtilities() {
        System.out.println("--- Method Utilities ---");
        
        TestBean bean = new TestBean("John", 30, "Engineering", true);
        
        // Find method by name
        Optional<Method> method = MethodUtils.findMethod(TestBean.class, "setName", String.class);
        System.out.println("Found method: " + method.orElse(null));
        
        // Invoke method
        MethodUtils.invokeMethod(bean, "setName", "Alice");
        System.out.println("After invoking setName: " + bean.getName());
        
        // Invoke method with multiple parameters
        MethodUtils.invokeMethod(bean, "setInfo", "Bob", 25);
        System.out.println("After invoking setInfo: " + bean);
        
        // Check if method exists
        boolean hasMethod = MethodUtils.hasMethod(TestBean.class, "getName");
        System.out.println("Has getName method: " + hasMethod);
        
        // Get all methods
        List<Method> allMethods = MethodUtils.getAllMethods(TestBean.class);
        System.out.println("All methods count: " + allMethods.size());
        
        // Get public methods
        List<Method> publicMethods = MethodUtils.getPublicMethods(TestBean.class);
        System.out.println("Public methods count: " + publicMethods.size());
        
        // Create method proxy
        Runnable methodProxy = MethodUtils.createProxy(bean, "getName", Runnable.class);
        System.out.println("Method proxy result: " + methodProxy);
        
        System.out.println();
    }
    
    // Demonstrate serialization utilities
    private static void demonstrateSerializationUtilities() {
        System.out.println("--- Serialization Utilities ---");
        
        TestBean bean = new TestBean("John", 30, "Engineering", true);
        
        // Serialize to map
        Map<String, Object> serialized = SerializationUtils.serializeToMap(bean);
        System.out.println("Serialized to map: " + serialized);
        
        // Deserialize from map
        TestBean deserialized = SerializationUtils.deserializeFromMap(serialized, TestBean.class);
        System.out.println("Deserialized bean: " + deserialized);
        
        // Serialize to JSON-like string
        String json = SerializationUtils.serializeToJson(bean);
        System.out.println("Serialized to JSON: " + json);
        
        // Deserialize from JSON-like string
        TestBean fromJson = SerializationUtils.deserializeFromJson(json, TestBean.class);
        System.out.println("Deserialized from JSON: " + fromJson);
        
        // Deep copy
        TestBean deepCopy = SerializationUtils.deepCopy(bean);
        System.out.println("Deep copy: " + deepCopy);
        System.out.println("Are they equal? " + bean.equals(deepCopy));
        
        // Compare objects
        boolean isEqual = SerializationUtils.deepEquals(bean, deepCopy);
        System.out.println("Deep equals: " + isEqual);
        
        System.out.println();
    }
    
    // Demonstrate annotation utilities
    private static void demonstrateAnnotationUtilities() {
        System.out.println("--- Annotation Utilities ---");
        
        // Get class annotations
        Map<Class<? extends Annotation>, Annotation> classAnnotations = 
            AnnotationUtils.getAnnotations(AnnotatedBean.class);
        System.out.println("Class annotations: " + classAnnotations);
        
        // Get specific annotation
        Optional<MyAnnotation> annotation = AnnotationUtils.getAnnotation(
            AnnotatedBean.class, MyAnnotation.class);
        System.out.println("MyAnnotation: " + annotation.orElse(null));
        
        // Check if annotation is present
        boolean hasAnnotation = AnnotationUtils.hasAnnotation(
            AnnotatedBean.class, MyAnnotation.class);
        System.out.println("Has MyAnnotation: " + hasAnnotation);
        
        // Get method annotations
        Map<String, Map<Class<? extends Annotation>, Annotation>> methodAnnotations = 
            AnnotationUtils.getMethodAnnotations(AnnotatedBean.class);
        System.out.println("Method annotations:");
        methodAnnotations.forEach((method, annotations) -> {
            if (!annotations.isEmpty()) {
                System.out.println("  " + method + ": " + annotations);
            }
        });
        
        // Get field annotations
        Map<String, Map<Class<? extends Annotation>, Annotation>> fieldAnnotations = 
            AnnotationUtils.getFieldAnnotations(AnnotatedBean.class);
        System.out.println("Field annotations:");
        fieldAnnotations.forEach((field, annotations) -> {
            if (!annotations.isEmpty()) {
                System.out.println("  " + field + ": " + annotations);
            }
        });
        
        // Filter by annotation type
        List<Method> methodsWithAnnotation = AnnotationUtils.getMethodsWithAnnotation(
            AnnotatedBean.class, MyAnnotation.class);
        System.out.println("Methods with MyAnnotation: " + methodsWithAnnotation.size());
        
        System.out.println();
    }
    
    // Demonstrate collection utilities
    private static void demonstrateCollectionUtilities() {
        System.out.println("--- Collection Utilities ---");
        
        // Create collection dynamically
        List<String> dynamicList = CollectionUtils.createCollection(ArrayList.class, String.class);
        dynamicList.add("Item 1");
        dynamicList.add("Item 2");
        System.out.println("Dynamic list: " + dynamicList);
        
        // Create map dynamically
        Map<String, Integer> dynamicMap = CollectionUtils.createMap(HashMap.class, String.class, Integer.class);
        dynamicMap.put("Key1", 100);
        dynamicMap.put("Key2", 200);
        System.out.println("Dynamic map: " + dynamicMap);
        
        // Convert array to list
        String[] array = {"A", "B", "C"};
        List<String> listFromArray = CollectionUtils.arrayToList(array);
        System.out.println("Array to list: " + listFromArray);
        
        // Convert list to array
        String[] arrayFromList = CollectionUtils.listToArray(listFromArray, String.class);
        System.out.println("List to array: " + Arrays.toString(arrayFromList));
        
        // Filter collection
        List<String> filtered = CollectionUtils.filter(dynamicList, s -> s.contains("1"));
        System.out.println("Filtered list: " + filtered);
        
        // Transform collection
        List<Integer> transformed = CollectionUtils.transform(dynamicList, String::length);
        System.out.println("Transformed list: " + transformed);
        
        // Group collection
        Map<Integer, List<String>> grouped = CollectionUtils.groupBy(dynamicList, String::length);
        System.out.println("Grouped by length: " + grouped);
        
        System.out.println();
    }
    
    // Demonstrate performance utilities
    private static void demonstratePerformanceUtilities() {
        System.out.println("--- Performance Utilities ---");
        
        TestBean bean = new TestBean("John", 30, "Engineering", true);
        
        // Create optimized accessor
        OptimizedAccessor<String> nameAccessor = 
            PerformanceUtils.createOptimizedAccessor(TestBean.class, "name", String.class);
        
        // Test performance
        long startTime = System.nanoTime();
        for (int i = 0; i < 100000; i++) {
            String name = nameAccessor.get(bean);
            nameAccessor.set(bean, "Name" + i);
        }
        long optimizedTime = System.nanoTime() - startTime;
        
        // Test regular reflection
        try {
            Method getNameMethod = TestBean.class.getMethod("getName");
            Method setNameMethod = TestBean.class.getMethod("setName", String.class);
            
            startTime = System.nanoTime();
            for (int i = 0; i < 100000; i++) {
                String name = (String) getNameMethod.invoke(bean);
                setNameMethod.invoke(bean, "Name" + i);
            }
            long reflectionTime = System.nanoTime() - startTime;
            
            System.out.println("Optimized accessor time: " + optimizedTime + " ns");
            System.out.println("Regular reflection time: " + reflectionTime + " ns");
            System.out.println("Performance improvement: " + (double) reflectionTime / optimizedTime + "x");
            
        } catch (Exception e) {
            System.err.println("Error in performance test: " + e.getMessage());
        }
        
        // Cache reflection objects
        ReflectionCache cache = PerformanceUtils.createCache(TestBean.class);
        Method cachedMethod = cache.getMethod("getName");
        System.out.println("Cached method: " + cachedMethod);
        
        System.out.println();
    }
    
    // Demonstrate type-safe utilities
    private static void demonstrateTypeSafeUtilities() {
        System.out.println("--- Type-Safe Utilities ---");
        
        TestBean bean = new TestBean("John", 30, "Engineering", true);
        
        // Type-safe property access
        String name = TypeSafeUtils.getProperty(bean, "name", String.class);
        System.out.println("Type-safe name: " + name);
        
        // Type-safe method invocation
        Integer age = TypeSafeUtils.invokeMethod(bean, "getAge", Integer.class);
        System.out.println("Type-safe age: " + age);
        
        // Type-safe collection creation
        List<String> typeSafeList = TypeSafeUtils.createList(String.class);
        typeSafeList.add("Type-safe item");
        System.out.println("Type-safe list: " + typeSafeList);
        
        // Type-safe map creation
        Map<String, Integer> typeSafeMap = TypeSafeUtils.createMap(String.class, Integer.class);
        typeSafeMap.put("Key", 42);
        System.out.println("Type-safe map: " + typeSafeMap);
        
        // Generic type resolution
        Type stringListType = TypeSafeUtils.resolveGenericType(TestBean.class, "stringList");
        System.out.println("Resolved generic type: " + stringListType.getTypeName());
        
        System.out.println();
    }
    
    // Demonstrate security utilities
    private static void demonstrateSecurityUtilities() {
        System.out.println("--- Security Utilities ---");
        
        TestBean bean = new TestBean("John", 30, "Engineering", true);
        
        // Check accessibility
        boolean canAccessPrivate = SecurityUtils.canAccessPrivateField(TestBean.class, "name");
        System.out.println("Can access private field: " + canAccessPrivate);
        
        // Safe field access
        Optional<Object> safeFieldValue = SecurityUtils.getSafeFieldValue(bean, "name");
        System.out.println("Safe field value: " + safeFieldValue.orElse("Not accessible"));
        
        // Safe method invocation
        Optional<Object> safeMethodResult = SecurityUtils.invokeSafeMethod(bean, "getName");
        System.out.println("Safe method result: " + safeMethodResult.orElse("Not accessible"));
        
        // Check method permissions
        boolean hasPermission = SecurityUtils.hasMethodPermission(bean, "setName", String.class);
        System.out.println("Has method permission: " + hasPermission);
        
        // Create secure proxy
        TestBean secureProxy = SecurityUtils.createSecureProxy(bean, TestBean.class);
        System.out.println("Secure proxy: " + secureProxy);
        
        System.out.println();
    }
}

// Utility classes

class BeanUtils {
    
    public static Map<String, Object> getProperties(Object bean) {
        Map<String, Object> properties = new HashMap<>();
        Class<?> clazz = bean.getClass();
        
        for (Field field : clazz.getDeclaredFields()) {
            try {
                field.setAccessible(true);
                properties.put(field.getName(), field.get(bean));
            } catch (Exception e) {
                // Skip inaccessible fields
            }
        }
        
        return properties;
    }
    
    public static void setProperty(Object bean, String propertyName, Object value) {
        try {
            String setterName = "set" + capitalize(propertyName);
            Class<?>[] paramTypes = {value.getClass()};
            Method setter = bean.getClass().getMethod(setterName, paramTypes);
            setter.invoke(bean, value);
        } catch (Exception e) {
            try {
                Field field = bean.getClass().getDeclaredField(propertyName);
                field.setAccessible(true);
                field.set(bean, value);
            } catch (Exception ex) {
                throw new RuntimeException("Cannot set property: " + propertyName, ex);
            }
        }
    }
    
    public static void copyProperties(Object source, Object target) {
        Map<String, Object> properties = getProperties(source);
        properties.forEach((name, value) -> setProperty(target, name, value));
    }
    
    public static <T> T cloneBean(T bean) {
        try {
            @SuppressWarnings("unchecked")
            T clone = (T) bean.getClass().newInstance();
            copyProperties(bean, clone);
            return clone;
        } catch (Exception e) {
            throw new RuntimeException("Cannot clone bean", e);
        }
    }
    
    public static Map<String, PropertyDescriptor> getPropertyDescriptors(Class<?> beanClass) {
        Map<String, PropertyDescriptor> descriptors = new HashMap<>();
        
        for (Field field : beanClass.getDeclaredFields()) {
            String fieldName = field.getName();
            String getterName = "get" + capitalize(fieldName);
            String setterName = "set" + capitalize(fieldName);
            
            try {
                Method getter = beanClass.getMethod(getterName);
                Method setter = beanClass.getMethod(setterName, field.getType());
                descriptors.put(fieldName, new PropertyDescriptor(fieldName, getter, setter));
            } catch (Exception e) {
                // Field doesn't have proper getter/setter
            }
        }
        
        return descriptors;
    }
    
    public static List<String> validateBean(Object bean) {
        List<String> errors = new ArrayList<>();
        
        for (Field field : bean.getClass().getDeclaredFields()) {
            try {
                field.setAccessible(true);
                Object value = field.get(bean);
                
                if (value == null && field.getAnnotation(NotNull.class) != null) {
                    errors.add(field.getName() + " cannot be null");
                }
                
                if (value instanceof String && ((String) value).trim().isEmpty() && 
                    field.getAnnotation(NotEmpty.class) != null) {
                    errors.add(field.getName() + " cannot be empty");
                }
                
            } catch (Exception e) {
                errors.add("Cannot access field: " + field.getName());
            }
        }
        
        return errors;
    }
    
    private static String capitalize(String str) {
        if (str == null || str.isEmpty()) return str;
        return Character.toUpperCase(str.charAt(0)) + str.substring(1);
    }
}

class MethodUtils {
    
    public static Optional<Method> findMethod(Class<?> clazz, String methodName, Class<?>... paramTypes) {
        try {
            return Optional.of(clazz.getMethod(methodName, paramTypes));
        } catch (NoSuchMethodException e) {
            return Optional.empty();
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
    
    public static boolean hasMethod(Class<?> clazz, String methodName) {
        return Arrays.stream(clazz.getMethods())
            .anyMatch(method -> method.getName().equals(methodName));
    }
    
    public static List<Method> getAllMethods(Class<?> clazz) {
        return Arrays.asList(clazz.getDeclaredMethods());
    }
    
    public static List<Method> getPublicMethods(Class<?> clazz) {
        return Arrays.asList(clazz.getMethods());
    }
    
    @SuppressWarnings("unchecked")
    public static <T> T createProxy(Object target, String methodName, Class<T> interfaceClass) {
        return (T) Proxy.newProxyInstance(
            interfaceClass.getClassLoader(),
            new Class<?>[]{interfaceClass},
            (proxy, method, args) -> {
                if (method.getName().equals(methodName)) {
                    Method targetMethod = target.getClass().getMethod(methodName, method.getParameterTypes());
                    return targetMethod.invoke(target, args);
                }
                throw new UnsupportedOperationException("Method not supported: " + method.getName());
            }
        );
    }
}

class SerializationUtils {
    
    public static Map<String, Object> serializeToMap(Object obj) {
        Map<String, Object> map = new HashMap<>();
        Class<?> clazz = obj.getClass();
        
        for (Field field : clazz.getDeclaredFields()) {
            try {
                field.setAccessible(true);
                map.put(field.getName(), field.get(obj));
            } catch (Exception e) {
                // Skip inaccessible fields
            }
        }
        
        return map;
    }
    
    public static <T> T deserializeFromMap(Map<String, Object> map, Class<T> clazz) {
        try {
            T instance = clazz.newInstance();
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                Field field = clazz.getDeclaredField(entry.getKey());
                field.setAccessible(true);
                field.set(instance, entry.getValue());
            }
            return instance;
        } catch (Exception e) {
            throw new RuntimeException("Cannot deserialize object", e);
        }
    }
    
    public static String serializeToJson(Object obj) {
        Map<String, Object> map = serializeToMap(obj);
        StringBuilder json = new StringBuilder("{");
        
        boolean first = true;
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            if (!first) json.append(", ");
            first = false;
            
            json.append("\"").append(entry.getKey()).append("\": \"")
                .append(entry.getValue()).append("\"");
        }
        
        json.append("}");
        return json.toString();
    }
    
    public static <T> T deserializeFromJson(String json, Class<T> clazz) {
        // Simple JSON parsing - in real world, use a proper JSON library
        Map<String, Object> map = new HashMap<>();
        String content = json.substring(1, json.length() - 1); // Remove { }
        String[] pairs = content.split(",");
        
        for (String pair : pairs) {
            String[] keyValue = pair.split(":");
            if (keyValue.length == 2) {
                String key = keyValue[0].trim().replaceAll("\"", "");
                String value = keyValue[1].trim().replaceAll("\"", "");
                map.put(key, value);
            }
        }
        
        return deserializeFromMap(map, clazz);
    }
    
    public static <T> T deepCopy(T obj) {
        Map<String, Object> map = serializeToMap(obj);
        return deserializeFromMap(map, (Class<T>) obj.getClass());
    }
    
    public static boolean deepEquals(Object obj1, Object obj2) {
        if (obj1 == obj2) return true;
        if (obj1 == null || obj2 == null) return false;
        if (!obj1.getClass().equals(obj2.getClass())) return false;
        
        Map<String, Object> map1 = serializeToMap(obj1);
        Map<String, Object> map2 = serializeToMap(obj2);
        return map1.equals(map2);
    }
}

class AnnotationUtils {
    
    public static Map<Class<? extends Annotation>, Annotation> getAnnotations(Class<?> clazz) {
        Map<Class<? extends Annotation>, Annotation> annotations = new HashMap<>();
        for (Annotation annotation : clazz.getAnnotations()) {
            annotations.put(annotation.annotationType(), annotation);
        }
        return annotations;
    }
    
    public static <T extends Annotation> Optional<T> getAnnotation(Class<?> clazz, Class<T> annotationClass) {
        return Optional.ofNullable(clazz.getAnnotation(annotationClass));
    }
    
    public static boolean hasAnnotation(Class<?> clazz, Class<? extends Annotation> annotationClass) {
        return clazz.isAnnotationPresent(annotationClass);
    }
    
    public static Map<String, Map<Class<? extends Annotation>, Annotation>> getMethodAnnotations(Class<?> clazz) {
        Map<String, Map<Class<? extends Annotation>, Annotation>> methodAnnotations = new HashMap<>();
        
        for (Method method : clazz.getDeclaredMethods()) {
            Map<Class<? extends Annotation>, Annotation> annotations = new HashMap<>();
            for (Annotation annotation : method.getAnnotations()) {
                annotations.put(annotation.annotationType(), annotation);
            }
            methodAnnotations.put(method.getName(), annotations);
        }
        
        return methodAnnotations;
    }
    
    public static Map<String, Map<Class<? extends Annotation>, Annotation>> getFieldAnnotations(Class<?> clazz) {
        Map<String, Map<Class<? extends Annotation>, Annotation>> fieldAnnotations = new HashMap<>();
        
        for (Field field : clazz.getDeclaredFields()) {
            Map<Class<? extends Annotation>, Annotation> annotations = new HashMap<>();
            for (Annotation annotation : field.getAnnotations()) {
                annotations.put(annotation.annotationType(), annotation);
            }
            fieldAnnotations.put(field.getName(), annotations);
        }
        
        return fieldAnnotations;
    }
    
    public static List<Method> getMethodsWithAnnotation(Class<?> clazz, Class<? extends Annotation> annotationClass) {
        return Arrays.stream(clazz.getDeclaredMethods())
            .filter(method -> method.isAnnotationPresent(annotationClass))
            .collect(Collectors.toList());
    }
}

class CollectionUtils {
    
    @SuppressWarnings("unchecked")
    public static <T> List<T> createCollection(Class<?> collectionClass, Class<T> elementType) {
        try {
            return (List<T>) collectionClass.newInstance();
        } catch (Exception e) {
            throw new RuntimeException("Cannot create collection", e);
        }
    }
    
    @SuppressWarnings("unchecked")
    public static <K, V> Map<K, V> createMap(Class<?> mapClass, Class<K> keyType, Class<V> valueType) {
        try {
            return (Map<K, V>) mapClass.newInstance();
        } catch (Exception e) {
            throw new RuntimeException("Cannot create map", e);
        }
    }
    
    public static <T> List<T> arrayToList(T[] array) {
        return new ArrayList<>(Arrays.asList(array));
    }
    
    @SuppressWarnings("unchecked")
    public static <T> T[] listToArray(List<T> list, Class<T> elementType) {
        return list.toArray((T[]) Array.newInstance(elementType, list.size()));
    }
    
    public static <T> List<T> filter(List<T> list, Predicate<T> predicate) {
        return list.stream().filter(predicate).collect(Collectors.toList());
    }
    
    public static <T, R> List<R> transform(List<T> list, Function<T, R> transformer) {
        return list.stream().map(transformer).collect(Collectors.toList());
    }
    
    public static <T, K> Map<K, List<T>> groupBy(List<T> list, Function<T, K> classifier) {
        return list.stream().collect(Collectors.groupingBy(classifier));
    }
}

class PerformanceUtils {
    
    private static final Map<String, ReflectionCache> caches = new ConcurrentHashMap<>();
    
    public static <T> OptimizedAccessor<T> createOptimizedAccessor(
            Class<?> clazz, String fieldName, Class<T> fieldType) {
        
        try {
            Field field = clazz.getDeclaredField(fieldName);
            field.setAccessible(true);
            
            return new OptimizedAccessor<>(field);
        } catch (Exception e) {
            throw new RuntimeException("Cannot create optimized accessor", e);
        }
    }
    
    public static ReflectionCache createCache(Class<?> clazz) {
        return caches.computeIfAbsent(clazz.getName(), k -> new ReflectionCache(clazz));
    }
    
    public static class ReflectionCache {
        private final Map<String, Method> methodCache = new ConcurrentHashMap<>();
        private final Map<String, Field> fieldCache = new ConcurrentHashMap<>();
        private final Class<?> clazz;
        
        public ReflectionCache(Class<?> clazz) {
            this.clazz = clazz;
            preloadCache();
        }
        
        public Method getMethod(String methodName) {
            return methodCache.get(methodName);
        }
        
        public Field getField(String fieldName) {
            return fieldCache.get(fieldName);
        }
        
        private void preloadCache() {
            for (Method method : clazz.getDeclaredMethods()) {
                methodCache.put(method.getName(), method);
            }
            
            for (Field field : clazz.getDeclaredFields()) {
                fieldCache.put(field.getName(), field);
            }
        }
    }
}

class TypeSafeUtils {
    
    public static <T> T getProperty(Object obj, String propertyName, Class<T> type) {
        try {
            String getterName = "get" + capitalize(propertyName);
            Method getter = obj.getClass().getMethod(getterName);
            Object result = getter.invoke(obj);
            return type.cast(result);
        } catch (Exception e) {
            throw new RuntimeException("Cannot get property: " + propertyName, e);
        }
    }
    
    public static <T> T invokeMethod(Object obj, String methodName, Class<T> returnType, Object... args) {
        try {
            Class<?>[] paramTypes = Arrays.stream(args)
                .map(Object::getClass)
                .toArray(Class<?>[]::new);
            
            Method method = obj.getClass().getMethod(methodName, paramTypes);
            Object result = method.invoke(obj, args);
            return returnType.cast(result);
        } catch (Exception e) {
            throw new RuntimeException("Cannot invoke method: " + methodName, e);
        }
    }
    
    @SuppressWarnings("unchecked")
    public static <T> List<T> createList(Class<T> elementType) {
        return new ArrayList<>();
    }
    
    @SuppressWarnings("unchecked")
    public static <K, V> Map<K, V> createMap(Class<K> keyType, Class<V> valueType) {
        return new HashMap<>();
    }
    
    public static Type resolveGenericType(Class<?> clazz, String fieldName) {
        try {
            Field field = clazz.getDeclaredField(fieldName);
            return field.getGenericType();
        } catch (Exception e) {
            throw new RuntimeException("Cannot resolve generic type", e);
        }
    }
    
    private static String capitalize(String str) {
        if (str == null || str.isEmpty()) return str;
        return Character.toUpperCase(str.charAt(0)) + str.substring(1);
    }
}

class SecurityUtils {
    
    public static boolean canAccessPrivateField(Class<?> clazz, String fieldName) {
        try {
            Field field = clazz.getDeclaredField(fieldName);
            field.setAccessible(true);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    public static Optional<Object> getSafeFieldValue(Object obj, String fieldName) {
        try {
            Field field = obj.getClass().getDeclaredField(fieldName);
            field.setAccessible(true);
            return Optional.ofNullable(field.get(obj));
        } catch (Exception e) {
            return Optional.empty();
        }
    }
    
    public static Optional<Object> invokeSafeMethod(Object obj, String methodName, Object... args) {
        try {
            Class<?>[] paramTypes = Arrays.stream(args)
                .map(Object::getClass)
                .toArray(Class<?>[]::new);
            
            Method method = obj.getClass().getMethod(methodName, paramTypes);
            return Optional.ofNullable(method.invoke(obj, args));
        } catch (Exception e) {
            return Optional.empty();
        }
    }
    
    public static boolean hasMethodPermission(Object obj, String methodName, Class<?>... paramTypes) {
        try {
            Method method = obj.getClass().getMethod(methodName, paramTypes);
            return Modifier.isPublic(method.getModifiers());
        } catch (Exception e) {
            return false;
        }
    }
    
    @SuppressWarnings("unchecked")
    public static <T> T createSecureProxy(T target, Class<T> interfaceClass) {
        return (T) Proxy.newProxyInstance(
            interfaceClass.getClassLoader(),
            new Class<?>[]{interfaceClass},
            (proxy, method, args) -> {
                try {
                    // Add security checks here
                    if (Modifier.isPublic(method.getModifiers())) {
                        return method.invoke(target, args);
                    } else {
                        throw new SecurityException("Access denied to method: " + method.getName());
                    }
                } catch (InvocationTargetException e) {
                    throw e.getTargetException();
                }
            }
        );
    }
}

// Supporting classes and interfaces

class OptimizedAccessor<T> {
    private final Field field;
    
    public OptimizedAccessor(Field field) {
        this.field = field;
        field.setAccessible(true);
    }
    
    @SuppressWarnings("unchecked")
    public T get(Object obj) {
        try {
            return (T) field.get(obj);
        } catch (Exception e) {
            throw new RuntimeException("Cannot get field value", e);
        }
    }
    
    public void set(Object obj, T value) {
        try {
            field.set(obj, value);
        } catch (Exception e) {
            throw new RuntimeException("Cannot set field value", e);
        }
    }
}

class PropertyDescriptor {
    private final String name;
    private final Method getter;
    private final Method setter;
    
    public PropertyDescriptor(String name, Method getter, Method setter) {
        this.name = name;
        this.getter = getter;
        this.setter = setter;
    }
    
    public String getName() { return name; }
    public Method getGetter() { return getter; }
    public Method getSetter() { return setter; }
    
    @Override
    public String toString() {
        return String.format("PropertyDescriptor{name='%s', getter=%s, setter=%s}", 
                           name, getter, setter);
    }
}

// Test beans and annotations

class TestBean {
    private String name;
    private int age;
    private String department;
    @NotNull
    @NotEmpty
    private boolean active;
    
    public TestBean() {}
    
    public TestBean(String name, int age, String department, boolean active) {
        this.name = name;
        this.age = age;
        this.department = department;
        this.active = active;
    }
    
    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
    
    public void setInfo(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    public List<String> getStringList() {
        return Arrays.asList("A", "B", "C");
    }
    
    @Override
    public String toString() {
        return String.format("TestBean{name='%s', age=%d, department='%s', active=%s}", 
                           name, age, department, active);
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        TestBean that = (TestBean) obj;
        return age == that.age && 
               active == that.active && 
               Objects.equals(name, that.name) && 
               Objects.equals(department, that.department);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(name, age, department, active);
    }
}

// Validation annotations
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface NotNull {}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface NotEmpty {}

// Test annotation
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE, ElementType.METHOD, ElementType.FIELD})
@interface MyAnnotation {
    String value() default "default";
    int number() default 0;
}

// Annotated bean
@MyAnnotation(value = "annotated class", number = 100)
class AnnotatedBean {
    @MyAnnotation(value = "annotated field", number = 200)
    private String annotatedField;
    
    @MyAnnotation(value = "annotated method", number = 300)
    public void annotatedMethod() {}
}
