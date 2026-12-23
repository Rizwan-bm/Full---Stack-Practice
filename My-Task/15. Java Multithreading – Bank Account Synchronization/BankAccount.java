public class BankAccount {

    private final String accountNumber;
    private double balance;

    public BankAccount(String accountNumber, double initialBalance) {
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public synchronized double getBalance() {
        return balance;
    }

    /**
     * Synchronized deposit prevents lost updates when multiple threads credit the account.
     */
    public synchronized void deposit(double amount, String threadName) {
        if (amount <= 0) {
            System.out.println(threadName + ": Invalid deposit amount (" + amount + ").");
            return;
        }

        double previousBalance = balance;
        // Brief pause inside the lock makes race conditions obvious if synchronization is removed
        pauseBriefly();
        balance = previousBalance + amount;

        System.out.printf(
            "%s deposited %.2f | Balance: %.2f -> %.2f%n",
            threadName, amount, previousBalance, balance
        );
    }

    /**
     * Synchronized check-and-debit ensures balance never becomes negative under concurrency.
     */
    public synchronized boolean withdraw(double amount, String threadName) {
        if (amount <= 0) {
            System.out.println(threadName + ": Invalid withdrawal amount (" + amount + ").");
            return false;
        }

        if (amount > balance) {
            System.out.printf(
                "%s failed to withdraw %.2f (Insufficient funds). Balance: %.2f%n",
                threadName, amount, balance
            );
            return false;
        }

        double previousBalance = balance;
        pauseBriefly();
        balance = previousBalance - amount;

        System.out.printf(
            "%s withdrew %.2f | Balance: %.2f -> %.2f%n",
            threadName, amount, previousBalance, balance
        );
        return true;
    }

    private void pauseBriefly() {
        try {
            Thread.sleep(20);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}