package com.javaexamples.operators;

/**
 * LogicalOperators - Demonstrates logical operations in Java
 * 
 * This program shows:
 * - Logical AND (&&) operator
 * - Logical OR (||) operator  
 * - Logical NOT (!) operator
 * - Short-circuit evaluation
 * - Bitwise logical operators (&, |, ^)
 * - Truth tables
 * - Complex logical expressions
 * - Real-world decision-making scenarios
 * 
 * @author Java Examples
 * @version 1.0
 * @since 1.0
 */
public class LogicalOperators {
    
    /**
     * Main method to demonstrate logical operators
     * 
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        System.out.println("=== Logical Operators Demo ===\n");
        
        // Demonstrate basic logical operators
        demonstrateBasicLogicalOperators();
        
        // Show truth tables
        demonstrateTruthTables();
        
        // Demonstrate short-circuit evaluation
        demonstrateShortCircuitEvaluation();
        
        // Show bitwise logical operators
        demonstrateBitwiseLogicalOperators();
        
        // Complex logical expressions
        demonstrateComplexExpressions();
        
        // Real-world scenarios
        demonstrateRealWorldScenarios();
        
        // Common patterns and idioms
        demonstrateCommonPatterns();
    }
    
    /**
     * Demonstrates basic logical operators
     */
    private static void demonstrateBasicLogicalOperators() {
        System.out.println("1. Basic Logical Operators:");
        
        boolean a = true, b = false;
        
        System.out.println("Variables: a = " + a + ", b = " + b);
        
        // Logical AND (&&)
        System.out.println("\nLogical AND (&&):");
        System.out.println("  a && b: " + (a && b));  // true && false = false
        System.out.println("  a && a: " + (a && a));  // true && true = true
        System.out.println("  b && b: " + (b && b));  // false && false = false
        
        // Logical OR (||)
        System.out.println("\nLogical OR (||):");
        System.out.println("  a || b: " + (a || b));  // true || false = true
        System.out.println("  a || a: " + (a || a));  // true || true = true
        System.out.println("  b || b: " + (b || b));  // false || false = false
        
        // Logical NOT (!)
        System.out.println("\nLogical NOT (!):");
        System.out.println("  !a: " + (!a));  // !true = false
        System.out.println("  !b: " + (!b));  // !false = true
        System.out.println("  !!a: " + (!!a)); // !!true = true
        
        // Double negation
        System.out.println("\nDouble Negation:");
        System.out.println("  !!a: " + (!!a));  // Same as original
        System.out.println("  !!b: " + (!!b));  // Same as original
        
        System.out.println();
    }
    
    /**
     * Displays truth tables for all logical operators
     */
    private static void demonstrateTruthTables() {
        System.out.println("2. Truth Tables:");
        
        boolean[] values = {true, false};
        
        System.out.println("AND (&&) Truth Table:");
        System.out.println("  A     B     | A && B");
        System.out.println("  ---------------------");
        for (boolean a : values) {
            for (boolean b : values) {
                System.out.println("  " + formatBool(a) + "   " + formatBool(b) + "   |   " + formatBool(a && b));
            }
        }
        
        System.out.println("\nOR (||) Truth Table:");
        System.out.println("  A     B     | A || B");
        System.out.println("  ---------------------");
        for (boolean a : values) {
            for (boolean b : values) {
                System.out.println("  " + formatBool(a) + "   " + formatBool(b) + "   |   " + formatBool(a || b));
            }
        }
        
        System.out.println("\nNOT (!) Truth Table:");
        System.out.println("  A     | !A");
        System.out.println("  -----------");
        for (boolean a : values) {
            System.out.println("  " + formatBool(a) + "   |   " + formatBool(!a));
        }
        
        System.out.println();
    }
    
    /**
     * Helper method to format boolean values for truth tables
     */
    private static String formatBool(boolean b) {
        return b ? "true" : "false";
    }
    
    /**
     * Demonstrates short-circuit evaluation
     */
    private static void demonstrateShortCircuitEvaluation() {
        System.out.println("3. Short-Circuit Evaluation:");
        
        // AND short-circuit: if first operand is false, second is not evaluated
        System.out.println("AND (&&) Short-Circuit:");
        System.out.println("  false && expensiveOperation(): " + 
            (false && expensiveOperation("AND")));  // Second method not called
        
        System.out.println("  true && expensiveOperation(): " + 
            (true && expensiveOperation("AND")));   // Second method is called
        
        // OR short-circuit: if first operand is true, second is not evaluated
        System.out.println("\nOR (||) Short-Circuit:");
        System.out.println("  true || expensiveOperation(): " + 
            (true || expensiveOperation("OR")));    // Second method not called
        
        System.out.println("  false || expensiveOperation(): " + 
            (false || expensiveOperation("OR")));   // Second method is called
        
        // Practical example: null checking
        String text = null;
        System.out.println("\nPractical Example - Null Checking:");
        System.out.println("  Safe null check: " + 
            (text != null && text.length() > 0));  // Safe due to short-circuit
        
        text = "Hello";
        System.out.println("  With valid string: " + 
            (text != null && text.length() > 0));  // Both conditions evaluated
        
        System.out.println();
    }
    
    /**
     * Expensive operation method for demonstrating short-circuit
     */
    private static boolean expensiveOperation(String operator) {
        System.out.println("    [expensiveOperation() called for " + operator + "]");
        return true;
    }
    
    /**
     * Demonstrates bitwise logical operators
     */
    private static void demonstrateBitwiseLogicalOperators() {
        System.out.println("4. Bitwise Logical Operators:");
        
        boolean a = true, b = false;
        
        // Bitwise AND (&) - always evaluates both operands
        System.out.println("Bitwise AND (&):");
        System.out.println("  false & expensiveOperation(): " + 
            (false & expensiveOperation("Bitwise AND")));  // Still calls second method
        
        // Bitwise OR (|) - always evaluates both operands
        System.out.println("\nBitwise OR (|):");
        System.out.println("  true | expensiveOperation(): " + 
            (true | expensiveOperation("Bitwise OR")));   // Still calls second method
        
        // Bitwise XOR (^)
        System.out.println("\nBitwise XOR (^):");
        System.out.println("  true ^ true: " + (true ^ true));    // false
        System.out.println("  true ^ false: " + (true ^ false));   // true
        System.out.println("  false ^ true: " + (false ^ true));   // true
        System.out.println("  false ^ false: " + (false ^ false)); // false
        
        // Comparison table
        System.out.println("\nComparison: Logical vs Bitwise");
        System.out.println("  true && false: " + (true && false) + " | true & false: " + (true & false));
        System.out.println("  true || false: " + (true || false) + " | true | false: " + (true | false));
        System.out.println("  true ^ false: " + (true ^ false));
        
        System.out.println();
    }
    
    /**
     * Demonstrates complex logical expressions
     */
    private static void demonstrateComplexExpressions() {
        System.out.println("5. Complex Logical Expressions:");
        
        boolean a = true, b = false, c = true;
        
        // Multiple AND operations
        System.out.println("Multiple AND:");
        System.out.println("  true && false && true: " + (a && b && c));
        
        // Multiple OR operations
        System.out.println("\nMultiple OR:");
        System.out.println("  true || false || true: " + (a || b || c));
        
        // Mixed operations
        System.out.println("\nMixed Operations:");
        System.out.println("  true && false || true: " + (a && b || c));  // (true && false) || true = true
        System.out.println("  true || false && true: " + (a || b && c));  // true || (false && true) = true
        
        // With parentheses
        System.out.println("\nWith Parentheses:");
        System.out.println("  (true || false) && true: " + ((a || b) && c));  // (true) && true = true
        System.out.println("  true && (false || true): " + (a && (b || c)));  // true && (true) = true
        
        // De Morgan's Laws demonstration
        System.out.println("\nDe Morgan's Laws:");
        System.out.println("  !(a && b) == (!a || !b): " + (!(a && b) == (!a || !b)));
        System.out.println("  !(a || b) == (!a && !b): " + (!(a || b) == (!a && !b)));
        
        // Complex expression with negation
        System.out.println("\nComplex with Negation:");
        System.out.println("  !(a && b) || c: " + (!(a && b) || c));
        System.out.println("  !a && !b || c: " + (!a && !b || c));
        
        System.out.println();
    }
    
    /**
     * Demonstrates real-world scenarios using logical operators
     */
    private static void demonstrateRealWorldScenarios() {
        System.out.println("6. Real-World Scenarios:");
        
        // User authentication
        String username = "admin";
        String password = "secret123";
        boolean accountActive = true;
        
        boolean isAuthenticated = username.equals("admin") && 
                               password.equals("secret123") && 
                               accountActive;
        
        System.out.println("User Authentication:");
        System.out.println("  Username: " + username);
        System.out.println("  Password: " + "*".repeat(password.length()));
        System.out.println("  Account Active: " + accountActive);
        System.out.println("  Is Authenticated: " + isAuthenticated);
        
        // E-commerce order validation
        boolean itemInStock = true;
        boolean paymentValid = true;
        boolean shippingAddressValid = false;
        boolean userVerified = true;
        
        boolean canProcessOrder = itemInStock && 
                                paymentValid && 
                                shippingAddressValid && 
                                userVerified;
        
        System.out.println("\nE-commerce Order Validation:");
        System.out.println("  Item in Stock: " + itemInStock);
        System.out.println("  Payment Valid: " + paymentValid);
        System.out.println("  Shipping Address Valid: " + shippingAddressValid);
        System.out.println("  User Verified: " + userVerified);
        System.out.println("  Can Process Order: " + canProcessOrder);
        
        // Game character abilities
        boolean hasSword = true;
        boolean hasMagic = false;
        boolean hasKey = true;
        boolean levelComplete = false;
        
        boolean canFightDragon = hasSword || hasMagic;
        boolean canOpenTreasure = hasKey && !levelComplete;
        
        System.out.println("\nGame Character Abilities:");
        System.out.println("  Has Sword: " + hasSword);
        System.out.println("  Has Magic: " + hasMagic);
        System.out.println("  Has Key: " + hasKey);
        System.out.println("  Level Complete: " + levelComplete);
        System.out.println("  Can Fight Dragon: " + canFightDragon);
        System.out.println("  Can Open Treasure: " + canOpenTreasure);
        
        // Access control system
        boolean isEmployee = true;
        boolean isManager = false;
        boolean hasClearance = true;
        boolean duringBusinessHours = true;
        
        boolean canAccess = (isEmployee || isManager) && 
                           hasClearance && 
                           duringBusinessHours;
        
        System.out.println("\nAccess Control System:");
        System.out.println("  Is Employee: " + isEmployee);
        System.out.println("  Is Manager: " + isManager);
        System.out.println("  Has Clearance: " + hasClearance);
        System.out.println("  During Business Hours: " + duringBusinessHours);
        System.out.println("  Can Access: " + canAccess);
        
        System.out.println();
    }
    
    /**
     * Demonstrates common logical patterns and idioms
     */
    private static void demonstrateCommonPatterns() {
        System.out.println("7. Common Logical Patterns:");
        
        // Range checking
        int age = 25;
        boolean isTeenager = age >= 13 && age <= 19;
        boolean isAdult = age >= 18;
        boolean isSenior = age >= 65;
        
        System.out.println("Range Checking (age = " + age + "):");
        System.out.println("  Is Teenager (13-19): " + isTeenager);
        System.out.println("  Is Adult (18+): " + isAdult);
        System.out.println("  Is Senior (65+): " + isSenior);
        
        // Validation pattern
        String input = "user123";
        boolean isValidInput = input != null && 
                             !input.isEmpty() && 
                             input.length() >= 3 && 
                             input.matches("[a-zA-Z0-9]+");
        
        System.out.println("\nValidation Pattern:");
        System.out.println("  Input: " + input);
        System.out.println("  Is Valid: " + isValidInput);
        
        // Toggle pattern
        boolean flag = true;
        flag = !flag;  // Toggle
        System.out.println("\nToggle Pattern:");
        System.out.println("  Original flag: " + !flag);
        System.out.println("  After toggle: " + flag);
        
        // Conditional assignment without if
        int x = 10, y = 20;
        boolean xGreater = x > y;
        System.out.println("\nConditional Assignment:");
        System.out.println("  x > y: " + xGreater);
        
        // Exclusive conditions
        int score = 85;
        boolean isExcellent = score >= 90;
        boolean isGood = score >= 80 && !isExcellent;
        boolean isAverage = score >= 70 && !isExcellent && !isGood;
        
        System.out.println("\nExclusive Conditions (score = " + score + "):");
        System.out.println("  Is Excellent (90+): " + isExcellent);
        System.out.println("  Is Good (80-89): " + isGood);
        System.out.println("  Is Average (70-79): " + isAverage);
        
        // Null-safe operations
        String text = "Hello";
        boolean hasText = text != null && !text.trim().isEmpty();
        
        System.out.println("\nNull-Safe Operations:");
        System.out.println("  Text: " + text);
        System.out.println("  Has Text: " + hasText);
        
        System.out.println();
    }
    
    /**
     * Demonstrates logical operator precedence
     */
    public static void demonstratePrecedence() {
        System.out.println("8. Logical Operator Precedence:");
        
        boolean a = true, b = false, c = true;
        
        // Precedence: ! > && > ||
        System.out.println("Precedence Examples (a = " + a + ", b = " + b + ", c = " + c + "):");
        
        // ! has highest precedence
        boolean result1 = !a && b;  // (!a) && b = false && false = false
        System.out.println("  !a && b: " + result1);
        
        // && has higher precedence than ||
        boolean result2 = a || b && c;  // a || (b && c) = true || false = true
        System.out.println("  a || b && c: " + result2);
        
        // With parentheses to override precedence
        boolean result3 = (a || b) && c;  // (true || false) && true = true && true = true
        System.out.println("  (a || b) && c: " + result3);
        
        // Complex expression
        boolean result4 = !a || b && c || a && !b;  // !a || (b && c) || (a && !b)
        System.out.println("  !a || b && c || a && !b: " + result4);
        
        System.out.println();
    }
}
