/**
 * PolymorphismDemo - Demonstrates polymorphism concepts in Java
 * 
 * This program demonstrates:
 * - Compile-time polymorphism (method overloading)
 * - Runtime polymorphism (method overriding)
 * - Dynamic method dispatch
 * - Interface-based polymorphism
 * - Abstract class polymorphism
 * - Covariant return types
 */

// Interface for polymorphism demonstration
interface Drawable {
    void draw();
    double getArea();
    String getType();
}

// Abstract class
abstract class Shape implements Drawable {
    protected String color;
    protected double x, y; // Position coordinates
    
    public Shape(String color, double x, double y) {
        this.color = color;
        this.x = x;
        this.y = y;
    }
    
    // Concrete method
    public void move(double deltaX, double deltaY) {
        this.x += deltaX;
        this.y += deltaY;
        System.out.println(getType() + " moved to (" + x + ", " + y + ")");
    }
    
    // Abstract methods
    public abstract void resize(double factor);
    
    // Default interface method implementation
    @Override
    public String getType() {
        return this.getClass().getSimpleName();
    }
    
    // Getters
    public String getColor() { return color; }
    public double getX() { return x; }
    public double getY() { return y; }
}

// Concrete classes
class Circle extends Shape {
    private double radius;
    
    public Circle(String color, double x, double y, double radius) {
        super(color, x, y);
        this.radius = radius;
    }
    
    // Method overloading (compile-time polymorphism)
    public void setRadius(double radius) {
        this.radius = radius;
    }
    
    public void setRadius(int radius) {
        this.radius = (double) radius;
    }
    
    public void setRadius(String radius) {
        try {
            this.radius = Double.parseDouble(radius);
        } catch (NumberFormatException e) {
            System.out.println("Invalid radius value");
        }
    }
    
    @Override
    public void draw() {
        System.out.println("Drawing " + color + " circle at (" + x + ", " + y + 
                          ") with radius " + radius);
    }
    
    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }
    
    @Override
    public void resize(double factor) {
        radius *= factor;
        System.out.println("Circle resized by factor " + factor + 
                          ", new radius: " + radius);
    }
    
    // Covariant return type
    @Override
    public Circle clone() {
        return new Circle(color, x, y, radius);
    }
    
    public double getRadius() { return radius; }
}

class Rectangle extends Shape {
    private double width, height;
    
    public Rectangle(String color, double x, double y, double width, double height) {
        super(color, x, y);
        this.width = width;
        this.height = height;
    }
    
    // Method overloading
    public void setDimensions(double width, double height) {
        this.width = width;
        this.height = height;
    }
    
    public void setDimensions(int width, int height) {
        this.width = (double) width;
        this.height = (double) height;
    }
    
    public void setDimensions(String width, String height) {
        try {
            this.width = Double.parseDouble(width);
            this.height = Double.parseDouble(height);
        } catch (NumberFormatException e) {
            System.out.println("Invalid dimension values");
        }
    }
    
    @Override
    public void draw() {
        System.out.println("Drawing " + color + " rectangle at (" + x + ", " + y + 
                          ") with width " + width + " and height " + height);
    }
    
    @Override
    public double getArea() {
        return width * height;
    }
    
    @Override
    public void resize(double factor) {
        width *= factor;
        height *= factor;
        System.out.println("Rectangle resized by factor " + factor + 
                          ", new dimensions: " + width + " x " + height);
    }
    
    // Covariant return type
    @Override
    public Rectangle clone() {
        return new Rectangle(color, x, y, width, height);
    }
    
    public double getWidth() { return width; }
    public double getHeight() { return height; }
}

class Triangle extends Shape {
    private double base, height;
    
    public Triangle(String color, double x, double y, double base, double height) {
        super(color, x, y);
        this.base = base;
        this.height = height;
    }
    
    @Override
    public void draw() {
        System.out.println("Drawing " + color + " triangle at (" + x + ", " + y + 
                          ") with base " + base + " and height " + height);
    }
    
    @Override
    public double getArea() {
        return 0.5 * base * height;
    }
    
    @Override
    public void resize(double factor) {
        base *= factor;
        height *= factor;
        System.out.println("Triangle resized by factor " + factor + 
                          ", new dimensions: base " + base + ", height " + height);
    }
    
    // Covariant return type
    @Override
    public Triangle clone() {
        return new Triangle(color, x, y, base, height);
    }
    
    public double getBase() { return base; }
    public double getHeight() { return height; }
}

// Another interface for multiple polymorphism
interface Movable {
    void move(double deltaX, double deltaY);
    void rotate(double angle);
}

class Polygon extends Shape implements Movable {
    private int sides;
    private double sideLength;
    
    public Polygon(String color, double x, double y, int sides, double sideLength) {
        super(color, x, y);
        this.sides = sides;
        this.sideLength = sideLength;
    }
    
    @Override
    public void draw() {
        System.out.println("Drawing " + color + " polygon with " + sides + 
                          " sides at (" + x + ", " + y + ")");
    }
    
    @Override
    public double getArea() {
        // Regular polygon area formula
        return (sides * sideLength * sideLength) / (4 * Math.tan(Math.PI / sides));
    }
    
    @Override
    public void resize(double factor) {
        sideLength *= factor;
        System.out.println("Polygon resized by factor " + factor + 
                          ", new side length: " + sideLength);
    }
    
    @Override
    public void rotate(double angle) {
        System.out.println(getType() + " rotated by " + angle + " degrees");
    }
    
    public int getSides() { return sides; }
    public double getSideLength() { return sideLength; }
}

// Class demonstrating method overloading extensively
class Calculator {
    
    // Method overloading with different parameter types
    public int add(int a, int b) {
        System.out.println("int add called");
        return a + b;
    }
    
    public double add(double a, double b) {
        System.out.println("double add called");
        return a + b;
    }
    
    public String add(String a, String b) {
        System.out.println("String add called");
        return a + b;
    }
    
    // Method overloading with different number of parameters
    public int multiply(int a, int b) {
        System.out.println("multiply with 2 params called");
        return a * b;
    }
    
    public int multiply(int a, int b, int c) {
        System.out.println("multiply with 3 params called");
        return a * b * c;
    }
    
    public int multiply(int a, int b, int c, int d) {
        System.out.println("multiply with 4 params called");
        return a * b * c * d;
    }
    
    // Method overloading with varargs
    public int sum(int... numbers) {
        System.out.println("varargs sum called");
        int total = 0;
        for (int num : numbers) {
            total += num;
        }
        return total;
    }
    
    public double sum(double... numbers) {
        System.out.println("double varargs sum called");
        double total = 0;
        for (double num : numbers) {
            total += num;
        }
        return total;
    }
}

public class PolymorphismDemo {
    
    public static void main(String[] args) {
        System.out.println("=== Polymorphism Demonstration ===\n");
        
        // Compile-time polymorphism (method overloading)
        System.out.println("--- Compile-time Polymorphism ---");
        Calculator calc = new Calculator();
        
        System.out.println("5 + 3 = " + calc.add(5, 3));
        System.out.println("5.5 + 3.2 = " + calc.add(5.5, 3.2));
        System.out.println("\"Hello\" + \"World\" = " + calc.add("Hello", "World"));
        
        System.out.println("\n2 * 3 = " + calc.multiply(2, 3));
        System.out.println("2 * 3 * 4 = " + calc.multiply(2, 3, 4));
        System.out.println("2 * 3 * 4 * 5 = " + calc.multiply(2, 3, 4, 5));
        
        System.out.println("\nSum of 1, 2, 3, 4, 5 = " + calc.sum(1, 2, 3, 4, 5));
        System.out.println("Sum of 1.1, 2.2, 3.3 = " + calc.sum(1.1, 2.2, 3.3));
        
        // Runtime polymorphism (method overriding)
        System.out.println("\n--- Runtime Polymorphism ---");
        
        // Create shapes
        Circle circle = new Circle("Red", 10, 20, 5.0);
        Rectangle rectangle = new Rectangle("Blue", 30, 40, 8.0, 6.0);
        Triangle triangle = new Triangle("Green", 50, 60, 10.0, 8.0);
        Polygon polygon = new Polygon("Yellow", 70, 80, 6, 4.0);
        
        // Polymorphic array
        Shape[] shapes = {circle, rectangle, triangle, polygon};
        
        System.out.println("\nDrawing all shapes:");
        for (Shape shape : shapes) {
            shape.draw(); // Dynamic method dispatch
            System.out.println("Area: " + shape.getArea());
            System.out.println("Type: " + shape.getType());
            System.out.println();
        }
        
        // Interface-based polymorphism
        System.out.println("--- Interface-based Polymorphism ---");
        Drawable[] drawables = {circle, rectangle, triangle, polygon};
        
        System.out.println("Drawing using Drawable interface:");
        for (Drawable drawable : drawables) {
            drawable.draw();
            System.out.println("Area: " + drawable.getArea());
            System.out.println("Type: " + drawable.getType());
            System.out.println();
        }
        
        // Multiple interface polymorphism
        System.out.println("--- Multiple Interface Polymorphism ---");
        Movable[] movables = {polygon};
        
        for (Movable movable : movables) {
            movable.move(10, 15);
            movable.rotate(45);
        }
        
        // Polymorphic method calls
        System.out.println("--- Polymorphic Method Calls ---");
        processShape(circle);
        processShape(rectangle);
        processShape(triangle);
        processShape(polygon);
        
        // Covariant return types
        System.out.println("\n--- Covariant Return Types ---");
        Circle clonedCircle = circle.clone();
        Rectangle clonedRectangle = rectangle.clone();
        
        System.out.println("Original circle: " + circle.getRadius());
        System.out.println("Cloned circle: " + clonedCircle.getRadius());
        
        // Dynamic method dispatch with type checking
        System.out.println("\n--- Dynamic Method Dispatch with Type Checking ---");
        for (Shape shape : shapes) {
            System.out.println("Processing " + shape.getType());
            
            if (shape instanceof Circle) {
                Circle c = (Circle) shape;
                System.out.println("  Circle radius: " + c.getRadius());
            } else if (shape instanceof Rectangle) {
                Rectangle r = (Rectangle) shape;
                System.out.println("  Rectangle dimensions: " + r.getWidth() + " x " + r.getHeight());
            } else if (shape instanceof Triangle) {
                Triangle t = (Triangle) shape;
                System.out.println("  Triangle base: " + t.getBase() + ", height: " + t.getHeight());
            } else if (shape instanceof Polygon) {
                Polygon p = (Polygon) shape;
                System.out.println("  Polygon sides: " + p.getSides() + ", side length: " + p.getSideLength());
            }
            
            shape.resize(1.5); // Polymorphic call
            System.out.println();
        }
        
        // Polymorphism with collections
        System.out.println("--- Polymorphism with Collections ---");
        java.util.List<Drawable> drawableList = new java.util.ArrayList<>();
        drawableList.add(new Circle("Purple", 0, 0, 3.0));
        drawableList.add(new Rectangle("Orange", 0, 0, 5.0, 4.0));
        drawableList.add(new Triangle("Pink", 0, 0, 6.0, 4.0));
        
        System.out.println("Total shapes in list: " + drawableList.size());
        double totalArea = 0;
        
        for (Drawable drawable : drawableList) {
            drawable.draw();
            totalArea += drawable.getArea();
        }
        
        System.out.println("Total area of all shapes: " + totalArea);
    }
    
    // Polymorphic method
    public static void processShape(Shape shape) {
        System.out.println("Processing shape: " + shape.getType());
        shape.draw();
        shape.move(5, 5);
        shape.resize(1.2);
        System.out.println("Final area: " + shape.getArea());
        System.out.println();
    }
}
