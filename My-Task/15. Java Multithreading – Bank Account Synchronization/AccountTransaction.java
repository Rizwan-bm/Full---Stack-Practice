public class AccountTransaction implements Runnable {

    private final Object account;
    private final double[] operations; // Positive = deposit, negative = withdraw

    public AccountTransaction(Object account, double[] operations) {
        this.account = account;
        this.operations = operations;
    }

    @Override
    public void run() {
        String threadName = Thread.currentThread().getName();
        for (double operation : operations) {
            try {
                if (operation >= 0) {
                    account.getClass().getMethod("deposit", double.class, String.class)
                            .invoke(account, operation, threadName);
                } else {
                    account.getClass().getMethod("withdraw", double.class, String.class)
                            .invoke(account, Math.abs(operation), threadName);
                }
            } catch (ReflectiveOperationException exception) {
                throw new IllegalStateException("Account does not support transaction operations", exception);
            }
        }
    }
}