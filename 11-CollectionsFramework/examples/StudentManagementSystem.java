/**
 * StudentManagementSystem - Comprehensive student management system demonstrating collections
 * 
 * This program demonstrates:
 * - Various collection types and their appropriate usage
 * - Custom object implementation with equals/hashCode
 * - Collection algorithms and operations
 * - Data validation and filtering
 * - Sorting and grouping operations
 * - Performance considerations
 * - Collection conversions and transformations
 */

import java.util.*;
import java.util.concurrent.*;
import java.util.stream.*;
import java.time.*;

public class StudentManagementSystem {
    
    // Core data structures
    private final Map<String, Student> studentsById;
    private final List<Student> studentsList;
    private final Map<String, List<Student>> studentsByCourse;
    private final NavigableMap<Double, List<Student>> studentsByGpa;
    private final Queue<Student> waitingList;
    private final Set<Student> honorRoll;
    private final MultiValuedMap<String, String> coursePrerequisites;
    
    // Statistics
    private int nextId = 1;
    
    public StudentManagementSystem() {
        this.studentsById = new ConcurrentHashMap<>();
        this.studentsList = new CopyOnWriteArrayList<>();
        this.studentsByCourse = new ConcurrentHashMap<>();
        this.studentsByGpa = new TreeMap<>();
        this.waitingList = new ConcurrentLinkedQueue<>();
        this.honorRoll = new CopyOnWriteArraySet<>();
        this.coursePrerequisites = new MultiValuedMap<>();
        
        initializeSampleData();
    }
    
    // Initialize with sample data
    private void initializeSampleData() {
        // Add sample students
        addStudent(new Student("Alice Johnson", "Computer Science", 3.8, 
                           Arrays.asList("CS101", "CS201", "MATH101")));
        addStudent(new Student("Bob Smith", "Mathematics", 3.5, 
                           Arrays.asList("MATH101", "MATH201", "CS101")));
        addStudent(new Student("Charlie Brown", "Physics", 3.9, 
                           Arrays.asList("PHYS101", "PHYS201", "MATH101")));
        addStudent(new Student("Diana Wilson", "Computer Science", 3.2, 
                           Arrays.asList("CS101", "CS301", "STAT101")));
        addStudent(new Student("Eva Davis", "Mathematics", 3.7, 
                           Arrays.asList("MATH101", "MATH301", "STAT101")));
        
        // Add course prerequisites
        coursePrerequisites.put("CS201", "CS101");
        coursePrerequisites.put("CS301", "CS201");
        coursePrerequisites.put("MATH201", "MATH101");
        coursePrerequisites.put("PHYS201", "PHYS101");
        coursePrerequisites.put("MATH301", "MATH201");
        
        System.out.println("Student Management System initialized with sample data");
    }
    
    // Add new student
    public boolean addStudent(Student student) {
        if (student == null) {
            return false;
        }
        
        // Generate unique ID
        student.setId("STU" + String.format("%04d", nextId++));
        
        // Add to all data structures
        studentsById.put(student.getId(), student);
        studentsList.add(student);
        
        studentsByCourse.computeIfAbsent(student.getMajor(), k -> new CopyOnWriteArrayList<>())
                      .add(student);
        
        studentsByGpa.computeIfAbsent(student.getGpa(), k -> new CopyOnWriteArrayList<>())
                      .add(student);
        
        // Check for honor roll
        if (student.getGpa() >= 3.7) {
            honorRoll.add(student);
        }
        
        System.out.println("Added student: " + student.getName());
        return true;
    }
    
    // Remove student
    public boolean removeStudent(String studentId) {
        Student student = studentsById.remove(studentId);
        if (student == null) {
            return false;
        }
        
        studentsList.remove(student);
        
        studentsByCourse.getOrDefault(student.getMajor(), Collections.emptyList())
                      .remove(student);
        
        studentsByGpa.getOrDefault(student.getGpa(), Collections.emptyList())
                     .remove(student);
        
        honorRoll.remove(student);
        
        System.out.println("Removed student: " + student.getName());
        return true;
    }
    
    // Find student by ID
    public Student findStudent(String studentId) {
        return studentsById.get(studentId);
    }
    
    // Search students by name
    public List<Student> searchStudentsByName(String name) {
        return studentsList.stream()
            .filter(s -> s.getName().toLowerCase().contains(name.toLowerCase()))
            .collect(Collectors.toList());
    }
    
    // Get students by major
    public List<Student> getStudentsByMajor(String major) {
        return studentsByCourse.getOrDefault(major, Collections.emptyList());
    }
    
    // Get top performing students
    public List<Student> getTopPerformingStudents(int count) {
        return studentsByGpa.descendingMap().values().stream()
            .flatMap(List::stream)
            .limit(count)
            .collect(Collectors.toList());
    }
    
    // Get students in GPA range
    public List<Student> getStudentsByGpaRange(double minGpa, double maxGpa) {
        return studentsByGpa.subMap(minGpa, true, maxGpa, true)
            .values()
            .stream()
            .flatMap(List::stream)
            .collect(Collectors.toList());
    }
    
    // Update student information
    public boolean updateStudent(String studentId, UpdateInfo updateInfo) {
        Student student = studentsById.get(studentId);
        if (student == null) {
            return false;
        }
        
        // Remove from old structures
        removeStudent(studentId);
        
        // Apply updates
        if (updateInfo.name != null) {
            student.setName(updateInfo.name);
        }
        if (updateInfo.major != null) {
            student.setMajor(updateInfo.major);
        }
        if (updateInfo.gpa != null) {
            student.setGpa(updateInfo.gpa);
        }
        if (updateInfo.courses != null) {
            student.setCourses(updateInfo.courses);
        }
        
        // Re-add with updated information
        addStudent(student);
        
        System.out.println("Updated student: " + student.getName());
        return true;
    }
    
    // Add student to waiting list
    public void addToWaitingList(Student student) {
        waitingList.offer(student);
        System.out.println("Added to waiting list: " + student.getName());
    }
    
    // Process waiting list
    public int processWaitingList(int capacity) {
        int processed = 0;
        while (!waitingList.isEmpty() && getStudentCount() < capacity) {
            Student student = waitingList.poll();
            if (student != null) {
                addStudent(student);
                processed++;
            }
        }
        
        System.out.println("Processed " + processed + " students from waiting list");
        return processed;
    }
    
    // Get course prerequisites
    public List<String> getCoursePrerequisites(String course) {
        return coursePrerequisites.get(course);
    }
    
    // Check if student can enroll in course
    public boolean canEnrollInCourse(String studentId, String course) {
        Student student = studentsById.get(studentId);
        if (student == null) {
            return false;
        }
        
        List<String> prerequisites = coursePrerequisites.get(course);
        if (prerequisites == null || prerequisites.isEmpty()) {
            return true;
        }
        
        // Check if student has completed prerequisites
        Set<String> completedCourses = new HashSet<>(student.getCourses());
        return completedCourses.containsAll(prerequisites);
    }
    
    // Get student statistics
    public StudentStatistics getStatistics() {
        Map<String, Long> majorCount = studentsList.stream()
            .collect(Collectors.groupingBy(Student::getMajor, Collectors.counting()));
        
        DoubleSummaryStatistics gpaStats = studentsList.stream()
            .mapToDouble(Student::getGpa)
            .summaryStatistics();
        
        Map<String, Long> courseCount = studentsList.stream()
            .flatMap(s -> s.getCourses().stream())
            .collect(Collectors.groupingBy(course -> course, Collectors.counting()));
        
        return new StudentStatistics(
            studentsList.size(),
            majorCount,
            gpaStats,
            courseCount,
            honorRoll.size(),
            waitingList.size()
        );
    }
    
    // Get students by performance category
    public Map<String, List<Student>> getStudentsByPerformance() {
        return studentsList.stream()
            .collect(Collectors.groupingBy(student -> {
                double gpa = student.getGpa();
                if (gpa >= 3.7) return "Excellent";
                if (gpa >= 3.3) return "Good";
                if (gpa >= 2.7) return "Average";
                return "Needs Improvement";
            }));
    }
    
    // Get course enrollment analysis
    public CourseAnalysis getCourseAnalysis(String course) {
        long enrolled = studentsList.stream()
            .filter(s -> s.getCourses().contains(course))
            .count();
        
        Map<String, Long> majorDistribution = studentsList.stream()
            .filter(s -> s.getCourses().contains(course))
            .collect(Collectors.groupingBy(Student::getMajor, Collectors.counting()));
        
        double averageGpa = studentsList.stream()
            .filter(s -> s.getCourses().contains(course))
            .mapToDouble(Student::getGpa)
            .average()
            .orElse(0.0);
        
        return new CourseAnalysis(course, enrolled, majorDistribution, averageGpa);
    }
    
    // Get student recommendations
    public List<Student> getRecommendations(String studentId) {
        Student student = studentsById.get(studentId);
        if (student == null) {
            return Collections.emptyList();
        }
        
        return studentsList.stream()
            .filter(s -> !s.getId().equals(studentId))
            .filter(s -> s.getMajor().equals(student.getMajor()))
            .filter(s -> Math.abs(s.getGpa() - student.getGpa()) <= 0.3)
            .sorted(Comparator.comparing(Student::getGpa).reversed())
            .limit(5)
            .collect(Collectors.toList());
    }
    
    // Get all students sorted by different criteria
    public List<Student> getAllStudentsSorted(SortCriteria criteria) {
        Comparator<Student> comparator;
        
        switch (criteria) {
            case NAME:
                comparator = Comparator.comparing(Student::getName);
                break;
            case GPA:
                comparator = Comparator.comparing(Student::getGpa).reversed();
                break;
            case MAJOR:
                comparator = Comparator.comparing(Student::getMajor);
                break;
            case ID:
                comparator = Comparator.comparing(Student::getId);
                break;
            default:
                comparator = Comparator.comparing(Student::getName);
        }
        
        return studentsList.stream()
            .sorted(comparator)
            .collect(Collectors.toList());
    }
    
    // Utility methods
    public int getStudentCount() {
        return studentsList.size();
    }
    
    public List<Student> getAllStudents() {
        return new ArrayList<>(studentsList);
    }
    
    public Set<Student> getHonorRoll() {
        return new HashSet<>(honorRoll);
    }
    
    public Queue<Student> getWaitingList() {
        return new LinkedList<>(waitingList);
    }
    
    // Display methods
    public void displayAllStudents() {
        System.out.println("\n=== All Students ===");
        studentsList.stream()
            .sorted(Comparator.comparing(Student::getName))
            .forEach(student -> System.out.println(student));
        System.out.println("Total: " + studentsList.size());
    }
    
    public void displayStatistics() {
        StudentStatistics stats = getStatistics();
        stats.display();
    }
    
    public void displayStudentsByMajor() {
        System.out.println("\n=== Students by Major ===");
        studentsByCourse.entrySet().stream()
            .sorted(Map.Entry.comparingByKey())
            .forEach(entry -> {
                System.out.println(entry.getKey() + ": " + entry.getValue().size() + " students");
                entry.getValue().stream()
                    .sorted(Comparator.comparing(Student::getName))
                    .forEach(student -> System.out.println("  " + student));
            });
    }
    
    // Inner classes and data structures
    static class Student implements Comparable<Student> {
        private String id;
        private String name;
        private String major;
        private double gpa;
        private List<String> courses;
        private LocalDate enrollmentDate;
        
        public Student(String name, String major, double gpa, List<String> courses) {
            this.name = name;
            this.major = major;
            this.gpa = gpa;
            this.courses = new ArrayList<>(courses);
            this.enrollmentDate = LocalDate.now();
        }
        
        // Getters and setters
        public String getId() { return id; }
        public void setId(String id) { this.id = id; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getMajor() { return major; }
        public void setMajor(String major) { this.major = major; }
        public double getGpa() { return gpa; }
        public void setGpa(double gpa) { this.gpa = gpa; }
        public List<String> getCourses() { return new ArrayList<>(courses); }
        public void setCourses(List<String> courses) { this.courses = new ArrayList<>(courses); }
        public LocalDate getEnrollmentDate() { return enrollmentDate; }
        
        @Override
        public int compareTo(Student other) {
            return Double.compare(other.gpa, this.gpa); // Higher GPA first
        }
        
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Student student = (Student) obj;
            return Objects.equals(id, student.id);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(id);
        }
        
        @Override
        public String toString() {
            return String.format("Student[%s: %s, %s, GPA=%.2f]", 
                               id, name, major, gpa);
        }
    }
    
    static class UpdateInfo {
        String name;
        String major;
        Double gpa;
        List<String> courses;
        
        public UpdateInfo(String name, String major, Double gpa, List<String> courses) {
            this.name = name;
            this.major = major;
            this.gpa = gpa;
            this.courses = courses;
        }
    }
    
    static class StudentStatistics {
        private final int totalStudents;
        private final Map<String, Long> majorCount;
        private final DoubleSummaryStatistics gpaStats;
        private final Map<String, Long> courseCount;
        private final int honorRollSize;
        private final int waitingListSize;
        
        public StudentStatistics(int totalStudents, Map<String, Long> majorCount,
                           DoubleSummaryStatistics gpaStats, Map<String, Long> courseCount,
                           int honorRollSize, int waitingListSize) {
            this.totalStudents = totalStudents;
            this.majorCount = majorCount;
            this.gpaStats = gpaStats;
            this.courseCount = courseCount;
            this.honorRollSize = honorRollSize;
            this.waitingListSize = waitingListSize;
        }
        
        public void display() {
            System.out.println("\n=== Student Statistics ===");
            System.out.println("Total Students: " + totalStudents);
            System.out.println("Honor Roll: " + honorRollSize);
            System.out.println("Waiting List: " + waitingListSize);
            
            System.out.println("\nGPA Statistics:");
            System.out.printf("  Average: %.2f%n", gpaStats.getAverage());
            System.out.printf("  Min: %.2f%n", gpaStats.getMin());
            System.out.printf("  Max: %.2f%n", gpaStats.getMax());
            
            System.out.println("\nStudents by Major:");
            majorCount.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .forEach(entry -> 
                    System.out.printf("  %s: %d students%n", entry.getKey(), entry.getValue()));
            
            System.out.println("\nCourse Enrollment:");
            courseCount.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .limit(10)
                .forEach(entry -> 
                    System.out.printf("  %s: %d enrollments%n", entry.getKey(), entry.getValue()));
            System.out.println("========================\n");
        }
    }
    
    static class CourseAnalysis {
        private final String course;
        private final long enrolled;
        private final Map<String, Long> majorDistribution;
        private final double averageGpa;
        
        public CourseAnalysis(String course, long enrolled, 
                         Map<String, Long> majorDistribution, double averageGpa) {
            this.course = course;
            this.enrolled = enrolled;
            this.majorDistribution = majorDistribution;
            this.averageGpa = averageGpa;
        }
        
        public void display() {
            System.out.println("\n=== Course Analysis: " + course + " ===");
            System.out.println("Total Enrolled: " + enrolled);
            System.out.printf("Average GPA: %.2f%n", averageGpa);
            
            System.out.println("\nMajor Distribution:");
            majorDistribution.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .forEach(entry -> 
                    System.out.printf("  %s: %d students (%.1f%%)%n", 
                                   entry.getKey(), entry.getValue(), 
                                   (entry.getValue() * 100.0 / enrolled)));
            System.out.println("========================\n");
        }
    }
    
    enum SortCriteria {
        NAME, GPA, MAJOR, ID
    }
    
    // Multi-valued map implementation
    static class MultiValuedMap<K, V> {
        private final Map<K, List<V>> map = new ConcurrentHashMap<>();
        
        public void put(K key, V value) {
            map.computeIfAbsent(key, k -> new CopyOnWriteArrayList<>()).add(value);
        }
        
        public List<V> get(K key) {
            return map.getOrDefault(key, Collections.emptyList());
        }
        
        public boolean containsKey(K key) {
            return map.containsKey(key);
        }
    }
    
    // Main method for demonstration
    public static void main(String[] args) {
        System.out.println("=== Student Management System Demo ===\n");
        
        StudentManagementSystem system = new StudentManagementSystem();
        
        // Demonstrate basic operations
        demonstrateBasicOperations(system);
        
        // Demonstrate search and filtering
        demonstrateSearchAndFiltering(system);
        
        // Demonstrate sorting and grouping
        demonstrateSortingAndGrouping(system);
        
        // Demonstrate statistics and analysis
        demonstrateStatisticsAndAnalysis(system);
        
        // Demonstrate advanced features
        demonstrateAdvancedFeatures(system);
        
        System.out.println("Student Management System demonstration completed!");
    }
    
    private static void demonstrateBasicOperations(StudentManagementSystem system) {
        System.out.println("--- Basic Operations ---");
        
        // Add new student
        Student newStudent = new Student("Frank Miller", "Computer Science", 3.6, 
                                       Arrays.asList("CS101", "CS201"));
        system.addStudent(newStudent);
        
        // Update student
        UpdateInfo update = new UpdateInfo("Frank Miller Jr.", null, 3.7, null);
        system.updateStudent(newStudent.getId(), update);
        
        // Display all students
        system.displayAllStudents();
    }
    
    private static void demonstrateSearchAndFiltering(StudentManagementSystem system) {
        System.out.println("--- Search and Filtering ---");
        
        // Search by name
        List<Student> searchResults = system.searchStudentsByName("alice");
        System.out.println("Search results for 'alice': " + searchResults);
        
        // Get students by major
        List<Student> csStudents = system.getStudentsByMajor("Computer Science");
        System.out.println("Computer Science students: " + csStudents.size());
        
        // Get students in GPA range
        List<Student> highGpaStudents = system.getStudentsByGpaRange(3.5, 4.0);
        System.out.println("High GPA students (3.5-4.0): " + highGpaStudents.size());
    }
    
    private static void demonstrateSortingAndGrouping(StudentManagementSystem system) {
        System.out.println("--- Sorting and Grouping ---");
        
        // Sort by different criteria
        System.out.println("Students sorted by GPA:");
        system.getAllStudentsSorted(SortCriteria.GPA)
            .forEach(student -> System.out.println("  " + student));
        
        // Group by performance
        Map<String, List<Student>> byPerformance = system.getStudentsByPerformance();
        System.out.println("\nStudents by performance:");
        byPerformance.forEach((category, students) -> {
            System.out.println(category + ":");
            students.forEach(s -> System.out.println("  " + s));
        });
    }
    
    private static void demonstrateStatisticsAndAnalysis(StudentManagementSystem system) {
        System.out.println("--- Statistics and Analysis ---");
        
        // Display statistics
        system.displayStatistics();
        
        // Course analysis
        CourseAnalysis csAnalysis = system.getCourseAnalysis("CS101");
        csAnalysis.display();
        
        // Display students by major
        system.displayStudentsByMajor();
    }
    
    private static void demonstrateAdvancedFeatures(StudentManagementSystem system) {
        System.out.println("--- Advanced Features ---");
        
        // Get recommendations
        List<Student> recommendations = system.getRecommendations("STU0001");
        System.out.println("Recommendations for STU0001:");
        recommendations.forEach(student -> System.out.println("  " + student));
        
        // Check course prerequisites
        boolean canEnroll = system.canEnrollInCourse("STU0004", "CS301");
        System.out.println("Can STU0004 enroll in CS301: " + canEnroll);
        
        // Add to waiting list
        Student waitingStudent = new Student("Grace Lee", "Physics", 3.8, 
                                           Arrays.asList("PHYS101"));
        system.addToWaitingList(waitingStudent);
        
        // Process waiting list
        system.processWaitingList(20);
        
        // Display honor roll
        System.out.println("\nHonor Roll:");
        system.getHonorRoll().stream()
            .sorted(Comparator.comparing(Student::getGpa).reversed())
            .forEach(student -> System.out.println("  " + student));
    }
}
