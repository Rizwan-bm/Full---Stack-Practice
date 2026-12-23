public class CustomerBooking implements Runnable {

    private final Cab cab;
    private final String customerName;

    public CustomerBooking(Cab cab, String customerName) {
        this.cab = cab;
        this.customerName = customerName;
    }

    @Override
    public void run() {
        cab.book(customerName);
    }
}