# Common Mistakes with Exception Handling

## 1. Catching Generic Exceptions

### Mistake
```java
try {
    // Some code
} catch (Exception e) {
    // Too broad - catches everything
    System.out.println("Error occurred");
}
```

### Problem
Catches all exceptions including runtime exceptions, making debugging difficult.

### Solution
```java
try {
    // Some code
} catch (IOException e) {
    // Handle specific exception
    System.out.println("IO error: " + e.getMessage());
} catch (SQLException e) {
    // Handle specific exception
    System.out.println("SQL error: " + e.getMessage());
}
```

### Best Practice
Catch specific exceptions that you can handle meaningfully.

## 2. Empty Catch Blocks

### Mistake
```java
try {
    riskyOperation();
} catch (Exception e) {
    // Swallowing exception - bad practice
}
```

### Problem
Silently ignores exceptions, making debugging impossible.

### Solution
```java
try {
    riskyOperation();
} catch (SpecificException e) {
    logger.error("Operation failed", e);
    // Handle the exception appropriately
    throw new BusinessException("Processing failed", e);
}
```

### Best Practice
Always handle exceptions meaningfully or rethrow them.

## 3. Using Exceptions for Flow Control

### Mistake
```java
try {
    for (int i = 0; i < 1000; i++) {
        if (shouldStop(i)) {
            throw new BreakException("Stop condition met");
        }
        process(i);
    }
} catch (BreakException e) {
    // Using exception to break loop
}
```

### Problem
Exceptions are expensive and should not be used for normal flow control.

### Solution
```java
for (int i = 0; i < 1000; i++) {
    if (shouldStop(i)) {
        break; // Normal flow control
    }
    process(i);
}
```

### Best Practice
Use exceptions only for exceptional conditions, not normal program flow.

## 4. Not Closing Resources Properly

### Mistake
```java
public void readFile(String filename) {
    try {
        FileInputStream fis = new FileInputStream(filename);
        // Read file
        fis.close(); // Might not execute if exception occurs
    } catch (IOException e) {
        // Handle exception
    }
}
```

### Problem
Resources might not be closed if an exception occurs.

### Solution
```java
public void readFile(String filename) throws IOException {
    try (FileInputStream fis = new FileInputStream(filename)) {
        // Read file
    } // Automatically closed
}
```

### Best Practice
Use try-with-resources for automatic resource management.

## 5. Catching RuntimeException When You Shouldn't

### Mistake
```java
try {
    String str = null;
    int length = str.length(); // NullPointerException
} catch (RuntimeException e) {
    // Should fix the null pointer instead
}
```

### Problem
Catching runtime exceptions often hides programming errors.

### Solution
```java
String str = null;
if (str != null) {
    int length = str.length();
} else {
    // Handle null case appropriately
}
```

### Best Practice
Fix the root cause of runtime exceptions rather than catching them.

## 6. Not Preserving Original Exception

### Mistake
```java
try {
    databaseOperation();
} catch (SQLException e) {
    throw new BusinessException("Database operation failed");
    // Original exception lost
}
```

### Problem
Original exception information is lost, making debugging difficult.

### Solution
```java
try {
    databaseOperation();
} catch (SQLException e) {
    throw new BusinessException("Database operation failed", e);
}
```

### Best Practice
Always chain exceptions to preserve the original cause.

## 7. Returning Null Instead of Using Optional

### Mistake
```java
public User findUser(String id) {
    try {
        return userRepository.findById(id);
    } catch (Exception e) {
        return null; // Forces caller to check for null
    }
}
```

### Problem
Forces callers to handle null checks throughout the codebase.

### Solution
```java
public Optional<User> findUser(String id) {
    try {
        return Optional.ofNullable(userRepository.findById(id));
    } catch (Exception e) {
        return Optional.empty();
    }
}
```

### Best Practice
Use Optional to clearly express the possibility of absence.

## 8. Creating Too Many Custom Exceptions

### Mistake
```java
public class UserNotFoundException extends Exception { }
public class OrderNotFoundException extends Exception { }
public class ProductNotFoundException extends Exception { }
// Too many similar exceptions
```

### Problem
Creates unnecessary complexity and maintenance overhead.

### Solution
```java
public class ResourceNotFoundException extends Exception {
    public ResourceNotFoundException(String resourceType, String id) {
        super(resourceType + " not found: " + id);
    }
}
```

### Best Practice
Create meaningful custom exceptions, not one for every scenario.

## 9. Not Logging Exceptions Properly

### Mistake
```java
try {
    riskyOperation();
} catch (Exception e) {
    System.out.println("Error: " + e.getMessage());
    // Insufficient logging
}
```

### Problem
Insufficient information for debugging and monitoring.

### Solution
```java
try {
    riskyOperation();
} catch (Exception e) {
    logger.error("Risky operation failed", e);
    throw new BusinessException("Operation failed", e);
}
```

### Best Practice
Log exceptions with full stack trace and context information.

## 10. Ignoring Interrupted Exception

### Mistake
```java
try {
    Thread.sleep(1000);
} catch (InterruptedException e) {
    // Ignoring interruption
}
```

### Problem
Ignores thread interruption, can cause application issues.

### Solution
```java
try {
    Thread.sleep(1000);
} catch (InterruptedException e) {
    Thread.currentThread().interrupt();
    throw new RuntimeException("Operation interrupted", e);
}
```

### Best Practice
Always handle InterruptedException properly by restoring the interrupt status.

## 11. Using Exceptions for Validation

### Mistake
```java
public void setUserAge(int age) {
    if (age < 0) {
        throw new IllegalArgumentException("Age cannot be negative");
    }
    this.age = age;
}
```

### Problem
Using exceptions for input validation that could be prevented.

### Solution
```java
public boolean setUserAge(int age) {
    if (age < 0) {
        return false; // Or use validation framework
    }
    this.age = age;
    return true;
}
```

### Best Practice
Use validation frameworks or return values for input validation.

## 12. Not Handling Checked Exceptions Properly

### Mistake
```java
public void processData() {
    try {
        riskyOperation();
    } catch (IOException e) {
        // Empty catch - ignoring checked exception
    }
}
```

### Problem
Ignoring checked exceptions defeats their purpose.

### Solution
```java
public void processData() throws IOException {
    riskyOperation();
    // Let caller handle the exception appropriately
}
```

### Best Practice
Handle checked exceptions meaningfully or declare them properly.

## 13. Creating Exception Messages Without Context

### Mistake
```java
throw new IllegalArgumentException("Invalid input");
```

### Problem
Exception message doesn't provide enough context for debugging.

### Solution
```java
throw new IllegalArgumentException("Invalid age value: " + age + 
                                  ". Age must be between 0 and 150.");
```

### Best Practice
Provide detailed, actionable error messages with context.

## 14. Not Using Finally for Cleanup

### Mistake
```java
Connection conn = null;
try {
    conn = getConnection();
    // Use connection
} catch (SQLException e) {
    // Handle exception
}
// Connection not closed if no exception
```

### Problem
Resources not cleaned up in all scenarios.

### Solution
```java
Connection conn = null;
try {
    conn = getConnection();
    // Use connection
} catch (SQLException e) {
    // Handle exception
} finally {
    if (conn != null) {
        try {
            conn.close();
        } catch (SQLException e) {
            logger.error("Failed to close connection", e);
        }
    }
}
```

### Best Practice
Always use finally (or try-with-resources) for cleanup.

## 15. Catching Exception Instead of Specific Subtypes

### Mistake
```java
try {
    list.get(10); // Might throw IndexOutOfBoundsException
    map.get(null); // Might throw NullPointerException
} catch (Exception e) {
    // Too broad
}
```

### Problem
Catches unrelated exceptions, making error handling imprecise.

### Solution
```java
try {
    list.get(10);
} catch (IndexOutOfBoundsException e) {
    // Handle specific case
}

try {
    map.get(null);
} catch (NullPointerException e) {
    // Handle specific case
}
```

### Best Practice
Catch the most specific exception possible.

## 16. Not Considering Performance Impact

### Mistake
```java
public boolean isValidNumber(String str) {
    try {
        Integer.parseInt(str);
        return true;
    } catch (NumberFormatException e) {
        return false;
    }
    // Using exception for validation
}
```

### Problem
Exception creation is expensive for frequent operations.

### Solution
```java
public boolean isValidNumber(String str) {
    return str.matches("-?\\d+");
    // Use regex or manual validation
}
```

### Best Practice
Consider performance implications of exception handling.

## 17. Throwing Exception in Finally Block

### Mistake
```java
try {
    riskyOperation();
} catch (Exception e) {
    throw new BusinessException("Operation failed", e);
} finally {
    cleanup();
    // If cleanup() throws exception, original exception is lost
}
```

### Problem
Exception in finally block can mask original exception.

### Solution
```java
try {
    riskyOperation();
} catch (Exception e) {
    throw new BusinessException("Operation failed", e);
} finally {
    try {
        cleanup();
    } catch (Exception e) {
        logger.error("Cleanup failed", e);
    }
}
```

### Best Practice
Handle exceptions in finally block carefully to avoid masking.

## 18. Not Using Multi-Catch When Appropriate

### Mistake
```java
try {
    riskyOperation();
} catch (IOException e) {
    handleException(e);
} catch (SQLException e) {
    handleException(e);
} catch (ClassNotFoundException e) {
    handleException(e);
}
```

### Problem
Duplicate code for similar exception handling.

### Solution
```java
try {
    riskyOperation();
} catch (IOException | SQLException | ClassNotFoundException e) {
    handleException(e);
}
```

### Best Practice
Use multi-catch for similar exception handling logic.

## 19. Creating Custom Exceptions That Don't Add Value

### Mistake
```java
public class MyException extends Exception {
    // No additional functionality
}
```

### Problem
Custom exception doesn't provide any additional value.

### Solution
```java
public class BusinessException extends Exception {
    private final ErrorCode errorCode;
    
    public BusinessException(ErrorCode errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }
    
    public ErrorCode getErrorCode() {
        return errorCode;
    }
}
```

### Best Practice
Add meaningful functionality to custom exceptions.

## 20. Not Testing Exception Handling

### Mistake
```java
// No tests for exception scenarios
public void processData() {
    try {
        riskyOperation();
    } catch (Exception e) {
        // Handle exception
    }
}
```

### Problem
Exception handling code is not tested and might not work correctly.

### Solution
```java
@Test(expected = BusinessException.class)
public void testProcessDataWithInvalidInput() {
    processor.processData(invalidInput);
}

@Test
public void testExceptionMessage() {
    try {
        processor.processData(invalidInput);
        fail("Expected BusinessException");
    } catch (BusinessException e) {
        assertEquals("Expected message", e.getMessage());
    }
}
```

### Best Practice
Write comprehensive tests for all exception scenarios.

## Prevention Strategies

### Code Review Checklist
- [ ] Catch specific exceptions, not generic Exception
- [ ] No empty catch blocks
- [ ] Resources properly closed (try-with-resources)
- [ ] Exceptions chained to preserve original cause
- [ ] Meaningful error messages with context
- [ ] No exceptions used for flow control
- [ ] Proper logging of exceptions
- [ ] Custom exceptions add value
- [ ] InterruptedException handled properly
- [ ] Exception scenarios are tested

### Testing Strategies
1. **Unit Tests**: Test both success and failure scenarios
2. **Integration Tests**: Test exception handling across components
3. **Exception Testing**: Verify specific exceptions are thrown
4. **Message Testing**: Verify error messages are meaningful
5. **Resource Testing**: Verify resources are cleaned up

### Development Best Practices
1. **Static Analysis**: Use tools to detect exception handling issues
2. **Code Reviews**: Focus on exception handling patterns
3. **Logging Framework**: Use proper logging for exceptions
4. **Error Codes**: Use standardized error codes
5. **Documentation**: Document exception behavior

### Refactoring Guidelines
1. **Extract Exception Handling**: Move common exception logic to utility methods
2. **Standardize Exceptions**: Use consistent exception types across application
3. **Improve Messages**: Enhance error messages with context
4. **Add Tests**: Ensure exception scenarios are covered
5. **Performance Review**: Check for performance impact of exceptions

By avoiding these common mistakes and following best practices, you can write more robust, maintainable, and reliable exception handling code in Java.
