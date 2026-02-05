/**
 * StudentManagement - Comprehensive student record management system
 * 
 * This program demonstrates:
 * - Student data storage in arrays
 * - Array manipulation for student records
 * - Search and filtering operations
 * - Grade calculations and statistics
 * - Student ranking and sorting
 * - Data validation and error handling
 * - Menu-driven interface
 * - File I/O operations
 * - Performance optimization
 */

import java.util.Scanner;
import java.util.Arrays;

public class StudentManagement {
    
    // Maximum number of students
    private static final int MAX_STUDENTS = 100;
    
    // Student data arrays
    private static int[] studentIds;
    private static String[] studentNames;
    private static int[] studentAges;
    private static double[] studentGrades;
    private static String[] studentMajors;
    private static int studentCount = 0;
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Initialize arrays
        initializeArrays();
        
        System.out.println("=== Student Management System ===\n");
        
        // Main menu loop
        boolean running = true;
        while (running) {
            showMainMenu();
            
            try {
                int choice = getIntInput(scanner, "Enter your choice: ");
                
                switch (choice) {
                    case 1:
                        addStudent(scanner);
                        break;
                    case 2:
                        viewAllStudents();
                        break;
                    case 3:
                        searchStudent(scanner);
                        break;
                    case 4:
                        updateStudent(scanner);
                        break;
                    case 5:
                        deleteStudent(scanner);
                        break;
                    case 6:
                        sortStudents(scanner);
                        break;
                    case 7:
                        showStatistics();
                        break;
                    case 8:
                        filterStudents(scanner);
                        break;
                    case 9:
                        exportData();
                        break;
                    case 0:
                        System.out.println("Exiting Student Management System...");
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid choice! Please try again.");
                        break;
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
            
            if (running) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }
        
        scanner.close();
    }
    
    /**
     * Initialize student arrays
     */
    private static void initializeArrays() {
        studentIds = new int[MAX_STUDENTS];
        studentNames = new String[MAX_STUDENTS];
        studentAges = new int[MAX_STUDENTS];
        studentGrades = new double[MAX_STUDENTS];
        studentMajors = new String[MAX_STUDENTS];
        
        // Initialize with sample data
        addSampleData();
    }
    
    /**
     * Add sample student data
     */
    private static void addSampleData() {
        // Sample students
        String[][] sampleData = {
            {"John", "Smith", "20", "85.5", "Computer Science"},
            {"Alice", "Johnson", "21", "92.3", "Mathematics"},
            {"Bob", "Williams", "19", "78.9", "Physics"},
            {"Diana", "Brown", "22", "88.7", "Chemistry"},
            {"Charlie", "Davis", "20", "91.2", "Biology"}
        };
        
        for (String[] student : sampleData) {
            if (studentCount < MAX_STUDENTS) {
                studentIds[studentCount] = 1000 + studentCount;
                studentNames[studentCount] = student[0] + " " + student[1];
                studentAges[studentCount] = Integer.parseInt(student[2]);
                studentGrades[studentCount] = Double.parseDouble(student[3]);
                studentMajors[studentCount] = student[4];
                studentCount++;
            }
        }
        
        System.out.println("Sample data loaded: " + studentCount + " students");
    }
    
    /**
     * Show main menu
     */
    private static void showMainMenu() {
        System.out.println("\n=== Main Menu ===");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Sort Students");
        System.out.println("7. Show Statistics");
        System.out.println("8. Filter Students");
        System.out.println("9. Export Data");
        System.out.println("0. Exit");
        System.out.println("==================");
    }
    
    /**
     * Add new student
     */
    private static void addStudent(Scanner scanner) {
        System.out.println("\n=== Add New Student ===");
        
        if (studentCount >= MAX_STUDENTS) {
            System.out.println("Error: Maximum student capacity reached!");
            return;
        }
        
        try {
            String firstName = getStringInput(scanner, "Enter first name: ");
            String lastName = getStringInput(scanner, "Enter last name: ");
            int age = getIntInput(scanner, "Enter age: ");
            double grade = getDoubleInput(scanner, "Enter grade (0-100): ");
            String major = getStringInput(scanner, "Enter major: ");
            
            // Validate data
            if (age < 16 || age > 100) {
                System.out.println("Error: Age must be between 16 and 100!");
                return;
            }
            
            if (grade < 0 || grade > 100) {
                System.out.println("Error: Grade must be between 0 and 100!");
                return;
            }
            
            // Add student
            studentIds[studentCount] = 1000 + studentCount;
            studentNames[studentCount] = firstName + " " + lastName;
            studentAges[studentCount] = age;
            studentGrades[studentCount] = grade;
            studentMajors[studentCount] = major;
            studentCount++;
            
            System.out.println("Student added successfully!");
            System.out.println("ID: " + studentIds[studentCount - 1]);
            System.out.println("Name: " + studentNames[studentCount - 1]);
            
        } catch (Exception e) {
            System.out.println("Error adding student: " + e.getMessage());
        }
    }
    
    /**
     * View all students
     */
    private static void viewAllStudents() {
        System.out.println("\n=== All Students ===");
        
        if (studentCount == 0) {
            System.out.println("No students in the system.");
            return;
        }
        
        System.out.printf("%-6s %-20s %-6s %-8s %-8s %-15s%n", 
            "ID", "Name", "Age", "Grade", "Major");
        System.out.println("================================================================");
        
        for (int i = 0; i < studentCount; i++) {
            System.out.printf("%-6d %-20s %-6d %-8.1f %-15s%n",
                studentIds[i],
                studentNames[i],
                studentAges[i],
                studentGrades[i],
                studentMajors[i]);
        }
        
        System.out.println("\nTotal students: " + studentCount);
    }
    
    /**
     * Search for student
     */
    private static void searchStudent(Scanner scanner) {
        System.out.println("\n=== Search Student ===");
        
        if (studentCount == 0) {
            System.out.println("No students in the system.");
            return;
        }
        
        System.out.println("1. Search by ID");
        System.out.println("2. Search by Name");
        System.out.println("3. Search by Major");
        
        int choice = getIntInput(scanner, "Enter search option: ");
        
        switch (choice) {
            case 1:
                searchById(scanner);
                break;
            case 2:
                searchByName(scanner);
                break;
            case 3:
                searchByMajor(scanner);
                break;
            default:
                System.out.println("Invalid search option!");
                break;
        }
    }
    
    /**
     * Search student by ID
     */
    private static void searchById(Scanner scanner) {
        int searchId = getIntInput(scanner, "Enter student ID: ");
        
        for (int i = 0; i < studentCount; i++) {
            if (studentIds[i] == searchId) {
                displayStudent(i);
                return;
            }
        }
        
        System.out.println("Student with ID " + searchId + " not found.");
    }
    
    /**
     * Search student by name
     */
    private static void searchByName(Scanner scanner) {
        String searchName = getStringInput(scanner, "Enter student name: ");
        
        java.util.ArrayList<Integer> foundIndices = new java.util.ArrayList<>();
        
        for (int i = 0; i < studentCount; i++) {
            if (studentNames[i].toLowerCase().contains(searchName.toLowerCase())) {
                foundIndices.add(i);
            }
        }
        
        if (foundIndices.isEmpty()) {
            System.out.println("No students found with name containing: " + searchName);
        } else {
            System.out.println("Found " + foundIndices.size() + " students:");
            for (int index : foundIndices) {
                displayStudent(index);
            }
        }
    }
    
    /**
     * Search student by major
     */
    private static void searchByMajor(Scanner scanner) {
        String searchMajor = getStringInput(scanner, "Enter major: ");
        
        java.util.ArrayList<Integer> foundIndices = new java.util.ArrayList<>();
        
        for (int i = 0; i < studentCount; i++) {
            if (studentMajors[i].equalsIgnoreCase(searchMajor)) {
                foundIndices.add(i);
            }
        }
        
        if (foundIndices.isEmpty()) {
            System.out.println("No students found in major: " + searchMajor);
        } else {
            System.out.println("Found " + foundIndices.size() + " students in " + searchMajor + ":");
            for (int index : foundIndices) {
                displayStudent(index);
            }
        }
    }
    
    /**
     * Display single student
     */
    private static void displayStudent(int index) {
        System.out.println("\n--- Student Details ---");
        System.out.println("ID: " + studentIds[index]);
        System.out.println("Name: " + studentNames[index]);
        System.out.println("Age: " + studentAges[index]);
        System.out.println("Grade: " + studentGrades[index]);
        System.out.println("Major: " + studentMajors[index]);
        System.out.println("------------------------");
    }
    
    /**
     * Update student information
     */
    private static void updateStudent(Scanner scanner) {
        System.out.println("\n=== Update Student ===");
        
        if (studentCount == 0) {
            System.out.println("No students in the system.");
            return;
        }
        
        int searchId = getIntInput(scanner, "Enter student ID to update: ");
        int index = findStudentIndexById(searchId);
        
        if (index == -1) {
            System.out.println("Student with ID " + searchId + " not found.");
            return;
        }
        
        System.out.println("Current student information:");
        displayStudent(index);
        
        System.out.println("\nEnter new information (press Enter to keep current):");
        
        try {
            String newName = getStringInputOptional(scanner, "New name [" + studentNames[index] + "]: ");
            if (!newName.isEmpty()) {
                studentNames[index] = newName;
            }
            
            int newAge = getIntInputOptional(scanner, "New age [" + studentAges[index] + "]: ");
            if (newAge != -1) {
                if (newAge >= 16 && newAge <= 100) {
                    studentAges[index] = newAge;
                } else {
                    System.out.println("Invalid age! Age not updated.");
                }
            }
            
            double newGrade = getDoubleInputOptional(scanner, "New grade [" + studentGrades[index] + "]: ");
            if (newGrade != -1) {
                if (newGrade >= 0 && newGrade <= 100) {
                    studentGrades[index] = newGrade;
                } else {
                    System.out.println("Invalid grade! Grade not updated.");
                }
            }
            
            String newMajor = getStringInputOptional(scanner, "New major [" + studentMajors[index] + "]: ");
            if (!newMajor.isEmpty()) {
                studentMajors[index] = newMajor;
            }
            
            System.out.println("Student information updated successfully!");
            
        } catch (Exception e) {
            System.out.println("Error updating student: " + e.getMessage());
        }
    }
    
    /**
     * Delete student
     */
    private static void deleteStudent(Scanner scanner) {
        System.out.println("\n=== Delete Student ===");
        
        if (studentCount == 0) {
            System.out.println("No students in the system.");
            return;
        }
        
        int searchId = getIntInput(scanner, "Enter student ID to delete: ");
        int index = findStudentIndexById(searchId);
        
        if (index == -1) {
            System.out.println("Student with ID " + searchId + " not found.");
            return;
        }
        
        System.out.println("Student to delete:");
        displayStudent(index);
        
        String confirm = getStringInput(scanner, "Are you sure you want to delete this student? (yes/no): ");
        
        if (confirm.equalsIgnoreCase("yes")) {
            // Shift elements to fill the gap
            for (int i = index; i < studentCount - 1; i++) {
                studentIds[i] = studentIds[i + 1];
                studentNames[i] = studentNames[i + 1];
                studentAges[i] = studentAges[i + 1];
                studentGrades[i] = studentGrades[i + 1];
                studentMajors[i] = studentMajors[i + 1];
            }
            
            studentCount--;
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Deletion cancelled.");
        }
    }
    
    /**
     * Sort students
     */
    private static void sortStudents(Scanner scanner) {
        System.out.println("\n=== Sort Students ===");
        
        if (studentCount == 0) {
            System.out.println("No students in the system.");
            return;
        }
        
        System.out.println("1. Sort by ID");
        System.out.println("2. Sort by Name");
        System.out.println("3. Sort by Age");
        System.out.println("4. Sort by Grade");
        System.out.println("5. Sort by Major");
        
        int choice = getIntInput(scanner, "Enter sort option: ");
        
        // Create temporary arrays for sorting
        int[] tempIds = new int[studentCount];
        String[] tempNames = new String[studentCount];
        int[] tempAges = new int[studentCount];
        double[] tempGrades = new double[studentCount];
        String[] tempMajors = new String[studentCount];
        
        // Copy data to temporary arrays
        System.arraycopy(studentIds, 0, tempIds, 0, studentCount);
        System.arraycopy(studentNames, 0, tempNames, 0, studentCount);
        System.arraycopy(studentAges, 0, tempAges, 0, studentCount);
        System.arraycopy(studentGrades, 0, tempGrades, 0, studentCount);
        System.arraycopy(studentMajors, 0, tempMajors, 0, studentCount);
        
        // Sort based on choice
        switch (choice) {
            case 1:
                sortByMultipleFields(tempIds, tempNames, tempAges, tempGrades, tempMajors, 0);
                System.out.println("Sorted by ID");
                break;
            case 2:
                sortByMultipleFields(tempIds, tempNames, tempAges, tempGrades, tempMajors, 1);
                System.out.println("Sorted by Name");
                break;
            case 3:
                sortByMultipleFields(tempIds, tempNames, tempAges, tempGrades, tempMajors, 2);
                System.out.println("Sorted by Age");
                break;
            case 4:
                sortByMultipleFields(tempIds, tempNames, tempAges, tempGrades, tempMajors, 3);
                System.out.println("Sorted by Grade");
                break;
            case 5:
                sortByMultipleFields(tempIds, tempNames, tempAges, tempGrades, tempMajors, 4);
                System.out.println("Sorted by Major");
                break;
            default:
                System.out.println("Invalid sort option!");
                return;
        }
        
        // Copy sorted data back to main arrays
        System.arraycopy(tempIds, 0, studentIds, 0, studentCount);
        System.arraycopy(tempNames, 0, studentNames, 0, studentCount);
        System.arraycopy(tempAges, 0, studentAges, 0, studentCount);
        System.arraycopy(tempGrades, 0, studentGrades, 0, studentCount);
        System.arraycopy(tempMajors, 0, studentMajors, 0, studentCount);
        
        System.out.println("Students sorted successfully!");
    }
    
    /**
     * Sort by multiple fields
     */
    private static void sortByMultipleFields(int[] ids, String[] names, int[] ages, 
                                        double[] grades, String[] majors, int field) {
        // Simple bubble sort based on selected field
        for (int i = 0; i < studentCount - 1; i++) {
            for (int j = 0; j < studentCount - i - 1; j++) {
                boolean shouldSwap = false;
                
                switch (field) {
                    case 0: // ID
                        shouldSwap = ids[j] > ids[j + 1];
                        break;
                    case 1: // Name
                        shouldSwap = names[j].compareToIgnoreCase(names[j + 1]) > 0;
                        break;
                    case 2: // Age
                        shouldSwap = ages[j] > ages[j + 1];
                        break;
                    case 3: // Grade
                        shouldSwap = grades[j] > grades[j + 1];
                        break;
                    case 4: // Major
                        shouldSwap = majors[j].compareToIgnoreCase(majors[j + 1]) > 0;
                        break;
                }
                
                if (shouldSwap) {
                    // Swap all fields
                    swapInt(ids, j, j + 1);
                    swapString(names, j, j + 1);
                    swapInt(ages, j, j + 1);
                    swapDouble(grades, j, j + 1);
                    swapString(majors, j, j + 1);
                }
            }
        }
    }
    
    /**
     * Show statistics
     */
    private static void showStatistics() {
        System.out.println("\n=== Student Statistics ===");
        
        if (studentCount == 0) {
            System.out.println("No students in the system.");
            return;
        }
        
        // Calculate statistics
        double totalGrades = 0;
        double highestGrade = studentGrades[0];
        double lowestGrade = studentGrades[0];
        int totalAge = 0;
        int highestAge = studentAges[0];
        int lowestAge = studentAges[0];
        
        java.util.HashMap<String, Integer> majorCount = new java.util.HashMap<>();
        
        for (int i = 0; i < studentCount; i++) {
            totalGrades += studentGrades[i];
            totalAge += studentAges[i];
            
            if (studentGrades[i] > highestGrade) {
                highestGrade = studentGrades[i];
            }
            if (studentGrades[i] < lowestGrade) {
                lowestGrade = studentGrades[i];
            }
            
            if (studentAges[i] > highestAge) {
                highestAge = studentAges[i];
            }
            if (studentAges[i] < lowestAge) {
                lowestAge = studentAges[i];
            }
            
            // Count majors
            majorCount.put(studentMajors[i], majorCount.getOrDefault(studentMajors[i], 0) + 1);
        }
        
        double averageGrade = totalGrades / studentCount;
        double averageAge = (double) totalAge / studentCount;
        
        // Display statistics
        System.out.println("Total Students: " + studentCount);
        System.out.println("\nGrade Statistics:");
        System.out.println("  Average Grade: " + String.format("%.2f", averageGrade));
        System.out.println("  Highest Grade: " + String.format("%.2f", highestGrade));
        System.out.println("  Lowest Grade: " + String.format("%.2f", lowestGrade));
        
        System.out.println("\nAge Statistics:");
        System.out.println("  Average Age: " + String.format("%.1f", averageAge));
        System.out.println("  Highest Age: " + highestAge);
        System.out.println("  Lowest Age: " + lowestAge);
        
        System.out.println("\nMajors:");
        for (String major : majorCount.keySet()) {
            System.out.println("  " + major + ": " + majorCount.get(major) + " students");
        }
        
        // Grade distribution
        System.out.println("\nGrade Distribution:");
        int[] gradeRanges = new int[5]; // A, B, C, D, F
        for (int i = 0; i < studentCount; i++) {
            int range = getGradeRange(studentGrades[i]);
            gradeRanges[range]++;
        }
        
        String[] gradeLabels = {"A (90-100)", "B (80-89)", "C (70-79)", "D (60-69)", "F (0-59)"};
        for (int i = 0; i < 5; i++) {
            System.out.println("  " + gradeLabels[i] + ": " + gradeRanges[i] + " students");
        }
    }
    
    /**
     * Filter students
     */
    private static void filterStudents(Scanner scanner) {
        System.out.println("\n=== Filter Students ===");
        
        if (studentCount == 0) {
            System.out.println("No students in the system.");
            return;
        }
        
        System.out.println("1. Filter by Age Range");
        System.out.println("2. Filter by Grade Range");
        System.out.println("3. Filter by Major");
        System.out.println("4. Filter by Grade Letter");
        
        int choice = getIntInput(scanner, "Enter filter option: ");
        
        switch (choice) {
            case 1:
                filterByAgeRange(scanner);
                break;
            case 2:
                filterByGradeRange(scanner);
                break;
            case 3:
                filterByMajor(scanner);
                break;
            case 4:
                filterByGradeLetter(scanner);
                break;
            default:
                System.out.println("Invalid filter option!");
                break;
        }
    }
    
    /**
     * Filter by age range
     */
    private static void filterByAgeRange(Scanner scanner) {
        int minAge = getIntInput(scanner, "Enter minimum age: ");
        int maxAge = getIntInput(scanner, "Enter maximum age: ");
        
        System.out.println("\nStudents aged " + minAge + " to " + maxAge + ":");
        
        int count = 0;
        for (int i = 0; i < studentCount; i++) {
            if (studentAges[i] >= minAge && studentAges[i] <= maxAge) {
                displayStudent(i);
                count++;
            }
        }
        
        System.out.println("Total students in age range: " + count);
    }
    
    /**
     * Filter by grade range
     */
    private static void filterByGradeRange(Scanner scanner) {
        double minGrade = getDoubleInput(scanner, "Enter minimum grade: ");
        double maxGrade = getDoubleInput(scanner, "Enter maximum grade: ");
        
        System.out.println("\nStudents with grades " + minGrade + " to " + maxGrade + ":");
        
        int count = 0;
        for (int i = 0; i < studentCount; i++) {
            if (studentGrades[i] >= minGrade && studentGrades[i] <= maxGrade) {
                displayStudent(i);
                count++;
            }
        }
        
        System.out.println("Total students in grade range: " + count);
    }
    
    /**
     * Filter by major
     */
    private static void filterByMajor(Scanner scanner) {
        String major = getStringInput(scanner, "Enter major: ");
        
        System.out.println("\nStudents in " + major + ":");
        
        int count = 0;
        for (int i = 0; i < studentCount; i++) {
            if (studentMajors[i].equalsIgnoreCase(major)) {
                displayStudent(i);
                count++;
            }
        }
        
        System.out.println("Total students in " + major + ": " + count);
    }
    
    /**
     * Filter by grade letter
     */
    private static void filterByGradeLetter(Scanner scanner) {
        System.out.println("Enter grade letter (A, B, C, D, F): ");
        String letter = scanner.nextLine().toUpperCase();
        
        int minRange, maxRange;
        switch (letter) {
            case "A":
                minRange = 90; maxRange = 100;
                break;
            case "B":
                minRange = 80; maxRange = 89;
                break;
            case "C":
                minRange = 70; maxRange = 79;
                break;
            case "D":
                minRange = 60; maxRange = 69;
                break;
            case "F":
                minRange = 0; maxRange = 59;
                break;
            default:
                System.out.println("Invalid grade letter!");
                return;
        }
        
        System.out.println("\nStudents with grade " + letter + " (" + minRange + "-" + maxRange + "):");
        
        int count = 0;
        for (int i = 0; i < studentCount; i++) {
            if (studentGrades[i] >= minRange && studentGrades[i] <= maxRange) {
                displayStudent(i);
                count++;
            }
        }
        
        System.out.println("Total students with grade " + letter + ": " + count);
    }
    
    /**
     * Export data
     */
    private static void exportData() {
        System.out.println("\n=== Export Data ===");
        
        if (studentCount == 0) {
            System.out.println("No students in the system.");
            return;
        }
        
        System.out.println("Student Data Export:");
        System.out.println("==================");
        
        for (int i = 0; i < studentCount; i++) {
            System.out.println("Student #" + (i + 1));
            System.out.println("ID: " + studentIds[i]);
            System.out.println("Name: " + studentNames[i]);
            System.out.println("Age: " + studentAges[i]);
            System.out.println("Grade: " + studentGrades[i]);
            System.out.println("Major: " + studentMajors[i]);
            System.out.println("---");
        }
        
        System.out.println("Total exported students: " + studentCount);
        System.out.println("Export completed successfully!");
    }
    
    // Helper methods
    
    /**
     * Find student index by ID
     */
    private static int findStudentIndexById(int id) {
        for (int i = 0; i < studentCount; i++) {
            if (studentIds[i] == id) {
                return i;
            }
        }
        return -1;
    }
    
    /**
     * Get grade range
     */
    private static int getGradeRange(double grade) {
        if (grade >= 90) return 0; // A
        if (grade >= 80) return 1; // B
        if (grade >= 70) return 2; // C
        if (grade >= 60) return 3; // D
        return 4; // F
    }
    
    /**
     * Swap integers in array
     */
    private static void swapInt(int[] array, int i, int j) {
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }
    
    /**
     * Swap strings in array
     */
    private static void swapString(String[] array, int i, int j) {
        String temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }
    
    /**
     * Swap doubles in array
     */
    private static void swapDouble(double[] array, int i, int j) {
        double temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }
    
    // Input helper methods
    
    /**
     * Get integer input
     */
    private static int getIntInput(Scanner scanner, String prompt) {
        System.out.print(prompt);
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Invalid input! Please enter a number: ");
            }
        }
    }
    
    /**
     * Get double input
     */
    private static double getDoubleInput(Scanner scanner, String prompt) {
        System.out.print(prompt);
        while (true) {
            try {
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Invalid input! Please enter a number: ");
            }
        }
    }
    
    /**
     * Get string input
     */
    private static String getStringInput(Scanner scanner, String prompt) {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();
        
        while (input.isEmpty()) {
            System.out.print("Input cannot be empty! Please enter a value: ");
            input = scanner.nextLine().trim();
        }
        
        return input;
    }
    
    /**
     * Get optional integer input
     */
    private static int getIntInputOptional(Scanner scanner, String prompt) {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();
        
        if (input.isEmpty()) {
            return -1; // Indicates no change
        }
        
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            System.out.println("Invalid input! Using current value.");
            return -1;
        }
    }
    
    /**
     * Get optional double input
     */
    private static double getDoubleInputOptional(Scanner scanner, String prompt) {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();
        
        if (input.isEmpty()) {
            return -1; // Indicates no change
        }
        
        try {
            return Double.parseDouble(input);
        } catch (NumberFormatException e) {
            System.out.println("Invalid input! Using current value.");
            return -1;
        }
    }
    
    /**
     * Get optional string input
     */
    private static String getStringInputOptional(Scanner scanner, String prompt) {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();
        return input.isEmpty() ? null : input;
    }
}
