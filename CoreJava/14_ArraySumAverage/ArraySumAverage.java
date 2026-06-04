import java.util.Scanner;

public class ArraySumAverage {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter the number of elements: ");
        if (scanner.hasNextInt()) {
            int count = scanner.nextInt();
            
            if (count <= 0) {
                System.out.println("Error: Number of elements must be greater than 0.");
            } else {
                double[] numbers = new double[count];
                double sum = 0;
                
                System.out.println("Enter " + count + " numbers:");
                for (int i = 0; i < count; i++) {
                    System.out.print("Element " + (i + 1) + ": ");
                    if (scanner.hasNextDouble()) {
                        numbers[i] = scanner.nextDouble();
                        sum += numbers[i];
                    } else {
                        System.out.println("Invalid input. Setting element to 0.0");
                        numbers[i] = 0.0;
                        scanner.next(); // Consume invalid token
                    }
                }
                
                double average = sum / count;
                
                System.out.println("\n=== Results ===");
                System.out.println("Sum of elements: " + sum);
                System.out.printf("Average of elements: %.4f\n", average);
            }
        } else {
            System.out.println("Invalid input. Please enter an integer.");
        }
        
        scanner.close();
    }
}
