package com.javaexamples.control;

/**
 * WhileLoopDemo - Demonstrates while and do-while loop control statements in Java
 * 
 * This program shows:
 * - Basic while loop syntax
 * - do-while loop syntax
 * - Comparison between while and do-while
 * - Infinite loops and termination
 * - Nested while loops
 * - Loop control with break and continue
 * - Real-world while loop applications
 * - Common while loop patterns
 * - Performance considerations
 * 
 * @author Java Examples
 * @version 1.0
 * @since 1.0
 */
public class WhileLoopDemo {
    
    /**
     * Main method to demonstrate while and do-while loops
     * 
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        System.out.println("=== While and Do-While Loop Demo ===\n");
        
        // Demonstrate basic while loop
        demonstrateBasicWhileLoop();
        
        // Show do-while loop
        demonstrateDoWhileLoop();
        
        // Compare while vs do-while
        demonstrateWhileVsDoWhile();
        
        // Demonstrate infinite loops
        demonstrateInfiniteLoops();
        
        // Show nested while loops
        demonstrateNestedWhileLoops();
        
        // Demonstrate break and continue
        demonstrateBreakAndContinue();
        
        // Real-world applications
        demonstrateRealWorldApplications();
        
        // Common patterns
        demonstrateCommonPatterns();
        
        // Input validation with while
        demonstrateInputValidation();
    }
    
    /**
     * Demonstrates basic while loop
     */
    private static void demonstrateBasicWhileLoop() {
        System.out.println("1. Basic While Loop:");
        
        // Simple counting loop
        System.out.println("Counting from 1 to 5:");
        int i = 1;
        while (i <= 5) {
            System.out.println("  Count: " + i);
            i++;
        }
        
        // Sum of first 10 numbers
        System.out.println("\nSum of first 10 numbers:");
        int sum = 0;
        int num = 1;
        while (num <= 10) {
            sum += num;
            num++;
        }
        System.out.println("  Sum: " + sum);
        
        // While loop with condition based on calculation
        System.out.println("\nDoubling until exceed 100:");
        int value = 1;
        while (value <= 100) {
            System.out.println("  Current value: " + value);
            value *= 2;
        }
        System.out.println("  Final value: " + value);
        
        // While loop with string processing
        System.out.println("\nString character processing:");
        String text = "Hello";
        int index = 0;
        while (index < text.length()) {
            System.out.println("  Character " + index + ": '" + text.charAt(index) + "'");
            index++;
        }
        
        // While loop with multiple conditions
        System.out.println("\nMultiple conditions:");
        int count = 0;
        int total = 0;
        while (count < 5 && total < 20) {
            total += count * 2;
            System.out.println("  Count: " + count + ", Total: " + total);
            count++;
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates do-while loop
     */
    private static void demonstrateDoWhileLoop() {
        System.out.println("2. Do-While Loop:");
        
        // Simple do-while loop
        System.out.println("Counting from 1 to 3:");
        int i = 1;
        do {
            System.out.println("  Count: " + i);
            i++;
        } while (i <= 3);
        
        // Do-while that executes at least once
        System.out.println("\nDo-while with condition that fails initially:");
        int j = 10;
        do {
            System.out.println("  Executed once with j = " + j);
            j++;
        } while (j < 5); // Condition is false after first iteration
        
        // Menu simulation with do-while
        System.out.println("\nMenu simulation:");
        int choice;
        do {
            System.out.println("  1. Option A");
            System.out.println("  2. Option B");
            System.out.println("  3. Exit");
            choice = 3; // Simulating user choosing exit
            System.out.println("  User chose option " + choice);
        } while (choice != 3);
        
        // Input validation with do-while
        System.out.println("\nInput validation pattern:");
        int validNumber = 0;
        do {
            validNumber = 7; // Simulating valid input
            System.out.println("  Processing input: " + validNumber);
        } while (validNumber < 1 || validNumber > 10);
        
        System.out.println("  Valid input received: " + validNumber);
        
        System.out.println();
    }
    
    /**
     * Compares while vs do-while loops
     */
    private static void demonstrateWhileVsDoWhile() {
        System.out.println("3. While vs Do-While Comparison:");
        
        // While loop - may not execute
        System.out.println("While loop with false condition:");
        int whileCounter = 5;
        while (whileCounter < 3) {
            System.out.println("  This will not print");
            whileCounter++;
        }
        System.out.println("  While loop ended, counter = " + whileCounter);
        
        // Do-while loop - executes at least once
        System.out.println("\nDo-while loop with false condition:");
        int doWhileCounter = 5;
        do {
            System.out.println("  This will print once");
            doWhileCounter++;
        } while (doWhileCounter < 3);
        System.out.println("  Do-while loop ended, counter = " + doWhileCounter);
        
        // Practical example - password validation
        System.out.println("\nPassword validation comparison:");
        
        // While version
        String passwordWhile = "";
        System.out.println("While version (may not prompt if already valid):");
        while (!passwordWhile.equals("secret")) {
            passwordWhile = "secret"; // Simulating correct input
            System.out.println("  Prompting for password...");
        }
        System.out.println("  Password accepted");
        
        // Do-while version
        String passwordDoWhile = "";
        System.out.println("\nDo-while version (always prompts at least once):");
        do {
            passwordDoWhile = "secret"; // Simulating correct input
            System.out.println("  Prompting for password...");
        } while (!passwordDoWhile.equals("secret"));
        System.out.println("  Password accepted");
        
        System.out.println();
    }
    
    /**
     * Demonstrates infinite loops and termination
     */
    private static void demonstrateInfiniteLoops() {
        System.out.println("4. Infinite Loops and Termination:");
        
        // Controlled infinite loop with break
        System.out.println("Controlled infinite loop:");
        int counter = 0;
        while (true) {
            if (counter >= 3) {
                System.out.println("  Breaking at counter = " + counter);
                break;
            }
            System.out.println("  Infinite loop iteration: " + counter);
            counter++;
        }
        
        // Infinite loop with condition that becomes false
        System.out.println("\nLoop that becomes finite:");
        int number = 10;
        while (number > 0) {
            System.out.println("  Number: " + number);
            number--; // Eventually becomes 0, loop ends
        }
        System.out.println("  Loop ended");
        
        // Sentinel value pattern
        System.out.println("\nSentinel value pattern:");
        int sum = 0;
        int input = 1; // Simulated input
        while (input != 0) { // 0 is sentinel value
            sum += input;
            System.out.println("  Adding: " + input + ", Sum: " + sum);
            input--; // Simulating different inputs
            if (input < 0) input = 0; // End with sentinel
        }
        System.out.println("  Final sum: " + sum);
        
        // Flag-controlled loop
        System.out.println("\nFlag-controlled loop:");
        boolean running = true;
        int flagCounter = 0;
        while (running) {
            System.out.println("  Processing item " + flagCounter);
            flagCounter++;
            if (flagCounter >= 3) {
                running = false; // Set flag to stop loop
            }
        }
        System.out.println("  Loop ended by flag");
        
        System.out.println();
    }
    
    /**
     * Demonstrates nested while loops
     */
    private static void demonstrateNestedWhileLoops() {
        System.out.println("5. Nested While Loops:");
        
        // Simple nested loops
        System.out.println("Simple nested loops:");
        int outer = 1;
        while (outer <= 2) {
            System.out.println("  Outer loop: " + outer);
            int inner = 1;
            while (inner <= 2) {
                System.out.println("    Inner loop: " + inner);
                inner++;
            }
            outer++;
        }
        
        // Pattern printing with nested loops
        System.out.println("\nPattern printing:");
        int row = 1;
        while (row <= 3) {
            int col = 1;
            while (col <= row) {
                System.out.print("* ");
                col++;
            }
            System.out.println();
            row++;
        }
        
        // Multiplication table
        System.out.println("\nMultiplication table (2x3):");
        int i = 1;
        while (i <= 2) {
            int j = 1;
            while (j <= 3) {
                System.out.println("  " + i + " × " + j + " = " + (i * j));
                j++;
            }
            i++;
        }
        
        // Searching in 2D array
        System.out.println("\nSearching in 2D array:");
        int[][] matrix = {{1, 2}, {3, 4}, {5, 6}};
        int target = 4;
        boolean found = false;
        int row2 = 0;
        while (row2 < matrix.length && !found) {
            int col = 0;
            while (col < matrix[row2].length) {
                if (matrix[row2][col] == target) {
                    System.out.println("  Found " + target + " at row " + row2 + ", col " + col);
                    found = true;
                    break;
                }
                col++;
            }
            row2++;
        }
        if (!found) {
            System.out.println("  " + target + " not found");
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates break and continue in while loops
     */
    private static void demonstrateBreakAndContinue() {
        System.out.println("6. Break and Continue in While Loops:");
        
        // Break example
        System.out.println("Break example:");
        int i = 1;
        while (i <= 10) {
            if (i == 5) {
                System.out.println("  Breaking at i = " + i);
                break;
            }
            System.out.println("  Processing i = " + i);
            i++;
        }
        
        // Continue example
        System.out.println("\nContinue example:");
        int j = 1;
        while (j <= 10) {
            j++;
            if (j % 2 == 0) {
                System.out.println("  Skipping even number: " + j);
                continue;
            }
            System.out.println("  Processing odd number: " + j);
        }
        
        // Labeled break with nested loops
        System.out.println("\nLabeled break in nested loops:");
        outer: while (true) {
            int k = 1;
            while (k <= 3) {
                System.out.println("  Outer loop k = " + k);
                int l = 1;
                while (l <= 3) {
                    if (k == 2 && l == 2) {
                        System.out.println("    Breaking outer loop");
                        break outer;
                    }
                    System.out.println("    Inner loop k=" + k + ", l=" + l);
                    l++;
                }
                k++;
            }
        }
        
        // Continue in nested loops
        System.out.println("\nContinue in nested loops:");
        int m = 1;
        while (m <= 2) {
            System.out.println("  Outer loop m = " + m);
            int n = 1;
            while (n <= 3) {
                n++;
                if (n == 2) {
                    System.out.println("    Skipping n = " + n);
                    continue;
                }
                System.out.println("    Processing m=" + m + ", n=" + n);
            }
            m++;
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates real-world applications of while loops
     */
    private static void demonstrateRealWorldApplications() {
        System.out.println("7. Real-World Applications:");
        
        // Bank account simulation
        System.out.println("Bank account simulation:");
        double balance = 1000.0;
        double withdrawalAmount = 150.0;
        int withdrawalCount = 0;
        
        while (balance >= withdrawalAmount && withdrawalCount < 5) {
            balance -= withdrawalAmount;
            withdrawalCount++;
            System.out.println("  Withdrawal " + withdrawalCount + ": $" + withdrawalAmount);
            System.out.println("  Remaining balance: $" + String.format("%.2f", balance));
        }
        System.out.println("  Cannot withdraw more. Final balance: $" + String.format("%.2f", balance));
        
        // Game loop simulation
        System.out.println("\nGame loop simulation:");
        int playerHealth = 100;
        int enemyHealth = 50;
        int turn = 1;
        
        while (playerHealth > 0 && enemyHealth > 0) {
            System.out.println("  Turn " + turn + ":");
            System.out.println("    Player attacks! Enemy health: " + enemyHealth);
            enemyHealth -= 20;
            
            if (enemyHealth > 0) {
                System.out.println("    Enemy attacks! Player health: " + playerHealth);
                playerHealth -= 15;
            }
            turn++;
        }
        
        if (playerHealth > 0) {
            System.out.println("  Player wins!");
        } else {
            System.out.println("  Enemy wins!");
        }
        
        // Data processing until condition
        System.out.println("\nData processing:");
        double[] temperatures = {98.6, 99.1, 98.4, 100.2, 97.8};
        int index = 0;
        double maxTemp = temperatures[0];
        double minTemp = temperatures[0];
        
        while (index < temperatures.length) {
            double temp = temperatures[index];
            if (temp > maxTemp) maxTemp = temp;
            if (temp < minTemp) minTemp = temp;
            System.out.println("  Temperature " + (index + 1) + ": " + temp + "°F");
            index++;
        }
        
        System.out.println("  Max temperature: " + maxTemp + "°F");
        System.out.println("  Min temperature: " + minTemp + "°F");
        
        System.out.println();
    }
    
    /**
     * Demonstrates common while loop patterns
     */
    private static void demonstrateCommonPatterns() {
        System.out.println("8. Common While Loop Patterns:");
        
        // Pattern 1: Accumulator
        System.out.println("Accumulator pattern:");
        int accumulator = 0;
        int num = 1;
        while (num <= 100) {
            accumulator += num;
            num++;
        }
        System.out.println("  Sum of 1 to 100: " + accumulator);
        
        // Pattern 2: Counter
        System.out.println("\nCounter pattern:");
        int[] numbers = {2, 4, 6, 8, 10, 3, 5, 7};
        int evenCount = 0;
        int idx = 0;
        while (idx < numbers.length) {
            if (numbers[idx] % 2 == 0) {
                evenCount++;
            }
            idx++;
        }
        System.out.println("  Even numbers count: " + evenCount);
        
        // Pattern 3: Search
        System.out.println("\nSearch pattern:");
        int[] searchArray = {10, 20, 30, 40, 50};
        int target = 30;
        int position = -1;
        int searchIndex = 0;
        
        while (searchIndex < searchArray.length) {
            if (searchArray[searchIndex] == target) {
                position = searchIndex;
                break;
            }
            searchIndex++;
        }
        
        if (position != -1) {
            System.out.println("  Found " + target + " at position " + position);
        } else {
            System.out.println("  " + target + " not found");
        }
        
        // Pattern 4: Validation
        System.out.println("\nValidation pattern:");
        int userInput = 15; // Simulated input
        while (userInput < 1 || userInput > 10) {
            System.out.println("  Invalid input: " + userInput + ". Please enter 1-10.");
            userInput = 5; // Simulate valid input
        }
        System.out.println("  Valid input: " + userInput);
        
        // Pattern 5: Running calculation
        System.out.println("\nRunning calculation pattern:");
        double principal = 1000.0;
        double rate = 0.05;
        int year = 1;
        
        while (year <= 5) {
            double interest = principal * rate;
            principal += interest;
            System.out.println("  Year " + year + ": Balance = $" + String.format("%.2f", principal));
            year++;
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates input validation with while loops
     */
    private static void demonstrateInputValidation() {
        System.out.println("9. Input Validation with While Loops:");
        
        // Password validation
        System.out.println("Password validation:");
        String password = "pass"; // Simulated weak password
        int attempts = 0;
        int maxAttempts = 3;
        
        while (password.length() < 8 && attempts < maxAttempts) {
            System.out.println("  Password too short (attempt " + (attempts + 1) + ")");
            password = "strongpassword"; // Simulate stronger password
            attempts++;
        }
        
        if (password.length() >= 8) {
            System.out.println("  Password accepted");
        } else {
            System.out.println("  Maximum attempts reached");
        }
        
        // Number range validation
        System.out.println("\nNumber range validation:");
        int number = 150; // Simulated out-of-range input
        while (number < 1 || number > 100) {
            System.out.println("  Invalid number: " + number + ". Please enter 1-100.");
            number = 75; // Simulate valid input
        }
        System.out.println("  Valid number: " + number);
        
        // Menu validation
        System.out.println("\nMenu validation:");
        int menuChoice = 5; // Simulated invalid choice
        while (menuChoice < 1 || menuChoice > 4) {
            System.out.println("  Invalid choice: " + menuChoice);
            System.out.println("  Valid options: 1-View, 2-Edit, 3-Delete, 4-Exit");
            menuChoice = 2; // Simulate valid choice
        }
        
        switch (menuChoice) {
            case 1:
                System.out.println("  Viewing...");
                break;
            case 2:
                System.out.println("  Editing...");
                break;
            case 3:
                System.out.println("  Deleting...");
                break;
            case 4:
                System.out.println("  Exiting...");
                break;
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates advanced while loop techniques
     */
    public static void demonstrateAdvancedTechniques() {
        System.out.println("10. Advanced While Loop Techniques:");
        
        // While loop with complex condition
        System.out.println("Complex condition:");
        int x = 1, y = 10;
        while (x < y && (x * y) < 50) {
            System.out.println("  x: " + x + ", y: " + y + ", product: " + (x * y));
            x += 2;
            y -= 1;
        }
        
        // While loop for string reversal
        System.out.println("\nString reversal:");
        String original = "programming";
        String reversed = "";
        int pos = original.length() - 1;
        while (pos >= 0) {
            reversed += original.charAt(pos);
            pos--;
        }
        System.out.println("  Original: " + original);
        System.out.println("  Reversed: " + reversed);
        
        // While loop for prime checking
        System.out.println("\nPrime number checking:");
        int checkNumber = 29;
        boolean isPrime = true;
        int divisor = 2;
        
        while (divisor <= Math.sqrt(checkNumber)) {
            if (checkNumber % divisor == 0) {
                isPrime = false;
                break;
            }
            divisor++;
        }
        
        System.out.println("  " + checkNumber + " is prime: " + isPrime);
        
        // While loop with multiple variables
        System.out.println("\nMultiple variables:");
        int a = 1, b = 1, c = 1;
        while (a <= 3) {
            System.out.println("  a: " + a + ", b: " + b + ", c: " + c);
            a++;
            b += 2;
            c *= 3;
        }
        
        System.out.println();
    }
}
