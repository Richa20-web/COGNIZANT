import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

// A task that implements Callable to calculate sum and return a result
class SumTask implements Callable<Long> {
    private final int taskId;
    private final int limit;

    public SumTask(int taskId, int limit) {
        this.taskId = taskId;
        this.limit = limit;
    }

    @Override
    public Long call() throws Exception {
        System.out.println(Thread.currentThread().getName() + " starting Task #" + taskId + " (Sum 1 to " + limit + ")...");
        long sum = 0;
        for (int i = 1; i <= limit; i++) {
            sum += i;
        }
        // Simulate minor background latency
        Thread.sleep(100);
        System.out.println(Thread.currentThread().getName() + " finished Task #" + taskId);
        return sum;
    }
}

public class ExecutorServiceCallable {
    public static void main(String[] args) {
        System.out.println("=== Concurrency: ExecutorService & Callable ===");

        // Create a fixed thread pool of size 3
        ExecutorService executor = Executors.newFixedThreadPool(3);
        
        // Prepare list of Callable tasks
        List<Callable<Long>> taskList = new ArrayList<>();
        taskList.add(new SumTask(1, 100));
        taskList.add(new SumTask(2, 1000));
        taskList.add(new SumTask(3, 10000));
        taskList.add(new SumTask(4, 500));
        taskList.add(new SumTask(5, 50));

        // Submit tasks and collect Future objects
        List<Future<Long>> futureList = new ArrayList<>();
        for (Callable<Long> task : taskList) {
            futureList.add(executor.submit(task));
        }

        System.out.println("\nAll tasks submitted to ExecutorService. Fetching results...\n");

        // Retrieve and print results using Future.get() (which is blocking)
        long totalSum = 0;
        for (int i = 0; i < futureList.size(); i++) {
            try {
                Future<Long> future = futureList.get(i);
                // future.get() blocks until the specific thread completes and returns the result
                Long result = future.get();
                System.out.println("Task #" + (i + 1) + " result: " + result);
                totalSum += result;
            } catch (InterruptedException e) {
                System.out.println("Task execution was interrupted.");
                Thread.currentThread().interrupt();
            } catch (ExecutionException e) {
                System.out.println("Exception occurred during task execution: " + e.getCause());
            }
        }

        System.out.println("\nTotal combined sum: " + totalSum);

        // Shut down the executor service
        System.out.println("Shutting down ExecutorService...");
        executor.shutdown();
    }
}
