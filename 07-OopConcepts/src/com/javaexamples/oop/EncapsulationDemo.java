/**
 * EncapsulationDemo - Demonstrates encapsulation concepts in Java
 * 
 * This program demonstrates:
 * - Private fields and public methods
 * - Data hiding and information hiding
 * - Getter and setter methods
 * - Validation in setters
 * - Immutable classes
 * - JavaBeans conventions
 * - Access control
 */

// Well-encapsulated class following JavaBeans conventions
class BankAccount {
    // Private fields - data hiding
    private String accountNumber;
    private String accountHolderName;
    private double balance;
    private String accountType;
    private boolean isActive;
    private final double MINIMUM_BALANCE = 100.0;
    private static final String BANK_NAME = "National Bank";
    
    // Public constructor
    public BankAccount(String accountNumber, String accountHolderName, 
                      String accountType, double initialDeposit) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.accountType = accountType;
        this.balance = initialDeposit;
        this.isActive = true;
        
        System.out.println("Account created for " + accountHolderName);
    }
    
    // Public getter methods - controlled access
    public String getAccountNumber() {
        return accountNumber;
    }
    
    public String getAccountHolderName() {
        return accountHolderName;
    }
    
    public double getBalance() {
        return balance;
    }
    
    public String getAccountType() {
        return accountType;
    }
    
    public boolean isActive() {
        return isActive;
    }
    
    public double getMinimumBalance() {
        return MINIMUM_BALANCE;
    }
    
    public static String getBankName() {
        return BANK_NAME;
    }
    
    // Public setter methods with validation
    public void setAccountHolderName(String newName) {
        if (newName != null && !newName.trim().isEmpty() && newName.length() >= 2) {
            this.accountHolderName = newName.trim();
            System.out.println("Account holder name updated to: " + newName);
        } else {
            System.out.println("Invalid name: Name must be at least 2 characters long");
        }
    }
    
    public void setAccountType(String newType) {
        String validTypes[] = {"Savings", "Current", "Fixed Deposit"};
        for (String type : validTypes) {
            if (type.equalsIgnoreCase(newType)) {
                this.accountType = type;
                System.out.println("Account type updated to: " + type);
                return;
            }
        }
        System.out.println("Invalid account type. Valid types: Savings, Current, Fixed Deposit");
    }
    
    // Business logic methods
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: $" + amount + ". New balance: $" + balance);
        } else {
            System.out.println("Invalid deposit amount: Amount must be positive");
        }
    }
    
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount: Amount must be positive");
            return false;
        }
        
        if (balance - amount < MINIMUM_BALANCE) {
            System.out.println("Insufficient funds: Minimum balance of $" + 
                              MINIMUM_BALANCE + " must be maintained");
            return false;
        }
        
        balance -= amount;
        System.out.println("Withdrew: $" + amount + ". New balance: $" + balance);
        return true;
    }
    
    public void activateAccount() {
        if (!isActive) {
            isActive = true;
            System.out.println("Account activated");
        } else {
            System.out.println("Account is already active");
        }
    }
    
    public void deactivateAccount() {
        if (isActive && balance == 0) {
            isActive = false;
            System.out.println("Account deactivated");
        } else if (balance > 0) {
            System.out.println("Cannot deactivate account: Balance must be zero");
        } else {
            System.out.println("Account is already inactive");
        }
    }
    
    // Utility methods
    public void displayAccountInfo() {
        System.out.println("\n=== Account Information ===");
        System.out.println("Bank: " + BANK_NAME);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Account Type: " + accountType);
        System.out.println("Balance: $" + String.format("%.2f", balance));
        System.out.println("Status: " + (isActive ? "Active" : "Inactive"));
        System.out.println("Minimum Balance: $" + MINIMUM_BALANCE);
        System.out.println("========================\n");
    }
    
    public boolean isEligibleForLoan() {
        return isActive && balance >= MINIMUM_BALANCE * 10;
    }
    
    public double calculateMonthlyInterest() {
        if (!isActive) return 0;
        
        double interestRate = 0;
        switch (accountType) {
            case "Savings":
                interestRate = 0.04; // 4%
                break;
            case "Current":
                interestRate = 0.02; // 2%
                break;
            case "Fixed Deposit":
                interestRate = 0.08; // 8%
                break;
        }
        
        return balance * interestRate / 12;
    }
    
    @Override
    public String toString() {
        return String.format("BankAccount[Account: %s, Holder: %s, Type: %s, Balance: $%.2f, Status: %s]",
                           accountNumber, accountHolderName, accountType, balance, 
                           isActive ? "Active" : "Inactive");
    }
}

// Immutable class example
final class ImmutablePerson {
    private final String name;
    private final int age;
    private final String email;
    
    public ImmutablePerson(String name, int age, String email) {
        this.name = name;
        this.age = age;
        this.email = email;
    }
    
    // Only getters, no setters
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getEmail() { return email; }
    
    // Methods that return new instances instead of modifying state
    public ImmutablePerson withName(String newName) {
        return new ImmutablePerson(newName, this.age, this.email);
    }
    
    public ImmutablePerson withAge(int newAge) {
        return new ImmutablePerson(this.name, newAge, this.email);
    }
    
    public ImmutablePerson withEmail(String newEmail) {
        return new ImmutablePerson(this.name, this.age, newEmail);
    }
    
    @Override
    public String toString() {
        return String.format("ImmutablePerson{name='%s', age=%d, email='%s'}", 
                           name, age, email);
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        ImmutablePerson that = (ImmutablePerson) obj;
        return age == that.age && 
               name.equals(that.name) && 
               email.equals(that.email);
    }
    
    @Override
    public int hashCode() {
        return name.hashCode() + age + email.hashCode();
    }
}

// Class with controlled access
class Employee {
    private int employeeId;
    private String name;
    private double salary;
    private String department;
    private boolean isActive;
    
    // Package-private constructor
    Employee(int employeeId, String name, double salary, String department) {
        this.employeeId = employeeId;
        this.name = name;
        this.salary = salary;
        this.department = department;
        this.isActive = true;
    }
    
    // Public factory method
    public static Employee createEmployee(int employeeId, String name, 
                                        double salary, String department) {
        // Validation in factory method
        if (employeeId <= 0) {
            throw new IllegalArgumentException("Employee ID must be positive");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Employee name cannot be empty");
        }
        if (salary < 0) {
            throw new IllegalArgumentException("Salary cannot be negative");
        }
        
        return new Employee(employeeId, name, salary, department);
    }
    
    // Controlled access methods
    public int getEmployeeId() { return employeeId; }
    
    public String getName() { return name; }
    
    public double getSalary() { return salary; }
    
    public String getDepartment() { return department; }
    
    public boolean isActive() { return isActive; }
    
    // Only HR can modify salary (simulated with password)
    public boolean updateSalary(double newSalary, String authPassword) {
        if (!"hr123".equals(authPassword)) {
            System.out.println("Unauthorized: Only HR can update salary");
            return false;
        }
        
        if (newSalary < 0) {
            System.out.println("Invalid salary: Salary cannot be negative");
            return false;
        }
        
        this.salary = newSalary;
        System.out.println("Salary updated for " + name + ": $" + salary);
        return true;
    }
    
    // Manager can transfer employees
    public boolean transferToDepartment(String newDepartment, String managerAuth) {
        if (!"manager456".equals(managerAuth)) {
            System.out.println("Unauthorized: Only managers can transfer employees");
            return false;
        }
        
        this.department = newDepartment;
        System.out.println(name + " transferred to " + newDepartment + " department");
        return true;
    }
    
    // Employee can resign
    public void resign() {
        this.isActive = false;
        System.out.println(name + " has resigned from the company");
    }
    
    @Override
    public String toString() {
        return String.format("Employee[ID: %d, Name: %s, Dept: %s, Salary: $%.2f, Status: %s]",
                           employeeId, name, department, salary, 
                           isActive ? "Active" : "Inactive");
    }
}

public class EncapsulationDemo {
    
    public static void main(String[] args) {
        System.out.println("=== Encapsulation Demonstration ===\n");
        
        // Bank Account demonstration
        System.out.println("--- Bank Account Encapsulation ---");
        BankAccount account = new BankAccount("123456789", "John Doe", 
                                             "Savings", 1000.0);
        
        account.displayAccountInfo();
        
        // Valid operations
        account.deposit(500.0);
        account.withdraw(200.0);
        
        // Try invalid operations
        account.deposit(-100.0);
        account.withdraw(1500.0); // Should fail due to minimum balance
        
        // Update account holder name
        account.setAccountHolderName("John Smith");
        account.setAccountHolderName("J"); // Should fail
        
        // Update account type
        account.setAccountType("Current");
        account.setAccountType("Invalid"); // Should fail
        
        // Account operations
        System.out.println("Eligible for loan: " + account.isEligibleForLoan());
        System.out.println("Monthly interest: $" + String.format("%.2f", account.calculateMonthlyInterest()));
        
        account.deposit(5000.0); // Make eligible for loan
        System.out.println("Eligible for loan: " + account.isEligibleForLoan());
        
        account.displayAccountInfo();
        
        // Immutable class demonstration
        System.out.println("\n--- Immutable Class Demonstration ---");
        ImmutablePerson person1 = new ImmutablePerson("Alice Johnson", 30, "alice@email.com");
        ImmutablePerson person2 = person1.withAge(31).withEmail("alice.new@email.com");
        
        System.out.println("Original person: " + person1);
        System.out.println("Modified person: " + person2);
        System.out.println("Same object? " + (person1 == person2));
        
        // Employee demonstration
        System.out.println("\n--- Employee Encapsulation ---");
        try {
            Employee emp1 = Employee.createEmployee(1001, "Bob Wilson", 60000.0, "IT");
            Employee emp2 = Employee.createEmployee(1002, "Sarah Davis", 75000.0, "Finance");
            
            System.out.println(emp1);
            System.out.println(emp2);
            
            // Try unauthorized salary update
            emp1.updateSalary(65000.0, "wrongpassword");
            
            // Authorized salary update
            emp1.updateSalary(65000.0, "hr123");
            
            // Try unauthorized transfer
            emp2.transferToDepartment("HR", "wrongpassword");
            
            // Authorized transfer
            emp2.transferToDepartment("HR", "manager456");
            
            // Employee resignation
            emp1.resign();
            
            System.out.println(emp1);
            System.out.println(emp2);
            
        } catch (IllegalArgumentException e) {
            System.out.println("Error creating employee: " + e.getMessage());
        }
        
        // Try creating invalid employee
        try {
            Employee invalidEmp = Employee.createEmployee(-1, "", -1000.0, "Invalid");
        } catch (IllegalArgumentException e) {
            System.out.println("Expected error: " + e.getMessage());
        }
        
        // Demonstrate information hiding
        System.out.println("\n--- Information Hiding Benefits ---");
        System.out.println("Bank name: " + BankAccount.getBankName());
        System.out.println("Account details are hidden and can only be accessed through methods");
        System.out.println("Data validation ensures data integrity");
        System.out.println("Implementation can change without affecting client code");
    }
}
