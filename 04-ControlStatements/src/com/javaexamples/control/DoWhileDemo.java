package com.javaexamples.control;

/**
 * DoWhileDemo - Demonstrates do-while loop control statements in Java
 * 
 * This program shows:
 * - Basic do-while loop syntax
 * - Comparison with while loop
 * - Menu-driven programs
 * - Input validation scenarios
 * - Game loops with do-while
 * - Data processing patterns
 * - Real-world do-while applications
 * - Common use cases and best practices
 * - When to choose do-while over while
 * 
 * @author Java Examples
 * @version 1.0
 * @since 1.0
 */
public class DoWhileDemo {
    
    /**
     * Main method to demonstrate do-while loops
     * 
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        System.out.println("=== Do-While Loop Demo ===\n");
        
        // Demonstrate basic do-while
        demonstrateBasicDoWhile();
        
        // Compare with while loop
        demonstrateDoWhileVsWhile();
        
        // Menu-driven program
        demonstrateMenuDrivenProgram();
        
        // Input validation
        demonstrateInputValidation();
        
        // Game loop patterns
        demonstrateGameLoops();
        
        // Data processing
        demonstrateDataProcessing();
        
        // Real-world scenarios
        demonstrateRealWorldScenarios();
        
        // Best practices
        demonstrateBestPractices();
    }
    
    /**
     * Demonstrates basic do-while loop
     */
    private static void demonstrateBasicDoWhile() {
        System.out.println("1. Basic Do-While Loop:");
        
        // Simple counting
        System.out.println("Counting from 1 to 3:");
        int i = 1;
        do {
            System.out.println("  Count: " + i);
            i++;
        } while (i <= 3);
        
        // Executes at least once even if condition is false
        System.out.println("\nExecutes at least once:");
        int j = 10;
        do {
            System.out.println("  This will print once (j = " + j + ")");
            j++;
        } while (j < 5); // Condition is false after first iteration
        
        // Do-while with user simulation
        System.out.println("\nSimulated user input:");
        int userInput = 5; // Simulated input
        do {
            System.out.println("  Processing input: " + userInput);
            userInput--; // Simulate different input
        } while (userInput > 0);
        System.out.println("  Input processing complete");
        
        // Do-while with calculation
        System.out.println("\nCalculation until condition:");
        double value = 0.5;
        int iteration = 1;
        do {
            System.out.println("  Iteration " + iteration + ": value = " + value);
            value *= 2;
            iteration++;
        } while (value < 10);
        System.out.println("  Final value: " + value);
        
        System.out.println();
    }
    
    /**
     * Compares do-while with while loop
     */
    private static void demonstrateDoWhileVsWhile() {
        System.out.println("2. Do-While vs While Comparison:");
        
        // While loop - may not execute
        System.out.println("While loop (condition false initially):");
        int whileCounter = 5;
        while (whileCounter < 3) {
            System.out.println("  This will never print");
            whileCounter++;
        }
        System.out.println("  While loop completed without executing");
        
        // Do-while loop - executes at least once
        System.out.println("\nDo-while loop (condition false initially):");
        int doWhileCounter = 5;
        do {
            System.out.println("  This always prints once");
            doWhileCounter++;
        } while (doWhileCounter < 3);
        System.out.println("  Do-while loop completed after one iteration");
        
        // Practical example - reading input
        System.out.println("\nInput reading comparison:");
        
        // While version - may not prompt if already valid
        System.out.println("While version:");
        int input1 = 10; // Already valid
        while (input1 < 1 || input1 > 5) {
            System.out.println("  Prompting for input...");
            input1 = 3; // Simulate valid input
        }
        System.out.println("  While loop may not prompt if input is already valid");
        
        // Do-while version - always prompts at least once
        System.out.println("\nDo-while version:");
        int input2 = 10; // Already valid
        do {
            System.out.println("  Prompting for input...");
            input2 = 3; // Simulate valid input
        } while (input2 < 1 || input2 > 5);
        System.out.println("  Do-while always prompts at least once");
        
        // Performance consideration
        System.out.println("\nPerformance consideration:");
        System.out.println("  Use while when you want to skip execution if condition is false");
        System.out.println("  Use do-when when you need at least one execution");
        
        System.out.println();
    }
    
    /**
     * Demonstrates menu-driven program
     */
    private static void demonstrateMenuDrivenProgram() {
        System.out.println("3. Menu-Driven Program:");
        
        // Simple calculator menu
        System.out.println("Simple Calculator Menu:");
        int choice;
        do {
            System.out.println("\nCalculator Menu:");
            System.out.println("1. Add");
            System.out.println("2. Subtract");
            System.out.println("3. Multiply");
            System.out.println("4. Divide");
            System.out.println("5. Exit");
            
            choice = 1; // Simulate user choosing Add
            System.out.println("User chose option: " + choice);
            
            switch (choice) {
                case 1:
                    System.out.println("  Addition selected");
                    break;
                case 2:
                    System.out.println("  Subtraction selected");
                    break;
                case 3:
                    System.out.println("  Multiplication selected");
                    break;
                case 4:
                    System.out.println("  Division selected");
                    break;
                case 5:
                    System.out.println("  Exiting calculator");
                    break;
                default:
                    System.out.println("  Invalid choice");
                    break;
            }
        } while (choice != 5);
        
        // File processing menu
        System.out.println("\nFile Processing Menu:");
        String fileChoice;
        do {
            System.out.println("\nFile Operations:");
            System.out.println("1. Create File");
            System.out.println("2. Read File");
            System.out.println("3. Update File");
            System.out.println("4. Delete File");
            System.out.println("5. Exit");
            
            fileChoice = "2"; // Simulate user choosing Read
            System.out.println("User chose: " + fileChoice);
            
            switch (fileChoice) {
                case "1":
                    System.out.println("  Creating file...");
                    break;
                case "2":
                    System.out.println("  Reading file...");
                    break;
                case "3":
                    System.out.println("  Updating file...");
                    break;
                case "4":
                    System.out.println("  Deleting file...");
                    break;
                case "5":
                    System.out.println("  Exiting file operations");
                    break;
            }
        } while (!fileChoice.equals("5"));
        
        // User authentication
        System.out.println("\nUser Authentication:");
        boolean authenticated = false;
        do {
            System.out.println("  Please enter username and password");
            String username = "admin"; // Simulated input
            String password = "secret"; // Simulated input
            
            if (username.equals("admin") && password.equals("secret")) {
                authenticated = true;
                System.out.println("  Authentication successful!");
            } else {
                System.out.println("  Authentication failed. Please try again.");
            }
        } while (!authenticated);
        
        System.out.println();
    }
    
    /**
     * Demonstrates input validation with do-while
     */
    private static void demonstrateInputValidation() {
        System.out.println("4. Input Validation with Do-While:");
        
        // Age validation
        System.out.println("Age validation:");
        int age;
        do {
            age = 15; // Simulate user input
            System.out.println("  Entered age: " + age);
            if (age < 0 || age > 120) {
                System.out.println("  Invalid age! Please enter age between 0 and 120.");
            }
        } while (age < 0 || age > 120);
        System.out.println("  Valid age: " + age);
        
        // Password strength validation
        System.out.println("\nPassword strength validation:");
        String password;
        boolean isStrong = false;
        do {
            password = "weak"; // Simulate user input
            System.out.println("  Checking password: " + "*".repeat(password.length()));
            
            // Check password strength
            boolean hasUpper = !password.equals(password.toLowerCase());
            boolean hasLower = !password.equals(password.toUpperCase());
            boolean hasDigit = password.matches(".*\\d.*");
            boolean hasSpecial = password.matches(".*[^a-zA-Z0-9].*");
            boolean hasMinLength = password.length() >= 8;
            
            isStrong = hasUpper && hasLower && hasDigit && hasSpecial && hasMinLength;
            
            if (!isStrong) {
                System.out.println("  Password is not strong enough!");
                System.out.println("  Requirements: 8+ chars, uppercase, lowercase, digit, special");
            }
        } while (!isStrong);
        System.out.println("  Password is strong!");
        
        // Number range validation
        System.out.println("\nNumber range validation:");
        int score;
        do {
            score = 105; // Simulate user input
            System.out.println("  Entered score: " + score);
            if (score < 0 || score > 100) {
                System.out.println("  Invalid score! Please enter a value between 0 and 100.");
            }
        } while (score < 0 || score > 100);
        System.out.println("  Valid score: " + score);
        
        // Email format validation
        System.out.println("\nEmail format validation:");
        String email;
        boolean isValidEmail = false;
        do {
            email = "invalid-email"; // Simulate user input
            System.out.println("  Entered email: " + email);
            
            // Simple email validation
            isValidEmail = email.contains("@") && email.contains(".") && 
                          email.indexOf("@") < email.lastIndexOf(".");
            
            if (!isValidEmail) {
                System.out.println("  Invalid email format! Please enter a valid email.");
            }
        } while (!isValidEmail);
        System.out.println("  Valid email: " + email);
        
        System.out.println();
    }
    
    /**
     * Demonstrates game loop patterns
     */
    private static void demonstrateGameLoops() {
        System.out.println("5. Game Loop Patterns:");
        
        // Simple guessing game
        System.out.println("Number guessing game:");
        int secretNumber = 7;
        int guess;
        int attempts = 0;
        boolean guessed = false;
        
        do {
            guess = 5; // Simulate user guess
            attempts++;
            System.out.println("  Attempt " + attempts + ": Guessed " + guess);
            
            if (guess == secretNumber) {
                guessed = true;
                System.out.println("  Correct! You guessed it in " + attempts + " attempts!");
            } else if (guess < secretNumber) {
                System.out.println("  Too low!");
            } else {
                System.out.println("  Too high!");
            }
        } while (!guessed && attempts < 3);
        
        if (!guessed) {
            System.out.println("  Game over! The number was " + secretNumber);
        }
        
        // Rock, Paper, Scissors
        System.out.println("\nRock, Paper, Scissors:");
        int playerScore = 0;
        int computerScore = 0;
        int round = 1;
        
        do {
            System.out.println("\n  Round " + round);
            String playerChoice = "rock"; // Simulate player choice
            String computerChoice = "scissors"; // Simulate computer choice
            
            System.out.println("  Player: " + playerChoice);
            System.out.println("  Computer: " + computerChoice);
            
            // Determine winner
            if (playerChoice.equals(computerChoice)) {
                System.out.println("  It's a tie!");
            } else if ((playerChoice.equals("rock") && computerChoice.equals("scissors")) ||
                      (playerChoice.equals("paper") && computerChoice.equals("rock")) ||
                      (playerChoice.equals("scissors") && computerChoice.equals("paper"))) {
                playerScore++;
                System.out.println("  Player wins this round!");
            } else {
                computerScore++;
                System.out.println("  Computer wins this round!");
            }
            
            System.out.println("  Score - Player: " + playerScore + ", Computer: " + computerScore);
            round++;
        } while (playerScore < 3 && computerScore < 3);
        
        if (playerScore > computerScore) {
            System.out.println("  Player wins the game!");
        } else {
            System.out.println("  Computer wins the game!");
        }
        
        // Turn-based game
        System.out.println("\nTurn-based game:");
        int playerHealth = 100;
        int enemyHealth = 50;
        int turnCount = 1;
        
        do {
            System.out.println("\n  Turn " + turnCount);
            System.out.println("  Player Health: " + playerHealth);
            System.out.println("  Enemy Health: " + enemyHealth);
            
            // Player attacks
            int playerDamage = 20; // Simulate random damage
            enemyHealth -= playerDamage;
            System.out.println("  Player attacks for " + playerDamage + " damage");
            
            if (enemyHealth > 0) {
                // Enemy attacks
                int enemyDamage = 15; // Simulate random damage
                playerHealth -= enemyDamage;
                System.out.println("  Enemy attacks for " + enemyDamage + " damage");
            }
            
            turnCount++;
        } while (playerHealth > 0 && enemyHealth > 0);
        
        if (playerHealth > 0) {
            System.out.println("  Player wins!");
        } else {
            System.out.println("  Enemy wins!");
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates data processing with do-while
     */
    private static void demonstrateDataProcessing() {
        System.out.println("6. Data Processing with Do-While:");
        
        // Processing until empty
        System.out.println("Processing until empty:");
        java.util.Queue<String> queue = new java.util.LinkedList<>();
        queue.add("Task 1");
        queue.add("Task 2");
        queue.add("Task 3");
        
        do {
            String task = queue.poll();
            System.out.println("  Processing: " + task);
        } while (!queue.isEmpty());
        
        System.out.println("  All tasks completed");
        
        // Data validation and transformation
        System.out.println("\nData validation and transformation:");
        int[] data = {15, -5, 25, -10, 30};
        int index = 0;
        int positiveSum = 0;
        
        do {
            int value = data[index];
            System.out.println("  Original value: " + value);
            
            if (value < 0) {
                value = Math.abs(value); // Make positive
                System.out.println("  Transformed to: " + value);
            }
            
            positiveSum += value;
            index++;
        } while (index < data.length);
        
        System.out.println("  Sum of absolute values: " + positiveSum);
        
        // Running calculation
        System.out.println("\nRunning calculation:");
        double balance = 1000.0;
        double withdrawal = 200.0;
        int transaction = 1;
        
        do {
            if (balance >= withdrawal) {
                balance -= withdrawal;
                System.out.println("  Transaction " + transaction + ": Withdraw $" + withdrawal);
                System.out.println("  Remaining balance: $" + String.format("%.2f", balance));
            } else {
                System.out.println("  Transaction " + transaction + ": Insufficient funds");
                break;
            }
            transaction++;
        } while (balance > 0 && transaction <= 5);
        
        System.out.println("  Final balance: $" + String.format("%.2f", balance));
        
        // Batch processing
        System.out.println("\nBatch processing:");
        int[] batch = {100, 200, 150, 300, 250};
        int batchSize = 2;
        int batchIndex = 0;
        
        do {
            System.out.println("  Processing batch " + ((batchIndex / batchSize) + 1) + ":");
            int batchSum = 0;
            int count = 0;
            
            do {
                if (batchIndex < batch.length) {
                    batchSum += batch[batchIndex];
                    System.out.println("    Item " + (count + 1) + ": " + batch[batchIndex]);
                    batchIndex++;
                    count++;
                }
            } while (count < batchSize && batchIndex < batch.length);
            
            System.out.println("    Batch sum: " + batchSum);
        } while (batchIndex < batch.length);
        
        System.out.println();
    }
    
    /**
     * Demonstrates real-world scenarios
     */
    private static void demonstrateRealWorldScenarios() {
        System.out.println("7. Real-World Scenarios:");
        
        // ATM transaction
        System.out.println("ATM Transaction:");
        boolean hasCard = true;
        boolean pinCorrect = false;
        int attempts = 0;
        
        do {
            System.out.println("  Insert card and enter PIN");
            pinCorrect = true; // Simulate correct PIN
            attempts++;
            
            if (!pinCorrect) {
                System.out.println("  Incorrect PIN. Attempts remaining: " + (3 - attempts));
            }
        } while (!pinCorrect && attempts < 3);
        
        if (pinCorrect) {
            System.out.println("  PIN verified. Access granted.");
        } else {
            System.out.println("  Card blocked. Too many failed attempts.");
        }
        
        // Online shopping cart
        System.out.println("\nOnline Shopping Cart:");
        boolean shopping = true;
        double cartTotal = 0.0;
        
        do {
            double itemPrice = 29.99; // Simulate adding item
            cartTotal += itemPrice;
            System.out.println("  Added item: $" + String.format("%.2f", itemPrice));
            System.out.println("  Cart total: $" + String.format("%.2f", cartTotal));
            
            // Simulate user decision
            boolean continueShopping = Math.random() > 0.5; // Random decision
            shopping = continueShopping;
            
            if (!continueShopping) {
                System.out.println("  Proceeding to checkout...");
            }
        } while (shopping);
        
        System.out.println("  Final cart total: $" + String.format("%.2f", cartTotal));
        
        // Sensor monitoring
        System.out.println("\nSensor Monitoring:");
        boolean systemActive = true;
        int sensorReading = 75; // Simulate sensor reading
        int alertCount = 0;
        
        do {
            System.out.println("  Sensor reading: " + sensorReading);
            
            if (sensorReading > 80) {
                alertCount++;
                System.out.println("  ALERT: High temperature detected!");
            }
            
            if (sensorReading < 20) {
                System.out.println("  WARNING: Low temperature!");
            }
            
            // Simulate next reading
            sensorReading = 60 + (int)(Math.random() * 40); // Random between 60-100
            
            // Simulate system shutdown after 5 alerts
            if (alertCount >= 5) {
                systemActive = false;
                System.out.println("  System shutting down due to multiple alerts");
            }
        } while (systemActive);
        
        System.out.println("  Monitoring stopped. Total alerts: " + alertCount);
        
        System.out.println();
    }
    
    /**
     * Demonstrates best practices for do-while loops
     */
    private static void demonstrateBestPractices() {
        System.out.println("8. Best Practices for Do-While Loops:");
        
        // Practice 1: Use when at least one execution is needed
        System.out.println("Use when at least one execution is needed:");
        boolean processed = false;
        do {
            System.out.println("  Processing data...");
            processed = true; // Simulate successful processing
        } while (!processed);
        
        // Practice 2: Clear exit conditions
        System.out.println("\nClear exit conditions:");
        int counter = 0;
        do {
            System.out.println("  Processing item " + (counter + 1));
            counter++;
        } while (counter < 3); // Clear and simple condition
        
        // Practice 3: Avoid infinite loops
        System.out.println("\nAvoid infinite loops:");
        int safeCounter = 0;
        int maxIterations = 10;
        do {
            System.out.println("  Safe iteration: " + safeCounter);
            safeCounter++;
        } while (safeCounter < maxIterations); // Safety limit
        
        // Practice 4: Use for input validation
        System.out.println("\nUse for input validation:");
        int validInput = -1;
        do {
            validInput = 5; // Simulate user input
            System.out.println("  Validating input: " + validInput);
        } while (validInput < 1 || validInput > 10);
        
        // Practice 5: Document loop purpose
        System.out.println("\nDocument loop purpose:");
        // Process records until end or error
        boolean hasMoreRecords = true;
        boolean hasError = false;
        int recordCount = 0;
        
        do {
            // Process record
            System.out.println("  Processing record " + (recordCount + 1));
            recordCount++;
            
            // Simulate end of records after 3
            if (recordCount >= 3) {
                hasMoreRecords = false;
            }
            
            // Simulate error condition
            if (recordCount == 2) {
                hasError = true;
            }
        } while (hasMoreRecords && !hasError);
        
        if (hasError) {
            System.out.println("  Processing stopped due to error");
        } else {
            System.out.println("  All records processed successfully");
        }
        
        System.out.println();
    }
}
