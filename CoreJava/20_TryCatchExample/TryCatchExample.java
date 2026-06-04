import java.util.InputMismatchException;
import java.util.Scanner;

public class TryCatchExample {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== Division with Exception Handling ===");
        try {
            System.out.print("Enter first integer: ");
            int numerator = scanner.nextInt();
            
            System.out.print("Enter second integer: ");
            int denominator = scanner.nextInt();
            
            int result = numerator / denominator;
            System.out.println("Result: " + numerator + " / " + denominator + " = " + result);
            
        } catch (ArithmeticException e) {
            System.out.println("Error: Division by zero is mathematically undefined. details: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter valid integers only.");
        } finally {
            System.out.println("Execution of division attempt finished.");
            scanner.close();
        }
    }
}
