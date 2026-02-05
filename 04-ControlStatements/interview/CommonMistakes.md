# Common Mistakes with Control Statements

## 1. Missing Break in Switch Statements

### Mistake
```java
switch (day) {
    case 1:
        System.out.println("Monday");
    case 2:
        System.out.println("Tuesday");
        break;
}
```

### Problem
Missing `break` causes fall-through, executing both cases.

### Solution
```java
switch (day) {
    case 1:
        System.out.println("Monday");
        break;
    case 2:
        System.out.println("Tuesday");
        break;
}
```

### Best Practice
Always include `break` unless fall-through is intentional. Add comments when fall-through is purposeful:
```java
case 1:
case 2:
    // Fall-through intentional
    System.out.println("Weekday");
    break;
```

## 2. Off-by-One Errors in Loops

### Mistake
```java
for (int i = 0; i <= array.length; i++) {
    System.out.println(array[i]); // ArrayIndexOutOfBoundsException
}
```

### Problem
Using `<=` instead of `<` causes index out of bounds.

### Solution
```java
for (int i = 0; i < array.length; i++) {
    System.out.println(array[i]);
}
```

### Best Practice
Use enhanced for loop when possible:
```java
for (int element : array) {
    System.out.println(element);
}
```

## 3. Infinite Loops

### Mistake
```java
int i = 0;
while (i < 10) {
    System.out.println(i);
    // Missing i++
}
```

### Problem
Loop condition never becomes false, causing infinite loop.

### Solution
```java
int i = 0;
while (i < 10) {
    System.out.println(i);
    i++;
}
```

### Best Practice
Always ensure loop variables are updated:
```java
for (int i = 0; i < 10; i++) {
    System.out.println(i);
}
```

## 4. Using == Instead of equals() for Objects

### Mistake
```java
String str1 = new String("Hello");
String str2 = new String("Hello");
if (str1 == str2) {
    System.out.println("Equal"); // Never executes
}
```

### Problem
`==` compares object references, not content.

### Solution
```java
if (str1.equals(str2)) {
    System.out.println("Equal"); // Executes
}
```

### Best Practice
Always use `equals()` for object comparison, and check for null:
```java
if (str1 != null && str1.equals(str2)) {
    System.out.println("Equal");
}
```

## 5. Forgetting Braces for Single Statements

### Mistake
```java
if (condition)
    System.out.println("True");
    System.out.println("Always executes"); // Not part of if
```

### Problem
Indentation doesn't determine block scope.

### Solution
```java
if (condition) {
    System.out.println("True");
    System.out.println("Only executes when true");
}
```

### Best Practice
Always use braces, even for single statements:
```java
if (condition) {
    doSomething();
}
```

## 6. Incorrect Loop Variable Scope

### Mistake
```java
for (int i = 0; i < 10; i++) {
    // Some code
}
System.out.println(i); // Compile error: i not in scope
```

### Problem
Loop variable is only accessible within the loop.

### Solution
```java
int i;
for (i = 0; i < 10; i++) {
    // Some code
}
System.out.println(i); // Accessible
```

### Best Practice
Declare variables in the smallest possible scope:
```java
for (int i = 0; i < 10; i++) {
    int result = calculate(i);
    System.out.println(result);
}
// result is not needed outside the loop
```

## 7. Switch Statement with Non-Constant Values

### Mistake
```java
int x = 5;
int y = 10;
switch (x) {
    case y: // Compile error: case expressions must be constant
        System.out.println("Equal");
        break;
}
```

### Problem
Switch cases must be compile-time constants.

### Solution
```java
switch (x) {
    case 10: // Constant value
        System.out.println("Equal");
        break;
}
```

### Best Practice
Use if-else for variable comparisons:
```java
if (x == y) {
    System.out.println("Equal");
}
```

## 8. Modifying Collection While Iterating

### Mistake
```java
List<String> list = new ArrayList<>();
list.add("A");
list.add("B");
list.add("C");

for (String item : list) {
    if (item.equals("B")) {
        list.remove(item); // ConcurrentModificationException
    }
}
```

### Problem
Cannot modify collection while using enhanced for loop.

### Solution
```java
Iterator<String> iterator = list.iterator();
while (iterator.hasNext()) {
    String item = iterator.next();
    if (item.equals("B")) {
        iterator.remove(); // Safe removal
    }
}
```

### Best Practice
Use Iterator for safe modification or create a new collection:
```java
List<String> toRemove = new ArrayList<>();
for (String item : list) {
    if (item.equals("B")) {
        toRemove.add(item);
    }
}
list.removeAll(toRemove);
```

## 9. Incorrect Use of Continue

### Mistake
```java
for (int i = 0; i < 10; i++) {
    if (i % 2 == 0) {
        continue;
    }
    System.out.println(i);
    // This code is skipped for even numbers
}
```

### Problem
Continue skips to next iteration, potentially missing important code.

### Solution
```java
for (int i = 0; i < 10; i++) {
    if (i % 2 == 0) {
        continue;
    }
    System.out.println(i);
    // This only executes for odd numbers
}
```

### Best Practice
Use if-else instead of continue when logic is clearer:
```java
for (int i = 0; i < 10; i++) {
    if (i % 2 != 0) {
        System.out.println(i);
    }
}
```

## 10. Dead Code After Return/Break

### Mistake
```java
if (condition) {
    return;
    System.out.println("Unreachable code"); // Never executes
}
```

### Problem
Code after return/break is unreachable.

### Solution
```java
if (condition) {
    System.out.println("Before return");
    return;
}
System.out.println("After if");
```

### Best Practice
Structure code to avoid unreachable code:
```java
if (!condition) {
    System.out.println("After if");
    return;
}
System.out.println("Before return");
```

## 11. Incorrect Loop Termination Condition

### Mistake
```java
while (input != -1) {
    input = scanner.nextInt();
    // Process input
}
// Process -1 as well
```

### Problem
Sentinel value is processed like regular input.

### Solution
```java
while (true) {
    input = scanner.nextInt();
    if (input == -1) {
        break;
    }
    // Process input
}
```

### Best Practice
Check sentinel value before processing:
```java
input = scanner.nextInt();
while (input != -1) {
    // Process input
    input = scanner.nextInt();
}
```

## 12. Nested Loop Performance Issues

### Mistake
```java
for (int i = 0; i < list1.size(); i++) {
    for (int j = 0; j < list2.size(); j++) {
        // O(n*m) complexity
        if (list1.get(i).equals(list2.get(j))) {
            // Found match
        }
    }
}
```

### Problem
Inefficient nested loops for large collections.

### Solution
```java
Set<String> set2 = new HashSet<>(list2);
for (String item : list1) {
    if (set2.contains(item)) {
        // O(n+m) complexity
        // Found match
    }
}
```

### Best Practice
Use appropriate data structures to optimize lookups.

## 13. Incorrect Use of do-while

### Mistake
```java
do {
    System.out.println("Enter a positive number:");
    number = scanner.nextInt();
} while (number <= 0);
// Always executes at least once, even if input is already valid
```

### Problem
do-while always executes once, even when unnecessary.

### Solution
```java
System.out.println("Enter a positive number:");
number = scanner.nextInt();
while (number <= 0) {
    System.out.println("Invalid! Enter a positive number:");
    number = scanner.nextInt();
}
```

### Best Practice
Use while when you might not need to execute:
```java
if (needsInput) {
    do {
        // Get input
    } while (!isValid(input));
}
```

## 14. Switch Statement with Wrong Data Types

### Mistake
```java
long value = 5L;
switch (value) { // Compile error: long not allowed
    case 5L:
        break;
}
```

### Problem
Switch only works with specific data types.

### Solution
```java
long value = 5L;
if (value == 5L) {
    // Handle case
}
```

### Best Practice
Use switch only with supported types: byte, short, char, int, String, enum.

## 15. Complex Nested Conditions

### Mistake
```java
if (a > b && c < d || e == f && g != h || i > j) {
    // Hard to understand logic
}
```

### Problem
Complex conditions are hard to read and maintain.

### Solution
```java
boolean condition1 = (a > b && c < d);
boolean condition2 = (e == f && g != h);
boolean condition3 = (i > j);

if (condition1 || condition2 || condition3) {
    // Clearer logic
}
```

### Best Practice
Break complex conditions into meaningful boolean variables.

## 16. Forgetting Default Case in Switch

### Mistake
```java
switch (option) {
    case 1:
        // Handle option 1
        break;
    case 2:
        // Handle option 2
        break;
    // No default case
}
```

### Problem
Unexpected values are not handled.

### Solution
```java
switch (option) {
    case 1:
        // Handle option 1
        break;
    case 2:
        // Handle option 2
        break;
    default:
        // Handle unexpected values
        throw new IllegalArgumentException("Invalid option: " + option);
}
```

### Best Practice
Always include default case for robust error handling.

## 17. Incorrect Use of Labeled Break/Continue

### Mistake
```java
outer: for (int i = 0; i < 3; i++) {
    for (int j = 0; j < 3; j++) {
        if (i == 1 && j == 1) {
            break outer; // Breaks outer loop
        }
    }
    // This code is skipped when i=1,j=1
}
```

### Problem
Labeled break/continue can be confusing.

### Solution
```java
boolean found = false;
for (int i = 0; i < 3 && !found; i++) {
    for (int j = 0; j < 3; j++) {
        if (i == 1 && j == 1) {
            found = true;
            break;
        }
    }
}
```

### Best Practice
Use flags instead of labels when possible for clarity.

## 18. Modifying Loop Counter Inside Loop

### Mistake
```java
for (int i = 0; i < 10; i++) {
    System.out.println(i);
    i++; // Modifying loop counter
}
```

### Problem
Modifying loop counter can cause unexpected behavior.

### Solution
```java
for (int i = 0; i < 10; i += 2) {
    System.out.println(i);
}
```

### Best Practice
Let the loop control its own counter or use while loop for complex logic.

## 19. Incorrect Null Handling

### Mistake
```java
String str = null;
if (str.equals("Hello")) { // NullPointerException
    System.out.println("Hello");
}
```

### Problem
Calling methods on null objects causes exceptions.

### Solution
```java
String str = null;
if ("Hello".equals(str)) { // Safe comparison
    System.out.println("Hello");
}
```

### Best Practice
Always check for null before method calls:
```java
if (str != null && str.equals("Hello")) {
    System.out.println("Hello");
}
```

## 20. Inefficient String Comparison in Loops

### Mistake
```java
for (String item : list) {
    if (item.toString().equals("target")) { // toString() called unnecessarily
        // Found match
    }
}
```

### Problem
Unnecessary method calls in loop conditions.

### Solution
```java
String target = "target";
for (String item : list) {
    if (item.equals(target)) {
        // Found match
    }
}
```

### Best Practice
Cache values outside loops when possible.

## Prevention Strategies

### Code Review Checklist
- [ ] All switch cases have break (intentional fall-through commented)
- [ ] Loop conditions use correct comparison operators
- [ ] Objects compared with equals(), not ==
- [ ] Braces used for all control statements
- [ ] Variables declared in appropriate scope
- [ ] Collections not modified while iterating
- [ ] Default cases included in switch statements
- [ ] Null checks before method calls
- [ ] Complex conditions broken into readable parts
- [ ] Loop counters not modified inside loops

### Testing Strategies
1. **Boundary Testing**: Test with minimum, maximum, and boundary values
2. **Edge Case Testing**: Test with empty collections, null values
3. **Path Testing**: Test all possible execution paths
4. **Performance Testing**: Check for infinite loops and performance issues

### Development Best Practices
1. **Use IDE Warnings**: Enable compiler warnings for potential issues
2. **Static Analysis**: Use tools like SonarQube or PMD
3. **Unit Testing**: Write tests for all control flow scenarios
4. **Code Reviews**: Have peers review control statement usage
5. **Documentation**: Document complex control flow logic

### Refactoring Guidelines
1. **Extract Method**: Move complex control logic to separate methods
2. **Replace Conditional with Polymorphism**: Use polymorphism for complex conditionals
3. **Introduce Parameter Object**: Replace long parameter lists with objects
4. **Replace Magic Numbers**: Use constants instead of literal values
5. **Simplify Conditions**: Break complex boolean expressions into named variables

By avoiding these common mistakes and following best practices, you can write more robust, maintainable, and error-free control statements in Java.
