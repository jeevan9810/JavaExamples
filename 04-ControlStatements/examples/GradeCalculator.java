/**
 * GradeCalculator - Comprehensive grade calculation system
 * 
 * This program demonstrates:
 * - if-else if-else statements for grade classification
 * - Enhanced for loop for processing multiple grades
 * - Switch statements for letter grade conversion
 * - Break and continue for selective processing
 * - Input validation with control statements
 * - Statistical calculations with loops
 * - Real-world grade processing scenarios
 */

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class GradeCalculator {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== Grade Calculator ===\n");
        
        // Interactive grade calculation
        interactiveGradeCalculator(scanner);
        
        // Batch grade processing
        batchGradeProcessing();
        
        // Grade statistics
        gradeStatistics();
        
        // Grade distribution analysis
        gradeDistributionAnalysis();
        
        // Grade improvement tracker
        gradeImprovementTracker();
        
        scanner.close();
    }
    
    /**
     * Interactive grade calculator with user input
     */
    static void interactiveGradeCalculator(Scanner scanner) {
        System.out.println("1. Interactive Grade Calculator");
        System.out.println("Enter student grades (0-100) or -1 to finish:");
        
        List<Integer> grades = new ArrayList<>();
        
        while (true) {
            System.out.print("Enter grade: ");
            String input = scanner.nextLine().trim();
            
            try {
                int grade = Integer.parseInt(input);
                
                if (grade == -1) {
                    break;
                }
                
                if (grade < 0 || grade > 100) {
                    System.out.println("Invalid grade! Please enter a value between 0 and 100.");
                    continue;
                }
                
                grades.add(grade);
                System.out.println("Grade " + grade + " added.");
                
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
            }
        }
        
        if (grades.isEmpty()) {
            System.out.println("No grades entered.");
            return;
        }
        
        // Calculate and display results
        displayGradeResults(grades);
    }
    
    /**
     * Batch processing of predefined grades
     */
    static void batchGradeProcessing() {
        System.out.println("\n2. Batch Grade Processing");
        
        int[] studentGrades = {85, 92, 78, 95, 88, 73, 91, 67, 84, 89};
        
        System.out.println("Processing grades: " + java.util.Arrays.toString(studentGrades));
        
        displayGradeResults(java.util.Arrays.stream(studentGrades).boxed().toList());
    }
    
    /**
     * Display comprehensive grade results
     */
    static void displayGradeResults(List<Integer> grades) {
        if (grades.isEmpty()) {
            System.out.println("No grades to process.");
            return;
        }
        
        // Calculate statistics
        double average = calculateAverage(grades);
        int highest = findHighest(grades);
        int lowest = findLowest(grades);
        int passCount = countPassingGrades(grades);
        
        // Display basic statistics
        System.out.println("\nGrade Results:");
        System.out.println("Number of grades: " + grades.size());
        System.out.println("Average grade: " + String.format("%.2f", average));
        System.out.println("Highest grade: " + highest);
        System.out.println("Lowest grade: " + lowest);
        System.out.println("Passing grades: " + passCount + "/" + grades.size());
        System.out.println("Pass rate: " + String.format("%.1f%%", (double) passCount / grades.size() * 100));
        
        // Display letter grade for average
        char averageLetterGrade = getLetterGrade(average);
        System.out.println("Average letter grade: " + averageLetterGrade);
        
        // Display individual grades with letter grades
        System.out.println("\nIndividual Grades:");
        for (int i = 0; i < grades.size(); i++) {
            int grade = grades.get(i);
            char letterGrade = getLetterGrade(grade);
            String status = (grade >= 60) ? "PASS" : "FAIL";
            System.out.printf("Grade %d: %d (%c) - %s%n", i + 1, grade, letterGrade, status);
        }
    }
    
    /**
     * Calculate average of grades
     */
    static double calculateAverage(List<Integer> grades) {
        double sum = 0;
        for (int grade : grades) {
            sum += grade;
        }
        return sum / grades.size();
    }
    
    /**
     * Find highest grade
     */
    static int findHighest(List<Integer> grades) {
        int highest = grades.get(0);
        for (int grade : grades) {
            if (grade > highest) {
                highest = grade;
            }
        }
        return highest;
    }
    
    /**
     * Find lowest grade
     */
    static int findLowest(List<Integer> grades) {
        int lowest = grades.get(0);
        for (int grade : grades) {
            if (grade < lowest) {
                lowest = grade;
            }
        }
        return lowest;
    }
    
    /**
     * Count passing grades (60 and above)
     */
    static int countPassingGrades(List<Integer> grades) {
        int count = 0;
        for (int grade : grades) {
            if (grade >= 60) {
                count++;
            }
        }
        return count;
    }
    
    /**
     * Convert numeric grade to letter grade
     */
    static char getLetterGrade(double grade) {
        if (grade >= 90) {
            return 'A';
        } else if (grade >= 80) {
            return 'B';
        } else if (grade >= 70) {
            return 'C';
        } else if (grade >= 60) {
            return 'D';
        } else {
            return 'F';
        }
    }
    
    /**
     * Calculate detailed grade statistics
     */
    static void gradeStatistics() {
        System.out.println("\n3. Grade Statistics");
        
        // Different grade categories
        int[] mathGrades = {85, 92, 78, 88, 95};
        int[] scienceGrades = {90, 87, 82, 79, 93};
        int[] englishGrades = {88, 91, 85, 77, 84};
        
        System.out.println("Subject-wise Statistics:");
        
        // Math statistics
        double mathAvg = calculateAverage(java.util.Arrays.stream(mathGrades).boxed().toList());
        System.out.println("Math - Average: " + String.format("%.2f", mathAvg) + 
                          ", Highest: " + findHighest(java.util.Arrays.stream(mathGrades).boxed().toList()) +
                          ", Lowest: " + findLowest(java.util.Arrays.stream(mathGrades).boxed().toList()));
        
        // Science statistics
        double scienceAvg = calculateAverage(java.util.Arrays.stream(scienceGrades).boxed().toList());
        System.out.println("Science - Average: " + String.format("%.2f", scienceAvg) + 
                          ", Highest: " + findHighest(java.util.Arrays.stream(scienceGrades).boxed().toList()) +
                          ", Lowest: " + findLowest(java.util.Arrays.stream(scienceGrades).boxed().toList()));
        
        // English statistics
        double englishAvg = calculateAverage(java.util.Arrays.stream(englishGrades).boxed().toList());
        System.out.println("English - Average: " + String.format("%.2f", englishAvg) + 
                          ", Highest: " + findHighest(java.util.Arrays.stream(englishGrades).boxed().toList()) +
                          ", Lowest: " + findLowest(java.util.Arrays.stream(englishGrades).boxed().toList()));
        
        // Overall statistics
        int[] allGrades = new int[mathGrades.length + scienceGrades.length + englishGrades.length];
        System.arraycopy(mathGrades, 0, allGrades, 0, mathGrades.length);
        System.arraycopy(scienceGrades, 0, allGrades, mathGrades.length, scienceGrades.length);
        System.arraycopy(englishGrades, 0, allGrades, mathGrades.length + scienceGrades.length, englishGrades.length);
        
        double overallAvg = calculateAverage(java.util.Arrays.stream(allGrades).boxed().toList());
        System.out.println("Overall - Average: " + String.format("%.2f", overallAvg) + 
                          ", Highest: " + findHighest(java.util.Arrays.stream(allGrades).boxed().toList()) +
                          ", Lowest: " + findLowest(java.util.Arrays.stream(allGrades).boxed().toList()));
        
        // Subject-wise letter grades
        System.out.println("\nSubject-wise Letter Grades:");
        System.out.println("Math: " + getLetterGrade(mathAvg));
        System.out.println("Science: " + getLetterGrade(scienceAvg));
        System.out.println("English: " + getLetterGrade(englishAvg));
        System.out.println("Overall: " + getLetterGrade(overallAvg));
    }
    
    /**
     * Analyze grade distribution
     */
    static void gradeDistributionAnalysis() {
        System.out.println("\n4. Grade Distribution Analysis");
        
        int[] allGrades = {85, 92, 78, 95, 88, 73, 91, 67, 84, 89, 76, 82, 94, 87, 81};
        
        // Count grades in each letter category
        int aCount = 0, bCount = 0, cCount = 0, dCount = 0, fCount = 0;
        
        for (int grade : allGrades) {
            switch (getLetterGrade(grade)) {
                case 'A':
                    aCount++;
                    break;
                case 'B':
                    bCount++;
                    break;
                case 'C':
                    cCount++;
                    break;
                case 'D':
                    dCount++;
                    break;
                case 'F':
                    fCount++;
                    break;
            }
        }
        
        int total = allGrades.length;
        
        // Display distribution
        System.out.println("Grade Distribution:");
        System.out.println("A: " + aCount + " (" + String.format("%.1f%%", (double) aCount / total * 100) + ")");
        System.out.println("B: " + bCount + " (" + String.format("%.1f%%", (double) bCount / total * 100) + ")");
        System.out.println("C: " + cCount + " (" + String.format("%.1f%%", (double) cCount / total * 100) + ")");
        System.out.println("D: " + dCount + " (" + String.format("%.1f%%", (double) dCount / total * 100) + ")");
        System.out.println("F: " + fCount + " (" + String.format("%.1f%%", (double) fCount / total * 100) + ")");
        
        // Visual representation
        System.out.println("\nVisual Distribution:");
        printBar("A", aCount, total);
        printBar("B", bCount, total);
        printBar("C", cCount, total);
        printBar("D", dCount, total);
        printBar("F", fCount, total);
        
        // Performance analysis
        System.out.println("\nPerformance Analysis:");
        if (aCount + bCount >= total * 0.8) {
            System.out.println("Excellent performance! 80% or above A/B grades.");
        } else if (aCount + bCount + cCount >= total * 0.8) {
            System.out.println("Good performance! 80% or above passing grades.");
        } else if (aCount + bCount + cCount + dCount >= total * 0.8) {
            System.out.println("Satisfactory performance. 80% or above D grades.");
        } else {
            System.out.println("Needs improvement. Less than 80% passing grades.");
        }
    }
    
    /**
     * Print a bar for visual representation
     */
    static void printBar(String label, int count, int total) {
        int percentage = (int) ((double) count / total * 100);
        System.out.print(label + ": ");
        System.out.print("█".repeat(percentage));
        System.out.println(" " + percentage + "%");
    }
    
    /**
     * Track grade improvement over time
     */
    static void gradeImprovementTracker() {
        System.out.println("\n5. Grade Improvement Tracker");
        
        // Simulate grades over multiple assessments
        int[] assessment1 = {75, 82, 78, 85, 80};
        int[] assessment2 = {78, 85, 82, 88, 83};
        int[] assessment3 = {82, 88, 85, 92, 87};
        int[] assessment4 = {85, 91, 88, 95, 90};
        
        int[][] allAssessments = {assessment1, assessment2, assessment3, assessment4};
        String[] assessmentNames = {"Assessment 1", "Assessment 2", "Assessment 3", "Assessment 4"};
        
        System.out.println("Grade Improvement Tracking:");
        
        for (int i = 0; i < allAssessments.length; i++) {
            double avg = calculateAverage(java.util.Arrays.stream(allAssessments[i]).boxed().toList());
            char grade = getLetterGrade(avg);
            System.out.printf("%s - Average: %.2f (%c)%n", assessmentNames[i], avg, grade);
        }
        
        // Calculate improvement
        System.out.println("\nImprovement Analysis:");
        for (int i = 1; i < allAssessments.length; i++) {
            double prevAvg = calculateAverage(java.util.Arrays.stream(allAssessments[i-1]).boxed().toList());
            double currAvg = calculateAverage(java.util.Arrays.stream(allAssessments[i]).boxed().toList());
            double improvement = currAvg - prevAvg;
            
            if (improvement > 0) {
                System.out.printf("%s to %s: +%.2f (Improved)%n", 
                    assessmentNames[i-1], assessmentNames[i], improvement);
            } else if (improvement < 0) {
                System.out.printf("%s to %s: %.2f (Declined)%n", 
                    assessmentNames[i-1], assessmentNames[i], improvement);
            } else {
                System.out.printf("%s to %s: No change%n", 
                    assessmentNames[i-1], assessmentNames[i]);
            }
        }
        
        // Overall trend
        double firstAvg = calculateAverage(java.util.Arrays.stream(assessment1).boxed().toList());
        double lastAvg = calculateAverage(java.util.Arrays.stream(assessment4).boxed().toList());
        double totalImprovement = lastAvg - firstAvg;
        
        System.out.println("\nOverall Trend:");
        if (totalImprovement > 0) {
            System.out.printf("Overall improvement: +%.2f points%n", totalImprovement);
        } else if (totalImprovement < 0) {
            System.out.printf("Overall decline: %.2f points%n", Math.abs(totalImprovement));
        } else {
            System.out.println("Overall: No change");
        }
        
        // Student-by-student analysis
        System.out.println("\nStudent-by-Subject Analysis:");
        String[] subjects = {"Math", "Science", "English"};
        int[][] subjectGrades = {assessment1, assessment2, assessment3, assessment4};
        
        for (int subj = 0; subj < subjects.length; subj++) {
            System.out.print(subjects[subj] + ": ");
            for (int i = 0; i < subjectGrades.length; i++) {
                System.out.print(subjectGrades[i][subj] + " ");
            }
            System.out.println();
        }
    }
    
    /**
     * Additional utility method for grade validation
     */
    static boolean isValidGrade(int grade) {
        return grade >= 0 && grade <= 100;
    }
    
    /**
     * Method to provide grade recommendations
     */
    static String getGradeRecommendation(int grade) {
        if (grade >= 90) {
            return "Excellent work! Keep it up!";
        } else if (grade >= 80) {
            return "Good job! Room for improvement.";
        } else if (grade >= 70) {
            return "Satisfactory. Consider studying more.";
        } else if (grade >= 60) {
            return "Passing. Additional help recommended.";
        } else {
            return "Failing. Please seek additional support.";
        }
    }
}
