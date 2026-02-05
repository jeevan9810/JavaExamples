package com.javaexamples.inner;

import java.util.*;

/**
 * InnerClassesBasics - Demonstrates fundamental Java Inner Classes concepts
 * 
 * This class demonstrates:
 * - Static nested classes
 * - Non-static inner classes
 * - Local inner classes
 * - Anonymous inner classes
 * - Access to outer class members
 * - Inner class inheritance
 * - Inner class interfaces
 * - Inner class and generic combinations
 */

public class InnerClassesBasics {
    
    private String outerField = "Outer field";
    private static String staticOuterField = "Static outer field";
    
    public static void main(String[] args) {
        System.out.println("=== Inner Classes Basics ===");
        
        demonstrateStaticNestedClass();
        demonstrateNonStaticInnerClass();
        demonstrateLocalInnerClass();
        demonstrateAnonymousInnerClass();
        demonstrateInnerClassInheritance();
        demonstrateInnerClassInterfaces();
        demonstrateAccessToOuterMembers();
        demonstrateInnerClassWithGenerics();
        
        System.out.println("=== Inner Classes Basics Completed ===");
    }
    
    /**
     * Demonstrates static nested class
     */
    public static void demonstrateStaticNestedClass() {
        System.out.println("\n--- Static Nested Class ---");
        
        // Static nested class can access static members of outer class
        StaticNested nested = new StaticNested();
        nested.displayOuterInfo();
        
        // Can create instance without outer class instance
        StaticNested nested2 = new StaticNested();
        nested2.displayInfo();
        
        // Static nested class can have static members
        System.out.println("Static nested static field: " + StaticNested.staticField);
    }
    
    /**
     * Demonstrates non-static inner class
     */
    public void demonstrateNonStaticInnerClass() {
        System.out.println("\n--- Non-Static Inner Class ---");
        
        // Must have outer class instance to create inner class instance
        InnerClassesBasics outer = this;
        InnerClassesBasics.Inner inner = outer.new Inner();
        inner.displayOuterInfo();
        
        // Inner class can access both static and non-static outer members
        inner.displayAllOuterInfo();
        
        // Inner class instance has reference to outer instance
        System.out.println("Inner class outer reference: " + inner.getOuterReference());
    }
    
    /**
     * Demonstrates local inner class
     */
    public void demonstrateLocalInnerClass() {
        System.out.println("\n--- Local Inner Class ---");
        
        final String localVar = "Local variable";
        
        // Local inner class defined inside method
        class LocalInner {
            private String localInnerField = "Local inner field";
            
            public void displayInfo() {
                System.out.println("Local inner field: " + localInnerField);
                System.out.println("Local variable: " + localVar); // Must be final or effectively final
                System.out.println("Outer field: " + outerField);
                System.out.println("Static outer field: " + staticOuterField);
            }
        }
        
        LocalInner local = new LocalInner();
        local.displayInfo();
    }
    
    /**
     * Demonstrates anonymous inner class
     */
    public void demonstrateAnonymousInnerClass() {
        System.out.println("\n--- Anonymous Inner Class ---");
        
        // Anonymous class implementing interface
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                System.out.println("Anonymous class running");
                System.out.println("Outer field: " + outerField);
            }
        };
        
        runnable.run();
        
        // Anonymous class extending class
        Thread thread = new Thread() {
            @Override
            public void run() {
                System.out.println("Anonymous thread running");
            }
        };
        
        thread.start();
        try {
            thread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        // Anonymous class with constructor arguments
        ActionListener listener = new ActionListener("Button clicked!") {
            @Override
            public void actionPerformed(String message) {
                System.out.println("Action performed: " + message);
            }
        };
        
        listener.actionPerformed("Button was clicked");
    }
    
    /**
     * Demonstrates inner class inheritance
     */
    public void demonstrateInnerClassInheritance() {
        System.out.println("\n--- Inner Class Inheritance ---");
        
        InnerClassesBasics outer = this;
        InnerClassesBasics.Inner inner = outer.new Inner();
        
        // Inner class can extend other classes
        ExtendedInner extended = outer.new ExtendedInner();
        extended.displayInfo();
        
        // Inner class can implement interfaces
        ImplementingInner implementing = outer.new ImplementingInner();
        implementing.displayInfo();
    }
    
    /**
     * Demonstrates inner class interfaces
     */
    public void demonstrateInnerClassInterfaces() {
        System.out.println("\n--- Inner Class Interfaces ---");
        
        InnerClassesBasics outer = this;
        
        // Interface defined inside outer class
        InnerInterface innerInterface = new InnerInterface() {
            @Override
            public void doSomething() {
                System.out.println("Inner interface implementation");
                System.out.println("Outer field: " + outerField);
            }
        };
        
        innerInterface.doSomething();
        
        // Interface with default method
        DefaultInterface defaultInterface = new DefaultInterface() {
            // Can override default method
            @Override
            public void doSomething() {
                System.out.println("Overridden default method");
            }
        };
        
        defaultInterface.doSomething();
    }
    
    /**
     * Demonstrates access to outer class members
     */
    public void demonstrateAccessToOuterMembers() {
        System.out.println("\n--- Access to Outer Members ---");
        
        InnerClassesBasics outer = this;
        InnerClassesBasics.Inner inner = outer.new Inner();
        
        // Inner class accessing outer members
        inner.accessOuterMembers();
        
        // Outer class accessing inner class members
        String innerField = inner.getInnerField();
        System.out.println("Outer accessing inner field: " + innerField);
        
        // Inner class calling outer methods
        inner.callOuterMethod();
    }
    
    /**
     * Demonstrates inner classes with generics
     */
    public void demonstrateInnerClassWithGenerics() {
        System.out.println("\n--- Inner Classes with Generics ---");
        
        // Generic inner class
        GenericInner<String> genericInner = new GenericInner<String>();
        genericInner.setItem("Generic item");
        genericInner.displayItem();
        
        // Generic method returning inner class
        GenericInner<Integer> created = createGenericInner(42);
        created.displayItem();
        
        // Generic static nested class
        GenericStaticNested<Double> staticNested = new GenericStaticNested<>();
        staticNested.setItem(3.14);
        staticNested.displayItem();
    }
    
    // Static nested class
    static class StaticNested {
        private static String staticField = "Static nested static field";
        private String instanceField = "Static nested instance field";
        
        public void displayOuterInfo() {
            System.out.println("Static nested accessing static outer field: " + staticOuterField);
            // Cannot access non-static outer field: outerField
        }
        
        public void displayInfo() {
            System.out.println("Static nested instance field: " + instanceField);
        }
    }
    
    // Non-static inner class
    class Inner {
        private String innerField = "Inner field";
        
        public void displayOuterInfo() {
            System.out.println("Inner accessing outer field: " + outerField);
            System.out.println("Inner accessing static outer field: " + staticOuterField);
        }
        
        public void displayAllOuterInfo() {
            System.out.println("Inner accessing outer field: " + outerField);
            System.out.println("Inner accessing static outer field: " + staticOuterField);
        }
        
        public String getInnerField() {
            return innerField;
        }
        
        public InnerClassesBasics getOuterReference() {
            return InnerClassesBasics.this;
        }
        
        public void accessOuterMembers() {
            System.out.println("Inner accessing outer field: " + outerField);
            callOuterMethod();
        }
        
        public void callOuterMethod() {
            System.out.println("Inner calling outer method");
        }
    }
    
    // Extended inner class
    class ExtendedInner extends Inner implements InnerInterface {
        @Override
        public void displayInfo() {
            System.out.println("Extended inner class");
            System.out.println("Inner field: " + getInnerField());
        }
        
        @Override
        public void doSomething() {
            System.out.println("Extended inner implementing interface");
        }
    }
    
    // Implementing inner class
    class ImplementingInner implements InnerInterface {
        @Override
        public void displayInfo() {
            System.out.println("Implementing inner class");
            System.out.println("Inner field: " + innerField);
        }
        
        @Override
        public void doSomething() {
            System.out.println("Implementing inner method");
        }
    }
    
    // Inner interfaces
    interface InnerInterface {
        void doSomething();
    }
    
    interface DefaultInterface {
        default void doSomething() {
            System.out.println("Default interface method");
        }
    }
    
    // Generic inner class
    class GenericInner<T> {
        private T item;
        
        public void setItem(T item) {
            this.item = item;
        }
        
        public void displayItem() {
            System.out.println("Generic inner item: " + item);
        }
    }
    
    // Generic static nested class
    static class GenericStaticNested<T> {
        private T item;
        
        public void setItem(T item) {
            this.item = item;
        }
        
        public void displayItem() {
            System.out.println("Generic static nested item: " + item);
        }
    }
    
    // Generic method returning inner class
    private <T> GenericInner<T> createGenericInner(T item) {
        return new GenericInner<T>() {
            {
                this.item = item;
            }
        };
    }
    
    // Supporting interfaces for anonymous classes
    
    interface ActionListener {
        void actionPerformed(String message);
    }
    
    // Method demonstrating complex inner class usage
    public void demonstrateComplexInnerClassUsage() {
        System.out.println("\n--- Complex Inner Class Usage ---");
        
        // Inner class in method with local variables
        String message = "Complex example";
        int count = 3;
        
        class ComplexInner {
            private List<String> items = new ArrayList<>();
            
            public ComplexInner() {
                for (int i = 0; i < count; i++) {
                    items.add(message + " " + (i + 1));
                }
            }
            
            public void displayItems() {
                System.out.println("Complex inner items:");
                for (String item : items) {
                    System.out.println("  " + item);
                }
            }
            
            public List<String> getItems() {
                return new ArrayList<>(items);
            }
        }
        
        ComplexInner complex = new ComplexInner();
        complex.displayItems();
        
        // Return inner class instance
        ComplexInner returned = createComplexInner("Returned inner", 2);
        returned.displayItems();
    }
    
    private ComplexInner createComplexInner(String message, int count) {
        return new ComplexInner() {
            {
                for (int i = 0; i < count; i++) {
                    items.add(message + " " + (i + 1));
                }
            }
        };
    }
    
    // Inner class demonstrating access levels
    public void demonstrateAccessLevels() {
        System.out.println("\n--- Access Levels ---");
        
        InnerClassesBasics outer = this;
        
        // Public inner class
        outer.new PublicInner().display();
        
        // Private inner class
        outer.new PrivateInner().display();
        
        // Protected inner class
        outer.new ProtectedInner().display();
        
        // Package-private inner class
        outer.new PackagePrivateInner().display();
    }
    
    public class PublicInner {
        public void display() {
            System.out.println("Public inner class");
        }
    }
    
    private class PrivateInner {
        public void display() {
            System.out.println("Private inner class");
        }
    }
    
    protected class ProtectedInner {
        public void display() {
            System.out.println("Protected inner class");
        }
    }
    
    class PackagePrivateInner {
        public void display() {
            System.out.println("Package-private inner class");
        }
    }
    
    // Inner class demonstrating static members
    public void demonstrateInnerClassStatics() {
        System.out.println("\n--- Inner Class Static Members ---");
        
        InnerClassesBasics outer = this;
        
        // Inner class can have static members
        outer.new InnerWithStatic().displayStatic();
        outer.new InnerWithStatic().displayInstance();
        
        // Access static member from outside
        System.out.println("Static field from outside: " + InnerWithStatic.staticField);
    }
    
    class InnerWithStatic {
        private static String staticField = "Inner class static field";
        private String instanceField = "Inner class instance field";
        
        public static void displayStatic() {
            System.out.println("Static method: " + staticField);
        }
        
        public void displayInstance() {
            System.out.println("Instance method: " + instanceField);
            System.out.println("Accessing static from instance: " + staticField);
        }
    }
    
    // Inner class demonstrating serialization considerations
    public void demonstrateInnerClassSerialization() {
        System.out.println("\n--- Inner Class Serialization ---");
        
        InnerClassesBasics outer = this;
        SerializableInner serializable = outer.new SerializableInner();
        serializable.setData("Serializable data");
        
        System.out.println("Serializable inner: " + serializable.getData());
        
        // Note: Inner classes need special handling for serialization
        // They must implement Serializable and have a no-arg constructor
        // The outer class should also be Serializable
    }
    
    class SerializableInner implements java.io.Serializable {
        private String data;
        
        public SerializableInner() {
            this.data = "Default data";
        }
        
        public void setData(String data) {
            this.data = data;
        }
        
        public String getData() {
            return data;
        }
    }
}
