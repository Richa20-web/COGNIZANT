import java.util.Scanner;

public class StringReversal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter a string to reverse: ");
        String original = scanner.nextLine();
        
        // Method 1: Using StringBuilder
        StringBuilder sb = new StringBuilder(original);
        String reversedSb = sb.reverse().toString();
        
        // Method 2: Using a manual loop
        String reversedLoop = "";
        for (int i = original.length() - 1; i >= 0; i--) {
            reversedLoop += original.charAt(i);
        }
        
        System.out.println("\n=== Results ===");
        System.out.println("Original String: \"" + original + "\"");
        System.out.println("Reversed (using StringBuilder): \"" + reversedSb + "\"");
        System.out.println("Reversed (using loop): \"" + reversedLoop + "\"");
        
        scanner.close();
    }
}
