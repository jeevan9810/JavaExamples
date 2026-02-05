# Control Statements Interview Questions

## Basic Questions

### 1. What are control statements in Java?
Control statements are statements that control the flow of program execution. They include:
- **Selection statements**: if, if-else, switch
- **Iteration statements**: for, while, do-while
- **Jump statements**: break, continue, return

### 2. What is the difference between if-else and switch statements?
**if-else**:
- Can handle complex conditions
- Can work with any data type
- More flexible for complex logic

**switch**:
- More readable for multiple conditions
- Works with byte, short, char, int, String, enum
- Generally more efficient for many conditions
- Fall-through behavior can be useful

### 3. What is the difference between while and do-while loops?
**while loop**:
- Checks condition before execution
- May execute zero times
- Use when condition might be false initially

**do-while loop**:
- Executes at least once
- Checks condition after execution
- Use when you need at least one iteration

### 4. What is the difference between for loop and enhanced for loop?
**Traditional for loop**:
- Provides index access
- Can modify array elements
- More control over iteration

**Enhanced for loop**:
- Simpler syntax
- Read-only access
- Cannot modify array elements
- Less error-prone

### 5. What is the purpose of break and continue statements?
**break**:
- Terminates the current loop
- Exits switch statement
- Can be labeled for nested loops

**continue**:
- Skips current iteration
- Continues with next iteration
- Can be labeled for nested loops

## Intermediate Questions

### 6. What is a labeled break and when would you use it?
A labeled break allows breaking out of nested loops:
```java
outer: for (int i = 0; i < 3; i++) {
    for (int j = 0; j < 3; j++) {
        if (condition) {
            break outer; // Breaks outer loop
        }
    }
}
```
Use when you need to exit multiple loop levels at once.

### 7. What is fall-through in switch statements?
Fall-through occurs when a case doesn't have a break statement:
```java
switch (day) {
    case 1:
    case 2:
    case 3:
        System.out.println("Weekday");
        break;
    case 4:
    case 5:
        System.out.println("Weekend");
        break;
}
```
Useful for grouping multiple cases with the same logic.

### 8. What are switch expressions (Java 14+)?
Switch expressions provide a more concise syntax:
```java
String dayType = switch (day) {
    case 1, 2, 3, 4, 5 -> "Weekday";
    case 6, 7 -> "Weekend";
    default -> "Invalid";
};
```
Features:
- Arrow syntax (->)
- No fall-through
- Can be used as expressions
- Yield keyword for complex blocks

### 9. What is the difference between == and equals() in if statements?
**==**:
- Compares object references
- Works correctly for primitives
- May not work as expected for objects

**equals()**:
- Compares object contents
- Should be overridden for custom classes
- Proper way to compare objects

### 10. What is the ternary operator and when should you use it?
The ternary operator is a compact if-else:
```java
int max = (a > b) ? a : b;
```
Use for:
- Simple conditional assignments
- Improving code readability
- Reducing if-else statements

## Advanced Questions

### 11. What is the difference between continue and break in nested loops?
**break**:
- Exits the current loop
- With label, exits specified loop
- Terminates iteration completely

**continue**:
- Skips current iteration
- Continues with next iteration
- With label, continues specified loop

### 12. How does the enhanced for loop work with collections?
The enhanced for loop uses the Iterator interface internally:
```java
for (String item : list) {
    // Equivalent to:
    Iterator<String> it = list.iterator();
    while (it.hasNext()) {
        String item = it.next();
    }
}
```
Benefits:
- Automatic iterator management
- Cleaner syntax
- Less error-prone

### 13. What are the rules for switch statement cases?
- Case values must be compile-time constants
- Cannot have duplicate case values
- Default case is optional
- Case values must be compatible with switch expression
- String cases are case-sensitive

### 14. What is the difference between return, break, and continue?
**return**:
- Exits the current method
- Can return a value
- Terminates all loops in method

**break**:
- Exits the current loop
- Exits switch statement
- Continues execution after loop

**continue**:
- Skips current iteration
- Continues with next iteration
- Stays within the loop

### 15. How do you handle multiple conditions in if statements?
Use logical operators:
```java
if (condition1 && condition2) { // AND
    // Both true
}

if (condition1 || condition2) { // OR
    // At least one true
}

if (!condition1) { // NOT
    // Condition is false
}
```

## Practical Questions

### 16. How would you find the largest number in an array?
```java
int max = array[0];
for (int num : array) {
    if (num > max) {
        max = num;
    }
}
```

### 17. How would you check if a number is prime?
```java
boolean isPrime = true;
for (int i = 2; i <= Math.sqrt(n); i++) {
    if (n % i == 0) {
        isPrime = false;
        break;
    }
}
```

### 18. How would you reverse a string?
```java
String reversed = "";
for (int i = str.length() - 1; i >= 0; i--) {
    reversed += str.charAt(i);
}
```

### 19. How would you count vowels in a string?
```java
int vowelCount = 0;
for (char c : str.toLowerCase().toCharArray()) {
    if ("aeiou".indexOf(c) != -1) {
        vowelCount++;
    }
}
```

### 20. How would you implement a binary search?
```java
int left = 0, right = array.length - 1;
while (left <= right) {
    int mid = left + (right - left) / 2;
    if (array[mid] == target) {
        return mid;
    } else if (array[mid] < target) {
        left = mid + 1;
    } else {
        right = mid - 1;
    }
}
```

## Edge Cases and Scenarios

### 21. What happens if you forget break in a switch case?
The execution "falls through" to the next case until a break is encountered or the switch ends.

### 22. Can you use continue in a switch statement?
No, continue is only valid within loops (for, while, do-while).

### 23. What is the behavior of infinite loops?
```java
while (true) { // Infinite loop
    // Need break or return to exit
}

for (;;) { // Also infinite
    // Need break or return to exit
}
```

### 24. How do you handle multiple exceptions with control flow?
```java
try {
    // Code that might throw exceptions
} catch (IOException | SQLException e) {
    // Handle multiple exceptions
}
```

### 25. What is the difference between early return and break?
**Early return**:
- Exits the entire method
- Stops all execution in method
- Can return a value

**Break**:
- Exits only the current loop
- Continues method execution
- Cannot return a value

## Performance Questions

### 26. Which is faster: switch or if-else?
For a small number of conditions, if-else might be faster.
For many conditions, switch is generally faster due to:
- Jump table optimization
- Better branch prediction
- Compiler optimizations

### 27. Which loop is most efficient?
- **for loop**: Most efficient for known iterations
- **while loop**: Efficient for unknown iterations
- **enhanced for loop**: Slight overhead but more readable
- **do-while**: Similar to while in performance

### 28. How does break affect performance?
Break can improve performance by:
- Early termination of loops
- Avoiding unnecessary iterations
- Reducing computational overhead

## Best Practices Questions

### 29. What are the best practices for using control statements?
- Keep conditions simple and readable
- Use meaningful variable names
- Avoid deeply nested control structures
- Use switch for multiple discrete values
- Use enhanced for when possible
- Handle edge cases explicitly

### 30. How do you avoid common control statement mistakes?
- Always include break in switch cases (unless intentional)
- Use braces {} even for single statements
- Check for null before equals()
- Use proper loop termination conditions
- Avoid infinite loops without exit conditions

## Code Analysis Questions

### 31. What's wrong with this code?
```java
for (int i = 0; i <= array.length; i++) {
    // ArrayIndexOutOfBoundsException at i = array.length
}
```
Should be `i < array.length`

### 32. What's the output of this code?
```java
for (int i = 0; i < 3; i++) {
    for (int j = 0; j < 3; j++) {
        if (i == 1 && j == 1) {
            break;
        }
        System.out.println(i + "," + j);
    }
}
```
Output: 0,0 0,1 0,2 1,0 2,0 2,1 2,2

### 33. What's the output of this switch?
```java
int x = 2;
switch (x) {
    case 1:
        System.out.println("One");
    case 2:
        System.out.println("Two");
    case 3:
        System.out.println("Three");
        break;
    default:
        System.out.println("Default");
}
```
Output: Two Three (due to fall-through)

## Java 8+ Features

### 34. How do control statements work with streams?
```java
// Filter using stream
list.stream()
    .filter(item -> item > 10)
    .forEach(System.out::println);

// Traditional approach
for (int item : list) {
    if (item > 10) {
        System.out.println(item);
    }
}
```

### 35. What are the advantages of switch expressions over traditional switch?
- More concise syntax
- No fall-through behavior
- Can be used as expressions
- Better type safety
- Pattern matching support (Java 17+)

## Testing and Debugging

### 36. How do you debug control flow issues?
- Use breakpoints at control statement boundaries
- Print variable values before and after conditions
- Use debuggers to trace execution path
- Test edge cases and boundary conditions
- Use logging for complex control flows

### 37. What are common control statement bugs?
- Off-by-one errors in loops
- Missing break in switch statements
- Incorrect comparison operators
- Infinite loops
- Unreachable code after return/break

## Real-World Scenarios

### 38. How would you implement menu-driven programming?
```java
while (true) {
    showMenu();
    int choice = getUserChoice();
    switch (choice) {
        case 1: processOption1(); break;
        case 2: processOption2(); break;
        case 3: return; // Exit
        default: System.out.println("Invalid choice");
    }
}
```

### 39. How would you validate user input?
```java
do {
    System.out.print("Enter age (1-120): ");
    age = scanner.nextInt();
    if (age < 1 || age > 120) {
        System.out.println("Invalid age!");
    }
} while (age < 1 || age > 120);
```

### 40. How would you process data until a condition is met?
```java
while (!isDataValid(data)) {
    data = processData(data);
    if (attempts++ > MAX_ATTEMPTS) {
        throw new RuntimeException("Processing failed");
    }
}
```

## Summary

Control statements are fundamental to Java programming and understanding them thoroughly is essential for:
- Writing efficient and readable code
- Implementing complex business logic
- Handling user interactions
- Processing data and collections
- Creating robust and maintainable applications

Mastering control statements involves understanding:
- Syntax and behavior of each statement type
- When to use each type appropriately
- Performance implications
- Common pitfalls and how to avoid them
- Best practices for clean and maintainable code
