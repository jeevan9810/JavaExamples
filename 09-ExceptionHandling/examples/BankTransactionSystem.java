/**
 * BankTransactionSystem - Comprehensive banking system demonstrating advanced exception handling
 * 
 * This program demonstrates:
 * - Custom exception hierarchies
 * - Try-with-resources for database connections
 * - Exception chaining
 * - Transaction rollback on exceptions
 * - Retry mechanisms
 * - Validation with meaningful exceptions
 * - Logging and monitoring
 * - Circuit breaker pattern
 */

import java.io.*;
import java.sql.*;
import java.time.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.Supplier;

public class BankTransactionSystem {
    
    private static final Scanner scanner = new Scanner(System.in);
    private static final Random random = new Random();
    
    // Simulated database
    private static Map<String, Account> accounts = new ConcurrentHashMap<>();
    private static List<Transaction> transactions = new CopyOnWriteArrayList<>();
    
    public static void main(String[] args) {
        System.out.println("=== Bank Transaction System with Exception Handling ===\n");
        
        // Initialize sample data
        initializeSampleData();
        
        boolean running = true;
        while (running) {
            showMainMenu();
            
            try {
                int choice = getIntInput("Enter your choice: ");
                
                switch (choice) {
                    case 1:
                        createAccount();
                        break;
                    case 2:
                        performTransaction();
                        break;
                    case 3:
                        demonstrateExceptionHandling();
                        break;
                    case 4:
                        demonstrateRetryMechanism();
                        break;
                    case 5:
                        demonstrateCircuitBreaker();
                        break;
                    case 6:
                        showAllAccounts();
                        break;
                    case 7:
                        showTransactionHistory();
                        break;
                    case 0:
                        running = false;
                        System.out.println("Thank you for using Bank Transaction System!");
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (BankSystemException e) {
                System.out.println("Bank System Error: " + e.getMessage());
                if (e.getCause() != null) {
                    System.out.println("Cause: " + e.getCause().getMessage());
                }
            } catch (Exception e) {
                System.out.println("Unexpected Error: " + e.getMessage());
                System.out.println("Please contact support if this persists.");
            }
            
            if (running) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }
        
        scanner.close();
    }
    
    private static void showMainMenu() {
        System.out.println("\n--- Bank Transaction System Menu ---");
        System.out.println("1. Create Account");
        System.out.println("2. Perform Transaction");
        System.out.println("3. Demonstrate Exception Handling");
        System.out.println("4. Demonstrate Retry Mechanism");
        System.out.println("5. Demonstrate Circuit Breaker");
        System.out.println("6. Show All Accounts");
        System.out.println("7. Show Transaction History");
        System.out.println("0. Exit");
        System.out.print("Your choice: ");
    }
    
    // Account creation with comprehensive validation
    private static void createAccount() {
        System.out.println("\n--- Create New Account ---");
        
        try {
            System.out.print("Enter Account Number: ");
            String accountNumber = scanner.nextLine().trim();
            
            System.out.print("Enter Account Holder Name: ");
            String holderName = scanner.nextLine().trim();
            
            System.out.print("Enter Initial Balance: $");
            double initialBalance = getDoubleInput();
            
            System.out.print("Enter Account Type (SAVINGS/CURRENT): ");
            String accountType = scanner.nextLine().trim().toUpperCase();
            
            Account account = new Account(accountNumber, holderName, initialBalance, accountType);
            accounts.put(accountNumber, account);
            
            System.out.println("Account created successfully!");
            account.displayInfo();
            
        } catch (InvalidAccountException e) {
            System.out.println("Invalid Account Data: " + e.getMessage());
        } catch (AccountAlreadyExistsException e) {
            System.out.println("Account Creation Failed: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected Error: " + e.getMessage());
        }
    }
    
    // Transaction processing with exception handling
    private static void performTransaction() {
        System.out.println("\n--- Perform Transaction ---");
        
        try {
            System.out.print("Enter From Account Number: ");
            String fromAccount = scanner.nextLine().trim();
            
            System.out.print("Enter To Account Number: ");
            String toAccount = scanner.nextLine().trim();
            
            System.out.print("Enter Amount: $");
            double amount = getDoubleInput();
            
            System.out.print("Enter Transaction Type (TRANSFER/WITHDRAWAL/DEPOSIT): ");
            String transactionType = scanner.nextLine().trim().toUpperCase();
            
            Transaction transaction = new Transaction(fromAccount, toAccount, amount, transactionType);
            processTransaction(transaction);
            
            System.out.println("Transaction completed successfully!");
            transaction.displayInfo();
            
        } catch (InvalidTransactionException e) {
            System.out.println("Invalid Transaction: " + e.getMessage());
        } catch (InsufficientFundsException e) {
            System.out.println("Transaction Failed: " + e.getMessage());
        } catch (AccountNotFoundException e) {
            System.out.println("Transaction Failed: " + e.getMessage());
        } catch (TransactionProcessingException e) {
            System.out.println("Processing Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected Error: " + e.getMessage());
        }
    }
    
    // Demonstrate various exception handling scenarios
    private static void demonstrateExceptionHandling() {
        System.out.println("\n--- Exception Handling Demonstration ---");
        
        // Scenario 1: Try-with-resources simulation
        demonstrateTryWithResources();
        
        // Scenario 2: Exception chaining
        demonstrateExceptionChaining();
        
        // Scenario 3: Custom exception hierarchy
        demonstrateCustomExceptions();
        
        // Scenario 4: Validation exceptions
        demonstrateValidationExceptions();
        
        // Scenario 5: Resource cleanup
        demonstrateResourceCleanup();
    }
    
    // Demonstrate retry mechanism
    private static void demonstrateRetryMechanism() {
        System.out.println("\n--- Retry Mechanism Demonstration ---");
        
        System.out.print("Enter operation to retry (1=Database, 2=Network, 3=File): ");
        int operation = getIntInput("");
        
        try {
            switch (operation) {
                case 1:
                    demonstrateDatabaseRetry();
                    break;
                case 2:
                    demonstrateNetworkRetry();
                    break;
                case 3:
                    demonstrateFileRetry();
                    break;
                default:
                    System.out.println("Invalid operation");
            }
        } catch (Exception e) {
            System.out.println("Retry demonstration failed: " + e.getMessage());
        }
    }
    
    // Demonstrate circuit breaker pattern
    private static void demonstrateCircuitBreaker() {
        System.out.println("\n--- Circuit Breaker Demonstration ---");
        
        CircuitBreaker circuitBreaker = new CircuitBreaker(3, 2000); // 3 failures, 2 second timeout
        
        for (int i = 0; i < 10; i++) {
            try {
                String result = circuitBreaker.execute(() -> {
                    // Simulate external service call
                    if (random.nextDouble() < 0.6) { // 60% failure rate
                        throw new ExternalServiceException("Service temporarily unavailable");
                    }
                    return "Service response " + i;
                });
                
                System.out.println("Attempt " + (i + 1) + ": SUCCESS - " + result);
                
            } catch (CircuitBreakerOpenException e) {
                System.out.println("Attempt " + (i + 1) + ": CIRCUIT BREAKER OPEN - " + e.getMessage());
            } catch (ExternalServiceException e) {
                System.out.println("Attempt " + (i + 1) + ": SERVICE FAILURE - " + e.getMessage());
            }
            
            try {
                Thread.sleep(500); // Delay between attempts
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    // Helper methods for demonstrations
    private static void demonstrateTryWithResources() {
        System.out.println("\n1. Try-with-Resources Simulation:");
        
        try (MockDatabaseConnection connection = new MockDatabaseConnection()) {
            connection.executeQuery("SELECT * FROM accounts");
            System.out.println("   Database operation completed successfully");
        } catch (DatabaseException e) {
            System.out.println("   Database error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("   Unexpected error: " + e.getMessage());
        }
    }
    
    private static void demonstrateExceptionChaining() {
        System.out.println("\n2. Exception Chaining:");
        
        try {
            performComplexOperation();
        } catch (BankSystemException e) {
            System.out.println("   Caught BankSystemException: " + e.getMessage());
            System.out.println("   Root cause: " + e.getCause().getClass().getSimpleName() + 
                             " - " + e.getCause().getMessage());
        }
    }
    
    private static void demonstrateCustomExceptions() {
        System.out.println("\n3. Custom Exception Hierarchy:");
        
        String[] testCases = {"12345", "", "ABC123", null};
        
        for (String testCase : testCases) {
            try {
                validateAccountNumber(testCase);
                System.out.println("   Account number '" + testCase + "' is valid");
            } catch (InvalidAccountException e) {
                System.out.println("   Invalid account number '" + testCase + "': " + e.getMessage());
                System.out.println("   Exception type: " + e.getClass().getSimpleName());
            }
        }
    }
    
    private static void demonstrateValidationExceptions() {
        System.out.println("\n4. Validation Exceptions:");
        
        double[] testAmounts = {100, -50, 0, 1000000};
        
        for (double amount : testAmounts) {
            try {
                validateTransactionAmount(amount);
                System.out.println("   Amount $" + amount + " is valid");
            } catch (InvalidTransactionException e) {
                System.out.println("   Invalid amount $" + amount + ": " + e.getMessage());
            }
        }
    }
    
    private static void demonstrateResourceCleanup() {
        System.out.println("\n5. Resource Cleanup:");
        
        MockResource resource = null;
        try {
            resource = new MockResource();
            resource.useResource();
            System.out.println("   Resource used successfully");
        } catch (ResourceException e) {
            System.out.println("   Resource error: " + e.getMessage());
        } finally {
            if (resource != null) {
                try {
                    resource.cleanup();
                    System.out.println("   Resource cleaned up");
                } catch (Exception e) {
                    System.out.println("   Cleanup failed: " + e.getMessage());
                }
            }
        }
    }
    
    private static void demonstrateDatabaseRetry() {
        System.out.println("\nDatabase Retry Demonstration:");
        
        try {
            String result = executeWithRetry(() -> {
                return simulateDatabaseOperation();
            }, 3, 1000);
            
            System.out.println("Database operation succeeded: " + result);
        } catch (DatabaseException e) {
            System.out.println("Database operation failed after retries: " + e.getMessage());
        }
    }
    
    private static void demonstrateNetworkRetry() {
        System.out.println("\nNetwork Retry Demonstration:");
        
        try {
            String result = executeWithBackoff(() -> {
                return simulateNetworkOperation();
            }, 3);
            
            System.out.println("Network operation succeeded: " + result);
        } catch (NetworkException e) {
            System.out.println("Network operation failed after retries: " + e.getMessage());
        }
    }
    
    private static void demonstrateFileRetry() {
        System.out.println("\nFile Retry Demonstration:");
        
        try {
            String result = executeWithRetry(() -> {
                return simulateFileOperation();
            }, 2);
            
            System.out.println("File operation succeeded: " + result);
        } catch (FileOperationException e) {
            System.out.println("File operation failed after retries: " + e.getMessage());
        }
    }
    
    // Core business logic methods
    private static void processTransaction(Transaction transaction) 
            throws TransactionProcessingException {
        
        Account fromAccount = accounts.get(transaction.getFromAccount());
        Account toAccount = accounts.get(transaction.getToAccount());
        
        // Validate accounts exist
        if (fromAccount == null) {
            throw new AccountNotFoundException("From account not found: " + transaction.getFromAccount());
        }
        
        if (toAccount == null && !transaction.getToAccount().equals("CASH")) {
            throw new AccountNotFoundException("To account not found: " + transaction.getToAccount());
        }
        
        // Process transaction based on type
        switch (transaction.getType()) {
            case TRANSFER:
                processTransfer(fromAccount, toAccount, transaction);
                break;
            case WITHDRAWAL:
                processWithdrawal(fromAccount, transaction);
                break;
            case DEPOSIT:
                processDeposit(toAccount != null ? toAccount : fromAccount, transaction);
                break;
            default:
                throw new InvalidTransactionException("Unknown transaction type: " + transaction.getType());
        }
        
        // Record transaction
        transactions.add(transaction);
        transaction.setStatus(TransactionStatus.COMPLETED);
        transaction.setTimestamp(LocalDateTime.now());
    }
    
    private static void processTransfer(Account fromAccount, Account toAccount, Transaction transaction) 
            throws InsufficientFundsException {
        
        if (fromAccount.getBalance() < transaction.getAmount()) {
            throw new InsufficientFundsException(
                String.format("Insufficient funds in account %s. Available: $%.2f, Required: $%.2f",
                             fromAccount.getAccountNumber(), fromAccount.getBalance(), transaction.getAmount()));
        }
        
        fromAccount.withdraw(transaction.getAmount());
        toAccount.deposit(transaction.getAmount());
        
        System.out.printf("Transferred $%.2f from %s to %s%n", 
                         transaction.getAmount(), fromAccount.getAccountNumber(), toAccount.getAccountNumber());
    }
    
    private static void processWithdrawal(Account account, Transaction transaction) 
            throws InsufficientFundsException {
        
        if (account.getBalance() < transaction.getAmount()) {
            throw new InsufficientFundsException(
                String.format("Insufficient funds in account %s. Available: $%.2f, Required: $%.2f",
                             account.getAccountNumber(), account.getBalance(), transaction.getAmount()));
        }
        
        account.withdraw(transaction.getAmount());
        System.out.printf("Withdrew $%.2f from account %s%n", 
                         transaction.getAmount(), account.getAccountNumber());
    }
    
    private static void processDeposit(Account account, Transaction transaction) {
        account.deposit(transaction.getAmount());
        System.out.printf("Deposited $%.2f to account %s%n", 
                         transaction.getAmount(), account.getAccountNumber());
    }
    
    // Validation methods
    private static void validateAccountNumber(String accountNumber) throws InvalidAccountException {
        if (accountNumber == null) {
            throw new InvalidAccountException("Account number cannot be null");
        }
        
        if (accountNumber.trim().isEmpty()) {
            throw new InvalidAccountException("Account number cannot be empty");
        }
        
        if (!accountNumber.matches("\\d{10}")) {
            throw new InvalidAccountException("Account number must be 10 digits: " + accountNumber);
        }
    }
    
    private static void validateTransactionAmount(double amount) throws InvalidTransactionException {
        if (amount <= 0) {
            throw new InvalidTransactionException("Transaction amount must be positive: " + amount);
        }
        
        if (amount > 100000) {
            throw new InvalidTransactionException("Transaction amount exceeds limit: $" + amount);
        }
    }
    
    // Retry mechanisms
    private static <T> T executeWithRetry(Supplier<T> operation, int maxRetries, long delayMillis) 
            throws BankSystemException {
        
        Exception lastException = null;
        
        for (int i = 0; i < maxRetries; i++) {
            try {
                return operation.get();
            } catch (Exception e) {
                lastException = e;
                System.out.printf("   Attempt %d failed: %s%n", i + 1, e.getMessage());
                
                if (i < maxRetries - 1) {
                    try {
                        Thread.sleep(delayMillis);
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                        throw new BankSystemException("Operation interrupted during retry", ie);
                    }
                }
            }
        }
        
        throw new BankSystemException("Operation failed after " + maxRetries + " attempts", lastException);
    }
    
    private static <T> T executeWithBackoff(Supplier<T> operation, int maxRetries) 
            throws BankSystemException {
        
        Exception lastException = null;
        
        for (int i = 0; i < maxRetries; i++) {
            try {
                return operation.get();
            } catch (Exception e) {
                lastException = e;
                System.out.printf("   Attempt %d failed: %s%n", i + 1, e.getMessage());
                
                if (i < maxRetries - 1) {
                    try {
                        long delay = (long) Math.pow(2, i) * 500; // Exponential backoff
                        Thread.sleep(delay);
                        System.out.printf("   Waiting %d ms before retry...%n", delay);
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                        throw new BankSystemException("Operation interrupted during retry", ie);
                    }
                }
            }
        }
        
        throw new BankSystemException("Operation failed after " + maxRetries + " attempts", lastException);
    }
    
    // Simulation methods
    private static String simulateDatabaseOperation() throws DatabaseException {
        if (random.nextDouble() < 0.7) { // 70% failure rate
            throw new DatabaseException("Database connection timeout");
        }
        return "Database query result";
    }
    
    private static String simulateNetworkOperation() throws NetworkException {
        if (random.nextDouble() < 0.6) { // 60% failure rate
            throw new NetworkException("Network unreachable");
        }
        return "Network response";
    }
    
    private static String simulateFileOperation() throws FileOperationException {
        if (random.nextDouble() < 0.5) { // 50% failure rate
            throw new FileOperationException("File system error");
        }
        return "File operation result";
    }
    
    private static void performComplexOperation() throws BankSystemException {
        try {
            // Simulate nested operations
            validateAccountNumber("123");
            validateTransactionAmount(1000);
            
            if (random.nextBoolean()) {
                throw new SQLException("Database constraint violation");
            }
            
        } catch (InvalidAccountException | InvalidTransactionException e) {
            throw new BankSystemException("Validation failed", e);
        } catch (SQLException e) {
            throw new BankSystemException("Database operation failed", e);
        }
    }
    
    // Utility methods
    private static void showAllAccounts() {
        System.out.println("\n--- All Accounts ---");
        if (accounts.isEmpty()) {
            System.out.println("No accounts found");
        } else {
            accounts.values().forEach(Account::displayInfo);
        }
    }
    
    private static void showTransactionHistory() {
        System.out.println("\n--- Transaction History ---");
        if (transactions.isEmpty()) {
            System.out.println("No transactions found");
        } else {
            transactions.forEach(Transaction::displayInfo);
        }
    }
    
    private static void initializeSampleData() {
        try {
            accounts.put("1234567890", new Account("1234567890", "John Doe", 5000.0, "SAVINGS"));
            accounts.put("0987654321", new Account("0987654321", "Jane Smith", 3000.0, "CURRENT"));
            accounts.put("1111111111", new Account("1111111111", "Bob Johnson", 10000.0, "SAVINGS"));
            System.out.println("Sample accounts initialized");
        } catch (Exception e) {
            System.out.println("Failed to initialize sample data: " + e.getMessage());
        }
    }
    
    private static int getIntInput(String prompt) {
        System.out.print(prompt);
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }
    
    private static double getDoubleInput() {
        while (true) {
            try {
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid amount: ");
            }
        }
    }
}

// Custom exception hierarchy
class BankSystemException extends Exception {
    public BankSystemException(String message) {
        super(message);
    }
    
    public BankSystemException(String message, Throwable cause) {
        super(message, cause);
    }
}

class InvalidAccountException extends BankSystemException {
    public InvalidAccountException(String message) {
        super(message);
    }
}

class AccountAlreadyExistsException extends BankSystemException {
    public AccountAlreadyExistsException(String message) {
        super(message);
    }
}

class AccountNotFoundException extends BankSystemException {
    public AccountNotFoundException(String message) {
        super(message);
    }
}

class InvalidTransactionException extends BankSystemException {
    public InvalidTransactionException(String message) {
        super(message);
    }
}

class InsufficientFundsException extends BankSystemException {
    public InsufficientFundsException(String message) {
        super(message);
    }
}

class TransactionProcessingException extends BankSystemException {
    public TransactionProcessingException(String message) {
        super(message);
    }
    
    public TransactionProcessingException(String message, Throwable cause) {
        super(message, cause);
    }
}

class DatabaseException extends BankSystemException {
    public DatabaseException(String message) {
        super(message);
    }
}

class NetworkException extends BankSystemException {
    public NetworkException(String message) {
        super(message);
    }
}

class FileOperationException extends BankSystemException {
    public FileOperationException(String message) {
        super(message);
    }
}

class ExternalServiceException extends BankSystemException {
    public ExternalServiceException(String message) {
        super(message);
    }
}

class CircuitBreakerOpenException extends BankSystemException {
    public CircuitBreakerOpenException(String message) {
        super(message);
    }
}

// Supporting classes
class Account {
    private String accountNumber;
    private String holderName;
    private double balance;
    private String accountType;
    
    public Account(String accountNumber, String holderName, double balance, String accountType) 
            throws InvalidAccountException {
        
        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            throw new InvalidAccountException("Account number cannot be null or empty");
        }
        
        if (holderName == null || holderName.trim().isEmpty()) {
            throw new InvalidAccountException("Account holder name cannot be null or empty");
        }
        
        if (balance < 0) {
            throw new InvalidAccountException("Initial balance cannot be negative");
        }
        
        if (!accountType.equals("SAVINGS") && !accountType.equals("CURRENT")) {
            throw new InvalidAccountException("Account type must be SAVINGS or CURRENT");
        }
        
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
        this.accountType = accountType;
    }
    
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }
    
    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount > balance) {
            throw new InsufficientFundsException("Insufficient funds");
        }
        balance -= amount;
    }
    
    public String getAccountNumber() { return accountNumber; }
    public String getHolderName() { return holderName; }
    public double getBalance() { return balance; }
    public String getAccountType() { return accountType; }
    
    public void displayInfo() {
        System.out.printf("Account[%s, %s, %s, $%.2f]%n", 
                         accountNumber, holderName, accountType, balance);
    }
}

enum TransactionType {
    TRANSFER, WITHDRAWAL, DEPOSIT
}

enum TransactionStatus {
    PENDING, COMPLETED, FAILED
}

class Transaction {
    private String fromAccount;
    private String toAccount;
    private double amount;
    private TransactionType type;
    private TransactionStatus status;
    private LocalDateTime timestamp;
    
    public Transaction(String fromAccount, String toAccount, double amount, String typeStr) 
            throws InvalidTransactionException {
        
        if (fromAccount == null || fromAccount.trim().isEmpty()) {
            throw new InvalidTransactionException("From account cannot be null or empty");
        }
        
        if (amount <= 0) {
            throw new InvalidTransactionException("Transaction amount must be positive");
        }
        
        try {
            this.type = TransactionType.valueOf(typeStr);
        } catch (IllegalArgumentException e) {
            throw new InvalidTransactionException("Invalid transaction type: " + typeStr);
        }
        
        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
        this.amount = amount;
        this.status = TransactionStatus.PENDING;
    }
    
    // Getters and setters
    public String getFromAccount() { return fromAccount; }
    public String getToAccount() { return toAccount; }
    public double getAmount() { return amount; }
    public TransactionType getType() { return type; }
    public TransactionStatus getStatus() { return status; }
    public LocalDateTime getTimestamp() { return timestamp; }
    
    public void setStatus(TransactionStatus status) { this.status = status; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
    
    public void displayInfo() {
        System.out.printf("Transaction[%s -> %s, $%.2f, %s, %s]%n", 
                         fromAccount, toAccount, amount, type, status);
    }
}

// Mock resource classes for demonstration
class MockDatabaseConnection implements AutoCloseable {
    private boolean connected = false;
    
    public MockDatabaseConnection() throws DatabaseException {
        connect();
    }
    
    private void connect() throws DatabaseException {
        if (Math.random() < 0.2) { // 20% chance of connection failure
            throw new DatabaseException("Failed to connect to database");
        }
        connected = true;
        System.out.println("   Database connection established");
    }
    
    public void executeQuery(String sql) throws DatabaseException {
        if (!connected) {
            throw new DatabaseException("Not connected to database");
        }
        System.out.println("   Executing query: " + sql);
    }
    
    @Override
    public void close() {
        if (connected) {
            connected = false;
            System.out.println("   Database connection closed");
        }
    }
}

class MockResource {
    private boolean inUse = false;
    
    public void useResource() throws ResourceException {
        if (inUse) {
            throw new ResourceException("Resource already in use");
        }
        inUse = true;
        System.out.println("   Resource is being used");
    }
    
    public void cleanup() throws ResourceException {
        if (!inUse) {
            throw new ResourceException("Resource not in use");
        }
        inUse = false;
        System.out.println("   Resource cleaned up");
    }
}

class ResourceException extends Exception {
    public ResourceException(String message) {
        super(message);
    }
}

// Circuit Breaker implementation
class CircuitBreaker {
    private final int failureThreshold;
    private final long timeoutMillis;
    private int failureCount;
    private long lastFailureTime;
    private State state = State.CLOSED;
    
    enum State {
        CLOSED, OPEN, HALF_OPEN
    }
    
    public CircuitBreaker(int failureThreshold, long timeoutMillis) {
        this.failureThreshold = failureThreshold;
        this.timeoutMillis = timeoutMillis;
    }
    
    public <T> T execute(Supplier<T> operation) throws Exception {
        if (state == State.OPEN) {
            if (System.currentTimeMillis() - lastFailureTime > timeoutMillis) {
                state = State.HALF_OPEN;
            } else {
                throw new CircuitBreakerOpenException("Circuit breaker is OPEN");
            }
        }
        
        try {
            T result = operation.get();
            onSuccess();
            return result;
        } catch (Exception e) {
            onFailure();
            throw e;
        }
    }
    
    private void onSuccess() {
        failureCount = 0;
        state = State.CLOSED;
    }
    
    private void onFailure() {
        failureCount++;
        lastFailureTime = System.currentTimeMillis();
        
        if (failureCount >= failureThreshold) {
            state = State.OPEN;
        }
    }
}
