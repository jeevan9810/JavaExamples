# Data Types & Variables Interview Questions

## 🎯 Core Concepts

### Q1. What are the differences between primitive and non-primitive data types?
**Answer:**
- **Primitive Types**: Store actual values, predefined, 8 types (byte, short, int, long, float, double, boolean, char), stored in stack memory
- **Non-Primitive Types**: Store references to objects, created by programmers, stored in heap memory, can be null

### Q2. List all 8 primitive data types in Java with their sizes.
**Answer:**
- **byte**: 1 byte (-128 to 127)
- **short**: 2 bytes (-32,768 to 32,767)
- **int**: 4 bytes (-2³¹ to 2³¹-1)
- **long**: 8 bytes (-2⁶³ to 2⁶³-1)
- **float**: 4 bytes (±3.4E+38)
- **double**: 8 bytes (±1.7E+308)
- **boolean**: 1 bit (true/false)
- **char**: 2 bytes ('\u0000' to '\uffff')

### Q3. What is the default value of different data types?
**Answer:**
- **Numeric types**: 0 (0.0 for float/double)
- **boolean**: false
- **char**: '\u0000'
- **Object references**: null

### Q4. What is type casting? Explain its types.
**Answer:** Type casting is converting one data type to another.
- **Widening Casting**: Smaller to larger type (automatic) - byte → short → int → long → float → double
- **Narrowing Casting**: Larger to smaller type (manual) - double → float → long → int → short → byte

## 🔧 Variables

### Q5. What are the different types of variables in Java?
**Answer:**
- **Local Variables**: Declared inside methods/blocks, stored in stack, must be initialized
- **Instance Variables**: Declared in class outside methods, stored in heap, each object has its own copy
- **Static Variables**: Declared with static keyword, stored in heap, shared among all objects

### Q6. What is the difference between instance and static variables?
**Answer:**
- **Instance Variables**: One copy per object, accessed via object reference, can access instance members
- **Static Variables**: One copy per class, accessed via class name, can only access static members

### Q7. What is variable scope?
**Answer:** Variable scope defines where a variable can be accessed:
- **Class Scope**: Static variables accessible throughout class
- **Method Scope**: Local variables accessible within method
- **Block Scope**: Variables accessible within {} blocks
- **Loop Scope**: Loop variables accessible only within loop

## 📦 Wrapper Classes

### Q8. What are wrapper classes? Why are they needed?
**Answer:** Wrapper classes are object representations of primitive types. Needed for:
- Working with collections (which only store objects)
- Allowing null values (primitives cannot be null)
- Providing utility methods (parsing, conversion)
- Working with generics

### Q9. What is autoboxing and unboxing?
**Answer:**
- **Autoboxing**: Automatic conversion of primitive to wrapper object (int → Integer)
- **Unboxing**: Automatic conversion of wrapper to primitive (Integer → int)

### Q10. What is the Integer cache? Why does Integer.valueOf(100) == Integer.valueOf(100) return true?
**Answer:** Java caches Integer objects for values from -128 to 127 for performance. When using valueOf(), cached objects are returned for these values, making == return true.

## 🔄 Type Casting

### Q11. What happens when you cast a double to int?
**Answer:** The decimal part is truncated (not rounded). Example: (int)3.99 → 3

### Q12. What is type promotion in expressions?
**Answer:** Java automatically promotes smaller types to larger types in expressions:
- byte, short, char are promoted to int
- If any operand is long, whole expression is promoted to long
- If any operand is float, whole expression is promoted to float
- If any operand is double, whole expression is promoted to double

### Q13. What is the difference between (int) and Math.round()?
**Answer:**
- **(int)**: Truncates decimal part
- **Math.round()**: Rounds to nearest integer

## 📝 Literals

### Q14. What are literals in Java?
**Answer:** Literals are fixed values written directly in code:
- **Integer**: 100, 0xFF, 0100, 0b1010
- **Floating-point**: 3.14, 1.5e10, 2.5f
- **Character**: 'A', '\u0041', '\n'
- **Boolean**: true, false
- **String**: "Hello", "Java"

### Q15. How do you write literals in different number systems?
**Answer:**
- **Decimal**: 100 (default)
- **Octal**: 0100 (prefix 0)
- **Hexadecimal**: 0x100 (prefix 0x)
- **Binary**: 0b100 (prefix 0b)

### Q16. What is the purpose of underscore in numeric literals?
**Answer:** Underscores improve readability (Java 7+):
```java
int million = 1_000_000;
long creditCard = 1234_5678_9012_3456L;
```

## 🎯 Advanced Questions

### Q17. What is the difference between float and double?
**Answer:**
- **float**: 4 bytes, 7 decimal digits precision, suffix f
- **double**: 8 bytes, 15 decimal digits precision, default for floating-point

### Q18. Why should you avoid using float for financial calculations?
**Answer:** float has limited precision and can introduce rounding errors. Use BigDecimal for precise financial calculations.

### Q19. What is the difference between == and equals() for wrapper classes?
**Answer:**
- **==**: Compares object references (same object)
- **equals()**: Compares values (same content)

### Q20. What happens when you add two byte variables?
**Answer:** The result is promoted to int. Example: byte a = 10, b = 20; int result = a + b;

### Q21. What is the purpose of the final keyword with variables?
**Answer:** final variables can only be assigned once:
- **final primitive**: Value cannot change
- **final reference**: Reference cannot change, but object can be modified

### Q22. What is the difference between null and 0?
**Answer:**
- **null**: Reference to no object (for non-primitive types)
- **0**: Numeric value (for primitive numeric types)

### Q23. What is the difference between char and String?
**Answer:**
- **char**: Single character, primitive type, 2 bytes
- **String**: Sequence of characters, object type, can be null

## 🔍 Practical Questions

### Q24. How do you convert a String to int?
**Answer:**
```java
String str = "123";
int num = Integer.parseInt(str);
// or
Integer num = Integer.valueOf(str);
```

### Q25. How do you handle NumberFormatException?
**Answer:**
```java
try {
    int num = Integer.parseInt(str);
} catch (NumberFormatException e) {
    // Handle invalid input
}
```

### Q26. What is the output of: System.out.println(10 + 20 + "Java");
**Answer:** "30Java" - Addition happens first (10+20=30), then string concatenation.

### Q27. What is the output of: System.out.println("Java" + 10 + 20);
**Answer:** "Java1020" - String concatenation happens from left to right.

### Q28. What is the difference between ++i and i++?
**Answer:**
- **++i**: Pre-increment, increments first, then uses value
- **i++**: Post-increment, uses value first, then increments

## 🚀 Performance Questions

### Q29. Are primitives faster than wrapper classes?
**Answer:** Yes, primitives are faster because:
- No object creation overhead
- No autoboxing/unboxing overhead
- Stored in stack (faster access) vs heap

### Q30. When should you use wrapper classes?
**Answer:**
- When working with collections
- When null values are needed
- When using generics
- When calling methods that require objects

---

## 💡 Interview Tips

1. **Know default values** of all data types
2. **Understand type promotion** rules
3. **Remember wrapper class cache** (-128 to 127)
4. **Know when to use** primitive vs wrapper
5. **Understand scope** and lifetime of variables
6. **Be ready to write** conversion code
7. **Know performance implications** of different choices

---

## 📝 Quick Reference

| Type | Size | Default | Wrapper | Cache Range |
|------|------|---------|---------|-------------|
| byte | 1 byte | 0 | Byte | -128 to 127 |
| short | 2 bytes | 0 | Short | -128 to 127 |
| int | 4 bytes | 0 | Integer | -128 to 127 |
| long | 8 bytes | 0L | Long | -128 to 127 |
| float | 4 bytes | 0.0f | Float | No cache |
| double | 8 bytes | 0.0d | Double | No cache |
| boolean | 1 bit | false | Boolean | true, false |
| char | 2 bytes | '\u0000' | Character | No cache |

---

## 🎯 Common Mistakes to Avoid

1. **Using == for String comparison** - use equals()
2. **Forgetting L suffix for long literals** - use 100L not 100
3. **Ignoring overflow** in arithmetic operations
4. **Using float for financial calculations** - use BigDecimal
5. **Not handling NumberFormatException** - use try-catch
6. **Confusing null and 0** - different concepts
7. **Forgetting scope rules** - variables not accessible outside scope
