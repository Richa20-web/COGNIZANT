// Method 1: Extending the Thread class
class MyThread extends Thread {
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("[Thread Class] Message #" + i + " from " + getName());
            try {
                // Sleep to allow interleaving of threads
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println(getName() + " was interrupted.");
            }
        }
    }
}

// Method 2: Implementing the Runnable interface
class MyRunnable implements Runnable {
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("[Runnable] Message #" + i + " from " + Thread.currentThread().getName());
            try {
                // Sleep to allow interleaving of threads
                Thread.sleep(120);
            } catch (InterruptedException e) {
                System.out.println(Thread.currentThread().getName() + " was interrupted.");
            }
        }
    }
}

public class ThreadCreation {
    public static void main(String[] args) {
        System.out.println("=== Multithreading Demonstration ===");

        // Create thread using Thread subclass
        MyThread thread1 = new MyThread();
        thread1.setName("Subclass-Thread");

        // Create thread using Runnable implementation
        Thread thread2 = new Thread(new MyRunnable());
        thread2.setName("Runnable-Thread");

        // Start both threads
        System.out.println("Starting threads now...");
        thread1.start();
        thread2.start();

        // Wait for both threads to finish
        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread was interrupted.");
        }

        System.out.println("Both threads have finished execution. Main program exits.");
    }
}
