public class Cab {

    private final String cabId;
    private boolean available;

    public Cab(String cabId) {
        this.cabId = cabId;
        this.available = true;
    }

    public String getCabId() {
        return cabId;
    }

    public synchronized boolean isAvailable() {
        return available;
    }

    /**
     * Synchronized booking method prevents race conditions:
     * reading availability and updating it to booked happens atomically.
     */
    public boolean book(String customerName) {
        // Pause before taking the lock so threads contend outside the synchronized section
        try {
            Thread.sleep(50);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        synchronized (this) {
            if (available) {
                available = false;
                System.out.println(customerName + " successfully booked the cab (" + cabId + ").");
                return true;
            } else {
                System.out.println(customerName + " failed to book the cab. Cab is already booked.");
                return false;
            }
        }
    }
}