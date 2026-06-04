import java.util.Scanner;

// Custom Checked Exception
class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

public class CustomException {
    
    // Method that validates age and throws custom exception
    public static void checkAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Access denied: You must be at least 18 years old. Current age: " + age);
        } else {
            System.out.println("Access granted: You are of legal age.");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter your age: ");
        if (scanner.hasNextInt()) {
            int age = scanner.nextInt();
            
            try {
                checkAge(age);
            } catch (InvalidAgeException e) {
                System.out.println("Caught Custom Exception: " + e.getMessage());
            }
        } else {
            System.out.println("Invalid input. Age must be a valid integer.");
        }
        
        scanner.close();
    }
}
