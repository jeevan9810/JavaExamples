# Strings in Java

## Overview
Strings are immutable sequences of characters that represent text in Java. They are objects of the `String` class and provide numerous methods for text manipulation, searching, and analysis. Understanding strings is fundamental for Java programming as they're used extensively in applications.

## Key Concepts

### 1. String Creation
Strings can be created in multiple ways:
```java
// String literals
String str1 = "Hello World";

// Using new keyword
String str2 = new String("Hello World");

// From character arrays
char[] chars = {'H', 'e', 'l', 'l', 'o'};
String str3 = new String(chars);

// From byte arrays
byte[] bytes = {72, 101, 108, 108, 111};
String str4 = new String(bytes);
```

### 2. String Immutability
Strings are immutable - once created, they cannot be changed:
```java
String str = "Hello";
str.concat(" World"); // Creates new string, str remains "Hello"
str = str.concat(" World"); // str now references new string
```

### 3. String Pool
Java maintains a string pool for string literals to optimize memory:
```java
String str1 = "Hello"; // Goes to string pool
String str2 = "Hello"; // Reuses from string pool
String str3 = new String("Hello"); // Creates new object outside pool
```

### 4. String vs StringBuilder/StringBuffer
- **String**: Immutable, thread-safe, slower for frequent modifications
- **StringBuilder**: Mutable, not thread-safe, faster for single-threaded use
- **StringBuffer**: Mutable, thread-safe, slower than StringBuilder

## Folder Structure

```
06-Strings/
├── README.md                           # This file
├── src/
│   └── com/
│       └── javaexamples/
│           └── strings/
│               ├── StringBasics.java      # Basic string operations
│               ├── StringManipulation.java # String modification techniques
│               ├── StringSearching.java    # Search and find operations
│               ├── StringFormatting.java   # Formatting and parsing
│               ├── StringComparison.java   # Comparison and equality
│               ├── StringBuilderDemo.java  # StringBuilder usage
│               └── StringTokenizerDemo.java # Tokenization
├── examples/
│   ├── TextProcessor.java        # Text processing application
│   ├── PasswordValidator.java    # Password validation system
│   ├── StringUtilities.java      # Utility functions collection
│   └── CSVParser.java          # CSV parsing example
└── interview/
    ├── StringsQuestions.md      # Interview questions
    └── CommonMistakes.md       # Common string mistakes
```

## Execution Steps

### Compile and Run Examples

1. **Navigate to Strings directory:**
```bash
cd 06-Strings
```

2. **Compile individual programs:**
```bash
javac src/com/javaexamples/strings/StringBasics.java
javac src/com/javaexamples/strings/StringManipulation.java
javac src/com/javaexamples/strings/StringSearching.java
javac src/com/javaexamples/strings/StringFormatting.java
javac src/com/javaexamples/strings/StringComparison.java
javac src/com/javaexamples/strings/StringBuilderDemo.java
javac src/com/javaexamples/strings/StringTokenizerDemo.java
```

3. **Run programs:**
```bash
java com.javaexamples.strings.StringBasics
java com.javaexamples.strings.StringManipulation
java com.javaexamples.strings.StringSearching
java com.javaexamples.strings.StringFormatting
java com.javaexamples.strings.StringComparison
java com.javaexamples.strings.StringBuilderDemo
java com.javaexamples.strings.StringTokenizerDemo
```

4. **Compile and run examples:**
```bash
javac examples/TextProcessor.java
java TextProcessor

javac examples/PasswordValidator.java
java PasswordValidator

javac examples/StringUtilities.java
java StringUtilities

javac examples/CSVParser.java
java CSVParser
```

## Output Explanations

### StringBasics.java Output
- Demonstrates string creation methods
- Shows string immutability concepts
- Illustrates string pool behavior
- Displays basic string properties (length, isEmpty)
- Shows character access and Unicode handling

### StringManipulation.java Output
- String concatenation techniques
- Substring extraction methods
- Case conversion (toUpperCase, toLowerCase)
- Trimming and padding operations
- Replacing and removing characters
- String reversal and palindrome checking

### StringSearching.java Output
- Character and substring searching
- Index-based search methods
- Regular expression patterns
- Start/ends with checking
- Counting occurrences
- Finding all matches

### StringFormatting.java Output
- Number formatting with printf
- String formatting with String.format
- Date and time formatting
- Currency and percentage formatting
- Custom formatting patterns
- Parsing strings to numbers

### StringComparison.java Output
- Equality comparison (equals vs ==)
- Lexicographical comparison (compareTo)
- Case-insensitive comparison
- Region comparison
- Collator for locale-aware comparison
- Performance comparison of methods

### StringBuilderDemo.java Output
- StringBuilder creation and modification
- Append, insert, delete operations
- Reverse and replace operations
- Performance comparison with String
- Thread safety considerations
- Capacity management

### StringTokenizerDemo.java Output
- Basic tokenization with StringTokenizer
- Regular expression tokenization
- Custom delimiter handling
- CSV parsing techniques
- Multiple delimiter scenarios
- Modern alternatives (String.split)

## Real-World Use Cases

### 1. Text Processing
Strings are essential for:
- Document processing and analysis
- Log file parsing
- Text file reading and writing
- Content management systems
- Natural language processing

### 2. User Interface
- Form validation and processing
- Display messages and labels
- Input sanitization
- Internationalization support
- Dynamic content generation

### 3. Data Validation
- Email address validation
- Phone number formatting
- Password strength checking
- URL validation
- Credit card number validation

### 4. File Operations
- CSV file parsing
- Configuration file processing
- Log file analysis
- Data import/export
- Template processing

### 5. Web Applications
- HTTP parameter handling
- JSON/XML processing
- URL routing and parsing
- Session management
- Response formatting

## Performance Considerations

### Time Complexity
- **String concatenation**: O(n²) with + operator, O(n) with StringBuilder
- **Substring**: O(n) for most implementations
- **Character access**: O(1)
- **Search operations**: Varies by algorithm
- **Comparison**: O(n) in worst case

### Memory Usage
- **String literals**: Stored in string pool
- **String objects**: Heap allocation
- **StringBuilder**: More memory efficient for modifications
- **Interning**: Reduces memory for duplicate strings

### Best Practices
- Use StringBuilder for frequent modifications
- Use string literals when possible
- Consider string interning for duplicates
- Use appropriate comparison methods
- Avoid unnecessary string creation
- Use efficient search algorithms

## Common String Operations

### Concatenation
```java
// Inefficient (creates many objects)
String result = "";
for (String s : list) {
    result += s;
}

// Efficient
StringBuilder sb = new StringBuilder();
for (String s : list) {
    sb.append(s);
}
String result = sb.toString();
```

### Searching
```java
// Contains check
boolean found = str.contains("pattern");

// Index search
int index = str.indexOf("pattern");

// Regular expression search
Pattern pattern = Pattern.compile("regex");
Matcher matcher = pattern.matcher(str);
boolean matches = matcher.find();
```

### Replacement
```java
// Simple replace
String replaced = str.replace("old", "new");

// Regex replace
String replaced = str.replaceAll("regex", "replacement");
```

### Splitting
```java
// Simple split
String[] parts = str.split(",");

// Regex split
String[] parts = str.split("\\s+");
```

### Trimming
```java
// Remove whitespace
String trimmed = str.trim();

// Remove specific characters
String cleaned = str.replaceAll("\\s+", "");
```

## Advanced Concepts

### Unicode and Encoding
```java
// Unicode character handling
String unicode = "Hello \u4F60\u754C"; // Hello 世界

// Encoding conversion
byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
String decoded = new String(bytes, StandardCharsets.UTF_8);
```

### Regular Expressions
```java
// Pattern matching
Pattern emailPattern = Pattern.compile("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}");
boolean isValidEmail = emailPattern.matcher(email).matches();

// Finding matches
Matcher matcher = Pattern.compile("\\d+").matcher(text);
while (matcher.find()) {
    System.out.println("Found number: " + matcher.group());
}
```

### String Interning
```java
// Manual interning
String interned = str.intern();

// Comparison with interned strings
boolean same = (str1.intern() == str2.intern());
```

### Character Encoding
```java
// Get available charsets
Charset.availableCharsets().forEach(System.out::println);

// Specific encoding
String encoded = new String(bytes, "UTF-8");
byte[] decoded = encoded.getBytes("UTF-8");
```

## Java 8+ Features

### String Joining
```java
// Join strings
String joined = String.join(", ", list);

// Join with stream
String joined = list.stream().collect(Collectors.joining(", "));
```

### String Streams
```java
// Create stream from string
IntStream charStream = str.chars();

// Stream lines
Stream<String> lines = str.lines();

// Stream words
Stream<String> words = Pattern.compile("\\s+").splitAsStream(str);
```

### Optional String Methods
```java
// Check if string is blank
boolean blank = str.isBlank();

// Strip leading/trailing whitespace
String stripped = str.strip();

// Repeat string
String repeated = str.repeat(3);
```

## Error Handling

### Common Exceptions
- **NullPointerException**: When calling methods on null strings
- **StringIndexOutOfBoundsException**: Invalid index access
- **IllegalArgumentException**: Invalid parameters
- **UnsupportedEncodingException**: Encoding issues

### Prevention Strategies
- Always check for null before string operations
- Validate indices before accessing characters
- Use try-catch for encoding operations
- Validate input parameters
- Use defensive programming practices

## Testing Strings

### Unit Testing Approaches
- Test string creation and immutability
- Test manipulation methods
- Test search and comparison operations
- Test edge cases (empty, null, single character)
- Test Unicode and encoding scenarios

### Debugging Tips
- Use debugger to inspect string contents
- Print string values with escape sequences
- Use string visualization tools
- Check character encoding issues
- Profile string operations for performance

## Summary

Strings are fundamental to Java programming and provide:
- Immutable text representation
- Rich set of manipulation methods
- Unicode and encoding support
- Regular expression integration
- Performance optimization options
- Thread safety guarantees

Understanding strings is essential for:
- Text processing applications
- User interface development
- Data validation and parsing
- File and network operations
- Internationalization support

Master strings before moving to more complex data structures and object-oriented concepts.
