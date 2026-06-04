import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListExample {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> studentNames = new ArrayList<>();
        
        System.out.println("=== Student List Management (ArrayList) ===");
        System.out.println("Enter student names (type 'done' or 'exit' to finish):");
        
        while (true) {
            System.out.print("Enter name: ");
            String input = scanner.nextLine().trim();
            
            if (input.equalsIgnoreCase("done") || input.equalsIgnoreCase("exit")) {
                break;
            }
            
            if (!input.isEmpty()) {
                studentNames.add(input);
                System.out.println("Added: " + input);
            } else {
                System.out.println("Name cannot be empty. Please enter a valid name.");
            }
        }
        
        System.out.println("\n=== All Entered Student Names ===");
        if (studentNames.isEmpty()) {
            System.out.println("No names were added to the list.");
        } else {
            for (int i = 0; i < studentNames.size(); i++) {
                System.out.println((i + 1) + ". " + studentNames.get(i));
            }
        }
        
        scanner.close();
    }
}
