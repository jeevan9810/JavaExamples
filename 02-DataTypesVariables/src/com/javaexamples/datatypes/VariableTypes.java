package com.javaexamples.datatypes;

/**
 * VariableTypes - Demonstrates different types of variables in Java
 * 
 * This program shows:
 * - Local variables
 * - Instance variables
 * - Static variables
 * - Variable scope and lifetime
 * - Memory allocation differences
 * - Initialization behavior
 * 
 * @author Java Examples
 * @version 1.0
 * @since 1.0
 */
public class VariableTypes {
    
    // Static variable - shared among all instances
    private static int staticCounter = 0;
    private static String className = "VariableTypes";
    
    // Instance variables - each object has its own copy
    private int instanceId;
    private String instanceName;
    private boolean isActive;
    
    // Final instance variable - must be initialized once
    private final int finalInstanceId;
    
    // Static final variable - constant
    public static final int MAX_INSTANCES = 100;
    
    /**
     * Constructor - demonstrates instance variable initialization
     * 
     * @param name Name for this instance
     */
    public VariableTypes(String name) {
        // Initialize instance variables
        this.instanceId = ++staticCounter;  // Use static counter
        this.instanceName = name;
        this.isActive = true;
        this.finalInstanceId = this.instanceId;  // Initialize final variable
        
        System.out.println("Created instance: " + instanceName + " (ID: " + instanceId + ")");
    }
    
    /**
     * Main method to demonstrate variable types
     * 
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        System.out.println("=== Variable Types Demo ===\n");
        
        // Demonstrate static variables
        demonstrateStaticVariables();
        
        // Create instances to show instance variables
        VariableTypes obj1 = new VariableTypes("Object1");
        VariableTypes obj2 = new VariableTypes("Object2");
        VariableTypes obj3 = new VariableTypes("Object3");
        
        // Demonstrate instance variables
        demonstrateInstanceVariables(obj1, obj2, obj3);
        
        // Demonstrate local variables
        demonstrateLocalVariables(obj1);
        
        // Show variable scope
        demonstrateVariableScope();
        
        // Demonstrate final variables
        demonstrateFinalVariables();
    }
    
    /**
     * Demonstrates static variables
     */
    private static void demonstrateStaticVariables() {
        System.out.println("1. Static Variables:");
        System.out.println("Class name: " + className);
        System.out.println("Static counter: " + staticCounter);
        System.out.println("Max instances: " + MAX_INSTANCES);
        System.out.println("Memory location: Shared among all instances (static area)");
        System.out.println();
    }
    
    /**
     * Demonstrates instance variables
     */
    private static void demonstrateInstanceVariables(VariableTypes obj1, VariableTypes obj2, VariableTypes obj3) {
        System.out.println("2. Instance Variables:");
        
        // Display each object's instance variables
        obj1.displayInstanceInfo();
        obj2.displayInstanceInfo();
        obj3.displayInstanceInfo();
        
        System.out.println("Memory location: Each object has its own copy (heap)");
        System.out.println("Total instances created: " + staticCounter);
        System.out.println();
    }
    
    /**
     * Displays instance information for this object
     */
    public void displayInstanceInfo() {
        System.out.println("Instance " + instanceId + ":");
        System.out.println("  Name: " + instanceName);
        System.out.println("  Final ID: " + finalInstanceId);
        System.out.println("  Active: " + isActive);
    }
    
    /**
     * Demonstrates local variables
     */
    private static void demonstrateLocalVariables(VariableTypes obj) {
        System.out.println("3. Local Variables:");
        
        // Local variables - must be initialized before use
        int localInt = 100;
        double localDouble = 3.14;
        String localString = "Local variable";
        boolean localBoolean = true;
        
        System.out.println("Local int: " + localInt);
        System.out.println("Local double: " + localDouble);
        System.out.println("Local string: " + localString);
        System.out.println("Local boolean: " + localBoolean);
        
        // Local variables in a block
        {
            int blockVariable = 200;
            System.out.println("Block variable: " + blockVariable);
        }
        // blockVariable is not accessible here - out of scope
        
        // Method parameters are also local variables
        obj.processLocalVariables(localInt, localDouble);
        
        System.out.println("Memory location: Stack memory");
        System.out.println();
    }
    
    /**
     * Method that uses local variables and parameters
     * 
     * @param param1 First parameter (local variable)
     * @param param2 Second parameter (local variable)
     */
    public void processLocalVariables(int param1, double param2) {
        // Parameters are local variables
        System.out.println("Processing local variables:");
        System.out.println("  Parameter 1: " + param1);
        System.out.println("  Parameter 2: " + param2);
        
        // Local variable inside method
        String methodLocal = "Method local variable";
        System.out.println("  Method local: " + methodLocal);
    }
    
    /**
     * Demonstrates variable scope
     */
    private static void demonstrateVariableScope() {
        System.out.println("4. Variable Scope:");
        
        int outerVar = 10;  // Method scope
        
        if (outerVar > 5) {
            int blockVar = 20;  // Block scope
            System.out.println("Outer variable: " + outerVar);
            System.out.println("Block variable: " + blockVar);
        }
        // blockVar is not accessible here
        
        for (int i = 0; i < 3; i++) {
            int loopVar = i * 10;  // Loop scope
            System.out.println("Loop iteration " + i + ": " + loopVar);
        }
        // i and loopVar are not accessible here
        
        System.out.println();
    }
    
    /**
     * Demonstrates final variables
     */
    private static void demonstrateFinalVariables() {
        System.out.println("5. Final Variables:");
        
        // Final local variable
        final int finalLocal = 1000;
        System.out.println("Final local variable: " + finalLocal);
        
        // Final reference variable
        final StringBuilder finalRef = new StringBuilder("Hello");
        finalRef.append(" World");  // Can modify the object
        System.out.println("Final reference: " + finalRef.toString());
        // finalRef = new StringBuilder("New");  // Error: cannot reassign
        
        // Final array
        final int[] finalArray = {1, 2, 3};
        finalArray[0] = 100;  // Can modify array contents
        System.out.println("Final array first element: " + finalArray[0]);
        // finalArray = new int[4];  // Error: cannot reassign
        
        System.out.println();
    }
    
    /**
     * Instance method that demonstrates using different variable types
     */
    public void demonstrateMixedVariables() {
        // Local variable
        int localCounter = 0;
        
        // Using instance variable
        System.out.println("Instance ID: " + this.instanceId);
        
        // Using static variable
        System.out.println("Static counter: " + staticCounter);
        
        // Using local variable
        System.out.println("Local counter: " + localCounter);
        
        // Modifying instance variable
        this.isActive = !this.isActive;
        System.out.println("Active status: " + this.isActive);
    }
    
    /**
     * Static method to show static variable behavior
     */
    public static void showStaticBehavior() {
        // Can only access static variables directly
        System.out.println("Static class name: " + className);
        System.out.println("Static counter: " + staticCounter);
        
        // Cannot access instance variables directly
        // System.out.println(instanceId);  // Error: cannot make static reference
        
        // Need to create an instance to access instance variables
        VariableTypes temp = new VariableTypes("Temp");
        System.out.println("Instance ID via object: " + temp.instanceId);
    }
    
    /**
     * Demonstrates variable lifetime
     */
    public void demonstrateVariableLifetime() {
        System.out.println("=== Variable Lifetime Demo ===");
        
        // Local variable - created when method is called
        int methodLocal = 50;
        System.out.println("Method local created: " + methodLocal);
        
        // Block scope
        {
            int blockLocal = 60;
            System.out.println("Block local created: " + blockLocal);
        } // blockLocal destroyed here
        
        // Try-catch block
        try {
            int tryLocal = 70;
            System.out.println("Try block local created: " + tryLocal);
            throw new Exception("Test exception");
        } catch (Exception e) {
            int catchLocal = 80;
            System.out.println("Catch block local created: " + catchLocal);
        } // tryLocal and catchLocal destroyed here
        
        System.out.println("Method local still exists: " + methodLocal);
    } // methodLocal destroyed here
    
    // Getters and setters for instance variables
    public int getInstanceId() {
        return instanceId;
    }
    
    public String getInstanceName() {
        return instanceName;
    }
    
    public boolean isActive() {
        return isActive;
    }
    
    public void setActive(boolean active) {
        isActive = active;
    }
    
    public static int getStaticCounter() {
        return staticCounter;
    }
    
    public static String getClassName() {
        return className;
    }
}
