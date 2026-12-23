public class CabBookingSystem {

    public static class Cab {
        private final String cabId;
        private boolean available = true;

        public Cab(String cabId) {
            this.cabId = cabId;
        }

        public String getCabId() {
            return cabId;
        }

        public synchronized boolean isAvailable() {
            return available;
        }

        public synchronized boolean book(String customerName) {
            if (!available) {
                System.out.println(customerName + " failed to book " + cabId + ": cab is already booked.");
                return false;
            }

            available = false;
            System.out.println(customerName + " successfully booked " + cabId + ".");
            return true;
        }
    }

    public static class CustomerBookingTask implements Runnable {
        private final Cab cab;
        private final String customerName;

        public CustomerBookingTask(Cab cab, String customerName) {
            this.cab = cab;
            this.customerName = customerName;
        }

        @Override
        public void run() {
            cab.book(customerName);
        }
    }

    public static void main(String[] args) {
        Cab cab = new Cab("CAB-101");

        Thread customer1 = new Thread(new CustomerBookingTask(cab, "Customer 1"), "Thread-C1");
        Thread customer2 = new Thread(new CustomerBookingTask(cab, "Customer 2"), "Thread-C2");
        Thread customer3 = new Thread(new CustomerBookingTask(cab, "Customer 3"), "Thread-C3");
        Thread customer4 = new Thread(new CustomerBookingTask(cab, "Customer 4"), "Thread-C4");

        // Start all threads concurrently to simulate simultaneous booking attempts
        customer1.start();
        customer2.start();
        customer3.start();
        customer4.start();

        try {
            customer1.join();
            customer2.join();
            customer3.join();
            customer4.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Booking simulation was interrupted.");
        }

        System.out.println("\n=== Final Verification ===");
        System.out.println("Cab ID: " + cab.getCabId());
        System.out.println("Final Status: " + (cab.isAvailable() ? "AVAILABLE" : "BOOKED"));
    }
}