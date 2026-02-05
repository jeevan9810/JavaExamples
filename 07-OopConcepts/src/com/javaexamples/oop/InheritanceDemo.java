/**
 * InheritanceDemo - Demonstrates inheritance concepts in Java
 * 
 * This program demonstrates:
 * - Single inheritance
 * - Method overriding
 * - super keyword usage
 * - Constructor chaining
 * - IS-A relationship
 * - Dynamic method dispatch
 * - Abstract classes
 */

// Base class (Parent class)
class Animal {
    protected String name;
    protected int age;
    protected String species;
    
    public Animal() {
        this("Unknown", 0, "Unknown");
    }
    
    public Animal(String name, int age, String species) {
        this.name = name;
        this.age = age;
        this.species = species;
        System.out.println("Animal constructor called: " + name);
    }
    
    // Instance methods
    public void eat() {
        System.out.println(name + " is eating.");
    }
    
    public void sleep() {
        System.out.println(name + " is sleeping.");
    }
    
    public void makeSound() {
        System.out.println(name + " makes a generic animal sound.");
    }
    
    public void displayInfo() {
        System.out.println("Animal Info:");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Species: " + species);
    }
    
    // Getters and setters
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getSpecies() { return species; }
    
    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setSpecies(String species) { this.species = species; }
    
    @Override
    public String toString() {
        return "Animal{name='" + name + "', age=" + age + ", species='" + species + "'}";
    }
}

// Derived class (Child class)
class Dog extends Animal {
    private String breed;
    private boolean isTrained;
    
    public Dog() {
        super(); // Calls parent constructor
        this.breed = "Unknown";
        this.isTrained = false;
        System.out.println("Dog constructor called");
    }
    
    public Dog(String name, int age, String breed) {
        super(name, age, "Dog"); // Calls parameterized parent constructor
        this.breed = breed;
        this.isTrained = false;
        System.out.println("Dog parameterized constructor called");
    }
    
    // Method overriding
    @Override
    public void makeSound() {
        System.out.println(name + " barks: Woof! Woof!");
    }
    
    @Override
    public void displayInfo() {
        super.displayInfo(); // Call parent method
        System.out.println("Breed: " + breed);
        System.out.println("Trained: " + (isTrained ? "Yes" : "No"));
    }
    
    // Dog-specific methods
    public void wagTail() {
        System.out.println(name + " is wagging tail happily!");
    }
    
    public void fetch() {
        System.out.println(name + " is fetching the ball!");
    }
    
    public void train() {
        isTrained = true;
        System.out.println(name + " has been trained!");
    }
    
    // Getters and setters
    public String getBreed() { return breed; }
    public boolean isTrained() { return isTrained; }
    
    public void setBreed(String breed) { this.breed = breed; }
    public void setTrained(boolean trained) { this.isTrained = trained; }
    
    @Override
    public String toString() {
        return "Dog{name='" + name + "', age=" + age + ", breed='" + breed + 
               "', trained=" + isTrained + "}";
    }
}

// Another derived class
class Cat extends Animal {
    private boolean isIndoor;
    private String favoriteToy;
    
    public Cat(String name, int age, boolean isIndoor) {
        super(name, age, "Cat");
        this.isIndoor = isIndoor;
        this.favoriteToy = "Unknown";
        System.out.println("Cat constructor called");
    }
    
    @Override
    public void makeSound() {
        System.out.println(name + " meows: Meow! Meow!");
    }
    
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Indoor: " + (isIndoor ? "Yes" : "No"));
        System.out.println("Favorite Toy: " + favoriteToy);
    }
    
    // Cat-specific methods
    public void purr() {
        System.out.println(name + " is purring contentedly.");
    }
    
    public void climb() {
        System.out.println(name + " is climbing!");
    }
    
    public void play() {
        System.out.println(name + " is playing with " + favoriteToy);
    }
    
    // Getters and setters
    public boolean isIndoor() { return isIndoor; }
    public String getFavoriteToy() { return favoriteToy; }
    
    public void setIndoor(boolean indoor) { this.isIndoor = indoor; }
    public void setFavoriteToy(String favoriteToy) { this.favoriteToy = favoriteToy; }
    
    @Override
    public String toString() {
        return "Cat{name='" + name + "', age=" + age + 
               ", indoor=" + isIndoor + ", favoriteToy='" + favoriteToy + "'}";
    }
}

// Abstract class demonstration
abstract class Shape {
    protected String color;
    protected double area;
    
    public Shape(String color) {
        this.color = color;
        this.area = 0.0;
    }
    
    // Abstract method (must be implemented by subclasses)
    public abstract double calculateArea();
    
    // Concrete method
    public void displayColor() {
        System.out.println("Shape color: " + color);
    }
    
    // Abstract method
    public abstract void draw();
    
    // Getters
    public String getColor() { return color; }
    public double getArea() { return area; }
}

class Circle extends Shape {
    private double radius;
    
    public Circle(String color, double radius) {
        super(color);
        this.radius = radius;
        calculateArea(); // Calculate area during construction
    }
    
    @Override
    public double calculateArea() {
        area = Math.PI * radius * radius;
        return area;
    }
    
    @Override
    public void draw() {
        System.out.println("Drawing a " + color + " circle with radius " + radius);
    }
    
    public double getRadius() { return radius; }
    public void setRadius(double radius) { 
        this.radius = radius; 
        calculateArea(); // Recalculate area
    }
}

class Rectangle extends Shape {
    private double width;
    private double height;
    
    public Rectangle(String color, double width, double height) {
        super(color);
        this.width = width;
        this.height = height;
        calculateArea();
    }
    
    @Override
    public double calculateArea() {
        area = width * height;
        return area;
    }
    
    @Override
    public void draw() {
        System.out.println("Drawing a " + color + " rectangle " + 
                          width + " x " + height);
    }
    
    // Getters and setters
    public double getWidth() { return width; }
    public double getHeight() { return height; }
    
    public void setWidth(double width) { 
        this.width = width; 
        calculateArea();
    }
    
    public void setHeight(double height) { 
        this.height = height; 
        calculateArea();
    }
}

public class InheritanceDemo {
    
    public static void main(String[] args) {
        System.out.println("=== Inheritance Demonstration ===\n");
        
        // Demonstrate basic inheritance
        System.out.println("--- Basic Inheritance ---");
        Dog dog = new Dog("Buddy", 3, "Golden Retriever");
        Cat cat = new Cat("Whiskers", 2, true);
        
        dog.displayInfo();
        cat.displayInfo();
        
        System.out.println("\n--- Method Overriding ---");
        dog.makeSound(); // Dog's version
        cat.makeSound(); // Cat's version
        
        // Call parent methods
        dog.eat();
        cat.sleep();
        
        System.out.println("\n--- Subclass-Specific Methods ---");
        dog.wagTail();
        dog.train();
        dog.fetch();
        
        cat.purr();
        cat.climb();
        cat.setFavoriteToy("Yarn Ball");
        cat.play();
        
        System.out.println("\n--- Dynamic Method Dispatch ---");
        Animal[] animals = new Animal[4];
        animals[0] = new Dog("Max", 5, "Labrador");
        animals[1] = new Cat("Luna", 3, false);
        animals[2] = new Dog("Rocky", 2, "Bulldog");
        animals[3] = new Cat("Mittens", 4, true);
        
        for (Animal animal : animals) {
            animal.displayInfo();
            animal.makeSound(); // Calls appropriate overridden method
            System.out.println();
        }
        
        System.out.println("--- Abstract Classes ---");
        Circle circle = new Circle("Red", 5.0);
        Rectangle rectangle = new Rectangle("Blue", 4.0, 6.0);
        
        circle.draw();
        System.out.println("Circle area: " + circle.calculateArea());
        
        rectangle.draw();
        System.out.println("Rectangle area: " + rectangle.calculateArea());
        
        System.out.println("\n--- Polymorphism Example ---");
        Shape[] shapes = new Shape[3];
        shapes[0] = new Circle("Green", 3.0);
        shapes[1] = new Rectangle("Yellow", 2.0, 4.0);
        shapes[2] = new Circle("Purple", 2.5);
        
        for (Shape shape : shapes) {
            shape.displayColor();
            shape.draw();
            System.out.println("Area: " + shape.calculateArea());
            System.out.println();
        }
        
        System.out.println("--- instanceof Operator ---");
        for (Animal animal : animals) {
            System.out.print(animal.getName() + " is a ");
            if (animal instanceof Dog) {
                System.out.println("Dog");
                Dog dogAnimal = (Dog) animal; // Type casting
                dogAnimal.wagTail();
            } else if (animal instanceof Cat) {
                System.out.println("Cat");
                Cat catAnimal = (Cat) animal; // Type casting
                catAnimal.purr();
            }
        }
    }
}
