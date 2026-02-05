package com.javaexamples.control;

/**
 * IfElseDemo - Demonstrates if-else control statements in Java
 * 
 * This program shows:
 * - Simple if statement
 * - if-else statement
 * - if-else if-else ladder
 * - Nested if statements
 * - Complex conditions with logical operators
 * - Real-world decision-making scenarios
 * - Best practices for conditional logic
 * 
 * @author Java Examples
 * @version 1.0
 * @since 1.0
 */
public class IfElseDemo {
    
    /**
     * Main method to demonstrate if-else statements
     * 
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        System.out.println("=== If-Else Control Statements Demo ===\n");
        
        // Demonstrate simple if statement
        demonstrateSimpleIf();
        
        // Show if-else statement
        demonstrateIfElse();
        
        // Demonstrate if-else if-else ladder
        demonstrateIfElseIfLadder();
        
        // Show nested if statements
        demonstrateNestedIf();
        
        // Complex conditions with logical operators
        demonstrateComplexConditions();
        
        // Real-world scenarios
        demonstrateRealWorldScenarios();
        
        // Best practices
        demonstrateBestPractices();
    }
    
    /**
     * Demonstrates simple if statement
     */
    private static void demonstrateSimpleIf() {
        System.out.println("1. Simple if Statement:");
        
        int age = 18;
        System.out.println("Age: " + age);
        
        // Simple if statement
        if (age >= 18) {
            System.out.println("You are eligible to vote!");
        }
        
        // Another example with different condition
        double temperature = 25.5;
        System.out.println("\nTemperature: " + temperature + "°C");
        
        if (temperature > 30.0) {
            System.out.println("It's very hot outside!");
        }
        
        if (temperature >= 20.0 && temperature <= 30.0) {
            System.out.println("The weather is pleasant!");
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates if-else statement
     */
    private static void demonstrateIfElse() {
        System.out.println("2. if-else Statement:");
        
        int score = 75;
        System.out.println("Score: " + score);
        
        // Simple if-else
        if (score >= 60) {
            System.out.println("Result: PASS");
        } else {
            System.out.println("Result: FAIL");
        }
        
        // Another example
        int number = 7;
        System.out.println("\nNumber: " + number);
        
        if (number % 2 == 0) {
            System.out.println("The number is EVEN");
        } else {
            System.out.println("The number is ODD");
        }
        
        // String example
        String username = "admin";
        System.out.println("\nUsername: " + username);
        
        if (username != null && !username.isEmpty()) {
            System.out.println("Username is valid");
        } else {
            System.out.println("Username is invalid");
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates if-else if-else ladder
     */
    private static void demonstrateIfElseIfLadder() {
        System.out.println("3. if-else if-else Ladder:");
        
        // Grade classification
        int marks = 85;
        System.out.println("Marks: " + marks);
        
        if (marks >= 90) {
            System.out.println("Grade: A (Excellent)");
        } else if (marks >= 80) {
            System.out.println("Grade: B (Very Good)");
        } else if (marks >= 70) {
            System.out.println("Grade: C (Good)");
        } else if (marks >= 60) {
            System.out.println("Grade: D (Average)");
        } else if (marks >= 50) {
            System.out.println("Grade: E (Below Average)");
        } else {
            System.out.println("Grade: F (Fail)");
        }
        
        // Temperature description
        double temp = 15.0;
        System.out.println("\nTemperature: " + temp + "°C");
        
        if (temp > 35.0) {
            System.out.println("Description: Extremely Hot");
        } else if (temp > 30.0) {
            System.out.println("Description: Hot");
        } else if (temp > 25.0) {
            System.out.println("Description: Warm");
        } else if (temp > 20.0) {
            System.out.println("Description: Mild");
        } else if (temp > 15.0) {
            System.out.println("Description: Cool");
        } else if (temp > 10.0) {
            System.out.println("Description: Cold");
        } else {
            System.out.println("Description: Very Cold");
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates nested if statements
     */
    private static void demonstrateNestedIf() {
        System.out.println("4. Nested if Statements:");
        
        // Student eligibility example
        int age = 20;
        double gpa = 3.8;
        boolean hasCompletedPrerequisites = true;
        
        System.out.println("Age: " + age);
        System.out.println("GPA: " + gpa);
        System.out.println("Completed Prerequisites: " + hasCompletedPrerequisites);
        
        if (age >= 18) {
            System.out.println("Age requirement met");
            
            if (gpa >= 3.5) {
                System.out.println("GPA requirement met");
                
                if (hasCompletedPrerequisites) {
                    System.out.println("✓ Eligible for advanced course");
                } else {
                    System.out.println("✗ Not eligible: Prerequisites not completed");
                }
            } else {
                System.out.println("✗ Not eligible: GPA too low");
            }
        } else {
            System.out.println("✗ Not eligible: Age requirement not met");
        }
        
        // Banking example
        double balance = 1500.0;
        boolean isPremiumCustomer = true;
        int accountAge = 5; // years
        
        System.out.println("\nBank Account Analysis:");
        System.out.println("Balance: $" + balance);
        System.out.println("Premium Customer: " + isPremiumCustomer);
        System.out.println("Account Age: " + accountAge + " years");
        
        if (balance > 1000) {
            System.out.println("Balance requirement met");
            
            if (isPremiumCustomer) {
                System.out.println("Premium customer confirmed");
                
                if (accountAge >= 3) {
                    System.out.println("✓ Eligible for premium credit card");
                } else {
                    System.out.println("✗ Not eligible: Account too new");
                }
            } else {
                System.out.println("Not a premium customer");
            }
        } else {
            System.out.println("✗ Not eligible: Insufficient balance");
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates complex conditions with logical operators
     */
    private static void demonstrateComplexConditions() {
        System.out.println("5. Complex Conditions with Logical Operators:");
        
        // Loan eligibility
        int age = 30;
        double income = 75000.0;
        int creditScore = 720;
        boolean hasStableJob = true;
        
        System.out.println("Loan Application:");
        System.out.println("Age: " + age);
        System.out.println("Income: $" + income);
        System.out.println("Credit Score: " + creditScore);
        System.out.println("Stable Job: " + hasStableJob);
        
        // Complex condition with AND operator
        if (age >= 21 && age <= 60 && income >= 50000 && creditScore >= 650 && hasStableJob) {
            System.out.println("✓ Loan Approved");
        } else {
            System.out.println("✗ Loan Rejected");
            
            // Provide specific reasons
            if (age < 21 || age > 60) {
                System.out.println("  - Age requirement not met (21-60)");
            }
            if (income < 50000) {
                System.out.println("  - Income requirement not met (minimum $50,000)");
            }
            if (creditScore < 650) {
                System.out.println("  - Credit score requirement not met (minimum 650)");
            }
            if (!hasStableJob) {
                System.out.println("  - Stable job requirement not met");
            }
        }
        
        // Discount eligibility with OR operator
        boolean isStudent = false;
        boolean isSenior = true;
        boolean isVeteran = false;
        
        System.out.println("\nDiscount Eligibility:");
        System.out.println("Student: " + isStudent);
        System.out.println("Senior: " + isSenior);
        System.out.println("Veteran: " + isVeteran);
        
        if (isStudent || isSenior || isVeteran) {
            System.out.println("✓ Eligible for discount");
            
            if (isStudent) System.out.println("  - Student discount applied");
            if (isSenior) System.out.println("  - Senior discount applied");
            if (isVeteran) System.out.println("  - Veteran discount applied");
        } else {
            System.out.println("✗ Not eligible for discount");
        }
        
        // Complex condition with NOT operator
        String username = "user123";
        boolean isAccountActive = false;
        boolean hasUnpaidBills = false;
        
        System.out.println("\nService Access:");
        System.out.println("Username: " + username);
        System.out.println("Account Active: " + isAccountActive);
        System.out.println("Unpaid Bills: " + hasUnpaidBills);
        
        if (username != null && !username.isEmpty() && isAccountActive && !hasUnpaidBills) {
            System.out.println("✓ Full access granted");
        } else {
            System.out.println("✗ Access restricted");
            
            if (username == null || username.isEmpty()) {
                System.out.println("  - Invalid username");
            }
            if (!isAccountActive) {
                System.out.println("  - Account is not active");
            }
            if (hasUnpaidBills) {
                System.out.println("  - Unpaid bills exist");
            }
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates real-world scenarios
     */
    private static void demonstrateRealWorldScenarios() {
        System.out.println("6. Real-World Scenarios:");
        
        // E-commerce order processing
        double orderAmount = 150.0;
        boolean isPrimeMember = true;
        String shippingState = "CA";
        
        System.out.println("E-commerce Order:");
        System.out.println("Order Amount: $" + orderAmount);
        System.out.println("Prime Member: " + isPrimeMember);
        System.out.println("Shipping State: " + shippingState);
        
        // Calculate shipping cost
        double shippingCost = 0.0;
        
        if (isPrimeMember) {
            shippingCost = 0.0;
            System.out.println("Free shipping (Prime member)");
        } else if (orderAmount >= 100.0) {
            shippingCost = 0.0;
            System.out.println("Free shipping (Order over $100)");
        } else if (shippingState.equals("CA") || shippingState.equals("TX") || shippingState.equals("FL")) {
            shippingCost = 5.0;
            System.out.println("Reduced shipping ($5.00)");
        } else {
            shippingCost = 10.0;
            System.out.println("Standard shipping ($10.00)");
        }
        
        double totalAmount = orderAmount + shippingCost;
        System.out.println("Total Amount: $" + String.format("%.2f", totalAmount));
        
        // Game character status
        int health = 75;
        int mana = 30;
        boolean hasWeapon = true;
        boolean hasArmor = false;
        
        System.out.println("\nGame Character Status:");
        System.out.println("Health: " + health + "/100");
        System.out.println("Mana: " + mana + "/100");
        System.out.println("Has Weapon: " + hasWeapon);
        System.out.println("Has Armor: " + hasArmor);
        
        if (health <= 0) {
            System.out.println("Status: Dead");
        } else if (health <= 30) {
            System.out.println("Status: Critical");
            if (hasWeapon) {
                System.out.println("  Can still fight with weapon");
            } else {
                System.out.println("  Should retreat");
            }
        } else if (health <= 60) {
            System.out.println("Status: Injured");
            if (hasArmor) {
                System.out.println("  Armor provides protection");
            }
        } else {
            System.out.println("Status: Healthy");
        }
        
        if (mana >= 50) {
            System.out.println("Can cast powerful spells");
        } else if (mana >= 20) {
            System.out.println("Can cast basic spells");
        } else {
            System.out.println("Low mana - need rest");
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates best practices for if-else statements
     */
    private static void demonstrateBestPractices() {
        System.out.println("7. Best Practices:");
        
        // Practice 1: Handle null checks first
        String input = null;
        
        System.out.println("Null Check Practice:");
        System.out.println("Input: " + input);
        
        // Good: Check for null first
        if (input != null && input.length() > 0) {
            System.out.println("Input length: " + input.length());
        } else {
            System.out.println("Input is null or empty");
        }
        
        // Practice 2: Use early returns for clarity
        System.out.println("\nEarly Return Practice:");
        validateAge(25);
        validateAge(15);
        
        // Practice 3: Avoid deep nesting
        System.out.println("\nAvoid Deep Nesting:");
        checkPermissions(true, true, false);
        
        // Practice 4: Use meaningful variable names
        System.out.println("\nMeaningful Variable Names:");
        boolean isUserAuthenticated = true;
        boolean hasSufficientPermissions = false;
        boolean isResourceAvailable = true;
        
        if (isUserAuthenticated && hasSufficientPermissions && isResourceAvailable) {
            System.out.println("✓ Access granted to resource");
        } else {
            System.out.println("✗ Access denied");
        }
        
        System.out.println();
    }
    
    /**
     * Helper method demonstrating early return pattern
     */
    private static void validateAge(int age) {
        System.out.println("Validating age: " + age);
        
        // Early return if invalid
        if (age < 0) {
            System.out.println("  ✗ Invalid age: cannot be negative");
            return;
        }
        
        if (age < 18) {
            System.out.println("  ✗ Too young to vote");
            return;
        }
        
        if (age > 120) {
            System.out.println("  ✗ Invalid age: exceeds reasonable limit");
            return;
        }
        
        System.out.println("  ✓ Valid age for voting");
    }
    
    /**
     * Helper method demonstrating flat conditional structure
     */
    private static void checkPermissions(boolean isAuthenticated, boolean hasPermission, boolean isResourceAvailable) {
        System.out.println("Checking permissions:");
        System.out.println("  Authenticated: " + isAuthenticated);
        System.out.println("  Has Permission: " + hasPermission);
        System.out.println("  Resource Available: " + isResourceAvailable);
        
        // Flatten nested conditions using early returns
        if (!isAuthenticated) {
            System.out.println("  ✗ Not authenticated");
            return;
        }
        
        if (!hasPermission) {
            System.out.println("  ✗ No permission");
            return;
        }
        
        if (!isResourceAvailable) {
            System.out.println("  ✗ Resource not available");
            return;
        }
        
        System.out.println("  ✓ Access granted");
    }
}
