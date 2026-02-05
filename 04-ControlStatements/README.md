# 4️⃣ Control Statements

## 📖 Concept Explanation

Control statements determine the flow of execution in a Java program. They allow programs to make decisions, repeat actions, and control the sequence of statement execution based on conditions.

### 🎯 Types of Control Statements

#### **1. Selection Statements**
Selection statements allow programs to choose different paths of execution based on conditions.

- **if statement**: Executes code if a condition is true
- **if-else statement**: Executes one block if condition is true, another if false
- **if-else if-else statement**: Tests multiple conditions in sequence
- **switch statement**: Selects one of many code blocks to execute

#### **2. Iteration Statements**
Iteration statements allow programs to execute a block of code repeatedly.

- **for loop**: Executes code a specific number of times
- **while loop**: Executes code while a condition is true
- **do-while loop**: Executes code at least once, then while condition is true
- **Enhanced for loop**: Iterates over arrays and collections

#### **3. Jump Statements**
Jump statements transfer control to another part of the program.

- **break**: Exits from a loop or switch statement
- **continue**: Skips the current iteration of a loop
- **return**: Exits from a method
- **try-catch-finally**: Exception handling control flow

### 🔧 if Statement

The simplest form of selection statement that executes code only when a condition is true.

```java
if (condition) {
    // Code to execute if condition is true
}
```

### 🔀 if-else Statement

Provides two alternative paths - one for true condition, one for false.

```java
if (condition) {
    // Code to execute if condition is true
} else {
    // Code to execute if condition is false
}
```

### 🌿 if-else if-else Statement

Tests multiple conditions in sequence, executing the first true condition.

```java
if (condition1) {
    // Code if condition1 is true
} else if (condition2) {
    // Code if condition2 is true
} else {
    // Code if all conditions are false
}
```

### 🎛️ switch Statement

Multi-way branch statement that selects one of many code blocks to execute.

```java
switch (expression) {
    case value1:
        // Code for value1
        break;
    case value2:
        // Code for value2
        break;
    default:
        // Code if no case matches
}
```

### 🔄 for Loop

Executes a block of code a specific number of times.

```java
for (initialization; condition; update) {
    // Code to repeat
}
```

### ⏳ while Loop

Executes code while a condition remains true.

```java
while (condition) {
    // Code to repeat while condition is true
}
```

### 🔄 do-while Loop

Executes code at least once, then continues while condition is true.

```java
do {
    // Code to execute at least once
} while (condition);
```

### 🎯 Enhanced for Loop

Simplified loop for iterating over arrays and collections.

```java
for (type variable : array/collection) {
    // Code using variable
}
```

### ⏭️ break Statement

Immediately exits from a loop or switch statement.

### ⏭️ continue Statement

Skips the current iteration and continues with the next iteration.

### 🏷️ Labeled break and continue

Allows breaking or continuing from nested loops using labels.

```java
label: for (int i = 0; i < 5; i++) {
    for (int j = 0; j < 5; j++) {
        if (condition) {
            break label; // Exit outer loop
        }
    }
}
```

---

## 📁 Folder Structure

```
04-ControlStatements/
├── README.md                    # This file
├── src/
│   └── com/
│       └── javaexamples/
│           └── control/
│               ├── IfElseDemo.java
│               ├── SwitchDemo.java
│               ├── ForLoopDemo.java
│               ├── WhileLoopDemo.java
│               ├── DoWhileDemo.java
│               ├── EnhancedForDemo.java
│               └── BreakContinueDemo.java
├── examples/
│   ├── GradeCalculator.java
│   ├── NumberGuessingGame.java
│   └── PatternPrinting.java
└── interview/
    ├── ControlStatementsQuestions.md
    └── CommonMistakes.md
```

---

## 🏗️ Complete Java Programs

Let's explore each control statement with practical examples...
