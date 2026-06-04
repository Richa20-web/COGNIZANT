import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class TCPServer {
    private static final int PORT = 6666;

    public static void main(String[] args) {
        System.out.println("=== TCP Chat Server ===");
        System.out.println("Starting server on port " + PORT + "...");
        
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Server is listening. Waiting for a client to connect...");
            
            try (Socket clientSocket = serverSocket.accept()) {
                System.out.println("Client connected from: " + clientSocket.getRemoteSocketAddress());
                
                BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);
                
                // Welcome message
                out.println("Hello Client! Type 'bye' to exit the chat.");
                
                String clientMessage;
                while ((clientMessage = in.readLine()) != null) {
                    System.out.println("[Client]: " + clientMessage);
                    
                    if (clientMessage.equalsIgnoreCase("bye")) {
                        out.println("Goodbye client!");
                        System.out.println("Client initiated disconnect.");
                        break;
                    }
                    
                    // Respond to client
                    String response = "Server Echo: " + clientMessage.toUpperCase();
                    out.println(response);
                }
            }
            System.out.println("Client session closed. Server stopping.");
            
        } catch (IOException e) {
            System.out.println("Server error: " + e.getMessage());
        }
    }
}
