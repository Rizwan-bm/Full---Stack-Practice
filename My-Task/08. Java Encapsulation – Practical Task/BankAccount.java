public class BankAccount {
    // Keep fields private to enforce encapsulation
    private String accountNumber;
    private String accountHolderName;
    private double balance;

    // Getters and setters
    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Initial balance cannot be negative.");
        }
    }

    // Add money to the account
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Deposit amount must be greater than zero.");
        }
    }

    // Withdraw money only if enough funds are available
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be greater than zero.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance to withdraw " + amount);
        } else {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        }
    }

    // Display account summary
    public void displayAccountDetails() {
        System.out.println("\n--- Account Details ---");
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Account Holder : " + accountHolderName);
        System.out.println("Current Balance: " + balance);
        System.out.println("-----------------------");
    }

    public static void main(String[] args) {
        BankAccount account = new BankAccount();

        // Set details using setter methods
        account.setAccountNumber("ACC-2026-01");
        account.setAccountHolderName("Rizwan");
        account.setBalance(0.0);

        // Deposit 5000 and withdraw 2000
        account.deposit(5000);
        account.withdraw(2000);

        // Show updated details
        account.displayAccountDetails();
    }
}