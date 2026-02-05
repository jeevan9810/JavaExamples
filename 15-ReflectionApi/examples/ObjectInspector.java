/**
 * ObjectInspector - Utility for inspecting objects using reflection
 * 
 * This program demonstrates:
 * - Dynamic object inspection
 * - Property extraction
 * - Method discovery
 * - Annotation scanning
 * - Object comparison
 * - Serialization helper
 */

import java.lang.reflect.*;
import java.util.*;

public class ObjectInspector {
    
    public static void main(String[] args) {
        System.out.println("=== Object Inspector ===\n");
        
        // Test objects
        Person person = new Person("John", 30, "Engineering");
        Product product = new Product("Laptop", 999.99, "Electronics");
        
        // Inspect objects
        inspectObject(person);
        inspectObject(product);
        
        // Compare objects
        compareObjects(person, new Person("John", 30, "Engineering"));
        compareObjects(person, new Person("Jane", 25, "Marketing"));
        
        // Serialize objects
        serializeObject(person);
        serializeObject(product);
        
        System.out.println("Object inspection completed!");
    }
    
    public static void inspectObject(Object obj) {
        System.out.println("--- Inspecting " + obj.getClass().getSimpleName() + " ---");
        
        // Basic information
        System.out.println("Class: " + obj.getClass().getName());
        System.out.println("Package: " + obj.getClass().getPackage().getName());
        System.out.println("Modifiers: " + Modifier.toString(obj.getClass().getModifiers()));
        
        // Fields
        System.out.println("\nFields:");
        Field[] fields = obj.getClass().getDeclaredFields();
        for (Field field : fields) {
            field.setAccessible(true);
            try {
                Object value = field.get(obj);
                System.out.println("  " + Modifier.toString(field.getModifiers()) + " " + 
                                 field.getType().getSimpleName() + " " + field.getName() + 
                                 " = " + value);
            } catch (Exception e) {
                System.out.println("  " + field.getName() + " = [access denied]");
            }
        }
        
        // Methods
        System.out.println("\nMethods:");
        Method[] methods = obj.getClass().getDeclaredMethods();
        for (Method method : methods) {
            System.out.println("  " + Modifier.toString(method.getModifiers()) + " " + 
                             method.getReturnType().getSimpleName() + " " + method.getName() + 
                             getParameterTypes(method));
        }
        
        // Annotations
        System.out.println("\nAnnotations:");
        Annotation[] annotations = obj.getClass().getAnnotations();
        for (Annotation annotation : annotations) {
            System.out.println("  " + annotation);
        }
        
        System.out.println();
    }
    
    public static void compareObjects(Object obj1, Object obj2) {
        System.out.println("--- Comparing Objects ---");
        System.out.println("Object 1: " + obj1);
        System.out.println("Object 2: " + obj2);
        
        if (obj1.getClass() != obj2.getClass()) {
            System.out.println("Different types: " + obj1.getClass().getName() + 
                             " vs " + obj2.getClass().getName());
            return;
        }
        
        Field[] fields = obj1.getClass().getDeclaredFields();
        boolean equal = true;
        
        for (Field field : fields) {
            field.setAccessible(true);
            try {
                Object value1 = field.get(obj1);
                Object value2 = field.get(obj2);
                
                if (!Objects.equals(value1, value2)) {
                    System.out.println("Different in field " + field.getName() + 
                                     ": " + value1 + " vs " + value2);
                    equal = false;
                }
            } catch (Exception e) {
                System.out.println("Cannot compare field " + field.getName());
                equal = false;
            }
        }
        
        System.out.println("Objects are " + (equal ? "EQUAL" : "DIFFERENT"));
        System.out.println();
    }
    
    public static void serializeObject(Object obj) {
        System.out.println("--- Serializing Object ---");
        
        Map<String, Object> data = new HashMap<>();
        Field[] fields = obj.getClass().getDeclaredFields();
        
        for (Field field : fields) {
            field.setAccessible(true);
            try {
                data.put(field.getName(), field.get(obj));
            } catch (Exception e) {
                data.put(field.getName(), "[error]");
            }
        }
        
        System.out.println("Serialized data: " + data);
        System.out.println();
    }
    
    private static String getParameterTypes(Method method) {
        Class<?>[] paramTypes = method.getParameterTypes();
        StringBuilder sb = new StringBuilder("(");
        for (int i = 0; i < paramTypes.length; i++) {
            if (i > 0) sb.append(", ");
            sb.append(paramTypes[i].getSimpleName());
        }
        sb.append(")");
        return sb.toString();
    }
}

// Test classes
class Person {
    private String name;
    private int age;
    private String department;
    
    public Person(String name, int age, String department) {
        this.name = name;
        this.age = age;
        this.department = department;
    }
    
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getDepartment() { return department; }
    
    @Override
    public String toString() {
        return String.format("Person{name='%s', age=%d, department='%s'}", 
                           name, age, department);
    }
}

class Product {
    private String name;
    private double price;
    private String category;
    
    public Product(String name, double price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }
    
    public String getName() { return name; }
    public double getPrice() { return price; }
    public String getCategory() { return category; }
    
    @Override
    public String toString() {
        return String.format("Product{name='%s', price=%.2f, category='%s'}", 
                           name, price, category);
    }
}
