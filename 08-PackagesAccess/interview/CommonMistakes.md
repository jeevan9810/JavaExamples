# Common Mistakes with Packages and Access Control

## 1. Incorrect Package Declaration

### Mistake
```java
// File: com/example/utils/StringUtil.java
package com.example; // Wrong package declaration

public class StringUtil {
    // Implementation
}
```

### Problem
Package declaration doesn't match directory structure, causing compilation errors.

### Solution
```java
// File: com/example/utils/StringUtil.java
package com.example.utils; // Correct package declaration

public class StringUtil {
    // Implementation
}
```

### Best Practice
Ensure package declaration matches the directory structure exactly.

## 2. Using Wildcard Imports Excessively

### Mistake
```java
import java.util.*;
import java.io.*;
import javax.swing.*;
```

### Problem
Wildcard imports can cause naming conflicts and reduce code clarity.

### Solution
```java
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import java.io.FileReader;
import java.io.IOException;
import javax.swing.JFrame;
import javax.swing.JButton;
```

### Best Practice
Use specific imports to improve readability and avoid conflicts.

## 3. Incorrect Access Modifier Usage

### Mistake
```java
public class BankAccount {
    public double balance; // Should be private
    public String accountNumber; // Should be private
    
    public boolean withdraw(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            return true;
        }
        return false;
    }
}
```

### Problem
Public fields break encapsulation and allow invalid state.

### Solution
```java
public class BankAccount {
    private double balance;
    private String accountNumber;
    
    public boolean withdraw(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            return true;
        }
        return false;
    }
    
    public double getBalance() {
        return balance;
    }
}
```

### Best Practice
Keep fields private and provide controlled access through methods.

## 4. Reducing Method Visibility When Overriding

### Mistake
```java
class Parent {
    public void display() {
        System.out.println("Parent display");
    }
}

class Child extends Parent {
    @Override
    protected void display() { // Compile error - reducing visibility
        System.out.println("Child display");
    }
}
```

### Problem
Cannot reduce visibility when overriding methods.

### Solution
```java
class Child extends Parent {
    @Override
    public void display() { // Keep or increase visibility
        System.out.println("Child display");
    }
}
```

### Best Practice
Maintain or increase visibility when overriding methods.

## 5. Incorrect Understanding of Protected Access

### Mistake
```java
// File: com/example/Parent.java
package com.example;

public class Parent {
    protected void protectedMethod() {
        System.out.println("Protected method");
    }
}

// File: com/other/Child.java
package com.other;

import com.example.Parent;

public class Child {
    public void testProtected() {
        Parent parent = new Parent();
        parent.protectedMethod(); // Compile error
    }
}
```

### Problem
Protected access not available to non-subclasses in different packages.

### Solution
```java
public class Child extends Parent {
    public void testProtected() {
        protectedMethod(); // OK - through inheritance
    }
}
```

### Best Practice
Remember: protected = package + subclasses, not just subclasses.

## 6. Package Structure Mismatch

### Mistake
```
src/
├── Main.java
└── utils/
    └── StringUtil.java
```

```java
// Main.java
package com.example;

import com.example.utils.StringUtil; // Won't compile

public class Main {
    public static void main(String[] args) {
        StringUtil util = new StringUtil();
    }
}
```

### Problem
Directory structure doesn't match package declaration.

### Solution
```
src/
└── com/
    └── example/
        ├── Main.java
        └── utils/
            └── StringUtil.java
```

### Best Practice
Maintain consistent directory structure matching package names.

## 7. Overusing Public Access

### Mistake
```java
public class DataProcessor {
    public List<String> processData(List<String> data) {
        List<String> result = new ArrayList<>();
        // Processing logic
        return result;
    }
    
    public void validateInput(List<String> data) { // Should be private
        // Validation logic
    }
    
    public String formatOutput(String data) { // Should be private
        // Formatting logic
    }
}
```

### Problem
Too many public members expose implementation details.

### Solution
```java
public class DataProcessor {
    public List<String> processData(List<String> data) {
        validateInput(data);
        List<String> result = new ArrayList<>();
        // Processing logic
        return result;
    }
    
    private void validateInput(List<String> data) {
        // Validation logic
    }
    
    private String formatOutput(String data) {
        // Formatting logic
    }
}
```

### Best Practice
Make members as private as possible, only increase visibility when necessary.

## 8. Not Using Package-Private When Appropriate

### Mistake
```java
public class InternalHelper {
    public void internalMethod() { // Should be package-private
        // Internal implementation
    }
}
```

### Problem
Public access when only package-level access is needed.

### Solution
```java
class InternalHelper { // Package-private class
    void internalMethod() { // Package-private method
        // Internal implementation
    }
}
```

### Best Practice
Use package-private for internal implementation details.

## 9. Confusing Import and Package Declaration

### Mistake
```java
import java.util.List; // Import statement
package com.example; // Wrong order - package must be first

public class MyClass {
    // Implementation
}
```

### Problem
Package declaration must be first non-comment statement.

### Solution
```java
package com.example; // Must be first

import java.util.List;

public class MyClass {
    // Implementation
}
```

### Best Practice
Always place package declaration before imports.

## 10. Incorrect Static Import Usage

### Mistake
```java
import static java.util.Collections.*; // Too broad
import static java.lang.Math.*; // Can cause confusion

public class Calculator {
    public double calculate(double value) {
        return max(value, 0); // Unclear where max comes from
    }
}
```

### Problem
Broad static imports reduce code clarity.

### Solution
```java
import static java.util.Collections.emptyList;
import static java.lang.Math.max;

public class Calculator {
    public double calculate(double value) {
        return max(value, 0); // Clearer
    }
    
    public List<String> getEmptyList() {
        return emptyList();
    }
}
```

### Best Practice
Use specific static imports for commonly used methods.

## 11. Not Understanding Class Loading with Packages

### Mistake
```java
// Assuming classpath includes all packages
Class<?> clazz = Class.forName("MyClass"); // Won't find class
```

### Problem
Not using fully qualified names for class loading.

### Solution
```java
Class<?> clazz = Class.forName("com.example.MyClass");
```

### Best Practice
Always use fully qualified names when loading classes dynamically.

## 12. Inconsistent Package Naming

### Mistake
```
com.company.project
com.company.Project
com.COMPANY.project
com.company.project_module
```

### Problem
Inconsistent naming conventions.

### Solution
```
com.company.project.core
com.company.project.util
com.company.project.service
com.company.project.dao
```

### Best Practice
Follow consistent naming conventions: lowercase, no underscores, meaningful names.

## 13. Exposing Internal Classes Publicly

### Mistake
```java
// Internal implementation class made public
public class InternalDataStructure {
    // Implementation details
}

public class PublicAPI {
    public InternalDataStructure getInternalData() {
        return new InternalDataStructure(); // Exposing internal class
    }
}
```

### Problem
Internal implementation exposed through public API.

### Solution
```java
class InternalDataStructure { // Package-private
    // Implementation details
}

public class PublicAPI {
    public DataInterface getData() {
        return new DataImplementation(); // Return interface
    }
}
```

### Best Practice
Hide implementation details behind interfaces.

## 14. Not Considering Package Dependencies

### Mistake
```java
// Package A depends on Package B
// Package B depends on Package A
// Circular dependency
```

### Problem
Circular package dependencies create maintenance issues.

### Solution
```
com.project.core      // No dependencies
com.project.service   // Depends on core
com.project.dao       // Depends on core
com.project.web       // Depends on service, dao
```

### Best Practice
Design packages with clear dependency hierarchy.

## 15. Misunderstanding Interface Access

### Mistake
```java
public interface MyInterface {
    void method1(); // Implicitly public
    
    // Trying to add private method (before Java 9)
    private void helperMethod() { // Compile error
        // Helper implementation
    }
}
```

### Problem
Interfaces before Java 9 couldn't have private methods.

### Solution
```java
public interface MyInterface {
    void method1(); // Public
    
    // Java 9+ allows private methods
    private void helperMethod() {
        // Helper implementation
    }
    
    default void defaultMethod() {
        helperMethod(); // Can use private helper
    }
}
```

### Best Practice
Use private methods in interfaces (Java 9+) for shared code.

## 16. Not Using Package-Private for Testing

### Mistake
```java
public class Service {
    private String processData(String input) { // Hard to test
        // Complex processing logic
        return result;
    }
}
```

### Problem
Private methods difficult to unit test.

### Solution
```java
public class Service {
    String processData(String input) { // Package-private for testing
        // Complex processing logic
        return result;
    }
}
```

### Best Practice
Consider package-private access for methods that need testing.

## 17. Incorrect Inner Class Access

### Mistake
```java
public class Outer {
    private class Inner {
        public void method() {
            // Implementation
        }
    }
    
    public Inner getInner() {
        return new Inner(); // Exposing private inner class
    }
}

// Usage elsewhere
Outer.Inner inner = outer.getInner(); // Compile error
```

### Problem
Private inner class not accessible outside.

### Solution
```java
public class Outer {
    public interface InnerInterface {
        void method();
    }
    
    private class Inner implements InnerInterface {
        public void method() {
            // Implementation
        }
    }
    
    public InnerInterface getInner() {
        return new Inner(); // Return interface
    }
}
```

### Best Practice
Use interfaces to expose inner class functionality.

## 18. Not Considering Module System (JPMS)

### Mistake
```java
// In modular Java, assuming all packages are accessible
module my.module {
    // No exports - all packages are encapsulated
}
```

### Problem
In modular Java, packages are encapsulated by default.

### Solution
```java
module my.module {
    exports com.example.api; // Export only API packages
    // Implementation packages remain encapsulated
}
```

### Best Practice
In modular Java, explicitly export only necessary packages.

## 19. Confusing Classpath and Package

### Mistake
```java
// Assuming package affects runtime class loading
String className = "com.example.MyClass";
Class.forName(className); // Class not found if not in classpath
```

### Problem
Package doesn't guarantee class availability.

### Solution
```java
// Ensure class is in classpath
// Use proper classpath configuration
String className = "com.example.MyClass";
try {
    Class<?> clazz = Class.forName(className);
} catch (ClassNotFoundException e) {
    // Handle missing class
}
```

### Best Practice
Understand that packages organize code, classpath determines availability.

## 20. Not Using Package-Level Constants

### Mistake
```java
public class Config {
    public static final String API_URL = "https://api.example.com";
    public static final int TIMEOUT = 5000;
    public static final String VERSION = "1.0.0";
}

// Scattered throughout codebase
String url = Config.API_URL;
int timeout = Config.TIMEOUT;
```

### Problem
Constants scattered across different classes.

### Solution
```java
package com.example.constants;

public final class Config {
    private Config() {} // Prevent instantiation
    
    public static final String API_URL = "https://api.example.com";
    public static final int TIMEOUT = 5000;
    public static final String VERSION = "1.0.0";
}
```

### Best Practice
Organize constants in dedicated package-level classes.

## Prevention Strategies

### Code Review Checklist
- [ ] Package declarations match directory structure
- [ ] Access modifiers are appropriate (principle of least privilege)
- [ ] No unnecessary public members
- [ ] Imports are specific (avoid wildcards)
- [ ] Package naming follows conventions
- [ ] No circular dependencies
- [ ] Internal implementation properly encapsulated
- [ ] Interface members are properly declared
- [ ] Static imports used appropriately
- [ ] Module exports are minimal (JPMS)

### Testing Strategies
1. **Package Testing**: Test package-private members
2. **Access Testing**: Verify access control works correctly
3. **Import Testing**: Ensure imports resolve correctly
4. **Dependency Testing**: Check package dependencies
5. **Visibility Testing**: Test across package boundaries

### Development Best Practices
1. **IDE Configuration**: Set up proper package structure
2. **Static Analysis**: Use tools to check access violations
3. **Code Organization**: Plan package structure early
4. **Documentation**: Document package responsibilities
5. **Refactoring**: Regularly review and improve package design

### Refactoring Guidelines
1. **Extract Package**: Move related classes to new package
2. **Reduce Visibility**: Make members more private
3. **Consolidate Packages**: Merge overly granular packages
4. **Split Packages**: Break up overly large packages
5. **Interface Extraction**: Extract interfaces for public APIs

By avoiding these common mistakes and following best practices, you can create well-organized, maintainable, and properly encapsulated Java packages.
