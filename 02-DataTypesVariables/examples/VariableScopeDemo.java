/**
 * VariableScopeDemo - Demonstrates variable scope and lifetime
 * 
 * This program shows how variables behave in different scopes:
 * - Class scope (static variables)
 * - Instance scope (instance variables)
 * - Method scope (local variables)
 * - Block scope (variables inside blocks)
 * - Loop scope (loop variables)
 */

public class VariableScopeDemo {
    
    // Static variable - class scope, shared among all instances
    private static int staticCounter = 0;
    
    // Instance variable - object scope, each object has its own copy
    private int instanceCounter = 0;
    
    public static void main(String[] args) {
        System.out.println("=== Variable Scope Demonstration ===\n");
        
        // Demonstrate static scope
        demonstrateStaticScope();
        
        // Demonstrate instance scope
        demonstrateInstanceScope();
        
        // Demonstrate method and block scope
        demonstrateMethodScope();
        
        // Demonstrate shadowing
        demonstrateShadowing();
        
        // Demonstrate final variables in different scopes
        demonstrateFinalScope();
    }
    
    /**
     * Demonstrates static variable scope
     */
    static void demonstrateStaticScope() {
        System.out.println("1. Static Variable Scope:");
        
        // Static variable accessible throughout the class
        staticCounter++;
        System.out.println("  Static counter in method: " + staticCounter);
        
        // Create nested block
        {
            staticCounter++;
            System.out.println("  Static counter in block: " + staticCounter);
        }
        
        // Static variable still accessible and retains value
        System.out.println("  Static counter after block: " + staticCounter);
        System.out.println();
    }
    
    /**
     * Demonstrates instance variable scope
     */
    static void demonstrateInstanceScope() {
        System.out.println("2. Instance Variable Scope:");
        
        // Create multiple instances
        VariableScopeDemo obj1 = new VariableScopeDemo();
        VariableScopeDemo obj2 = new VariableScopeDemo();
        VariableScopeDemo obj3 = new VariableScopeDemo();
        
        // Each instance has its own copy
        obj1.instanceCounter = 10;
        obj2.instanceCounter = 20;
        obj3.instanceCounter = 30;
        
        System.out.println("  Object 1 instance counter: " + obj1.instanceCounter);
        System.out.println("  Object 2 instance counter: " + obj2.instanceCounter);
        System.out.println("  Object 3 instance counter: " + obj3.instanceCounter);
        
        // Static variable is shared
        System.out.println("  Shared static counter: " + staticCounter);
        System.out.println();
    }
    
    /**
     * Demonstrates method and block scope
     */
    static void demonstrateMethodScope() {
        System.out.println("3. Method and Block Scope:");
        
        // Method scope variable
        int methodVar = 100;
        System.out.println("  Method variable: " + methodVar);
        
        // if block scope
        if (methodVar > 50) {
            int ifVar = 200;  // Only visible in this if block
            System.out.println("  If block variable: " + ifVar);
            System.out.println("  Method variable in if: " + methodVar);
        }
        // ifVar is not accessible here
        
        // for loop scope
        for (int i = 0; i < 3; i++) {
            int loopVar = i * 10;  // Only visible in this loop
            System.out.println("  Loop " + i + ": loopVar = " + loopVar);
        }
        // i and loopVar are not accessible here
        
        // Nested blocks
        {
            int outerBlock = 300;
            System.out.println("  Outer block variable: " + outerBlock);
            
            {
                int innerBlock = 400;
                System.out.println("  Inner block variable: " + innerBlock);
                System.out.println("  Outer from inner: " + outerBlock);
            }
            // innerBlock is not accessible here
        }
        // outerBlock is not accessible here
        
        System.out.println("  Method variable still accessible: " + methodVar);
        System.out.println();
    }
    
    /**
     * Demonstrates variable shadowing
     */
    static void demonstrateShadowing() {
        System.out.println("4. Variable Shadowing:");
        
        int x = 10;  // Method variable
        System.out.println("  Outer x: " + x);
        
        {
            int x = 20;  // Shadows outer x
            System.out.println("  Inner x: " + x);
            
            {
                int x = 30;  // Shadows both outer x's
                System.out.println("  Deepest x: " + x);
            }
            
            System.out.println("  Inner x again: " + x);
        }
        
        System.out.println("  Outer x again: " + x);
        System.out.println();
    }
    
    /**
     * Demonstrates final variables in different scopes
     */
    static void demonstrateFinalScope() {
        System.out.println("5. Final Variables in Different Scopes:");
        
        // Final method variable
        final int finalMethodVar = 1000;
        System.out.println("  Final method variable: " + finalMethodVar);
        
        // Final in block
        {
            final int finalBlockVar = 2000;
            System.out.println("  Final block variable: " + finalBlockVar);
            
            // Try to modify (would cause compilation error)
            // finalBlockVar = 3000;  // Error: cannot assign a value to final variable
        }
        
        // Final reference variable
        final StringBuilder sb = new StringBuilder("Hello");
        sb.append(" World");  // Can modify the object
        System.out.println("  Final reference: " + sb.toString());
        // sb = new StringBuilder("New");  // Error: cannot reassign final reference
        
        System.out.println();
    }
    
    /**
     * Instance method to show instance variable access
     */
    public void instanceMethod() {
        instanceCounter++;
        staticCounter++;
        
        System.out.println("Instance method:");
        System.out.println("  Instance counter: " + instanceCounter);
        System.out.println("  Static counter: " + staticCounter);
    }
    
    /**
     * Demonstrates parameter scope
     */
    public void demonstrateParameterScope(int parameter) {
        System.out.println("Parameter scope:");
        System.out.println("  Parameter value: " + parameter);
        
        // Parameter is like a local variable
        int localVar = parameter * 2;
        System.out.println("  Local variable: " + localVar);
    }
    
    /**
     * Demonstrates try-catch-finally scope
     */
    public void demonstrateTryCatchScope() {
        System.out.println("Try-catch-finally scope:");
        
        try {
            int tryVar = 100;
            System.out.println("  Try variable: " + tryVar);
            throw new Exception("Test exception");
        } catch (Exception e) {
            int catchVar = 200;
            System.out.println("  Catch variable: " + catchVar);
            // tryVar is not accessible here
        } finally {
            int finallyVar = 300;
            System.out.println("  Finally variable: " + finallyVar);
            // tryVar and catchVar are not accessible here
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates scope in recursive calls
     */
    public int demonstrateRecursiveScope(int n) {
        if (n <= 0) {
            return 0;
        }
        
        int localSum = n;  // New local variable for each recursive call
        System.out.println("  Recursive call n=" + n + ", localSum=" + localSum);
        
        return localSum + demonstrateRecursiveScope(n - 1);
    }
    
    // Static nested class to demonstrate scope
    static class NestedClass {
        private static int nestedStatic = 1;
        private int nestedInstance = 2;
        
        public void displayNestedScope() {
            System.out.println("Nested class scope:");
            System.out.println("  Nested static: " + nestedStatic);
            System.out.println("  Nested instance: " + nestedInstance);
            System.out.println("  Outer static: " + staticCounter);
            // Cannot access outer instance variables directly
        }
    }
}
