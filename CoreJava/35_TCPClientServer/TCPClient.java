import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class TCPClient {
    private static final String SERVER_HOST = "localhost";
    private static final int SERVER_PORT = 6666;

    public static void main(String[] args) {
        System.out.println("=== TCP Chat Client ===");
        System.out.println("Connecting to server at " + SERVER_HOST + ":" + SERVER_PORT + "...");
        
        try (Socket socket = new Socket(SERVER_HOST, SERVER_PORT);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             Scanner console = new Scanner(System.in)) {
            
            System.out.println("Connected successfully!");
            
            // Read welcome message from server
            String welcome = in.readLine();
            System.out.println("[Server]: " + welcome);
            
            String userMessage;
            while (true) {
                System.out.print("You: ");
                userMessage = console.nextLine();
                
                // Send message to server
                out.println(userMessage);
                
                // Read response
                String serverResponse = in.readLine();
                System.out.println("[Server]: " + serverResponse);
                
                if (userMessage.equalsIgnoreCase("bye")) {
                    System.out.println("Disconnecting from server.");
                    break;
                }
            }
            
        } catch (IOException e) {
            System.out.println("Client Error: " + e.getMessage());
        }
    }
}
