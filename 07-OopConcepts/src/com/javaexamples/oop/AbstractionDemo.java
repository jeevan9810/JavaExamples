/**
 * AbstractionDemo - Demonstrates abstraction concepts in Java
 * 
 * This program demonstrates:
 * - Abstract classes
 * - Interfaces
 * - Abstract methods
 * - Concrete implementations
 * - Multiple inheritance through interfaces
 * - Default methods in interfaces
 * - Functional interfaces
 */

// Abstract class example
abstract class Vehicle {
    protected String brand;
    protected String model;
    protected int year;
    protected boolean isRunning;
    
    public Vehicle(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.isRunning = false;
        System.out.println("Vehicle created: " + year + " " + brand + " " + model);
    }
    
    // Concrete methods (common to all vehicles)
    public void start() {
        if (!isRunning) {
            isRunning = true;
            System.out.println(brand + " " + model + " started");
            onStart();
        } else {
            System.out.println(brand + " " + model + " is already running");
        }
    }
    
    public void stop() {
        if (isRunning) {
            isRunning = false;
            System.out.println(brand + " " + model + " stopped");
            onStop();
        } else {
            System.out.println(brand + " " + model + " is already stopped");
        }
    }
    
    public void displayInfo() {
        System.out.println("Vehicle Information:");
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
        System.out.println("Status: " + (isRunning ? "Running" : "Stopped"));
    }
    
    // Abstract methods (must be implemented by subclasses)
    public abstract void accelerate();
    public abstract void brake();
    public abstract String getVehicleType();
    
    // Hook methods (optional to override)
    protected void onStart() {
        // Default implementation - can be overridden
    }
    
    protected void onStop() {
        // Default implementation - can be overridden
    }
    
    // Getters
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public int getYear() { return year; }
    public boolean isRunning() { return isRunning; }
}

// Concrete implementations
class Car extends Vehicle {
    private int numberOfDoors;
    private String fuelType;
    
    public Car(String brand, String model, int year, int numberOfDoors, String fuelType) {
        super(brand, model, year);
        this.numberOfDoors = numberOfDoors;
        this.fuelType = fuelType;
    }
    
    @Override
    public void accelerate() {
        if (isRunning) {
            System.out.println(brand + " " + model + " is accelerating");
        } else {
            System.out.println("Cannot accelerate - " + brand + " " + model + " is not running");
        }
    }
    
    @Override
    public void brake() {
        System.out.println(brand + " " + model + " is braking");
    }
    
    @Override
    public String getVehicleType() {
        return "Car";
    }
    
    @Override
    protected void onStart() {
        System.out.println("Car engine started with " + fuelType + " fuel");
    }
    
    // Car-specific methods
    public void openTrunk() {
        System.out.println("Trunk opened");
    }
    
    public void activateCruiseControl() {
        if (isRunning) {
            System.out.println("Cruise control activated");
        } else {
            System.out.println("Cannot activate cruise control - vehicle not running");
        }
    }
    
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Type: " + getVehicleType());
        System.out.println("Doors: " + numberOfDoors);
        System.out.println("Fuel Type: " + fuelType);
    }
}

class Motorcycle extends Vehicle {
    private boolean hasHelmet;
    private String engineType;
    
    public Motorcycle(String brand, String model, int year, String engineType) {
        super(brand, model, year);
        this.engineType = engineType;
        this.hasHelmet = false;
    }
    
    @Override
    public void accelerate() {
        if (isRunning) {
            System.out.println(brand + " " + model + " is accelerating rapidly");
        } else {
            System.out.println("Cannot accelerate - " + brand + " " + model + " is not running");
        }
    }
    
    @Override
    public void brake() {
        System.out.println(brand + " " + model + " is braking hard");
    }
    
    @Override
    public String getVehicleType() {
        return "Motorcycle";
    }
    
    @Override
    protected void onStart() {
        System.out.println("Motorcycle " + engineType + " engine roared to life");
    }
    
    // Motorcycle-specific methods
    public void putOnHelmet() {
        hasHelmet = true;
        System.out.println("Helmet put on - safe to ride");
    }
    
    public void takeOffHelmet() {
        hasHelmet = false;
        System.out.println("Helmet taken off");
    }
    
    public void doWheelie() {
        if (isRunning && hasHelmet) {
            System.out.println(brand + " " + model + " is doing a wheelie!");
        } else if (!hasHelmet) {
            System.out.println("Cannot do wheelie - put on helmet first!");
        } else {
            System.out.println("Cannot do wheelie - motorcycle not running");
        }
    }
    
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Type: " + getVehicleType());
        System.out.println("Engine Type: " + engineType);
        System.out.println("Helmet: " + (hasHelmet ? "On" : "Off"));
    }
}

// Interface examples
interface Electric {
    void charge();
    double getBatteryLevel();
    boolean isCharged();
}

interface Autonomous {
    void enableAutopilot();
    void disableAutopilot();
    boolean isAutopilotEnabled();
}

interface GPS {
    void navigateTo(String destination);
    String getCurrentLocation();
}

// Interface with default methods (Java 8+)
interface SmartVehicle {
    void connectToApp();
    void disconnectFromApp();
    
    // Default method
    default void checkSystemStatus() {
        System.out.println("Checking all vehicle systems...");
        System.out.println("Engine: OK");
        System.out.println("Brakes: OK");
        System.out.println("Electronics: OK");
        System.out.println("All systems operational");
    }
    
    // Static method
    static void displaySmartFeatures() {
        System.out.println("Smart Vehicle Features:");
        System.out.println("- App connectivity");
        System.out.println("- System diagnostics");
        System.out.println("- Remote control");
        System.out.println("- Over-the-air updates");
    }
}

// Multiple interface implementation
class ElectricCar extends Car implements Electric, Autonomous, SmartVehicle {
    private double batteryLevel;
    private boolean isCharging;
    private boolean autopilotEnabled;
    private boolean isConnectedToApp;
    
    public ElectricCar(String brand, String model, int year, int numberOfDoors) {
        super(brand, model, year, numberOfDoors, "Electric");
        this.batteryLevel = 100.0;
        this.isCharging = false;
        this.autopilotEnabled = false;
        this.isConnectedToApp = false;
    }
    
    // Electric interface implementation
    @Override
    public void charge() {
        if (!isCharging) {
            isCharging = true;
            System.out.println(brand + " " + model + " started charging");
            
            // Simulate charging
            new Thread(() -> {
                try {
                    for (int i = (int) batteryLevel; i < 100; i += 5) {
                        Thread.sleep(500);
                        batteryLevel = i;
                        System.out.println("Charging... " + batteryLevel + "%");
                    }
                    batteryLevel = 100;
                    isCharging = false;
                    System.out.println("Charging complete!");
                } catch (InterruptedException e) {
                    System.out.println("Charging interrupted");
                }
            }).start();
        } else {
            System.out.println("Already charging");
        }
    }
    
    @Override
    public double getBatteryLevel() {
        return batteryLevel;
    }
    
    @Override
    public boolean isCharged() {
        return batteryLevel >= 95.0;
    }
    
    // Autonomous interface implementation
    @Override
    public void enableAutopilot() {
        if (isRunning && !autopilotEnabled) {
            autopilotEnabled = true;
            System.out.println("Autopilot enabled - " + brand + " " + model + " is driving itself");
        } else if (!isRunning) {
            System.out.println("Cannot enable autopilot - vehicle not running");
        } else {
            System.out.println("Autopilot already enabled");
        }
    }
    
    @Override
    public void disableAutopilot() {
        if (autopilotEnabled) {
            autopilotEnabled = false;
            System.out.println("Autopilot disabled - manual control restored");
        } else {
            System.out.println("Autopilot already disabled");
        }
    }
    
    @Override
    public boolean isAutopilotEnabled() {
        return autopilotEnabled;
    }
    
    // SmartVehicle interface implementation
    @Override
    public void connectToApp() {
        isConnectedToApp = true;
        System.out.println("Connected to mobile app");
    }
    
    @Override
    public void disconnectFromApp() {
        isConnectedToApp = false;
        System.out.println("Disconnected from mobile app");
    }
    
    // Override accelerate to consume battery
    @Override
    public void accelerate() {
        if (isRunning && batteryLevel > 0) {
            super.accelerate();
            batteryLevel = Math.max(0, batteryLevel - 0.5);
            System.out.println("Battery level: " + batteryLevel + "%");
        } else if (batteryLevel <= 0) {
            System.out.println("Cannot accelerate - battery depleted");
        } else {
            System.out.println("Cannot accelerate - vehicle not running");
        }
    }
    
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Battery Level: " + batteryLevel + "%");
        System.out.println("Charging: " + (isCharging ? "Yes" : "No"));
        System.out.println("Autopilot: " + (autopilotEnabled ? "Enabled" : "Disabled"));
        System.out.println("App Connected: " + (isConnectedToApp ? "Yes" : "No"));
    }
}

// Functional interface (Java 8+)
@FunctionalInterface
interface VehicleCondition {
    boolean test(Vehicle vehicle);
    
    // Can have default methods
    default String getDescription() {
        return "Vehicle condition test";
    }
}

public class AbstractionDemo {
    
    public static void main(String[] args) {
        System.out.println("=== Abstraction Demonstration ===\n");
        
        // Abstract class demonstration
        System.out.println("--- Abstract Class Demonstration ---");
        Vehicle car = new Car("Toyota", "Camry", 2022, 4, "Gasoline");
        Vehicle motorcycle = new Motorcycle("Harley-Davidson", "Street Glide", 2021, "V-Twin");
        
        car.displayInfo();
        car.start();
        car.accelerate();
        car.brake();
        car.stop();
        
        System.out.println();
        
        motorcycle.displayInfo();
        motorcycle.start();
        motorcycle.accelerate();
        motorcycle.brake();
        motorcycle.stop();
        
        // Downcast to access specific methods
        if (car instanceof Car) {
            Car specificCar = (Car) car;
            specificCar.openTrunk();
            specificCar.activateCruiseControl();
        }
        
        if (motorcycle instanceof Motorcycle) {
            Motorcycle specificMotorcycle = (Motorcycle) motorcycle;
            specificMotorcycle.putOnHelmet();
            specificMotorcycle.doWheelie();
        }
        
        // Interface demonstration
        System.out.println("\n--- Interface Demonstration ---");
        ElectricCar tesla = new ElectricCar("Tesla", "Model S", 2023, 4);
        
        tesla.displayInfo();
        tesla.start();
        tesla.accelerate();
        
        // Electric interface methods
        System.out.println("Battery level: " + tesla.getBatteryLevel() + "%");
        System.out.println("Is charged: " + tesla.isCharged());
        
        // Autonomous interface methods
        tesla.enableAutopilot();
        tesla.disableAutopilot();
        
        // SmartVehicle interface methods
        tesla.connectToApp();
        tesla.checkSystemStatus(); // Default method
        SmartVehicle.displaySmartFeatures(); // Static method
        
        tesla.disconnectFromApp();
        
        // Polymorphism with interfaces
        System.out.println("\n--- Interface Polymorphism ---");
        Electric[] electricVehicles = {tesla};
        Autonomous[] autonomousVehicles = {tesla};
        
        System.out.println("Electric vehicles:");
        for (Electric ev : electricVehicles) {
            System.out.println("Battery level: " + ev.getBatteryLevel() + "%");
            if (!ev.isCharged()) {
                ev.charge();
            }
        }
        
        System.out.println("\nAutonomous vehicles:");
        for (Autonomous av : autonomousVehicles) {
            av.enableAutopilot();
            av.disableAutopilot();
        }
        
        // Functional interface demonstration
        System.out.println("\n--- Functional Interface Demonstration ---");
        
        // Lambda expressions for vehicle conditions
        VehicleCondition isRunning = vehicle -> vehicle.isRunning();
        VehicleCondition isTesla = vehicle -> "Tesla".equals(vehicle.getBrand());
        VehicleCondition isOldVehicle = vehicle -> vehicle.getYear() < 2020;
        
        // Test conditions
        System.out.println("Car is running: " + isRunning.test(car));
        System.out.println("Tesla is Tesla: " + isTesla.test(tesla));
        System.out.println("Harley is old: " + isOldVehicle.test(motorcycle));
        
        // Higher-order function with functional interface
        System.out.println("\n--- Vehicle Filter ---");
        Vehicle[] vehicles = {car, motorcycle, tesla};
        
        System.out.println("Running vehicles:");
        filterAndDisplay(vehicles, isRunning);
        
        System.out.println("\nTesla vehicles:");
        filterAndDisplay(vehicles, isTesla);
        
        System.out.println("\nOld vehicles (before 2020):");
        filterAndDisplay(vehicles, isOldVehicle);
        
        // Abstract method demonstration
        System.out.println("\n--- Abstract Method Demonstration ---");
        demonstrateVehicleTypes(car);
        demonstrateVehicleTypes(motorcycle);
        demonstrateVehicleTypes(tesla);
        
        // Multiple inheritance through interfaces
        System.out.println("\n--- Multiple Inheritance Through Interfaces ---");
        System.out.println("ElectricCar inherits from:");
        System.out.println("- Abstract class: Vehicle");
        System.out.println("- Interfaces: Electric, Autonomous, SmartVehicle");
        System.out.println("This demonstrates Java's approach to multiple inheritance");
    }
    
    // Method using functional interface
    public static void filterAndDisplay(Vehicle[] vehicles, VehicleCondition condition) {
        for (Vehicle vehicle : vehicles) {
            if (condition.test(vehicle)) {
                System.out.println("- " + vehicle.getBrand() + " " + vehicle.getModel() + 
                                  " (" + vehicle.getVehicleType() + ")");
            }
        }
    }
    
    // Method demonstrating abstract method usage
    public static void demonstrateVehicleTypes(Vehicle vehicle) {
        System.out.println("Vehicle Type: " + vehicle.getVehicleType());
        System.out.println("Brand: " + vehicle.getBrand());
        System.out.println("Model: " + vehicle.getModel());
        
        // Call abstract method
        vehicle.accelerate();
        vehicle.brake();
        
        System.out.println();
    }
}
