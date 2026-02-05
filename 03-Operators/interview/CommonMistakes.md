# Common Mistakes in Operators

## 🚫 Compilation Errors

### 1. Using == for String Comparison
**Mistake:**
```java
String s1 = "Hello";
String s2 = new String("Hello");
if (s1 == s2) {  // Wrong!
    System.out.println("Equal");
}
```

**Issue:** Compiles but gives wrong result (compares references, not values)

**Solution:** Use equals() method:
```java
if (s1.equals(s2)) {  // Correct!
    System.out.println("Equal");
}
```

### 2. Division by Zero
**Mistake:**
```java
int a = 10;
int b = 0;
int result = a / b;  // Runtime exception
```

**Error:** `ArithmeticException: / by zero`

**Solution:** Check before division:
```java
int result = (b != 0) ? a / b : 0;
```

### 3. Invalid Cast in Ternary
**Mistake:**
```java
boolean flag = true;
Object result = flag ? 10 : "hello";  // Compilation error
```

**Error:** `incompatible types: bad conditional expression types`

**Solution:** Use compatible types:
```java
Object result = flag ? Integer.valueOf(10) : "hello";
```

### 4. Using Assignment Instead of Comparison
**Mistake:**
```java
if (x = 5) {  // Compilation error
    System.out.println("x is 5");
}
```

**Error:** `incompatible types: unexpected return value`

**Solution:** Use comparison operator:
```java
if (x == 5) {  // Correct!
    System.out.println("x is 5");
}
```

## 🔍 Runtime Errors

### 5. Integer Overflow
**Mistake:**
```java
int max = Integer.MAX_VALUE;
int overflowed = max + 1;  // Becomes negative
System.out.println(overflowed);  // Prints -2147483648
```

**Issue:** Silent overflow without error

**Solution:** Use larger type or check before operation:
```java
long safe = (long) max + 1;
// or
if (max != Integer.MAX_VALUE) {
    int safe = max + 1;
}
```

### 6. Floating-Point Precision Issues
**Mistake:**
```java
double a = 0.1 + 0.2;
double b = 0.3;
if (a == b) {  // False!
    System.out.println("Equal");
}
```

**Issue:** Binary representation causes precision loss

**Solution:** Use epsilon comparison:
```java
if (Math.abs(a - b) < 0.0001) {
    System.out.println("Equal");
}
```

### 7. NullPointerException in Short-Circuit
**Mistake:**
```java
String str = null;
if (str != null && str.length() > 0) {  // Safe
    System.out.println(str.length());
}

if (str.length() > 0 && str != null) {  // NullPointerException!
    System.out.println(str.length());
}
```

**Issue:** Order matters in short-circuit evaluation

**Solution:** Put null check first:
```java
if (str != null && str.length() > 0) {
    System.out.println(str.length());
}
```

## 🏗️ Logical Errors

### 8. Confusing && and ||
**Mistake:**
```java
int age = 25;
boolean isStudent = false;
// Want: discount if age < 18 OR is student
if (age < 18 && isStudent) {  // Wrong logic!
    System.out.println("Discount");
}
```

**Issue:** Used AND instead of OR

**Solution:** Use correct logical operator:
```java
if (age < 18 || isStudent) {  // Correct!
    System.out.println("Discount");
}
```

### 9. Operator Precedence Issues
**Mistake:**
```java
int result = 10 + 5 * 2;  // 20, not 30
```

**Issue:** Multiplication has higher precedence than addition

**Solution:** Use parentheses to clarify:
```java
int result = (10 + 5) * 2;  // 30
```

### 10. Bitwise vs Logical Operators
**Mistake:**
```java
boolean a = true;
boolean b = false;
if (a & b) {  // Always evaluates both operands
    System.out.println("Both true");
}
```

**Issue:** Used bitwise AND instead of logical AND

**Solution:** Use logical operators for boolean:
```java
if (a && b) {  // Short-circuits
    System.out.println("Both true");
}
```

### 11. Modulus with Negative Numbers
**Mistake:**
```java
int result = -10 % 3;  // Expecting 1, but gets -1
```

**Issue:** Result has same sign as dividend

**Solution:** Understand the behavior or use Math.abs():
```java
int result = Math.abs(-10 % 3);  // 1
```

## 📦 Assignment Mistakes

### 12. Post-increment vs Pre-increment
**Mistake:**
```java
int x = 5;
int y = x++;  // y = 5, x = 6
int z = ++x;  // z = 7, x = 7
```

**Issue:** Confusion about when increment happens

**Solution:** Understand the difference:
```java
int x = 5;
int y = x++;  // y gets old value (5), then x becomes 6
int z = ++x;  // x becomes 7 first, then z gets new value (7)
```

### 13. Compound Assignment Type Issues
**Mistake:**
```java
byte b = 100;
b += 50;  // b becomes -106 (overflow)
```

**Issue:** Overflow in compound assignment

**Solution:** Check range or use larger type:
```java
int result = b + 50;
if (result >= Byte.MIN_VALUE && result <= Byte.MAX_VALUE) {
    b = (byte) result;
}
```

### 14. Chained Assignment Pitfalls
**Mistake:**
```java
int a, b, c;
a = b = c = 10;  // All get 10
```

**Issue:** Can be confusing with different types

**Solution:** Be explicit about types:
```java
int a, b, c;
c = 10;
b = c;
a = b;
```

## ⚡ Bitwise Mistakes

### 15. Signed vs Unsigned Right Shift
**Mistake:**
```java
int negative = -1;
int shifted = negative >> 1;  // Still -1 (sign extension)
```

**Issue:** Expected positive result

**Solution:** Use unsigned right shift:
```java
int shifted = negative >>> 1;  // 2147483647
```

### 16. Bitwise Operations on Wrong Types
**Mistake:**
```java
long large = 0xFFFFFFFFFFFFFFFFL;
int result = large & 0xFF;  // Compilation error
```

**Error:** `possible lossy conversion`

**Solution:** Use appropriate types:
```java
long result = large & 0xFFL;
```

### 17. Confusing Bitwise and Logical Operators
**Mistake:**
```java
boolean a = true, b = false;
if (a | b) {  // Always evaluates both
    System.out.println("True");
}
```

**Issue:** Used bitwise OR instead of logical OR

**Solution:** Use logical operators for boolean:
```java
if (a || b) {  // Short-circuits
    System.out.println("True");
}
```

## ❓ Ternary Operator Mistakes

### 18. Complex Nested Ternary
**Mistake:**
```java
String grade = (score >= 90) ? "A" : 
              (score >= 80) ? "B" : 
              (score >= 70) ? "C" : 
              (score >= 60) ? "D" : "F";  // Hard to read
```

**Issue:** Poor readability

**Solution:** Use if-else for complex logic:
```java
String grade;
if (score >= 90) {
    grade = "A";
} else if (score >= 80) {
    grade = "B";
} else if (score >= 70) {
    grade = "C";
} else if (score >= 60) {
    grade = "D";
} else {
    grade = "F";
}
```

### 19. Side Effects in Ternary
**Mistake:**
```java
int x = 5;
String result = (x++ > 5) ? "Big" : "Small";  // Side effect
```

**Issue:** Increment happens regardless of condition

**Solution:** Avoid side effects:
```java
int x = 5;
String result = (x > 5) ? "Big" : "Small";
x++;
```

### 20. Type Inference Issues
**Mistake:**
```java
int a = 10;
double b = 20.5;
Object result = (true) ? a : b;  // Result is Double
```

**Issue:** Unexpected type promotion

**Solution:** Be explicit about types:
```java
Object result = (true) ? (double)a : b;
```

## 🚀 Performance Mistakes

### 21. Inefficient String Concatenation
**Mistake:**
```java
String result = "";
for (int i = 0; i < 1000; i++) {
    result += i;  // Creates many String objects
}
```

**Issue:** Poor performance due to multiple object creation

**Solution:** Use StringBuilder:
```java
StringBuilder sb = new StringBuilder();
for (int i = 0; i < 1000; i++) {
    sb.append(i);
}
String result = sb.toString();
```

### 22. Unnecessary Object Creation
**Mistake:**
```java
for (int i = 0; i < 100; i++) {
    Integer num = new Integer(i);  // Unnecessary object creation
}
```

**Issue:** Creates unnecessary objects

**Solution:** Use valueOf() or autoboxing:
```java
for (int i = 0; i < 100; i++) {
    Integer num = i;  // Uses cache where possible
}
```

### 23. Using Wrong Operator for Performance
**Mistake:**
```java
int result = number * 2;  // Slower than shift for powers of 2
int result2 = number / 2; // Slower than shift for powers of 2
```

**Issue:** Not using bitwise optimization

**Solution:** Use bit shifts for powers of 2:
```java
int result = number << 1;  // Multiply by 2
int result2 = number >> 1; // Divide by 2
```

## 💡 Best Practices to Avoid Mistakes

### 1. Use Parentheses for Clarity
```java
int result = (a + b) * c;  // Clear intent
```

### 2. Use equals() for Object Comparison
```java
if (str1.equals(str2)) {  // Correct string comparison
```

### 3. Check for Null Before Operations
```java
if (obj != null && obj.method()) {  // Safe
```

### 4. Use Appropriate Data Types
```java
long bigNumber = 10000000000L;  // Use long for large numbers
```

### 5. Handle Floating-Point Precision
```java
if (Math.abs(a - b) < EPSILON) {  // Epsilon comparison
```

### 6. Avoid Side Effects in Conditions
```java
// Bad: if (x++ > 5)
// Good: if (x > 5) { x++; }
```

### 7. Use StringBuilder for String Building
```java
StringBuilder sb = new StringBuilder();
sb.append("Hello").append(" World");
```

---

## 🔍 Debugging Tips

1. **Print operator precedence**: Add parentheses to verify evaluation order
2. **Check types**: Verify you're comparing compatible types
3. **Test edge cases**: Zero, negative numbers, maximum values
4. **Use debugger**: Step through complex expressions
5. **Print intermediate results**: Break down complex expressions
6. **Watch for overflow**: Test with large numbers
7. **Verify null checks**: Ensure null checks come first

---

## 📝 Quick Checklist Before Running Code

- [ ] Using equals() for object comparison
- [ ] Checked for division by zero
- [ ] Handled integer overflow
- [ ] Used correct logical operators
- [ ] Added parentheses for clarity
- [ ] Checked null before method calls
- [ ] Used appropriate data types
- [ ] Avoided side effects in conditions
- [ ] Considered floating-point precision
- [ ] Used efficient string operations

Remember: Understanding these common mistakes will help you write more robust and error-free Java code!
