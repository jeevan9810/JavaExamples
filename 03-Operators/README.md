# 3️⃣ Operators

## 📖 Concept Explanation

Operators are special symbols that perform operations on variables and values (operands). Java provides a rich set of operators to manipulate data and control program flow.

### 🔧 Types of Operators

#### **1. Arithmetic Operators**
Perform mathematical calculations on numeric operands.

| Operator | Name | Example | Result |
|----------|------|---------|--------|
| `+` | Addition | `a + b` | Sum of a and b |
| `-` | Subtraction | `a - b` | Difference of a and b |
| `*` | Multiplication | `a * b` | Product of a and b |
| `/` | Division | `a / b` | Quotient of a and b |
| `%` | Modulus | `a % b` | Remainder of a divided by b |

#### **2. Relational Operators**
Compare two operands and return boolean values.

| Operator | Name | Example | Result |
|----------|------|---------|--------|
| `==` | Equal to | `a == b` | true if a equals b |
| `!=` | Not equal to | `a != b` | true if a not equals b |
| `>` | Greater than | `a > b` | true if a greater than b |
| `<` | Less than | `a < b` | true if a less than b |
| `>=` | Greater than or equal | `a >= b` | true if a >= b |
| `<=` | Less than or equal | `a <= b` | true if a <= b |

#### **3. Logical Operators**
Perform logical operations on boolean operands.

| Operator | Name | Example | Result |
|----------|------|---------|--------|
| `&&` | Logical AND | `a && b` | true if both a and b are true |
| `||` | Logical OR | `a || b` | true if either a or b is true |
| `!` | Logical NOT | `!a` | true if a is false |
| `&` | Bitwise AND | `a & b` | Bitwise AND operation |
| `|` | Bitwise OR | `a | b` | Bitwise OR operation |
| `^` | Bitwise XOR | `a ^ b` | Bitwise XOR operation |

#### **4. Bitwise Operators**
Operate on individual bits of integer operands.

| Operator | Name | Example | Description |
|----------|------|---------|-------------|
| `&` | Bitwise AND | `a & b` | Sets bit to 1 if both bits are 1 |
| `|` | Bitwise OR | `a | b` | Sets bit to 1 if either bit is 1 |
| `^` | Bitwise XOR | `a ^ b` | Sets bit to 1 if bits are different |
| `~` | Bitwise NOT | `~a` | Inverts all bits |
| `<<` | Left shift | `a << n` | Shifts bits left by n positions |
| `>>` | Right shift | `a >> n` | Shifts bits right by n positions (sign extension) |
| `>>>` | Unsigned right shift | `a >>> n` | Shifts bits right by n positions (zero extension) |

#### **5. Assignment Operators**
Assign values to variables.

| Operator | Name | Example | Equivalent to |
|----------|------|---------|---------------|
| `=` | Simple assignment | `a = b` | `a = b` |
| `+=` | Add and assign | `a += b` | `a = a + b` |
| `-=` | Subtract and assign | `a -= b` | `a = a - b` |
| `*=` | Multiply and assign | `a *= b` | `a = a * b` |
| `/=` | Divide and assign | `a /= b` | `a = a / b` |
| `%=` | Modulus and assign | `a %= b` | `a = a % b` |
| `&=` | Bitwise AND assign | `a &= b` | `a = a & b` |
| `|=` | Bitwise OR assign | `a |= b` | `a = a | b` |
| `^=` | Bitwise XOR assign | `a ^= b` | `a = a ^ b` |
| `<<=` | Left shift assign | `a <<= b` | `a = a << b` |
| `>>=` | Right shift assign | `a >>= b` | `a = a >> b` |
| `>>>=` | Unsigned right shift assign | `a >>>= b` | `a = a >>> b` |

#### **6. Unary Operators**
Operate on a single operand.

| Operator | Name | Example | Description |
|----------|------|---------|-------------|
| `+` | Unary plus | `+a` | Indicates positive value |
| `-` | Unary minus | `-a` | Negates the value |
| `++` | Increment | `++a` or `a++` | Increases value by 1 |
| `--` | Decrement | `--a` or `a--` | Decreases value by 1 |
| `!` | Logical NOT | `!a` | Inverts boolean value |
| `~` | Bitwise NOT | `~a` | Inverts all bits |

#### **7. Ternary Operator**
Conditional operator that works on three operands.

| Operator | Name | Syntax | Description |
|----------|------|--------|-------------|
| `? :` | Ternary | `condition ? value1 : value2` | Returns value1 if condition is true, else value2 |

### 📊 Operator Precedence

Operators are evaluated in order of precedence (highest to lowest):

1. **Postfix**: `expr++`, `expr--`
2. **Unary**: `++expr`, `--expr`, `+expr`, `-expr`, `~`, `!`
3. **Multiplicative**: `*`, `/`, `%`
4. **Additive**: `+`, `-`
5. **Shift**: `<<`, `>>`, `>>>`
6. **Relational**: `<`, `>`, `<=`, `>=`, `instanceof`
7. **Equality**: `==`, `!=`
8. **Bitwise AND**: `&`
9. **Bitwise XOR**: `^`
10. **Bitwise OR**: `|`
11. **Logical AND**: `&&`
12. **Logical OR**: `||`
13. **Ternary**: `? :`
14. **Assignment**: `=`, `+=`, `-=`, `*=`, `/=`, `%=`, `&=`, `|=`, `^=`, `<<=`, `>>=`, `>>>=`

### 🎯 Special Cases

#### **String Concatenation**
The `+` operator is overloaded for String concatenation:
```java
String result = "Hello" + " " + "World";  // "Hello World"
```

#### **Integer Division**
When dividing integers, the result is truncated (not rounded):
```java
int result = 10 / 3;  // 3, not 3.33
```

#### **Modulus with Negative Numbers**
The modulus operator result has the same sign as the dividend:
```java
int result1 = 10 % 3;   // 1
int result2 = -10 % 3;  // -1
int result3 = 10 % -3;  // 1
```

#### **Short-Circuit Evaluation**
Logical operators `&&` and `||` use short-circuit evaluation:
```java
if (a != null && a.length() > 0) { ... }  // Second condition not evaluated if a is null
```

---

## 📁 Folder Structure

```
03-Operators/
├── README.md                    # This file
├── src/
│   └── com/
│       └── javaexamples/
│           └── operators/
│               ├── ArithmeticOperators.java
│               ├── RelationalOperators.java
│               ├── LogicalOperators.java
│               ├── BitwiseOperators.java
│               ├── AssignmentOperators.java
│               └── TernaryOperator.java
├── examples/
│   ├── CalculatorDemo.java
│   └── BitManipulationDemo.java
└── interview/
    ├── OperatorsQuestions.md
    └── CommonMistakes.md
```

---

## 🏗️ Complete Java Programs

Let's explore each operator type with practical examples...

---

## ⚙️ Execution Steps

### For Packaged Programs (Recommended)
```bash
# Navigate to the source directory
cd 03-Operators

# Compile all Java files
javac -d . src/com/javaexamples/operators/*.java

# Run specific programs
java com.javaexamples.operators.ArithmeticOperators
java com.javaexamples.operators.RelationalOperators
java com.javaexamples.operators.LogicalOperators
java com.javaexamples.operators.BitwiseOperators
java com.javaexamples.operators.AssignmentOperators
java com.javaexamples.operators.TernaryOperator
```

### For Simple Examples
```bash
# Navigate to examples directory
cd 03-Operators/examples

# Compile
javac CalculatorDemo.java
javac BitManipulationDemo.java

# Run
java CalculatorDemo
java BitManipulationDemo
```

### Compilation Options
```bash
# Compile with all warnings
javac -Xlint:all FileName.java

# Compile with deprecation info
javac -Xlint:deprecation FileName.java

# Verbose compilation
javac -verbose FileName.java
```

---

## 📊 Output Explanation

### ArithmeticOperators.java Output
```
=== Arithmetic Operators Demo ===

1. Basic Arithmetic Operations:
Integer arithmetic (a = 15, b = 4):
  Addition: 15 + 4 = 19
  Subtraction: 15 - 4 = 11
  Multiplication: 15 * 4 = 60
  Division: 15 / 4 = 3
  Modulus: 15 % 4 = 3

2. Integer vs Floating-Point Division:
Integer division (truncates):
  10 / 3 = 3
  10 / 4 = 2
  -10 / 3 = -3

Floating-point division (preserves decimal):
  10.0 / 3 = 3.3333333333333335
  10 / 4.0 = 2.5
  -10.0 / 3 = -3.3333333333333335
```
**Explanation**: Shows arithmetic operations, integer vs floating-point division, and type promotion

### RelationalOperators.java Output
```
=== Relational Operators Demo ===

1. Primitive Type Comparisons:
Integer comparisons (a = 10, b = 20, c = 10):
  a == b: false
  a != b: true
  a > b: false
  a < b: true
  a >= c: true
  a <= c: true

2. Object Comparisons (== vs equals()):
String comparisons:
  Using == (reference comparison):
    str1 == str2: false
    str1 == str3: false
    str3 == str4: true

  Using equals() (value comparison):
    str1.equals(str2): true
    str1.equals(str3): true
    str3.equals(str4): true
```
**Explanation**: Demonstrates primitive comparisons and critical difference between == and equals() for objects

### BitwiseOperators.java Output
```
=== Bitwise Operators Demo ===

1. Basic Bitwise Operators:
Binary representations:
  a = 12 = 00000000000000000000000000001100
  b = 10 = 00000000000000000000000000001010

Bitwise AND (&):
  00000000000000000000000000001100
& 00000000000000000000000000001010
  00000000000000000000000000001000 = 8

Bitwise OR (|):
  00000000000000000000000000001100
| 00000000000000000000000000001010
  00000000000000000000000000001110 = 14
```
**Explanation**: Shows bitwise operations with binary representations and practical applications

---

## 🌍 Real-World Use Cases

### 1. **Financial Calculations**
- **Operators**: Arithmetic (+, -, *, /), Assignment (+=, -=)
- **Why**: Precise monetary calculations, interest computations
- **Example**: Banking systems, investment calculators
```java
double interest = principal * rate * time / 100;
balance += interest;  // Compound interest
```

### 2. **Game Development**
- **Operators**: Bitwise (&, |, ^), Relational (>, <), Logical (&&, ||)
- **Why**: Performance optimization, flag management, collision detection
- **Example**: Permission systems, status flags, bit manipulation
```java
int permissions = READ | WRITE | EXECUTE;
boolean canRead = (permissions & READ) != 0;
```

### 3. **Network Programming**
- **Operators**: Bitwise (&, |), Shift (<<, >>), Relational
- **Why**: IP address manipulation, subnet calculations, protocol handling
- **Example**: Network utilities, IP calculators
```java
int networkAddress = ipAddress & subnetMask;
int broadcastAddress = networkAddress | ~subnetMask;
```

### 4. **Graphics and Image Processing**
- **Operators**: Bitwise (&, |), Shift (<<, >>), Arithmetic
- **Why**: Color manipulation, pixel operations, image filters
- **Example**: Photo editors, color converters
```java
int red = (color >> 16) & 0xFF;
int green = (color >> 8) & 0xFF;
int blue = color & 0xFF;
```

### 5. **Data Validation and Business Logic**
- **Operators**: Logical (&&, ||), Relational, Ternary (? :)
- **Why**: Conditional processing, validation rules, decision making
- **Example**: Form validation, business rule engines
```java
boolean isValid = (age >= 18) && (hasLicense || hasPermit);
String status = isActive ? "Active" : "Inactive";
```

### 6. **Performance Optimization**
- **Operators**: Bitwise (<<, >>, &), Assignment (+=, -=)
- **Why**: Faster calculations, memory efficiency
- **Example**: High-frequency trading, real-time systems
```java
int fastMultiply = value << 2;  // * 4
int fastDivide = value >> 2;   // / 4
```

### 7. **Security and Cryptography**
- **Operators**: Bitwise (^), Shift, Logical
- **Why**: Encryption algorithms, hash functions, security checks
- **Example**: Simple encryption, checksums, data integrity
```java
char encrypted = (char)(original ^ key);  // XOR encryption
```

### 8. **Scientific Computing**
- **Operators**: Arithmetic, Relational, Logical
- **Why**: Mathematical calculations, statistical analysis
- **Example**: Statistical software, engineering calculations
```java
double result = Math.sqrt(a * a + b * b);  // Pythagorean theorem
```

---

## 🎯 Key Takeaways

1. **Operator Precedence**: Understand evaluation order, use parentheses for clarity
2. **Type Promotion**: Know how types are promoted in expressions
3. **Short-Circuiting**: Logical operators && and || optimize performance
4. **Bitwise Power**: Bitwise operators enable efficient low-level operations
5. **Comparison Nuances**: Use equals() for objects, == for primitives
6. **Performance**: Compound operators can be more efficient
7. **Readability**: Choose clear expressions over clever tricks

---

## 📚 Next Steps

After mastering operators, continue with:
- **Topic 4**: Control Statements
- **Topic 5**: Arrays
- **Topic 6**: Strings

Operators are fundamental building blocks for all Java programs.

---

## 🔧 Best Practices

1. **Use Parentheses**: Clarify complex expressions
2. **Prefer Readability**: Clear code over clever tricks
3. **Check for Null**: Before using operators on objects
4. **Handle Overflow**: Be aware of integer limits
5. **Use Appropriate Types**: Choose correct data types
6. **Avoid Side Effects**: In conditional expressions
7. **Test Edge Cases**: Zero, null, maximum values

---

## 🚀 Performance Tips

1. **Use Bitwise**: For powers of 2 multiplication/division
2. **Short-Circuit**: Logical operators for performance
3. **Compound Assignment**: Often more efficient
4. **StringBuilder**: For string concatenation in loops
5. **Local Variables**: Faster than instance variables
6. **Avoid Unnecessary Objects**: Use primitives when possible

---

**Happy Learning! 🚀**

*Master operators to write efficient and elegant Java code!*
