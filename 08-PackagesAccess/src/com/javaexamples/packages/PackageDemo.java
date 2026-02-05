/**
 * PackageDemo - Demonstrates package concepts and access control in Java
 * 
 * This program demonstrates:
 * - Package creation and organization
 * - Import statements
 * - Access modifiers (public, protected, default, private)
 * - Package-private access
 * - Static imports
 * - Fully qualified names
 */

package com.javaexamples.packages;

// Import statements
import java.util.ArrayList;
import java.util.List;
import java.util.Date;
import static java.lang.Math.*;
import static java.lang.System.out;

// Public class - accessible from any package
public class PackageDemo {
    
    // Public field - accessible from anywhere
    public String publicField = "Public field";
    
    // Protected field - accessible within package and subclasses
    protected String protectedField = "Protected field";
    
    // Package-private field - accessible only within package
    String packagePrivateField = "Package-private field";
    
    // Private field - accessible only within this class
    private String privateField = "Private field";
    
    // Static fields
    public static final String PUBLIC_CONSTANT = "Public constant";
    protected static String PROTECTED_STATIC = "Protected static";
    static String PACKAGE_PRIVATE_STATIC = "Package-private static";
    private static String PRIVATE_STATIC = "Private static";
    
    // Constructors
    public PackageDemo() {
        out.println("Public constructor called");
    }
    
    protected PackageDemo(String message) {
        out.println("Protected constructor called: " + message);
    }
    
    PackageDemo(int number) {
        out.println("Package-private constructor called: " + number);
    }
    
    private PackageDemo(boolean flag) {
        out.println("Private constructor called: " + flag);
    }
    
    // Public methods
    public void publicMethod() {
        out.println("Public method called");
        demonstrateAccessWithinClass();
    }
    
    protected void protectedMethod() {
        out.println("Protected method called");
    }
    
    void packagePrivateMethod() {
        out.println("Package-private method called");
    }
    
    private void privateMethod() {
        out.println("Private method called");
    }
    
    // Static methods
    public static void publicStaticMethod() {
        out.println("Public static method called");
    }
    
    protected static void protectedStaticMethod() {
        out.println("Protected static method called");
    }
    
    static void packagePrivateStaticMethod() {
        out.println("Package-private static method called");
    }
    
    private static void privateStaticMethod() {
        out.println("Private static method called");
    }
    
    // Demonstrate access within the same class
    private void demonstrateAccessWithinClass() {
        out.println("\n--- Access within same class ---");
        out.println("publicField: " + publicField);
        out.println("protectedField: " + protectedField);
        out.println("packagePrivateField: " + packagePrivateField);
        out.println("privateField: " + privateField);
        
        publicMethod();
        protectedMethod();
        packagePrivateMethod();
        privateMethod();
        
        out.println("PUBLIC_CONSTANT: " + PUBLIC_CONSTANT);
        out.println("PROTECTED_STATIC: " + PROTECTED_STATIC);
        out.println("PACKAGE_PRIVATE_STATIC: " + PACKAGE_PRIVATE_STATIC);
        out.println("PRIVATE_STATIC: " + PRIVATE_STATIC);
    }
    
    // Demonstrate imports and static imports
    public void demonstrateImports() {
        out.println("\n--- Import Demonstrations ---");
        
        // Regular import
        List<String> list = new ArrayList<>();
        list.add("Item 1");
        list.add("Item 2");
        out.println("ArrayList: " + list);
        
        // Date class import
        Date date = new Date();
        out.println("Current date: " + date);
        
        // Static import
        out.println("PI value: " + PI);
        out.println("Square root of 16: " + sqrt(16));
        out.println("Random number: " + random() * 100);
        
        // Static import of System.out
        out.println("Using static import for System.out");
    }
    
    // Demonstrate package organization
    public void demonstratePackageOrganization() {
        out.println("\n--- Package Organization ---");
        out.println("Current class package: " + this.getClass().getPackage().getName());
        out.println("Simple class name: " + this.getClass().getSimpleName());
        out.println("Fully qualified name: " + this.getClass().getName());
        
        // Demonstrate ClassLoader
        ClassLoader loader = this.getClass().getClassLoader();
        out.println("Class loader: " + loader);
    }
    
    // Main method
    public static void main(String[] args) {
        out.println("=== Package and Access Control Demonstration ===\n");
        
        // Create instance
        PackageDemo demo = new PackageDemo();
        
        // Demonstrate public access
        out.println("--- Public Access ---");
        out.println("publicField: " + demo.publicField);
        demo.publicMethod();
        
        // Demonstrate static access
        out.println("\n--- Static Access ---");
        out.println("PUBLIC_CONSTANT: " + PUBLIC_CONSTANT);
        publicStaticMethod();
        
        // Demonstrate imports
        demo.demonstrateImports();
        
        // Demonstrate package organization
        demo.demonstratePackageOrganization();
        
        // Demonstrate access levels
        out.println("\n--- Access Level Summary ---");
        out.println("public: Accessible from anywhere");
        out.println("protected: Accessible within package and subclasses");
        out.println("package-private: Accessible only within package");
        out.println("private: Accessible only within class");
        
        // Create instances using different constructors
        out.println("\n--- Constructor Access ---");
        PackageDemo demo2 = new PackageDemo("Protected constructor demo");
        
        // Note: Package-private constructor can be called within same package
        PackageDemo demo3 = new PackageDemo(42);
        
        // Note: Private constructor cannot be called from outside
        // PackageDemo demo4 = new PackageDemo(true); // Compile error
        
        out.println("\nDemonstration completed!");
    }
}
