/**
 * AccessControlDemo - Comprehensive demonstration of access control in Java
 * 
 * This program demonstrates:
 * - All four access modifiers
 * - Access across package boundaries
 * - Subclass access rules
 * - Interface access rules
 * - Inner class access
 * - Access in inheritance hierarchies
 */

package com.javaexamples.packages;

import java.util.List;
import java.util.ArrayList;

// Public interface - all methods are public by default
public interface AccessControlInterface {
    // Public constant
    String INTERFACE_CONSTANT = "Interface constant";
    
    // Public abstract methods
    void interfaceMethod();
    void anotherInterfaceMethod();
    
    // Default method (Java 8+)
    default void defaultMethod() {
        System.out.println("Default method in interface");
    }
    
    // Static method (Java 8+)
    static void staticInterfaceMethod() {
        System.out.println("Static method in interface");
    }
}

// Public abstract class
abstract class AbstractAccessControl {
    public String publicAbstractField = "Public abstract field";
    protected String protectedAbstractField = "Protected abstract field";
    String packagePrivateAbstractField = "Package-private abstract field";
    private String privateAbstractField = "Private abstract field";
    
    public abstract void publicAbstractMethod();
    protected abstract void protectedAbstractMethod();
    abstract void packagePrivateAbstractMethod();
    private void privateAbstractMethod() {
        System.out.println("Private abstract method");
    }
    
    // Concrete method in abstract class
    public void concreteMethod() {
        System.out.println("Concrete method in abstract class");
    }
}

// Public class implementing interface and extending abstract class
public class AccessControlDemo extends AbstractAccessControl implements AccessControlInterface {
    
    // Fields with different access levels
    public String publicField = "Public field in AccessControlDemo";
    protected String protectedField = "Protected field in AccessControlDemo";
    String packagePrivateField = "Package-private field in AccessControlDemo";
    private String privateField = "Private field in AccessControlDemo";
    
    // Static fields
    public static String PUBLIC_STATIC = "Public static field";
    protected static String PROTECTED_STATIC = "Protected static field";
    static String PACKAGE_PRIVATE_STATIC = "Package-private static field";
    private static String PRIVATE_STATIC = "Private static field";
    
    // Constructors
    public AccessControlDemo() {
        System.out.println("Public constructor");
    }
    
    protected AccessControlDemo(String message) {
        System.out.println("Protected constructor: " + message);
    }
    
    AccessControlDemo(int number) {
        System.out.println("Package-private constructor: " + number);
    }
    
    private AccessControlDemo(boolean flag) {
        System.out.println("Private constructor: " + flag);
    }
    
    // Implement interface methods (must be public)
    @Override
    public void interfaceMethod() {
        System.out.println("Implemented interface method");
    }
    
    @Override
    public void anotherInterfaceMethod() {
        System.out.println("Another implemented interface method");
    }
    
    // Implement abstract methods
    @Override
    public void publicAbstractMethod() {
        System.out.println("Implemented public abstract method");
    }
    
    @Override
    protected void protectedAbstractMethod() {
        System.out.println("Implemented protected abstract method");
    }
    
    @Override
    void packagePrivateAbstractMethod() {
        System.out.println("Implemented package-private abstract method");
    }
    
    // Class methods with different access levels
    public void publicMethod() {
        System.out.println("Public method");
        demonstrateInternalAccess();
    }
    
    protected void protectedMethod() {
        System.out.println("Protected method");
    }
    
    void packagePrivateMethod() {
        System.out.println("Package-private method");
    }
    
    private void privateMethod() {
        System.out.println("Private method");
    }
    
    // Static methods
    public static void publicStaticMethod() {
        System.out.println("Public static method");
    }
    
    protected static void protectedStaticMethod() {
        System.out.println("Protected static method");
    }
    
    static void packagePrivateStaticMethod() {
        System.out.println("Package-private static method");
    }
    
    private static void privateStaticMethod() {
        System.out.println("Private static method");
    }
    
    // Demonstrate internal access
    private void demonstrateInternalAccess() {
        System.out.println("\n--- Internal Access Demonstration ---");
        
        // Access all fields within same class
        System.out.println("publicField: " + publicField);
        System.out.println("protectedField: " + protectedField);
        System.out.println("packagePrivateField: " + packagePrivateField);
        System.out.println("privateField: " + privateField);
        
        // Access all methods within same class
        publicMethod();
        protectedMethod();
        packagePrivateMethod();
        privateMethod();
        
        // Access static fields
        System.out.println("PUBLIC_STATIC: " + PUBLIC_STATIC);
        System.out.println("PROTECTED_STATIC: " + PROTECTED_STATIC);
        System.out.println("PACKAGE_PRIVATE_STATIC: " + PACKAGE_PRIVATE_STATIC);
        System.out.println("PRIVATE_STATIC: " + PRIVATE_STATIC);
    }
    
    // Demonstrate access to superclass members
    public void demonstrateSuperclassAccess() {
        System.out.println("\n--- Superclass Access Demonstration ---");
        
        // Can access public and protected members of superclass
        System.out.println("publicAbstractField: " + publicAbstractField);
        System.out.println("protectedAbstractField: " + protectedAbstractField);
        
        // Cannot access package-private from different package
        // System.out.println(packagePrivateAbstractField); // Compile error
        
        // Cannot access private members
        // System.out.println(privateAbstractField); // Compile error
        
        // Call concrete method from superclass
        concreteMethod();
    }
    
    // Demonstrate interface access
    public void demonstrateInterfaceAccess() {
        System.out.println("\n--- Interface Access Demonstration ---");
        
        // Access interface constant
        System.out.println("INTERFACE_CONSTANT: " + INTERFACE_CONSTANT);
        
        // Call interface methods
        interfaceMethod();
        anotherInterfaceMethod();
        defaultMethod();
        
        // Call static interface method
        AccessControlInterface.staticInterfaceMethod();
    }
    
    // Inner class to demonstrate access rules
    public class PublicInnerClass {
        public String innerPublicField = "Inner public field";
        protected String innerProtectedField = "Inner protected field";
        String innerPackagePrivateField = "Inner package-private field";
        private String innerPrivateField = "Inner private field";
        
        public void innerPublicMethod() {
            System.out.println("Inner public method");
            
            // Can access all members of outer class
            System.out.println("Outer publicField: " + publicField);
            System.out.println("Outer protectedField: " + protectedField);
            System.out.println("Outer packagePrivateField: " + packagePrivateField);
            System.out.println("Outer privateField: " + privateField);
        }
        
        private void innerPrivateMethod() {
            System.out.println("Inner private method");
        }
    }
    
    protected class ProtectedInnerClass {
        public void protectedInnerMethod() {
            System.out.println("Protected inner class method");
        }
    }
    
    private class PrivateInnerClass {
        public void privateInnerMethod() {
            System.out.println("Private inner class method");
        }
    }
    
    // Static nested class
    public static class StaticNestedClass {
        public static String staticNestedField = "Static nested field";
        
        public void staticNestedMethod() {
            System.out.println("Static nested method");
            // Cannot access instance members of outer class
            // System.out.println(publicField); // Compile error
        }
    }
    
    // Method to demonstrate inner class access
    public void demonstrateInnerClassAccess() {
        System.out.println("\n--- Inner Class Access Demonstration ---");
        
        // Public inner class - accessible from anywhere
        PublicInnerClass publicInner = new PublicInnerClass();
        publicInner.innerPublicMethod();
        
        // Protected inner class - accessible within package and subclasses
        ProtectedInnerClass protectedInner = new ProtectedInnerClass();
        protectedInner.protectedInnerMethod();
        
        // Private inner class - accessible only within this class
        PrivateInnerClass privateInner = new PrivateInnerClass();
        privateInner.privateInnerMethod();
        
        // Static nested class
        StaticNestedClass staticNested = new StaticNestedClass();
        staticNested.staticNestedMethod();
        System.out.println("Static nested field: " + StaticNestedClass.staticNestedField);
    }
    
    // Method to demonstrate access rules with collections
    public void demonstrateCollectionAccess() {
        System.out.println("\n--- Collection Access Demonstration ---");
        
        // Create list of objects
        List<AccessControlDemo> list = new ArrayList<>();
        list.add(new AccessControlDemo());
        list.add(new AccessControlDemo("Second object"));
        
        // Access public members through list
        for (AccessControlDemo obj : list) {
            System.out.println("Public field: " + obj.publicField);
            obj.publicMethod();
            
            // Can access protected members (same package)
            System.out.println("Protected field: " + obj.protectedField);
            obj.protectedMethod();
            
            // Can access package-private members (same package)
            System.out.println("Package-private field: " + obj.packagePrivateField);
            obj.packagePrivateMethod();
            
            // Cannot access private members
            // System.out.println(obj.privateField); // Compile error
            // obj.privateMethod(); // Compile error
        }
    }
    
    // Main method for demonstration
    public static void main(String[] args) {
        System.out.println("=== Access Control Demonstration ===\n");
        
        // Create instance
        AccessControlDemo demo = new AccessControlDemo();
        
        // Demonstrate different access types
        demo.publicMethod();
        demo.demonstrateSuperclassAccess();
        demo.demonstrateInterfaceAccess();
        demo.demonstrateInnerClassAccess();
        demo.demonstrateCollectionAccess();
        
        // Demonstrate static access
        System.out.println("\n--- Static Access ---");
        System.out.println("PUBLIC_STATIC: " + PUBLIC_STATIC);
        publicStaticMethod();
        
        // Demonstrate access rules summary
        System.out.println("\n--- Access Rules Summary ---");
        System.out.println("public: Accessible from any class in any package");
        System.out.println("protected: Accessible within package and subclasses");
        System.out.println("package-private: Accessible only within package");
        System.out.println("private: Accessible only within the same class");
        
        System.out.println("\nInterface methods are implicitly public");
        System.out.println("Interface fields are implicitly public static final");
        
        System.out.println("\nDemonstration completed!");
    }
}
