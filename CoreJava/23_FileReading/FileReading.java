import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileReading {
    public static void main(String[] args) {
        System.out.println("=== File Reading Demonstration ===");
        
        // Search for output.txt in multiple logical locations
        File file = new File("output.txt");
        File fileInWritingFolder = new File("../22_FileWriting/output.txt");
        
        if (!file.exists() && fileInWritingFolder.exists()) {
            file = fileInWritingFolder;
        }
        
        // If file doesn't exist anywhere, create a temporary default file to read
        if (!file.exists()) {
            System.out.println("No existing 'output.txt' found. Creating a sample 'output.txt' for demonstration...");
            try (FileWriter writer = new FileWriter(file)) {
                writer.write("Hello from Antigravity!\nThis is a default file generated because no output.txt was found.");
            } catch (IOException e) {
                System.out.println("Could not create sample file: " + e.getMessage());
            }
        }
        
        System.out.println("Reading file from: " + file.getAbsolutePath());
        System.out.println("--- File Contents ---");
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            int lineNumber = 1;
            while ((line = reader.readLine()) != null) {
                System.out.println(lineNumber++ + ": " + line);
            }
        } catch (IOException e) {
            System.out.println("An error occurred while reading the file: " + e.getMessage());
        }
        System.out.println("---------------------");
    }
}
