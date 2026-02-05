# Operators Interview Questions

## 🎯 Core Concepts

### Q1. What are the different types of operators in Java?
**Answer:** Java provides several types of operators:
- **Arithmetic Operators**: +, -, *, /, % (addition, subtraction, multiplication, division, modulus)
- **Relational Operators**: ==, !=, >, <, >=, <= (comparison operations)
- **Logical Operators**: &&, ||, !, &, |, ^ (boolean operations)
- **Bitwise Operators**: &, |, ^, ~, <<, >>, >>> (bit manipulation)
- **Assignment Operators**: =, +=, -=, *=, /=, %=, etc. (value assignment)
- **Unary Operators**: +, -, ++, --, !, ~ (single operand operations)
- **Ternary Operator**: ? : (conditional operator)

### Q2. What is the difference between == and equals()?
**Answer:**
- **==**: Compares references for objects, values for primitives
- **equals()**: Compares content/values for objects
- **Example**: `new String("test") == "test"` is false, but `new String("test").equals("test")` is true

### Q3. What is operator precedence in Java?
**Answer:** Operator precedence determines the order of evaluation (highest to lowest):
1. Postfix: expr++, expr--
2. Unary: ++expr, --expr, +expr, -expr, ~, !
3. Multiplicative: *, /, %
4. Additive: +, -
5. Shift: <<, >>, >>>
6. Relational: <, >, <=, >=, instanceof
7. Equality: ==, !=
8. Bitwise AND: &
9. Bitwise XOR: ^
10. Bitwise OR: |
11. Logical AND: &&
12. Logical OR: ||
13. Ternary: ? :
14. Assignment: =, +=, -=, *=, /=, %=, etc.

## 🔧 Arithmetic Operators

### Q4. What is the difference between integer division and floating-point division?
**Answer:**
- **Integer Division**: Truncates decimal part, e.g., `10 / 3 = 3`
- **Floating-point Division**: Preserves decimal part, e.g., `10.0 / 3.0 = 3.333...`

### Q5. What does the modulus operator (%) do with negative numbers?
**Answer:** The result has the same sign as the dividend:
- `10 % 3 = 1`
- `-10 % 3 = -1`
- `10 % -3 = 1`
- `-10 % -3 = -1`

### Q6. What is integer overflow and how can you prevent it?
**Answer:** Integer overflow occurs when a calculation exceeds the maximum value a data type can hold:
- **Example**: `Integer.MAX_VALUE + 1 = Integer.MIN_VALUE`
- **Prevention**: Use larger data types (long) or check before operation
- **Detection**: Use `Math.addExact()`, `Math.multiplyExact()` methods

## 🔍 Relational Operators

### Q7. What is the difference between && and &?
**Answer:**
- **&& (Logical AND)**: Short-circuits (doesn't evaluate right operand if left is false)
- **& (Bitwise AND)**: Always evaluates both operands
- **Performance**: && is faster when left operand is false

### Q8. What is short-circuit evaluation?
**Answer:** Short-circuit evaluation means the JVM stops evaluating as soon as the result is determined:
- **&&**: If left operand is false, right operand is not evaluated
- **||**: If left operand is true, right operand is not evaluated
- **Use Case**: Preventing null pointer exceptions: `if (str != null && str.length() > 0)`

### Q9. How do you compare strings correctly in Java?
**Answer:** Use `equals()` or `equalsIgnoreCase()`:
```java
String s1 = "Hello";
String s2 = new String("Hello");
s1.equals(s2);        // true
s1.equalsIgnoreCase(s2); // true
s1 == s2;             // false (different objects)
```

## ⚡ Bitwise Operators

### Q10. What are bitwise operators used for?
**Answer:** Common uses include:
- **Flags and permissions**: Combining multiple boolean values
- **Performance optimization**: Faster multiplication/division by powers of 2
- **Color manipulation**: Extracting RGB components
- **Network programming**: IP address calculations
- **Encryption**: Simple XOR encryption

### Q11. What is the difference between >> and >>>?
**Answer:**
- **>> (Signed right shift)**: Preserves sign bit (sign extension)
- **>>> (Unsigned right shift)**: Fills with zeros (zero extension)
- **Example**: `-1 >> 1 = -1`, but `-1 >>> 1 = 2147483647`

### Q12. How do you check if a number is a power of 2 using bitwise operations?
**Answer:** A number is a power of 2 if it has exactly one bit set:
```java
boolean isPowerOf2 = (n > 0) && ((n & (n - 1)) == 0);
```

### Q13. How do you count the number of set bits in an integer?
**Answer:** Use Brian Kernighan's algorithm:
```java
int count = 0;
while (n != 0) {
    n &= (n - 1);  // Clear the least significant set bit
    count++;
}
```

## 🔄 Assignment Operators

### Q14. What is the difference between `i++` and `++i`?
**Answer:**
- **i++ (Post-increment)**: Returns current value, then increments
- **++i (Pre-increment)**: Increments first, then returns new value
- **Example**: `int x = 5; int y = x++; // y = 5, x = 6`
- **Example**: `int x = 5; int y = ++x; // y = 6, x = 6`

### Q15. What are compound assignment operators?
**Answer:** Compound assignment operators combine an operation with assignment:
- `+=`, `-=`, `*=`, `/=`, `%=`
- `&=`, `|=`, `^=`, `<<=`, `>>=`, `>>>=`
- **Example**: `x += 5` is equivalent to `x = x + 5`

### Q16. What happens when you use compound assignment with different types?
**Answer:** Implicit casting occurs:
```java
byte b = 100;
b += 50;  // Equivalent to: b = (byte)(b + 50);
```

## ❓ Ternary Operator

### Q17. What is the ternary operator and when should you use it?
**Answer:** The ternary operator is a conditional operator with three operands:
```java
condition ? value_if_true : value_if_false;
```
**Use when**: Simple conditional assignment, improves readability for simple conditions
**Avoid when**: Complex nested conditions, side effects

### Q18. Can you nest ternary operators?
**Answer:** Yes, but it's often discouraged for readability:
```java
String grade = (score >= 90) ? "A" : 
              (score >= 80) ? "B" : 
              (score >= 70) ? "C" : "F";
```

### Q19. What type does a ternary expression return?
**Answer:** The result type is determined by the types of the second and third operands:
- **Same types**: Returns that type
- **Different types**: Promoted to common type
- **Numeric and String**: Compilation error

## 🚀 Advanced Questions

### Q20. How does Java handle operator overloading?
**Answer:** Java does not support user-defined operator overloading except for:
- **String concatenation**: `+` operator is overloaded for String
- **Built-in types**: Operators are predefined for primitive types

### Q21. What is the instanceof operator used for?
**Answer:** The `instanceof` operator checks if an object is an instance of a specific class or interface:
```java
if (obj instanceof String) {
    String str = (String) obj;
}
```

### Q22. How do you implement a custom comparison using operators?
**Answer:** You can't overload operators, but you can:
- Implement `Comparable` interface for natural ordering
- Implement `Comparator` for custom ordering
- Use `compareTo()` method which returns negative, zero, or positive

### Q23. What are the rules for type promotion in arithmetic expressions?
**Answer:**
- **byte, short, char**: Promoted to int
- **If any operand is long**: Entire expression promoted to long
- **If any operand is float**: Entire expression promoted to float
- **If any operand is double**: Entire expression promoted to double

### Q24. How do you handle floating-point precision issues?
**Answer:**
- Use `BigDecimal` for financial calculations
- Use epsilon comparison: `Math.abs(a - b) < 0.0001`
- Avoid direct equality comparison for floating-point numbers

### Q25. What is the difference between | and || for boolean operands?
**Answer:**
- **| (Bitwise OR)**: Always evaluates both operands
- **|| (Logical OR)**: Short-circuits (stops if left is true)
- **Performance**: || is faster when left is true
- **Side effects**: | executes both, || may not

---

## 💡 Interview Tips

1. **Know precedence**: Understand operator evaluation order
2. **Practice bit manipulation**: Common interview topic
3. **Understand short-circuiting**: Important for optimization
4. **Know type promotion rules**: Prevent unexpected results
5. **Practice string comparison**: Common source of bugs
6. **Remember overflow issues**: Important for numeric calculations
7. **Use ternary appropriately**: Don't overcomplicate

---

## 📝 Quick Reference

| Category | Operators | Example |
|----------|-----------|---------|
| Arithmetic | +, -, *, /, % | `a + b` |
| Relational | ==, !=, >, <, >=, <= | `a > b` |
| Logical | &&, ||, !, &, |, ^ | `a && b` |
| Bitwise | &, |, ^, ~, <<, >>, >>> | `a & b` |
| Assignment | =, +=, -=, *=, /=, %= | `a += b` |
| Unary | +, -, ++, --, !, ~ | `++a` |
| Ternary | ? : | `a > b ? a : b` |

---

## 🎯 Common Mistakes to Avoid

1. **Using == for string comparison** - use equals()
2. **Integer overflow** - check bounds or use larger types
3. **Floating-point equality** - use epsilon comparison
4. **Confusing && and &** - understand short-circuiting
5. **Complex nested ternary** - use if-else instead
6. **Forgetting operator precedence** - use parentheses
7. **Mixing types without casting** - understand promotion
