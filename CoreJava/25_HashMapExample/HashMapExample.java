import java.util.HashMap;
import java.util.Scanner;

public class HashMapExample {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HashMap<Integer, String> studentMap = new HashMap<>();
        
        // Add some initial entries for convenience
        studentMap.put(101, "Alice");
        studentMap.put(102, "Bob");
        studentMap.put(103, "Charlie");
        
        System.out.println("=== Student ID to Name Mapper (HashMap) ===");
        System.out.println("Initial entries loaded (IDs: 101, 102, 103).");
        
        boolean exit = false;
        while (!exit) {
            System.out.println("\nOptions:");
            System.out.println("1. Add a student mapping (ID -> Name)");
            System.out.println("2. Retrieve student name by ID");
            System.out.println("3. Display all student mappings");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            
            if (scanner.hasNextInt()) {
                int option = scanner.nextInt();
                scanner.nextLine(); // Clear the newline character
                
                switch (option) {
                    case 1:
                        System.out.print("Enter Student ID (Integer): ");
                        if (scanner.hasNextInt()) {
                            int id = scanner.nextInt();
                            scanner.nextLine(); // Clear buffer
                            System.out.print("Enter Student Name: ");
                            String name = scanner.nextLine().trim();
                            if (!name.isEmpty()) {
                                studentMap.put(id, name);
                                System.out.println("Mapping added: ID " + id + " -> " + name);
                            } else {
                                System.out.println("Name cannot be empty.");
                            }
                        } else {
                            System.out.println("Invalid ID. Must be an integer.");
                            scanner.nextLine(); // Clear buffer
                        }
                        break;
                    case 2:
                        System.out.print("Enter Student ID to lookup: ");
                        if (scanner.hasNextInt()) {
                            int lookupId = scanner.nextInt();
                            scanner.nextLine(); // Clear buffer
                            if (studentMap.containsKey(lookupId)) {
                                System.out.println("Student found: " + studentMap.get(lookupId));
                            } else {
                                System.out.println("Error: Student ID " + lookupId + " not found.");
                            }
                        } else {
                            System.out.println("Invalid ID format.");
                            scanner.nextLine(); // Clear buffer
                        }
                        break;
                    case 3:
                        System.out.println("\n--- Current Mappings ---");
                        if (studentMap.isEmpty()) {
                            System.out.println("No mappings exist.");
                        } else {
                            studentMap.forEach((id, name) -> System.out.println("ID: " + id + " | Name: " + name));
                        }
                        break;
                    case 4:
                        exit = true;
                        System.out.println("Exiting HashMap demonstration.");
                        break;
                    default:
                        System.out.println("Invalid option. Please choose between 1 and 4.");
                }
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine(); // Clear buffer
            }
        }
        
        scanner.close();
    }
}
