import java.util.InputMismatchException;
import java.util.Scanner;

public class PositiveNumberCheck {

    // Propagates checked Exception to the caller
    public static void checkPositiveNumber(int number) throws Exception {
        if (number < 0) {
            throw new Exception("Negative number detected (" + number + "). Expected a positive number or zero.");
        }
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter a number: ");
            int number = scanner.nextInt();

            checkPositiveNumber(number);
            if (number == 0) {
                System.out.println("The number is zero (not negative).");
            } else {
                System.out.println("The number " + number + " is positive.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter a valid integer.");
        } catch (Exception e) {
            System.out.println("Handled Exception: " + e.getMessage());
        } finally {
            System.out.println("Program finished gracefully.");
        }
    }
}