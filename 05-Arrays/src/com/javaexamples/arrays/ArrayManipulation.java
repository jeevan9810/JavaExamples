package com.javaexamples.arrays;

/**
 * ArrayManipulation - Demonstrates array manipulation operations in Java
 * 
 * This program shows:
 * - Array insertion and deletion
 * - Array resizing and expansion
 * - Array reversal and rotation
 * - Array merging and splitting
 * - Array filtering and mapping
 * - Array to collection conversions
 * - Common array utilities
 * - Memory management
 * 
 * @author Java Examples
 * @version 1.0
 * @since 1.0
 */
public class ArrayManipulation {
    
    /**
     * Main method to demonstrate array manipulation
     * 
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        System.out.println("=== Array Manipulation Demonstration ===\n");
        
        // Demonstrate insertion and deletion
        demonstrateInsertionDeletion();
        
        // Show resizing operations
        demonstrateResizing();
        
        // Demonstrate reversal and rotation
        demonstrateReversalRotation();
        
        // Show merging and splitting
        demonstrateMergingSplitting();
        
        // Demonstrate filtering and mapping
        demonstrateFilteringMapping();
        
        // Show collection conversions
        demonstrateCollectionConversions();
        
        // Common utilities
        demonstrateUtilities();
    }
    
    /**
     * Demonstrates array insertion and deletion
     */
    private static void demonstrateInsertionDeletion() {
        System.out.println("1. Array Insertion and Deletion:");
        
        int[] array = {1, 2, 3, 4, 5};
        System.out.println("Original array: " + java.util.Arrays.toString(array));
        
        // Insert at beginning
        int[] insertBeginning = insertAtBeginning(array, 0);
        System.out.println("Insert at beginning: " + java.util.Arrays.toString(insertBeginning));
        
        // Insert at end
        int[] insertEnd = insertAtEnd(array, 6);
        System.out.println("Insert at end: " + java.util.Arrays.toString(insertEnd));
        
        // Insert at middle
        int[] insertMiddle = insertAtIndex(array, 2, 99);
        System.out.println("Insert at index 2: " + java.util.Arrays.toString(insertMiddle));
        
        // Delete from beginning
        int[] deleteBeginning = deleteFromBeginning(array);
        System.out.println("Delete from beginning: " + java.util.Arrays.toString(deleteBeginning));
        
        // Delete from end
        int[] deleteEnd = deleteFromEnd(array);
        System.out.println("Delete from end: " + java.util.Arrays.toString(deleteEnd));
        
        // Delete from middle
        int[] deleteMiddle = deleteAtIndex(array, 2);
        System.out.println("Delete from index 2: " + java.util.Arrays.toString(deleteMiddle));
        
        System.out.println();
    }
    
    /**
     * Demonstrates array resizing operations
     */
    private static void demonstrateResizing() {
        System.out.println("2. Array Resizing:");
        
        int[] array = {1, 2, 3};
        System.out.println("Original array: " + java.util.Arrays.toString(array));
        
        // Resize to larger
        int[] expanded = resize(array, 6);
        System.out.println("Expanded to size 6: " + java.util.Arrays.toString(expanded));
        
        // Resize to smaller
        int[] shrunk = resize(array, 2);
        System.out.println("Shrunk to size 2: " + java.util.Arrays.toString(shrunk));
        
        // Dynamic array growth
        int[] dynamic = {1, 2, 3};
        System.out.println("\nDynamic growth:");
        System.out.println("Start: " + java.util.Arrays.toString(dynamic));
        
        for (int i = 4; i <= 8; i++) {
            dynamic = append(dynamic, i);
            System.out.println("Append " + i + ": " + java.util.Arrays.toString(dynamic));
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates array reversal and rotation
     */
    private static void demonstrateReversalRotation() {
        System.out.println("3. Array Reversal and Rotation:");
        
        int[] array = {1, 2, 3, 4, 5};
        System.out.println("Original array: " + java.util.Arrays.toString(array));
        
        // Reverse array
        int[] reversed = reverse(array);
        System.out.println("Reversed: " + java.util.Arrays.toString(reversed));
        
        // Rotate left
        int[] rotatedLeft = rotateLeft(array, 2);
        System.out.println("Rotated left by 2: " + java.util.Arrays.toString(rotatedLeft));
        
        // Rotate right
        int[] rotatedRight = rotateRight(array, 2);
        System.out.println("Rotated right by 2: " + java.util.Arrays.toString(rotatedRight));
        
        // Multiple rotations
        System.out.println("\nMultiple rotations:");
        int[] temp = array.clone();
        for (int i = 1; i <= 4; i++) {
            temp = rotateLeft(temp, 1);
            System.out.println("Rotation " + i + ": " + java.util.Arrays.toString(temp));
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates array merging and splitting
     */
    private static void demonstrateMergingSplitting() {
        System.out.println("4. Array Merging and Splitting:");
        
        int[] array1 = {1, 2, 3};
        int[] array2 = {4, 5, 6};
        System.out.println("Array 1: " + java.util.Arrays.toString(array1));
        System.out.println("Array 2: " + java.util.Arrays.toString(array2));
        
        // Merge arrays
        int[] merged = merge(array1, array2);
        System.out.println("Merged: " + java.util.Arrays.toString(merged));
        
        // Merge multiple arrays
        int[] array3 = {7, 8, 9};
        int[] multiMerged = mergeMultiple(array1, array2, array3);
        System.out.println("Multiple merge: " + java.util.Arrays.toString(multiMerged));
        
        // Split array
        int[] largeArray = {1, 2, 3, 4, 5, 6, 7, 8};
        System.out.println("\nLarge array: " + java.util.Arrays.toString(largeArray));
        
        int[][] split = split(largeArray, 3);
        System.out.println("Split into 3 parts:");
        for (int i = 0; i < split.length; i++) {
            System.out.println("  Part " + (i + 1) + ": " + java.util.Arrays.toString(split[i]));
        }
        
        // Split at index
        int[] splitAtIndex = splitAtIndex(largeArray, 4);
        System.out.println("\nSplit at index 4:");
        System.out.println("First part: " + java.util.Arrays.toString(splitAtIndex[0]));
        System.out.println("Second part: " + java.util.Arrays.toString(splitAtIndex[1]));
        
        System.out.println();
    }
    
    /**
     * Demonstrates array filtering and mapping
     */
    private static void demonstrateFilteringMapping() {
        System.out.println("5. Array Filtering and Mapping:");
        
        int[] array = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        System.out.println("Original array: " + java.util.Arrays.toString(array));
        
        // Filter even numbers
        int[] evens = filter(array, n -> n % 2 == 0);
        System.out.println("Even numbers: " + java.util.Arrays.toString(evens));
        
        // Filter odd numbers
        int[] odds = filter(array, n -> n % 2 != 0);
        System.out.println("Odd numbers: " + java.util.Arrays.toString(odds));
        
        // Filter greater than 5
        int[] greaterThan5 = filter(array, n -> n > 5);
        System.out.println("Greater than 5: " + java.util.Arrays.toString(greaterThan5));
        
        // Map to squares
        int[] squares = map(array, n -> n * n);
        System.out.println("Squares: " + java.util.Arrays.toString(squares));
        
        // Map to doubles
        int[] doubled = map(array, n -> n * 2);
        System.out.println("Doubled: " + java.util.Arrays.toString(doubled));
        
        // Filter and map chain
        int[] evenSquares = map(filter(array, n -> n % 2 == 0), n -> n * n);
        System.out.println("Even numbers squared: " + java.util.Arrays.toString(evenSquares));
        
        System.out.println();
    }
    
    /**
     * Demonstrates collection conversions
     */
    private static void demonstrateCollectionConversions() {
        System.out.println("6. Collection Conversions:");
        
        // Array to List
        String[] stringArray = {"A", "B", "C", "D"};
        System.out.println("String array: " + java.util.Arrays.toString(stringArray));
        
        java.util.List<String> list = arrayToList(stringArray);
        System.out.println("Converted to List: " + list);
        
        // Array to Set
        Integer[] intArray = {1, 2, 2, 3, 3, 4};
        System.out.println("\nInteger array: " + java.util.Arrays.toString(intArray));
        
        java.util.Set<Integer> set = arrayToSet(intArray);
        System.out.println("Converted to Set: " + set);
        
        // List to array
        java.util.List<Integer> numberList = java.util.Arrays.asList(10, 20, 30, 40, 50);
        System.out.println("\nList: " + numberList);
        
        Integer[] listToArray = listToArray(numberList);
        System.out.println("List to array: " + java.util.Arrays.toString(listToArray));
        
        // Set to array
        java.util.Set<String> stringSet = new java.util.HashSet<>(java.util.Arrays.asList("X", "Y", "Z"));
        System.out.println("\nSet: " + stringSet);
        
        String[] setToArray = setToArray(stringSet);
        System.out.println("Set to array: " + java.util.Arrays.toString(setToArray));
        
        System.out.println();
    }
    
    /**
     * Demonstrates common utilities
     */
    private static void demonstrateUtilities() {
        System.out.println("7. Common Utilities:");
        
        int[] array = {3, 1, 4, 1, 5, 9, 2, 6};
        System.out.println("Original array: " + java.util.Arrays.toString(array));
        
        // Remove duplicates
        int[] unique = removeDuplicates(array);
        System.out.println("Remove duplicates: " + java.util.Arrays.toString(unique));
        
        // Find frequency
        int frequency = frequency(array, 1);
        System.out.println("Frequency of 1: " + frequency);
        
        // Check if contains
        boolean contains = contains(array, 5);
        System.out.println("Contains 5: " + contains);
        
        // Find all indices of element
        int[] indices = findAllIndices(array, 1);
        System.out.println("All indices of 1: " + java.util.Arrays.toString(indices));
        
        // Get subarray
        int[] subarray = subarray(array, 2, 5);
        System.out.println("Subarray [2:5]: " + java.util.Arrays.toString(subarray));
        
        // Shuffle array
        int[] shuffled = shuffle(array.clone());
        System.out.println("Shuffled: " + java.util.Arrays.toString(shuffled));
        
        // Fill with value
        int[] filled = new int[5];
        fill(filled, 7);
        System.out.println("Filled with 7s: " + java.util.Arrays.toString(filled));
        
        // Swap elements
        int[] swapped = array.clone();
        swap(swapped, 0, 4);
        System.out.println("Swap indices 0 and 4: " + java.util.Arrays.toString(swapped));
        
        System.out.println();
    }
    
    // Manipulation methods
    
    /**
     * Insert element at beginning of array
     */
    private static int[] insertAtBeginning(int[] array, int element) {
        int[] result = new int[array.length + 1];
        result[0] = element;
        System.arraycopy(array, 0, result, 1, array.length);
        return result;
    }
    
    /**
     * Insert element at end of array
     */
    private static int[] insertAtEnd(int[] array, int element) {
        int[] result = new int[array.length + 1];
        System.arraycopy(array, 0, result, 0, array.length);
        result[array.length] = element;
        return result;
    }
    
    /**
     * Insert element at specific index
     */
    private static int[] insertAtIndex(int[] array, int index, int element) {
        if (index < 0 || index > array.length) {
            throw new IllegalArgumentException("Invalid index");
        }
        
        int[] result = new int[array.length + 1];
        System.arraycopy(array, 0, result, 0, index);
        result[index] = element;
        System.arraycopy(array, index, result, index + 1, array.length - index);
        return result;
    }
    
    /**
     * Delete element from beginning
     */
    private static int[] deleteFromBeginning(int[] array) {
        if (array.length == 0) {
            return new int[0];
        }
        
        int[] result = new int[array.length - 1];
        System.arraycopy(array, 1, result, 0, result.length);
        return result;
    }
    
    /**
     * Delete element from end
     */
    private static int[] deleteFromEnd(int[] array) {
        if (array.length == 0) {
            return new int[0];
        }
        
        int[] result = new int[array.length - 1];
        System.arraycopy(array, 0, result, 0, result.length);
        return result;
    }
    
    /**
     * Delete element at specific index
     */
    private static int[] deleteAtIndex(int[] array, int index) {
        if (index < 0 || index >= array.length) {
            throw new IllegalArgumentException("Invalid index");
        }
        
        int[] result = new int[array.length - 1];
        System.arraycopy(array, 0, result, 0, index);
        System.arraycopy(array, index + 1, result, index, array.length - index - 1);
        return result;
    }
    
    /**
     * Resize array to new size
     */
    private static int[] resize(int[] array, int newSize) {
        int[] result = new int[newSize];
        int copyLength = Math.min(array.length, newSize);
        System.arraycopy(array, 0, result, 0, copyLength);
        return result;
    }
    
    /**
     * Append element to array
     */
    private static int[] append(int[] array, int element) {
        int[] result = new int[array.length + 1];
        System.arraycopy(array, 0, result, 0, array.length);
        result[array.length] = element;
        return result;
    }
    
    /**
     * Reverse array
     */
    private static int[] reverse(int[] array) {
        int[] result = new int[array.length];
        for (int i = 0; i < array.length; i++) {
            result[i] = array[array.length - 1 - i];
        }
        return result;
    }
    
    /**
     * Rotate array left by n positions
     */
    private static int[] rotateLeft(int[] array, int positions) {
        int n = array.length;
        positions = positions % n;
        
        int[] result = new int[n];
        for (int i = 0; i < n; i++) {
            result[i] = array[(i + positions) % n];
        }
        return result;
    }
    
    /**
     * Rotate array right by n positions
     */
    private static int[] rotateRight(int[] array, int positions) {
        int n = array.length;
        positions = positions % n;
        
        int[] result = new int[n];
        for (int i = 0; i < n; i++) {
            result[i] = array[(i - positions + n) % n];
        }
        return result;
    }
    
    /**
     * Merge two arrays
     */
    private static int[] merge(int[] array1, int[] array2) {
        int[] result = new int[array1.length + array2.length];
        System.arraycopy(array1, 0, result, 0, array1.length);
        System.arraycopy(array2, 0, result, array1.length, array2.length);
        return result;
    }
    
    /**
     * Merge multiple arrays
     */
    private static int[] mergeMultiple(int[]... arrays) {
        int totalLength = 0;
        for (int[] array : arrays) {
            totalLength += array.length;
        }
        
        int[] result = new int[totalLength];
        int offset = 0;
        
        for (int[] array : arrays) {
            System.arraycopy(array, 0, result, offset, array.length);
            offset += array.length;
        }
        
        return result;
    }
    
    /**
     * Split array into n parts
     */
    private static int[][] split(int[] array, int parts) {
        int partSize = (int) Math.ceil((double) array.length / parts);
        int[][] result = new int[parts][];
        
        for (int i = 0; i < parts; i++) {
            int start = i * partSize;
            int end = Math.min(start + partSize, array.length);
            int length = end - start;
            
            result[i] = new int[length];
            System.arraycopy(array, start, result[i], 0, length);
        }
        
        return result;
    }
    
    /**
     * Split array at index
     */
    private static int[][] splitAtIndex(int[] array, int index) {
        if (index < 0 || index > array.length) {
            throw new IllegalArgumentException("Invalid index");
        }
        
        int[] first = new int[index];
        int[] second = new int[array.length - index];
        
        System.arraycopy(array, 0, first, 0, index);
        System.arraycopy(array, index, second, 0, array.length - index);
        
        return new int[][]{first, second};
    }
    
    // Functional interfaces for filtering and mapping
    @FunctionalInterface
    interface Predicate {
        boolean test(int value);
    }
    
    @FunctionalInterface
    interface Function {
        int apply(int value);
    }
    
    /**
     * Filter array based on predicate
     */
    private static int[] filter(int[] array, Predicate predicate) {
        java.util.List<Integer> result = new java.util.ArrayList<>();
        
        for (int value : array) {
            if (predicate.test(value)) {
                result.add(value);
            }
        }
        
        return result.stream().mapToInt(Integer::intValue).toArray();
    }
    
    /**
     * Map array based on function
     */
    private static int[] map(int[] array, Function function) {
        int[] result = new int[array.length];
        
        for (int i = 0; i < array.length; i++) {
            result[i] = function.apply(array[i]);
        }
        
        return result;
    }
    
    // Conversion methods
    
    /**
     * Convert array to List
     */
    private static <T> java.util.List<T> arrayToList(T[] array) {
        return java.util.Arrays.asList(array);
    }
    
    /**
     * Convert array to Set
     */
    private static <T> java.util.Set<T> arrayToSet(T[] array) {
        return new java.util.LinkedHashSet<>(java.util.Arrays.asList(array));
    }
    
    /**
     * Convert List to array
     */
    private static <T> T[] listToArray(java.util.List<T> list) {
        @SuppressWarnings("unchecked")
        T[] array = (T[]) list.toArray();
        return array;
    }
    
    /**
     * Convert Set to array
     */
    private static <T> T[] setToArray(java.util.Set<T> set) {
        @SuppressWarnings("unchecked")
        T[] array = (T[]) set.toArray();
        return array;
    }
    
    // Utility methods
    
    /**
     * Remove duplicates from array
     */
    private static int[] removeDuplicates(int[] array) {
        java.util.Set<Integer> set = new java.util.LinkedHashSet<>();
        for (int value : array) {
            set.add(value);
        }
        
        return set.stream().mapToInt(Integer::intValue).toArray();
    }
    
    /**
     * Count frequency of element
     */
    private static int frequency(int[] array, int target) {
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
     * Find all indices of element
     */
    private static int[] findAllIndices(int[] array, int target) {
        java.util.List<Integer> indices = new java.util.ArrayList<>();
        
        for (int i = 0; i < array.length; i++) {
            if (array[i] == target) {
                indices.add(i);
            }
        }
        
        return indices.stream().mapToInt(Integer::intValue).toArray();
    }
    
    /**
     * Get subarray
     */
    private static int[] subarray(int[] array, int start, int end) {
        if (start < 0 || end > array.length || start >= end) {
            throw new IllegalArgumentException("Invalid range");
        }
        
        int length = end - start;
        int[] result = new int[length];
        System.arraycopy(array, start, result, 0, length);
        return result;
    }
    
    /**
     * Shuffle array
     */
    private static int[] shuffle(int[] array) {
        java.util.Random random = new java.util.Random();
        
        for (int i = array.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            swap(array, i, j);
        }
        
        return array;
    }
    
    /**
     * Fill array with value
     */
    private static void fill(int[] array, int value) {
        java.util.Arrays.fill(array, value);
    }
    
    /**
     * Swap elements at indices
     */
    private static void swap(int[] array, int i, int j) {
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }
}
