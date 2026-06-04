import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamAPI {
    public static void main(String[] args) {
        System.out.println("=== Stream API Demonstration ===");
        
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12);
        System.out.println("Original numbers list: " + numbers);

        // Use Stream API to filter even numbers
        List<Integer> evenNumbers = numbers.stream()
                                           .filter(n -> n % 2 == 0)
                                           .collect(Collectors.toList());

        System.out.println("Filtered even numbers: " + evenNumbers);

        // Premium additions: Map and Reduce to show pipeline capabilities
        List<Integer> squaredEvenNumbers = numbers.stream()
                                                  .filter(n -> n % 2 == 0)
                                                  .map(n -> n * n)
                                                  .collect(Collectors.toList());
        System.out.println("Squared even numbers:  " + squaredEvenNumbers);

        int sumOfEvens = numbers.stream()
                                .filter(n -> n % 2 == 0)
                                .reduce(0, Integer::sum);
        System.out.println("Sum of even numbers:    " + sumOfEvens);
    }
}
