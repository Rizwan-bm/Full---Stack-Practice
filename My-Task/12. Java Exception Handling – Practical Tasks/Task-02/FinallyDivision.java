import java.util.InputMismatchException;
import java.util.Scanner;

public class FinallyDivision {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            try {
                System.out.print("Enter first number: ");
                int dividend = scanner.nextInt();

                System.out.print("Enter second number: ");
                int divisor = scanner.nextInt();

                int quotient = dividend / divisor;
                System.out.println("Quotient: " + quotient);
            } catch (ArithmeticException e) {
                System.out.println("Error: Division by zero is not allowed.");
            } catch (InputMismatchException e) {
                System.out.println("Error: Invalid numeric input.");
            } finally {
                // Always executes regardless of whether an exception was thrown
                System.out.println("Program execution completed");
            }
        }
    }
}
