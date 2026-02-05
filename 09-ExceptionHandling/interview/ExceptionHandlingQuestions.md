# Exception Handling Interview Questions

## Basic Questions

### 1. What is an exception in Java?
An exception is an event that disrupts the normal flow of program execution. It's an object that represents an error or unusual condition that occurs during runtime.

**Key characteristics**:
- Exceptions are objects that inherit from Throwable
- They provide error information and stack traces
- They allow programs to handle errors gracefully
- They separate error handling from normal logic

### 2. What is the difference between error and exception?
**Error**:
- Represents serious problems that applications shouldn't try to catch
- Examples: OutOfMemoryError, StackOverflowError
- Usually caused by environment issues
- Generally unrecoverable

**Exception**:
- Represents conditions that applications might want to handle
- Examples: IOException, NullPointerException
- Usually caused by program logic
- Generally recoverable

### 3. What is the exception hierarchy in Java?
```
java.lang.Throwable
├── java.lang.Error
│   ├── OutOfMemoryError
│   ├── StackOverflowError
│   └── ...
└── java.lang.Exception
    ├── RuntimeException (Unchecked)
    │   ├── NullPointerException
    │   ├── IllegalArgumentException
    │   ├── ArrayIndexOutOfBoundsException
    │   └── ...
    └── Checked Exceptions
        ├── IOException
        │   ├── FileNotFoundException
        │   └── ...
        ├── SQLException
        ├── ClassNotFoundException
        └── ...
```

### 4. What is the difference between checked and unchecked exceptions?
**Checked Exceptions**:
- Must be declared or handled
- Checked at compile time
- Extend Exception (not RuntimeException)
- Examples: IOException, SQLException

**Unchecked Exceptions**:
- Don't need to be declared or handled
- Not checked at compile time
- Extend RuntimeException
- Examples: NullPointerException, IllegalArgumentException

### 5. What are the keywords used in exception handling?
- **try**: Block that might throw exceptions
- **catch**: Block that handles exceptions
- **finally**: Block that always executes
- **throw**: To explicitly throw an exception
- **throws**: To declare exceptions a method might throw

## Intermediate Questions

### 6. What is the purpose of finally block?
The finally block:
- Always executes regardless of whether an exception occurs
- Used for cleanup operations (closing resources)
- Executes even when try or catch has return statements
- Only doesn't execute if JVM exits or System.exit() is called

### 7. What is try-with-resources?
Try-with-resources (Java 7+) automatically closes resources that implement AutoCloseable:
```java
try (BufferedReader br = new BufferedReader(new FileReader("file.txt"))) {
    // Use resource
} catch (IOException e) {
    // Handle exception
}
// Resource automatically closed
```

### 8. What is exception chaining?
Exception chaining links multiple exceptions:
```java
try {
    // Some code that might fail
} catch (IOException e) {
    throw new CustomException("Failed to process", e);
}
```

### 9. What is the difference between throw and throws?
**throw**:
- Used to explicitly throw an exception
- Creates an exception object
- Used within method body

**throws**:
- Used to declare exceptions a method might throw
- Part of method signature
- Used for checked exceptions

### 10. What are suppressed exceptions?
Suppressed exceptions are exceptions that occur in try-with-resources when the main exception is also thrown:
```java
try (AutoCloseableResource resource = new AutoCloseableResource()) {
    throw new RuntimeException("Main exception");
}
// Resource.close() might throw another exception
// It becomes a suppressed exception
```

## Advanced Questions

### 11. What is multi-catch in Java 7?
Multi-catch allows handling multiple exceptions in the same catch block:
```java
try {
    // Code that might throw multiple exceptions
} catch (IOException | SQLException | ClassNotFoundException e) {
    // Handle all these exceptions
}
```

### 12. What is the difference between NoClassDefFoundError and ClassNotFoundException?
**ClassNotFoundException**:
- Checked exception
- Thrown when class loading fails
- Class exists but can't be loaded

**NoClassDefFoundError**:
- Error (not exception)
- Thrown when class was available during compilation but missing at runtime
- More serious issue

### 13. What is custom exception and when should you create one?
Custom exceptions are user-defined exception classes:
```java
public class BusinessException extends Exception {
    public BusinessException(String message) {
        super(message);
    }
}
```

**When to create**:
- When you need to represent domain-specific errors
- When you want to provide additional context
- When you need to differentiate from standard exceptions

### 14. What is the difference between final, finally, and finalize?
**final**:
- Keyword for variables, methods, classes
- Makes constants, prevents overriding/inheritance

**finally**:
- Block in exception handling
- Always executes for cleanup

**finalize()**:
- Method in Object class
- Called by garbage collector
- Deprecated since Java 9

### 15. What is exception handling best practice?
- Be specific in catch blocks
- Don't catch generic Exception
- Don't swallow exceptions
- Use finally for cleanup
- Provide meaningful error messages
- Log exceptions appropriately
- Use custom exceptions for domain errors

## Practical Questions

### 16. How would you handle a file that might not exist?
```java
try (BufferedReader reader = new BufferedReader(new FileReader("file.txt"))) {
    // Read file
} catch (FileNotFoundException e) {
    // Handle file not found
} catch (IOException e) {
    // Handle other IO errors
}
```

### 17. How would you validate input parameters?
```java
public void processAge(int age) {
    if (age < 0) {
        throw new IllegalArgumentException("Age cannot be negative: " + age);
    }
    if (age > 150) {
        throw new IllegalArgumentException("Age cannot be greater than 150: " + age);
    }
    // Process valid age
}
```

### 18. How would you handle database operations?
```java
public User getUserById(int id) throws DataAccessException {
    Connection conn = null;
    PreparedStatement stmt = null;
    ResultSet rs = null;
    
    try {
        conn = dataSource.getConnection();
        stmt = conn.prepareStatement("SELECT * FROM users WHERE id = ?");
        stmt.setInt(1, id);
        rs = stmt.executeQuery();
        
        if (rs.next()) {
            return mapToUser(rs);
        }
        return null;
    } catch (SQLException e) {
        throw new DataAccessException("Failed to get user", e);
    } finally {
        // Close resources in reverse order
        if (rs != null) try { rs.close(); } catch (SQLException e) {}
        if (stmt != null) try { stmt.close(); } catch (SQLException e) {}
        if (conn != null) try { conn.close(); } catch (SQLException e) {}
    }
}
```

### 19. How would you implement retry logic?
```java
public <T> T executeWithRetry(Supplier<T> operation, int maxRetries) {
    Exception lastException = null;
    
    for (int i = 0; i < maxRetries; i++) {
        try {
            return operation.get();
        } catch (Exception e) {
            lastException = e;
            if (i < maxRetries - 1) {
                try {
                    Thread.sleep(1000 * (i + 1)); // Exponential backoff
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    throw new RuntimeException("Interrupted during retry", ie);
                }
            }
        }
    }
    
    throw new RuntimeException("Operation failed after " + maxRetries + " attempts", lastException);
}
```

### 20. How would you handle exceptions in REST APIs?
```java
@ExceptionHandler(ResourceNotFoundException.class)
@ResponseStatus(HttpStatus.NOT_FOUND)
public ErrorResponse handleResourceNotFound(ResourceNotFoundException e) {
    return new ErrorResponse("NOT_FOUND", e.getMessage());
}

@ExceptionHandler(MethodArgumentNotValidException.class)
@ResponseStatus(HttpStatus.BAD_REQUEST)
public ErrorResponse handleValidationException(MethodArgumentNotValidException e) {
    List<String> errors = e.getBindingResult()
        .getFieldErrors()
        .stream()
        .map(error -> error.getField() + ": " + error.getDefaultMessage())
        .collect(Collectors.toList());
    
    return new ErrorResponse("VALIDATION_FAILED", errors);
}
```

## Edge Cases and Scenarios

### 21. What happens if both catch and finally have return statements?
The finally block's return statement overrides the catch block's return statement.

### 22. Can you have a try block without catch?
Yes, you can have try with finally or try-with-resources without catch.

### 23. What is OutOfMemoryError?
An Error indicating JVM doesn't have enough memory to allocate more objects.

### 24. What is StackOverflowError?
An Error indicating stack overflow, usually from infinite recursion.

### 25. What is the difference between Exception and Throwable?
- Throwable is the superclass of all errors and exceptions
- Exception is a subclass of Throwable
- Error is also a subclass of Throwable

## Performance Questions

### 26. What is the performance impact of exceptions?
- Creating exceptions is expensive
- Try-catch blocks have minimal overhead when no exception is thrown
- Use exceptions for exceptional conditions, not flow control

### 27. When should you use exceptions vs return codes?
- Use exceptions for exceptional conditions
- Use return codes for expected outcomes
- Consider performance implications

## Design Pattern Questions

### 28. What is the Circuit Breaker pattern?
A pattern that prevents repeated calls to failing services:
- CLOSED: Normal operation
- OPEN: Fail fast
- HALF_OPEN: Test if service recovered

### 29. What is the Retry pattern?
A pattern that automatically retries failed operations with:
- Fixed delay
- Exponential backoff
- Maximum retry limits

### 30. What is the Template Method pattern for exception handling?
Define a skeleton algorithm with exception handling, let subclasses customize specific steps.

## Testing Questions

### 31. How do you test exception handling?
```java
@Test(expected = IllegalArgumentException.class)
public void testNegativeAge() {
    person.setAge(-1);
}

@Test
public void testExceptionMessage() {
    try {
        person.setAge(-1);
        fail("Expected IllegalArgumentException");
    } catch (IllegalArgumentException e) {
        assertEquals("Age cannot be negative", e.getMessage());
    }
}
```

### 32. How do you mock exceptions?
```java
when(mockService.process()).thenThrow(new RuntimeException("Service error"));
```

## Real-World Scenarios

### 33. How would you handle exceptions in a payment system?
- Use custom exceptions for different error types
- Log all exceptions for audit trail
- Provide user-friendly error messages
- Implement retry for transient failures
- Use circuit breaker for external services

### 34. How would you handle exceptions in a file processing system?
- Use try-with-resources for file operations
- Handle different file-related exceptions specifically
- Provide progress reporting
- Implement batch processing with error recovery
- Log processing statistics

### 35. How would you handle exceptions in a multi-threaded application?
- Handle exceptions within threads
- Use UncaughtExceptionHandler
- Consider CompletableFuture for async operations
- Implement proper error propagation
- Use thread-safe logging

## Java 8+ Features

### 36. How does exception handling work with streams?
```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

List<Integer> results = numbers.stream()
    .map(num -> {
        try {
            return riskyOperation(num);
        } catch (Exception e) {
            return null; // or handle differently
        }
    })
    .filter(Objects::nonNull)
    .collect(Collectors.toList());
```

### 37. How do you handle exceptions in CompletableFuture?
```java
CompletableFuture.supplyAsync(() -> {
    // Risky operation
    return result;
})
.exceptionally(ex -> {
    // Handle exception
    return defaultValue;
})
.handle((result, ex) -> {
    if (ex != null) {
        return handleException(ex);
    }
    return result;
});
```

## Summary

Exception handling is crucial for building robust Java applications and understanding it thoroughly is essential for:
- Writing reliable and maintainable code
- Providing good user experience
- Debugging and troubleshooting issues
- Building resilient systems
- Following Java best practices

Mastering exception handling involves understanding:
- Exception hierarchy and types
- Proper use of try-catch-finally
- Resource management techniques
- Custom exception design
- Performance considerations
- Design patterns for error handling
- Testing exception scenarios
