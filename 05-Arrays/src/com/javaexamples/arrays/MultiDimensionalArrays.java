package com.javaexamples.arrays;

/**
 * MultiDimensionalArrays - Demonstrates multi-dimensional array operations in Java
 * 
 * This program shows:
 * - 2D array declaration and initialization
 * - 3D array operations
 * - Matrix operations
 * - Jagged arrays
 * - Multi-dimensional array iteration
 * - Common matrix algorithms
 * - Real-world applications
 * - Performance considerations
 * 
 * @author Java Examples
 * @version 1.0
 * @since 1.0
 */
public class MultiDimensionalArrays {
    
    /**
     * Main method to demonstrate multi-dimensional arrays
     * 
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        System.out.println("=== Multi-Dimensional Arrays Demonstration ===\n");
        
        // Demonstrate 2D arrays
        demonstrate2DArrays();
        
        // Show 3D arrays
        demonstrate3DArrays();
        
        // Demonstrate matrix operations
        demonstrateMatrixOperations();
        
        // Show jagged arrays
        demonstrateJaggedArrays();
        
        // Common algorithms
        demonstrateCommonAlgorithms();
        
        // Real-world applications
        demonstrateRealWorldApplications();
        
        // Performance considerations
        demonstratePerformance();
    }
    
    /**
     * Demonstrates 2D array operations
     */
    private static void demonstrate2DArrays() {
        System.out.println("1. 2D Array Operations:");
        
        // Declaration and initialization
        int[][] matrix = new int[3][4];
        System.out.println("Empty 3x4 matrix:");
        print2DArray(matrix);
        
        // Initialize with values
        int[][] initializedMatrix = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12}
        };
        System.out.println("\nInitialized 3x4 matrix:");
        print2DArray(initializedMatrix);
        
        // Access elements
        System.out.println("\nElement access:");
        System.out.println("matrix[0][0] = " + initializedMatrix[0][0]);
        System.out.println("matrix[1][2] = " + initializedMatrix[1][2]);
        System.out.println("matrix[2][3] = " + initializedMatrix[2][3]);
        
        // Modify elements
        initializedMatrix[0][0] = 100;
        initializedMatrix[1][2] = 200;
        initializedMatrix[2][3] = 300;
        
        System.out.println("\nAfter modification:");
        print2DArray(initializedMatrix);
        
        // Array properties
        System.out.println("\nArray properties:");
        System.out.println("Number of rows: " + initializedMatrix.length);
        System.out.println("Number of columns in row 0: " + initializedMatrix[0].length);
        System.out.println("Number of columns in row 1: " + initializedMatrix[1].length);
        System.out.println("Number of columns in row 2: " + initializedMatrix[2].length);
        
        // Dynamic 2D array creation
        int rows = 4;
        int cols = 5;
        int[][] dynamicMatrix = new int[rows][cols];
        
        // Fill with sequential numbers
        int counter = 1;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                dynamicMatrix[i][j] = counter++;
            }
        }
        
        System.out.println("\nDynamic 4x5 matrix:");
        print2DArray(dynamicMatrix);
        
        System.out.println();
    }
    
    /**
     * Demonstrates 3D array operations
     */
    private static void demonstrate3DArrays() {
        System.out.println("2. 3D Array Operations:");
        
        // Declaration and initialization
        int[][][] cube = new int[2][3][4];
        System.out.println("Empty 2x3x4 cube:");
        print3DArray(cube);
        
        // Initialize with values
        int[][][] initializedCube = {
            {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12}
            },
            {
                {13, 14, 15, 16},
                {17, 18, 19, 20},
                {21, 22, 23, 24}
            }
        };
        
        System.out.println("\nInitialized 2x3x4 cube:");
        print3DArray(initializedCube);
        
        // Access elements
        System.out.println("\nElement access:");
        System.out.println("cube[0][0][0] = " + initializedCube[0][0][0]);
        System.out.println("cube[1][1][2] = " + initializedCube[1][1][2]);
        System.out.println("cube[1][2][3] = " + initializedCube[1][2][3]);
        
        // Array properties
        System.out.println("\nArray properties:");
        System.out.println("Depth (first dimension): " + initializedCube.length);
        System.out.println("Rows (second dimension): " + initializedCube[0].length);
        System.out.println("Columns (third dimension): " + initializedCube[0][0].length);
        
        // Dynamic 3D array creation
        int[][][] dynamicCube = new int[2][2][3];
        int value = 1;
        
        for (int i = 0; i < dynamicCube.length; i++) {
            for (int j = 0; j < dynamicCube[i].length; j++) {
                for (int k = 0; k < dynamicCube[i][j].length; k++) {
                    dynamicCube[i][j][k] = value++;
                }
            }
        }
        
        System.out.println("\nDynamic 2x2x3 cube:");
        print3DArray(dynamicCube);
        
        System.out.println();
    }
    
    /**
     * Demonstrates matrix operations
     */
    private static void demonstrateMatrixOperations() {
        System.out.println("3. Matrix Operations:");
        
        // Matrix addition
        int[][] matrixA = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        
        int[][] matrixB = {
            {9, 8, 7},
            {6, 5, 4},
            {3, 2, 1}
        };
        
        System.out.println("Matrix A:");
        print2DArray(matrixA);
        
        System.out.println("\nMatrix B:");
        print2DArray(matrixB);
        
        int[][] sum = addMatrices(matrixA, matrixB);
        System.out.println("\nA + B:");
        print2DArray(sum);
        
        // Matrix multiplication
        int[][] matrixC = {
            {1, 2},
            {3, 4}
        };
        
        int[][] matrixD = {
            {5, 6},
            {7, 8}
        };
        
        System.out.println("\nMatrix C:");
        print2DArray(matrixC);
        
        System.out.println("\nMatrix D:");
        print2DArray(matrixD);
        
        int[][] product = multiplyMatrices(matrixC, matrixD);
        System.out.println("\nC × D:");
        print2DArray(product);
        
        // Transpose
        int[][] matrixE = {
            {1, 2, 3},
            {4, 5, 6}
        };
        
        System.out.println("\nOriginal matrix:");
        print2DArray(matrixE);
        
        int[][] transpose = transposeMatrix(matrixE);
        System.out.println("\nTranspose:");
        print2DArray(transpose);
        
        // Scalar multiplication
        int[][] matrixF = {
            {1, 2, 3},
            {4, 5, 6}
        };
        
        int scalar = 3;
        int[][] scaled = scalarMultiply(matrixF, scalar);
        
        System.out.println("\nScalar multiplication (× " + scalar + "):");
        print2DArray(scaled);
        
        System.out.println();
    }
    
    /**
     * Demonstrates jagged arrays
     */
    private static void demonstrateJaggedArrays() {
        System.out.println("4. Jagged Arrays:");
        
        // Declaration and initialization
        int[][] jagged = new int[4][];
        jagged[0] = new int[1];
        jagged[1] = new int[2];
        jagged[2] = new int[3];
        jagged[3] = new int[4];
        
        // Fill with values
        int value = 1;
        for (int i = 0; i < jagged.length; i++) {
            for (int j = 0; j < jagged[i].length; j++) {
                jagged[i][j] = value++;
            }
        }
        
        System.out.println("Jagged array:");
        printJaggedArray(jagged);
        
        // Alternative initialization
        int[][] jagged2 = {
            {1},
            {2, 3},
            {4, 5, 6},
            {7, 8, 9, 10}
        };
        
        System.out.println("\nJagged array (alternative):");
        printJaggedArray(jagged2);
        
        // Properties
        System.out.println("\nJagged array properties:");
        for (int i = 0; i < jagged2.length; i++) {
            System.out.println("Row " + i + " has " + jagged2[i].length + " elements");
        }
        
        // Triangle pattern
        int[][] triangle = new int[5][];
        for (int i = 0; i < triangle.length; i++) {
            triangle[i] = new int[i + 1];
            for (int j = 0; j <= i; j++) {
                triangle[i][j] = j + 1;
            }
        }
        
        System.out.println("\nTriangle pattern:");
        printJaggedArray(triangle);
        
        System.out.println();
    }
    
    /**
     * Demonstrates common algorithms
     */
    private static void demonstrateCommonAlgorithms() {
        System.out.println("5. Common Algorithms:");
        
        // Find maximum in 2D array
        int[][] matrix = {
            {3, 5, 1},
            {9, 2, 8},
            {4, 7, 6}
        };
        
        System.out.println("Matrix:");
        print2DArray(matrix);
        
        int max = findMax2D(matrix);
        int min = findMin2D(matrix);
        int sum = sum2D(matrix);
        
        System.out.println("Maximum: " + max);
        System.out.println("Minimum: " + min);
        System.out.println("Sum: " + sum);
        
        // Search for element
        int target = 7;
        boolean found = search2D(matrix, target);
        System.out.println("\nSearch for " + target + ": " + found);
        
        if (found) {
            int[] position = findPosition2D(matrix, target);
            System.out.println("Position: [" + position[0] + "][" + position[1] + "]");
        }
        
        // Diagonal sum
        int[][] squareMatrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        
        System.out.println("\nSquare matrix:");
        print2DArray(squareMatrix);
        
        int diagonalSum = sumDiagonals(squareMatrix);
        System.out.println("Diagonal sum: " + diagonalSum);
        
        // Border sum
        int borderSum = sumBorder(squareMatrix);
        System.out.println("Border sum: " + borderSum);
        
        // Rotate matrix
        int[][] rotateMatrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        
        System.out.println("\nOriginal matrix:");
        print2DArray(rotateMatrix);
        
        int[][] rotated = rotate90Degrees(rotateMatrix);
        System.out.println("\nRotated 90 degrees:");
        print2DArray(rotated);
        
        System.out.println();
    }
    
    /**
     * Demonstrates real-world applications
     */
    private static void demonstrateRealWorldApplications() {
        System.out.println("6. Real-World Applications:");
        
        // Tic-tac-toe board
        char[][] board = {
            {'X', 'O', 'X'},
            {'O', 'X', 'O'},
            {'O', 'X', 'X'}
        };
        
        System.out.println("Tic-tac-toe board:");
        printBoard(board);
        
        // Temperature data
        double[][] temperatures = {
            {65.5, 70.2, 68.9, 72.1}, // Week 1
            {71.3, 69.8, 73.2, 70.5}, // Week 2
            {68.7, 72.9, 71.1, 69.4}  // Week 3
        };
        
        System.out.println("\nTemperature data (°F):");
        printTemperatureData(temperatures);
        
        // Student grades
        String[][] studentGrades = {
            {"Alice", "90", "85", "92"},
            {"Bob", "78", "82", "88"},
            {"Charlie", "95", "89", "91"}
        };
        
        System.out.println("\nStudent grades:");
        printStudentGrades(studentGrades);
        
        // Image representation (3x3 grayscale)
        int[][] image = {
            {255, 128, 0},
            {128, 64, 128},
            {0, 128, 255}
        };
        
        System.out.println("\n3x3 grayscale image:");
        printImage(image);
        
        System.out.println();
    }
    
    /**
     * Demonstrates performance considerations
     */
    private static void demonstratePerformance() {
        System.out.println("7. Performance Considerations:");
        
        int size = 1000;
        int[][] matrix = new int[size][size];
        
        // Initialize matrix
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                matrix[i][j] = i + j;
            }
        }
        
        // Row-major vs column-major access
        long startTime = System.nanoTime();
        long sum = 0;
        
        // Row-major (cache-friendly)
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                sum += matrix[i][j];
            }
        }
        
        long rowMajorTime = System.nanoTime() - startTime;
        
        startTime = System.nanoTime();
        sum = 0;
        
        // Column-major (cache-unfriendly)
        for (int j = 0; j < size; j++) {
            for (int i = 0; i < size; i++) {
                sum += matrix[i][j];
            }
        }
        
        long columnMajorTime = System.nanoTime() - startTime;
        
        System.out.println("Access pattern comparison (" + size + "x" + size + " matrix):");
        System.out.println("Row-major access: " + rowMajorTime + " ns");
        System.out.println("Column-major access: " + columnMajorTime + " ns");
        System.out.println("Row-major is " + (columnMajorTime / rowMajorTime) + "x faster");
        
        // Memory usage
        Runtime runtime = Runtime.getRuntime();
        long memoryBefore = runtime.totalMemory() - runtime.freeMemory();
        
        int[][] largeMatrix = new int[500][500];
        
        long memoryAfter = runtime.totalMemory() - runtime.freeMemory();
        long memoryUsed = memoryAfter - memoryBefore;
        
        System.out.println("\nMemory usage:");
        System.out.println("500x500 int matrix uses: " + (memoryUsed / 1024) + " KB");
        System.out.println("Per element: " + (memoryUsed / (500 * 500)) + " bytes");
        
        System.out.println();
    }
    
    // Helper methods
    
    /**
     * Print 2D array
     */
    private static void print2DArray(int[][] array) {
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                System.out.printf("%4d", array[i][j]);
            }
            System.out.println();
        }
    }
    
    /**
     * Print 3D array
     */
    private static void print3DArray(int[][][] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.println("Layer " + i + ":");
            for (int j = 0; j < array[i].length; j++) {
                for (int k = 0; k < array[i][j].length; k++) {
                    System.out.printf("%4d", array[i][j][k]);
                }
                System.out.println();
            }
            System.out.println();
        }
    }
    
    /**
     * Print jagged array
     */
    private static void printJaggedArray(int[][] array) {
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                System.out.printf("%4d", array[i][j]);
            }
            System.out.println();
        }
    }
    
    /**
     * Add two matrices
     */
    private static int[][] addMatrices(int[][] a, int[][] b) {
        int rows = a.length;
        int cols = a[0].length;
        int[][] result = new int[rows][cols];
        
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = a[i][j] + b[i][j];
            }
        }
        
        return result;
    }
    
    /**
     * Multiply two matrices
     */
    private static int[][] multiplyMatrices(int[][] a, int[][] b) {
        int rowsA = a.length;
        int colsA = a[0].length;
        int colsB = b[0].length;
        
        int[][] result = new int[rowsA][colsB];
        
        for (int i = 0; i < rowsA; i++) {
            for (int j = 0; j < colsB; j++) {
                for (int k = 0; k < colsA; k++) {
                    result[i][j] += a[i][k] * b[k][j];
                }
            }
        }
        
        return result;
    }
    
    /**
     * Transpose matrix
     */
    private static int[][] transposeMatrix(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        
        int[][] result = new int[cols][rows];
        
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[j][i] = matrix[i][j];
            }
        }
        
        return result;
    }
    
    /**
     * Scalar multiplication
     */
    private static int[][] scalarMultiply(int[][] matrix, int scalar) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        
        int[][] result = new int[rows][cols];
        
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = matrix[i][j] * scalar;
            }
        }
        
        return result;
    }
    
    /**
     * Find maximum in 2D array
     */
    private static int findMax2D(int[][] array) {
        int max = array[0][0];
        
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                if (array[i][j] > max) {
                    max = array[i][j];
                }
            }
        }
        
        return max;
    }
    
    /**
     * Find minimum in 2D array
     */
    private static int findMin2D(int[][] array) {
        int min = array[0][0];
        
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                if (array[i][j] < min) {
                    min = array[i][j];
                }
            }
        }
        
        return min;
    }
    
    /**
     * Sum all elements in 2D array
     */
    private static int sum2D(int[][] array) {
        int sum = 0;
        
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                sum += array[i][j];
            }
        }
        
        return sum;
    }
    
    /**
     * Search for element in 2D array
     */
    private static boolean search2D(int[][] array, int target) {
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                if (array[i][j] == target) {
                    return true;
                }
            }
        }
        return false;
    }
    
    /**
     * Find position of element in 2D array
     */
    private static int[] findPosition2D(int[][] array, int target) {
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                if (array[i][j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{-1, -1};
    }
    
    /**
     * Sum diagonals of square matrix
     */
    private static int sumDiagonals(int[][] matrix) {
        int sum = 0;
        int n = matrix.length;
        
        for (int i = 0; i < n; i++) {
            sum += matrix[i][i]; // Main diagonal
            sum += matrix[i][n - 1 - i]; // Anti-diagonal
        }
        
        // If n is odd, center element was counted twice
        if (n % 2 == 1) {
            sum -= matrix[n/2][n/2];
        }
        
        return sum;
    }
    
    /**
     * Sum border elements
     */
    private static int sumBorder(int[][] matrix) {
        int sum = 0;
        int rows = matrix.length;
        int cols = matrix[0].length;
        
        // Top row
        for (int j = 0; j < cols; j++) {
            sum += matrix[0][j];
        }
        
        // Bottom row
        for (int j = 0; j < cols; j++) {
            sum += matrix[rows - 1][j];
        }
        
        // Left column (excluding corners)
        for (int i = 1; i < rows - 1; i++) {
            sum += matrix[i][0];
        }
        
        // Right column (excluding corners)
        for (int i = 1; i < rows - 1; i++) {
            sum += matrix[i][cols - 1];
        }
        
        return sum;
    }
    
    /**
     * Rotate matrix 90 degrees clockwise
     */
    private static int[][] rotate90Degrees(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        
        int[][] result = new int[cols][rows];
        
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[j][rows - 1 - i] = matrix[i][j];
            }
        }
        
        return result;
    }
    
    /**
     * Print game board
     */
    private static void printBoard(char[][] board) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                System.out.print(" " + board[i][j] + " ");
                if (j < board[i].length - 1) {
                    System.out.print("|");
                }
            }
            System.out.println();
            if (i < board.length - 1) {
                System.out.println("---+---+---");
            }
        }
    }
    
    /**
     * Print temperature data
     */
    private static void printTemperatureData(double[][] data) {
        String[] days = {"Mon", "Tue", "Wed", "Thu"};
        
        for (int i = 0; i < data.length; i++) {
            System.out.print("Week " + (i + 1) + ": ");
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%s: %.1f°F  ", days[j], data[i][j]);
            }
            System.out.println();
        }
    }
    
    /**
     * Print student grades
     */
    private static void printStudentGrades(String[][] grades) {
        System.out.printf("%-10s %8s %8s %8s%n", "Student", "Test1", "Test2", "Test3");
        System.out.println("--------------------------------");
        
        for (int i = 0; i < grades.length; i++) {
            System.out.printf("%-10s", grades[i][0]);
            for (int j = 1; j < grades[i].length; j++) {
                System.out.printf("%8s", grades[i][j]);
            }
            System.out.println();
        }
    }
    
    /**
     * Print image representation
     */
    private static void printImage(int[][] image) {
        for (int i = 0; i < image.length; i++) {
            for (int j = 0; j < image[i].length; j++) {
                int pixel = image[i][j];
                if (pixel == 0) {
                    System.out.print("  "); // Black
                } else if (pixel == 255) {
                    System.out.print("██"); // White
                } else {
                    System.out.print("░░"); // Gray
                }
            }
            System.out.println();
        }
    }
}
