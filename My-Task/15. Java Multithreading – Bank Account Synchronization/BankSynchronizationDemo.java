public class BankSynchronizationDemo {

    public static void main(String[] args) {
        BankAccount account = new BankAccount("ACCT-5001", 1000.00);

        Thread depositor1 = new Thread(
            new AccountTransactionTask(account, new double[]{500.0, 250.0, 300.0}),
            "Depositor-1"
        );
        Thread depositor2 = new Thread(
            new AccountTransactionTask(account, new double[]{400.0, 150.0, 200.0}),
            "Depositor-2"
        );
        Thread withdrawer1 = new Thread(
            new AccountTransactionTask(account, new double[]{-600.0, -700.0, -500.0}),
            "Withdrawer-1"
        );
        Thread withdrawer2 = new Thread(
            new AccountTransactionTask(account, new double[]{-800.0, -400.0, -900.0}),
            "Withdrawer-2"
        );

        depositor1.start();
        depositor2.start();
        withdrawer1.start();
        withdrawer2.start();

        try {
            depositor1.join();
            depositor2.join();
            withdrawer1.join();
            withdrawer2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Transaction simulation was interrupted.");
        }

        double finalBalance = account.getBalance();
        System.out.println("\n=== Final Summary ===");
        System.out.println("Account Number : " + account.getAccountNumber());
        System.out.printf("Final Balance  : %.2f%n", finalBalance);
        System.out.println("Negative Check : " + (finalBalance >= 0 ? "PASSED (Never negative)" : "FAILED"));
    }

    static class BankAccount {
        private final String accountNumber;
        private double balance;

        BankAccount(String accountNumber, double initialBalance) {
            this.accountNumber = accountNumber;
            this.balance = initialBalance;
        }

        public synchronized void deposit(double amount) {
            balance += amount;
            System.out.printf("%-12s Deposited  %8.2f | Balance: %.2f%n",
                Thread.currentThread().getName(), amount, balance);
        }

        public synchronized boolean withdraw(double amount) {
            if (balance - amount < 0) {
                System.out.printf("%-12s Insufficient funds for %.2f | Balance: %.2f%n",
                    Thread.currentThread().getName(), amount, balance);
                return false;
            }
            balance -= amount;
            System.out.printf("%-12s Withdrew   %8.2f | Balance: %.2f%n",
                Thread.currentThread().getName(), amount, balance);
            return true;
        }

        public synchronized double getBalance() {
            return balance;
        }

        public String getAccountNumber() {
            return accountNumber;
        }
    }

    static class AccountTransactionTask implements Runnable {
        private final BankAccount account;
        private final double[] transactions;

        AccountTransactionTask(BankAccount account, double[] transactions) {
            this.account = account;
            this.transactions = transactions;
        }

        @Override
        public void run() {
            for (double amount : transactions) {
                if (amount >= 0) {
                    account.deposit(amount);
                } else {
                    account.withdraw(-amount);
                }

                try {
                    java.util.concurrent.TimeUnit.MILLISECONDS.sleep(50);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }
    }
}