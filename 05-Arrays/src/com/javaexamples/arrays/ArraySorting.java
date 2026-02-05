package com.javaexamples.arrays;

/**
 * ArraySorting - Demonstrates various sorting algorithms for arrays in Java
 * 
 * This program shows:
 * - Bubble sort algorithm
 * - Selection sort algorithm
 * - Insertion sort algorithm
 * - Merge sort algorithm
 * - Quick sort algorithm
 * - Arrays.sort() method
 * - Custom sorting with Comparator
 * - Performance comparison
 * - Sorting different data types
 * 
 * @author Java Examples
 * @version 1.0
 * @since 1.0
 */
public class ArraySorting {
    
    /**
     * Main method to demonstrate array sorting
     * 
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        System.out.println("=== Array Sorting Demonstration ===\n");
        
        // Demonstrate basic sorting algorithms
        demonstrateBasicSorting();
        
        // Show advanced sorting algorithms
        demonstrateAdvancedSorting();
        
        // Demonstrate built-in sorting
        demonstrateBuiltInSorting();
        
        // Show custom sorting
        demonstrateCustomSorting();
        
        // Performance comparison
        demonstratePerformanceComparison();
        
        // Sorting different data types
        demonstrateDifferentDataTypes();
        
        // Real-world sorting scenarios
        demonstrateRealWorldScenarios();
    }
    
    /**
     * Demonstrates basic sorting algorithms
     */
    private static void demonstrateBasicSorting() {
        System.out.println("1. Basic Sorting Algorithms:");
        
        int[] array = {64, 34, 25, 12, 22, 11, 90};
        System.out.println("Original array: " + java.util.Arrays.toString(array));
        
        // Bubble sort
        int[] bubbleArray = array.clone();
        bubbleSort(bubbleArray);
        System.out.println("Bubble sort:    " + java.util.Arrays.toString(bubbleArray));
        
        // Selection sort
        int[] selectionArray = array.clone();
        selectionSort(selectionArray);
        System.out.println("Selection sort:  " + java.util.Arrays.toString(selectionArray));
        
        // Insertion sort
        int[] insertionArray = array.clone();
        insertionSort(insertionArray);
        System.out.println("Insertion sort:  " + java.util.Arrays.toString(insertionArray));
        
        System.out.println();
    }
    
    /**
     * Demonstrates advanced sorting algorithms
     */
    private static void demonstrateAdvancedSorting() {
        System.out.println("2. Advanced Sorting Algorithms:");
        
        int[] array = {38, 27, 43, 3, 9, 82, 10};
        System.out.println("Original array: " + java.util.Arrays.toString(array));
        
        // Merge sort
        int[] mergeArray = array.clone();
        mergeSort(mergeArray, 0, mergeArray.length - 1);
        System.out.println("Merge sort:     " + java.util.Arrays.toString(mergeArray));
        
        // Quick sort
        int[] quickArray = array.clone();
        quickSort(quickArray, 0, quickArray.length - 1);
        System.out.println("Quick sort:     " + java.util.Arrays.toString(quickArray));
        
        System.out.println();
    }
    
    /**
     * Demonstrates built-in sorting methods
     */
    private static void demonstrateBuiltInSorting() {
        System.out.println("3. Built-in Sorting Methods:");
        
        // Integer array
        int[] intArray = {5, 2, 8, 1, 9, 3};
        System.out.println("Original int array: " + java.util.Arrays.toString(intArray));
        java.util.Arrays.sort(intArray);
        System.out.println("Sorted int array:   " + java.util.Arrays.toString(intArray));
        
        // Double array
        double[] doubleArray = {3.14, 2.71, 1.41, 1.73, 2.23};
        System.out.println("\nOriginal double array: " + java.util.Arrays.toString(doubleArray));
        java.util.Arrays.sort(doubleArray);
        System.out.println("Sorted double array:   " + java.util.Arrays.toString(doubleArray));
        
        // String array
        String[] stringArray = {"banana", "apple", "orange", "grape", "cherry"};
        System.out.println("\nOriginal String array: " + java.util.Arrays.toString(stringArray));
        java.util.Arrays.sort(stringArray);
        System.out.println("Sorted String array:   " + java.util.Arrays.toString(stringArray));
        
        // Partial sorting
        int[] partialArray = {9, 1, 8, 2, 7, 3, 6, 4, 5};
        System.out.println("\nOriginal array: " + java.util.Arrays.toString(partialArray));
        java.util.Arrays.sort(partialArray, 2, 7); // Sort from index 2 to 6
        System.out.println("Partial sort (2-6): " + java.util.Arrays.toString(partialArray));
        
        // Parallel sort
        int[] parallelArray = {9, 1, 8, 2, 7, 3, 6, 4, 5};
        System.out.println("\nParallel sort:");
        System.out.println("Original: " + java.util.Arrays.toString(parallelArray));
        java.util.Arrays.parallelSort(parallelArray);
        System.out.println("Sorted:   " + java.util.Arrays.toString(parallelArray));
        
        System.out.println();
    }
    
    /**
     * Demonstrates custom sorting with Comparator
     */
    private static void demonstrateCustomSorting() {
        System.out.println("4. Custom Sorting with Comparator:");
        
        // Sort objects
        Person[] people = {
            new Person("Alice", 25),
            new Person("Bob", 30),
            new Person("Charlie", 22),
            new Person("Diana", 28)
        };
        
        System.out.println("Original people array:");
        printPeople(people);
        
        // Sort by name
        java.util.Arrays.sort(people, java.util.Comparator.comparing(Person::getName));
        System.out.println("\nSorted by name:");
        printPeople(people);
        
        // Sort by age
        java.util.Arrays.sort(people, java.util.Comparator.comparingInt(Person::getAge));
        System.out.println("\nSorted by age:");
        printPeople(people);
        
        // Sort by age in reverse order
        java.util.Arrays.sort(people, java.util.Comparator.comparingInt(Person::getAge).reversed());
        System.out.println("\nSorted by age (descending):");
        printPeople(people);
        
        // Custom comparator
        java.util.Arrays.sort(people, new java.util.Comparator<Person>() {
            @Override
            public int compare(Person p1, Person p2) {
                // Sort by name length, then by name
                int nameLengthCompare = Integer.compare(p1.getName().length(), p2.getName().length());
                if (nameLengthCompare != 0) {
                    return nameLengthCompare;
                }
                return p1.getName().compareTo(p2.getName());
            }
        });
        
        System.out.println("\nSorted by name length, then name:");
        printPeople(people);
        
        System.out.println();
    }
    
    /**
     * Demonstrates performance comparison
     */
    private static void demonstratePerformanceComparison() {
        System.out.println("5. Performance Comparison:");
        
        int size = 10000;
        int[] array = generateRandomArray(size);
        
        // Test bubble sort (small array due to O(n²))
        int[] smallArray = generateRandomArray(1000);
        
        long startTime = System.nanoTime();
        bubbleSort(smallArray.clone());
        long bubbleTime = System.nanoTime() - startTime;
        
        // Test selection sort
        startTime = System.nanoTime();
        selectionSort(smallArray.clone());
        long selectionTime = System.nanoTime() - startTime;
        
        // Test insertion sort
        startTime = System.nanoTime();
        insertionSort(smallArray.clone());
        long insertionTime = System.nanoTime() - startTime;
        
        // Test merge sort
        startTime = System.nanoTime();
        int[] mergeArray = array.clone();
        mergeSort(mergeArray, 0, mergeArray.length - 1);
        long mergeTime = System.nanoTime() - startTime;
        
        // Test quick sort
        startTime = System.nanoTime();
        int[] quickArray = array.clone();
        quickSort(quickArray, 0, quickArray.length - 1);
        long quickTime = System.nanoTime() - startTime;
        
        // Test Arrays.sort()
        startTime = System.nanoTime();
        int[] builtInArray = array.clone();
        java.util.Arrays.sort(builtInArray);
        long builtInTime = System.nanoTime() - startTime;
        
        System.out.println("Performance comparison (1000 elements for O(n²), 10000 for others):");
        System.out.printf("Bubble sort:    %8d ns%n", bubbleTime);
        System.out.printf("Selection sort:  %8d ns%n", selectionTime);
        System.out.printf("Insertion sort:  %8d ns%n", insertionTime);
        System.out.printf("Merge sort:      %8d ns%n", mergeTime);
        System.out.printf("Quick sort:      %8d ns%n", quickTime);
        System.out.printf("Arrays.sort():   %8d ns%n", builtInTime);
        
        System.out.println("\nRelative performance (Arrays.sort() = 1.0x):");
        System.out.printf("Bubble sort:    %.1fx%n", (double) bubbleTime / builtInTime);
        System.out.printf("Selection sort:  %.1fx%n", (double) selectionTime / builtInTime);
        System.out.printf("Insertion sort:  %.1fx%n", (double) insertionTime / builtInTime);
        System.out.printf("Merge sort:      %.1fx%n", (double) mergeTime / builtInTime);
        System.out.printf("Quick sort:      %.1fx%n", (double) quickTime / builtInTime);
        
        System.out.println();
    }
    
    /**
     * Demonstrates sorting different data types
     */
    private static void demonstrateDifferentDataTypes() {
        System.out.println("6. Sorting Different Data Types:");
        
        // Integer sorting
        Integer[] integers = {5, 2, 8, null, 1, 9, 3, null};
        System.out.println("Integers with nulls: " + java.util.Arrays.toString(integers));
        
        // Custom comparator to handle nulls
        java.util.Arrays.sort(integers, new java.util.Comparator<Integer>() {
            @Override
            public int compare(Integer a, Integer b) {
                if (a == null && b == null) return 0;
                if (a == null) return -1; // nulls first
                if (b == null) return 1;
                return Integer.compare(a, b);
            }
        });
        
        System.out.println("Sorted (nulls first): " + java.util.Arrays.toString(integers));
        
        // String sorting with case-insensitive comparison
        String[] strings = {"Apple", "banana", "Cherry", "apple", "BANANA"};
        System.out.println("\nOriginal strings: " + java.util.Arrays.toString(strings));
        java.util.Arrays.sort(strings, String.CASE_INSENSITIVE_ORDER);
        System.out.println("Case-insensitive: " + java.util.Arrays.toString(strings));
        
        // Reverse alphabetical order
        java.util.Arrays.sort(strings, java.util.Collections.reverseOrder());
        System.out.println("Reverse order:    " + java.util.Arrays.toString(strings));
        
        // Custom object sorting
        Product[] products = {
            new Product("Laptop", 999.99),
            new Product("Phone", 699.99),
            new Product("Tablet", 399.99),
            new Product("Watch", 299.99)
        };
        
        System.out.println("\nProducts by price:");
        java.util.Arrays.sort(products, java.util.Comparator.comparingDouble(Product::getPrice));
        printProducts(products);
        
        System.out.println("\nProducts by name:");
        java.util.Arrays.sort(products, java.util.Comparator.comparing(Product::getName));
        printProducts(products);
        
        System.out.println();
    }
    
    /**
     * Demonstrates real-world sorting scenarios
     */
    private static void demonstrateRealWorldScenarios() {
        System.out.println("7. Real-World Sorting Scenarios:");
        
        // Student records sorting
        Student[] students = {
            new Student("Alice", 85, 3.2),
            new Student("Bob", 92, 3.8),
            new Student("Charlie", 78, 3.1),
            new Student("Diana", 88, 3.5)
        };
        
        System.out.println("Original students:");
        printStudents(students);
        
        // Sort by grade
        java.util.Arrays.sort(students, java.util.Comparator.comparingInt(Student::getGrade).reversed());
        System.out.println("\nSorted by grade (descending):");
        printStudents(students);
        
        // Sort by GPA
        java.util.Arrays.sort(students, java.util.Comparator.comparingDouble(Student::getGpa).reversed());
        System.out.println("\nSorted by GPA (descending):");
        printStudents(students);
        
        // Multi-criteria sort: first by GPA, then by grade
        java.util.Arrays.sort(students, new java.util.Comparator<Student>() {
            @Override
            public int compare(Student s1, Student s2) {
                int gpaCompare = Double.compare(s2.getGpa(), s1.getGpa());
                if (gpaCompare != 0) {
                    return gpaCompare;
                }
                return Integer.compare(s2.getGrade(), s1.getGrade());
            }
        });
        
        System.out.println("\nSorted by GPA, then grade:");
        printStudents(students);
        
        // Employee sorting by multiple criteria
        Employee[] employees = {
            new Employee("John", "Engineering", 75000, 5),
            new Employee("Sarah", "Marketing", 65000, 3),
            new Employee("Mike", "Engineering", 80000, 7),
            new Employee("Emily", "Sales", 55000, 2)
        };
        
        System.out.println("\nOriginal employees:");
        printEmployees(employees);
        
        // Sort by department, then by salary (descending)
        java.util.Arrays.sort(employees, new java.util.Comparator<Employee>() {
            @Override
            public int compare(Employee e1, Employee e2) {
                int deptCompare = e1.getDepartment().compareTo(e2.getDepartment());
                if (deptCompare != 0) {
                    return deptCompare;
                }
                return Integer.compare(e2.getSalary(), e1.getSalary()); // Higher salary first
            }
        });
        
        System.out.println("\nSorted by department, then salary:");
        printEmployees(employees);
        
        System.out.println();
    }
    
    // Sorting algorithm implementations
    
    /**
     * Bubble sort algorithm
     */
    private static void bubbleSort(int[] array) {
        int n = array.length;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (array[j] > array[j + 1]) {
                    // Swap elements
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    swapped = true;
                }
            }
            // If no swapping occurred, array is sorted
            if (!swapped) break;
        }
    }
    
    /**
     * Selection sort algorithm
     */
    private static void selectionSort(int[] array) {
        int n = array.length;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (array[j] < array[minIndex]) {
                    minIndex = j;
                }
            }
            // Swap minimum element with first unsorted element
            int temp = array[minIndex];
            array[minIndex] = array[i];
            array[i] = temp;
        }
    }
    
    /**
     * Insertion sort algorithm
     */
    private static void insertionSort(int[] array) {
        int n = array.length;
        for (int i = 1; i < n; i++) {
            int key = array[i];
            int j = i - 1;
            
            // Move elements greater than key one position ahead
            while (j >= 0 && array[j] > key) {
                array[j + 1] = array[j];
                j--;
            }
            array[j + 1] = key;
        }
    }
    
    /**
     * Merge sort algorithm
     */
    private static void mergeSort(int[] array, int left, int right) {
        if (left < right) {
            int middle = left + (right - left) / 2;
            
            // Sort first and second halves
            mergeSort(array, left, middle);
            mergeSort(array, middle + 1, right);
            
            // Merge the sorted halves
            merge(array, left, middle, right);
        }
    }
    
    /**
     * Merge two sorted subarrays
     */
    private static void merge(int[] array, int left, int middle, int right) {
        int n1 = middle - left + 1;
        int n2 = right - middle;
        
        // Create temporary arrays
        int[] leftArray = new int[n1];
        int[] rightArray = new int[n2];
        
        // Copy data to temporary arrays
        for (int i = 0; i < n1; i++) {
            leftArray[i] = array[left + i];
        }
        for (int j = 0; j < n2; j++) {
            rightArray[j] = array[middle + 1 + j];
        }
        
        // Merge the temporary arrays
        int i = 0, j = 0, k = left;
        
        while (i < n1 && j < n2) {
            if (leftArray[i] <= rightArray[j]) {
                array[k] = leftArray[i];
                i++;
            } else {
                array[k] = rightArray[j];
                j++;
            }
            k++;
        }
        
        // Copy remaining elements
        while (i < n1) {
            array[k] = leftArray[i];
            i++;
            k++;
        }
        
        while (j < n2) {
            array[k] = rightArray[j];
            j++;
            k++;
        }
    }
    
    /**
     * Quick sort algorithm
     */
    private static void quickSort(int[] array, int low, int high) {
        if (low < high) {
            int pi = partition(array, low, high);
            
            quickSort(array, low, pi - 1);
            quickSort(array, pi + 1, high);
        }
    }
    
    /**
     * Partition for quick sort
     */
    private static int partition(int[] array, int low, int high) {
        int pivot = array[high];
        int i = low - 1;
        
        for (int j = low; j < high; j++) {
            if (array[j] < pivot) {
                i++;
                // Swap array[i] and array[j]
                int temp = array[i];
                array[i] = array[j];
                array[j] = temp;
            }
        }
        
        // Swap array[i+1] and array[high]
        int temp = array[i + 1];
        array[i + 1] = array[high];
        array[high] = temp;
        
        return i + 1;
    }
    
    // Helper methods
    
    /**
     * Generate random array
     */
    private static int[] generateRandomArray(int size) {
        int[] array = new int[size];
        java.util.Random random = new java.util.Random();
        
        for (int i = 0; i < size; i++) {
            array[i] = random.nextInt(size * 10);
        }
        
        return array;
    }
    
    /**
     * Print people array
     */
    private static void printPeople(Person[] people) {
        for (Person person : people) {
            System.out.println("  " + person);
        }
    }
    
    /**
     * Print products array
     */
    private static void printProducts(Product[] products) {
        for (Product product : products) {
            System.out.println("  " + product);
        }
    }
    
    /**
     * Print students array
     */
    private static void printStudents(Student[] students) {
        for (Student student : students) {
            System.out.println("  " + student);
        }
    }
    
    /**
     * Print employees array
     */
    private static void printEmployees(Employee[] employees) {
        for (Employee employee : employees) {
            System.out.println("  " + employee);
        }
    }
    
    // Inner classes for demonstration
    
    /**
     * Person class for sorting demonstration
     */
    static class Person {
        private String name;
        private int age;
        
        public Person(String name, int age) {
            this.name = name;
            this.age = age;
        }
        
        public String getName() { return name; }
        public int getAge() { return age; }
        
        @Override
        public String toString() {
            return name + " (" + age + ")";
        }
    }
    
    /**
     * Product class for sorting demonstration
     */
    static class Product {
        private String name;
        private double price;
        
        public Product(String name, double price) {
            this.name = name;
            this.price = price;
        }
        
        public String getName() { return name; }
        public double getPrice() { return price; }
        
        @Override
        public String toString() {
            return name + " ($" + String.format("%.2f", price) + ")";
        }
    }
    
    /**
     * Student class for sorting demonstration
     */
    static class Student {
        private String name;
        private int grade;
        private double gpa;
        
        public Student(String name, int grade, double gpa) {
            this.name = name;
            this.grade = grade;
            this.gpa = gpa;
        }
        
        public String getName() { return name; }
        public int getGrade() { return grade; }
        public double getGpa() { return gpa; }
        
        @Override
        public String toString() {
            return name + " - Grade: " + grade + ", GPA: " + gpa;
        }
    }
    
    /**
     * Employee class for sorting demonstration
     */
    static class Employee {
        private String name;
        private String department;
        private int salary;
        private int experience;
        
        public Employee(String name, String department, int salary, int experience) {
            this.name = name;
            this.department = department;
            this.salary = salary;
            this.experience = experience;
        }
        
        public String getName() { return name; }
        public String getDepartment() { return department; }
        public int getSalary() { return salary; }
        public int getExperience() { return experience; }
        
        @Override
        public String toString() {
            return name + " - " + department + ", $" + salary + ", " + experience + " years";
        }
    }
}
