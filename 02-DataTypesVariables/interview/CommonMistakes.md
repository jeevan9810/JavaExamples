# Common Mistakes in Data Types & Variables

## 🚫 Compilation Errors

### 1. Missing L Suffix for Long Literals
**Mistake:**
```java
long bigNumber = 123456789012345;  // Compilation error
```

**Error:** `integer number too large`

**Solution:** Add L suffix:
```java
long bigNumber = 123456789012345L;
```

### 2. Missing F Suffix for Float Literals
**Mistake:**
```java
float pi = 3.14;  // Compilation error
```

**Error:** `possible lossy conversion from double to float`

**Solution:** Add F suffix:
```java
float pi = 3.14f;
```

### 3. Using Uninitialized Local Variables
**Mistake:**
```java
public void method() {
    int x;
    System.out.println(x);  // Compilation error
}
```

**Error:** `variable x might not have been initialized`

**Solution:** Initialize before use:
```java
int x = 0;
System.out.println(x);
```

### 4. Incorrect Variable Names
**Mistake:**
```java
int 123number = 10;  // Compilation error
int class = 20;      // Compilation error (keyword)
```

**Error:** `invalid identifier`

**Solution:** Use valid identifiers:
```java
int number123 = 10;
int classId = 20;
```

### 5. Type Mismatch Without Casting
**Mistake:**
```java
int bigInt = 300;
byte smallByte = bigInt;  // Compilation error
```

**Error:** `possible lossy conversion from int to byte`

**Solution:** Use explicit casting:
```java
byte smallByte = (byte) bigInt;
```

## 🔍 Runtime Errors

### 6. NullPointerException
**Mistake:**
```java
Integer wrapper = null;
int value = wrapper;  // NullPointerException
```

**Error:** `Exception in thread "main" java.lang.NullPointerException`

**Solution:** Check for null:
```java
Integer wrapper = null;
int value = (wrapper != null) ? wrapper : 0;
```

### 7. NumberFormatException
**Mistake:**
```java
String str = "abc";
int num = Integer.parseInt(str);  // NumberFormatException
```

**Error:** `Exception in thread "main" java.lang.NumberFormatException`

**Solution:** Handle exception:
```java
try {
    int num = Integer.parseInt(str);
} catch (NumberFormatException e) {
    System.out.println("Invalid number format");
}
```

### 8. ArithmeticException (Division by Zero)
**Mistake:**
```java
int a = 10;
int b = 0;
int result = a / b;  // ArithmeticException
```

**Error:** `Exception in thread "main" java.lang.ArithmeticException: / by zero`

**Solution:** Check divisor:
```java
int result = (b != 0) ? a / b : 0;
```

## 🏗️ Logical Errors

### 9. Integer Overflow
**Mistake:**
```java
int max = Integer.MAX_VALUE;
int overflowed = max + 1;  // Becomes negative
System.out.println(overflowed);  // Prints -2147483648
```

**Issue:** Silent overflow without error

**Solution:** Use larger data type or check before operation:
```java
long max = Integer.MAX_VALUE;
long safe = max + 1;  // Safe with long
```

### 10. Floating-Point Precision Loss
**Mistake:**
```java
double price = 0.1 + 0.2;  // Not exactly 0.3
System.out.println(price);  // Prints 0.30000000000000004
```

**Issue:** Binary representation of decimals

**Solution:** Use BigDecimal for financial calculations:
```java
BigDecimal price = new BigDecimal("0.1").add(new BigDecimal("0.2"));
```

### 11. Wrong Comparison of Objects
**Mistake:**
```java
Integer a = 200;
Integer b = 200;
if (a == b) {  // Wrong comparison
    System.out.println("Equal");
}
```

**Issue:** == compares references, not values

**Solution:** Use equals():
```java
if (a.equals(b)) {
    System.out.println("Equal");
}
```

### 12. String Concatenation Confusion
**Mistake:**
```java
int x = 10, y = 20;
String result = x + y + " is the sum";  // "30 is the sum"
String wrong = "The sum is " + x + y;   // "The sum is 1020"
```

**Issue:** Order of operations affects result

**Solution:** Use parentheses:
```java
String correct = "The sum is " + (x + y);  // "The sum is 30"
```

## 📦 Wrapper Class Mistakes

### 13. Autoboxing Performance Issues
**Mistake:**
```java
Long sum = 0L;
for (long i = 0; i < Integer.MAX_VALUE; i++) {
    sum += i;  // Creates new Long object each iteration
}
```

**Issue:** Poor performance due to object creation

**Solution:** Use primitive type:
```java
long sum = 0L;
for (long i = 0; i < Integer.MAX_VALUE; i++) {
    sum += i;
}
```

### 14. Assuming Wrapper Cache for All Values
**Mistake:**
```java
Integer a = 200;
Integer b = 200;
if (a == b) {  // False for values outside cache range
    System.out.println("Same object");
}
```

**Issue:** Cache only covers -128 to 127

**Solution:** Always use equals() for value comparison:
```java
if (a.equals(b)) {
    System.out.println("Same value");
}
```

### 15. Null Wrapper Unboxing
**Mistake:**
```java
Integer value = null;
int primitive = value;  // NullPointerException
```

**Issue:** Cannot unbox null

**Solution:** Check for null:
```java
int primitive = (value != null) ? value : 0;
```

## 🔧 Variable Scope Mistakes

### 16. Variable Shadowing
**Mistake:**
```java
int x = 10;
{
    int x = 20;  // Shadows outer x
    System.out.println(x);  // Prints 20
}
System.out.println(x);  // Prints 10
```

**Issue:** Confusion between variables

**Solution:** Use different names:
```java
int x = 10;
{
    int y = 20;
    System.out.println(y);
}
System.out.println(x);
```

### 17. Accessing Variables Outside Scope
**Mistake:**
```java
for (int i = 0; i < 3; i++) {
    int loopVar = i * 10;
}
System.out.println(loopVar);  // Compilation error
```

**Error:** `cannot find symbol: variable loopVar`

**Solution:** Declare in appropriate scope:
```java
int loopVar = 0;
for (int i = 0; i < 3; i++) {
    loopVar = i * 10;
}
System.out.println(loopVar);
```

### 18. Static Context Error
**Mistake:**
```java
public class Test {
    private int instanceVar = 10;
    
    public static void main(String[] args) {
        System.out.println(instanceVar);  // Compilation error
    }
}
```

**Error:** `non-static variable instanceVar cannot be referenced from a static context`

**Solution:** Create object or make variable static:
```java
public static void main(String[] args) {
    Test obj = new Test();
    System.out.println(obj.instanceVar);
}
```

## 📝 Literal Mistakes

### 19. Octal Literal Confusion
**Mistake:**
```java
int number = 010;  // Octal, not decimal
System.out.println(number);  // Prints 8, not 10
```

**Issue:** Leading zero indicates octal

**Solution:** Use decimal or be explicit:
```java
int number = 10;    // Decimal
int octal = 010;    // Octal (8 decimal)
int hex = 0xA;      // Hexadecimal (10 decimal)
```

### 20. Character vs String Confusion
**Mistake:**
```java
char c = "A";  // Compilation error
String s = 'A';  // Compilation error
```

**Error:** `incompatible types`

**Solution:** Use correct quotes:
```java
char c = 'A';     // Single quotes for char
String s = "A";   // Double quotes for String
```

### 21. Invalid Escape Sequences
**Mistake:**
```java
String path = "C:\Program Files\Java";  // Compilation error
```

**Error:** `illegal escape character`

**Solution:** Use proper escape sequences:
```java
String path = "C:\\Program Files\\Java";
// or
String path = "C:/Program Files/Java";
```

## 🔄 Type Casting Mistakes

### 22. Loss of Precision
**Mistake:**
```java
double precise = 3.14159265359;
int truncated = (int) precise;  // Loses all decimal places
System.out.println(truncated);  // Prints 3
```

**Issue:** Unexpected data loss

**Solution:** Use rounding if appropriate:
```java
int rounded = (int) Math.round(precise);  // Prints 3
```

### 23. Sign Extension Issues
**Mistake:**
```java
byte negative = -1;
int result = negative;  // Becomes -1, not 255
```

**Issue:** Sign extension preserves negative sign

**Solution:** Use unsigned conversion:
```java
byte negative = -1;
int unsigned = negative & 0xFF;  // Becomes 255
```

### 24. Floating-Point to Integer Conversion
**Mistake:**
```java
double value = Double.POSITIVE_INFINITY;
int result = (int) value;  // Becomes Integer.MAX_VALUE
```

**Issue:** Special floating-point values convert to extreme integers

**Solution:** Check for special values:
```java
if (Double.isInfinite(value) || Double.isNaN(value)) {
    // Handle special case
}
```

## 🚀 Performance Mistakes

### 25. Unnecessary Object Creation
**Mistake:**
```java
for (int i = 0; i < 1000; i++) {
    Integer num = new Integer(i);  // Unnecessary object creation
}
```

**Issue:** Poor performance and memory usage

**Solution:** Use valueOf() or autoboxing:
```java
for (int i = 0; i < 1000; i++) {
    Integer num = i;  // Uses cache where possible
}
```

### 26. Using Wrong Data Type for Range
**Mistake:**
```java
byte counter = 0;
for (int i = 0; i < 200; i++) {
    counter++;  // Overflows at 127
}
```

**Issue:** Data type too small for range

**Solution:** Use appropriate data type:
```java
int counter = 0;
for (int i = 0; i < 200; i++) {
    counter++;
}
```

## 💡 Best Practices to Avoid Mistakes

### 1. Choose Appropriate Data Types
```java
// Good: Choose based on expected range
byte age = 25;              // Age won't exceed 127
int population = 1000000;    // Large number
long worldPopulation = 7800000000L;  // Very large number
```

### 2. Initialize Variables
```java
// Good: Always initialize
int count = 0;
String name = "";
boolean flag = false;
```

### 3. Use Proper Suffixes
```java
// Good: Use suffixes for non-default types
long bigNumber = 123456789L;
float pi = 3.14f;
```

### 4. Handle Null Values
```java
// Good: Check for null
Integer value = getValue();
if (value != null) {
    int result = value;
}
```

### 5. Use equals() for Object Comparison
```java
// Good: Use equals() for value comparison
String str1 = "Hello";
String str2 = new String("Hello");
if (str1.equals(str2)) {
    System.out.println("Equal");
}
```

### 6. Be Careful with Type Casting
```java
// Good: Check range before casting
double value = 123.456;
if (value >= Integer.MIN_VALUE && value <= Integer.MAX_VALUE) {
    int result = (int) value;
}
```

### 7. Use BigDecimal for Financial Calculations
```java
// Good: Use BigDecimal for money
BigDecimal price = new BigDecimal("19.99");
BigDecimal tax = new BigDecimal("0.07");
BigDecimal total = price.multiply(tax.add(BigDecimal.ONE));
```

---

## 🔍 Debugging Tips

1. **Print variable values** to verify types and values
2. **Use debugger** to step through code
3. **Check compilation errors** carefully - they often point to exact issues
4. **Test edge cases** (null, max values, min values)
5. **Use IDE warnings** to catch potential issues
6. **Write unit tests** to verify behavior
7. **Use proper logging** instead of print statements in production

---

## 📝 Quick Checklist Before Running Code

- [ ] All variables initialized before use
- [ ] Proper suffixes for long and float literals
- [ ] Null checks before unboxing
- [ ] equals() used for object comparison
- [ ] Appropriate data types for expected ranges
- [ ] Exception handling for parsing operations
- [ ] Proper escape sequences in strings
- [ ] Correct scope for variable access

Remember: Understanding these common mistakes will help you write more robust and error-free Java code!
