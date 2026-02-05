# 2️⃣ Data Types & Variables

## 📖 Concept Explanation

Data types and variables are fundamental building blocks in Java programming. They define what kind of data can be stored and how that data is represented in memory.

### 🏷️ What are Data Types?

Data types specify the size and type of values that can be stored in a variable. Java is a **strongly-typed** language, meaning every variable must have a declared type.

### 📦 Types of Data Types

#### **1. Primitive Data Types**
Primitive types are the most basic data types in Java. They store actual values directly in memory.

| Type | Size | Default | Range | Description |
|------|------|---------|-------|-------------|
| **byte** | 1 byte | 0 | -128 to 127 | 8-bit signed integer |
| **short** | 2 bytes | 0 | -32,768 to 32,767 | 16-bit signed integer |
| **int** | 4 bytes | 0 | -2³¹ to 2³¹-1 | 32-bit signed integer |
| **long** | 8 bytes | 0L | -2⁶³ to 2⁶³-1 | 64-bit signed integer |
| **float** | 4 bytes | 0.0f | ±3.4E+38 | 32-bit floating point |
| **double** | 8 bytes | 0.0d | ±1.7E+308 | 64-bit floating point |
| **boolean** | 1 bit | false | true/false | Logical values |
| **char** | 2 bytes | '\u0000' | '\u0000' to '\uffff' | 16-bit Unicode character |

#### **2. Non-Primitive Data Types**
Non-primitive types are created by programmers and are not predefined. They store references to objects.

- **String**: Sequence of characters
- **Arrays**: Collection of similar type elements
- **Classes**: User-defined data types
- **Interfaces**: Abstract types
- **Enums**: Special class for constants

### 🏷️ Variable Types

#### **1. Local Variables**
- Declared inside methods, constructors, or blocks
- Must be initialized before use
- Scope limited to the block where declared
- Stored in **stack memory**

#### **2. Instance Variables**
- Declared inside a class but outside any method
- One copy per object
- Automatically initialized with default values
- Stored in **heap memory**

#### **3. Static Variables**
- Declared with `static` keyword inside a class
- One copy per class (shared among all objects)
- Automatically initialized with default values
- Stored in **heap memory** (static area)

### 🔄 Type Casting

Type casting is the process of converting one data type to another.

#### **1. Widening Type Casting (Automatic)**
Converting smaller type to larger type. No data loss.
```
byte → short → int → long → float → double
```

#### **2. Narrowing Type Casting (Manual)**
Converting larger type to smaller type. Potential data loss.
```
double → float → long → int → short → byte
```

### 📝 Literals

Literals are fixed values written directly in the code.

#### **Integer Literals**
```java
int decimal = 100;        // Decimal
int octal = 0144;         // Octal (prefix 0)
int hex = 0x64;           // Hexadecimal (prefix 0x)
int binary = 0b1100100;   // Binary (prefix 0b)
```

#### **Floating-Point Literals**
```java
float f1 = 3.14f;         // Float (suffix f)
double d1 = 3.14;         // Double (default)
double d2 = 3.14d;        // Double (suffix d)
```

#### **Character Literals**
```java
char c1 = 'A';            // Character
char c2 = '\u0041';       // Unicode
char c3 = '\n';           // Escape sequence
```

#### **Boolean Literals**
```java
bool b1 = true;           // True
bool b2 = false;          // False
```

### 📦 Wrapper Classes

Wrapper classes provide a way to use primitive data types as objects.

| Primitive | Wrapper Class |
|-----------|---------------|
| byte | Byte |
| short | Short |
| int | Integer |
| long | Long |
| float | Float |
| double | Double |
| boolean | Boolean |
| char | Character |

### 🔄 Autoboxing & Unboxing

#### **Autoboxing**
Automatic conversion of primitive type to wrapper class object.
```java
int num = 100;
Integer obj = num;  // Autoboxing
```

#### **Unboxing**
Automatic conversion of wrapper class object to primitive type.
```java
Integer obj = 100;
int num = obj;      // Unboxing
```

---

## 📁 Folder Structure

```
02-DataTypesVariables/
├── README.md                    # This file
├── src/
│   └── com/
│       └── javaexamples/
│           └── datatypes/
│               ├── PrimitiveTypes.java
│               ├── VariableTypes.java
│               ├── TypeCasting.java
│               ├── WrapperClasses.java
│               └── LiteralsDemo.java
├── examples/
│   ├── DataTypeExamples.java
│   └── VariableScopeDemo.java
└── interview/
    ├── DataTypesQuestions.md
    └── CommonMistakes.md
```

---

## 🏗️ Complete Java Programs

Let's explore each concept with practical examples...

---

## ⚙️ Execution Steps

### For Packaged Programs (Recommended)
```bash
# Navigate to the source directory
cd 02-DataTypesVariables

# Compile all Java files
javac -d . src/com/javaexamples/datatypes/*.java

# Run specific programs
java com.javaexamples.datatypes.PrimitiveTypes
java com.javaexamples.datatypes.VariableTypes
java com.javaexamples.datatypes.TypeCasting
java com.javaexamples.datatypes.WrapperClasses
java com.javaexamples.datatypes.LiteralsDemo
```

### For Simple Examples
```bash
# Navigate to examples directory
cd 02-DataTypesVariables/examples

# Compile
javac DataTypeExamples.java
javac VariableScopeDemo.java

# Run
java DataTypeExamples
java VariableScopeDemo
```

### Compilation Options
```bash
# Compile with warnings
javac -Xlint:all FileName.java

# Compile with specific encoding
javac -encoding UTF-8 FileName.java

# Verbose compilation
javac -verbose FileName.java
```

---

## 📊 Output Explanation

### PrimitiveTypes.java Output
```
=== Primitive Data Types Demo ===

1. Default Values:
byteVar: 0
shortVar: 0
intVar: 0
longVar: 0
floatVar: 0.0
doubleVar: 0.0
booleanVar: false
charVar: ' ' (Unicode: 0)

2. Initialized Values:
byteValue: 127
shortValue: 32767
intValue: 2147483647
longValue: 9223372036854775807
floatValue: 3.14159
doubleValue: 3.141592653589793
booleanValue: true
charValue: 'A'
unicodeChar: 'Ω' (Unicode: 937)
```
**Explanation**: Shows all 8 primitive types with their sizes, ranges, and default values

### VariableTypes.java Output
```
=== Variable Types Demo ===

Created instance: Object1 (ID: 1)
Created instance: Object2 (ID: 2)
Created instance: Object3 (ID: 3)

2. Instance Variables:
Instance 1:
  Name: Object1
  Final ID: 1
  Active: true
```
**Explanation**: Demonstrates local, instance, and static variables with different scopes

### TypeCasting.java Output
```
=== Type Casting Demo ===

1. Widening Type Casting (Automatic):
Conversion path: byte → short → int → long → float → double

byte to int: 100 → 100
int to long: 100 → 100
long to float: 100 → 100.0
✓ No data loss in widening conversion

2. Narrowing Type Casting (Manual):
Conversion path: double → float → long → int → short → byte

double to float: 123.456 → 123.456
float to long: 123.456 → 123
long to int: 123 → 123
⚠ Potential data loss in narrowing conversion
```
**Explanation**: Shows automatic widening and manual narrowing type conversions

---

## 🌍 Real-World Use Cases

### 1. **Financial Applications**
- **Data Types**: `BigDecimal` for currency, `long` for account numbers, `double` for interest rates
- **Why**: Precision in financial calculations is critical
- **Example**: Banking systems, stock trading platforms
```java
BigDecimal accountBalance = new BigDecimal("1250.75");
long accountNumber = 123456789012345L;
double interestRate = 0.025;  // 2.5%
```

### 2. **Gaming Applications**
- **Data Types**: `int` for scores, `float` for positions, `boolean` for game states
- **Why**: Performance-critical and needs precise control
- **Example**: Player stats, game coordinates, collision detection
```java
int playerScore = 987654321;
float playerX = 123.45f;
boolean isAlive = true;
```

### 3. **Scientific Computing**
- **Data Types**: `double` for calculations, `long` for large datasets
- **Why**: High precision and large number handling
- **Example**: Weather simulations, physics calculations
```java
double temperature = 25.5;
long dataPoints = 1000000000L;
```

### 4. **Web Applications**
- **Data Types**: `String` for user data, `int` for IDs, `boolean` for flags
- **Why**: User interaction and data persistence
- **Example**: User profiles, e-commerce systems
```java
String username = "john_doe";
int userId = 12345;
boolean isActive = true;
```

### 5. **Mobile Apps**
- **Data Types**: `byte` for small data, `short` for counters, `char` for symbols
- **Why**: Memory efficiency on mobile devices
- **Example**: Fitness trackers, messaging apps
```java
byte batteryLevel = 85;
short stepCount = 10000;
char notificationIcon = '🔔';
```

### 6. **Database Systems**
- **Data Types**: `long` for primary keys, `String` for text, `boolean` for flags
- **Why**: Data persistence and retrieval
- **Example**: User management, inventory systems
```java
long primaryKey = 987654321098765L;
String productName = "Laptop";
boolean inStock = true;
```

### 7. **IoT Devices**
- **Data Types**: `short` for sensor readings, `byte` for device states
- **Why**: Limited memory and processing power
- **Example**: Smart home devices, industrial sensors
```java
short temperature = 23;  // Celsius
byte deviceState = 1;   // 0=off, 1=on, 2=standby
```

### 8. **Machine Learning**
- **Data Types**: `double` for weights, `int` for labels, `float` for features
- **Why**: Numerical computations and model parameters
- **Example**: Neural networks, data processing
```java
double[] weights = {0.5, -0.3, 0.8};
int classLabel = 2;
float[] features = {1.2f, 3.4f, 5.6f};
```

---

## 🎯 Key Takeaways

1. **Choose Appropriate Types**: Select data types based on expected range and precision
2. **Memory Efficiency**: Use smallest type that can hold your data
3. **Performance**: Primitives are faster than wrapper classes
4. **Null Safety**: Wrapper classes can be null, primitives cannot
5. **Type Safety**: Use explicit casting when converting between types
6. **Precision**: Use `BigDecimal` for financial calculations
7. **Scope Awareness**: Understand variable lifetime and accessibility

---

## 📚 Next Steps

After mastering data types and variables, continue with:
- **Topic 3**: Operators
- **Topic 4**: Control Statements
- **Topic 5**: Arrays

Understanding data types is fundamental to writing efficient and bug-free Java code.

---

## 🔧 Best Practices

1. **Initialize Variables**: Always initialize before use
2. **Use Meaningful Names**: Choose descriptive variable names
3. **Choose Right Type**: Select appropriate data type for the use case
4. **Handle Null**: Always check for null when using wrapper classes
5. **Avoid Magic Numbers**: Use constants instead of hardcoded values
6. **Be Careful with Casting**: Understand potential data loss
7. **Use Final**: Make variables final when possible

---

**Happy Learning! 🚀**

*Master data types to build robust applications!*
