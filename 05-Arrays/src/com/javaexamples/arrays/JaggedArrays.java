package com.javaexamples.arrays;

/**
 * JaggedArrays - Demonstrates jagged array operations in Java
 * 
 * This program shows:
 * - Jagged array declaration and initialization
 * - Jagged array traversal
 * - Jagged array manipulation
 * - Triangle patterns with jagged arrays
 * - Dynamic jagged array creation
 * - Jagged array utilities
 * - Real-world applications
 * - Performance considerations
 * 
 * @author Java Examples
 * @version 1.0
 * @since 1.0
 */
public class JaggedArrays {
    
    /**
     * Main method to demonstrate jagged arrays
     * 
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        System.out.println("=== Jagged Arrays Demonstration ===\n");
        
        // Demonstrate basic jagged arrays
        demonstrateBasicJaggedArrays();
        
        // Show dynamic creation
        demonstrateDynamicCreation();
        
        // Demonstrate traversal
        demonstrateTraversal();
        
        // Show manipulation
        demonstrateManipulation();
        
        // Triangle patterns
        demonstrateTrianglePatterns();
        
        // Real-world applications
        demonstrateRealWorldApplications();
        
        // Performance considerations
        demonstratePerformance();
    }
    
    /**
     * Demonstrates basic jagged array operations
     */
    private static void demonstrateBasicJaggedArrays() {
        System.out.println("1. Basic Jagged Arrays:");
        
        // Declaration and initialization
        int[][] jagged = new int[4][];
        jagged[0] = new int[1];
        jagged[1] = new int[2];
        jagged[2] = new int[3];
        jagged[3] = new int[4];
        
        System.out.println("Empty jagged array:");
        printJaggedArray(jagged);
        
        // Initialize with values
        int[][] initialized = {
            {1},
            {2, 3},
            {4, 5, 6},
            {7, 8, 9, 10}
        };
        
        System.out.println("\nInitialized jagged array:");
        printJaggedArray(initialized);
        
        // Access elements
        System.out.println("\nElement access:");
        System.out.println("jagged[0][0] = " + initialized[0][0]);
        System.out.println("jagged[1][1] = " + initialized[1][1]);
        System.out.println("jagged[2][2] = " + initialized[2][2]);
        System.out.println("jagged[3][3] = " + initialized[3][3]);
        
        // Modify elements
        initialized[0][0] = 100;
        initialized[2][1] = 200;
        initialized[3][3] = 300;
        
        System.out.println("\nAfter modification:");
        printJaggedArray(initialized);
        
        // Array properties
        System.out.println("\nArray properties:");
        for (int i = 0; i < initialized.length; i++) {
            System.out.println("Row " + i + " has " + initialized[i].length + " elements");
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates dynamic jagged array creation
     */
    private static void demonstrateDynamicCreation() {
        System.out.println("2. Dynamic Jagged Array Creation:");
        
        // Create based on pattern
        int rows = 5;
        int[][] dynamic = new int[rows][];
        
        for (int i = 0; i < rows; i++) {
            dynamic[i] = new int[i + 1]; // Row i has i+1 elements
        }
        
        // Fill with sequential numbers
        int value = 1;
        for (int i = 0; i < dynamic.length; i++) {
            for (int j = 0; j < dynamic[i].length; j++) {
                dynamic[i][j] = value++;
            }
        }
        
        System.out.println("Dynamic jagged array:");
        printJaggedArray(dynamic);
        
        // Create with user input simulation
        int[][] userInput = createJaggedArray();
        System.out.println("\nUser input jagged array:");
        printJaggedArray(userInput);
        
        // Create with random sizes
        int[][] randomJagged = createRandomJaggedArray(4, 1, 6);
        System.out.println("\nRandom jagged array:");
        printJaggedArray(randomJagged);
        
        System.out.println();
    }
    
    /**
     * Demonstrates jagged array traversal
     */
    private static void demonstrateTraversal() {
        System.out.println("3. Jagged Array Traversal:");
        
        int[][] jagged = {
            {1, 2, 3},
            {4, 5},
            {6, 7, 8, 9}
        };
        
        System.out.println("Jagged array:");
        printJaggedArray(jagged);
        
        // Traditional nested loops
        System.out.println("\nTraditional traversal:");
        for (int i = 0; i < jagged.length; i++) {
            for (int j = 0; j < jagged[i].length; j++) {
                System.out.println("  [" + i + "][" + j + "] = " + jagged[i][j]);
            }
        }
        
        // Enhanced for loops
        System.out.println("\nEnhanced for traversal:");
        for (int[] row : jagged) {
            for (int element : row) {
                System.out.println("  Element: " + element);
            }
        }
        
        // Reverse traversal
        System.out.println("\nReverse traversal:");
        for (int i = jagged.length - 1; i >= 0; i--) {
            for (int j = jagged[i].length - 1; j >= 0; j--) {
                System.out.println("  [" + i + "][" + j + "] = " + jagged[i][j]);
            }
        }
        
        // Traversal with bounds checking
        System.out.println("\nSafe traversal:");
        for (int i = 0; i < jagged.length; i++) {
            if (jagged[i] != null) {
                for (int j = 0; j < jagged[i].length; j++) {
                    System.out.println("  [" + i + "][" + j + "] = " + jagged[i][j]);
                }
            }
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates jagged array manipulation
     */
    private static void demonstrateManipulation() {
        System.out.println("4. Jagged Array Manipulation:");
        
        int[][] jagged = {
            {1, 2, 3},
            {4, 5},
            {6, 7, 8}
        };
        
        System.out.println("Original jagged array:");
        printJaggedArray(jagged);
        
        // Add element to row
        jagged[0] = appendToRow(jagged[0], 99);
        System.out.println("\nAfter appending to row 0:");
        printJaggedArray(jagged);
        
        // Insert new row
        jagged = insertRow(jagged, 1, new int[]{100, 200});
        System.out.println("\nAfter inserting row at index 1:");
        printJaggedArray(jagged);
        
        // Delete row
        jagged = deleteRow(jagged, 2);
        System.out.println("\nAfter deleting row at index 2:");
        printJaggedArray(jagged);
        
        // Reverse each row
        int[][] reversedRows = new int[jagged.length][];
        for (int i = 0; i < jagged.length; i++) {
            reversedRows[i] = reverseRow(jagged[i]);
        }
        
        System.out.println("\nEach row reversed:");
        printJaggedArray(reversedRows);
        
        // Flatten jagged array
        int[] flattened = flatten(jagged);
        System.out.println("\nFlattened array:");
        System.out.println(java.util.Arrays.toString(flattened));
        
        // Calculate row sums
        int[] rowSums = calculateRowSums(jagged);
        System.out.println("\nRow sums:");
        for (int i = 0; i < rowSums.length; i++) {
            System.out.println("  Row " + i + ": " + rowSums[i]);
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates triangle patterns with jagged arrays
     */
    private static void demonstrateTrianglePatterns() {
        System.out.println("5. Triangle Patterns with Jagged Arrays:");
        
        // Left-aligned triangle
        int[][] leftTriangle = createLeftTriangle(5);
        System.out.println("Left-aligned triangle:");
        printJaggedArray(leftTriangle);
        
        // Right-aligned triangle
        int[][] rightTriangle = createRightTriangle(5);
        System.out.println("\nRight-aligned triangle:");
        printJaggedArray(rightTriangle);
        
        // Center-aligned triangle
        int[][] centerTriangle = createCenterTriangle(5);
        System.out.println("\nCenter-aligned triangle:");
        printJaggedArray(centerTriangle);
        
        // Number triangle
        int[][] numberTriangle = createNumberTriangle(5);
        System.out.println("\nNumber triangle:");
        printJaggedArray(numberTriangle);
        
        // Pascal's triangle
        int[][] pascalTriangle = createPascalTriangle(5);
        System.out.println("\nPascal's triangle:");
        printJaggedArray(pascalTriangle);
        
        // Floyd's triangle
        int[][] floydTriangle = createFloydTriangle(4);
        System.out.println("\nFloyd's triangle:");
        printJaggedArray(floydTriangle);
        
        System.out.println();
    }
    
    /**
     * Demonstrates real-world applications
     */
    private static void demonstrateRealWorldApplications() {
        System.out.println("6. Real-World Applications:");
        
        // Student grades by semester
        int[][] studentGrades = {
            {85, 90, 78},      // Fall semester
            {92, 88, 95},      // Spring semester
            {87, 91, 89}       // Summer semester
        };
        
        System.out.println("Student grades by semester:");
        printStudentGrades(studentGrades);
        
        // Sales data by quarter
        double[][] salesData = {
            {1000.50, 1200.75, 950.25},    // Q1
            {1100.00, 1350.50, 1050.75},   // Q2
            {1250.25, 1400.00, 1150.50},   // Q3
            {1300.75, 1450.25, 1200.00}    // Q4
        };
        
        System.out.println("\nSales data by quarter:");
        printSalesData(salesData);
        
        // File system representation
        String[][] fileSystem = {
            {"readme.txt", "config.xml"},
            {"main.java", "utils.java", "test.java"},
            {"data.csv", "backup.zip", "temp.log", "cache.tmp"}
        };
        
        System.out.println("\nFile system representation:");
        printFileSystem(fileSystem);
        
        // Menu categories
        String[][] menu = {
            {"Coffee", "Tea", "Juice"},           // Beverages
            {"Sandwich", "Salad", "Soup"},         // Food
            {"Cake", "Ice Cream", "Pie"}           // Desserts
        };
        
        System.out.println("\nMenu categories:");
        printMenu(menu);
        
        System.out.println();
    }
    
    /**
     * Demonstrates performance considerations
     */
    private static void demonstratePerformance() {
        System.out.println("7. Performance Considerations:");
        
        // Jagged vs rectangular array
        int[][] jagged = createRandomJaggedArray(1000, 10, 100);
        int[][] rectangular = new int[1000][50]; // Average size
        
        // Fill rectangular array
        for (int i = 0; i < rectangular.length; i++) {
            for (int j = 0; j < rectangular[i].length; j++) {
                rectangular[i][j] = i + j;
            }
        }
        
        // Access performance test
        long startTime = System.nanoTime();
        long jaggedSum = 0;
        
        for (int i = 0; i < jagged.length; i++) {
            for (int j = 0; j < jagged[i].length; j++) {
                jaggedSum += jagged[i][j];
            }
        }
        
        long jaggedTime = System.nanoTime() - startTime;
        
        startTime = System.nanoTime();
        long rectangularSum = 0;
        
        for (int i = 0; i < rectangular.length; i++) {
            for (int j = 0; j < rectangular[i].length; j++) {
                rectangularSum += rectangular[i][j];
            }
        }
        
        long rectangularTime = System.nanoTime() - startTime;
        
        System.out.println("Access performance comparison:");
        System.out.println("Jagged array access: " + jaggedTime + " ns");
        System.out.println("Rectangular array access: " + rectangularTime + " ns");
        System.out.println("Ratio: " + String.format("%.2f", (double) rectangularTime / jaggedTime));
        
        // Memory usage
        Runtime runtime = Runtime.getRuntime();
        long memoryBefore = runtime.totalMemory() - runtime.freeMemory();
        
        int[][] largeJagged = createRandomJaggedArray(100, 50, 200);
        
        long memoryAfter = runtime.totalMemory() - runtime.freeMemory();
        long memoryUsed = memoryAfter - memoryBefore;
        
        System.out.println("\nMemory usage:");
        System.out.println("Large jagged array uses: " + (memoryUsed / 1024) + " KB");
        
        // Flatten performance
        startTime = System.nanoTime();
        int[] flattened = flatten(jagged);
        long flattenTime = System.nanoTime() - startTime;
        
        System.out.println("Flatten performance:");
        System.out.println("Flatten time: " + flattenTime + " ns");
        System.out.println("Flattened elements: " + flattened.length);
        
        System.out.println();
    }
    
    // Helper methods
    
    /**
     * Create jagged array with user input
     */
    private static int[][] createJaggedArray() {
        // Simulate user input
        int[] rowSizes = {3, 5, 2, 4, 6};
        int[][] jagged = new int[rowSizes.length][];
        
        for (int i = 0; i < rowSizes.length; i++) {
            jagged[i] = new int[rowSizes[i]];
            for (int j = 0; j < rowSizes[i]; j++) {
                jagged[i][j] = (i + 1) * 10 + (j + 1);
            }
        }
        
        return jagged;
    }
    
    /**
     * Create random jagged array
     */
    private static int[][] createRandomJaggedArray(int rows, int minCols, int maxCols) {
        java.util.Random random = new java.util.Random();
        int[][] jagged = new int[rows][];
        
        for (int i = 0; i < rows; i++) {
            int cols = random.nextInt(maxCols - minCols + 1) + minCols;
            jagged[i] = new int[cols];
            
            for (int j = 0; j < cols; j++) {
                jagged[i][j] = random.nextInt(100);
            }
        }
        
        return jagged;
    }
    
    /**
     * Print jagged array
     */
    private static void printJaggedArray(int[][] jagged) {
        for (int i = 0; i < jagged.length; i++) {
            System.out.print("  Row " + i + ": ");
            for (int j = 0; j < jagged[i].length; j++) {
                System.out.printf("%4d", jagged[i][j]);
            }
            System.out.println();
        }
    }
    
    /**
     * Append element to row
     */
    private static int[] appendToRow(int[] row, int element) {
        int[] newRow = new int[row.length + 1];
        System.arraycopy(row, 0, newRow, 0, row.length);
        newRow[row.length] = element;
        return newRow;
    }
    
    /**
     * Insert row at index
     */
    private static int[][] insertRow(int[][] jagged, int index, int[] newRow) {
        if (index < 0 || index > jagged.length) {
            throw new IllegalArgumentException("Invalid index");
        }
        
        int[][] result = new int[jagged.length + 1][];
        System.arraycopy(jagged, 0, result, 0, index);
        result[index] = newRow;
        System.arraycopy(jagged, index, result, index + 1, jagged.length - index);
        
        return result;
    }
    
    /**
     * Delete row at index
     */
    private static int[][] deleteRow(int[][] jagged, int index) {
        if (index < 0 || index >= jagged.length) {
            throw new IllegalArgumentException("Invalid index");
        }
        
        int[][] result = new int[jagged.length - 1][];
        System.arraycopy(jagged, 0, result, 0, index);
        System.arraycopy(jagged, index + 1, result, index, jagged.length - index - 1);
        
        return result;
    }
    
    /**
     * Reverse row
     */
    private static int[] reverseRow(int[] row) {
        int[] reversed = new int[row.length];
        for (int i = 0; i < row.length; i++) {
            reversed[i] = row[row.length - 1 - i];
        }
        return reversed;
    }
    
    /**
     * Flatten jagged array
     */
    private static int[] flatten(int[][] jagged) {
        int totalElements = 0;
        for (int[] row : jagged) {
            totalElements += row.length;
        }
        
        int[] flattened = new int[totalElements];
        int index = 0;
        
        for (int[] row : jagged) {
            for (int element : row) {
                flattened[index++] = element;
            }
        }
        
        return flattened;
    }
    
    /**
     * Calculate row sums
     */
    private static int[] calculateRowSums(int[][] jagged) {
        int[] sums = new int[jagged.length];
        
        for (int i = 0; i < jagged.length; i++) {
            int sum = 0;
            for (int element : jagged[i]) {
                sum += element;
            }
            sums[i] = sum;
        }
        
        return sums;
    }
    
    // Triangle pattern methods
    
    /**
     * Create left-aligned triangle
     */
    private static int[][] createLeftTriangle(int size) {
        int[][] triangle = new int[size][];
        
        for (int i = 0; i < size; i++) {
            triangle[i] = new int[i + 1];
            for (int j = 0; j <= i; j++) {
                triangle[i][j] = j + 1;
            }
        }
        
        return triangle;
    }
    
    /**
     * Create right-aligned triangle
     */
    private static int[][] createRightTriangle(int size) {
        int[][] triangle = new int[size][];
        
        for (int i = 0; i < size; i++) {
            triangle[i] = new int[i + 1];
            int spaces = size - i - 1;
            
            for (int j = 0; j < spaces; j++) {
                triangle[i][j] = 0;
            }
            
            for (int j = spaces; j <= i; j++) {
                triangle[i][j] = j - spaces + 1;
            }
        }
        
        return triangle;
    }
    
    /**
     * Create center-aligned triangle
     */
    private static int[][] createCenterTriangle(int size) {
        int[][] triangle = new int[size][];
        
        for (int i = 0; i < size; i++) {
            triangle[i] = new int[size];
            int elements = i + 1;
            int spaces = (size - elements) / 2;
            
            // Left spaces
            for (int j = 0; j < spaces; j++) {
                triangle[i][j] = 0;
            }
            
            // Elements
            for (int j = 0; j < elements; j++) {
                triangle[i][spaces + j] = j + 1;
            }
            
            // Right spaces
            for (int j = spaces + elements; j < size; j++) {
                triangle[i][j] = 0;
            }
        }
        
        return triangle;
    }
    
    /**
     * Create number triangle
     */
    private static int[][] createNumberTriangle(int size) {
        int[][] triangle = new int[size][];
        int number = 1;
        
        for (int i = 0; i < size; i++) {
            triangle[i] = new int[i + 1];
            for (int j = 0; j <= i; j++) {
                triangle[i][j] = number++;
            }
        }
        
        return triangle;
    }
    
    /**
     * Create Pascal's triangle
     */
    private static int[][] createPascalTriangle(int rows) {
        int[][] triangle = new int[rows][];
        
        for (int i = 0; i < rows; i++) {
            triangle[i] = new int[i + 1];
            triangle[i][0] = 1;
            
            for (int j = 1; j < i; j++) {
                triangle[i][j] = triangle[i - 1][j - 1] + triangle[i - 1][j];
            }
            
            triangle[i][i] = 1;
        }
        
        return triangle;
    }
    
    /**
     * Create Floyd's triangle
     */
    private static int[][] createFloydTriangle(int rows) {
        int[][] triangle = new int[rows][];
        int number = 1;
        
        for (int i = 0; i < rows; i++) {
            triangle[i] = new int[rows];
            for (int j = 0; j < rows; j++) {
                if (j <= i) {
                    triangle[i][j] = number++;
                } else {
                    triangle[i][j] = 0;
                }
            }
        }
        
        return triangle;
    }
    
    // Print methods for real-world applications
    
    /**
     * Print student grades
     */
    private static void printStudentGrades(int[][] grades) {
        String[] semesters = {"Fall", "Spring", "Summer"};
        
        for (int i = 0; i < grades.length; i++) {
            System.out.print("  " + semesters[i] + ": ");
            for (int grade : grades[i]) {
                System.out.print(grade + " ");
            }
            System.out.println();
        }
    }
    
    /**
     * Print sales data
     */
    private static void printSalesData(double[][] sales) {
        String[] quarters = {"Q1", "Q2", "Q3", "Q4"};
        
        for (int i = 0; i < sales.length; i++) {
            System.out.print("  " + quarters[i] + ": ");
            for (double sale : sales[i]) {
                System.out.printf("$%.2f ", sale);
            }
            System.out.println();
        }
    }
    
    /**
     * Print file system
     */
    private static void printFileSystem(String[][] files) {
        String[] directories = {"Root", "Documents", "Downloads"};
        
        for (int i = 0; i < files.length; i++) {
            System.out.println("  " + directories[i] + ":");
            for (String file : files[i]) {
                System.out.println("    " + file);
            }
        }
    }
    
    /**
     * Print menu
     */
    private static void printMenu(String[][] menu) {
        String[] categories = {"Beverages", "Food", "Desserts"};
        
        for (int i = 0; i < menu.length; i++) {
            System.out.println("  " + categories[i] + ":");
            for (String item : menu[i]) {
                System.out.println("    " + item);
            }
        }
    }
}
