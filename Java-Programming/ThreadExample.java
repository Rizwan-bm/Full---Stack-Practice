import java.util.concurrent.TimeUnit;

public class ThreadExample {
    public static void main(String[] args) throws InterruptedException {
        Runnable task = () -> {
            String name = Thread.currentThread().getName();
            for (int i = 1; i <= 3; i++) {
                System.out.println(name + " - count " + i);
                try {
                    TimeUnit.MILLISECONDS.sleep(200);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        };

        Thread t1 = new Thread(task, "Worker-1");
        Thread t2 = new Thread(task, "Worker-2");

        t1.start(); // Starts a new OS thread
        t2.start();

        t1.join();  // Wait for Worker-1 to finish
        t2.join();  // Wait for Worker-2 to finish

        System.out.println("Both threads finished.");
    }
}