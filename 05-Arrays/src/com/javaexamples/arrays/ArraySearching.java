package com.javaexamples.arrays;

/**
 * ArraySearching - Demonstrates various searching algorithms for arrays in Java
 * 
 * This program shows:
 * - Linear search algorithm
 * - Binary search algorithm
 * - Jump search algorithm
 * - Interpolation search algorithm
 * - Arrays.binarySearch() method
 * - Searching in different data types
 * - Performance comparison
 * - Search in multi-dimensional arrays
 * - Real-world search scenarios
 * 
 * @author Java Examples
 * @version 1.0
 * @since 1.0
 */
public class ArraySearching {
    
    /**
     * Main method to demonstrate array searching
     * 
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        System.out.println("=== Array Searching Demonstration ===\n");
        
        // Demonstrate basic search algorithms
        demonstrateBasicSearching();
        
        // Show advanced search algorithms
        demonstrateAdvancedSearching();
        
        // Demonstrate built-in search methods
        demonstrateBuiltInSearching();
        
        // Search in different data types
        demonstrateDifferentDataTypes();
        
        // Performance comparison
        demonstratePerformanceComparison();
        
        // Search in multi-dimensional arrays
        demonstrateMultiDimensionalSearch();
        
        // Real-world search scenarios
        demonstrateRealWorldScenarios();
    }
    
    /**
     * Demonstrates basic search algorithms
     */
    private static void demonstrateBasicSearching() {
        System.out.println("1. Basic Search Algorithms:");
        
        int[] array = {2, 3, 4, 10, 40};
        int target = 10;
        
        System.out.println("Array: " + java.util.Arrays.toString(array));
        System.out.println("Searching for: " + target);
        
        // Linear search
        int linearIndex = linearSearch(array, target);
        System.out.println("Linear search: " + (linearIndex != -1 ? 
            "Found at index " + linearIndex : "Not found"));
        
        // Binary search (requires sorted array)
        int[] sortedArray = {2, 3, 4, 10, 40};
        int binaryIndex = binarySearch(sortedArray, target);
        System.out.println("Binary search: " + (binaryIndex != -1 ? 
            "Found at index " + binaryIndex : "Not found"));
        
        // Search for non-existent element
        int nonExistent = 5;
        System.out.println("\nSearching for: " + nonExistent);
        
        linearIndex = linearSearch(array, nonExistent);
        System.out.println("Linear search: " + (linearIndex != -1 ? 
            "Found at index " + linearIndex : "Not found"));
        
        binaryIndex = binarySearch(sortedArray, nonExistent);
        System.out.println("Binary search: " + (binaryIndex >= 0 ? 
            "Found at index " + binaryIndex : "Not found"));
        
        System.out.println();
    }
    
    /**
     * Demonstrates advanced search algorithms
     */
    private static void demonstrateAdvancedSearching() {
        System.out.println("2. Advanced Search Algorithms:");
        
        int[] array = {1, 3, 5, 7, 9, 11, 13, 15, 17, 19, 21, 23, 25};
        int target = 15;
        
        System.out.println("Array: " + java.util.Arrays.toString(array));
        System.out.println("Searching for: " + target);
        
        // Jump search
        int jumpIndex = jumpSearch(array, target);
        System.out.println("Jump search: " + (jumpIndex != -1 ? 
            "Found at index " + jumpIndex : "Not found"));
        
        // Interpolation search
        int interpolationIndex = interpolationSearch(array, target);
        System.out.println("Interpolation search: " + (interpolationIndex != -1 ? 
            "Found at index " + interpolationIndex : "Not found"));
        
        // Exponential search
        int exponentialIndex = exponentialSearch(array, target);
        System.out.println("Exponential search: " + (exponentialIndex != -1 ? 
            "Found at index " + exponentialIndex : "Not found"));
        
        System.out.println();
    }
    
    /**
     * Demonstrates built-in search methods
     */
    private static void demonstrateBuiltInSearching() {
        System.out.println("3. Built-in Search Methods:");
        
        // Integer array search
        int[] intArray = {2, 5, 8, 12, 16, 23, 38, 56, 72, 91};
        int target = 23;
        
        System.out.println("Array: " + java.util.Arrays.toString(intArray));
        System.out.println("Searching for: " + target);
        
        int index = java.util.Arrays.binarySearch(intArray, target);
        System.out.println("Arrays.binarySearch(): " + (index >= 0 ? 
            "Found at index " + index : "Not found"));
        
        // Search for non-existent element
        target = 25;
        index = java.util.Arrays.binarySearch(intArray, target);
        System.out.println("\nSearching for: " + target);
        System.out.println("Arrays.binarySearch(): " + index);
        if (index < 0) {
            int insertionPoint = -(index + 1);
            System.out.println("Would be inserted at index: " + insertionPoint);
        }
        
        // String array search
        String[] stringArray = {"apple", "banana", "cherry", "date", "fig", "grape"};
        String stringTarget = "cherry";
        
        System.out.println("\nString array: " + java.util.Arrays.toString(stringArray));
        System.out.println("Searching for: " + stringTarget);
        
        int stringIndex = java.util.Arrays.binarySearch(stringArray, stringTarget);
        System.out.println("Arrays.binarySearch(): " + (stringIndex >= 0 ? 
            "Found at index " + stringIndex : "Not found"));
        
        // Custom comparator search
        String[] caseArray = {"Apple", "Banana", "Cherry", "Date"};
        String caseTarget = "cherry";
        
        System.out.println("\nCase-sensitive array: " + java.util.Arrays.toString(caseArray));
        System.out.println("Searching for: " + caseTarget);
        
        int caseIndex = java.util.Arrays.binarySearch(caseArray, caseTarget, 
            String.CASE_INSENSITIVE_ORDER);
        System.out.println("Case-insensitive search: " + (caseIndex >= 0 ? 
            "Found at index " + caseIndex : "Not found"));
        
        System.out.println();
    }
    
    /**
     * Demonstrates searching in different data types
     */
    private static void demonstrateDifferentDataTypes() {
        System.out.println("4. Searching Different Data Types:");
        
        // Double array search
        double[] doubleArray = {1.1, 2.2, 3.3, 4.4, 5.5};
        double doubleTarget = 3.3;
        
        System.out.println("Double array: " + java.util.Arrays.toString(doubleArray));
        System.out.println("Searching for: " + doubleTarget);
        
        int doubleIndex = java.util.Arrays.binarySearch(doubleArray, doubleTarget);
        System.out.println("Found at index: " + doubleIndex);
        
        // Character array search
        char[] charArray = {'a', 'b', 'c', 'd', 'e'};
        char charTarget = 'c';
        
        System.out.println("\nCharacter array: " + java.util.Arrays.toString(charArray));
        System.out.println("Searching for: " + charTarget);
        
        int charIndex = java.util.Arrays.binarySearch(charArray, charTarget);
        System.out.println("Found at index: " + charIndex);
        
        // Object array search
        Person[] people = {
            new Person("Alice", 25),
            new Person("Bob", 30),
            new Person("Charlie", 22)
        };
        
        Person targetPerson = new Person("Bob", 30);
        System.out.println("\nPerson array:");
        printPeople(people);
        System.out.println("Searching for: " + targetPerson);
        
        int personIndex = linearSearchPeople(people, targetPerson);
        System.out.println("Found at index: " + personIndex);
        
        // Search with custom criteria
        System.out.println("\nSearching for person with age 25:");
        int ageIndex = findPersonByAge(people, 25);
        System.out.println("Found at index: " + ageIndex);
        if (ageIndex != -1) {
            System.out.println("Person: " + people[ageIndex]);
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates performance comparison
     */
    private static void demonstratePerformanceComparison() {
        System.out.println("5. Performance Comparison:");
        
        int size = 100000;
        int[] array = generateSortedArray(size);
        int target = array[size - 1]; // Worst case for linear search
        
        // Linear search
        long startTime = System.nanoTime();
        int linearResult = linearSearch(array, target);
        long linearTime = System.nanoTime() - startTime;
        
        // Binary search
        startTime = System.nanoTime();
        int binaryResult = binarySearch(array, target);
        long binaryTime = System.nanoTime() - startTime;
        
        // Jump search
        startTime = System.nanoTime();
        int jumpResult = jumpSearch(array, target);
        long jumpTime = System.nanoTime() - startTime;
        
        // Arrays.binarySearch
        startTime = System.nanoTime();
        int builtInResult = java.util.Arrays.binarySearch(array, target);
        long builtInTime = System.nanoTime() - startTime;
        
        System.out.println("Performance comparison (" + size + " elements):");
        System.out.printf("Linear search:     %8d ns%n", linearTime);
        System.out.printf("Binary search:     %8d ns%n", binaryTime);
        System.out.printf("Jump search:       %8d ns%n", jumpTime);
        System.out.printf("Arrays.binarySearch: %8d ns%n", builtInTime);
        
        System.out.println("\nRelative performance (Binary search = 1.0x):");
        System.out.printf("Linear search:     %.1fx%n", (double) linearTime / binaryTime);
        System.out.printf("Jump search:       %.1fx%n", (double) jumpTime / binaryTime);
        System.out.printf("Arrays.binarySearch: %.1fx%n", (double) builtInTime / binaryTime);
        
        // Best case vs worst case
        System.out.println("\nBest case vs Worst case (Binary search):");
        
        // Best case - first element
        startTime = System.nanoTime();
        binarySearch(array, array[0]);
        long bestCase = System.nanoTime() - startTime;
        
        // Worst case - last element
        startTime = System.nanoTime();
        binarySearch(array, array[size - 1]);
        long worstCase = System.nanoTime() - startTime;
        
        System.out.printf("Best case (first element):  %8d ns%n", bestCase);
        System.out.printf("Worst case (last element): %8d ns%n", worstCase);
        System.out.printf("Ratio: %.1fx%n", (double) worstCase / bestCase);
        
        System.out.println();
    }
    
    /**
     * Demonstrates searching in multi-dimensional arrays
     */
    private static void demonstrateMultiDimensionalSearch() {
        System.out.println("6. Multi-Dimensional Array Search:");
        
        // 2D array search
        int[][] matrix = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12},
            {13, 14, 15, 16}
        };
        
        int target2D = 11;
        System.out.println("2D Array:");
        print2DArray(matrix);
        System.out.println("Searching for: " + target2D);
        
        int[] position2D = search2DArray(matrix, target2D);
        if (position2D[0] != -1) {
            System.out.println("Found at: [" + position2D[0] + "][" + position2D[1] + "]");
        } else {
            System.out.println("Not found");
        }
        
        // 3D array search
        int[][][] cube = {
            {{1, 2}, {3, 4}},
            {{5, 6}, {7, 8}}
        };
        
        int target3D = 7;
        System.out.println("\n3D Array:");
        print3DArray(cube);
        System.out.println("Searching for: " + target3D);
        
        int[] position3D = search3DArray(cube, target3D);
        if (position3D[0] != -1) {
            System.out.println("Found at: [" + position3D[0] + "][" + 
                position3D[1] + "][" + position3D[2] + "]");
        } else {
            System.out.println("Not found");
        }
        
        // Search in jagged array
        int[][] jagged = {
            {1, 2, 3},
            {4, 5},
            {6, 7, 8, 9}
        };
        
        int targetJagged = 5;
        System.out.println("\nJagged Array:");
        printJaggedArray(jagged);
        System.out.println("Searching for: " + targetJagged);
        
        int[] jaggedPosition = searchJaggedArray(jagged, targetJagged);
        if (jaggedPosition[0] != -1) {
            System.out.println("Found at: [" + jaggedPosition[0] + "][" + 
                jaggedPosition[1] + "]");
        } else {
            System.out.println("Not found");
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates real-world search scenarios
     */
    private static void demonstrateRealWorldScenarios() {
        System.out.println("7. Real-World Search Scenarios:");
        
        // Phone directory search
        Contact[] phoneBook = {
            new Contact("Alice", "123-456-7890"),
            new Contact("Bob", "234-567-8901"),
            new Contact("Charlie", "345-678-9012"),
            new Contact("Diana", "456-789-0123")
        };
        
        System.out.println("Phone Directory:");
        printContacts(phoneBook);
        
        String searchName = "Charlie";
        System.out.println("\nSearching for: " + searchName);
        
        Contact foundContact = findContactByName(phoneBook, searchName);
        if (foundContact != null) {
            System.out.println("Found: " + foundContact);
        } else {
            System.out.println("Contact not found");
        }
        
        // Product inventory search
        Product[] inventory = {
            new Product("Laptop", 999.99, 10),
            new Product("Phone", 699.99, 25),
            new Product("Tablet", 399.99, 15),
            new Product("Watch", 299.99, 30)
        };
        
        System.out.println("\nProduct Inventory:");
        printProducts(inventory);
        
        String searchProduct = "Tablet";
        System.out.println("\nSearching for product: " + searchProduct);
        
        Product foundProduct = findProductByName(inventory, searchProduct);
        if (foundProduct != null) {
            System.out.println("Found: " + foundProduct);
        } else {
            System.out.println("Product not found");
        }
        
        // Search products by price range
        double minPrice = 300.0;
        double maxPrice = 700.0;
        System.out.println("\nSearching for products between $" + minPrice + " and $" + maxPrice);
        
        Product[] priceRangeProducts = findProductsByPriceRange(inventory, minPrice, maxPrice);
        if (priceRangeProducts.length > 0) {
            System.out.println("Found " + priceRangeProducts.length + " products:");
            printProducts(priceRangeProducts);
        } else {
            System.out.println("No products found in price range");
        }
        
        // Student grade search
        Student[] students = {
            new Student("Alice", 85, "A"),
            new Student("Bob", 92, "A"),
            new Student("Charlie", 78, "C"),
            new Student("Diana", 88, "B")
        };
        
        System.out.println("\nStudent Records:");
        printStudents(students);
        
        int searchGrade = 88;
        System.out.println("\nSearching for student with grade: " + searchGrade);
        
        Student foundStudent = findStudentByGrade(students, searchGrade);
        if (foundStudent != null) {
            System.out.println("Found: " + foundStudent);
        } else {
            System.out.println("Student with that grade not found");
        }
        
        // Search students by letter grade
        String searchLetterGrade = "A";
        System.out.println("\nSearching for students with grade: " + searchLetterGrade);
        
        Student[] gradeStudents = findStudentsByLetterGrade(students, searchLetterGrade);
        if (gradeStudents.length > 0) {
            System.out.println("Found " + gradeStudents.length + " students:");
            printStudents(gradeStudents);
        } else {
            System.out.println("No students with that grade");
        }
        
        System.out.println();
    }
    
    // Search algorithm implementations
    
    /**
     * Linear search algorithm
     */
    private static int linearSearch(int[] array, int target) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == target) {
                return i;
            }
        }
        return -1;
    }
    
    /**
     * Binary search algorithm
     */
    private static int binarySearch(int[] array, int target) {
        int left = 0;
        int right = array.length - 1;
        
        while (left <= right) {
            int mid = left + (right - left) / 2;
            
            if (array[mid] == target) {
                return mid;
            } else if (array[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        
        return -1;
    }
    
    /**
     * Jump search algorithm
     */
    private static int jumpSearch(int[] array, int target) {
        int n = array.length;
        int step = (int) Math.sqrt(n);
        int prev = 0;
        
        // Find the block where element could be
        while (array[Math.min(step, n) - 1] < target) {
            prev = step;
            step += (int) Math.sqrt(n);
            if (prev >= n) {
                return -1;
            }
        }
        
        // Linear search within the block
        while (array[prev] < target) {
            prev++;
            if (prev == Math.min(step, n)) {
                return -1;
            }
        }
        
        if (array[prev] == target) {
            return prev;
        }
        
        return -1;
    }
    
    /**
     * Interpolation search algorithm
     */
    private static int interpolationSearch(int[] array, int target) {
        int left = 0;
        int right = array.length - 1;
        
        while (left <= right && target >= array[left] && target <= array[right]) {
            if (left == right) {
                return (array[left] == target) ? left : -1;
            }
            
            // Calculate position using interpolation formula
            int pos = left + ((target - array[left]) * (right - left)) / 
                       (array[right] - array[left]);
            
            if (array[pos] == target) {
                return pos;
            } else if (array[pos] < target) {
                left = pos + 1;
            } else {
                right = pos - 1;
            }
        }
        
        return -1;
    }
    
    /**
     * Exponential search algorithm
     */
    private static int exponentialSearch(int[] array, int target) {
        int n = array.length;
        
        // If target is at first position
        if (array[0] == target) {
            return 0;
        }
        
        // Find range for binary search
        int i = 1;
        while (i < n && array[i] <= target) {
            i = i * 2;
        }
        
        // Binary search in found range
        return binarySearchInRange(array, target, i / 2, Math.min(i, n - 1));
    }
    
    /**
     * Binary search in specific range
     */
    private static int binarySearchInRange(int[] array, int target, int left, int right) {
        while (left <= right) {
            int mid = left + (right - left) / 2;
            
            if (array[mid] == target) {
                return mid;
            } else if (array[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        
        return -1;
    }
    
    // Helper methods
    
    /**
     * Generate sorted array
     */
    private static int[] generateSortedArray(int size) {
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = i * 2; // Even numbers
        }
        return array;
    }
    
    /**
     * Search in 2D array
     */
    private static int[] search2DArray(int[][] array, int target) {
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
     * Search in 3D array
     */
    private static int[] search3DArray(int[][][] array, int target) {
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                for (int k = 0; k < array[i][j].length; k++) {
                    if (array[i][j][k] == target) {
                        return new int[]{i, j, k};
                    }
                }
            }
        }
        return new int[]{-1, -1, -1};
    }
    
    /**
     * Search in jagged array
     */
    private static int[] searchJaggedArray(int[][] array, int target) {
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
     * Linear search for people
     */
    private static int linearSearchPeople(Person[] people, Person target) {
        for (int i = 0; i < people.length; i++) {
            if (people[i].getName().equals(target.getName()) && 
                people[i].getAge() == target.getAge()) {
                return i;
            }
        }
        return -1;
    }
    
    /**
     * Find person by age
     */
    private static int findPersonByAge(Person[] people, int age) {
        for (int i = 0; i < people.length; i++) {
            if (people[i].getAge() == age) {
                return i;
            }
        }
        return -1;
    }
    
    /**
     * Find contact by name
     */
    private static Contact findContactByName(Contact[] contacts, String name) {
        for (Contact contact : contacts) {
            if (contact.getName().equalsIgnoreCase(name)) {
                return contact;
            }
        }
        return null;
    }
    
    /**
     * Find product by name
     */
    private static Product findProductByName(Product[] products, String name) {
        for (Product product : products) {
            if (product.getName().equalsIgnoreCase(name)) {
                return product;
            }
        }
        return null;
    }
    
    /**
     * Find products by price range
     */
    private static Product[] findProductsByPriceRange(Product[] products, double minPrice, double maxPrice) {
        java.util.List<Product> result = new java.util.ArrayList<>();
        
        for (Product product : products) {
            if (product.getPrice() >= minPrice && product.getPrice() <= maxPrice) {
                result.add(product);
            }
        }
        
        return result.toArray(new Product[0]);
    }
    
    /**
     * Find student by grade
     */
    private static Student findStudentByGrade(Student[] students, int grade) {
        for (Student student : students) {
            if (student.getGrade() == grade) {
                return student;
            }
        }
        return null;
    }
    
    /**
     * Find students by letter grade
     */
    private static Student[] findStudentsByLetterGrade(Student[] students, String letterGrade) {
        java.util.List<Student> result = new java.util.ArrayList<>();
        
        for (Student student : students) {
            if (student.getLetterGrade().equals(letterGrade)) {
                result.add(student);
            }
        }
        
        return result.toArray(new Student[0]);
    }
    
    // Print helper methods
    
    private static void print2DArray(int[][] array) {
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                System.out.printf("%4d", array[i][j]);
            }
            System.out.println();
        }
    }
    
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
    
    private static void printJaggedArray(int[][] array) {
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                System.out.printf("%4d", array[i][j]);
            }
            System.out.println();
        }
    }
    
    private static void printPeople(Person[] people) {
        for (Person person : people) {
            System.out.println("  " + person);
        }
    }
    
    private static void printContacts(Contact[] contacts) {
        for (Contact contact : contacts) {
            System.out.println("  " + contact);
        }
    }
    
    private static void printProducts(Product[] products) {
        for (Product product : products) {
            System.out.println("  " + product);
        }
    }
    
    private static void printStudents(Student[] students) {
        for (Student student : students) {
            System.out.println("  " + student);
        }
    }
    
    // Inner classes for demonstration
    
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
    
    static class Contact {
        private String name;
        private String phone;
        
        public Contact(String name, String phone) {
            this.name = name;
            this.phone = phone;
        }
        
        public String getName() { return name; }
        public String getPhone() { return phone; }
        
        @Override
        public String toString() {
            return name + " - " + phone;
        }
    }
    
    static class Product {
        private String name;
        private double price;
        private int quantity;
        
        public Product(String name, double price, int quantity) {
            this.name = name;
            this.price = price;
            this.quantity = quantity;
        }
        
        public String getName() { return name; }
        public double getPrice() { return price; }
        public int getQuantity() { return quantity; }
        
        @Override
        public String toString() {
            return name + " - $" + String.format("%.2f", price) + " (" + quantity + " in stock)";
        }
    }
    
    static class Student {
        private String name;
        private int grade;
        private String letterGrade;
        
        public Student(String name, int grade, String letterGrade) {
            this.name = name;
            this.grade = grade;
            this.letterGrade = letterGrade;
        }
        
        public String getName() { return name; }
        public int getGrade() { return grade; }
        public String getLetterGrade() { return letterGrade; }
        
        @Override
        public String toString() {
            return name + " - Grade: " + grade + " (" + letterGrade + ")";
        }
    }
}
