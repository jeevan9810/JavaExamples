/**
 * BankingSystem - Comprehensive banking system demonstrating OOP principles
 * 
 * This program demonstrates:
 * - Encapsulation with proper data hiding
 * - Inheritance with account hierarchies
 * - Polymorphism with different account types
 * - Abstraction with abstract classes and interfaces
 * - Composition with customer-bank relationships
 * - Design patterns (Factory, Strategy)
 * - Exception handling
 * - Input validation
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Abstract base class for all accounts
abstract class Account {
    protected String accountNumber;
    protected String accountHolderName;
    protected double balance;
    protected boolean isActive;
    protected static final double MINIMUM_BALANCE = 100.0;
    
    public Account(String accountNumber, String accountHolderName, double initialDeposit) {
        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Account number cannot be empty");
        }
        if (accountHolderName == null || accountHolderName.trim().isEmpty()) {
            throw new IllegalArgumentException("Account holder name cannot be empty");
        }
        if (initialDeposit < MINIMUM_BALANCE) {
            throw new IllegalArgumentException("Initial deposit must be at least $" + MINIMUM_BALANCE);
        }
        
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = initialDeposit;
        this.isActive = true;
        
        System.out.println("Account created: " + accountNumber + " for " + accountHolderName);
    }
    
    // Abstract methods - must be implemented by subclasses
    public abstract String getAccountType();
    public abstract double calculateInterest();
    public abstract void applyMonthlyFees();
    
    // Concrete methods - common to all accounts
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid deposit amount: Amount must be positive");
            return;
        }
        
        balance += amount;
        System.out.println("Deposited: $" + String.format("%.2f", amount) + 
                          ". New balance: $" + String.format("%.2f", balance));
    }
    
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount: Amount must be positive");
            return false;
        }
        
        if (!isActive) {
            System.out.println("Cannot withdraw: Account is inactive");
            return false;
        }
        
        if (balance - amount < MINIMUM_BALANCE) {
            System.out.println("Insufficient funds: Minimum balance of $" + 
                              MINIMUM_BALANCE + " must be maintained");
            return false;
        }
        
        balance -= amount;
        System.out.println("Withdrew: $" + String.format("%.2f", amount) + 
                          ". New balance: $" + String.format("%.2f", balance));
        return true;
    }
    
    public void displayAccountInfo() {
        System.out.println("\n=== Account Information ===");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Account Type: " + getAccountType());
        System.out.println("Balance: $" + String.format("%.2f", balance));
        System.out.println("Status: " + (isActive ? "Active" : "Inactive"));
        System.out.println("Interest Rate: " + (getInterestRate() * 100) + "%");
        System.out.println("========================\n");
    }
    
    // Hook method for subclasses to override
    protected double getInterestRate() {
        return 0.02; // Default 2%
    }
    
    // Getters and setters with validation
    public String getAccountNumber() { return accountNumber; }
    
    public String getAccountHolderName() { return accountHolderName; }
    
    public double getBalance() { return balance; }
    
    public boolean isActive() { return isActive; }
    
    public void setAccountHolderName(String newName) {
        if (newName != null && !newName.trim().isEmpty()) {
            this.accountHolderName = newName.trim();
            System.out.println("Account holder name updated to: " + newName);
        }
    }
    
    public void activateAccount() {
        if (!isActive) {
            isActive = true;
            System.out.println("Account " + accountNumber + " activated");
        } else {
            System.out.println("Account is already active");
        }
    }
    
    public void deactivateAccount() {
        if (isActive && balance == MINIMUM_BALANCE) {
            isActive = false;
            System.out.println("Account " + accountNumber + " deactivated");
        } else if (balance > MINIMUM_BALANCE) {
            System.out.println("Cannot deactivate account: Balance must be minimum balance");
        } else {
            System.out.println("Account is already inactive");
        }
    }
    
    @Override
    public String toString() {
        return String.format("Account[%s, %s, %s, $%.2f, %s]",
                           accountNumber, accountHolderName, getAccountType(),
                           balance, isActive ? "Active" : "Inactive");
    }
}

// Concrete account types
class SavingsAccount extends Account {
    private double interestRate;
    private boolean hasOverdraftProtection;
    
    public SavingsAccount(String accountNumber, String accountHolderName, 
                         double initialDeposit, double interestRate) {
        super(accountNumber, accountHolderName, initialDeposit);
        this.interestRate = interestRate;
        this.hasOverdraftProtection = false;
    }
    
    @Override
    public String getAccountType() {
        return "Savings";
    }
    
    @Override
    public double calculateInterest() {
        return balance * interestRate / 12; // Monthly interest
    }
    
    @Override
    public void applyMonthlyFees() {
        // Savings accounts typically have no monthly fees
        System.out.println("No monthly fees for savings account");
    }
    
    @Override
    protected double getInterestRate() {
        return interestRate;
    }
    
    public void enableOverdraftProtection() {
        hasOverdraftProtection = true;
        System.out.println("Overdraft protection enabled");
    }
    
    public boolean hasOverdraftProtection() {
        return hasOverdraftProtection;
    }
    
    @Override
    public boolean withdraw(double amount) {
        if (hasOverdraftProtection) {
            if (amount <= 0) {
                System.out.println("Invalid withdrawal amount: Amount must be positive");
                return false;
            }
            
            if (!isActive) {
                System.out.println("Cannot withdraw: Account is inactive");
                return false;
            }
            
            balance -= amount;
            System.out.println("Withdrew: $" + String.format("%.2f", amount) + 
                              " (with overdraft protection). New balance: $" + 
                              String.format("%.2f", balance));
            return true;
        } else {
            return super.withdraw(amount);
        }
    }
}

class CurrentAccount extends Account {
    private double overdraftLimit;
    private double monthlyFee;
    private int transactionLimit;
    private int currentTransactions;
    
    public CurrentAccount(String accountNumber, String accountHolderName, 
                          double initialDeposit, double overdraftLimit, double monthlyFee) {
        super(accountNumber, accountHolderName, initialDeposit);
        this.overdraftLimit = overdraftLimit;
        this.monthlyFee = monthlyFee;
        this.transactionLimit = 50;
        this.currentTransactions = 0;
    }
    
    @Override
    public String getAccountType() {
        return "Current";
    }
    
    @Override
    public double calculateInterest() {
        return 0; // Current accounts typically don't earn interest
    }
    
    @Override
    public void applyMonthlyFees() {
        if (isActive) {
            balance -= monthlyFee;
            System.out.println("Monthly fee of $" + String.format("%.2f", monthlyFee) + 
                              " applied. New balance: $" + String.format("%.2f", balance));
        }
    }
    
    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount: Amount must be positive");
            return false;
        }
        
        if (!isActive) {
            System.out.println("Cannot withdraw: Account is inactive");
            return false;
        }
        
        if (currentTransactions >= transactionLimit) {
            System.out.println("Transaction limit exceeded for this month");
            return false;
        }
        
        if (balance - amount < -overdraftLimit) {
            System.out.println("Overdraft limit exceeded");
            return false;
        }
        
        balance -= amount;
        currentTransactions++;
        System.out.println("Withdrew: $" + String.format("%.2f", amount) + 
                          ". New balance: $" + String.format("%.2f", balance) + 
                          " (Transactions this month: " + currentTransactions + "/" + transactionLimit + ")");
        return true;
    }
    
    public void resetMonthlyTransactions() {
        currentTransactions = 0;
        System.out.println("Monthly transaction count reset");
    }
    
    // Getters
    public double getOverdraftLimit() { return overdraftLimit; }
    public double getMonthlyFee() { return monthlyFee; }
    public int getTransactionLimit() { return transactionLimit; }
    public int getCurrentTransactions() { return currentTransactions; }
}

class FixedDepositAccount extends Account {
    private int termMonths;
    private double fixedInterestRate;
    private boolean matured;
    
    public FixedDepositAccount(String accountNumber, String accountHolderName, 
                              double initialDeposit, int termMonths, double fixedInterestRate) {
        super(accountNumber, accountHolderName, initialDeposit);
        this.termMonths = termMonths;
        this.fixedInterestRate = fixedInterestRate;
        this.matured = false;
    }
    
    @Override
    public String getAccountType() {
        return "Fixed Deposit";
    }
    
    @Override
    public double calculateInterest() {
        if (!matured) {
            return balance * fixedInterestRate / 12; // Monthly interest
        }
        return 0;
    }
    
    @Override
    public void applyMonthlyFees() {
        // Fixed deposits have no monthly fees
        System.out.println("No monthly fees for fixed deposit account");
    }
    
    @Override
    protected double getInterestRate() {
        return fixedInterestRate;
    }
    
    @Override
    public boolean withdraw(double amount) {
        if (!matured) {
            System.out.println("Cannot withdraw: Fixed deposit has not matured yet");
            return false;
        }
        return super.withdraw(amount);
    }
    
    @Override
    public void deposit(double amount) {
        if (!matured) {
            System.out.println("Cannot deposit: Fixed deposit has not matured yet");
            return;
        }
        super.deposit(amount);
    }
    
    public void matureAccount() {
        matured = true;
        System.out.println("Fixed deposit account " + accountNumber + " has matured");
    }
    
    public boolean isMatured() { return matured; }
    public int getTermMonths() { return termMonths; }
}

// Customer class demonstrating composition
class Customer {
    private String customerId;
    private String name;
    private String email;
    private String phone;
    private List<Account> accounts;
    
    public Customer(String customerId, String name, String email, String phone) {
        this.customerId = customerId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.accounts = new ArrayList<>();
        
        System.out.println("Customer created: " + name + " (ID: " + customerId + ")");
    }
    
    public void addAccount(Account account) {
        accounts.add(account);
        System.out.println("Account " + account.getAccountNumber() + 
                          " added to customer " + name);
    }
    
    public void removeAccount(String accountNumber) {
        accounts.removeIf(account -> account.getAccountNumber().equals(accountNumber));
        System.out.println("Account " + accountNumber + 
                          " removed from customer " + name);
    }
    
    public Account findAccount(String accountNumber) {
        for (Account account : accounts) {
            if (account.getAccountNumber().equals(accountNumber)) {
                return account;
            }
        }
        return null;
    }
    
    public void displayAllAccounts() {
        System.out.println("\n=== " + name + "'s Accounts ===");
        if (accounts.isEmpty()) {
            System.out.println("No accounts found");
        } else {
            for (Account account : accounts) {
                account.displayAccountInfo();
            }
        }
        System.out.println("========================\n");
    }
    
    public double getTotalBalance() {
        return accounts.stream().mapToDouble(Account::getBalance).sum();
    }
    
    // Getters and setters
    public String getCustomerId() { return customerId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public List<Account> getAccounts() { return new ArrayList<>(accounts); }
    
    public void setEmail(String email) { this.email = email; }
    public void setPhone(String phone) { this.phone = phone; }
    
    @Override
    public String toString() {
        return String.format("Customer[ID: %s, Name: %s, Email: %s, Phone: %s, Accounts: %d]",
                           customerId, name, email, phone, accounts.size());
    }
}

// Factory pattern for account creation
class AccountFactory {
    public static Account createAccount(String type, String accountNumber, 
                                      String accountHolderName, double initialDeposit) {
        switch (type.toLowerCase()) {
            case "savings":
                return new SavingsAccount(accountNumber, accountHolderName, 
                                        initialDeposit, 0.04); // 4% interest
            case "current":
                return new CurrentAccount(accountNumber, accountHolderName, 
                                        initialDeposit, 1000.0, 10.0); // $1000 overdraft, $10 monthly fee
            case "fixed":
                return new FixedDepositAccount(accountNumber, accountHolderName, 
                                             initialDeposit, 12, 0.06); // 12 months, 6% interest
            default:
                throw new IllegalArgumentException("Unknown account type: " + type);
        }
    }
}

// Banking system main class
public class BankingSystem {
    private static Scanner scanner = new Scanner(System.in);
    private static List<Customer> customers = new ArrayList<>();
    private static List<Account> allAccounts = new ArrayList<>();
    
    public static void main(String[] args) {
        System.out.println("=== Comprehensive Banking System ===\n");
        
        boolean running = true;
        while (running) {
            showMainMenu();
            
            try {
                int choice = getIntInput("Enter your choice: ");
                
                switch (choice) {
                    case 1:
                        createCustomer();
                        break;
                    case 2:
                        createAccount();
                        break;
                    case 3:
                        performTransaction();
                        break;
                    case 4:
                        displayCustomerInfo();
                        break;
                    case 5:
                        displayAllAccounts();
                        break;
                    case 6:
                        applyMonthlyProcessing();
                        break;
                    case 7:
                        demonstratePolymorphism();
                        break;
                    case 8:
                        demonstrateEncapsulation();
                        break;
                    case 0:
                        running = false;
                        System.out.println("Thank you for using Banking System!");
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
            
            System.out.println("\nPress Enter to continue...");
            scanner.nextLine();
        }
        
        scanner.close();
    }
    
    private static void showMainMenu() {
        System.out.println("\n--- Banking System Menu ---");
        System.out.println("1. Create Customer");
        System.out.println("2. Create Account");
        System.out.println("3. Perform Transaction");
        System.out.println("4. Display Customer Information");
        System.out.println("5. Display All Accounts");
        System.out.println("6. Apply Monthly Processing");
        System.out.println("7. Demonstrate Polymorphism");
        System.out.println("8. Demonstrate Encapsulation");
        System.out.println("0. Exit");
        System.out.print("Your choice: ");
    }
    
    private static void createCustomer() {
        System.out.println("\n--- Create New Customer ---");
        
        System.out.print("Enter Customer ID: ");
        String customerId = scanner.nextLine();
        
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter Email: ");
        String email = scanner.nextLine();
        
        System.out.print("Enter Phone: ");
        String phone = scanner.nextLine();
        
        Customer customer = new Customer(customerId, name, email, phone);
        customers.add(customer);
        
        System.out.println("Customer created successfully!");
    }
    
    private static void createAccount() {
        System.out.println("\n--- Create New Account ---");
        
        if (customers.isEmpty()) {
            System.out.println("No customers found. Please create a customer first.");
            return;
        }
        
        // Select customer
        System.out.println("Available Customers:");
        for (int i = 0; i < customers.size(); i++) {
            System.out.println((i + 1) + ". " + customers.get(i).getName());
        }
        
        int customerIndex = getIntInput("Select customer (number): ") - 1;
        if (customerIndex < 0 || customerIndex >= customers.size()) {
            System.out.println("Invalid customer selection");
            return;
        }
        
        Customer customer = customers.get(customerIndex);
        
        System.out.print("Enter Account Number: ");
        String accountNumber = scanner.nextLine();
        
        System.out.print("Enter Initial Deposit ($): ");
        double initialDeposit = getDoubleInput();
        
        System.out.println("Account Types:");
        System.out.println("1. Savings");
        System.out.println("2. Current");
        System.out.println("3. Fixed Deposit");
        
        int accountTypeChoice = getIntInput("Select account type (number): ");
        String accountType;
        switch (accountTypeChoice) {
            case 1: accountType = "savings"; break;
            case 2: accountType = "current"; break;
            case 3: accountType = "fixed"; break;
            default:
                System.out.println("Invalid choice. Defaulting to Savings.");
                accountType = "savings";
        }
        
        try {
            Account account = AccountFactory.createAccount(accountType, accountNumber, 
                                                         customer.getName(), initialDeposit);
            customer.addAccount(account);
            allAccounts.add(account);
            
            System.out.println("Account created successfully!");
            account.displayAccountInfo();
        } catch (IllegalArgumentException e) {
            System.out.println("Failed to create account: " + e.getMessage());
        }
    }
    
    private static void performTransaction() {
        System.out.println("\n--- Perform Transaction ---");
        
        System.out.print("Enter Account Number: ");
        String accountNumber = scanner.nextLine();
        
        Account account = findAccount(accountNumber);
        if (account == null) {
            System.out.println("Account not found");
            return;
        }
        
        System.out.println("Transaction Types:");
        System.out.println("1. Deposit");
        System.out.println("2. Withdraw");
        System.out.println("3. Check Balance");
        
        int transactionType = getIntInput("Select transaction type (number): ");
        
        switch (transactionType) {
            case 1:
                System.out.print("Enter deposit amount: $");
                double depositAmount = getDoubleInput();
                account.deposit(depositAmount);
                break;
            case 2:
                System.out.print("Enter withdrawal amount: $");
                double withdrawAmount = getDoubleInput();
                account.withdraw(withdrawAmount);
                break;
            case 3:
                System.out.println("Current balance: $" + 
                                  String.format("%.2f", account.getBalance()));
                break;
            default:
                System.out.println("Invalid transaction type");
        }
    }
    
    private static void displayCustomerInfo() {
        System.out.println("\n--- Customer Information ---");
        
        if (customers.isEmpty()) {
            System.out.println("No customers found");
            return;
        }
        
        System.out.println("Available Customers:");
        for (int i = 0; i < customers.size(); i++) {
            System.out.println((i + 1) + ". " + customers.get(i).getName());
        }
        
        int customerIndex = getIntInput("Select customer (number): ") - 1;
        if (customerIndex < 0 || customerIndex >= customers.size()) {
            System.out.println("Invalid customer selection");
            return;
        }
        
        Customer customer = customers.get(customerIndex);
        System.out.println(customer);
        customer.displayAllAccounts();
        System.out.println("Total Balance: $" + String.format("%.2f", customer.getTotalBalance()));
    }
    
    private static void displayAllAccounts() {
        System.out.println("\n--- All Accounts ---");
        
        if (allAccounts.isEmpty()) {
            System.out.println("No accounts found");
            return;
        }
        
        for (Account account : allAccounts) {
            account.displayAccountInfo();
        }
    }
    
    private static void applyMonthlyProcessing() {
        System.out.println("\n--- Monthly Processing ---");
        
        for (Account account : allAccounts) {
            System.out.println("\nProcessing account: " + account.getAccountNumber());
            
            // Calculate and apply interest
            double interest = account.calculateInterest();
            if (interest > 0) {
                account.deposit(interest);
                System.out.println("Interest applied: $" + String.format("%.2f", interest));
            }
            
            // Apply monthly fees
            account.applyMonthlyFees();
            
            // Special handling for current accounts
            if (account instanceof CurrentAccount) {
                CurrentAccount currentAccount = (CurrentAccount) account;
                currentAccount.resetMonthlyTransactions();
            }
        }
        
        System.out.println("\nMonthly processing completed for all accounts");
    }
    
    private static void demonstratePolymorphism() {
        System.out.println("\n--- Polymorphism Demonstration ---");
        
        if (allAccounts.isEmpty()) {
            System.out.println("No accounts available for demonstration");
            return;
        }
        
        System.out.println("Demonstrating polymorphism with different account types:");
        
        for (Account account : allAccounts) {
            System.out.println("\nProcessing " + account.getAccountType() + " account:");
            System.out.println("Account Type: " + account.getAccountType());
            System.out.println("Interest Rate: " + (account.getInterestRate() * 100) + "%");
            
            // Polymorphic method calls
            double interest = account.calculateInterest();
            System.out.println("Monthly Interest: $" + String.format("%.2f", interest));
            
            account.applyMonthlyFees();
            
            // Type-specific operations
            if (account instanceof SavingsAccount) {
                SavingsAccount savings = (SavingsAccount) account;
                System.out.println("Has Overdraft Protection: " + savings.hasOverdraftProtection());
            } else if (account instanceof CurrentAccount) {
                CurrentAccount current = (CurrentAccount) account;
                System.out.println("Overdraft Limit: $" + current.getOverdraftLimit());
                System.out.println("Monthly Fee: $" + current.getMonthlyFee());
            } else if (account instanceof FixedDepositAccount) {
                FixedDepositAccount fixed = (FixedDepositAccount) account;
                System.out.println("Term: " + fixed.getTermMonths() + " months");
                System.out.println("Matured: " + fixed.isMatured());
            }
        }
    }
    
    private static void demonstrateEncapsulation() {
        System.out.println("\n--- Encapsulation Demonstration ---");
        
        if (allAccounts.isEmpty()) {
            System.out.println("No accounts available for demonstration");
            return;
        }
        
        Account account = allAccounts.get(0);
        System.out.println("Demonstrating encapsulation with account: " + account.getAccountNumber());
        
        // Valid operations through public methods
        System.out.println("\nValid operations:");
        System.out.println("Current balance: $" + String.format("%.2f", account.getBalance()));
        account.deposit(100.0);
        account.withdraw(50.0);
        
        // Attempt invalid operations (validation in methods)
        System.out.println("\nAttempting invalid operations:");
        account.deposit(-100.0); // Should fail
        account.withdraw(1000000.0); // Should fail due to insufficient funds
        
        // Demonstrate controlled access
        System.out.println("\nControlled access demonstration:");
        String oldName = account.getAccountHolderName();
        System.out.println("Current account holder: " + oldName);
        account.setAccountHolderName("Updated Name");
        System.out.println("Updated account holder: " + account.getAccountHolderName());
        
        // Try invalid name update
        account.setAccountHolderName(""); // Should fail
        
        System.out.println("\nEncapsulation ensures:");
        System.out.println("- Data is protected through private fields");
        System.out.println("- Access is controlled through public methods");
        System.out.println("- Validation is performed in setters");
        System.out.println("- Implementation can change without affecting client code");
    }
    
    // Helper methods
    private static Account findAccount(String accountNumber) {
        for (Account account : allAccounts) {
            if (account.getAccountNumber().equals(accountNumber)) {
                return account;
            }
        }
        return null;
    }
    
    private static int getIntInput(String prompt) {
        System.out.print(prompt);
        while (true) {
            try {
                int value = Integer.parseInt(scanner.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }
    
    private static double getDoubleInput() {
        while (true) {
            try {
                double value = Double.parseDouble(scanner.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid amount: ");
            }
        }
    }
}
