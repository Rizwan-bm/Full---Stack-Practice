package Com.java;

import java.util.Scanner;

class ATM {
    private double balance;

    public ATM(double initialBalance) {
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

class ATMWithdrawal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ATM account = new ATM(10000.00); // Starting balance

        System.out.println("Current Balance: " + account.getBalance());
        System.out.print("Enter amount to withdraw: ");
        double amount = scanner.nextDouble();

        account.withdraw(amount);
        scanner.close();
    }
}