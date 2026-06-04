import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LambdaExpressions {
    public static void main(String[] args) {
        System.out.println("=== Sorting Strings using Lambda Expressions ===");
        
        List<String> list = new ArrayList<>();
        list.add("Banana");
        list.add("Apple");
        list.add("Watermelon");
        list.add("Cherry");
        list.add("Kiwi");
        list.add("Mango");

        System.out.println("Original list: " + list);

        // Sort alphabetically using a lambda expression
        // (s1, s2) -> s1.compareToIgnoreCase(s2)
        Collections.sort(list, (s1, s2) -> s1.compareToIgnoreCase(s2));
        System.out.println("Sorted alphabetically (case-insensitive): " + list);

        // Sort by string length using a lambda expression
        // (s1, s2) -> Integer.compare(s1.length(), s2.length())
        Collections.sort(list, (s1, s2) -> Integer.compare(s1.length(), s2.length()));
        System.out.println("Sorted by length (ascending): " + list);
    }
}
