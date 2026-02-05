/**
 * ClassAndObject - Demonstrates basic class and object concepts in Java
 * 
 * This program demonstrates:
 * - Class definition and object creation
 * - Instance variables and methods
 * - Constructors
 * - this keyword usage
 * - Object initialization
 * - Method overloading
 * - Static vs instance members
 */

public class ClassAndObject {
    
    // Instance variables
    private String name;
    private int age;
    private double salary;
    
    // Static variable (class variable)
    private static int employeeCount = 0;
    private static final String COMPANY_NAME = "Tech Corp";
    
    // Default constructor
    public ClassAndObject() {
        this("Unknown", 0, 0.0);
    }
    
    // Parameterized constructor
    public ClassAndObject(String name, int age, double salary) {
        this.name = name;
        this.age = age;
        this.salary = salary;
        employeeCount++;
        System.out.println("Employee created: " + name);
    }
    
    // Copy constructor
    public ClassAndObject(ClassAndObject other) {
        this.name = other.name;
        this.age = other.age;
        this.salary = other.salary;
        employeeCount++;
        System.out.println("Employee copied: " + name);
    }
    
    // Instance methods
    public void displayDetails() {
        System.out.println("Employee Details:");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Salary: $" + salary);
        System.out.println("Company: " + COMPANY_NAME);
    }
    
    public void work() {
        System.out.println(name + " is working...");
    }
    
    public void takeBreak() {
        System.out.println(name + " is taking a break.");
    }
    
    // Getter methods
    public String getName() {
        return name;
    }
    
    public int getAge() {
        return age;
    }
    
    public double getSalary() {
        return salary;
    }
    
    // Setter methods
    public void setName(String name) {
        this.name = name;
    }
    
    public void setAge(int age) {
        if (age > 0) {
            this.age = age;
        }
    }
    
    public void setSalary(double salary) {
        if (salary >= 0) {
            this.salary = salary;
        }
    }
    
    // Method overloading
    public void updateInfo(String name) {
        this.name = name;
    }
    
    public void updateInfo(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    public void updateInfo(String name, int age, double salary) {
        this.name = name;
        this.age = age;
        this.salary = salary;
    }
    
    // Static methods
    public static int getEmployeeCount() {
        return employeeCount;
    }
    
    public static String getCompanyName() {
        return COMPANY_NAME;
    }
    
    public static void displayCompanyInfo() {
        System.out.println("Company: " + COMPANY_NAME);
        System.out.println("Total Employees: " + employeeCount);
    }
    
    // Utility methods
    public void giveRaise(double percentage) {
        if (percentage > 0) {
            salary = salary * (1 + percentage / 100);
            System.out.println(name + "'s new salary: $" + salary);
        }
    }
    
    public boolean isEligibleForRetirement() {
        return age >= 60;
    }
    
    @Override
    public String toString() {
        return "Employee{name='" + name + "', age=" + age + ", salary=" + salary + "}";
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        ClassAndObject that = (ClassAndObject) obj;
        return age == that.age && 
               Double.compare(that.salary, salary) == 0 && 
               name.equals(that.name);
    }
    
    @Override
    public int hashCode() {
        return name.hashCode() + age + (int) salary;
    }
    
    // Main method for demonstration
    public static void main(String[] args) {
        System.out.println("=== Class and Object Demonstration ===\n");
        
        // Display company info
        ClassAndObject.displayCompanyInfo();
        
        // Create objects using different constructors
        ClassAndObject emp1 = new ClassAndObject(); // Default constructor
        ClassAndObject emp2 = new ClassAndObject("John Doe", 30, 50000.0);
        ClassAndObject emp3 = new ClassAndObject("Jane Smith", 25, 60000.0);
        
        // Create object using copy constructor
        ClassAndObject emp4 = new ClassAndObject(emp2);
        
        System.out.println("\n--- Employee Details ---");
        emp1.displayDetails();
        emp2.displayDetails();
        emp3.displayDetails();
        emp4.displayDetails();
        
        System.out.println("\n--- Method Demonstrations ---");
        emp2.work();
        emp3.takeBreak();
        
        // Demonstrate method overloading
        System.out.println("\n--- Method Overloading ---");
        emp1.updateInfo("Alice Johnson");
        emp1.updateInfo("Bob Wilson", 35);
        emp1.updateInfo("Charlie Brown", 40, 70000.0);
        
        emp1.displayDetails();
        
        // Demonstrate utility methods
        System.out.println("\n--- Utility Methods ---");
        emp2.giveRaise(10);
        System.out.println(emp2.getName() + " eligible for retirement: " + 
                          emp2.isEligibleForRetirement());
        
        // Demonstrate static methods
        System.out.println("\n--- Static Methods ---");
        System.out.println("Total employees: " + ClassAndObject.getEmployeeCount());
        System.out.println("Company name: " + ClassAndObject.getCompanyName());
        
        // Demonstrate toString and equals
        System.out.println("\n--- toString and equals ---");
        System.out.println("emp2: " + emp2.toString());
        System.out.println("emp4: " + emp4.toString());
        System.out.println("emp2 equals emp4: " + emp2.equals(emp4));
        
        // Final company info
        System.out.println("\n--- Final Company Info ---");
        ClassAndObject.displayCompanyInfo();
    }
}
