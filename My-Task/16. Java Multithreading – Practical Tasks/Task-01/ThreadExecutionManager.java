import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

public class ThreadExecutionManager {

    private static final Object PRINT_LOCK = new Object();

    // Synchronized helper ensures thread details do not interleave mid-line
    private static synchronized void printThreadDetails(String stage, Thread thread) {
        System.out.printf(
            "[%s] Name: %-12s | ID: %-3d | State: %-13s | Alive: %s%n",
            stage,
            thread.getName(),
            thread.threadId(),
            thread.getState(),
            thread.isAlive()
        );
    }

    public static void main(String[] args) {
        Runnable workerTask = () -> {
            Thread current = Thread.currentThread();
            for (int step = 1; step <= 2; step++) {
                synchronized (PRINT_LOCK) {
                    printThreadDetails("RUNNING-" + step, current);
                }
                LockSupport.parkNanos(TimeUnit.MILLISECONDS.toNanos(60));
            }
        };

        Thread thread1 = new Thread(workerTask, "Worker-1");
        Thread thread2 = new Thread(workerTask, "Worker-2");
        Thread thread3 = new Thread(workerTask, "Worker-3");

        Thread[] threads = {thread1, thread2, thread3};

        for (Thread t : threads) {
            printThreadDetails("BEFORE-START", t);
            t.start();
        }

        // Poll while any thread is still alive
        boolean anyAlive;
        do {
            anyAlive = false;
            for (Thread t : threads) {
                if (t.isAlive()) {
                    anyAlive = true;
                    printThreadDetails("MONITOR", t);
                }
            }
            LockSupport.parkNanos(TimeUnit.MILLISECONDS.toNanos(30));
        } while (anyAlive);

        for (Thread t : threads) {
            try {
                t.join();
                printThreadDetails("AFTER-JOIN", t);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Main thread interrupted while joining " + t.getName());
            }
        }

        System.out.println("All 3 threads completed execution.");
    }
}