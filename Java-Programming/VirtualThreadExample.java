import java.util.concurrent.Executors;

public class VirtualThreadExample {
    public static void main(String[] args) {
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 1; i <= 5; i++) {
                int taskId = i;
                executor.submit(() ->
                    System.out.println("Task " + taskId + " on " + Thread.currentThread())
                );
            }
        } // Auto-closes and waits for submitted tasks to finish
    }
}