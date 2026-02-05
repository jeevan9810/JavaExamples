/**
 * DataTypeExamples - Practical examples of data types usage
 * 
 * This file demonstrates real-world scenarios where different data types
 * are used appropriately, showing best practices and common patterns.
 */

public class DataTypeExamples {
    
    public static void main(String[] args) {
        System.out.println("=== Real-World Data Type Examples ===\n");
        
        // Example 1: Student Information System
        demonstrateStudentSystem();
        
        // Example 2: Banking Application
        demonstrateBankingSystem();
        
        // Example 3: Temperature Converter
        demonstrateTemperatureConverter();
        
        // Example 4: Product Inventory
        demonstrateInventorySystem();
        
        // Example 5: User Authentication
        demonstrateAuthentication();
    }
    
    /**
     * Example 1: Student Information System
     * Shows appropriate use of different data types for student data
     */
    static void demonstrateStudentSystem() {
        System.out.println("1. Student Information System:");
        
        // Student ID - use int for moderate numbers
        int studentId = 2024001;
        
        // Age - use byte (0-127 is sufficient for student ages)
        byte age = 20;
        
        // GPA - use double for precision
        double gpa = 3.85;
        
        // Grade level - use short
        short gradeLevel = 12;
        
        // Is active student - use boolean
        boolean isActive = true;
        
        // Student name - use String
        String studentName = "John Doe";
        
        // Student initials - use char
        char initial = 'J';
        
        // Student ID for database - use long for very large numbers
        long databaseId = 123456789012345L;
        
        System.out.println("  Student ID: " + studentId);
        System.out.println("  Age: " + age);
        System.out.println("  GPA: " + gpa);
        System.out.println("  Grade Level: " + gradeLevel);
        System.out.println("  Active: " + isActive);
        System.out.println("  Name: " + studentName);
        System.out.println("  Initial: " + initial);
        System.out.println("  Database ID: " + databaseId);
        System.out.println();
    }
    
    /**
     * Example 2: Banking Application
     * Shows careful consideration of numeric types for financial calculations
     */
    static void demonstrateBankingSystem() {
        System.out.println("2. Banking Application:");
        
        // Account number - use long for large account numbers
        long accountNumber = 1234567890L;
        
        // Balance - use double (in real apps, use BigDecimal for precision)
        double balance = 1250.75;
        
        // Interest rate - use double for percentage
        double interestRate = 0.025;  // 2.5%
        
        // Transaction count - use int
        int transactionCount = 45;
        
        // Is premium account - use boolean
        boolean isPremium = true;
        
        // Account type - use char for single character codes
        char accountType = 'S';  // S for Savings, C for Checking
        
        // Daily withdrawal limit - use float (sufficient for this use case)
        float dailyLimit = 500.0f;
        
        // Calculate monthly interest
        double monthlyInterest = balance * interestRate / 12;
        
        System.out.println("  Account Number: " + accountNumber);
        System.out.println("  Balance: $" + balance);
        System.out.println("  Interest Rate: " + (interestRate * 100) + "%");
        System.out.println("  Monthly Interest: $" + String.format("%.2f", monthlyInterest));
        System.out.println("  Transactions: " + transactionCount);
        System.out.println("  Premium Account: " + isPremium);
        System.out.println("  Account Type: " + accountType);
        System.out.println("  Daily Limit: $" + dailyLimit);
        System.out.println();
    }
    
    /**
     * Example 3: Temperature Converter
     * Shows floating-point usage in scientific calculations
     */
    static void demonstrateTemperatureConverter() {
        System.out.println("3. Temperature Converter:");
        
        // Temperature in Celsius - use double for precision
        double celsius = 25.5;
        
        // Temperature in Fahrenheit - use double
        double fahrenheit = (celsius * 9.0 / 5.0) + 32.0;
        
        // Temperature in Kelvin - use double
        double kelvin = celsius + 273.15;
        
        // Is above freezing - use boolean
        boolean aboveFreezing = celsius > 0;
        
        // Temperature category - use short
        short category;
        if (celsius < 0) {
            category = 1;  // Freezing
        } else if (celsius < 20) {
            category = 2;  // Cold
        } else if (celsius < 30) {
            category = 3;  // Warm
        } else {
            category = 4;  // Hot
        }
        
        System.out.println("  Celsius: " + celsius + "°C");
        System.out.println("  Fahrenheit: " + String.format("%.1f", fahrenheit) + "°F");
        System.out.println("  Kelvin: " + String.format("%.2f", kelvin) + "K");
        System.out.println("  Above Freezing: " + aboveFreezing);
        System.out.println("  Category: " + category + " (1=Freezing, 2=Cold, 3=Warm, 4=Hot)");
        System.out.println();
    }
    
    /**
     * Example 4: Product Inventory
     * Shows integer types for counting and tracking
     */
    static void demonstrateInventorySystem() {
        System.out.println("4. Product Inventory:");
        
        // Product ID - use int
        int productId = 1001;
        
        // Quantity in stock - use int
        int quantity = 150;
        
        // Reorder level - use short (small numbers)
        short reorderLevel = 20;
        
        // Price - use double for currency
        double price = 29.99;
        
        // Weight in grams - use float (sufficient precision)
        float weight = 250.5f;
        
        // Is in stock - use boolean
        boolean inStock = quantity > 0;
        
        // Product code - use long for UPC/EAN codes
        long upcCode = 12345678901234L;
        
        // Category code - use byte (0-255 categories)
        byte category = 5;
        
        // Calculate total value
        double totalValue = quantity * price;
        
        System.out.println("  Product ID: " + productId);
        System.out.println("  Quantity: " + quantity);
        System.out.println("  Reorder Level: " + reorderLevel);
        System.out.println("  Price: $" + price);
        System.out.println("  Weight: " + weight + "g");
        System.out.println("  In Stock: " + inStock);
        System.out.println("  UPC Code: " + upcCode);
        System.out.println("  Category: " + category);
        System.out.println("  Total Value: $" + String.format("%.2f", totalValue));
        System.out.println();
    }
    
    /**
     * Example 5: User Authentication
     * Shows string and boolean usage in security contexts
     */
    static void demonstrateAuthentication() {
        System.out.println("5. User Authentication:");
        
        // Username - use String
        String username = "john_doe";
        
        // Password hash - use String (in real apps, use char[] for security)
        String passwordHash = "a1b2c3d4e5f6";
        
        // User role - use String
        String role = "admin";
        
        // Is account locked - use boolean
        boolean isLocked = false;
        
        // Failed login attempts - use byte (max 127 attempts)
        byte failedAttempts = 2;
        
        // Last login timestamp - use long (Unix timestamp)
        long lastLogin = System.currentTimeMillis();
        
        // Session timeout in minutes - use short
        short sessionTimeout = 30;
        
        // Two-factor enabled - use boolean
        boolean twoFactorEnabled = true;
        
        // User status - use char (A=Active, S=Suspended, D=Deleted)
        char status = 'A';
        
        System.out.println("  Username: " + username);
        System.out.println("  Password Hash: " + passwordHash.substring(0, 8) + "...");
        System.out.println("  Role: " + role);
        System.out.println("  Account Locked: " + isLocked);
        System.out.println("  Failed Attempts: " + failedAttempts);
        System.out.println("  Last Login: " + lastLogin);
        System.out.println("  Session Timeout: " + sessionTimeout + " minutes");
        System.out.println("  2FA Enabled: " + twoFactorEnabled);
        System.out.println("  Status: " + status + " (A=Active, S=Suspended, D=Deleted)");
        System.out.println();
    }
    
    /**
     * Example 6: Game Development
     * Shows mixed data types in game mechanics
     */
    static void demonstrateGameStats() {
        System.out.println("6. Game Statistics:");
        
        // Player level - use short (reasonable level range)
        short playerLevel = 42;
        
        // Experience points - use long for large numbers
        long experiencePoints = 1234567L;
        
        // Health points - use int
        int healthPoints = 850;
        
        // Max health - use int
        int maxHealth = 1000;
        
        // Health percentage - use double
        double healthPercentage = (double) healthPoints / maxHealth * 100;
        
        // Player score - use long
        long score = 987654321L;
        
        // Is alive - use boolean
        boolean isAlive = healthPoints > 0;
        
        // Player class - use char (W=Warrior, M=Mage, R=Ranger)
        char playerClass = 'W';
        
        // Position coordinates - use double for precision
        double xPosition = 123.45;
        double yPosition = 67.89;
        
        // Game time - use float
        float gameTime = 1234.56f;
        
        System.out.println("  Player Level: " + playerLevel);
        System.out.println("  Experience: " + experiencePoints);
        System.out.println("  Health: " + healthPoints + "/" + maxHealth);
        System.out.println("  Health %: " + String.format("%.1f", healthPercentage) + "%");
        System.out.println("  Score: " + score);
        System.out.println("  Alive: " + isAlive);
        System.out.println("  Class: " + playerClass + " (W=Warrior, M=Mage, R=Ranger)");
        System.out.println("  Position: (" + xPosition + ", " + yPosition + ")");
        System.out.println("  Game Time: " + gameTime + "s");
        System.out.println();
    }
}
