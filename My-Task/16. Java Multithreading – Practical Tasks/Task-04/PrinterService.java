public class PrinterService {

    private static class SharedPrinter {
        // Synchronized so only one employee's document prints at a time
        public synchronized void printDocument(String employeeName, int priority, String documentName) {
            System.out.printf(
                "[START] %s (priority %d) printing '%s'%n",
                employeeName, priority, documentName
            );
            try {
                java.util.concurrent.TimeUnit.MILLISECONDS.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            System.out.printf("[DONE ] %s finished '%s'%n", employeeName, documentName);
        }
    }

    public static void main(String[] args) {
        SharedPrinter printer = new SharedPrinter();

        Thread emp1 = new Thread(
            () -> printer.printDocument("Employee-1", Thread.currentThread().getPriority(), "Q4_Ledger.pdf"),
            "Emp-1"
        );
        Thread emp2 = new Thread(
            () -> printer.printDocument("Employee-2", Thread.currentThread().getPriority(), "Urgent_Audit.pdf"),
            "Emp-2"
        );
        Thread emp3 = new Thread(
            () -> printer.printDocument("Employee-3", Thread.currentThread().getPriority(), "Onboarding_Guide.docx"),
            "Emp-3"
        );

        // Set higher priority as a hint to the OS scheduler (ordering is still not guaranteed)
        emp1.setPriority(Thread.NORM_PRIORITY);
        emp2.setPriority(Thread.MAX_PRIORITY);
        emp3.setPriority(Thread.MIN_PRIORITY);

        emp1.start();
        emp2.start();
        emp3.start();

        try {
            emp1.join();
            emp2.join();
            emp3.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Print queue wait was interrupted.");
        }

        System.out.println("All print jobs completed.");
    }
}