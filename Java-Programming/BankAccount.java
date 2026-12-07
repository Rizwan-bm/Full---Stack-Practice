
public class BankAccount {
    // 1. Private fields - hidden from outside classes
    private final String accountNumber;
    private double balance;

    // Constructor to initialize the account
    public BankAccount(String accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        if (initialBalance > 0) {
            this.balance = initialBalance;
        }
    }

    // 2. Public Getter for account number (Read-only)
    public String getAccountNumber() {
        return accountNumber;
    }

    // 3. Public Getter for balance (Read-only)
    public double getBalance() {
        return balance;
    }

    // 4. Public Setter/Method to deposit money with validation (Controlled write)
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Successfully deposited: $" + amount);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }
    public static void main(String[] args) {
        BankAccount myAccount = new BankAccount("ACC-98765", 1000.0);

        // ❌ Direct access is restricted and will cause a compilation error:
        // myAccount.balance = 50000.0; // Error: balance has private access!

        // ✅ Controlled interaction using methods:
        myAccount.deposit(250.0);

        // Reading data using getters
        System.out.println("Account Number: " + myAccount.getAccountNumber());
        System.out.println("Updated Balance: $" + myAccount.getBalance());
    }
}