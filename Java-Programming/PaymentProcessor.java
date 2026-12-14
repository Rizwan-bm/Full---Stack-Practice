class PaymentProcessor {
    public final void logTransaction(double amount) {
        System.out.println("Audit log: Processed $" + amount);
    }

    public void pay(double amount) {
        logTransaction(amount);
        System.out.println("Paid $" + amount);
    }

    public static void main(String[] args) {
        PaymentProcessor processor = new PaymentProcessor();
        processor.pay(100.0);
    }
}