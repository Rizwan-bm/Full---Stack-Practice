public class NumberPrinter {

    private static final int MAX_NUMBER = 20;

    private static class NumberOutput {
        // Synchronized so each printed line stays atomic across threads
        public synchronized void printNumber(String label, int number) {
            System.out.printf("%-10s -> %d%n", label, number);
        }
    }

    private static boolean pauseBetweenNumbers() {
        try {
            Thread.sleep(70);
            return true;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        }
    }

    public static void main(String[] args) {
        NumberOutput output = new NumberOutput();

        Thread oddThread = new Thread(() -> {
            for (int i = 1; i <= MAX_NUMBER; i += 2) {
                output.printNumber("ODD", i);
                if (!pauseBetweenNumbers()) {
                    return;
                }
            }
        }, "Odd-Printer");

        Thread evenThread = new Thread(() -> {
            for (int i = 2; i <= MAX_NUMBER; i += 2) {
                output.printNumber("EVEN", i);
                if (!pauseBetweenNumbers()) {
                    return;
                }
            }
        }, "Even-Printer");

        oddThread.start();
        evenThread.start();

        try {
            oddThread.join();
            evenThread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Number printing interrupted.");
        }

        System.out.println("Odd and even number printing finished.");
    }
}