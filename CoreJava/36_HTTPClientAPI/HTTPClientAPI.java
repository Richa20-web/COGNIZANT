import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class HTTPClientAPI {
    public static void main(String[] args) {
        System.out.println("=== HTTP Client API (Java 11+) ===");

        // Create HttpClient
        HttpClient client = HttpClient.newHttpClient();

        // Create HttpRequest (GitHub API requires User-Agent header to avoid 403 Forbidden)
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://api.github.com/users/octocat"))
                .header("User-Agent", "Java11HttpClientDemo")
                .header("Accept", "application/json")
                .GET()
                .build();

        System.out.println("Sending GET request to GitHub API...");

        // Send request asynchronously or synchronously
        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            System.out.println("\n=== Response ===");
            System.out.println("Status Code: " + response.statusCode());
            System.out.println("Headers: " + response.headers().map());
            System.out.println("\nBody (Formatted JSON Preview):");
            
            // Format output slightly for readability (print first 15 lines of raw JSON)
            String body = response.body();
            String[] lines = body.split("\n");
            for (int i = 0; i < Math.min(lines.length, 25); i++) {
                System.out.println(lines[i]);
            }
            if (lines.length > 25) {
                System.out.println("... [truncated]");
            }

        } catch (IOException e) {
            System.out.println("Network request error: " + e.getMessage());
        } catch (InterruptedException e) {
            System.out.println("Request interrupted: " + e.getMessage());
            Thread.currentThread().interrupt();
        }
    }
}
