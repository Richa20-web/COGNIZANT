import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter a number: ");
        if (scanner.hasNextDouble()) {
            double number = scanner.nextDouble();
            System.out.println("Multiplication table for " + number + ":");
            for (int i = 1; i <= 10; i++) {
                System.out.printf("%.2f x %d = %.4f\n", number, i, number * i);
            }
        } else {
            System.out.println("Invalid input. Please enter a valid number.");
        }
        
        scanner.close();
    }
}
