package com.javaexamples.arrays;

/**
 * ArrayBasics - Demonstrates fundamental array operations in Java
 * 
 * This program shows:
 * - Array declaration and initialization
 * - Array access and modification
 * - Array length and bounds checking
 * - Array copying and cloning
 * - Array iteration techniques
 * - Array utility methods
 * - Common array operations
 * - Performance considerations
 * 
 * @author Java Examples
 * @version 1.0
 * @since 1.0
 */
public class ArrayBasics {
    
    /**
     * Main method to demonstrate array basics
     * 
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        System.out.println("=== Array Basics Demonstration ===\n");
        
        // Demonstrate array declaration and initialization
        demonstrateArrayDeclaration();
        
        // Show array access and modification
        demonstrateArrayAccess();
        
        // Demonstrate array bounds
        demonstrateArrayBounds();
        
        // Show array copying techniques
        demonstrateArrayCopying();
        
        // Demonstrate iteration methods
        demonstrateArrayIteration();
        
        // Show utility methods
        demonstrateUtilityMethods();
        
        // Demonstrate array operations
        demonstrateArrayOperations();
        
        // Performance considerations
        demonstratePerformance();
    }
    
    /**
     * Demonstrates array declaration and initialization
     */
    private static void demonstrateArrayDeclaration() {
        System.out.println("1. Array Declaration and Initialization:");
        
        // Declaration only
        int[] numbers;
        String[] names;
        double[] prices;
        
        // Initialization with size
        numbers = new int[5];
        names = new String[3];
        prices = new double[4];
        
        System.out.println("Arrays initialized with default values:");
        System.out.println("  int array: " + java.util.Arrays.toString(numbers));
        System.out.println("  String array: " + java.util.Arrays.toString(names));
        System.out.println("  double array: " + java.util.Arrays.toString(prices));
        
        // Declaration and initialization with values
        int[] scores = {90, 85, 78, 92, 88};
        String[] fruits = {"Apple", "Banana", "Orange", "Grape"};
        double[] values = {1.5, 2.7, 3.9, 4.2};
        
        System.out.println("\nArrays initialized with values:");
        System.out.println("  scores: " + java.util.Arrays.toString(scores));
        System.out.println("  fruits: " + java.util.Arrays.toString(fruits));
        System.out.println("  values: " + java.util.Arrays.toString(values));
        
        // Anonymous array
        int[] anonymousArray = new int[]{1, 2, 3, 4, 5};
        System.out.println("  anonymous: " + java.util.Arrays.toString(anonymousArray));
        
        System.out.println();
    }
    
    /**
     * Demonstrates array access and modification
     */
    private static void demonstrateArrayAccess() {
        System.out.println("2. Array Access and Modification:");
        
        int[] numbers = {10, 20, 30, 40, 50};
        System.out.println("Original array: " + java.util.Arrays.toString(numbers));
        
        // Access elements
        System.out.println("Element at index 0: " + numbers[0]);
        System.out.println("Element at index 2: " + numbers[2]);
        System.out.println("Element at index 4: " + numbers[4]);
        
        // Modify elements
        numbers[0] = 100;
        numbers[2] = 300;
        numbers[4] = 500;
        
        System.out.println("After modification: " + java.util.Arrays.toString(numbers));
        
        // String array operations
        String[] colors = {"Red", "Green", "Blue"};
        System.out.println("\nOriginal colors: " + java.util.Arrays.toString(colors));
        
        colors[1] = "Yellow";
        System.out.println("After modification: " + java.util.Arrays.toString(colors));
        
        // Double array operations
        double[] temperatures = {98.6, 99.1, 97.8};
        System.out.println("\nTemperatures: " + java.util.Arrays.toString(temperatures));
        
        temperatures[1] = 99.5;
        System.out.println("After update: " + java.util.Arrays.toString(temperatures));
        
        System.out.println();
    }
    
    /**
     * Demonstrates array bounds and length
     */
    private static void demonstrateArrayBounds() {
        System.out.println("3. Array Bounds and Length:");
        
        int[] array = {1, 2, 3, 4, 5};
        System.out.println("Array: " + java.util.Arrays.toString(array));
        System.out.println("Length: " + array.length);
        
        // Valid access
        System.out.println("First element (index 0): " + array[0]);
        System.out.println("Last element (index " + (array.length - 1) + "): " + array[array.length - 1]);
        
        // Iterating with bounds check
        System.out.println("\nSafe iteration:");
        for (int i = 0; i < array.length; i++) {
            System.out.println("  Index " + i + ": " + array[i]);
        }
        
        // Bounds checking example
        System.out.println("\nBounds checking:");
        int index = 2;
        if (index >= 0 && index < array.length) {
            System.out.println("  Index " + index + " is valid: " + array[index]);
        } else {
            System.out.println("  Index " + index + " is invalid");
        }
        
        // Safe access method
        System.out.println("\nSafe access method:");
        System.out.println("  getElement(array, 2): " + getElement(array, 2));
        System.out.println("  getElement(array, 10): " + getElement(array, 10));
        
        System.out.println();
    }
    
    /**
     * Demonstrates array copying techniques
     */
    private static void demonstrateArrayCopying() {
        System.out.println("4. Array Copying Techniques:");
        
        int[] original = {1, 2, 3, 4, 5};
        System.out.println("Original array: " + java.util.Arrays.toString(original));
        
        // Method 1: Arrays.copyOf()
        int[] copy1 = java.util.Arrays.copyOf(original, original.length);
        System.out.println("Arrays.copyOf(): " + java.util.Arrays.toString(copy1));
        
        // Method 2: Arrays.copyOfRange()
        int[] copy2 = java.util.Arrays.copyOfRange(original, 1, 4);
        System.out.println("Arrays.copyOfRange(1,4): " + java.util.Arrays.toString(copy2));
        
        // Method 3: System.arraycopy()
        int[] copy3 = new int[original.length];
        System.arraycopy(original, 0, copy3, 0, original.length);
        System.out.println("System.arraycopy(): " + java.util.Arrays.toString(copy3));
        
        // Method 4: clone()
        int[] copy4 = original.clone();
        System.out.println("clone(): " + java.util.Arrays.toString(copy4));
        
        // Manual copying
        int[] copy5 = new int[original.length];
        for (int i = 0; i < original.length; i++) {
            copy5[i] = original[i];
        }
        System.out.println("Manual copy: " + java.util.Arrays.toString(copy5));
        
        // Demonstrate reference vs copy
        System.out.println("\nReference vs Copy:");
        int[] reference = original;
        int[] deepCopy = original.clone();
        
        original[0] = 999;
        System.out.println("After modifying original[0]:");
        System.out.println("  Original: " + java.util.Arrays.toString(original));
        System.out.println("  Reference: " + java.util.Arrays.toString(reference));
        System.out.println("  Deep copy: " + java.util.Arrays.toString(deepCopy));
        
        System.out.println();
    }
    
    /**
     * Demonstrates array iteration methods
     */
    private static void demonstrateArrayIteration() {
        System.out.println("5. Array Iteration Methods:");
        
        String[] fruits = {"Apple", "Banana", "Orange", "Grape", "Mango"};
        System.out.println("Array: " + java.util.Arrays.toString(fruits));
        
        // Traditional for loop
        System.out.println("\nTraditional for loop:");
        for (int i = 0; i < fruits.length; i++) {
            System.out.println("  Index " + i + ": " + fruits[i]);
        }
        
        // Enhanced for loop
        System.out.println("\nEnhanced for loop:");
        for (String fruit : fruits) {
            System.out.println("  Fruit: " + fruit);
        }
        
        // While loop
        System.out.println("\nWhile loop:");
        int i = 0;
        while (i < fruits.length) {
            System.out.println("  Fruit " + i + ": " + fruits[i]);
            i++;
        }
        
        // Do-while loop
        System.out.println("\nDo-while loop:");
        int j = 0;
        do {
            System.out.println("  Fruit " + j + ": " + fruits[j]);
            j++;
        } while (j < fruits.length);
        
        // Reverse iteration
        System.out.println("\nReverse iteration:");
        for (int k = fruits.length - 1; k >= 0; k--) {
            System.out.println("  Fruit " + k + ": " + fruits[k]);
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates array utility methods
     */
    private static void demonstrateUtilityMethods() {
        System.out.println("6. Array Utility Methods:");
        
        // toString() method
        int[] numbers = {3, 1, 4, 1, 5, 9, 2, 6};
        System.out.println("Original array: " + java.util.Arrays.toString(numbers));
        
        // sort() method
        int[] sorted = numbers.clone();
        java.util.Arrays.sort(sorted);
        System.out.println("Sorted array: " + java.util.Arrays.toString(sorted));
        
        // fill() method
        int[] filled = new int[5];
        java.util.Arrays.fill(filled, 7);
        System.out.println("Filled array: " + java.util.Arrays.toString(filled));
        
        // equals() method
        int[] array1 = {1, 2, 3};
        int[] array2 = {1, 2, 3};
        int[] array3 = {1, 2, 4};
        
        System.out.println("\nArray comparison:");
        System.out.println("  array1 equals array2: " + java.util.Arrays.equals(array1, array2));
        System.out.println("  array1 equals array3: " + java.util.Arrays.equals(array1, array3));
        
        // hashCode() method
        System.out.println("\nHash codes:");
        System.out.println("  array1 hashCode: " + java.util.Arrays.hashCode(array1));
        System.out.println("  array2 hashCode: " + java.util.Arrays.hashCode(array2));
        System.out.println("  array3 hashCode: " + java.util.Arrays.hashCode(array3));
        
        // binarySearch() method (requires sorted array)
        int[] sortedArray = {10, 20, 30, 40, 50};
        int index = java.util.Arrays.binarySearch(sortedArray, 30);
        System.out.println("\nBinary search:");
        System.out.println("  Array: " + java.util.Arrays.toString(sortedArray));
        System.out.println("  Search for 30: index " + index);
        
        index = java.util.Arrays.binarySearch(sortedArray, 35);
        System.out.println("  Search for 35: index " + index + " (not found)");
        
        System.out.println();
    }
    
    /**
     * Demonstrates common array operations
     */
    private static void demonstrateArrayOperations() {
        System.out.println("7. Common Array Operations:");
        
        // Find maximum and minimum
        int[] numbers = {45, 12, 89, 23, 67, 34, 90};
        System.out.println("Numbers: " + java.util.Arrays.toString(numbers));
        
        int max = findMaximum(numbers);
        int min = findMinimum(numbers);
        int sum = calculateSum(numbers);
        double average = calculateAverage(numbers);
        
        System.out.println("Maximum: " + max);
        System.out.println("Minimum: " + min);
        System.out.println("Sum: " + sum);
        System.out.println("Average: " + String.format("%.2f", average));
        
        // Reverse array
        int[] reversed = reverseArray(numbers);
        System.out.println("Reversed: " + java.util.Arrays.toString(reversed));
        
        // Count occurrences
        int[] data = {1, 2, 3, 2, 4, 2, 5, 2, 6};
        int target = 2;
        int count = countOccurrences(data, target);
        System.out.println("\nData: " + java.util.Arrays.toString(data));
        System.out.println("Occurrences of " + target + ": " + count);
        
        // Check if array contains element
        boolean contains = contains(data, 5);
        System.out.println("Contains 5: " + contains);
        
        // Remove duplicates
        int[] withDuplicates = {1, 2, 2, 3, 4, 4, 5, 5, 5};
        int[] unique = removeDuplicates(withDuplicates);
        System.out.println("\nWith duplicates: " + java.util.Arrays.toString(withDuplicates));
        System.out.println("Unique elements: " + java.util.Arrays.toString(unique));
        
        System.out.println();
    }
    
    /**
     * Demonstrates performance considerations
     */
    private static void demonstratePerformance() {
        System.out.println("8. Performance Considerations:");
        
        int size = 100000;
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = i;
        }
        
        // Access performance
        long startTime = System.nanoTime();
        int sum = 0;
        for (int i = 0; i < size; i++) {
            sum += array[i];
        }
        long accessTime = System.nanoTime() - startTime;
        
        // Enhanced for loop performance
        startTime = System.nanoTime();
        sum = 0;
        for (int value : array) {
            sum += value;
        }
        long enhancedTime = System.nanoTime() - startTime;
        
        System.out.println("Performance comparison (" + size + " elements):");
        System.out.println("  Traditional for loop: " + accessTime + " ns");
        System.out.println("  Enhanced for loop: " + enhancedTime + " ns");
        
        // Array vs ArrayList performance
        java.util.ArrayList<Integer> list = new java.util.ArrayList<>();
        for (int i = 0; i < size; i++) {
            list.add(i);
        }
        
        startTime = System.nanoTime();
        sum = 0;
        for (int i = 0; i < size; i++) {
            sum += list.get(i);
        }
        long listTime = System.nanoTime() - startTime;
        
        System.out.println("\nArray vs ArrayList access:");
        System.out.println("  Array access: " + accessTime + " ns");
        System.out.println("  ArrayList access: " + listTime + " ns");
        System.out.println("  Array is " + (listTime / accessTime) + "x faster");
        
        // Memory usage
        Runtime runtime = Runtime.getRuntime();
        long memoryBefore = runtime.totalMemory() - runtime.freeMemory();
        
        int[] largeArray = new int[1000000];
        
        long memoryAfter = runtime.totalMemory() - runtime.freeMemory();
        long memoryUsed = memoryAfter - memoryBefore;
        
        System.out.println("\nMemory usage:");
        System.out.println("  1,000,000 integers use: " + (memoryUsed / 1024) + " KB");
        System.out.println("  Per integer: " + (memoryUsed / 1000000) + " bytes");
        
        System.out.println();
    }
    
    // Helper methods
    
    /**
     * Safely get element from array
     */
    private static int getElement(int[] array, int index) {
        if (index >= 0 && index < array.length) {
            return array[index];
        }
        return -1; // Or throw exception
    }
    
    /**
     * Find maximum element in array
     */
    private static int findMaximum(int[] array) {
        if (array.length == 0) {
            throw new IllegalArgumentException("Array is empty");
        }
        
        int max = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i] > max) {
                max = array[i];
            }
        }
        return max;
    }
    
    /**
     * Find minimum element in array
     */
    private static int findMinimum(int[] array) {
        if (array.length == 0) {
            throw new IllegalArgumentException("Array is empty");
        }
        
        int min = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i] < min) {
                min = array[i];
            }
        }
        return min;
    }
    
    /**
     * Calculate sum of array elements
     */
    private static int calculateSum(int[] array) {
        int sum = 0;
        for (int value : array) {
            sum += value;
        }
        return sum;
    }
    
    /**
     * Calculate average of array elements
     */
    private static double calculateAverage(int[] array) {
        if (array.length == 0) {
            return 0.0;
        }
        return (double) calculateSum(array) / array.length;
    }
    
    /**
     * Reverse array
     */
    private static int[] reverseArray(int[] array) {
        int[] reversed = new int[array.length];
        for (int i = 0; i < array.length; i++) {
            reversed[i] = array[array.length - 1 - i];
        }
        return reversed;
    }
    
    /**
     * Count occurrences of element in array
     */
    private static int countOccurrences(int[] array, int target) {
        int count = 0;
        for (int value : array) {
            if (value == target) {
                count++;
            }
        }
        return count;
    }
    
    /**
     * Check if array contains element
     */
    private static boolean contains(int[] array, int target) {
        for (int value : array) {
            if (value == target) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Remove duplicates from array
     */
    private static int[] removeDuplicates(int[] array) {
        java.util.Set<Integer> set = new java.util.LinkedHashSet<>();
        for (int value : array) {
            set.add(value);
        }
        
        int[] result = new int[set.size()];
        int index = 0;
        for (int value : set) {
            result[index++] = value;
        }
        return result;
    }
}
