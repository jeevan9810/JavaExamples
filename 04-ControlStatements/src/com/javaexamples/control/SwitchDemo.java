package com.javaexamples.control;

/**
 * SwitchDemo - Demonstrates switch control statements in Java
 * 
 * This program shows:
 * - Basic switch statement with int
 * - Switch with String (Java 7+)
 * - Switch with enum
 * - Switch with fall-through cases
 * - Switch without break (intentional)
 * - Enhanced switch expressions (Java 14+)
 * - Nested switch statements
 * - Real-world switch applications
 * - Best practices and common pitfalls
 * 
 * @author Java Examples
 * @version 1.0
 * @since 1.0
 */
public class SwitchDemo {
    
    /**
     * Main method to demonstrate switch statements
     * 
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        System.out.println("=== Switch Control Statements Demo ===\n");
        
        // Demonstrate basic switch with int
        demonstrateIntSwitch();
        
        // Show switch with String
        demonstrateStringSwitch();
        
        // Demonstrate switch with enum
        demonstrateEnumSwitch();
        
        // Show switch with fall-through
        demonstrateFallThrough();
        
        // Demonstrate switch expressions (Java 14+)
        demonstrateSwitchExpressions();
        
        // Show nested switch
        demonstrateNestedSwitch();
        
        // Real-world applications
        demonstrateRealWorldApplications();
        
        // Best practices
        demonstrateBestPractices();
    }
    
    /**
     * Demonstrates basic switch statement with int
     */
    private static void demonstrateIntSwitch() {
        System.out.println("1. Switch Statement with int:");
        
        int dayOfWeek = 3;
        System.out.println("Day of week: " + dayOfWeek);
        
        switch (dayOfWeek) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("Saturday");
                break;
            case 7:
                System.out.println("Sunday");
                break;
            default:
                System.out.println("Invalid day of week");
                break;
        }
        
        // Another example with month
        int month = 8;
        System.out.println("\nMonth: " + month);
        
        switch (month) {
            case 12:
            case 1:
            case 2:
                System.out.println("Season: Winter");
                break;
            case 3:
            case 4:
            case 5:
                System.out.println("Season: Spring");
                break;
            case 6:
            case 7:
            case 8:
                System.out.println("Season: Summer");
                break;
            case 9:
            case 10:
            case 11:
                System.out.println("Season: Fall");
                break;
            default:
                System.out.println("Invalid month");
                break;
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates switch statement with String (Java 7+)
     */
    private static void demonstrateStringSwitch() {
        System.out.println("2. Switch Statement with String:");
        
        String dayName = "Wednesday";
        System.out.println("Day name: " + dayName);
        
        switch (dayName.toLowerCase()) {
            case "monday":
                System.out.println("Start of work week");
                break;
            case "tuesday":
            case "wednesday":
            case "thursday":
                System.out.println("Middle of work week");
                break;
            case "friday":
                System.out.println("End of work week");
                break;
            case "saturday":
            case "sunday":
                System.out.println("Weekend");
                break;
            default:
                System.out.println("Invalid day name");
                break;
        }
        
        // Another example with command processing
        String command = "save";
        System.out.println("\nCommand: " + command);
        
        switch (command) {
            case "new":
                System.out.println("Creating new file");
                break;
            case "open":
                System.out.println("Opening file");
                break;
            case "save":
                System.out.println("Saving file");
                break;
            case "delete":
                System.out.println("Deleting file");
                break;
            case "exit":
                System.out.println("Exiting program");
                break;
            default:
                System.out.println("Unknown command: " + command);
                break;
        }
        
        // Case sensitivity example
        String browser = "Chrome";
        System.out.println("\nBrowser: " + browser);
        
        switch (browser) {
            case "chrome":
            case "Chrome":
                System.out.println("Google Chrome browser");
                break;
            case "firefox":
            case "Firefox":
                System.out.println("Mozilla Firefox browser");
                break;
            case "safari":
                System.out.println("Safari browser");
                break;
            case "edge":
                System.out.println("Microsoft Edge browser");
                break;
            default:
                System.out.println("Unknown browser");
                break;
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates switch statement with enum
     */
    private static void demonstrateEnumSwitch() {
        System.out.println("3. Switch Statement with enum:");
        
        // Define enum locally for demonstration
        enum TrafficLight {
            RED, YELLOW, GREEN
        }
        
        TrafficLight currentLight = TrafficLight.GREEN;
        System.out.println("Current traffic light: " + currentLight);
        
        switch (currentLight) {
            case RED:
                System.out.println("STOP - Do not cross");
                break;
            case YELLOW:
                System.out.println("CAUTION - Prepare to stop");
                break;
            case GREEN:
                System.out.println("GO - Safe to cross");
                break;
        }
        
        // Another enum example
        enum Priority {
            LOW, MEDIUM, HIGH, URGENT
        }
        
        Priority taskPriority = Priority.HIGH;
        System.out.println("\nTask priority: " + taskPriority);
        
        switch (taskPriority) {
            case LOW:
                System.out.println("Low priority - Handle when convenient");
                break;
            case MEDIUM:
                System.out.println("Medium priority - Handle today");
                break;
            case HIGH:
                System.out.println("High priority - Handle immediately");
                break;
            case URGENT:
                System.out.println("Urgent priority - Drop everything!");
                break;
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates switch with intentional fall-through
     */
    private static void demonstrateFallThrough() {
        System.out.println("4. Switch with Fall-Through:");
        
        int score = 85;
        System.out.println("Score: " + score);
        
        switch (score / 10) {
            case 10:
                System.out.println("Perfect score!");
                // Fall through
            case 9:
                System.out.println("Grade: A");
                break;
            case 8:
                System.out.println("Grade: B");
                break;
            case 7:
                System.out.println("Grade: C");
                break;
            case 6:
                System.out.println("Grade: D");
                break;
            default:
                if (score >= 0) {
                    System.out.println("Grade: F");
                } else {
                    System.out.println("Invalid score");
                }
                break;
        }
        
        // Another fall-through example
        int month = 2;
        int year = 2024;
        System.out.println("\nMonth: " + month + ", Year: " + year);
        
        switch (month) {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                System.out.println("Days in month: 31");
                break;
            case 4:
            case 6:
            case 9:
            case 11:
                System.out.println("Days in month: 30");
                break;
            case 2:
                // Check for leap year
                if ((year % 400 == 0) || (year % 100 != 0 && year % 4 == 0)) {
                    System.out.println("Days in month: 29 (Leap year)");
                } else {
                    System.out.println("Days in month: 28");
                }
                break;
            default:
                System.out.println("Invalid month");
                break;
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates switch expressions (Java 14+)
     */
    private static void demonstrateSwitchExpressions() {
        System.out.println("5. Switch Expressions (Java 14+):");
        
        int dayOfWeek = 5;
        String dayType = switch (dayOfWeek) {
            case 1, 2, 3, 4, 5 -> "Weekday";
            case 6, 7 -> "Weekend";
            default -> "Invalid day";
        };
        
        System.out.println("Day " + dayOfWeek + " is a " + dayType);
        
        // Another example with arrow syntax
        int score = 75;
        String grade = switch (score / 10) {
            case 10, 9 -> "A";
            case 8 -> "B";
            case 7 -> "C";
            case 6 -> "D";
            default -> {
                if (score >= 0) {
                    yield "F";
                } else {
                    yield "Invalid";
                }
            }
        };
        
        System.out.println("Score " + score + " gets grade: " + grade);
        
        // Switch expression with complex logic
        String browser = "Firefox";
        String recommendation = switch (browser.toLowerCase()) {
            case "chrome", "firefox", "edge" -> "Modern browser - Full support";
            case "safari" -> "Safari - Good for Apple devices";
            case "ie" -> "Internet Explorer - Consider upgrading";
            default -> "Unknown browser - Limited support";
        };
        
        System.out.println("Browser recommendation: " + recommendation);
        
        System.out.println();
    }
    
    /**
     * Demonstrates nested switch statements
     */
    private static void demonstrateNestedSwitch() {
        System.out.println("6. Nested Switch Statements:");
        
        int category = 2; // 1=Food, 2=Electronics, 3=Clothing
        int subcategory = 3; // Depends on category
        
        System.out.println("Category: " + category + ", Subcategory: " + subcategory);
        
        switch (category) {
            case 1: // Food
                System.out.println("Food Category:");
                switch (subcategory) {
                    case 1:
                        System.out.println("  Fruits");
                        break;
                    case 2:
                        System.out.println("  Vegetables");
                        break;
                    case 3:
                        System.out.println("  Dairy");
                        break;
                    default:
                        System.out.println("  Other food items");
                        break;
                }
                break;
                
            case 2: // Electronics
                System.out.println("Electronics Category:");
                switch (subcategory) {
                    case 1:
                        System.out.println("  Phones");
                        break;
                    case 2:
                        System.out.println("  Laptops");
                        break;
                    case 3:
                        System.out.println("  Tablets");
                        break;
                    default:
                        System.out.println("  Other electronics");
                        break;
                }
                break;
                
            case 3: // Clothing
                System.out.println("Clothing Category:");
                switch (subcategory) {
                    case 1:
                        System.out.println("  Shirts");
                        break;
                    case 2:
                        System.out.println("  Pants");
                        break;
                    case 3:
                        System.out.println("  Shoes");
                        break;
                    default:
                        System.out.println("  Other clothing");
                        break;
                }
                break;
                
            default:
                System.out.println("Invalid category");
                break;
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates real-world switch applications
     */
    private static void demonstrateRealWorldApplications() {
        System.out.println("7. Real-World Applications:");
        
        // ATM Machine menu
        System.out.println("ATM Machine Simulation:");
        int choice = 2;
        
        switch (choice) {
            case 1:
                System.out.println("  Checking balance...");
                break;
            case 2:
                System.out.println("  Withdrawing cash...");
                break;
            case 3:
                System.out.println("  Depositing cash...");
                break;
            case 4:
                System.out.println("  Transferring funds...");
                break;
            case 5:
                System.out.println("  Printing receipt...");
                break;
            default:
                System.out.println("  Invalid choice");
                break;
        }
        
        // HTTP status code handler
        System.out.println("\nHTTP Status Code Handler:");
        int statusCode = 404;
        
        switch (statusCode / 100) {
            case 1:
                System.out.println("  Informational response");
                break;
            case 2:
                System.out.println("  Success");
                break;
            case 3:
                System.out.println("  Redirection");
                break;
            case 4:
                System.out.println("  Client error");
                switch (statusCode) {
                    case 400:
                        System.out.println("    Bad Request");
                        break;
                    case 401:
                        System.out.println("    Unauthorized");
                        break;
                    case 403:
                        System.out.println("    Forbidden");
                        break;
                    case 404:
                        System.out.println("    Not Found");
                        break;
                    default:
                        System.out.println("    Other client error");
                        break;
                }
                break;
            case 5:
                System.out.println("  Server error");
                break;
            default:
                System.out.println("  Unknown status code");
                break;
        }
        
        // Game menu system
        System.out.println("\nGame Menu System:");
        String menuOption = "settings";
        
        switch (menuOption.toLowerCase()) {
            case "new game":
            case "start":
                System.out.println("  Starting new game...");
                break;
            case "load":
            case "continue":
                System.out.println("  Loading saved game...");
                break;
            case "settings":
            case "options":
                System.out.println("  Opening settings menu...");
                break;
            case "quit":
            case "exit":
                System.out.println("  Exiting game...");
                break;
            default:
                System.out.println("  Unknown menu option");
                break;
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates best practices for switch statements
     */
    private static void demonstrateBestPractices() {
        System.out.println("8. Best Practices:");
        
        // Practice 1: Always include default case
        int value = 5;
        switch (value) {
            case 1:
                System.out.println("Case 1");
                break;
            case 2:
                System.out.println("Case 2");
                break;
            default:
                System.out.println("Default case - Value: " + value);
                break;
        }
        
        // Practice 2: Use enum for type safety
        enum Status {
            PENDING, APPROVED, REJECTED
        }
        
        Status currentStatus = Status.APPROVED;
        System.out.println("\nStatus handling with enum:");
        switch (currentStatus) {
            case PENDING:
                System.out.println("  Request is pending");
                break;
            case APPROVED:
                System.out.println("  Request is approved");
                break;
            case REJECTED:
                System.out.println("  Request is rejected");
                break;
        }
        
        // Practice 3: Group related cases
        int month = 7;
        System.out.println("\nQuarter determination:");
        switch (month) {
            case 1: case 2: case 3:
                System.out.println("  Q1 (Jan-Mar)");
                break;
            case 4: case 5: case 6:
                System.out.println("  Q2 (Apr-Jun)");
                break;
            case 7: case 8: case 9:
                System.out.println("  Q3 (Jul-Sep)");
                break;
            case 10: case 11: case 12:
                System.out.println("  Q4 (Oct-Dec)");
                break;
            default:
                System.out.println("  Invalid month");
                break;
        }
        
        // Practice 4: Use switch expressions when possible (Java 14+)
        int day = 3;
        String dayName = switch (day) {
            case 1 -> "Monday";
            case 2 -> "Tuesday";
            case 3 -> "Wednesday";
            case 4 -> "Thursday";
            case 5 -> "Friday";
            case 6 -> "Saturday";
            case 7 -> "Sunday";
            default -> "Invalid day";
        };
        
        System.out.println("\nSwitch expression result:");
        System.out.println("  Day " + day + " is " + dayName);
        
        System.out.println();
    }
}
