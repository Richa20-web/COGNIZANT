// Base class
class Animal {
    public void makeSound() {
        System.out.println("Some generic animal sound");
    }
}

// Subclass extending Animal
class Dog extends Animal {
    // Override annotation to denote method overriding
    @Override
    public void makeSound() {
        System.out.println("Bark");
    }
}

// Main class
public class Inheritance {
    public static void main(String[] args) {
        System.out.println("=== Inheritance Demonstration ===");

        // Instantiate base class
        Animal genericAnimal = new Animal();
        System.out.print("Animal sound: ");
        genericAnimal.makeSound();

        // Instantiate subclass
        Dog myDog = new Dog();
        System.out.print("Dog sound: ");
        myDog.makeSound();

        // Polymorphism demo
        Animal polymorphicDog = new Dog();
        System.out.print("Polymorphic Dog sound: ");
        polymorphicDog.makeSound();
    }
}
