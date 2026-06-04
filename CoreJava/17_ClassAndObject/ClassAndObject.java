// Package-private class Car
class Car {
    // Attributes
    private String make;
    private String model;
    private int year;

    // Constructor
    public Car(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
    }

    // Method to display details
    public void displayDetails() {
        System.out.println("Make: " + make + " | Model: " + model + " | Year: " + year);
    }
}

// Main public class
public class ClassAndObject {
    public static void main(String[] args) {
        System.out.println("=== Class and Object Demonstration ===");

        // Create objects of the Car class
        Car car1 = new Car("Toyota", "Camry", 2022);
        Car car2 = new Car("Tesla", "Model 3", 2023);
        Car car3 = new Car("Ford", "Mustang", 1969);

        // Call the method to display details
        System.out.print("Car 1 -> ");
        car1.displayDetails();
        
        System.out.print("Car 2 -> ");
        car2.displayDetails();
        
        System.out.print("Car 3 -> ");
        car3.displayDetails();
    }
}
