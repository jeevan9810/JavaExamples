/**
 * PatternPrinting - Comprehensive pattern printing demonstration
 * 
 * This program demonstrates:
 * - Nested for loops for pattern creation
 * - While loops for dynamic patterns
 * - If-else statements for conditional printing
 * - Switch statements for pattern selection
 * - Break and continue for pattern control
 * - Mathematical patterns and shapes
 * - Number patterns and sequences
 * - ASCII art patterns
 */

import java.util.Scanner;

public class PatternPrinting {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== Pattern Printing Demonstration ===\n");
        
        // Basic patterns
        demonstrateBasicPatterns();
        
        // Number patterns
        demonstrateNumberPatterns();
        
        // Advanced patterns
        demonstrateAdvancedPatterns();
        
        // Interactive pattern menu
        interactivePatternMenu(scanner);
        
        // Special patterns
        demonstrateSpecialPatterns();
        
        scanner.close();
    }
    
    /**
     * Demonstrate basic patterns
     */
    static void demonstrateBasicPatterns() {
        System.out.println("1. Basic Patterns");
        
        // Right triangle
        System.out.println("\nRight Triangle:");
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        
        // Inverted right triangle
        System.out.println("\nInverted Right Triangle:");
        for (int i = 5; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        
        // Pyramid
        System.out.println("\nPyramid:");
        for (int i = 1; i <= 5; i++) {
            // Print spaces
            for (int j = 1; j <= 5 - i; j++) {
                System.out.print("  ");
            }
            // Print stars
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        
        // Diamond
        System.out.println("\nDiamond:");
        // Upper half
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3 - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        // Lower half
        for (int i = 3; i >= 1; i--) {
            for (int j = 1; j <= 3 - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        
        // Square
        System.out.println("\nSquare:");
        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= 8; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        
        // Hollow square
        System.out.println("\nHollow Square:");
        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= 8; j++) {
                if (i == 1 || i == 4 || j == 1 || j == 8) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
    
    /**
     * Demonstrate number patterns
     */
    static void demonstrateNumberPatterns() {
        System.out.println("\n2. Number Patterns");
        
        // Number triangle
        System.out.println("\nNumber Triangle:");
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
        
        // Reverse number triangle
        System.out.println("\nReverse Number Triangle:");
        for (int i = 5; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
        
        // Floyd's triangle
        System.out.println("\nFloyd's Triangle:");
        int number = 1;
        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(number + " ");
                number++;
            }
            System.out.println();
        }
        
        // Pascal's triangle
        System.out.println("\nPascal's Triangle:");
        for (int i = 0; i < 5; i++) {
            // Print spaces
            for (int j = 0; j < 5 - i; j++) {
                System.out.print(" ");
            }
            
            // Calculate and print values
            int value = 1;
            for (int j = 0; j <= i; j++) {
                System.out.print(value + " ");
                value = value * (i - j) / (j + 1);
            }
            System.out.println();
        }
        
        // Multiplication table pattern
        System.out.println("\nMultiplication Table Pattern:");
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                System.out.printf("%3d", i * j);
            }
            System.out.println();
        }
        
        // Prime number pattern
        System.out.println("\nPrime Number Pattern:");
        int primeCount = 0;
        int num = 2;
        
        while (primeCount < 15) {
            if (isPrime(num)) {
                System.out.print(num + " ");
                primeCount++;
                
                if (primeCount % 5 == 0) {
                    System.out.println();
                }
            }
            num++;
        }
    }
    
    /**
     * Demonstrate advanced patterns
     */
    static void demonstrateAdvancedPatterns() {
        System.out.println("\n3. Advanced Patterns");
        
        // Butterfly pattern
        System.out.println("\nButterfly Pattern:");
        int n = 4;
        
        // Upper half
        for (int i = 1; i <= n; i++) {
            // Left part
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            // Spaces
            for (int j = 1; j <= 2 * (n - i); j++) {
                System.out.print(" ");
            }
            // Right part
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        
        // Lower half
        for (int i = n; i >= 1; i--) {
            // Left part
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            // Spaces
            for (int j = 1; j <= 2 * (n - i); j++) {
                System.out.print(" ");
            }
            // Right part
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        
        // Number pyramid
        System.out.println("\nNumber Pyramid:");
        for (int i = 1; i <= 5; i++) {
            // Spaces
            for (int j = 1; j <= 5 - i; j++) {
                System.out.print("  ");
            }
            // Numbers
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            for (int j = i - 1; j >= 1; j--) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
        
        // Alphabet pattern
        System.out.println("\nAlphabet Pattern:");
        char ch = 'A';
        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(ch + " ");
                ch++;
            }
            System.out.println();
        }
        
        // Diamond with numbers
        System.out.println("\nDiamond with Numbers:");
        int rows = 3;
        
        // Upper half
        for (int i = 1; i <= rows; i++) {
            // Spaces
            for (int j = 1; j <= rows - i; j++) {
                System.out.print(" ");
            }
            // Numbers
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            for (int j = i - 1; j >= 1; j--) {
                System.out.print(j);
            }
            System.out.println();
        }
        
        // Lower half
        for (int i = rows; i >= 1; i--) {
            // Spaces
            for (int j = 1; j <= rows - i; j++) {
                System.out.print(" ");
            }
            // Numbers
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            for (int j = i - 1; j >= 1; j--) {
                System.out.print(j);
            }
            System.out.println();
        }
    }
    
    /**
     * Interactive pattern menu
     */
    static void interactivePatternMenu(Scanner scanner) {
        System.out.println("\n4. Interactive Pattern Menu");
        
        while (true) {
            System.out.println("\n--- Pattern Menu ---");
            System.out.println("1. Right Triangle");
            System.out.println("2. Pyramid");
            System.out.println("3. Diamond");
            System.out.println("4. Number Triangle");
            System.out.println("5. Custom Size Pattern");
            System.out.println("6. Exit");
            System.out.print("Choose a pattern (1-6): ");
            
            String choice = scanner.nextLine().trim();
            
            switch (choice) {
                case "1":
                    printCustomRightTriangle(scanner);
                    break;
                case "2":
                    printCustomPyramid(scanner);
                    break;
                case "3":
                    printCustomDiamond(scanner);
                    break;
                case "4":
                    printCustomNumberTriangle(scanner);
                    break;
                case "5":
                    printCustomPattern(scanner);
                    break;
                case "6":
                    System.out.println("Exiting pattern menu...");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }
    }
    
    /**
     * Print custom right triangle
     */
    static void printCustomRightTriangle(Scanner scanner) {
        System.out.print("Enter size: ");
        int size = getValidInt(scanner);
        
        System.out.print("Enter character: ");
        char ch = scanner.nextLine().charAt(0);
        
        System.out.println("\nCustom Right Triangle:");
        for (int i = 1; i <= size; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(ch + " ");
            }
            System.out.println();
        }
    }
    
    /**
     * Print custom pyramid
     */
    static void printCustomPyramid(Scanner scanner) {
        System.out.print("Enter size: ");
        int size = getValidInt(scanner);
        
        System.out.print("Enter character: ");
        char ch = scanner.nextLine().charAt(0);
        
        System.out.println("\nCustom Pyramid:");
        for (int i = 1; i <= size; i++) {
            // Spaces
            for (int j = 1; j <= size - i; j++) {
                System.out.print(" ");
            }
            // Characters
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print(ch);
            }
            System.out.println();
        }
    }
    
    /**
     * Print custom diamond
     */
    static void printCustomDiamond(Scanner scanner) {
        System.out.print("Enter size (odd number): ");
        int size = getValidInt(scanner);
        
        if (size % 2 == 0) {
            size++; // Make it odd
        }
        
        System.out.print("Enter character: ");
        char ch = scanner.nextLine().charAt(0);
        
        int half = size / 2;
        
        System.out.println("\nCustom Diamond:");
        // Upper half
        for (int i = 0; i <= half; i++) {
            // Spaces
            for (int j = 0; j < half - i; j++) {
                System.out.print(" ");
            }
            // Characters
            for (int j = 0; j < 2 * i + 1; j++) {
                System.out.print(ch);
            }
            System.out.println();
        }
        
        // Lower half
        for (int i = half - 1; i >= 0; i--) {
            // Spaces
            for (int j = 0; j < half - i; j++) {
                System.out.print(" ");
            }
            // Characters
            for (int j = 0; j < 2 * i + 1; j++) {
                System.out.print(ch);
            }
            System.out.println();
        }
    }
    
    /**
     * Print custom number triangle
     */
    static void printCustomNumberTriangle(Scanner scanner) {
        System.out.print("Enter size: ");
        int size = getValidInt(scanner);
        
        System.out.println("\nCustom Number Triangle:");
        for (int i = 1; i <= size; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
    
    /**
     * Print custom pattern
     */
    static void printCustomPattern(Scanner scanner) {
        System.out.print("Enter number of rows: ");
        int rows = getValidInt(scanner);
        
        System.out.print("Enter number of columns: ");
        int cols = getValidInt(scanner);
        
        System.out.print("Enter pattern character: ");
        char ch = scanner.nextLine().charAt(0);
        
        System.out.print("Hollow or Solid (H/S): ");
        String type = scanner.nextLine().trim().toUpperCase();
        
        System.out.println("\nCustom Pattern:");
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= cols; j++) {
                if (type.equals("H")) {
                    // Hollow pattern
                    if (i == 1 || i == rows || j == 1 || j == cols) {
                        System.out.print(ch);
                    } else {
                        System.out.print(" ");
                    }
                } else {
                    // Solid pattern
                    System.out.print(ch);
                }
            }
            System.out.println();
        }
    }
    
    /**
     * Demonstrate special patterns
     */
    static void demonstrateSpecialPatterns() {
        System.out.println("\n5. Special Patterns");
        
        // Heart pattern
        System.out.println("\nHeart Pattern:");
        printHeart();
        
        // Arrow pattern
        System.out.println("\nArrow Pattern:");
        printArrow();
        
        // Cross pattern
        System.out.println("\nCross Pattern:");
        printCross();
        
        // Zigzag pattern
        System.out.println("\nZigzag Pattern:");
        printZigzag();
        
        // Spiral pattern
        System.out.println("\nSpiral Pattern:");
        printSpiral();
    }
    
    /**
     * Print heart pattern
     */
    static void printHeart() {
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 7; j++) {
                if ((i == 0 && j % 3 != 0) || (i == 1 && j % 3 == 0) || 
                    (i - j == 2) || (i + j == 8)) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    
    /**
     * Print arrow pattern
     */
    static void printArrow() {
        // Upper part
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        
        // Lower part
        for (int i = 4; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    
    /**
     * Print cross pattern
     */
    static void printCross() {
        int size = 5;
        for (int i = 1; i <= size; i++) {
            for (int j = 1; j <= size; j++) {
                if (i == j || i + j == size + 1) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    
    /**
     * Print zigzag pattern
     */
    static void printZigzag() {
        int rows = 5;
        int cols = 10;
        
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= cols; j++) {
                if ((i == 1 && j % 4 == 1) || (i == 2 && j % 4 == 3) ||
                    (i == 3 && j % 4 == 1) || (i == 4 && j % 4 == 3) ||
                    (i == 5 && j % 4 == 1)) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    
    /**
     * Print spiral pattern
     */
    static void printSpiral() {
        int size = 5;
        int[][] spiral = new int[size][size];
        int value = 1;
        int minRow = 0, maxRow = size - 1;
        int minCol = 0, maxCol = size - 1;
        
        while (value <= size * size) {
            // Top row
            for (int j = minCol; j <= maxCol; j++) {
                spiral[minRow][j] = value++;
            }
            minRow++;
            
            // Right column
            for (int i = minRow; i <= maxRow; i++) {
                spiral[i][maxCol] = value++;
            }
            maxCol--;
            
            // Bottom row
            if (minRow <= maxRow) {
                for (int j = maxCol; j >= minCol; j--) {
                    spiral[maxRow][j] = value++;
                }
                maxRow--;
            }
            
            // Left column
            if (minCol <= maxCol) {
                for (int i = maxRow; i >= minRow; i--) {
                    spiral[i][minCol] = value++;
                }
                minCol++;
            }
        }
        
        // Print spiral
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                System.out.printf("%3d", spiral[i][j]);
            }
            System.out.println();
        }
    }
    
    /**
     * Get valid integer input
     */
    static int getValidInt(Scanner scanner) {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a number: ");
            }
        }
    }
    
    /**
     * Check if number is prime
     */
    static boolean isPrime(int n) {
        if (n <= 1) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;
        
        for (int i = 3; i * i <= n; i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }
    
    /**
     * Demonstrate mathematical patterns
     */
    static void demonstrateMathematicalPatterns() {
        System.out.println("\n6. Mathematical Patterns");
        
        // Fibonacci pattern
        System.out.println("\nFibonacci Pattern:");
        int a = 0, b = 1;
        for (int i = 1; i <= 10; i++) {
            System.out.print(a + " ");
            int next = a + b;
            a = b;
            b = next;
        }
        System.out.println();
        
        // Square number pattern
        System.out.println("\nSquare Number Pattern:");
        for (int i = 1; i <= 5; i++) {
            System.out.print(i * i + " ");
        }
        System.out.println();
        
        // Cube number pattern
        System.out.println("\nCube Number Pattern:");
        for (int i = 1; i <= 5; i++) {
            System.out.print(i * i * i + " ");
        }
        System.out.println();
        
        // Factorial pattern
        System.out.println("\nFactorial Pattern:");
        for (int i = 1; i <= 5; i++) {
            int factorial = 1;
            for (int j = 1; j <= i; j++) {
                factorial *= j;
            }
            System.out.print(factorial + " ");
        }
        System.out.println();
    }
    
    /**
     * Demonstrate ASCII art patterns
     */
    static void demonstrateASCIIPatterns() {
        System.out.println("\n7. ASCII Art Patterns");
        
        // Tree pattern
        System.out.println("\nChristmas Tree:");
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5 - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                if (j % 2 == 1) {
                    System.out.print("*");
                } else {
                    System.out.print("o");
                }
            }
            System.out.println();
        }
        
        // Tree trunk
        for (int i = 1; i <= 2; i++) {
            for (int j = 1; j <= 4; j++) {
                System.out.print(" ");
            }
            System.out.println("|||");
        }
        
        // Smiley face
        System.out.println("\nSmiley Face:");
        System.out.println("  *****  ");
        System.out.println(" *     * ");
        System.out.println("*  o o  *");
        System.out.println("*   ^   *");
        System.out.println(" * \\_/ * ");
        System.out.println("  *****  ");
        
        // House pattern
        System.out.println("\nHouse Pattern:");
        // Roof
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3 - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("/");
            }
            System.out.println();
        }
        // Walls
        for (int i = 1; i <= 4; i++) {
            System.out.print("|");
            for (int j = 1; j <= 5; j++) {
                if (i == 2 && (j == 2 || j == 4)) {
                    System.out.print("o");
                } else if (i == 3 && j == 3) {
                    System.out.print("-");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println("|");
        }
    }
}
