import java.util.InputMismatchException;
import java.util.Scanner;

public class AgeValidation {

    public static void validateStudentAge(int age) {
        if (age < 18) {
            throw new IllegalArgumentException("Student must be at least 18 years old. Entered: " + age);
        }
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter student's age: ");
            int age = scanner.nextInt();

            validateStudentAge(age);
            System.out.println("Registration successful. Age " + age + " is eligible.");
        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter a valid integer for age.");
        } catch (IllegalArgumentException e) {
            System.out.println("Validation Error: " + e.getMessage());
        } finally {
            System.out.println("Age check completed.");
        }
    }
}