import java.lang.reflect.Method;
import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class VirtualThreads {

    public static void main(String[] args) {
        System.out.println("=== Virtual Threads Demonstration (Java 21) ===");
        System.out.println("Current Java Version: " + System.getProperty("java.version"));
        
        boolean hasVirtualThreads = false;
        try {
            // Attempt to check if virtual threads exist via reflection (available in Java 19+ preview, Java 21 final)
            Class.forName("java.lang.Thread$Builder");
            hasVirtualThreads = true;
            System.out.println("Virtual Threads are SUPPORTED on this JVM.");
        } catch (ClassNotFoundException e) {
            System.out.println("Virtual Threads are NOT supported on this JVM (JDK < 19).");
            System.out.println("We will simulate the concept and fallback to standard Platform Threads.");
        }

        int taskCount = 100000;
        
        if (hasVirtualThreads) {
            runVirtualThreadsDemo(taskCount);
        } else {
            runPlatformThreadsFallback(taskCount);
        }
    }

    private static void runVirtualThreadsDemo(int taskCount) {
        System.out.println("\n--- Starting " + taskCount + " Virtual Threads ---");
        AtomicInteger counter = new AtomicInteger();
        Instant start = Instant.now();

        try {
            // Equivalent to: ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor();
            Method newVirtualThreadPerTaskExecutor = Executors.class.getMethod("newVirtualThreadPerTaskExecutor");
            try (ExecutorService executor = (ExecutorService) newVirtualThreadPerTaskExecutor.invoke(null)) {
                for (int i = 0; i < taskCount; i++) {
                    executor.submit(() -> {
                        // Simulate minor work
                        counter.incrementAndGet();
                        try {
                            Thread.sleep(10);
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                        }
                    });
                }
            } // auto-closes executor, waiting for all tasks to complete in Java 21+
            
            Instant end = Instant.now();
            System.out.println("Successfully executed " + counter.get() + " tasks using Virtual Threads.");
            System.out.println("Time taken: " + Duration.between(start, end).toMillis() + " ms");

        } catch (Exception e) {
            System.out.println("Failed to run virtual threads: " + e.getMessage());
        }
    }

    private static void runPlatformThreadsFallback(int taskCount) {
        System.out.println("\n--- Platform Threads Run (Warning: Launching 100k native threads would crash the OS) ---");
        System.out.println("Instead of starting 100,000 physical threads directly, we will compare:");
        System.out.println("1. Starting a safe number of native threads (e.g., 2,000) sequentially vs in a thread pool.");
        System.out.println("2. Display the standard Java 21 code syntax for Virtual Threads.");

        // Safe Native Thread Pool run
        int safeCount = 2000;
        System.out.println("\nExecuting " + safeCount + " tasks in a Fixed Platform Thread Pool (size = 100)...");
        AtomicInteger counter = new AtomicInteger();
        Instant start = Instant.now();

        ExecutorService executor = Executors.newFixedThreadPool(100);
        for (int i = 0; i < safeCount; i++) {
            executor.submit(() -> {
                counter.incrementAndGet();
                try {
                    Thread.sleep(10);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }
        
        executor.shutdown();
        try {
            executor.awaitTermination(1, TimeUnit.MINUTES);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        Instant end = Instant.now();
        System.out.println("Executed " + counter.get() + " tasks using platform thread pool.");
        System.out.println("Time taken: " + Duration.between(start, end).toMillis() + " ms");
        
        System.out.println("\n--- Standard Java 21 Syntax Reference ---");
        System.out.println("To execute this directly on Java 21, you would write:");
        System.out.println("```java");
        System.out.println("try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {");
        System.out.println("    for (int i = 0; i < 100_000; i++) {");
        System.out.println("        executor.submit(() -> {");
        System.out.println("            System.out.println(\"Hello from virtual thread\");");
        System.out.println("        });");
        System.out.println("    }");
        System.out.println("}");
        System.out.println("```");
    }
}
