package com.javaexamples.control;

/**
 * BreakContinueDemo - Demonstrates break and continue statements in Java
 * 
 * This program shows:
 * - Basic break statement
 * - Basic continue statement
 * - Labeled break and continue
 * - Break and continue in different loop types
 * - Nested loops with break/continue
 * - Real-world applications
 * - Performance considerations
 * - Common patterns and anti-patterns
 * - Best practices
 * 
 * @author Java Examples
 * @version 1.0
 * @since 1.0
 */
public class BreakContinueDemo {
    
    /**
     * Main method to demonstrate break and continue statements
     * 
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        System.out.println("=== Break and Continue Statements Demo ===\n");
        
        // Demonstrate basic break
        demonstrateBasicBreak();
        
        // Demonstrate basic continue
        demonstrateBasicContinue();
        
        // Show labeled break
        demonstrateLabeledBreak();
        
        // Show labeled continue
        demonstrateLabeledContinue();
        
        // Demonstrate in different loop types
        demonstrateInDifferentLoops();
        
        // Show nested loops
        demonstrateNestedLoops();
        
        // Real-world applications
        demonstrateRealWorldApplications();
        
        // Common patterns
        demonstrateCommonPatterns();
    }
    
    /**
     * Demonstrates basic break statement
     */
    private static void demonstrateBasicBreak() {
        System.out.println("1. Basic Break Statement:");
        
        // Break in for loop
        System.out.println("Break in for loop:");
        for (int i = 1; i <= 10; i++) {
            if (i == 5) {
                System.out.println("  Breaking at i = " + i);
                break;
            }
            System.out.println("  Processing i = " + i);
        }
        
        // Break in while loop
        System.out.println("\nBreak in while loop:");
        int j = 1;
        while (j <= 10) {
            if (j == 7) {
                System.out.println("  Breaking at j = " + j);
                break;
            }
            System.out.println("  Processing j = " + j);
            j++;
        }
        
        // Break in do-while loop
        System.out.println("\nBreak in do-while loop:");
        int k = 1;
        do {
            if (k == 3) {
                System.out.println("  Breaking at k = " + k);
                break;
            }
            System.out.println("  Processing k = " + k);
            k++;
        } while (k <= 10);
        
        // Break in switch statement
        System.out.println("\nBreak in switch statement:");
        int day = 3;
        switch (day) {
            case 1:
                System.out.println("  Monday");
                break;
            case 2:
                System.out.println("  Tuesday");
                break;
            case 3:
                System.out.println("  Wednesday");
                break;
            default:
                System.out.println("  Other day");
                break;
        }
        
        // Break for early exit
        System.out.println("\nBreak for early exit:");
        int[] numbers = {1, 2, 3, 4, 5};
        int target = 3;
        int foundIndex = -1;
        
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == target) {
                foundIndex = i;
                System.out.println("  Found " + target + " at index " + i);
                break;
            }
        }
        
        if (foundIndex == -1) {
            System.out.println("  " + target + " not found");
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates basic continue statement
     */
    private static void demonstrateBasicContinue() {
        System.out.println("2. Basic Continue Statement:");
        
        // Continue in for loop
        System.out.println("Continue in for loop:");
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) {
                System.out.println("  Skipping even number: " + i);
                continue;
            }
            System.out.println("  Processing odd number: " + i);
        }
        
        // Continue in while loop
        System.out.println("\nContinue in while loop:");
        int j = 1;
        while (j <= 10) {
            j++;
            if (j % 3 == 0) {
                System.out.println("  Skipping multiple of 3: " + j);
                continue;
            }
            System.out.println("  Processing j = " + j);
        }
        
        // Continue in do-while loop
        System.out.println("\nContinue in do-while loop:");
        int k = 0;
        do {
            k++;
            if (k == 5) {
                System.out.println("  Skipping k = " + k);
                continue;
            }
            System.out.println("  Processing k = " + k);
        } while (k < 10);
        
        // Continue for filtering
        System.out.println("\nContinue for filtering:");
        int[] scores = {85, 92, 78, 95, 88, 72, 91};
        int passingCount = 0;
        
        for (int score : scores) {
            if (score < 80) {
                System.out.println("  Skipping failing score: " + score);
                continue;
            }
            passingCount++;
            System.out.println("  Passing score: " + score);
        }
        System.out.println("  Total passing scores: " + passingCount);
        
        // Continue with label simulation
        System.out.println("\nContinue with complex condition:");
        for (int i = 1; i <= 20; i++) {
            if (i % 2 == 0) {
                System.out.println("  Skipping even: " + i);
                continue;
            }
            if (i > 15) {
                System.out.println("  Skipping > 15: " + i);
                continue;
            }
            System.out.println("  Processing: " + i);
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates labeled break statement
     */
    private static void demonstrateLabeledBreak() {
        System.out.println("3. Labeled Break Statement:");
        
        // Labeled break in nested loops
        System.out.println("Labeled break in nested loops:");
        outer: for (int i = 1; i <= 3; i++) {
            System.out.println("  Outer loop i = " + i);
            for (int j = 1; j <= 3; j++) {
                if (i == 2 && j == 2) {
                    System.out.println("    Breaking outer loop at i=" + i + ", j=" + j);
                    break outer;
                }
                System.out.println("    Inner loop i=" + i + ", j=" + j);
            }
        }
        
        // Labeled break in triple nested loops
        System.out.println("\nLabeled break in triple nested loops:");
        level1: for (int i = 1; i <= 2; i++) {
            System.out.println("  Level 1 i = " + i);
            level2: for (int j = 1; j <= 2; j++) {
                System.out.println("    Level 2 j = " + j);
                level3: for (int k = 1; k <= 3; k++) {
                    if (i == 1 && j == 2 && k == 2) {
                        System.out.println("      Breaking level1 at i=" + i + ", j=" + j + ", k=" + k);
                        break level1;
                    }
                    System.out.println("      Level 3 k = " + k);
                }
            }
        }
        
        // Labeled break for early exit from complex logic
        System.out.println("\nLabeled break for early exit:");
        searchLoop: for (int target : new int[]{10, 20, 30}) {
            int[] array = {5, 10, 15, 20, 25, 30};
            System.out.println("  Searching for: " + target);
            
            for (int i = 0; i < array.length; i++) {
                if (array[i] == target) {
                    System.out.println("    Found " + target + " at index " + i);
                    break searchLoop;
                }
            }
        }
        
        // Labeled break in switch within loop
        System.out.println("\nLabeled break in switch within loop:");
        loop: for (int i = 1; i <= 3; i++) {
            System.out.println("  Processing item " + i);
            switch (i) {
                case 1:
                    System.out.println("    Case 1: Start");
                    break;
                case 2:
                    System.out.println("    Case 2: Process");
                    break;
                case 3:
                    System.out.println("    Case 3: End");
                    break loop;
                default:
                    System.out.println("    Default case");
                    break;
            }
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates labeled continue statement
     */
    private static void demonstrateLabeledContinue() {
        System.out.println("4. Labeled Continue Statement:");
        
        // Labeled continue in nested loops
        System.out.println("Labeled continue in nested loops:");
        outer: for (int i = 1; i <= 3; i++) {
            System.out.println("  Outer loop i = " + i);
            for (int j = 1; j <= 3; j++) {
                if (j == 2) {
                    System.out.println("    Continuing outer loop at j = " + j);
                    continue outer;
                }
                System.out.println("    Inner loop i=" + i + ", j=" + j);
            }
        }
        
        // Labeled continue for skipping iterations
        System.out.println("\nLabeled continue for skipping iterations:");
        int[][] matrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        
        rows: for (int i = 0; i < matrix.length; i++) {
            System.out.println("  Row " + i + ":");
            for (int j = 0; j < matrix[i].length; j++) {
                if (matrix[i][j] == 5) {
                    System.out.println("    Found 5, skipping rest of row " + i);
                    continue rows;
                }
                System.out.println("    " + matrix[i][j]);
            }
        }
        
        // Labeled continue with complex condition
        System.out.println("\nLabeled continue with complex condition:");
        outer: for (int i = 1; i <= 5; i++) {
            System.out.println("  Processing group " + i);
            
            for (int j = 1; j <= 5; j++) {
                if (i == 3 && j == 3) {
                    System.out.println("    Special condition at (3,3), skipping to next group");
                    continue outer;
                }
                
                if (j == 4) {
                    System.out.println("    Skipping j = 4 in all groups");
                    continue;
                }
                
                System.out.println("    Processing (" + i + "," + j + ")");
            }
        }
        
        // Labeled continue in while loops
        System.out.println("\nLabeled continue in while loops:");
        int i = 0;
        outerWhile: while (i < 3) {
            System.out.println("  Outer while i = " + i);
            int j = 0;
            while (j < 3) {
                j++;
                if (i == 1 && j == 2) {
                    System.out.println("    Continuing outer while at i=" + i + ", j=" + j);
                    i++;
                    continue outerWhile;
                }
                System.out.println("    Inner while i=" + i + ", j=" + j);
            }
            i++;
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates break and continue in different loop types
     */
    private static void demonstrateInDifferentLoops() {
        System.out.println("5. Break and Continue in Different Loop Types:");
        
        // Enhanced for loop with break and continue
        System.out.println("Enhanced for loop:");
        int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        
        for (int num : numbers) {
            if (num == 6) {
                System.out.println("  Breaking at " + num);
                break;
            }
            if (num % 3 == 0) {
                System.out.println("  Skipping multiple of 3: " + num);
                continue;
            }
            System.out.println("  Processing " + num);
        }
        
        // Iterator with break and continue
        System.out.println("\nIterator:");
        java.util.List<String> list = java.util.Arrays.asList("A", "B", "C", "D", "E");
        java.util.Iterator<String> iterator = list.iterator();
        
        while (iterator.hasNext()) {
            String item = iterator.next();
            if (item.equals("C")) {
                System.out.println("  Removing " + item);
                iterator.remove();
                continue;
            }
            if (item.equals("D")) {
                System.out.println("  Breaking at " + item);
                break;
            }
            System.out.println("  Processing " + item);
        }
        
        // For-each with break (no continue for removal)
        System.out.println("\nFor-each with break:");
        String[] words = {"hello", "world", "java", "programming"};
        
        for (String word : words) {
            if (word.equals("java")) {
                System.out.println("  Breaking at " + word);
                break;
            }
            System.out.println("  Processing " + word);
        }
        
        // Do-while with break and continue
        System.out.println("\nDo-while with break and continue:");
        int count = 0;
        do {
            count++;
            if (count == 3) {
                System.out.println("  Continuing at count = " + count);
                continue;
            }
            if (count == 6) {
                System.out.println("  Breaking at count = " + count);
                break;
            }
            System.out.println("  Processing count = " + count);
        } while (count < 10);
        
        System.out.println();
    }
    
    /**
     * Demonstrates break and continue in nested loops
     */
    private static void demonstrateNestedLoops() {
        System.out.println("6. Break and Continue in Nested Loops:");
        
        // Break in nested loops
        System.out.println("Break in nested loops:");
        found: for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                for (int k = 1; k <= 3; k++) {
                    if (i == 2 && j == 2 && k == 2) {
                        System.out.println("    Found target at (" + i + "," + j + "," + k + ")");
                        break found;
                    }
                    System.out.println("    Checking (" + i + "," + j + "," + k + ")");
                }
            }
        }
        
        // Continue in nested loops
        System.out.println("\nContinue in nested loops:");
        for (int i = 1; i <= 3; i++) {
            System.out.println("  Outer loop i = " + i);
            for (int j = 1; j <= 3; j++) {
                if (j == 2) {
                    System.out.println("    Skipping j = 2");
                    continue;
                }
                System.out.println("    Inner loop i=" + i + ", j=" + j);
            }
        }
        
        // Mixed break and continue
        System.out.println("\nMixed break and continue:");
        outer: for (int i = 1; i <= 3; i++) {
            System.out.println("  Outer i = " + i);
            middle: for (int j = 1; j <= 3; j++) {
                System.out.println("    Middle j = " + j);
                for (int k = 1; k <= 3; k++) {
                    if (i == 2 && j == 2) {
                        System.out.println("      Breaking middle loop");
                        break middle;
                    }
                    if (k == 2) {
                        System.out.println("      Continuing to next j");
                        continue;
                    }
                    System.out.println("      Inner i=" + i + ", j=" + j + ", k=" + k);
                }
            }
        }
        
        // Complex nested pattern
        System.out.println("\nComplex nested pattern:");
        int[][] grid = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        boolean found = false;
        
        search: for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j] == 5) {
                    System.out.println("  Found 5 at [" + i + "][" + j + "]");
                    found = true;
                    break search;
                }
                if (found) break;
            }
        }
        
        if (!found) {
            System.out.println("  5 not found in grid");
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates real-world applications
     */
    private static void demonstrateRealWorldApplications() {
        System.out.println("7. Real-World Applications:");
        
        // User authentication with break
        System.out.println("User authentication:");
        String[] validPasswords = {"secret123", "admin456", "user789"};
        String[] attempts = {"wrong", "secret123", "admin456"};
        
        for (int i = 0; i < attempts.length; i++) {
            System.out.println("  Attempt " + (i + 1) + ": " + "*".repeat(attempts[i].length()));
            
            boolean valid = false;
            for (String validPass : validPasswords) {
                if (attempts[i].equals(validPass)) {
                    valid = true;
                    break;
                }
            }
            
            if (valid) {
                System.out.println("  Authentication successful!");
                break;
            } else {
                System.out.println("  Authentication failed!");
            }
        }
        
        // Data processing with continue
        System.out.println("\nData processing with continue:");
        double[] temperatures = {98.6, 99.1, 97.8, 100.2, 96.5};
        double sum = 0;
        int count = 0;
        
        for (double temp : temperatures) {
            if (temp > 100.0) {
                System.out.println("  Skipping abnormal temperature: " + temp + "°F");
                continue;
            }
            if (temp < 97.0) {
                System.out.println("  Skipping low temperature: " + temp + "°F");
                continue;
            }
            sum += temp;
            count++;
            System.out.println("  Processing normal temperature: " + temp + "°F");
        }
        
        double average = sum / count;
        System.out.println("  Average normal temperature: " + String.format("%.2f", average) + "°F");
        
        // Menu system with break
        System.out.println("\nMenu system with break:");
        String[] menuOptions = {"View", "Edit", "Delete", "Exit"};
        boolean exit = false;
        
        for (String option : menuOptions) {
            System.out.println("  Menu option: " + option);
            
            switch (option) {
                case "View":
                    System.out.println("    Viewing data...");
                    break;
                case "Edit":
                    System.out.println("    Editing data...");
                    break;
                case "Delete":
                    System.out.println("    Deleting data...");
                    break;
                case "Exit":
                    System.out.println("    Exiting system...");
                    exit = true;
                    break;
            }
            
            if (exit) {
                break;
            }
        }
        
        // Error handling with continue
        System.out.println("\nError handling with continue:");
        String[] inputs = {"123", "abc", "456", "789", "xyz"};
        
        for (String input : inputs) {
            try {
                int number = Integer.parseInt(input);
                System.out.println("  Valid number: " + number);
            } catch (NumberFormatException e) {
                System.out.println("  Invalid input: " + input + " (not a number)");
                continue;
            }
            
            if (number > 500) {
                System.out.println("  Number too large, skipping further processing");
                break;
            }
            
            System.out.println("  Processing number: " + number);
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates common patterns
     */
    private static void demonstrateCommonPatterns() {
        System.out.println("8. Common Break and Continue Patterns:");
        
        // Pattern 1: Search and break
        System.out.println("Search and break pattern:");
        int[] data = {10, 20, 30, 40, 50};
        int target = 30;
        int position = -1;
        
        for (int i = 0; i < data.length; i++) {
            if (data[i] == target) {
                position = i;
                System.out.println("  Found " + target + " at position " + i);
                break;
            }
        }
        
        if (position == -1) {
            System.out.println("  " + target + " not found");
        }
        
        // Pattern 2: Filter and continue
        System.out.println("\nFilter and continue pattern:");
        int[] scores = {85, 92, 78, 95, 88, 72, 91};
        int excellentCount = 0;
        
        for (int score : scores) {
            if (score < 90) {
                System.out.println("  Not excellent: " + score);
                continue;
            }
            excellentCount++;
            System.out.println("  Excellent: " + score);
        }
        System.out.println("  Total excellent scores: " + excellentCount);
        
        // Pattern 3: Validation with break
        System.out.println("\nValidation with break:");
        String[] usernames = {"user1", "user2", "admin", "guest"};
        String[] passwords = {"pass1", "pass2", "admin123", "guest123"};
        String loginUsername = "admin";
        String loginPassword = "wrong";
        
        for (int i = 0; i < usernames.length; i++) {
            if (usernames[i].equals(loginUsername) && passwords[i].equals(loginPassword)) {
                System.out.println("  Login successful for " + loginUsername);
                break;
            }
            System.out.println("  Login failed for " + usernames[i]);
        }
        
        // Pattern 4: Early termination
        System.out.println("\nEarly termination pattern:");
        int[] values = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int threshold = 6;
        int sum = 0;
        
        for (int val : values) {
            if (val > threshold) {
                System.out.println("  Threshold exceeded at " + val);
                break;
            }
            sum += val;
            System.out.println("  Adding " + val + ", sum = " + sum);
        }
        
        // Pattern 5: Skip processing
        System.out.println("\nSkip processing pattern:");
        String[] files = {"config.txt", "data.txt", "temp.tmp", "readme.md", "backup.bak"};
        
        for (String file : files) {
            if (file.endsWith(".tmp")) {
                System.out.println("  Skipping temporary file: " + file);
                continue;
            }
            System.out.println("  Processing file: " + file);
        }
        
        // Pattern 6: State machine with break
        System.out.println("\nState machine with break:");
        String[] states = {"START", "PROCESSING", "WAITING", "COMPLETE", "ERROR"};
        String currentState = "START";
        
        for (int i = 0; i < states.length; i++) {
            System.out.println("  Current state: " + currentState);
            
            switch (currentState) {
                case "START":
                    currentState = "PROCESSING";
                    break;
                case "PROCESSING":
                    currentState = "WAITING";
                    break;
                case "WAITING":
                    currentState = "COMPLETE";
                    break;
                case "COMPLETE":
                    System.out.println("  Process completed successfully!");
                    break;
                case "ERROR":
                    System.out.println("  Process failed!");
                    break;
            }
            
            if (currentState.equals("COMPLETE") || currentState.equals("ERROR")) {
                break;
            }
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates performance considerations
     */
    public static void demonstratePerformanceConsiderations() {
        System.out.println("9. Performance Considerations:");
        
        // Break vs continue performance
        int[] largeArray = new int[100000];
        for (int i = 0; i < largeArray.length; i++) {
            largeArray[i] = i;
        }
        
        // With break (early termination)
        long startTime = System.nanoTime();
        int sum1 = 0;
        for (int i = 0; i < largeArray.length; i++) {
            sum1 += largeArray[i];
            if (i >= 1000) break; // Early termination
        }
        long breakTime = System.nanoTime() - startTime;
        
        // Without break (full iteration)
        startTime = System.nanoTime();
        int sum2 = 0;
        for (int i = 0; i < largeArray.length; i++) {
            sum2 += largeArray[i];
        }
        long fullTime = System.nanoTime() - startTime;
        
        System.out.println("Early termination vs full iteration:");
        System.out.println("  With break (1000 elements): " + breakTime + " ns");
        System.out.println("  Without break (100000 elements): " + fullTime + " ns");
        System.out.println("  Performance gain: " + (fullTime - breakTime) + " ns");
        
        // Continue overhead
        int[] mixedArray = new int[10000];
        for (int i = 0; i < mixedArray.length; i++) {
            mixedArray[i] = i % 2; // 0 or 1
        }
        
        // With continue
        startTime = System.nanoTime();
        int evenSum = 0;
        for (int num : mixedArray) {
            if (num % 2 != 0) {
                continue; // Skip odd numbers
            }
            evenSum += num;
        }
        long continueTime = System.nanoTime() - startTime;
        
        // Without continue (conditional)
        startTime = System.nanoTime();
        int evenSum2 = 0;
        for (int num : mixedArray) {
            if (num % 2 == 0) {
                evenSum2 += num;
            }
        }
        long conditionalTime = System.nanoTime() - startTime;
        
        System.out.println("\nContinue vs conditional:");
        System.out.println("  With continue: " + continueTime + " ns");
        System.out.println("  With conditional: " + conditionalTime + " ns");
        System.out.println("  Results match: " + (evenSum == evenSum2));
        
        // Labeled break overhead
        System.out.println("\nLabeled break overhead:");
        int[][] matrix = new int[100][100];
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                matrix[i][j] = i * j;
            }
        }
        
        // With labeled break
        startTime = System.nanoTime();
        found: for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (matrix[i][j] == 5000) {
                    break found;
                }
            }
        }
        long labeledTime = System.nanoTime() - startTime;
        
        // Without labeled break
        startTime = System.nanoTime();
        boolean found2 = false;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (matrix[i][j] == 5000) {
                    found2 = true;
                    break;
                }
            }
            if (found2) break;
        }
        long unlabeledTime = System.nanoTime() - startTime;
        
        System.out.println("  Labeled break: " + labeledTime + " ns");
        System.out.println("  Unlabeled break: " + unlabeledTime + " ns");
        
        System.out.println();
    }
}
