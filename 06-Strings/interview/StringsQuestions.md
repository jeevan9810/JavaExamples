# Strings Interview Questions

## Basic Questions

### 1. What is a String in Java?
A String is a sequence of characters that represents text. In Java:
- Strings are objects, not primitive types
- They are immutable (cannot be changed after creation)
- They are stored in the String Pool for memory efficiency
- They inherit from java.lang.Object

### 2. What is the difference between String, StringBuilder, and StringBuffer?
**String**:
- Immutable
- Thread-safe
- Creates new objects for modifications
- Best for constants and when immutability is desired

**StringBuilder**:
- Mutable
- Not thread-safe
- Faster than StringBuffer
- Best for single-threaded string manipulation

**StringBuffer**:
- Mutable
- Thread-safe (synchronized methods)
- Slower than StringBuilder
- Best for multi-threaded string manipulation

### 3. What is the String Pool?
The String Pool is a special memory area in the heap where:
- String literals are stored
- Duplicate literals share the same memory location
- Memory is saved by reusing existing strings
- intern() method can add strings to the pool

### 4. What is the difference between String literal and new String()?
**String literal**:
```java
String str1 = "Hello"; // Stored in String Pool
String str2 = "Hello"; // Reuses same object
```

**new String()**:
```java
String str3 = new String("Hello"); // Created in heap
String str4 = new String("Hello"); // Separate objects
```

### 5. What is string immutability and why is it important?
Immutability means String objects cannot be modified after creation:
- Thread-safe by default
- Secure for sensitive data
- Allows caching of hash codes
- Enables String Pool optimization
- Safe to share between multiple threads

## Intermediate Questions

### 6. What are the common String methods and their purposes?
**Length and Character Access**:
- `length()`: Returns string length
- `charAt(int index)`: Returns character at index
- `getChars()`: Copies characters to array

**Comparison Methods**:
- `equals(Object obj)`: Compares string content
- `equalsIgnoreCase(String str)`: Case-insensitive comparison
- `compareTo(String str)`: Lexicographical comparison
- `compareToIgnoreCase(String str)`: Case-insensitive lexicographical comparison

**Search Methods**:
- `indexOf(int ch)`: First occurrence of character
- `lastIndexOf(int ch)`: Last occurrence of character
- `contains(CharSequence s)`: Checks if substring exists
- `startsWith(String prefix)`: Checks prefix
- `endsWith(String suffix)`: Checks suffix

**Modification Methods**:
- `substring(int beginIndex, int endIndex)`: Extracts substring
- `replace(char oldChar, char newChar)`: Replaces characters
- `replaceAll(String regex, String replacement)`: Regex replacement
- `trim()`: Removes leading/trailing whitespace
- `toUpperCase()`: Converts to uppercase
- `toLowerCase()`: Converts to lowercase

### 7. What is the difference between == and equals() for Strings?
**==**:
- Compares object references
- Checks if both references point to the same object
- Returns true for string literals in the pool
- Returns false for different objects with same content

**equals()**:
- Compares string content
- Returns true if characters are the same
- Works correctly for different objects with same content
- Should be used for string content comparison

### 8. What is the intern() method?
The `intern()` method:
- Returns a canonical representation of the string
- Adds the string to the String Pool if not present
- Returns the reference from the pool if already present
- Useful for memory optimization with many duplicate strings

```java
String str1 = new String("Hello");
String str2 = str1.intern(); // Returns "Hello" from pool
```

### 9. How does String concatenation work?
String concatenation can be done in several ways:

**+ operator**:
```java
String result = "Hello" + " " + "World";
// Compiler converts to StringBuilder internally
```

**concat() method**:
```java
String result = "Hello".concat(" ").concat("World");
```

**StringBuilder**:
```java
StringBuilder sb = new StringBuilder();
sb.append("Hello").append(" ").append("World");
String result = sb.toString();
```

### 10. What is the difference between substring() and split()?
**substring()**:
- Extracts a portion of the string
- Takes start and end indices
- Returns a single string
- More efficient for simple extraction

**split()**:
- Divides string based on delimiter
- Takes regex pattern
- Returns array of strings
- More flexible for complex parsing

## Advanced Questions

### 11. How does StringBuilder work internally?
StringBuilder uses:
- Internal character array (char[] value)
- Capacity management with automatic expansion
- Modifiable operations without creating new objects
- Efficient append and insert operations

```java
StringBuilder sb = new StringBuilder(16); // Initial capacity
sb.append("Hello"); // Modifies internal array directly
```

### 12. What are the performance implications of string operations?
**String operations**:
- Concatenation creates new objects
- Frequent operations cause memory overhead
- Garbage collection pressure

**StringBuilder operations**:
- In-place modifications
- Better performance for multiple operations
- Reduced memory allocation

**Best practices**:
- Use StringBuilder for loops and multiple concatenations
- Use String for constants and simple operations
- Consider StringBuffer for multi-threading

### 13. How does String work with regular expressions?
String provides regex support through:
- `matches(String regex)`: Full string match
- `replaceAll(String regex, String replacement)`: Replace all matches
- `replaceFirst(String regex, String replacement)`: Replace first match
- `split(String regex)`: Split by regex pattern

### 14. What is the difference between String.format() and formatted()?
**String.format()** (Java 5+):
```java
String result = String.format("Hello %s, age %d", name, age);
```

**formatted()** (Java 15+):
```java
String result = "Hello %s, age %d".formatted(name, age);
```

Both use the same format specifiers but formatted() is more readable.

### 15. How do you handle Unicode and encoding in Strings?
Java Strings use UTF-16 encoding:
- Each character is 2 bytes (char)
- Supplementary characters use surrogate pairs
- `getBytes()` method converts to byte arrays with specified charset
- `new String(byte[], charset)` constructs from bytes

## Practical Questions

### 16. How would you reverse a String?
```java
// Using StringBuilder
String reversed = new StringBuilder(str).reverse().toString();

// Using char array
char[] chars = str.toCharArray();
for (int i = 0, j = chars.length - 1; i < j; i++, j--) {
    char temp = chars[i];
    chars[i] = chars[j];
    chars[j] = temp;
}
String reversed = new String(chars);
```

### 17. How would you check if a String is a palindrome?
```java
boolean isPalindrome(String str) {
    int left = 0;
    int right = str.length() - 1;
    while (left < right) {
        if (str.charAt(left) != str.charAt(right)) {
            return false;
        }
        left++;
        right--;
    }
    return true;
}
```

### 18. How would you count words in a String?
```java
int wordCount = str.trim().isEmpty() ? 0 : str.trim().split("\\s+").length;

// Alternative approach
int wordCount = 0;
boolean inWord = false;
for (char c : str.toCharArray()) {
    if (Character.isWhitespace(c)) {
        inWord = false;
    } else if (!inWord) {
        wordCount++;
        inWord = true;
    }
}
```

### 19. How would you remove duplicate characters from a String?
```java
String removeDuplicates(String str) {
    StringBuilder sb = new StringBuilder();
    Set<Character> seen = new HashSet<>();
    for (char c : str.toCharArray()) {
        if (seen.add(c)) {
            sb.append(c);
        }
    }
    return sb.toString();
}
```

### 20. How would you find the most frequent character in a String?
```java
char mostFrequentChar(String str) {
    Map<Character, Integer> frequency = new HashMap<>();
    for (char c : str.toCharArray()) {
        frequency.put(c, frequency.getOrDefault(c, 0) + 1);
    }
    return Collections.max(frequency.entrySet(), 
        Map.Entry.comparingByValue()).getKey();
}
```

## Edge Cases and Scenarios

### 21. What happens when you concatenate null with String?
```java
String str = null + "Hello"; // "nullHello"
String result = "Hello" + null; // "Hellonull"
```

### 22. How do you handle empty vs null Strings?
```java
// Check for null or empty
if (str == null || str.isEmpty()) {
    // Handle null or empty
}

// Check for null, empty, or whitespace only
if (str == null || str.trim().isEmpty()) {
    // Handle null, empty, or whitespace
}
```

### 23. What is the difference between isEmpty() and length() == 0?
Functionally identical, but:
- `isEmpty()` is more readable and explicit
- `length() == 0` is slightly more verbose
- Both throw NullPointerException if string is null

### 24. How do you convert between String and numeric types?
```java
// String to primitive
int num = Integer.parseInt("123");
double d = Double.parseDouble("123.45");

// String to wrapper
Integer numObj = Integer.valueOf("123");

// Primitive to String
String str1 = String.valueOf(123);
String str2 = Integer.toString(123);
String str3 = 123 + "";
```

### 25. What is the difference between trim() and strip()?
**trim()** (Java 1.1+):
- Removes ASCII whitespace characters
- \u0020 (space), \t, \n, \r, \f

**strip()** (Java 11+):
- Removes all Unicode whitespace characters
- More comprehensive whitespace detection
- Better for international text

## Performance Questions

### 26. Which is faster: StringBuilder concatenation or + operator?
For single concatenations, + operator is optimized by compiler.
For multiple concatenations in loops, StringBuilder is faster:
```java
// Slower - creates many intermediate objects
String result = "";
for (int i = 0; i < 1000; i++) {
    result += i;
}

// Faster - single StringBuilder
StringBuilder sb = new StringBuilder();
for (int i = 0; i < 1000; i++) {
    sb.append(i);
}
String result = sb.toString();
```

### 27. What is the time complexity of common String operations?
- `charAt()`: O(1)
- `length()`: O(1)
- `substring()`: O(n) - creates new string
- `concat()`: O(n) - creates new string
- `replace()`: O(n)
- `indexOf()`: O(n*m) in worst case
- `split()`: O(n*m) where m is pattern complexity

### 28. How does String Pool affect memory usage?
String Pool:
- Reduces memory for duplicate literals
- Can cause memory leaks if too many strings are interned
- Garbage collection of pool strings is complex
- Use intern() judiciously

## Best Practices Questions

### 29. What are the best practices for String handling?
- Use String literals for constants
- Use StringBuilder for dynamic string building
- Use equals() for content comparison
- Check for null before calling methods
- Use appropriate encoding for byte conversions
- Consider memory usage for large string operations

### 30. How do you optimize String operations?
- Pre-size StringBuilder when possible
- Use char[] for character-by-character operations
- Cache frequently used strings
- Avoid unnecessary string creation
- Use efficient algorithms for string manipulation

## Java 8+ Features

### 31. How do Strings work with streams?
```java
// Convert to character stream
str.chars().forEach(System.out::println);

// Filter and collect
String result = str.chars()
    .filter(c -> Character.isUpperCase(c))
    .mapToObj(c -> String.valueOf((char) c))
    .collect(Collectors.joining());

// Join strings
List<String> words = Arrays.asList("Hello", "World");
String result = String.join(" ", words);
```

### 32. What are the new String methods in Java 11?
- `isBlank()`: Checks if string is empty or contains only whitespace
- `lines()`: Returns stream of lines
- `repeat(int count)`: Repeats string
- `strip()`, `stripLeading()`, `stripTrailing()`: Enhanced whitespace removal

### 33. What are the new String methods in Java 17?
- `transform(Function<String, R> f)`: Applies function to string
- `indent(int n)`: Changes indentation
- `stripIndent()`: Removes incidental indentation

## Testing and Debugging

### 34. How do you test String operations?
- Test with null, empty, and normal strings
- Test edge cases (single character, very long strings)
- Test Unicode characters and special characters
- Test performance with large strings
- Test thread safety for multi-threaded scenarios

### 35. What are common String bugs?
- NullPointerException on null strings
- IndexOutOfBoundsException for invalid indices
- Incorrect encoding handling
- Memory leaks with string concatenation in loops
- Incorrect regex patterns

## Real-World Scenarios

### 36. How would you implement a simple text search?
```java
boolean containsText(String text, String search) {
    return text.toLowerCase().contains(search.toLowerCase());
}

// Case-insensitive with word boundaries
Pattern pattern = Pattern.compile("\\b" + Pattern.quote(search) + "\\b", 
    Pattern.CASE_INSENSITIVE);
return pattern.matcher(text).find();
```

### 37. How would you validate user input as a String?
```java
boolean isValidEmail(String email) {
    return email != null && email.matches("^[A-Za-z0-9+_.-]+@(.+)$");
}

boolean isValidPhoneNumber(String phone) {
    return phone != null && phone.matches("^\\d{10}$");
}
```

### 38. How would you format data for display?
```java
String formatCurrency(double amount) {
    return String.format("$%.2f", amount);
}

String formatDate(LocalDate date) {
    return date.format(DateTimeFormatter.ofPattern("MM/dd/yyyy"));
}
```

## Summary

Strings are fundamental to Java programming and understanding them thoroughly is essential for:
- Text processing and manipulation
- Data validation and formatting
- File I/O and network communication
- User interface development
- Database operations

Mastering Strings involves understanding:
- Immutability and memory management
- Performance characteristics
- String manipulation techniques
- Regular expressions
- Unicode and encoding
- Best practices for efficient usage
