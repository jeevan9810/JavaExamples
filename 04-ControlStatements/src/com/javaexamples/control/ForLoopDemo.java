package com.javaexamples.control;

/**
 * ForLoopDemo - Demonstrates for loop control statements in Java
 * 
 * This program shows:
 * - Basic for loop syntax
 * - For loop with multiple variables
 * - Nested for loops
 * - For loop with step increments
 * - For loop with decrement
 * - For loop with break and continue
 * - Enhanced for loop (for-each)
 * - Real-world loop applications
 * - Performance considerations
 * - Common loop patterns
 * 
 * @author Java Examples
 * @version 1.0
 * @since 1.0
 */
public class ForLoopDemo {
    
    /**
     * Main method to demonstrate for loops
     * 
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        System.out.println("=== For Loop Control Statements Demo ===\n");
        
        // Demonstrate basic for loop
        demonstrateBasicForLoop();
        
        // Show for loop with different increments
        demonstrateForLoopVariations();
        
        // Demonstrate nested for loops
        demonstrateNestedForLoops();
        
        // Show enhanced for loop
        demonstrateEnhancedForLoop();
        
        // Demonstrate break and continue
        demonstrateBreakAndContinue();
        
        // Real-world applications
        demonstrateRealWorldApplications();
        
        // Common loop patterns
        demonstrateCommonPatterns();
        
        // Performance considerations
        demonstratePerformanceConsiderations();
    }
    
    /**
     * Demonstrates basic for loop syntax
     */
    private static void demonstrateBasicForLoop() {
        System.out.println("1. Basic For Loop:");
        
        // Simple counting loop
        System.out.println("Counting from 1 to 5:");
        for (int i = 1; i <= 5; i++) {
            System.out.println("  Count: " + i);
        }
        
        // Loop with different start and end
        System.out.println("\nCounting from 10 to 15:");
        for (int i = 10; i <= 15; i++) {
            System.out.println("  Number: " + i);
        }
        
        // Loop with condition only (no initialization or increment in declaration)
        System.out.println("\nUsing external counter:");
        int counter = 0;
        for (; counter < 3; counter++) {
            System.out.println("  External counter: " + counter);
        }
        
        // Infinite loop with break (demonstration)
        System.out.println("\nControlled infinite loop:");
        int i = 0;
        for (;;) {
            if (i >= 3) break;
            System.out.println("  Infinite loop iteration: " + i);
            i++;
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates for loop variations
     */
    private static void demonstrateForLoopVariations() {
        System.out.println("2. For Loop Variations:");
        
        // Loop with step of 2
        System.out.println("Even numbers from 0 to 10:");
        for (int i = 0; i <= 10; i += 2) {
            System.out.println("  " + i);
        }
        
        // Loop with step of 5
        System.out.println("\nMultiples of 5 up to 50:");
        for (int i = 5; i <= 50; i += 5) {
            System.out.println("  " + i);
        }
        
        // Counting backwards
        System.out.println("\nCounting backwards from 10 to 1:");
        for (int i = 10; i >= 1; i--) {
            System.out.println("  " + i);
        }
        
        // Counting backwards with step
        System.out.println("\nCounting backwards by 2 from 20 to 10:");
        for (int i = 20; i >= 10; i -= 2) {
            System.out.println("  " + i);
        }
        
        // Multiple variables in initialization
        System.out.println("\nMultiple variables:");
        for (int i = 0, j = 10; i < j; i++, j--) {
            System.out.println("  i: " + i + ", j: " + j);
        }
        
        // Complex condition
        System.out.println("\nComplex condition:");
        for (int i = 0; i < 10 && i * i < 50; i++) {
            System.out.println("  i: " + i + ", i²: " + (i * i));
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates nested for loops
     */
    private static void demonstrateNestedForLoops() {
        System.out.println("3. Nested For Loops:");
        
        // Simple nested loop for multiplication table
        System.out.println("Multiplication table (2x2):");
        for (int i = 1; i <= 2; i++) {
            for (int j = 1; j <= 2; j++) {
                System.out.println("  " + i + " × " + j + " = " + (i * j));
            }
        }
        
        // Pattern printing with nested loops
        System.out.println("\nPattern printing:");
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        
        // 2D array iteration
        System.out.println("\n2D Array iteration:");
        int[][] matrix = {{1, 2}, {3, 4}, {5, 6}};
        for (int i = 0; i < matrix.length; i++) {
            System.out.print("  Row " + i + ": ");
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
        
        // Triple nested loop
        System.out.println("\nTriple nested loop:");
        for (int i = 1; i <= 2; i++) {
            for (int j = 1; j <= 2; j++) {
                for (int k = 1; k <= 2; k++) {
                    System.out.println("  (" + i + ", " + j + ", " + k + ")");
                }
            }
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates enhanced for loop (for-each)
     */
    private static void demonstrateEnhancedForLoop() {
        System.out.println("4. Enhanced For Loop (for-each):");
        
        // Array iteration
        int[] numbers = {10, 20, 30, 40, 50};
        System.out.println("Array elements:");
        for (int num : numbers) {
            System.out.println("  " + num);
        }
        
        // String array iteration
        String[] fruits = {"Apple", "Banana", "Orange", "Grape"};
        System.out.println("\nFruits:");
        for (String fruit : fruits) {
            System.out.println("  " + fruit);
        }
        
        // 2D array with enhanced for loop
        System.out.println("\n2D Array with enhanced for:");
        int[][] matrix = {{1, 2, 3}, {4, 5, 6}};
        for (int[] row : matrix) {
            System.out.print("  ");
            for (int element : row) {
                System.out.print(element + " ");
            }
            System.out.println();
        }
        
        // List-like iteration (using array as example)
        char[] vowels = {'a', 'e', 'i', 'o', 'u'};
        System.out.println("\nVowels:");
        for (char vowel : vowels) {
            System.out.println("  " + vowel);
        }
        
        // Enhanced for loop with calculation
        double[] prices = {19.99, 29.99, 39.99};
        double total = 0;
        System.out.println("\nCalculating total price:");
        for (double price : prices) {
            total += price;
            System.out.println("  Adding: $" + price);
        }
        System.out.println("  Total: $" + String.format("%.2f", total));
        
        System.out.println();
    }
    
    /**
     * Demonstrates break and continue in for loops
     */
    private static void demonstrateBreakAndContinue() {
        System.out.println("5. Break and Continue in For Loops:");
        
        // Break example
        System.out.println("Break example (stop at 3):");
        for (int i = 1; i <= 10; i++) {
            if (i == 4) {
                System.out.println("  Breaking at i = " + i);
                break;
            }
            System.out.println("  i = " + i);
        }
        
        // Continue example
        System.out.println("\nContinue example (skip multiples of 3):");
        for (int i = 1; i <= 10; i++) {
            if (i % 3 == 0) {
                System.out.println("  Skipping i = " + i);
                continue;
            }
            System.out.println("  Processing i = " + i);
        }
        
        // Break in nested loops with label
        System.out.println("\nLabeled break in nested loops:");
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
        
        // Continue in nested loops
        System.out.println("\nContinue in nested loops:");
        for (int i = 1; i <= 3; i++) {
            System.out.println("  Outer loop i = " + i);
            for (int j = 1; j <= 3; j++) {
                if (j == 2) {
                    System.out.println("    Skipping j = " + j);
                    continue;
                }
                System.out.println("    Processing i=" + i + ", j=" + j);
            }
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates real-world applications of for loops
     */
    private static void demonstrateRealWorldApplications() {
        System.out.println("6. Real-World Applications:");
        
        // Calculate factorial
        int n = 5;
        long factorial = 1;
        for (int i = 1; i <= n; i++) {
            factorial *= i;
        }
        System.out.println("Factorial of " + n + ": " + factorial);
        
        // Prime number checking
        int number = 17;
        boolean isPrime = true;
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) {
                isPrime = false;
                break;
            }
        }
        System.out.println(number + " is prime: " + isPrime);
        
        // Fibonacci sequence
        int count = 10;
        int a = 0, b = 1;
        System.out.println("\nFibonacci sequence (first " + count + " numbers):");
        for (int i = 0; i < count; i++) {
            System.out.print("  " + a);
            int next = a + b;
            a = b;
            b = next;
        }
        System.out.println();
        
        // Array statistics
        int[] data = {15, 23, 8, 42, 16, 33};
        int sum = 0, max = data[0], min = data[0];
        
        for (int num : data) {
            sum += num;
            if (num > max) max = num;
            if (num < min) min = num;
        }
        
        double average = (double) sum / data.length;
        System.out.println("\nArray Statistics:");
        System.out.println("  Data: " + java.util.Arrays.toString(data));
        System.out.println("  Sum: " + sum);
        System.out.println("  Average: " + String.format("%.2f", average));
        System.out.println("  Max: " + max);
        System.out.println("  Min: " + min);
        
        // Password strength checker
        String password = "MyPass123!";
        int strength = 0;
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) strength++;
            if (Character.isLowerCase(c)) strength++;
            if (Character.isDigit(c)) strength++;
            if (!Character.isLetterOrDigit(c)) strength++;
        }
        System.out.println("\nPassword strength analysis:");
        System.out.println("  Password: " + "*".repeat(password.length()));
        System.out.println("  Strength score: " + strength);
        
        System.out.println();
    }
    
    /**
     * Demonstrates common loop patterns
     */
    private static void demonstrateCommonPatterns() {
        System.out.println("7. Common Loop Patterns:");
        
        // Pattern 1: Accumulator pattern
        System.out.println("Accumulator pattern (sum of first 10 numbers):");
        int sum = 0;
        for (int i = 1; i <= 10; i++) {
            sum += i;
        }
        System.out.println("  Sum: " + sum);
        
        // Pattern 2: Counter pattern
        System.out.println("\nCounter pattern (count even numbers):");
        int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int evenCount = 0;
        for (int num : numbers) {
            if (num % 2 == 0) {
                evenCount++;
            }
        }
        System.out.println("  Even numbers count: " + evenCount);
        
        // Pattern 3: Search pattern
        System.out.println("\nSearch pattern (find first multiple of 7):");
        int target = 0;
        for (int num : numbers) {
            if (num % 7 == 0) {
                target = num;
                break;
            }
        }
        System.out.println("  First multiple of 7: " + target);
        
        // Pattern 4: Reversal pattern
        System.out.println("\nReversal pattern:");
        String original = "Hello";
        String reversed = "";
        for (int i = original.length() - 1; i >= 0; i--) {
            reversed += original.charAt(i);
        }
        System.out.println("  Original: " + original);
        System.out.println("  Reversed: " + reversed);
        
        // Pattern 5: Running total
        System.out.println("\nRunning total pattern:");
        int[] values = {5, 3, 8, 2, 7};
        int runningTotal = 0;
        for (int i = 0; i < values.length; i++) {
            runningTotal += values[i];
            System.out.println("  After adding " + values[i] + ": " + runningTotal);
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates performance considerations
     */
    private static void demonstratePerformanceConsiderations() {
        System.out.println("8. Performance Considerations:");
        
        // Compare traditional for loop vs enhanced for loop
        int[] array = new int[100000];
        for (int i = 0; i < array.length; i++) {
            array[i] = i;
        }
        
        // Traditional for loop
        long startTime = System.nanoTime();
        long sum1 = 0;
        for (int i = 0; i < array.length; i++) {
            sum1 += array[i];
        }
        long traditionalTime = System.nanoTime() - startTime;
        
        // Enhanced for loop
        startTime = System.nanoTime();
        long sum2 = 0;
        for (int num : array) {
            sum2 += num;
        }
        long enhancedTime = System.nanoTime() - startTime;
        
        System.out.println("Performance comparison (100,000 elements):");
        System.out.println("  Traditional for loop: " + traditionalTime + " ns");
        System.out.println("  Enhanced for loop: " + enhancedTime + " ns");
        System.out.println("  Results match: " + (sum1 == sum2));
        
        // Loop optimization tips
        System.out.println("\nLoop optimization tips:");
        
        // Cache array length
        startTime = System.nanoTime();
        long sum3 = 0;
        int length = array.length; // Cache length
        for (int i = 0; i < length; i++) {
            sum3 += array[i];
        }
        long cachedTime = System.nanoTime() - startTime;
        
        System.out.println("  With cached length: " + cachedTime + " ns");
        
        // Avoid method calls in loop condition
        String text = "Hello";
        startTime = System.nanoTime();
        for (int i = 0; i < text.length(); i++) { // Method call in condition
            // Process character
        }
        long methodCallTime = System.nanoTime() - startTime;
        
        startTime = System.nanoTime();
        int textLength = text.length(); // Cache method call
        for (int i = 0; i < textLength; i++) {
            // Process character
        }
        long cachedMethodTime = System.nanoTime() - startTime;
        
        System.out.println("  Method call in condition: " + methodCallTime + " ns");
        System.out.println("  Cached method call: " + cachedMethodTime + " ns");
        
        System.out.println();
    }
    
    /**
     * Demonstrates advanced for loop techniques
     */
    public static void demonstrateAdvancedTechniques() {
        System.out.println("9. Advanced For Loop Techniques:");
        
        // For loop with comma operator
        System.out.println("Multiple variables with comma operator:");
        for (int i = 0, j = 10; i < j; i++, j--) {
            System.out.println("  i: " + i + ", j: " + j);
        }
        
        // For loop with complex update
        System.out.println("\nComplex update expression:");
        for (int i = 1; i <= 10; i = i * 2) {
            System.out.println("  i: " + i);
        }
        
        // For loop with ternary operator
        System.out.println("\nFor loop with ternary in body:");
        for (int i = 1; i <= 5; i++) {
            String result = (i % 2 == 0) ? "even" : "odd";
            System.out.println("  " + i + " is " + result);
        }
        
        // For loop for string processing
        System.out.println("\nString processing with for loop:");
        String sentence = "Java is awesome";
        String[] words = sentence.split(" ");
        for (int i = 0; i < words.length; i++) {
            System.out.println("  Word " + (i + 1) + ": " + words[i]);
        }
        
        System.out.println();
    }
}
