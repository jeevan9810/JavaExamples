package com.javaexamples.operators;

/**
 * RelationalOperators - Demonstrates relational operations in Java
 * 
 * This program shows:
 * - All relational operators (==, !=, >, <, >=, <=)
 * - Comparison of primitive types
 * - Comparison of objects (important differences)
 * - String comparison pitfalls
 * - Wrapper class comparison
 * - Real-world decision-making scenarios
 * 
 * @author Java Examples
 * @version 1.0
 * @since 1.0
 */
public class RelationalOperators {
    
    /**
     * Main method to demonstrate relational operators
     * 
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        System.out.println("=== Relational Operators Demo ===\n");
        
        // Demonstrate primitive comparisons
        demonstratePrimitiveComparisons();
        
        // Show object comparison differences
        demonstrateObjectComparisons();
        
        // Demonstrate string comparison
        demonstrateStringComparisons();
        
        // Show wrapper class comparisons
        demonstrateWrapperComparisons();
        
        // Real-world scenarios
        demonstrateRealWorldScenarios();
        
        // Common pitfalls
        demonstrateCommonPitfalls();
    }
    
    /**
     * Demonstrates relational operators with primitive types
     */
    private static void demonstratePrimitiveComparisons() {
        System.out.println("1. Primitive Type Comparisons:");
        
        // Integer comparisons
        int a = 10, b = 20, c = 10;
        
        System.out.println("Integer comparisons (a = " + a + ", b = " + b + ", c = " + c + "):");
        System.out.println("  a == b: " + (a == b));  // false
        System.out.println("  a != b: " + (a != b));  // true
        System.out.println("  a > b: " + (a > b));    // false
        System.out.println("  a < b: " + (a < b));    // true
        System.out.println("  a >= c: " + (a >= c));  // true
        System.out.println("  a <= c: " + (a <= c));  // true
        
        // Floating-point comparisons
        double x = 10.5, y = 10.5000000001;
        
        System.out.println("\nFloating-point comparisons (x = " + x + ", y = " + y + "):");
        System.out.println("  x == y: " + (x == y));  // false
        System.out.println("  x > y: " + (x > y));    // false
        System.out.println("  x < y: " + (x < y));    // true
        
        // Character comparisons (based on Unicode values)
        char char1 = 'A', char2 = 'B', char3 = 'a';
        
        System.out.println("\nCharacter comparisons:");
        System.out.println("  'A' == 'B': " + (char1 == char2));  // false
        System.out.println("  'A' < 'B': " + (char1 < char2));      // true (65 < 66)
        System.out.println("  'A' < 'a': " + (char1 < char3));      // true (65 < 97)
        
        // Boolean comparisons
        boolean bool1 = true, bool2 = false;
        
        System.out.println("\nBoolean comparisons:");
        System.out.println("  true == false: " + (bool1 == bool2));  // false
        System.out.println("  true != false: " + (bool1 != bool2));  // true
        
        System.out.println();
    }
    
    /**
     * Demonstrates object comparison using == vs equals()
     */
    private static void demonstrateObjectComparisons() {
        System.out.println("2. Object Comparisons (== vs equals()):");
        
        // String objects
        String str1 = new String("Hello");
        String str2 = new String("Hello");
        String str3 = "Hello";
        String str4 = "Hello";
        
        System.out.println("String comparisons:");
        System.out.println("  str1 = new String(\"Hello\")");
        System.out.println("  str2 = new String(\"Hello\")");
        System.out.println("  str3 = \"Hello\" (literal)");
        System.out.println("  str4 = \"Hello\" (literal)");
        
        System.out.println("\n  Using == (reference comparison):");
        System.out.println("    str1 == str2: " + (str1 == str2));  // false (different objects)
        System.out.println("    str1 == str3: " + (str1 == str3));  // false (object vs literal)
        System.out.println("    str3 == str4: " + (str3 == str4));  // true (same literal from string pool)
        
        System.out.println("\n  Using equals() (value comparison):");
        System.out.println("    str1.equals(str2): " + str1.equals(str2));  // true
        System.out.println("    str1.equals(str3): " + str1.equals(str3));  // true
        System.out.println("    str3.equals(str4): " + str3.equals(str4));  // true
        
        // Custom object comparison
        Person person1 = new Person("John", 25);
        Person person2 = new Person("John", 25);
        Person person3 = person1;
        
        System.out.println("\nCustom object comparisons:");
        System.out.println("  person1 == person2: " + (person1 == person2));  // false
        System.out.println("  person1 == person3: " + (person1 == person3));  // true
        System.out.println("  person1.equals(person2): " + person1.equals(person2));  // true (if equals() is overridden)
        
        System.out.println();
    }
    
    /**
     * Demonstrates string comparison best practices
     */
    private static void demonstrateStringComparisons() {
        System.out.println("3. String Comparison Best Practices:");
        
        String input = "hello";
        String command = "HELLO";
        
        // Case-sensitive comparison
        System.out.println("Case-sensitive comparison:");
        System.out.println("  input.equals(command): " + input.equals(command));  // false
        
        // Case-insensitive comparison
        System.out.println("\nCase-insensitive comparison:");
        System.out.println("  input.equalsIgnoreCase(command): " + input.equalsIgnoreCase(command));  // true
        
        // Comparing with null (safe way)
        String nullString = null;
        System.out.println("\nSafe null comparison:");
        System.out.println("  \"hello\".equals(nullString): " + "hello".equals(nullString));  // false (safe)
        // System.out.println("  nullString.equals(\"hello\"): " + nullString.equals("hello"));  // NullPointerException
        
        // compareTo() for ordering
        String str1 = "apple", str2 = "banana", str3 = "apple";
        System.out.println("\nString ordering (compareTo):");
        System.out.println("  \"apple\".compareTo(\"banana\"): " + str1.compareTo(str2));  // negative
        System.out.println("  \"banana\".compareTo(\"apple\"): " + str2.compareTo(str1));  // positive
        System.out.println("  \"apple\".compareTo(\"apple\"): " + str1.compareTo(str3));  // zero
        
        // Lexicographical comparison with operators
        System.out.println("\nLexicographical comparison:");
        System.out.println("  \"apple\" < \"banana\": " + (str1.compareTo(str2) < 0));  // true
        System.out.println("  \"apple\" <= \"apple\": " + (str1.compareTo(str3) <= 0));  // true
        
        System.out.println();
    }
    
    /**
     * Demonstrates wrapper class comparisons
     */
    private static void demonstrateWrapperComparisons() {
        System.out.println("4. Wrapper Class Comparisons:");
        
        // Integer cache behavior
        Integer int1 = 100;    // Within cache range (-128 to 127)
        Integer int2 = 100;
        Integer int3 = 200;    // Outside cache range
        Integer int4 = 200;
        
        System.out.println("Integer cache behavior:");
        System.out.println("  Integer int1 = 100, int2 = 100");
        System.out.println("  Integer int3 = 200, int4 = 200");
        
        System.out.println("\n  Using ==:");
        System.out.println("    int1 == int2: " + (int1 == int2));  // true (cached)
        System.out.println("    int3 == int4: " + (int3 == int4));  // false (not cached)
        
        System.out.println("\n  Using equals():");
        System.out.println("    int1.equals(int2): " + int1.equals(int2));  // true
        System.out.println("    int3.equals(int4): " + int3.equals(int4));  // true
        
        // Comparison with primitives
        Integer wrapper = 100;
        int primitive = 100;
        
        System.out.println("\nWrapper vs primitive comparison:");
        System.out.println("  wrapper == primitive: " + (wrapper == primitive));  // true (unboxing)
        System.out.println("  wrapper.equals(primitive): " + wrapper.equals(primitive));  // Error! Cannot use primitive
        
        // Different wrapper types
        Double doubleValue = 100.0;
        Integer integerValue = 100;
        
        System.out.println("\nDifferent wrapper types:");
        System.out.println("  doubleValue == integerValue: " + (doubleValue == integerValue));  // true (unboxing to double)
        System.out.println("  doubleValue.equals(integerValue): " + doubleValue.equals(integerValue));  // false (different types)
        
        System.out.println();
    }
    
    /**
     * Demonstrates real-world scenarios using relational operators
     */
    private static void demonstrateRealWorldScenarios() {
        System.out.println("5. Real-World Scenarios:");
        
        // Age validation
        int age = 25;
        boolean isAdult = age >= 18;
        boolean isSenior = age >= 65;
        boolean isTeenager = age >= 13 && age <= 19;
        
        System.out.println("Age validation (age = " + age + "):");
        System.out.println("  Is adult: " + isAdult);
        System.out.println("  Is senior: " + isSenior);
        System.out.println("  Is teenager: " + isTeenager);
        
        // Grade classification
        int score = 85;
        char grade;
        if (score >= 90) {
            grade = 'A';
        } else if (score >= 80) {
            grade = 'B';
        } else if (score >= 70) {
            grade = 'C';
        } else if (score >= 60) {
            grade = 'D';
        } else {
            grade = 'F';
        }
        
        System.out.println("\nGrade classification (score = " + score + "):");
        System.out.println("  Grade: " + grade);
        
        // Temperature ranges
        double temperature = 22.5;
        boolean isComfortable = temperature >= 20.0 && temperature <= 25.0;
        boolean isHot = temperature > 30.0;
        boolean isCold = temperature < 10.0;
        
        System.out.println("\nTemperature classification (temp = " + temperature + "°C):");
        System.out.println("  Is comfortable: " + isComfortable);
        System.out.println("  Is hot: " + isHot);
        System.out.println("  Is cold: " + isCold);
        
        // Password validation
        String password = "MyPass123";
        boolean hasMinLength = password.length() >= 8;
        boolean hasUpperCase = !password.equals(password.toLowerCase());
        boolean hasLowerCase = !password.equals(password.toUpperCase());
        boolean hasDigit = password.matches(".*\\d.*");
        
        System.out.println("\nPassword validation:");
        System.out.println("  Password: " + password);
        System.out.println("  Has minimum length (8+): " + hasMinLength);
        System.out.println("  Has uppercase: " + hasUpperCase);
        System.out.println("  Has lowercase: " + hasLowerCase);
        System.out.println("  Has digit: " + hasDigit);
        System.out.println("  Is valid password: " + (hasMinLength && hasUpperCase && hasLowerCase && hasDigit));
        
        System.out.println();
    }
    
    /**
     * Demonstrates common pitfalls and how to avoid them
     */
    private static void demonstrateCommonPitfalls() {
        System.out.println("6. Common Pitfalls and Solutions:");
        
        // Pitfall 1: Using == for string comparison
        String str1 = new String("test");
        String str2 = new String("test");
        
        System.out.println("Pitfall 1: String comparison");
        System.out.println("  Wrong: str1 == str2: " + (str1 == str2));  // false
        System.out.println("  Correct: str1.equals(str2): " + str1.equals(str2));  // true
        
        // Pitfall 2: Floating-point precision
        double a = 0.1 + 0.2;
        double b = 0.3;
        
        System.out.println("\nPitfall 2: Floating-point precision");
        System.out.println("  0.1 + 0.2 == 0.3: " + (a == b));  // false
        System.out.println("  Math.abs(a - b) < 0.0001: " + (Math.abs(a - b) < 0.0001));  // true
        
        // Pitfall 3: Integer overflow in comparisons
        int maxInt = Integer.MAX_VALUE;
        boolean overflowComparison = maxInt + 1 > maxInt;
        
        System.out.println("\nPitfall 3: Integer overflow");
        System.out.println("  MAX_VALUE + 1 > MAX_VALUE: " + overflowComparison);  // false due to overflow
        
        // Pitfall 4: Comparing different numeric types
        long bigLong = 10000000000L;
        int smallInt = 100;
        
        System.out.println("\nPitfall 4: Mixed type comparisons");
        System.out.println("  bigLong > smallInt: " + (bigLong > smallInt));  // true
        System.out.println("  (int)bigLong > smallInt: " + ((int)bigLong > smallInt));  // Might be false due to truncation
        
        // Pitfall 5: Null pointer in comparisons
        String nullString = null;
        
        System.out.println("\nPitfall 5: Null pointer comparison");
        System.out.println("  \"hello\".equals(nullString): " + "hello".equals(nullString));  // Safe
        System.out.println("  nullString.equals(\"hello\"): Would throw NullPointerException");
        
        System.out.println();
    }
    
    /**
     * Simple Person class for demonstration
     */
    static class Person {
        private String name;
        private int age;
        
        public Person(String name, int age) {
            this.name = name;
            this.age = age;
        }
        
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Person person = (Person) obj;
            return age == person.age && java.util.Objects.equals(name, person.name);
        }
        
        @Override
        public String toString() {
            return "Person{name='" + name + "', age=" + age + "}";
        }
    }
}
