import java.util.Scanner;

public class ATM {
    public static void main(String[] args) {
        ATMApplication.main(args);
    }
}

class ATMAccount {
    private double balance;

    public ATMAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    public double getBalance() {
        return balance;
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount. Enter a value greater than 0.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance! Current balance: " + balance);
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful: " + amount);
            System.out.println("Remaining balance: " + balance);
        }
    }
}

@SuppressWarnings("unused")
class ATMApplication {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            ATMAccount account = new ATMAccount(10000.00); // Starting balance
            
            System.out.println("Current Balance: " + account.getBalance());
            System.out.print("Enter amount to withdraw: ");
            double amount = scanner.nextDouble();
            
            account.withdraw(amount);
        } // Starting balance
    }
}