/**
 * SubPackageDemo - Demonstrates access across package boundaries
 * 
 * This program demonstrates:
 * - Access rules across different packages
 * - Protected access in subclasses
 * - Import statements across packages
 * - Package-private access limitations
 */

package com.javaexamples.packages.subpackage;

import com.javaexamples.packages.AccessControlDemo;
import com.javaexamples.packages.PackageDemo;
import java.util.Date;

// Subclass in different package
public class SubPackageDemo extends AccessControlDemo {
    
    // Fields in subclass
    private String subPackageField = "Sub-package field";
    
    public SubPackageDemo() {
        super(); // Call public constructor
        System.out.println("SubPackageDemo constructor");
    }
    
    // Demonstrate access from subclass in different package
    public void demonstrateSubclassAccess() {
        System.out.println("\n--- Subclass Access (Different Package) ---");
        
        // Can access public members of superclass
        System.out.println("publicField: " + publicField);
        publicMethod();
        
        // Can access protected members of superclass (even in different package)
        System.out.println("protectedField: " + protectedField);
        protectedMethod();
        
        // Cannot access package-private members from different package
        // System.out.println(packagePrivateField); // Compile error
        // packagePrivateMethod(); // Compile error
        
        // Cannot access private members
        // System.out.println(privateField); // Compile error
        // privateMethod(); // Compile error
        
        // Can access public static members
        System.out.println("PUBLIC_STATIC: " + PUBLIC_STATIC);
        publicStaticMethod();
        
        // Can access protected static members
        System.out.println("PROTECTED_STATIC: " + PROTECTED_STATIC);
        protectedStaticMethod();
        
        // Cannot access package-private static members from different package
        // System.out.println(PACKAGE_PRIVATE_STATIC); // Compile error
        // packagePrivateStaticMethod(); // Compile error
    }
    
    // Demonstrate access to other classes in different package
    public void demonstrateCrossPackageAccess() {
        System.out.println("\n--- Cross-Package Access ---");
        
        // Create instance of PackageDemo (different class, different package)
        PackageDemo packageDemo = new PackageDemo();
        
        // Can access public members
        System.out.println("PackageDemo publicField: " + packageDemo.publicField);
        packageDemo.publicMethod();
        
        // Cannot access protected members (not a subclass)
        // System.out.println(packageDemo.protectedField); // Compile error
        // packageDemo.protectedMethod(); // Compile error
        
        // Cannot access package-private members (different package)
        // System.out.println(packageDemo.packagePrivateField); // Compile error
        // packageDemo.packagePrivateMethod(); // Compile error
        
        // Cannot access private members
        // System.out.println(packageDemo.privateField); // Compile error
        // packageDemo.privateMethod(); // Compile error
        
        // Can access public static members
        System.out.println("PackageDemo PUBLIC_CONSTANT: " + PackageDemo.PUBLIC_CONSTANT);
        PackageDemo.publicStaticMethod();
    }
    
    // Demonstrate import usage
    public void demonstrateImports() {
        System.out.println("\n--- Import Demonstrations ---");
        
        // Using imported classes
        Date date = new Date();
        System.out.println("Current date: " + date);
        
        // Using fully qualified name
        com.javaexamples.packages.PackageDemo demo = 
            new com.javaexamples.packages.PackageDemo();
        System.out.println("Created PackageDemo using fully qualified name");
        
        // Using static import (if available)
        // Note: We didn't use static import here, but could if needed
    }
    
    // Demonstrate method overriding with access modifiers
    @Override
    public void publicMethod() {
        System.out.println("Overridden public method in SubPackageDemo");
        super.publicMethod(); // Call superclass method
    }
    
    // Can override protected method and make it public
    @Override
    public void protectedMethod() {
        System.out.println("Overridden protected method (now public) in SubPackageDemo");
        super.protectedMethod();
    }
    
    // Cannot override package-private method from different package
    // @Override
    // void packagePrivateMethod() { } // Compile error
    
    // Cannot override private method
    // @Override
    // private void privateMethod() { } // Compile error
    
    // Demonstrate access to subclass members
    private void demonstrateSubclassInternalAccess() {
        System.out.println("\n--- Subclass Internal Access ---");
        System.out.println("subPackageField: " + subPackageField);
        
        // Can access inherited members
        System.out.println("Inherited publicField: " + publicField);
        System.out.println("Inherited protectedField: " + protectedField);
    }
    
    // Main method
    public static void main(String[] args) {
        System.out.println("=== Sub-Package Access Demonstration ===\n");
        
        // Create instance
        SubPackageDemo subDemo = new SubPackageDemo();
        
        // Demonstrate different access scenarios
        subDemo.demonstrateSubclassAccess();
        subDemo.demonstrateCrossPackageAccess();
        subDemo.demonstrateImports();
        subDemo.demonstrateSubclassInternalAccess();
        
        // Demonstrate overridden methods
        System.out.println("\n--- Overridden Methods ---");
        subDemo.publicMethod();
        subDemo.protectedMethod();
        
        // Demonstrate access rules summary
        System.out.println("\n--- Cross-Package Access Rules ---");
        System.out.println("From subclass in different package:");
        System.out.println("- Can access: public, protected");
        System.out.println("- Cannot access: package-private, private");
        System.out.println("\nFrom non-subclass in different package:");
        System.out.println("- Can access: public");
        System.out.println("- Cannot access: protected, package-private, private");
        
        System.out.println("\nDemonstration completed!");
    }
}
