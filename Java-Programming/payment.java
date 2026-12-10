@SuppressWarnings("unused")
class PaymentDemo {
    public static void main(String[] args) {
        PaymentInterfaceDemo.main(args);
    }
}
interface PaymentMethodDemoInterface {
    // Implicitly public static final
    double TRANSACTION_FEE_RATE = 0.05;

    // Implicitly public abstract
    void pay(double amount);

    // Concrete method with default implementation
    default void printReceipt(double amount) {
        System.out.println("Paid: " + amount + " | Fee: " + (amount * TRANSACTION_FEE_RATE));
    }

    // Utility method called on the interface itself
    static boolean isValidAmount(double amount) {
        return amount > 0;
    }
}

class CardPayment implements PaymentMethodDemoInterface {
    @Override
    public void pay(double amount) {
        System.out.println("Processing card payment of " + amount);
    }
}

class MobileWalletPayment implements PaymentMethodDemoInterface {
    @Override
    public void pay(double amount) {
        System.out.println("Processing mobile wallet payment of " + amount);
    }
}

@SuppressWarnings("unused")
class PaymentInterfaceDemo {
public static void main(String[] args) {
        double amount = 5000.0;

        if (PaymentMethodDemoInterface.isValidAmount(amount)) {
            CardPayment p1 = new CardPayment();
            p1.pay(amount);
            p1.printReceipt(amount);

            PaymentMethodDemoInterface p2 = new MobileWalletPayment();
            p2.pay(amount);
            p2.printReceipt(amount);
        }
    }
}