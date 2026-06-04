import java.math.BigInteger;
import java.util.Scanner;

public class FactorialCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter a non-negative integer: ");
        if (scanner.hasNextInt()) {
            int num = scanner.nextInt();
            
            if (num < 0) {
                System.out.println("Error: Factorial is not defined for negative numbers.");
            } else {
                BigInteger factorial = BigInteger.ONE;
                for (int i = 1; i <= num; i++) {
                    factorial = factorial.multiply(BigInteger.valueOf(i));
                }
                System.out.println(num + "! = " + factorial);
            }
        } else {
            System.out.println("Invalid input. Please enter a valid non-negative integer.");
        }
        
        scanner.close();
    }
}
