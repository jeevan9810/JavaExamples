/**
 * CalculatorDemo - Practical calculator application using operators
 * 
 * This program demonstrates real-world usage of various operators:
 * - Arithmetic operators for calculations
 * - Relational operators for comparisons
 * - Logical operators for validation
 * - Assignment operators for updating values
 * - Ternary operator for conditional logic
 */

public class CalculatorDemo {
    
    public static void main(String[] args) {
        System.out.println("=== Practical Calculator Demo ===\n");
        
        // Basic calculator operations
        demonstrateBasicCalculator();
        
        // Scientific calculator operations
        demonstrateScientificCalculator();
        
        // Financial calculator
        demonstrateFinancialCalculator();
        
        // Unit converter
        demonstrateUnitConverter();
        
        // Grade calculator
        demonstrateGradeCalculator();
    }
    
    /**
     * Demonstrates basic calculator operations
     */
    static void demonstrateBasicCalculator() {
        System.out.println("1. Basic Calculator:");
        
        double a = 15.5, b = 4.2;
        
        System.out.println("Numbers: a = " + a + ", b = " + b);
        System.out.println("  Addition: " + a + " + " + b + " = " + (a + b));
        System.out.println("  Subtraction: " + a + " - " + b + " = " + (a - b));
        System.out.println("  Multiplication: " + a + " × " + b + " = " + (a * b));
        System.out.println("  Division: " + a + " ÷ " + b + " = " + (a / b));
        System.out.println("  Modulus: " + a + " % " + b + " = " + (a % b));
        
        // Using compound assignment
        double result = a;
        result += b;
        System.out.println("  Compound addition: " + a + " += " + b + " = " + result);
        
        System.out.println();
    }
    
    /**
     * Demonstrates scientific calculator operations
     */
    static void demonstrateScientificCalculator() {
        System.out.println("2. Scientific Calculator:");
        
        double angle = 45; // degrees
        double radians = Math.toRadians(angle);
        
        System.out.println("Angle: " + angle + "°");
        System.out.println("  Sine: " + Math.sin(radians));
        System.out.println("  Cosine: " + Math.cos(radians));
        System.out.println("  Tangent: " + Math.tan(radians));
        
        // Power and square root
        double base = 2, exponent = 8;
        System.out.println("\nPower operations:");
        System.out.println("  " + base + "^" + exponent + " = " + Math.pow(base, exponent));
        System.out.println("  √" + exponent + " = " + Math.sqrt(exponent));
        
        // Logarithmic operations
        double value = 100;
        System.out.println("\nLogarithmic operations:");
        System.out.println("  log(" + value + ") = " + Math.log10(value));
        System.out.println("  ln(" + value + ") = " + Math.log(value));
        
        System.out.println();
    }
    
    /**
     * Demonstrates financial calculator
     */
    static void demonstrateFinancialCalculator() {
        System.out.println("3. Financial Calculator:");
        
        double principal = 10000;
        double rate = 5.5; // annual percentage rate
        int years = 5;
        
        // Simple interest
        double simpleInterest = principal * rate * years / 100;
        System.out.println("Simple Interest:");
        System.out.println("  Principal: $" + principal);
        System.out.println("  Rate: " + rate + "%");
        System.out.println("  Time: " + years + " years");
        System.out.println("  Interest: $" + String.format("%.2f", simpleInterest));
        System.out.println("  Total: $" + String.format("%.2f", principal + simpleInterest));
        
        // Compound interest
        double compoundInterest = principal * Math.pow(1 + rate/100/12, years * 12) - principal;
        System.out.println("\nCompound Interest (monthly compounding):");
        System.out.println("  Interest: $" + String.format("%.2f", compoundInterest));
        System.out.println("  Total: $" + String.format("%.2f", principal + compoundInterest));
        
        // Loan payment calculation
        double loanAmount = 200000;
        double annualRate = 4.5;
        int loanYears = 30;
        double monthlyRate = annualRate / 100 / 12;
        int numPayments = loanYears * 12;
        
        double monthlyPayment = loanAmount * monthlyRate * Math.pow(1 + monthlyRate, numPayments) / 
                             (Math.pow(1 + monthlyRate, numPayments) - 1);
        
        System.out.println("\nLoan Payment:");
        System.out.println("  Loan Amount: $" + loanAmount);
        System.out.println("  Annual Rate: " + annualRate + "%");
        System.out.println("  Term: " + loanYears + " years");
        System.out.println("  Monthly Payment: $" + String.format("%.2f", monthlyPayment));
        
        System.out.println();
    }
    
    /**
     * Demonstrates unit converter
     */
    static void demonstrateUnitConverter() {
        System.out.println("4. Unit Converter:");
        
        // Temperature conversion
        double celsius = 25;
        double fahrenheit = celsius * 9.0 / 5.0 + 32;
        double kelvin = celsius + 273.15;
        
        System.out.println("Temperature Conversion:");
        System.out.println("  " + celsius + "°C = " + String.format("%.1f", fahrenheit) + "°F");
        System.out.println("  " + celsius + "°C = " + String.format("%.2f", kelvin) + "K");
        
        // Length conversion
        double meters = 100;
        double feet = meters * 3.28084;
        double miles = meters / 1609.34;
        
        System.out.println("\nLength Conversion:");
        System.out.println("  " + meters + " meters = " + String.format("%.2f", feet) + " feet");
        System.out.println("  " + meters + " meters = " + String.format("%.4f", miles) + " miles");
        
        // Weight conversion
        double kilograms = 70;
        double pounds = kilograms * 2.20462;
        double ounces = kilograms * 35.274;
        
        System.out.println("\nWeight Conversion:");
        System.out.println("  " + kilograms + " kg = " + String.format("%.2f", pounds) + " lbs");
        System.out.println("  " + kilograms + " kg = " + String.format("%.2f", ounces) + " oz");
        
        System.out.println();
    }
    
    /**
     * Demonstrates grade calculator with conditional logic
     */
    static void demonstrateGradeCalculator() {
        System.out.println("5. Grade Calculator:");
        
        int[] scores = {95, 87, 73, 61, 45, 88, 92};
        
        for (int score : scores) {
            // Using ternary operator for grade assignment
            char grade = (score >= 90) ? 'A' :
                        (score >= 80) ? 'B' :
                        (score >= 70) ? 'C' :
                        (score >= 60) ? 'D' : 'F';
            
            // Using ternary for remarks
            String remarks = (grade == 'A' || grade == 'B') ? "Excellent" :
                           (grade == 'C') ? "Good" :
                           (grade == 'D') ? "Needs Improvement" : "Poor";
            
            // Using logical operators for honors
            boolean honors = (score >= 85) && (score <= 100);
            String honorsText = honors ? " (Honors)" : "";
            
            System.out.println("  Score: " + score + " → Grade: " + grade + " - " + remarks + honorsText);
        }
        
        // Calculate average
        double sum = 0;
        for (int score : scores) {
            sum += score;
        }
        double average = sum / scores.length;
        
        char averageGrade = (average >= 90) ? 'A' :
                           (average >= 80) ? 'B' :
                           (average >= 70) ? 'C' :
                           (average >= 60) ? 'D' : 'F';
        
        System.out.println("\n  Average Score: " + String.format("%.1f", average));
        System.out.println("  Average Grade: " + averageGrade);
        
        System.out.println();
    }
    
    /**
     * Demonstrates BMI calculator with health recommendations
     */
    static void demonstrateBMICalculator() {
        System.out.println("6. BMI Calculator:");
        
        double weight = 70; // kg
        double height = 1.75; // meters
        
        double bmi = weight / (height * height);
        
        System.out.println("Weight: " + weight + " kg");
        System.out.println("Height: " + height + " m");
        System.out.println("BMI: " + String.format("%.1f", bmi));
        
        // Using nested ternary for BMI category
        String category = (bmi < 18.5) ? "Underweight" :
                         (bmi < 25) ? "Normal weight" :
                         (bmi < 30) ? "Overweight" : "Obese";
        
        System.out.println("Category: " + category);
        
        // Health recommendation using logical operators
        String recommendation = (bmi < 18.5) ? "Consider increasing calorie intake" :
                              (bmi >= 18.5 && bmi < 25) ? "Maintain healthy lifestyle" :
                              (bmi >= 25 && bmi < 30) ? "Consider exercise and diet" :
                              "Consult healthcare provider";
        
        System.out.println("Recommendation: " + recommendation);
        
        System.out.println();
    }
    
    /**
     * Demonstrates discount calculator
     */
    static void demonstrateDiscountCalculator() {
        System.out.println("7. Discount Calculator:");
        
        double originalPrice = 100;
        boolean isMember = true;
        int quantity = 5;
        
        // Calculate discount based on multiple conditions
        double discountRate = 0.0;
        
        if (quantity >= 10) {
            discountRate = 0.20; // 20% for bulk purchase
        } else if (quantity >= 5) {
            discountRate = 0.10; // 10% for medium purchase
        }
        
        // Additional member discount using logical operators
        if (isMember && discountRate > 0) {
            discountRate += 0.05; // Additional 5% for members
        }
        
        double discountAmount = originalPrice * discountRate;
        double finalPrice = originalPrice - discountAmount;
        
        System.out.println("Original Price: $" + originalPrice);
        System.out.println("Quantity: " + quantity);
        System.out.println("Is Member: " + isMember);
        System.out.println("Discount Rate: " + (discountRate * 100) + "%");
        System.out.println("Discount Amount: $" + String.format("%.2f", discountAmount));
        System.out.println("Final Price: $" + String.format("%.2f", finalPrice));
        
        System.out.println();
    }
}
