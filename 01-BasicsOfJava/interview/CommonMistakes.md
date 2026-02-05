# Common Mistakes in Java Basics

## 🚫 Compilation Errors

### 1. Class Name Mismatch
**Mistake:**
```java
// File: MyProgram.java
public class HelloWorld {  // Class name doesn't match filename
    public static void main(String[] args) {
        System.out.println("Hello");
    }
}
```

**Error:** `HelloWorld.java:1: error: class HelloWorld is public, should be declared in a file named HelloWorld.java`

**Solution:** Ensure public class name matches the filename exactly.

### 2. Missing main() Method Signature
**Mistake:**
```java
public class Test {
    public void main(String[] args) {  // Missing 'static'
        System.out.println("Hello");
    }
}
```

**Error:** `Error: Main method not found in class Test`

**Solution:** Use correct signature: `public static void main(String[] args)`

### 3. Semicolon Missing
**Mistake:**
```java
public class Test {
    public static void main(String[] args) {
        System.out.println("Hello")  // Missing semicolon
    }
}
```

**Error:** `Test.java:3: error: ';' expected`

**Solution:** Add semicolon at the end of statements.

### 4. Incorrect Package Declaration
**Mistake:**
```java
// File: com/example/Test.java
package com.example.wrong;  // Wrong package name

public class Test {
    public static void main(String[] args) {
        System.out.println("Hello");
    }
}
```

**Error:** Compilation error due to package mismatch

**Solution:** Ensure package declaration matches directory structure.

## 🔍 Runtime Errors

### 5. NullPointerException
**Mistake:**
```java
public class Test {
    public static void main(String[] args) {
        String str = null;
        System.out.println(str.length());  // NPE
    }
}
```

**Error:** `Exception in thread "main" java.lang.NullPointerException`

**Solution:** Check for null before using objects:
```java
if (str != null) {
    System.out.println(str.length());
}
```

### 6. ArrayIndexOutOfBoundsException
**Mistake:**
```java
public class Test {
    public static void main(String[] args) {
        int[] arr = new int[3];
        System.out.println(arr[3]);  // Index out of bounds
    }
}
```

**Error:** `Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 3 out of bounds for length 3`

**Solution:** Remember arrays are 0-indexed:
```java
for (int i = 0; i < arr.length; i++) {
    System.out.println(arr[i]);
}
```

### 7. NumberFormatException
**Mistake:**
```java
public class Test {
    public static void main(String[] args) {
        String str = "abc";
        int num = Integer.parseInt(str);  // Cannot parse "abc"
    }
}
```

**Error:** `Exception in thread "main" java.lang.NumberFormatException: For input string: "abc"`

**Solution:** Use try-catch or validate input:
```java
try {
    int num = Integer.parseInt(str);
} catch (NumberFormatException e) {
    System.out.println("Invalid number format");
}
```

## 🏗️ Logical Errors

### 8. Wrong Comparison Operator
**Mistake:**
```java
public class Test {
    public static void main(String[] args) {
        String a = "Hello";
        String b = new String("Hello");
        if (a == b) {  // Wrong comparison for objects
            System.out.println("Same");
        } else {
            System.out.println("Different");  // This will print
        }
    }
}
```

**Solution:** Use `.equals()` for object content comparison:
```java
if (a.equals(b)) {
    System.out.println("Same");
}
```

### 9. Integer Division
**Mistake:**
```java
public class Test {
    public static void main(String[] args) {
        int a = 5;
        int b = 2;
        double result = a / b;  // Result is 2.0, not 2.5
        System.out.println(result);
    }
}
```

**Solution:** Cast to double for floating-point division:
```java
double result = (double) a / b;  // Result is 2.5
```

### 10. Infinite Loop
**Mistake:**
```java
public class Test {
    public static void main(String[] args) {
        int i = 0;
        while (i < 10) {
            System.out.println(i);
            // Missing i++ - infinite loop
        }
    }
}
```

**Solution:** Ensure loop condition changes:
```java
while (i < 10) {
    System.out.println(i);
    i++;  // Increment counter
}
```

## 📦 Package and Import Issues

### 11. Wrong Import Statement
**Mistake:**
```java
import java.util.ArrayList;  // Correct
import java.util.arraylist;  // Wrong - case sensitive

public class Test {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
    }
}
```

**Error:** `Test.java:2: error: package java.util.arraylist does not exist`

**Solution:** Use correct case in import statements.

### 12. Missing Import
**Mistake:**
```java
public class Test {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();  // Missing import
    }
}
```

**Error:** `Test.java:3: error: cannot find symbol`

**Solution:** Add import statement:
```java
import java.util.ArrayList;
```

## 🔧 Method and Variable Issues

### 13. Variable Shadowing
**Mistake:**
```java
public class Test {
    private int value = 10;
    
    public void display() {
        int value = 20;  // Shadows instance variable
        System.out.println(value);  // Prints 20, not 10
    }
}
```

**Solution:** Use `this` keyword to access instance variable:
```java
public void display() {
    int value = 20;
    System.out.println(this.value);  // Prints 10
}
```

### 14. Static Context Error
**Mistake:**
```java
public class Test {
    private int instanceVar = 10;
    
    public static void main(String[] args) {
        System.out.println(instanceVar);  // Error: cannot access instance variable
    }
}
```

**Error:** `Test.java:5: error: non-static variable instanceVar cannot be referenced from a static context`

**Solution:** Create object or make variable static:
```java
public static void main(String[] args) {
    Test obj = new Test();
    System.out.println(obj.instanceVar);
}
```

## 💬 Comment Mistakes

### 15. Nested Multi-line Comments
**Mistake:**
```java
public class Test {
    public static void main(String[] args) {
        /* Outer comment
           /* Inner comment - this causes error */
           More outer comment
        */
    }
}
```

**Error:** Compilation error due to nested multi-line comments

**Solution:** Use single-line comments inside multi-line comments:
```java
/* Outer comment
   // Inner comment - this works
   More outer comment
*/
```

### 16. Unclosed Comments
**Mistake:**
```java
public class Test {
    public static void main(String[] args) {
        /* This comment is never closed
        System.out.println("Hello");
    }
}
```

**Error:** `Test.java:5: error: reached end of file while parsing`

**Solution:** Ensure all comments are properly closed.

## 🚀 Execution Mistakes

### 17. Wrong Class Name in java Command
**Mistake:**
```bash
# File: HelloWorld.java
javac HelloWorld.java
java helloworld  # Wrong case
```

**Error:** `Error: Could not find or load main class helloworld`

**Solution:** Use exact class name (case-sensitive):
```bash
java HelloWorld
```

### 18. Running from Wrong Directory
**Mistake:**
```bash
# File structure: src/com/example/Test.java
cd src
javac com/example/Test.java
java com.example.Test  # Classpath issue
```

**Error:** `Error: Could not find or load main class com.example.Test`

**Solution:** Set classpath correctly:
```bash
java -cp . com.example.Test
```

## 📋 Best Practices to Avoid Mistakes

### 1. Use IDE Features
- **Auto-completion**: Reduces typos
- **Syntax highlighting**: Catches errors early
- **Code templates**: Ensures correct syntax

### 2. Follow Naming Conventions
- **Classes**: PascalCase (e.g., `HelloWorld`)
- **Methods**: camelCase (e.g., `calculateSum`)
- **Variables**: camelCase (e.g., `userName`)
- **Constants**: UPPER_SNAKE_CASE (e.g., `MAX_SIZE`)

### 3. Initialize Variables
```java
// Bad
String name;
System.out.println(name.length());  // Potential NPE

// Good
String name = "";
System.out.println(name.length());  // Safe
```

### 4. Use Proper Exception Handling
```java
// Bad
int result = Integer.parseInt(input);

// Good
try {
    int result = Integer.parseInt(input);
} catch (NumberFormatException e) {
    System.out.println("Invalid input: " + input);
}
```

### 5. Validate Array Indices
```java
// Bad
for (int i = 0; i <= arr.length; i++) {
    System.out.println(arr[i]);  // ArrayIndexOutOfBoundsException
}

// Good
for (int i = 0; i < arr.length; i++) {
    System.out.println(arr[i]);
}
```

### 6. Compare Objects Correctly
```java
// Bad
if (str1 == str2) { ... }

// Good
if (str1.equals(str2)) { ... }
```

### 7. Use Enhanced For Loop
```java
// Traditional
for (int i = 0; i < list.size(); i++) {
    String item = list.get(i);
    System.out.println(item);
}

// Enhanced (better)
for (String item : list) {
    System.out.println(item);
}
```

---

## 🔍 Debugging Tips

1. **Read error messages carefully** - They often tell you exactly what's wrong
2. **Check line numbers** - Errors usually point to the exact location
3. **Use print statements** - Debug by printing variable values
4. **Use debugger** - Step through code execution
5. **Simplify the problem** - Create minimal test case
6. **Check common mistakes first** - Semicolons, brackets, spelling

---

## 📝 Quick Checklist Before Running Code

- [ ] Class name matches filename (for public classes)
- [ ] main() method has correct signature
- [ ] All statements end with semicolons
- [ ] All brackets are balanced
- [ ] Variables are initialized before use
- [ ] Array indices are within bounds
- [ ] Objects are checked for null before use
- [ ] Import statements are correct
- [ ] Package structure matches directory structure

Remember: Everyone makes mistakes. The key is to learn from them and develop good coding habits!
