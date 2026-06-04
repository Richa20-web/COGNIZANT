import java.util.Arrays;
import java.util.List;

// Define a record named Person (available from Java 16)
// It automatically generates constructor, getters (name(), age()), equals(), hashCode(), and toString()
record Person(String name, int age) {}

public class Records {
    public static void main(String[] args) {
        System.out.println("=== Java Records (Java 16+) ===");

        // Create instances of the record
        Person p1 = new Person("Alice", 25);
        Person p2 = new Person("Bob", 17);
        Person p3 = new Person("Charlie", 32);
        Person p4 = new Person("David", 15);
        Person p5 = new Person("Emma", 20);

        // Printing record instances demonstrates the automatically generated toString()
        System.out.println("Person 1: " + p1);
        System.out.println("Person 2: " + p2);

        // Accessing fields using the record's getter methods
        System.out.println("Accessing name: " + p1.name() + ", age: " + p1.age());

        // Use records in a List
        List<Person> people = Arrays.asList(p1, p2, p3, p4, p5);

        // Filter based on age >= 18 using Streams
        System.out.println("\n--- Adults (Age >= 18) ---");
        List<Person> adults = people.stream()
                                    .filter(p -> p.age() >= 18)
                                    .toList(); // toList() is standard in Java 16+

        adults.forEach(p -> System.out.println(p.name() + " is an adult (" + p.age() + " years old)"));
    }
}
