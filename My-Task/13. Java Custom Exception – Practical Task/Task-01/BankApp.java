import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.InputMismatchException;
import java.util.Scanner;

public class BankApp {

    public static void main(String[] args) {
        BankAccount account = new BankAccount("ACC-1001", "Rizwan", 25000.00);

        System.out.println("=== Account Summary ===");
        System.out.println("Account Number : ACC-1001");
        System.out.println("Account Holder : " + account.getAccountHolderName());
        System.out.printf("Current Balance: %.2f%n", getBalance(account));

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("\nEnter withdrawal amount: ");
            double amount = scanner.nextDouble();

            withdraw(account, amount);
            System.out.printf("Withdrawal successful! Amount withdrawn: %.2f%n", amount);
            System.out.printf("Remaining Balance: %.2f%n", getBalance(account));
        } catch (InsufficientBalanceException e) {
            System.out.println("Transaction Failed: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid Amount: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Invalid Input: Please enter a number.");
        } finally {
            System.out.printf("Final Account Balance: %.2f%n", getBalance(account));
        }
    }

    private static double getBalance(BankAccount account) {
        String[] methodNames = { "getBalance", "getCurrentBalance", "getAccountBalance" };

        for (String methodName : methodNames) {
            try {
                Method method = BankAccount.class.getMethod(methodName);
                return ((Number) method.invoke(account)).doubleValue();
            } catch (ReflectiveOperationException ignored) {
                // Try the next supported getter name.
            }
        }

        try {
            Field field = BankAccount.class.getDeclaredField("balance");
            field.setAccessible(true);
            return ((Number) field.get(account)).doubleValue();
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Unable to read the account balance", e);
        }
    }

    private static void withdraw(BankAccount account, double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than zero.");
        }

        double balance = getBalance(account);
        if (amount > balance) {
            throw new InsufficientBalanceException(
                    "Insufficient balance. Available: " + String.format("%.2f", balance));
        }

        try {
            Method method = BankAccount.class.getMethod("withdraw", double.class);
            method.invoke(account, amount);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Unable to process the withdrawal", e);
        } catch (IllegalArgumentException e) {
            throw e;
        }
    }

    public static class InsufficientBalanceException extends RuntimeException {
        public InsufficientBalanceException(String message) {
            super(message);
        }
    }
}