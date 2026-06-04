import java.util.Scanner;

public class RecursiveFibonacci {
    
    // Recursive method to calculate the nth Fibonacci number
    // Base cases: fibonacci(1) = 1, fibonacci(2) = 1
    // or generally: fibonacci(0) = 0, fibonacci(1) = 1
    public static int fibonacci(int n) {
        if (n <= 0) {
            return 0;
        }
        if (n == 1 || n == 2) {
            return 1;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter a positive integer (n) to find the nth Fibonacci number: ");
        if (scanner.hasNextInt()) {
            int n = scanner.nextInt();
            
            if (n <= 0) {
                System.out.println("Error: Please enter a positive integer greater than 0.");
            } else {
                System.out.println("Calculating...");
                // Note: Recursive fibonacci has O(2^n) time complexity, so limit it to a reasonable number to prevent freezing
                if (n > 40) {
                    System.out.println("Warning: Values of n > 40 can take substantial time to compute recursively.");
                }
                int result = fibonacci(n);
                System.out.println("The " + n + "th Fibonacci number is: " + result);
            }
        } else {
            System.out.println("Invalid input. Please enter a valid integer.");
        }
        
        scanner.close();
    }
}
